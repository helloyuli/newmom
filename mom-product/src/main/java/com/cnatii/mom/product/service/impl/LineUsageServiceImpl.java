package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.add.LineUsageAddDto;
import com.cnatii.mom.common.product.dto.add.LineUsageSummaryAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageSummaryModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.LineUsageService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 线用量 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Service
public class LineUsageServiceImpl implements LineUsageService {

    @Resource
    private LineUsageBiz biz;

    @Resource
    private LineUsageProcessBiz lineUsageProcessBiz;

    @Resource
    private LineUsageProcessItemBiz lineUsageProcessItemBiz;

    @Resource
    private LineUsageSummaryBiz summaryBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean auditLineUsage(List<String> ids, Integer auditStatus, String auditRemark) {
        // 1. 参数校验
        validateAuditParams(ids, auditStatus);

        // 2. 数据验证
        List<LineUsage> lineUsageList = validateAndGetLineUsageData(ids);

        // 3. 反审核时的特殊处理
        if (auditStatus == 1) {
            handleUnAudit(ids);
        }

        // 4. 只有审核通过时才生成或更新线用量汇总
        if (auditStatus == 2) {
            saveOrUpdateLineUsageSummary(ids, lineUsageList);
        }

        // 5. 更新审核状态
        return updateAuditStatus(lineUsageList, auditStatus);
    }

    @Override
    public void createLineUsage(String modelId) {
        // 1. 验证Model
        Model model = validateAndGetModel(modelId);

        // 2. 检查线用量是否已存在
        checkLineUsageExistence(modelId, model.getModelCode());

        // 3. 获取并验证色系数据
        List<ModelColourGroup> modelColourGroups = getAndValidateModelColourGroups(modelId, model.getModelCode());

        // 4. 构建线用量数据
        List<LineUsageAddDto> lineUsages = buildLineUsageList(model, modelColourGroups);

        // 5. 批量保存
        batchSaveLineUsages(lineUsages);
    }

    /**
     * 校验审核参数
     */
    private void validateAuditParams(List<String> ids, Integer auditStatus) {
        if (CollUtil.isEmpty(ids) || auditStatus == null) {
            throw new ServiceException("参数不能为空");
        }

        // 验证审核状态
        if (!Arrays.asList(1, 2, 3).contains(auditStatus)) {
            throw new ServiceException("审核状态无效，只能是1-待审核、2-已审核、3-已驳回");
        }
    }

    /**
     * 验证并获取线用量数据
     */
    private List<LineUsage> validateAndGetLineUsageData(List<String> ids) {
        List<LineUsage> lineUsageList = biz.listByIds(ids);
        if (CollUtil.isEmpty(lineUsageList)) {
            throw new ServiceException("未找到该数据");
        }

        if (lineUsageList.size() != ids.size()) {
            throw new ServiceException("部分数据未找到");
        }

        return lineUsageList;
    }

    /**
     * 处理反审核逻辑
     * 1. 查询对应的LineUsageSummary记录
     * 2. 检查是否有已审核的记录
     * 3. 如果有已审核的记录,不允许反审核
     * 4. 如果没有已审核的记录,删除所有LineUsageSummary记录
     */
    private void handleUnAudit(List<String> ids) {
        // 1. 查询所有相关的LineUsageSummary记录
        List<LineUsageSummary> summaryList = summaryBiz.queryList(
                LineUsageSummaryQueryDto.builder()
                        .lineUsageIdList(ids)
                        .build()
        );

        // 2. 如果没有汇总记录,直接返回
        if (CollUtil.isEmpty(summaryList)) {
            return;
        }

        // 3. 检查是否有已审核的LineUsageSummary记录
        List<LineUsageSummary> auditedSummaries = summaryList.stream()
                .filter(summary -> summary.getAuditStatus() != null && summary.getAuditStatus() == 2)
                .toList();

        if (CollUtil.isNotEmpty(auditedSummaries)) {
            // 收集已审核的款式编码
            String modelCodes = auditedSummaries.stream()
                    .map(LineUsageSummary::getModelCode)
                    .distinct()
                    .collect(Collectors.joining("、"));
            throw new ServiceException("款【" + modelCodes + "】存在已审核的线用量汇总记录,不允许反审核");
        }

        // 4. 删除所有LineUsageSummary记录
        List<String> summaryIds = summaryList.stream()
                .map(LineUsageSummary::getId)
                .toList();

        if (CollUtil.isNotEmpty(summaryIds)) {
            summaryBiz.removeByIds(summaryIds);
        }
    }

    /**
     * 处理线用量汇总数据
     */
    private List<LineUsageSummaryAddDto> processLineUsageSummary(List<String> ids, List<LineUsage> lineUsageList) {
        // 1. 查询所有工序数据
        List<LineUsageProcess> processList = lineUsageProcessBiz.queryList(LineUsageProcessQueryDto.builder()
                .lineUsageIdList(ids)
                .build());

        Map<String, LineUsage> lineUsageMap = lineUsageList.stream()
                .collect(Collectors.toMap(LineUsage::getId, lineUsage -> lineUsage));
        Map<String, List<LineUsageProcess>> processMap = processList.stream()
                .collect(Collectors.groupingBy(LineUsageProcess::getLineUsageId));

        // 2. 批量查询所有工序的线材明细（一次性查询，避免多次查询）
        List<String> lineUsageProcessIds = processList.stream()
                .map(LineUsageProcess::getId)
                .toList();

        List<LineUsageProcessItem> allProcessItems = lineUsageProcessItemBiz.queryList(
                LineUsageProcessItemQueryDto.builder()
                        .lineUsageProcessIdList(lineUsageProcessIds)
                        .build()
        );

        // 3. 按lineUsageProcessId分组
        Map<String, List<LineUsageProcessItem>> processItemMap = allProcessItems.stream()
                .collect(Collectors.groupingBy(LineUsageProcessItem::getLineUsageProcessId));

        List<LineUsageSummaryAddDto> summaryAddDtos = new ArrayList<>();

        // 4. 遍历每个线用量，收集线材类型并构建汇总数据
        for (String lineUsageId : ids) {
            LineUsage lineUsage = lineUsageMap.get(lineUsageId);
            List<LineUsageProcess> lineUsageItems = processMap.get(lineUsageId);

            validateLineUsageItems(lineUsage, lineUsageItems);

            // 收集线材类型并构建汇总数据
            Set<String> threadTypes = collectThreadTypesAndBuildSummary(
                    lineUsage, lineUsageItems, processItemMap, summaryAddDtos);

            if (CollUtil.isEmpty(threadTypes)) {
                throw new ServiceException("请先维护款【" + lineUsage.getModelCode() + "】对应的线材数据");
            }
        }

        return summaryAddDtos;
    }

    /**
     * 验证线用量明细数据
     */
    private void validateLineUsageItems(LineUsage lineUsage, List<LineUsageProcess> lineUsageItems) {
        if (CollUtil.isEmpty(lineUsageItems)) {
            throw new ServiceException("请先维护款【" + lineUsage.getModelCode() + "】对应的工序数据");
        }
    }

    /**
     * 收集线材类型并构建汇总数据
     */
    private Set<String> collectThreadTypesAndBuildSummary(LineUsage lineUsage,
                                                          List<LineUsageProcess> lineUsageItems,
                                                          Map<String, List<LineUsageProcessItem>> processItemMap,
                                                          List<LineUsageSummaryAddDto> summaryAddDtos) {
        Set<String> threadTypes = new HashSet<>();

        // 遍历工序，处理线材明细
        for (LineUsageProcess item : lineUsageItems) {
            List<LineUsageProcessItem> processItems = processItemMap.get(item.getId());

            if (CollUtil.isEmpty(processItems)) {
                continue;
            }

            // 处理每道工序的线材明细
            for (LineUsageProcessItem processItem : processItems) {
                // 处理面线材（fac* 字段）
                processFaceLine(processItem, lineUsage, threadTypes, summaryAddDtos);

                // 处理底线材（bottom* 字段）
                processBottomLine(processItem, lineUsage, threadTypes, summaryAddDtos);
            }
        }

        return threadTypes;
    }

    /**
     * 处理底线材数据
     */
    private void processBottomLine(LineUsageProcessItem processItem,
                                   LineUsage lineUsage,
                                   Set<String> threadTypes,
                                   List<LineUsageSummaryAddDto> summaryAddDtos) {
        String bottomColour = processItem.getBottomColour();
        String bottomMaterialType = processItem.getBottomMaterialType();

        // 如果底线材颜色为空，则跳过
        if (bottomColour == null || bottomColour.trim().isEmpty()) {
            return;
        }

        // 构建底线材名称
        String lineName = "底线";
        if (bottomMaterialType != null && !bottomMaterialType.trim().isEmpty()) {
            lineName = lineName + "(" + bottomMaterialType + ")";
        }

        // 使用底线类型+颜色+材质作为唯一标识
        String uniqueKey = "bottom|" + bottomColour + "|" + (bottomMaterialType != null ? bottomMaterialType : "");
        if (threadTypes.add(uniqueKey)) {
            summaryAddDtos.add(buildLineUsageSummary(lineUsage, lineName, bottomColour));
        }
    }

    /**
     * 处理面线材数据
     */
    private void processFaceLine(LineUsageProcessItem processItem,
                                 LineUsage lineUsage,
                                 Set<String> threadTypes,
                                 List<LineUsageSummaryAddDto> summaryAddDtos) {
        String faceColour = processItem.getFaceColour();
        String faceMaterialType = processItem.getFaceMaterialType();

        // 如果面线材颜色为空，则跳过
        if (faceColour == null || faceColour.trim().isEmpty()) {
            return;
        }

        // 构建面线材名称
        String lineName = "面线";
        if (faceMaterialType != null && !faceMaterialType.trim().isEmpty()) {
            lineName = lineName + "(" + faceMaterialType + ")";
        }

        // 使用面线类型+颜色+材质作为唯一标识
        String uniqueKey = "face|" + faceColour + "|" + (faceMaterialType != null ? faceMaterialType : "");
        if (threadTypes.add(uniqueKey)) {
            summaryAddDtos.add(buildLineUsageSummary(lineUsage, lineName, faceColour));
        }
    }

    /**
     * 构建线用量汇总对象
     */
    private LineUsageSummaryAddDto buildLineUsageSummary(LineUsage lineUsage, String lineName, String lineColour) {
        return LineUsageSummaryAddDto.builder()
                .lineUsageId(lineUsage.getId())
                .modelId(lineUsage.getModelId())
                .modelCode(lineUsage.getModelCode())
                .styleClassifyId(lineUsage.getStyleClassifyId())
                .styleClassifyName(lineUsage.getStyleClassifyName())
                .brandId(lineUsage.getBrandId())
                .brandName(lineUsage.getBrandName())
                .quarterDictionaryDetailName(lineUsage.getQuarterDictionaryDetailName())
                .quarterDictionaryDetailCode(lineUsage.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailName(lineUsage.getStageDictionaryDetailName())
                .stageDictionaryDetailCode(lineUsage.getStageDictionaryDetailCode())
                .articleNo(lineUsage.getArticleNo())
                .colour(lineUsage.getColour())
                .lineName(lineName)
                .lineColour(lineColour)
                .currentDosage(BigDecimal.ZERO)
                .originalDosage(BigDecimal.ZERO)
                .reduceProportion(BigDecimal.ZERO)
                .build();
    }

    /**
     * 更新审核状态
     */
    private Boolean updateAuditStatus(List<LineUsage> lineUsageList, Integer auditStatus) {
        List<LineUsage> updatedLineUsageList = lineUsageList.stream()
                .peek(lineUsage -> LineUsage.builder()
                        .id(lineUsage.getId())
                        .auditStatus(auditStatus)
                        .auditTime(auditStatus == 1 ? null : java.time.LocalDateTime.now())
                        .auditor(LoginHelper.getUserId())
                        .auditorName(LoginHelper.getNickname())
                        .build())
                .toList();

        return biz.updateBatchById(updatedLineUsageList);
    }

    /**
     * 保存或更新线用量汇总数据
     */
    private void saveOrUpdateLineUsageSummary(List<String> ids, List<LineUsage> lineUsageList) {
        // 1. 生成汇总数据
        List<LineUsageSummaryAddDto> summaryAddDtos = processLineUsageSummary(ids, lineUsageList);
        if (CollUtil.isEmpty(summaryAddDtos)) {
            return;
        }

        // 2. 查询已存在的汇总记录
        List<String> lineUsageIds = ids;
        List<String> lineNames = summaryAddDtos.stream()
                .map(LineUsageSummaryAddDto::getLineName)
                .distinct()
                .toList();

        List<LineUsageSummaryQueryDto> existQueries = lineUsageIds.stream()
                .flatMap(lineUsageId -> lineNames.stream()
                        .map(lineName -> LineUsageSummaryQueryDto.builder()
                                .lineUsageId(lineUsageId)
                                .lineName(lineName)
                                .build()))
                .toList();

        List<LineUsageSummary> existingSummaries = existQueries.stream()
                .map(query -> summaryBiz.queryByModel(query))
                .filter(Objects::nonNull)
                .toList();

        // 3. 按lineUsageId+lineName分组
        Map<String, LineUsageSummary> existingSummaryMap = existingSummaries.stream()
                .collect(Collectors.toMap(
                        summary -> summary.getLineUsageId() + "|" + summary.getLineName(),
                        summary -> summary
                ));

        // 4. 分离新增和更新数据
        List<LineUsageSummaryAddDto> toAdd = new ArrayList<>();
        List<LineUsageSummaryModifyDto> toUpdate = new ArrayList<>();

        for (LineUsageSummaryAddDto summaryAddDto : summaryAddDtos) {
            String key = summaryAddDto.getLineUsageId() + "|" + summaryAddDto.getLineName();
            LineUsageSummary existing = existingSummaryMap.get(key);

            if (existing == null) {
                // 新增
                toAdd.add(summaryAddDto);
            } else {
                // 更新
                toUpdate.add(LineUsageSummaryModifyDto.builder()
                        .id(existing.getId())
                        .lineUsageId(summaryAddDto.getLineUsageId())
                        .modelId(summaryAddDto.getModelId())
                        .modelCode(summaryAddDto.getModelCode())
                        .styleClassifyId(summaryAddDto.getStyleClassifyId())
                        .styleClassifyName(summaryAddDto.getStyleClassifyName())
                        .brandId(summaryAddDto.getBrandId())
                        .brandName(summaryAddDto.getBrandName())
                        .quarterDictionaryDetailName(summaryAddDto.getQuarterDictionaryDetailName())
                        .quarterDictionaryDetailCode(summaryAddDto.getQuarterDictionaryDetailCode())
                        .stageDictionaryDetailName(summaryAddDto.getStageDictionaryDetailName())
                        .stageDictionaryDetailCode(summaryAddDto.getStageDictionaryDetailCode())
                        .articleNo(summaryAddDto.getArticleNo())
                        .colour(summaryAddDto.getColour())
                        .lineName(summaryAddDto.getLineName())
                        .lineColour(summaryAddDto.getLineColour())
                        .currentDosage(summaryAddDto.getCurrentDosage())
                        .originalDosage(summaryAddDto.getOriginalDosage())
                        .reduceProportion(summaryAddDto.getReduceProportion())
                        .increasingAmount(summaryAddDto.getIncreasingAmount())
                        .purchaseQuantity(summaryAddDto.getPurchaseQuantity())
                        .build());
            }
        }

        // 5. 执行新增和更新
        if (CollUtil.isNotEmpty(toAdd)) {
            summaryBiz.batchAdd(toAdd);
        }
        if (CollUtil.isNotEmpty(toUpdate)) {
            toUpdate.forEach(summaryBiz::update);
        }
    }

    // ==================== createLineUsage 辅助方法 ====================

    /**
     * 检查线用量是否已存在
     */
    private void checkLineUsageExistence(String modelId, String modelCode) {
        // 根据modelId查询是否已存在线用量记录
        LineUsageQueryDto queryDto = LineUsageQueryDto.builder()
                .modelId(modelId)
                .build();

        List<LineUsage> existingLineUsages = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(existingLineUsages)) {
            throw new ServiceException("款【" + modelCode + "】的线用量已存在");
        }
    }

    /**
     * 验证并获取Model
     */
    private Model validateAndGetModel(String modelId) {
        Model model = modelBiz.getById(modelId);
        if (model == null) {
            throw new ServiceException("未找到该款式");
        }
        return model;
    }

    /**
     * 获取并验证ModelColourGroup数据
     */
    private List<ModelColourGroup> getAndValidateModelColourGroups(String modelId, String modelCode) {
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .modelId(modelId)
                .build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new ServiceException("请先维护款【" + modelCode + "】对应的色系数据");
        }
        return modelColourGroups;
    }

    /**
     * 构建LineUsage列表
     */
    private List<LineUsageAddDto> buildLineUsageList(Model model, List<ModelColourGroup> modelColourGroups) {
        return modelColourGroups.stream()
                .map(modelColourGroup -> buildLineUsageAddDto(model, modelColourGroup))
                .toList();
    }

    /**
     * 构建单个LineUsageAddDto
     */
    private LineUsageAddDto buildLineUsageAddDto(Model model, ModelColourGroup modelColourGroup) {
        LineUsageAddDto.LineUsageAddDtoBuilder builder = LineUsageAddDto.builder()
                .modelId(model.getId())
                .auditStatus(1)
                .articleNo(modelColourGroup.getColourArticleNo())
                .colour(modelColourGroup.getColourDetails());

        copyModelBasicInfo(model, builder);
        return builder.build();
    }

    /**
     * 复制Model基础信息到LineUsageAddDto
     */
    private void copyModelBasicInfo(Model model, LineUsageAddDto.LineUsageAddDtoBuilder builder) {
        builder.modelCode(model.getModelCode())
                .styleClassifyId(model.getStyleClassifyId())
                .styleClassifyName(model.getStyleClassifyName())
                .brandId(model.getBrandId())
                .brandName(model.getBrandName())
                .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                .knitWovenDictionaryDetailName(model.getKnitWovenDictionaryDetailName())
                .knitWovenDictionaryDetailCode(model.getKnitWovenDictionaryDetailCode());
    }

    /**
     * 批量保存LineUsage数据
     */
    private void batchSaveLineUsages(List<LineUsageAddDto> lineUsages) {
        if (CollUtil.isNotEmpty(lineUsages)) {
            biz.batchAdd(lineUsages);
        }
    }
}
