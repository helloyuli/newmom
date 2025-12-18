package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDeviceTypeClient;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.data.dto.view.DeviceTypeThreadViewDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessItemQueryDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageProcessItemViewDto;
import com.cnatii.mom.product.biz.LineUsageProcessBiz;
import com.cnatii.mom.product.biz.LineUsageProcessItemBiz;
import com.cnatii.mom.product.dto.view.LineUsageProcessItemListViewDto;
import com.cnatii.mom.product.entity.LineUsageProcess;
import com.cnatii.mom.product.entity.LineUsageProcessItem;
import com.cnatii.mom.product.mapper.LineUsageProcessItemMapper;
import com.cnatii.mom.product.service.LineUsageProcessItemService;
import com.cnatii.mom.product.vo.input.LineUsageProcessItemListPostVo;
import com.cnatii.mom.product.vo.query.LineUsageProcessItemListQueryVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 线用量工序明细 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
@Slf4j
@Service
public class LineUsageProcessItemServiceImpl implements LineUsageProcessItemService {


    @Resource
    private DataDeviceTypeClient dataDeviceTypeClient;

    @Resource
    private LineUsageProcessBiz lineUsageProcessBiz;
    @Resource
    private LineUsageProcessItemBiz lineUsageProcessItemBiz;

    /**
     * 参数校验结果
     */
    private record ProcessValidationResult(boolean shouldReturnEarly,
                                          List<LineUsageProcessItemListViewDto> earlyReturnResult,
                                           List<String> processNameList,
                                           String processNameStr) {
    }

    /**
     * 工序名称解析结果
     */
    private record ProcessNameParseResult(String deviceTypeName,
                                          String processName,
                                          BigDecimal dimensionSum,
                                          Integer plusSignNum,
                                          Integer dimensionMultiplier) {
    }

    /**
     * 尺寸解析结果
     */
    private record DimensionParseResult(BigDecimal sum, Integer plusSignNum) {
    }

    /**
     * 线程处理结果
     */
    private record ThreadsProcessResult(List<DeviceTypeThreadViewDto> faceThreads,
                                       List<DeviceTypeThreadViewDto> bottomThreads,
                                       int maxThreads) {}

    @Override
    public List<LineUsageProcessItemListViewDto> verifyAndConvert(List<LineUsageProcessItemListPostVo> convertPostVo) {
        // 参数校验和预处理
        ProcessValidationResult validation = preprocessAndValidate(convertPostVo);
        if (validation.shouldReturnEarly()) {
            return validation.earlyReturnResult();
        }

        // 解析工序名称
        ProcessNameParseResult nameParse = parseProcessNames(validation.processNameStr());

        // 查询和校验设备类型数据
        DataDeviceTypeViewDto deviceTypeView = queryAndValidateDeviceType(nameParse.deviceTypeName());

        // 处理线程数据
        ThreadsProcessResult threadsResult = processThreads(deviceTypeView.getThreads());

        // 生成工序明细记录
        List<LineUsageProcessItemListPostVo> processItems = generateProcessItems(
                convertPostVo, deviceTypeView, nameParse, threadsResult);

        // 最终转换和行合并处理
        return convertAndApplyMerging(processItems);
    }

    /**
     * 参数校验和预处理
     */
    private ProcessValidationResult preprocessAndValidate(List<LineUsageProcessItemListPostVo> convertPostVo) {
        /**
         * 工序名称示例1：平车模板缉转上级领 方角 5+45+5CM 1x1
         * 工序名称示例2：模板平车落前片上下筒 POLO衫 15CM 1x2
         *
         * 解析规则：
         *  空格拆分：三个空格 分割为四个字符串
         *  字符串1=设备类型名称
         *      示例1：平车模板缉转上级领
         *      示例2：模板平车落前片上下筒
         *  字符串2=工序名称
         *      示例1：反角
         *      示例2：POLO衫
         *  字符串3= 提取数字累加之和
         *      例如示例1结果是5+45+5 = 55；
         *      示例2结果是15
         *  字符串4= 提起数值乘积
         *      例如示例1结果是：1
         *      示例2结果是：2
         */

        // 步骤1: 参数校验 - 检查输入数据是否为空
        if (CollUtil.isEmpty(convertPostVo)) {
            return new ProcessValidationResult(true, List.of(), List.of(), null);
        }

        // 步骤2: 提取工序名称列表，过滤空值
        List<String> processNameList = convertPostVo.stream().map(LineUsageProcessItemListPostVo::getProcessName)
                .filter(StrUtil::isNotBlank)
                .toList();

        // 步骤3: 条件判断 - 只有当工序名称列表不为空且只有一个元素时才进行转换处理
        // 业务逻辑：前端请求的是一个工序，所以只需要处理一个车种
        // 如果条件不满足，直接转换返回，不做任何处理
        if (CollUtil.isEmpty(processNameList) || processNameList.size() != 1) {
            List<LineUsageProcessItemListViewDto> earlyResult = LineUsageProcessItemMapper.INSTANCE.convertPostVo2ListView(convertPostVo);
            return new ProcessValidationResult(true, earlyResult, processNameList, null);
        }

        String processNameStr = processNameList.get(0);
        return new ProcessValidationResult(false, List.of(), processNameList, processNameStr);
    }

    /**
     * 解析工序名称字符串 - 支持新业务逻辑的四段式解析
     *
     * 工序名称示例1：平车模板缉转上级领 方角 5+45+5CM 1x1
     * 工序名称示例2：模板平车落前片上下筒 POLO衫 15CM 1x2
     *
     * 解析规则：
     *  空格拆分：三个空格 分割为四个字符串
     *  字符串1=设备类型名称
     *      示例1：平车模板缉转上级领
     *      示例2：模板平车落前片上下筒
     *  字符串2=工序名称
     *      示例1：方角
     *      示例2：POLO衫
     *  字符串3= 提取数字累加之和
     *      例如示例1结果是5+45+5 = 55；
     *      示例2结果是15
     *  字符串4= 提取数值乘积
     *      例如示例1结果是：1
     *      示例2结果是：2
     */
    private ProcessNameParseResult parseProcessNames(String processNameStr) {
        // 尝试按新业务逻辑解析（四段式）
        String[] parts = processNameStr.split(" ");  // 空格分割

        if (parts.length == 4) {
            // 新业务逻辑：四段式解析
            String deviceTypeName = parts[0].trim();
            String processName = parts[1].trim();
            DimensionParseResult dimensionResult = parseDimensionSum(parts[2].trim());
            Integer dimensionMultiplier = parseDimensionMultiplier(parts[3].trim());

            // 从dimensionResult中获取数字和与加号数量
            BigDecimal dimensionSum = dimensionResult != null ? dimensionResult.sum() : null;
            Integer plusSignNum = dimensionResult != null ? dimensionResult.plusSignNum() : 0;

            return new ProcessNameParseResult(deviceTypeName, processName, dimensionSum, plusSignNum, dimensionMultiplier);
        } else {
            throw new ServiceException("请规范输入工序名称，例如：平车模板缉转上级领 方角 5+45+5CM 1x1");
        }
    }

    /**
     * 解析尺寸累加和与加号数量（如："5+45+5CM" -> DimensionParseResult(sum=55, plusSignNum=2)）
     */
    private DimensionParseResult parseDimensionSum(String dimensionStr) {
        try {
            // 移除CM等后缀
            String cleanStr = dimensionStr.replaceAll("[^0-9+]", "");
            if (CharSequenceUtil.isBlank(cleanStr)) {
                return null;
            }

            // 按加号分割
            String[] numbers = cleanStr.split("\\+");
            BigDecimal sum = BigDecimal.ZERO;

            for (String number : numbers) {
                if (CharSequenceUtil.isNotBlank(number.trim())) {
                    sum = sum.add(new BigDecimal(number.trim()));
                }
            }

            // 计算加号数量：如果有多个数字，加号数量为数字个数-1
            int plusSignNum = numbers.length > 1 ? numbers.length - 1 : 0;

            return new DimensionParseResult(sum, plusSignNum);
        } catch (NumberFormatException e) {
            log.warn("解析尺寸累加和失败: {}", dimensionStr, e);
            return null;
        }
    }

    /**
     * 解析尺寸乘数（如："1x1" -> 1, "1x2" -> 2）
     */
    private Integer parseDimensionMultiplier(String multiplierStr) {
        try {
            // 移除非数字和x字符
            String cleanStr = multiplierStr.replaceAll("[^0-9x]", "");
            if (CharSequenceUtil.isBlank(cleanStr)) {
                return null;
            }

            // 按x分割，取最后数字
            String[] parts = cleanStr.split("x");
            String lastNumber = parts[parts.length - 1].trim();

            return Integer.parseInt(lastNumber);
        } catch (NumberFormatException e) {
            log.warn("解析尺寸乘数失败: {}", multiplierStr, e);
            return null;
        }
    }

    /**
     * 根据设备类型简称查询设备类型数据并进行校验
     */
    private DataDeviceTypeViewDto queryAndValidateDeviceType(String deviceTypeName) {
        // 步骤5: 根据设备类型简称查询设备类型数据
        DataDeviceTypeViewDto deviceTypeView = dataDeviceTypeClient.queryDeviceTypeByModel(DataDeviceTypeQueryDto.builder()
                .shortName(deviceTypeName)
                .build());

        // 步骤6: 设备类型数据校验
        if (Objects.isNull(deviceTypeView)) {
            throw new ServiceException("未查询到设备类型数据");
        }
        if (CollUtil.isEmpty(deviceTypeView.getThreads())) {
            throw new ServiceException("匹配的设备类型未维护面线与底线");
        }

        return deviceTypeView;
    }

    /**
     * 处理线程数据 - 分离面线和底线，排序并计算最大数量
     */
    private ThreadsProcessResult processThreads(List<DeviceTypeThreadViewDto> threads) {
        // 步骤7: 分离面线和底线数据，并按排序字段排序
        List<DeviceTypeThreadViewDto> faceThreads = threads.stream()
                .filter(thread -> "face".equals(thread.getThreadType()))  // 筛选面线
                .sorted(Comparator.comparing(DeviceTypeThreadViewDto::getSort))  // 按排序字段排序
                .toList();
        List<DeviceTypeThreadViewDto> bottomThreads = threads.stream()
                .filter(thread -> "bottom".equals(thread.getThreadType()))  // 筛选底线
                .sorted(Comparator.comparing(DeviceTypeThreadViewDto::getSort))  // 按排序字段排序
                .toList();

        // 步骤8: 计算最大线程数量 - 决定生成多少条记录
        int maxThreads = Math.max(faceThreads.size(), bottomThreads.size());

        return new ThreadsProcessResult(faceThreads, bottomThreads, maxThreads);
    }

    /**
     * 生成工序明细记录 - 最复杂的逻辑部分
     */
    private List<LineUsageProcessItemListPostVo> generateProcessItems(
            List<LineUsageProcessItemListPostVo> convertPostVo,
            DataDeviceTypeViewDto deviceTypeView,
            ProcessNameParseResult nameParse,
            ThreadsProcessResult threadsResult) {

        // 步骤9: 准备基础数据 - 从第一条记录获取基础信息
        LineUsageProcessItemListPostVo first = convertPostVo.get(0);
        List<LineUsageProcessItemListPostVo> finalList = new ArrayList<>();

        // 步骤10: 按最大线程数量循环生成记录
        for (int i = 0; i < threadsResult.maxThreads(); i++) {
            // 获取当前位置的面线和底线数据（需要防止索引越界）
            DeviceTypeThreadViewDto faceThread = i < threadsResult.faceThreads().size()
                    ? threadsResult.faceThreads().get(i) : null;
            DeviceTypeThreadViewDto bottomThread = i < threadsResult.bottomThreads().size()
                    ? threadsResult.bottomThreads().get(i) : null;

            // 如果当前位置的面线和底线都为空，则跳过当前循环
            if (Objects.isNull(faceThread) && Objects.isNull(bottomThread)) {
                continue;
            }

            // 构建新的记录对象，保留基础信息
            LineUsageProcessItemListPostVo item = buildBaseItem(first);

            // 设置工序基础信息和线用量数据
            setProcessInfo(item, deviceTypeView, nameParse);
            setThreadUsageData(item, faceThread, bottomThread);

            finalList.add(item);
        }

        // 总长 原总长
        setTotalLengthData(finalList, threadsResult);

        return finalList;
    }

    private void setTotalLengthData(List<LineUsageProcessItemListPostVo> finalList, ThreadsProcessResult threadsResult) {
        List<DeviceTypeThreadViewDto> faceThreads = Optional.ofNullable(threadsResult.faceThreads).orElseGet(List::of);
        List<DeviceTypeThreadViewDto> bottomThreads = Optional.ofNullable(threadsResult.bottomThreads).orElseGet(List::of);

        Double faceTotalLength = faceThreads.stream()
                .filter(f -> Objects.nonNull(f.getCurrentUsage()))
                .mapToDouble(thread -> thread.getCurrentUsage().doubleValue())
                .sum();

        Double bottomTotalLength = bottomThreads.stream()
                .filter(f -> Objects.nonNull(f.getCurrentUsage()))
                .mapToDouble(thread -> thread.getCurrentUsage().doubleValue())
                .sum();

        Double faceOriginalLength = faceThreads.stream()
                .filter(f -> Objects.nonNull(f.getOriginalUsage()))
                .mapToDouble(thread -> thread.getOriginalUsage().doubleValue())
                .sum();
        Double bottomOriginalLength = bottomThreads.stream()
                .filter(f -> Objects.nonNull(f.getOriginalUsage()))
                .mapToDouble(thread -> thread.getOriginalUsage().doubleValue())
                .sum();

        finalList.forEach(item -> {
            item.setTotalLength(BigDecimal.valueOf(faceTotalLength + bottomTotalLength).setScale(2, RoundingMode.HALF_UP));
            item.setOriginalLength(BigDecimal.valueOf(faceOriginalLength + bottomOriginalLength).setScale(2, RoundingMode.HALF_UP));
        });
    }

    /**
     * 构建基础的记录对象
     */
    private LineUsageProcessItemListPostVo buildBaseItem(LineUsageProcessItemListPostVo template) {
        return LineUsageProcessItemListPostVo.builder()
                .id(template.getId())
                .lineUsageId(template.getLineUsageId())
                .lineUsageProcessId(template.getLineUsageProcessId())
                .lineUsageProcessItemId(template.getLineUsageProcessItemId())
                .modelId(template.getModelId())
                .modelCode(template.getModelCode())
                .deviceTypeId(template.getDeviceTypeId())
                .workshop(template.getWorkshop())
                .component(template.getComponent())
                .workshopName(template.getWorkshopName())
                .componentName(template.getComponentName())
                .build();
    }

    /**
     * 设置工序基础信息
     */
    private void setProcessInfo(LineUsageProcessItemListPostVo item,
                               DataDeviceTypeViewDto deviceTypeView,
                               ProcessNameParseResult nameParse) {
        // 步骤11: 设置工序基础信息
        item.setProcessName(nameParse.processName());
        item.setDeviceTypeId(deviceTypeView.getId());
        item.setDeviceTypeName(nameParse.deviceTypeName());

        // 步骤12: 设置设备类型的通用信息
        item.setStitchType(deviceTypeView.getStitchType());
        item.setStitchLength(BigDecimal.TEN);  // 默认针迹长度设置为10

        /**
         * 车缝长度
         * 1. 正常车重：={工序名称中第一个空格之后的所有数字之和+10*（1+“+”数量）}*倍率
         * 2. 车种=打枣车：40*倍率
         */
        if ("打枣车".equals(deviceTypeView.getShortName())) {
            item.setStitchLength(BigDecimal.valueOf(40).multiply(BigDecimal.valueOf(nameParse.dimensionMultiplier)));
        } else {
            // 加号数量+1
            int plusSignNum = nameParse.plusSignNum() + 1;
            // 数字之和 + 10
            BigDecimal baseNum = nameParse.dimensionSum.add(BigDecimal.TEN);
            item.setStitchLength(baseNum.multiply(BigDecimal.valueOf(plusSignNum)).multiply(BigDecimal.valueOf(nameParse.dimensionMultiplier)));
        }
    }

    /**
     * 计算并设置线用量数据
     */
    private void setThreadUsageData(LineUsageProcessItemListPostVo item,
                                   DeviceTypeThreadViewDto faceThread,
                                   DeviceTypeThreadViewDto bottomThread) {
        // 步骤13: 计算线用量数据
        if (Objects.nonNull(faceThread) && Objects.nonNull(bottomThread)) {
            // 面线和底线都存在的情况

            item.setFaceLength(faceThread.getCurrentUsage());
            item.setBottomLength(bottomThread.getCurrentUsage());
        } else if (Objects.nonNull(faceThread)) {
            // 只有面线的情况

            item.setFaceLength(faceThread.getCurrentUsage());
        } else {
            // 只有底线的情况
            item.setBottomLength(bottomThread.getCurrentUsage());
        }
    }

    /**
     * 数据类型转换和行合并处理
     */
    private List<LineUsageProcessItemListViewDto> convertAndApplyMerging(List<LineUsageProcessItemListPostVo> processItems) {
        // 步骤14: 数据类型转换 - 将处理后的数据转换为最终的视图对象
        List<LineUsageProcessItemListViewDto> resultList = LineUsageProcessItemMapper.INSTANCE.convertPostVo2ListView(processItems);

        // 步骤15: 行合并处理 - 应用行合并逻辑，使相同工序的数据在表格中合并显示
        return applyRowMerging(resultList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveItemList(List<LineUsageProcessItemListPostVo> saveVoList) {
        if (CollUtil.isEmpty(saveVoList)) {
            throw new ServiceException("保存数据不能为空");
        }

        LineUsageProcessItemListPostVo saveVo = saveVoList.get(0);
        if (CharSequenceUtil.isBlank(saveVo.getLineUsageId())) {
            throw new ServiceException("线用量ID不能为空");
        }

        String lineUsageProcessId = CharSequenceUtil.isNotBlank(saveVo.getLineUsageProcessId()) ? saveVo.getLineUsageProcessId()
                : IdUtil.getSnowflakeNextIdStr();
        lineUsageProcessBiz.saveOrUpdate(LineUsageProcess.builder()
                .id(lineUsageProcessId)
                .lineUsageId(saveVo.getLineUsageId())
                .modelId(saveVo.getModelId())
                .modelCode(saveVo.getModelCode())
                .processName(saveVo.getProcessName())
                .deviceTypeId(saveVo.getDeviceTypeId())
                .deviceTypeName(saveVo.getDeviceTypeName())
                .workshop(saveVo.getWorkshop())
                .workshopName(saveVo.getWorkshopName())
                .component(saveVo.getComponent())
                .componentName(saveVo.getComponentName())
                .stitchType(saveVo.getStitchType())
                .stitchLength(saveVo.getStitchLength())
                .totalLength(saveVo.getTotalLength())
                .originalLength(saveVo.getOriginalLength())
                .build());

        List<LineUsageProcessItem> items = lineUsageProcessItemBiz.queryList(LineUsageProcessItemQueryDto.builder()
                .lineUsageProcessId(lineUsageProcessId)
                .build());
        if (CollUtil.isNotEmpty(items)) {
            lineUsageProcessItemBiz.removeBatchByIds(items);
        }

        List<LineUsageProcessItem> processItems = saveVoList.stream().map(vo -> LineUsageProcessItem.builder()
                .lineUsageId(vo.getLineUsageId())
                .lineUsageProcessId(lineUsageProcessId)
                .faceLength(vo.getFaceLength())
                .faceColour(vo.getFaceColour())
                .faceMaterialType(vo.getFaceMaterialType())
                .bottomLength(vo.getBottomLength())
                .bottomColour(vo.getBottomColour())
                .bottomMaterialType(vo.getBottomMaterialType())
                .build()).toList();
        return lineUsageProcessItemBiz.saveBatch(processItems);
    }

    /**
     * 查询线用量工序明细列表（不分页）
     *
     * @param queryLineUsageProcessItemDto 查询线用量工序明细dto
     * @return 线用量工序明细列表
     */
    @Override
    public List<LineUsageProcessItemListViewDto> queryItemList(LineUsageProcessItemListQueryVo queryLineUsageProcessItemDto) {
        List<String> lineUsageProcessIdList = new ArrayList<>();
        if (CharSequenceUtil.isNotBlank(queryLineUsageProcessItemDto.getLikeProcessName())
                || CharSequenceUtil.isNotBlank(queryLineUsageProcessItemDto.getWorkshop())) {
            List<LineUsageProcess> processList = lineUsageProcessBiz.queryList(LineUsageProcessQueryDto.builder()
                    .likeProcessName(queryLineUsageProcessItemDto.getLikeProcessName())
                    .workshop(queryLineUsageProcessItemDto.getWorkshop())
                    .build());
            if (CollUtil.isEmpty(processList)) {
                return new ArrayList<>();
            } else {
                lineUsageProcessIdList.addAll(processList.stream().map(LineUsageProcess::getId).toList());
            }
        }

        LineUsageProcessItemQueryDto itemQueryDto = new LineUsageProcessItemQueryDto();
        itemQueryDto.setLineUsageId(queryLineUsageProcessItemDto.getLineUsageId());
        itemQueryDto.setLineUsageProcessIdList(lineUsageProcessIdList);
        List<LineUsageProcessItem> itemList = lineUsageProcessItemBiz.queryList(itemQueryDto);
        if (CollUtil.isEmpty(itemList)) {
            return new ArrayList<>();
        }

        List<String> processIdList = itemList.stream().map(LineUsageProcessItem::getLineUsageProcessId).distinct().toList();

        List<LineUsageProcessItemViewDto> itemViewList = LineUsageProcessItemMapper.INSTANCE.entityList2ViewDtoList(itemList);
        List<LineUsageProcess> processList = lineUsageProcessBiz.listByIds(processIdList);
        Map<String, LineUsageProcess> processMap = Optional.ofNullable(processList).orElseGet(List::of).stream()
                .collect(Collectors.toMap(LineUsageProcess::getId, v -> v));

        return this.lineUsageProcessItemPageHandle(processMap, itemViewList);
    }

    /**
     * 处理线用量工序明细列表的行合并逻辑
     *
     * @param processMap 工序信息Map
     * @param itemViewList 工序明细视图列表
     * @return 处理后的列表视图
     */
    private List<LineUsageProcessItemListViewDto> lineUsageProcessItemPageHandle(Map<String, LineUsageProcess> processMap, List<LineUsageProcessItemViewDto> itemViewList) {
        if (CollUtil.isEmpty(itemViewList)) {
            return List.of();
        }

        // 数据转换：将 LineUsageProcessItemViewDto 转换为 LineUsageProcessItemListViewDto
        List<LineUsageProcessItemListViewDto> resList = itemViewList.stream().map(viewDto -> {
            LineUsageProcess process = processMap.get(viewDto.getLineUsageProcessId());
            return LineUsageProcessItemListViewDto.builder()
                    .id(viewDto.getId())
                    .lineUsageId(viewDto.getLineUsageId())
                    .lineUsageProcessId(viewDto.getLineUsageProcessId())
                    .lineUsageProcessItemId(viewDto.getId())
                    .modelId(process != null ? process.getModelId() : null)
                    .modelCode(process != null ? process.getModelCode() : null)
                    .deviceTypeId(process != null ? process.getDeviceTypeId() : null)
                    .workshop(process != null ? process.getWorkshop() : null)
                    .component(process != null ? process.getComponent() : null)
                    .processName(process != null ? process.getProcessName() : null)
                    .deviceTypeName(process != null ? process.getDeviceTypeName() : null)
                    .workshopName(process != null ? process.getWorkshopName() : null)
                    .componentName(process != null ? process.getComponentName() : null)
                    .stitchType(process != null ? process.getStitchType() : null)
                    .stitchLength(process != null ? process.getStitchLength() : null)
                    .totalLength(process != null ? process.getTotalLength() : null)
                    .originalLength(process != null ? process.getOriginalLength() : null)
                    .faceLength(viewDto.getFaceLength())
                    .faceColour(viewDto.getFaceColour())
                    .faceMaterialType(viewDto.getFaceMaterialType())
                    .bottomLength(viewDto.getBottomLength())
                    .bottomColour(viewDto.getBottomColour())
                    .bottomMaterialType(viewDto.getBottomMaterialType())
                    .build();
        }).toList();

        // 应用行合并处理
        return processRowMerging(resList);
    }

    /**
     * 通用的行合并处理方法，用于处理线用量工序明细列表的行合并逻辑
     * 核心逻辑：将相同工序的数据进行行合并，在表格显示时实现单元格合并效果
     *
     * @param list 待处理的数据列表
     * @return 行合并配置后的数据列表
     */
    private List<LineUsageProcessItemListViewDto> processRowMerging(List<LineUsageProcessItemListViewDto> list) {
        // 步骤1: 空值检查
        if (CollUtil.isEmpty(list)) {
            return List.of();
        }

        // 步骤2: 数据分组 - 按工序ID或工序名称分组，确保相同工序的数据被分到同一组
        Map<String, List<LineUsageProcessItemListViewDto>> groupMap = list.stream()
                .collect(Collectors.groupingBy(item -> {
                    // 分组策略：优先使用工序ID（更精确），如果没有则使用工序名称作为分组依据
                    return CharSequenceUtil.isNotBlank(item.getLineUsageProcessId())
                            ? item.getLineUsageProcessId()
                            : item.getProcessName();
                }));

        // 步骤3: 遍历每个分组，设置行合并配置
        for (Map.Entry<String, List<LineUsageProcessItemListViewDto>> entry : groupMap.entrySet()) {

            List<LineUsageProcessItemListViewDto> groupList = entry.getValue();
            int size = groupList.size();  // 当前组内的记录数量

            // 步骤4: 为每组的第一条记录设置合并单元格配置（rowSpan = 组内记录数）
            if (!groupList.isEmpty()) {
                LineUsageProcessItemListViewDto first = groupList.get(0);
                // 为所有需要合并的字段设置相同的rowSpan配置
                first.setAction_cellConfig(getCellConfig(size));
                first.setBtn_cellConfig(getCellConfig(size));
                first.setProcessName_cellConfig(getCellConfig(size));
                first.setDeviceTypeName_cellConfig(getCellConfig(size));
                first.setWorkshopName_cellConfig(getCellConfig(size));
                first.setComponentName_cellConfig(getCellConfig(size));
                first.setStitchType_cellConfig(getCellConfig(size));
                first.setStitchLength_cellConfig(getCellConfig(size));
                first.setTotalLength_cellConfig(getCellConfig(size));
                first.setOriginalLength_cellConfig(getCellConfig(size));
            }

            // 为组内其他记录设置rowSpan为0
            for (int i = 1; i < groupList.size(); i++) {
                LineUsageProcessItemListViewDto current = groupList.get(i);
                if (CharSequenceUtil.isAllBlank(current.getFaceColour(), current.getFaceMaterialType()) && Objects.isNull(current.getFaceLength())) {
                    current.setFaceColour_cellConfig(getCellConfig(false));
                    current.setFaceLength_cellConfig(getCellConfig(false));
                    current.setFaceMaterialType_cellConfig(getCellConfig(false));
                }
                if (CharSequenceUtil.isAllBlank(current.getBottomColour(), current.getBottomMaterialType()) && Objects.isNull(current.getBottomLength())) {
                    current.setBottomColour_cellConfig(getCellConfig(false));
                    current.setBottomLength_cellConfig(getCellConfig(false));
                    current.setBottomMaterialType_cellConfig(getCellConfig(false));
                }
            }
        }

        // 步骤5: 返回设置好行合并配置的数据列表
        return list;
    }

    /**
     * 应用行合并处理，参考 lineUsageProcessItemPageHandle 方法实现
     * 核心逻辑：将相同工序的数据进行行合并，在表格显示时实现单元格合并效果
     *
     * @param list 待处理的数据列表
     * @return 行合并配置后的数据列表
     */
    private List<LineUsageProcessItemListViewDto> applyRowMerging(List<LineUsageProcessItemListViewDto> list) {
        return processRowMerging(list);
    }

    /**
     * 获取单元格配置，用于前端表格的行合并功能
     * <p>
     * 行合并原理说明：
     * - rowSpan > 0: 表示该单元格占据的行数，通常设置为组内记录数量
     * - rowSpan = 0: 表示该单元格被上一行的对应单元格合并，不显示
     * - rowSpan = 1: 表示该单元格正常显示，不合并
     * <p>
     * 使用示例：
     * - 第一行：rowSpan = 3，表示该单元格向下合并3行（包括当前行）
     * - 第二、三行：rowSpan = 0，表示这些行的对应单元格被第一行合并
     *
     * @param rowSpan 行合并数
     * @return 包含rowSpan配置的Map对象，供前端表格组件使用
     */
    private Object getCellConfig(int rowSpan) {
        // 创建配置Map，用于存储单元格的合并属性
        Map<String, Integer> config = new HashMap<>();

        // 设置rowSpan属性，控制单元格的垂直合并行为
        config.put("rowSpan", rowSpan);

        // 返回配置对象，前端表格组件会根据此配置进行单元格合并渲染
        return config;
    }

    private Object getCellConfig(Boolean isEdit) {
        Map<String, Boolean> config = new HashMap<>();

        config.put("isEdit", isEdit);

        return config;
    }
}
