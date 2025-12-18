package com.cnatii.mom.pdm.utils;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataJumpYardClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeDetailAddDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardQueryDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeDetailQueryDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeQueryDto;
import com.cnatii.mom.pdm.entity.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ModelJumpYardSyncUtil {

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataJumpYardClient dataJumpYardClient;
    @Resource
    private ProductModelSizeClient productModelSizeClient;
    @Resource
    private DataSizeClient dataSizeClient;
    @Resource
    private ModelJumpYardBiz modelJumpYardBiz;

    @Resource
    private ModelJumpYardSizeBiz modelJumpYardSizeBiz;
    @Resource
    private ModelJumpYardSizeDetailBiz modelJumpYardSizeDetailBiz;
    @Resource
    private ModelSizeGroupBiz modelSizeGroupBiz;
    @Resource
    private ModelSizeGroupDetailBiz modelSizeGroupDetailBiz;

    public void syncJumpYardSetting(ModelViewDto modelViewDto) {
        try {
            // 1. 前置验证
            validateModelForSync(modelViewDto);

            // 2. 验证并处理款式尺码信息
            DataDictionaryDetailViewDto baseSizeDetailViewDto = validateAndProcessModelSizes(modelViewDto);

            // 3. 匹配跳码配置
            DataJumpYardViewDto dataJumpYardViewDto = matchJumpYardConfig(modelViewDto, baseSizeDetailViewDto);

            // 4. 验证基础码是否包含在款式尺码中
            validateBaseSizeInModelSizes(modelViewDto, dataJumpYardViewDto);

            // 5. 创建并保存主表数据
            ModelJumpYard modelJumpYard = createAndSaveJumpYardMain(modelViewDto, dataJumpYardViewDto);

            // 6. 处理尺码配置
            processJumpYardSizes(modelViewDto, modelJumpYard, dataJumpYardViewDto);

        } catch (ServiceException e) {
            log.debug("款式跳码配置同步失败，款式ID: {}，错误信息: {}", modelViewDto.getId(), e.getMessage());
        } catch (Exception e) {
            log.error("款式跳码配置同步异常，款式ID: {}，错误信息: {}", modelViewDto.getId(), e.getMessage(), e);
        }
    }

    public void syncDelModelJumpYardSetting(String modelId, String modelSizeGroupId) {
        ModelJumpYard modelJumpYard = modelJumpYardBiz.queryByModel(ModelJumpYardQueryDto.builder().modelId(modelId).build());
        if (modelJumpYard == null) {
            log.debug("未查询到款式跳码配置信息");
            return;
        }

        ModelJumpYardSize modelJumpYardSize = modelJumpYardSizeBiz.queryByModel(ModelJumpYardSizeQueryDto.builder()
                .jumpYardId(modelJumpYard.getId())
                .modelSizeGroupId(modelSizeGroupId)
                .build());
        if (modelJumpYardSize == null) {
            log.debug("未查询到款式跳码配置信息详情");
            return;
        }

        modelJumpYardSizeBiz.delete(modelJumpYardSize.getId());

        List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList = modelJumpYardSizeDetailBiz.queryList(
                ModelJumpYardSizeDetailQueryDto.builder()
                        .jumpYardId(modelJumpYard.getId())
                        .jumpYardSizeId(modelJumpYardSize.getId())
                        .build());
        if (CollectionUtil.isNotEmpty(modelJumpYardSizeDetailList)) {
            modelJumpYardSizeDetailBiz.removeBatchByIds(modelJumpYardSizeDetailList.stream().map(ModelJumpYardSizeDetail::getId).toList());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void syncAddModelJumpYardSetting(ModelSizeGroup groupDetail, List<ModelSizeGroupDetail> sizeGroupDetailData) {
        try {
            // 1. 参数验证
            validateAddModelJumpYardSettingParams(groupDetail, sizeGroupDetailData);

            // 2. 查询必要数据
            ModelJumpYardSyncUtil.AddJumpYardSettingDataContainer dataContainer = queryRequiredDataForAddSetting(groupDetail);

            // 3. 创建新的跳码尺码配置
            ModelJumpYardSize newModelJumpYardSize = createNewModelJumpYardSize(dataContainer.modelViewDto, dataContainer.modelJumpYard(), groupDetail, dataContainer.modelJumpYardSizeList());
            modelJumpYardSizeBiz.save(newModelJumpYardSize);

            // 4. 创建跳码尺码详情配置
            createModelJumpYardSizeDetails(dataContainer, newModelJumpYardSize, sizeGroupDetailData);

            log.info("成功添加款式跳码设置，款式ID: {}, 跳码ID: {}", groupDetail.getModelId(), dataContainer.modelJumpYard().getId());

        } catch (ServiceException e) {
            log.error("添加款式跳码设置失败: {}", e.getMessage());
        } catch (Exception e) {
            log.error("添加款式跳码设置异常", e);
        }
    }

    /**
     * 创建跳码尺码详情配置
     */
    private void createModelJumpYardSizeDetails(AddJumpYardSettingDataContainer dataContainer, ModelJumpYardSize newModelJumpYardSize, List<ModelSizeGroupDetail> sizeGroupDetailData) {
        // 构建尺码组详情映射
        Map<String, ModelSizeGroupDetail> modelSizeGroupDetailMap = sizeGroupDetailData.stream()
                .collect(Collectors.toMap(ModelSizeGroupDetail::getModelSize, Function.identity()));

        // 获取最后一个跳码尺码配置 - 优化：使用安全的获取方式
        Optional<ModelJumpYardSize> lastModelJumpYardSizeOpt = dataContainer.modelJumpYardSizeList().stream()
                .max(Comparator.comparingInt(ModelJumpYardSize::getSortNum));

        if (lastModelJumpYardSizeOpt.isEmpty()) {
            throw new ServiceException("无法获取最后一个跳码尺码配置");
        }

        ModelJumpYardSize lastModelJumpYardSize = lastModelJumpYardSizeOpt.get();

        // 按跳码尺码ID分组详情数据
        Map<String, List<ModelJumpYardSizeDetail>> modelSizeGroupToDetailsMap = dataContainer.modelJumpYardSizeDetailList().stream()
                .collect(Collectors.groupingBy(ModelJumpYardSizeDetail::getJumpYardSizeId));

        // 获取最后一个跳码尺码的详情列表并排序
        List<ModelJumpYardSizeDetail> lastModelJumpYardSizeDetailList = modelSizeGroupToDetailsMap.getOrDefault(lastModelJumpYardSize.getId(), Collections.emptyList())
                .stream()
                .sorted(Comparator.comparingInt(ModelJumpYardSizeDetail::getSortNum))
                .toList();

        // 为每个详情创建新的跳码尺码详情记录
        List<ModelJumpYardSizeDetailAddDto> newDetails = new ArrayList<>();
        for (ModelJumpYardSizeDetail modelJumpYardSizeDetail : lastModelJumpYardSizeDetailList) {
            ModelSizeGroupDetail modelSizeGroupDetail = modelSizeGroupDetailMap.get(modelJumpYardSizeDetail.getSizeLabel());
            if (modelSizeGroupDetail == null) {
                log.warn("未找到尺码标签对应的尺码组详情，跳过: {}", modelJumpYardSizeDetail.getSizeLabel());
                continue;
            }

            ModelJumpYardSizeDetailAddDto detailAddDto = ModelJumpYardSizeDetailAddDto.builder()
                    .jumpYardId(dataContainer.modelJumpYard().getId())
                    .jumpYardSizeId(newModelJumpYardSize.getId())
                    .sizeLabel(modelSizeGroupDetail.getModelSize())
                    .sizeData(modelJumpYardSizeDetail.getSizeType().equals(1) ? "0" : null)
                    .sizeType(modelJumpYardSizeDetail.getSizeType())
                    .sortNum(modelJumpYardSizeDetail.getSortNum())
                    .build();
            newDetails.add(detailAddDto);
        }

        // 批量保存详情记录
        if (CollectionUtil.isNotEmpty(newDetails)) {
            modelJumpYardSizeDetailBiz.batchAdd(newDetails);
        } else {
            log.warn("未创建任何跳码尺码详情记录");
        }
    }

    /**
     * 创建新的跳码尺码配置
     */
    private ModelJumpYardSize createNewModelJumpYardSize(ModelViewDto modelViewDto, ModelJumpYard modelJumpYard, ModelSizeGroup groupDetail, List<ModelJumpYardSize> modelJumpYardSizeList) {
        // 优化：使用安全的最大排序号获取方式
        int maxSortNum = modelJumpYardSizeList.stream()
                .mapToInt(ModelJumpYardSize::getSortNum)
                .max()
                .orElse(0);

        return ModelJumpYardSize.builder()
                .jumpYardId(modelJumpYard.getId())
                .modelSizeGroupId(groupDetail.getId())
                .measurementMethhod(groupDetail.getMeasurementMethhod())
                .partCode(groupDetail.getPartName())
                .partCodeMemo(groupDetail.getPartName())
                .udClothingDictionaryDetailCode(modelViewDto.getUdClothingDictionaryDetailCode())
                .sortNum(maxSortNum + 1)
                .build();
    }

    /**
     * 查询添加跳码设置所需的必要数据
     */
    private AddJumpYardSettingDataContainer queryRequiredDataForAddSetting(ModelSizeGroup groupDetail) {
        // 查询款式信息
        ModelViewDto modelViewDto = productModelClient.queryById(groupDetail.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("款式信息不存在");
        }

        // 查询跳码配置主表 - 修复：添加款式ID查询条件
        ModelJumpYard modelJumpYard = modelJumpYardBiz.queryByModel(
                ModelJumpYardQueryDto.builder().modelId(groupDetail.getModelId()).build());
        if (modelJumpYard == null) {
            throw new ServiceException("款式跳码配置不存在");
        }

        // 查询跳码尺码配置列表
        List<ModelJumpYardSize> modelJumpYardSizeList = modelJumpYardSizeBiz.queryList(
                ModelJumpYardSizeQueryDto.builder().jumpYardId(modelJumpYard.getId()).build());
        if (CollectionUtil.isEmpty(modelJumpYardSizeList)) {
            throw new ServiceException("款式跳码尺码配置不存在");
        }

        // 查询跳码尺码详情列表 - 优化：避免重复查询
        List<String> jumpYardSizeIdList = modelJumpYardSizeList.stream()
                .map(ModelJumpYardSize::getId)
                .toList();
        List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList = modelJumpYardSizeDetailBiz.queryList(
                ModelJumpYardSizeDetailQueryDto.builder()
                        .jumpYardId(modelJumpYard.getId())
                        .jumpYardSizeIdList(jumpYardSizeIdList)
                        .build());
        if (CollectionUtil.isEmpty(modelJumpYardSizeDetailList)) {
            throw new ServiceException("款式跳码尺码详情配置不存在");
        }

        return new AddJumpYardSettingDataContainer(modelViewDto, modelJumpYard, modelJumpYardSizeList, modelJumpYardSizeDetailList);
    }

    /**
     * 验证添加跳码设置参数
     */
    private void validateAddModelJumpYardSettingParams(ModelSizeGroup groupDetail, List<ModelSizeGroupDetail> sizeGroupDetailData) {
        if (groupDetail == null) {
            throw new ServiceException("尺码组信息不能为空");
        }
        if (StrUtil.isBlank(groupDetail.getModelId())) {
            throw new ServiceException("款式ID不能为空");
        }
        if (CollectionUtil.isEmpty(sizeGroupDetailData)) {
            throw new ServiceException("尺码组详情数据不能为空");
        }
        if (StrUtil.isBlank(groupDetail.getMeasurementMethhod())) {
            throw new ServiceException("测量方法不能为空");
        }
    }


    /**
     * 处理尺码配置
     */
    private void processJumpYardSizes(ModelViewDto modelViewDto, ModelJumpYard modelJumpYard, DataJumpYardViewDto dataJumpYardViewDto) {
        List<DataJumpYardSizeViewDto> jumpYardSizeSortedList = dataJumpYardViewDto.getJumpYardSizeList().stream()
                .sorted(Comparator.comparing(DataJumpYardSizeViewDto::getSortNum))
                .toList();

        for (DataJumpYardSizeViewDto dataJumpYardSizeViewDto : jumpYardSizeSortedList) {
            // 创建尺码组
            ModelSizeGroup groupDetail = createModelSizeGroup(modelViewDto, dataJumpYardSizeViewDto);
            modelSizeGroupBiz.save(groupDetail);

            // 创建跳码尺码
            ModelJumpYardSize modelJumpYardSize = createModelJumpYardSize(modelJumpYard, groupDetail, dataJumpYardSizeViewDto);
            this.modelJumpYardSizeBiz.save(modelJumpYardSize);

            // 处理跳码详情和尺码组详情
            processJumpYardSizeDetails(modelViewDto, modelJumpYard, modelJumpYardSize, groupDetail, dataJumpYardSizeViewDto);
        }
    }

    /**
     * 查找基础码位置
     */
    private int findBaseSizeIndex(List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList) {
        for (int i = 0; i < modelJumpYardSizeDetailList.size(); i++) {
            if (modelJumpYardSizeDetailList.get(i).getSizeType() == 2) {
                return i;
            }
        }
        throw new ServiceException("未找到基础码配置");
    }

    /**
     * 创建尺码组
     */
    private ModelSizeGroup createModelSizeGroup(ModelViewDto modelViewDto, DataJumpYardSizeViewDto dataJumpYardSizeViewDto) {
        ModelSizeGroup groupDetail = ModelSizeGroup.builder().build();
        groupDetail.setModelId(modelViewDto.getId());
        groupDetail.setModelCode(modelViewDto.getModelCode());
        groupDetail.setSizeGroupId(null);
        groupDetail.setDetailNo(null);
        groupDetail.setPartName(dataJumpYardSizeViewDto.getPartCode());
        groupDetail.setMeasurementMethhod(dataJumpYardSizeViewDto.getMeasurementMethhod());
        groupDetail.setSpecificationUnit(null);
        groupDetail.setTolerance(null);
        groupDetail.setSortNum(dataJumpYardSizeViewDto.getSortNum());
        return groupDetail;
    }

    /**
     * 创建跳码尺码
     */
    private ModelJumpYardSize createModelJumpYardSize(ModelJumpYard modelJumpYard, ModelSizeGroup groupDetail, DataJumpYardSizeViewDto dataJumpYardSizeViewDto) {
        return ModelJumpYardSize.builder()
                .jumpYardId(modelJumpYard.getId())
                .modelSizeGroupId(groupDetail.getId())
                .measurementMethhod(dataJumpYardSizeViewDto.getMeasurementMethhod())
                .partCode(dataJumpYardSizeViewDto.getPartCode())
                .partCodeMemo(dataJumpYardSizeViewDto.getPartCodeMemo())
                .udClothingDictionaryDetailCode(dataJumpYardSizeViewDto.getUdClothingDictionaryDetailCode())
                .sortNum(dataJumpYardSizeViewDto.getSortNum())
                .build();
    }


    /**
     * 处理跳码详情和尺码组详情
     */
    private void processJumpYardSizeDetails(ModelViewDto modelViewDto, ModelJumpYard modelJumpYard, ModelJumpYardSize modelJumpYardSize, ModelSizeGroup groupDetail, DataJumpYardSizeViewDto dataJumpYardSizeViewDto) {
        List<DataJumpYardSizeDetailViewDto> jumpYardSizeDetailList = dataJumpYardSizeViewDto.getJumpYardSizeDetailList();
        if (CollectionUtil.isEmpty(jumpYardSizeDetailList)) {
            return;
        }

        // 创建跳码详情
        List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList = createJumpYardSizeDetails(modelJumpYard, modelJumpYardSize, jumpYardSizeDetailList);
        this.modelJumpYardSizeDetailBiz.saveBatch(modelJumpYardSizeDetailList);

        // 创建尺码组详情
        List<ModelSizeGroupDetail> sizeGroupDetailData = createModelSizeGroupDetails(modelViewDto, groupDetail, modelJumpYardSizeDetailList);
        modelSizeGroupDetailBiz.saveBatch(sizeGroupDetailData);
    }


    /**
     * 创建尺码组详情 - 公共方法
     */
    public List<ModelSizeGroupDetail> createModelSizeGroupDetailsCommon(
            ModelViewDto modelViewDto,
            ModelSizeGroup modelSizeGroup,
            List<ModelJumpYardSizeDetail> jumpYardSizeDetails) {

        // 获取款式的尺码数据
        List<ModelSizeViewDto> modelSizeViewDtoList = productModelSizeClient.queryList(
                ModelSizeQueryDto.builder().modelId(modelViewDto.getId()).build());
        if (CollectionUtil.isEmpty(modelSizeViewDtoList)) {
            throw new ServiceException("款没有维护尺码数据");
        }

        List<String> modelSizeIdList = modelSizeViewDtoList.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(
                DataSizeQueryDto.builder().idList(modelSizeIdList).build());

        // 显式排序以确保安全
        List<String> dataSizeNameList = dataSizeViewDtoList.stream()
                .sorted(Comparator.comparingInt(DataSizeViewDto::getSort))
                .map(DataSizeViewDto::getName)
                .toList();

        // 获取跳码配置 (规格尺码)，并按sortNum排序
        List<ModelJumpYardSizeDetail> specSizeList = jumpYardSizeDetails.stream()
                .sorted(Comparator.comparingInt(ModelJumpYardSizeDetail::getSortNum))
                .toList();

        // 提前构建名称到索引的映射，提高查找效率
        Map<String, Integer> specSizeIndexMap = new HashMap<>();
        for (int i = 0; i < specSizeList.size(); i++) {
            specSizeIndexMap.put(specSizeList.get(i).getSizeLabel(), i);
        }

        // 提取跳码值列表
        List<String> jumpYardSizeValues = specSizeList.stream()
                .map(ModelJumpYardSizeDetail::getSizeData)
                .toList();

        // 找到基础码在规格尺码中的位置
        int baseSizeIndex = findBaseSizeIndex(specSizeList);

        // 生成尺码组详情数据
        List<ModelSizeGroupDetail> sizeGroupDetailData = new ArrayList<>();
        for (String modelSizeName : dataSizeNameList) {
            String calculatedValue;
            // 按名称从规格尺码映射中查找索引
            Integer specIndex = specSizeIndexMap.get(modelSizeName);

            if (specIndex != null) {
                // 如果在规格中找到了该尺码，则使用其在规格中的索引进行计算
                calculatedValue = calculateJumpYardValue(specIndex, baseSizeIndex, jumpYardSizeValues);
            } else {
                // 如果款式尺码在规格尺码中不存在，则给一个默认值
                calculatedValue = "0";
            }
            ModelSizeGroupDetail groupDetailData = ModelSizeGroupDetail.builder()
                    .modelId(modelViewDto.getId())
                    .modelCode(modelViewDto.getModelCode())
                    .modelSize(modelSizeName)
                    .modelSizeGroupId(modelSizeGroup.getId())
                    .sizeData(calculatedValue)
                    .build();
            sizeGroupDetailData.add(groupDetailData);
        }

        return sizeGroupDetailData;
    }

    /**
     * 计算累计跳码值
     * 核心算法：根据当前位置和基础码位置计算累计跳码值
     *
     * @param currentIndex       当前尺码索引位置
     * @param baseSizeIndex      基础码索引位置
     * @param jumpYardSizeValues 跳码配置值列表
     * @return 累计跳码值（左侧为负数，右侧为正数，基础码为0）
     */
    public double calculateAccumulatedJumpValue(int currentIndex, int baseSizeIndex, List<String> jumpYardSizeValues) {
        if (currentIndex < 0 || currentIndex >= jumpYardSizeValues.size()) {
            return 0;
        }

        double totalJumpValue = 0;

        if (currentIndex < baseSizeIndex) {
            // 左侧尺码：累计从当前位置到基础码前一位的所有跳码值
            for (int i = currentIndex; i < baseSizeIndex; i++) {
                String jumpValue = jumpYardSizeValues.get(i);
                if (NumberUtil.isNumber(jumpValue)) {
                    totalJumpValue += Convert.toDouble(jumpValue);
                }
            }
            totalJumpValue = -totalJumpValue; // 左侧为减法
        } else if (currentIndex > baseSizeIndex) {
            // 右侧尺码：累计从基础码后一位到当前位置的所有跳码值
            for (int i = baseSizeIndex + 1; i <= currentIndex; i++) {
                String jumpValue = jumpYardSizeValues.get(i);
                if (NumberUtil.isNumber(jumpValue)) {
                    totalJumpValue += Convert.toDouble(jumpValue);
                }
            }
        }
        // 如果currentIndex == baseSizeIndex，totalJumpValue为0

        return totalJumpValue;
    }

    /**
     * 计算跳码值（表达式模式）
     * 根据跳码配置规则：s m l xl(基础码) xxl xxxl  xxxxl-> 3 2 1 n 1 2 4
     * 生成：n-(1+2+3) n-(1+2) n-1 n n+1 n+(1+2) n+(1+2+4)
     *
     * @param currentIndex       当前尺码在measureList中的索引位置
     * @param baseSizeIndex      基础码在跳码配置中的索引位置
     * @param jumpYardSizeValues 跳码配置中的值列表 [3, 2, 1, n, 1, 2]
     * @return 计算后的跳码值字符串
     */
    private String calculateJumpYardValue(int currentIndex, int baseSizeIndex, List<String> jumpYardSizeValues) {
        double totalJumpValue = calculateAccumulatedJumpValue(currentIndex, baseSizeIndex, jumpYardSizeValues);

        // 获取基础码值（可能是 "n" 或具体数值）
        String baseValue = jumpYardSizeValues.get(baseSizeIndex);

        baseValue = StrUtil.isBlank(baseValue) ? "0" : baseValue;

        // 如果基础码是 "n"，则使用占位符；如果是数字，则使用实际数值
        boolean isBaseNumeric = NumberUtil.isNumber(baseValue);
        double baseNumber = isBaseNumeric ? Convert.toDouble(baseValue) : 0;

        if (isBaseNumeric) {
            // 基础码是数字，返回计算结果
            double result = baseNumber + totalJumpValue;
            return String.valueOf((int) result); // 返回整数形式
        } else {
            // 基础码是 "n"，返回表达式
            if (totalJumpValue == 0) {
                return baseValue; // 返回 "n"
            } else if (totalJumpValue > 0) {
                return baseValue + "+" + (int) totalJumpValue; // 返回 "n+1", "n+3" 等
            } else {
                return baseValue + (int) totalJumpValue; // 返回 "n-6", "n-3" 等
            }
        }
    }

    /**
     * 创建尺码组详情
     */
    private List<ModelSizeGroupDetail> createModelSizeGroupDetails(ModelViewDto modelViewDto, ModelSizeGroup groupDetail, List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList) {
        return createModelSizeGroupDetailsCommon(modelViewDto, groupDetail, modelJumpYardSizeDetailList);
    }

    /**
     * 创建跳码详情
     */
    private List<ModelJumpYardSizeDetail> createJumpYardSizeDetails(ModelJumpYard modelJumpYard, ModelJumpYardSize modelJumpYardSize, List<DataJumpYardSizeDetailViewDto> jumpYardSizeDetailList) {
        return jumpYardSizeDetailList.stream()
                .sorted(Comparator.comparingInt(DataJumpYardSizeDetailViewDto::getSortNum))
                .map(dataJumpYardSizeDetailViewDto ->
                        ModelJumpYardSizeDetail.builder()
                                .jumpYardId(modelJumpYard.getId())
                                .jumpYardSizeId(modelJumpYardSize.getId())
                                .sizeLabel(dataJumpYardSizeDetailViewDto.getSizeLabel())
                                .sizeData(dataJumpYardSizeDetailViewDto.getSizeData())
                                .sizeType(dataJumpYardSizeDetailViewDto.getSizeType())
                                .sortNum(dataJumpYardSizeDetailViewDto.getSortNum())
                                .build()
                ).toList();
    }

    /**
     * 创建并保存跳码配置主表数据
     */
    private ModelJumpYard createAndSaveJumpYardMain(ModelViewDto modelViewDto, DataJumpYardViewDto dataJumpYardViewDto) {
        ModelJumpYard modelJumpYard = ModelJumpYard.builder()
                .modelId(modelViewDto.getId())
                .modelCode(modelViewDto.getModelCode())
                .baseSizeTypeDictionaryCode(dataJumpYardViewDto.getBaseSizeTypeDictionaryCode())
                .baseSizeTypeDictionaryName(dataJumpYardViewDto.getBaseSizeTypeDictionaryName())
                .baseSizeId(dataJumpYardViewDto.getBaseSizeId())
                .baseSizeLabel(dataJumpYardViewDto.getBaseSizeLabel())
                .build();

        modelJumpYardBiz.save(modelJumpYard);
        return modelJumpYard;
    }

    /**
     * 验证基础码是否包含在款式尺码中
     * 如果匹配到的跳码尺码是 s m l xl 2xl 其中基础码是m，而款式的尺码是s l xl 2xl 不包含基础码 就不同步数据
     */
    private void validateBaseSizeInModelSizes(ModelViewDto modelViewDto, DataJumpYardViewDto dataJumpYardViewDto) {
        // 获取跳码配置中的基础码标签
        String baseSizeLabel = dataJumpYardViewDto.getBaseSizeLabel();
        if (StrUtil.isBlank(baseSizeLabel)) {
            throw new ServiceException("跳码配置中基础码标签为空");
        }

        // 获取款式的尺码列表
        List<ModelSizeViewDto> modelSizeViewList = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelViewDto.getModelId()).build());
        if (CollectionUtil.isEmpty(modelSizeViewList)) {
            throw new ServiceException("该款式未维护尺码信息");
        }

        // 获取款式尺码对应的数据尺码信息
        List<String> modelSizeIdList = modelSizeViewList.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(modelSizeIdList).build());

        // 提取款式尺码名称列表
        List<String> modelSizeNames = dataSizeViewDtoList.stream()
                .map(DataSizeViewDto::getName)
                .collect(Collectors.toList());

        // 检查基础码是否包含在款式尺码中
        if (!modelSizeNames.contains(baseSizeLabel)) {
            throw new ServiceException(StrUtil.format("款式尺码[{}]中不包含基础码[{}]，无法同步跳码数据", String.join(",", modelSizeNames), baseSizeLabel));
        }
    }

    /**
     * 匹配跳码配置
     */
    private DataJumpYardViewDto matchJumpYardConfig(ModelViewDto modelViewDto, DataDictionaryDetailViewDto baseSizeDetailViewDto) {
        DataJumpYardViewDto dataJumpYardViewDto = dataJumpYardClient.matchJumpYard(DataJumpYardQueryDto.builder()
                .brandId(modelViewDto.getBrandId())
                .sexDictionaryDetailCode(modelViewDto.getSexDictionaryDetailCode())
                .udClothingDictionaryDetailCode(modelViewDto.getUdClothingDictionaryDetailCode())
                .baseSizeTypeDictionaryCode(baseSizeDetailViewDto.getDictCode())
                .build());
        if (dataJumpYardViewDto == null) {
            throw new ServiceException("未匹配成功对应的跳码配置");
        }
        return dataJumpYardViewDto;
    }

    /**
     * 验证并处理款式尺码信息
     */
    private DataDictionaryDetailViewDto validateAndProcessModelSizes(ModelViewDto modelViewDto) {
        ModelJumpYard modelJumpYard = modelJumpYardBiz.queryByModel(ModelJumpYardQueryDto.builder().modelId(modelViewDto.getModelId()).build());
        if (ObjUtil.isNotNull(modelJumpYard)) {
            throw new ServiceException("该款式已存在跳码配置");
        }

        List<ModelSizeViewDto> modelSizeViewList = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelViewDto.getModelId()).build());
        if (CollectionUtil.isEmpty(modelSizeViewList)) {
            throw new ServiceException("该款式未维护尺码信息");
        }

        List<String> modelSizeTypeList = modelSizeViewList.stream().map(ModelSizeViewDto::getSizeDictionaryDetailCode).distinct().toList();
        if (CollectionUtil.isEmpty(modelSizeTypeList) || modelSizeTypeList.size() > 1) {
            throw new ServiceException("该款式未正确维护尺码信息");
        }

        DataDictionaryDetailViewDto baseSizeDetailViewDto = dataDictionaryDetailClient
                .queryByModel(DataDictionaryDetailQueryDto
                        .builder().dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                        .dictCode(modelSizeTypeList.get(0))
                        .build());
        if (ObjUtil.isNull(baseSizeDetailViewDto)) {
            throw new ServiceException("该款式未正确维护尺码信息");
        }

        return baseSizeDetailViewDto;
    }

    /**
     * 验证款式是否满足同步条件
     */
    private void validateModelForSync(ModelViewDto modelViewDto) {
        if (modelViewDto == null) {
            throw new ServiceException("款式信息不存在");
        }
        if (StrUtil.isBlank(modelViewDto.getBrandId())) {
            throw new ServiceException("该款式未维护品牌信息");
        }
        // 获取品牌名称 是否赞助：品牌名称是否包含"赞助"
        if (!Optional.ofNullable(modelViewDto.getBrandName()).orElse("").contains("赞助")) {
            throw new ServiceException("非赞助款品牌，无法生成跳码");
        }
        if (StrUtil.isBlank(modelViewDto.getSexDictionaryDetailCode())) {
            throw new ServiceException("该款式未维护性别信息");
        }
        if (StrUtil.isBlank(modelViewDto.getUdClothingDictionaryDetailCode())) {
            throw new ServiceException("该款式未维护服装类型信息");
        }
    }


    /**
     * 添加跳码设置数据容器
     */
    private record AddJumpYardSettingDataContainer(
            ModelViewDto modelViewDto,
            ModelJumpYard modelJumpYard,
            List<ModelJumpYardSize> modelJumpYardSizeList,
            List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList
    ) {
    }
}
