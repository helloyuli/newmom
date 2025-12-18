package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.dto.ModelJumpYardSizeHeaderDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardQueryDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeDetailQueryDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeQueryDto;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.service.ModelJumpYardService;
import com.cnatii.mom.pdm.utils.ModelJumpYardSyncUtil;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSettingPostVo;
import com.cnatii.mom.pdm.vo.output.ModelJumpYardSettingGetVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 跳码配置主表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Slf4j
@Service
public class ModelJumpYardServiceImpl implements ModelJumpYardService {

    // 常量定义
    private static final String CLOTHING_TYPE_UNIVERSAL = "3";
    private static final String COLUMN_JUMP_YARD_SIZE_ID = "id";
    private static final String COLUMN_MEASUREMENT_METHOD = "measurementMethhod";
    private static final String COLUMN_PART_CODE = "partCode";
    private static final String COLUMN_CLOTHING_TYPE = "udClothingDictionaryDetailCode";
    private static final String TITLE_MEASUREMENT_METHOD = "度量方法";
    private static final String TITLE_PART_CODE = "部位代码";
    private static final String TITLE_CLOTHING_TYPE = "上下装";
    private static final String VALUE_TYPE_TEXT = "text";
    private static final String VALUE_TYPE_SELECT = "select";

    @Resource
    private ModelJumpYardSyncUtil modelJumpYardSyncUtil;
    @Resource
    private ProductModelClient productModelClient;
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ModelJumpYardSettingGetVo settingQuery(String modelId) {
        // 1. 参数验证
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款式ID不能为空");
        }

        // 2. 查询必要数据
        QueryResult queryResult = queryRequiredData(modelId);

        // 3. 构建表头
        List<ModelJumpYardSizeHeaderDto> columns = buildSizeHeader(queryResult.modelViewDto, queryResult.sizeList);

        // 4. 构建数据行
        List<Map<String, Object>> dataRows = buildSizeDataRowsMap(queryResult);

        // 5. 构建基础尺码下拉选项
        List<ModelJumpYardSettingGetVo.SelectOption> baseSizeSelectOption = queryResult.sizeList.stream()
                .map(size -> ModelJumpYardSettingGetVo.SelectOption.builder()
                        .name(size.getName())
                        .code(size.getId())
                        .build())
                .collect(Collectors.toList());

        // 6. 构建返回结果
        return ModelJumpYardSettingGetVo.builder()
                .jumpYardId(queryResult.modelJumpYard.getId())
                .baseSizeId(queryResult.modelJumpYard.getBaseSizeId())
                .baseSizeLabel(queryResult.modelJumpYard.getBaseSizeLabel())
                .baseSizeSelectOption(baseSizeSelectOption)
                .columns(columns)
                .dataRows(dataRows)
                .build();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean settingSave(ModelJumpYardSettingPostVo settingPostVo) {
        // 1. 参数验证和数据准备
        ModelJumpYard modelJumpYard = validateModelJumpYardExists(settingPostVo.getJumpYardId());
        DataSizeViewDto baseSize = validateSizeExists(modelJumpYard.getBaseSizeId());
        List<DataSizeViewDto> sortedSizeList = getSortedSizeList(baseSize);
        ModelViewDto modelViewDto = productModelClient.queryById(modelJumpYard.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("没有查询到款式数据");
        }

        boolean needClothingType = hasClothingType(modelViewDto);

        // 2. 转换前端数据为实体结构
        ModelSettingDataContainer dataContainer = convertToEntityStructure(
                settingPostVo.getDataRows(), modelJumpYard, sortedSizeList, needClothingType, settingPostVo.getBaseSizeLabel());

        // 3. 获取现有数据
        ModelExistingDataContainer existingData = getExistingData(modelJumpYard.getId());

        // 4. 计算数据差异（新增、更新、删除）
        ModelDataDiffResult diffResult = calculateDataDiff(dataContainer, existingData);

        // 5. 执行数据库操作
        executeDataOperations(modelViewDto, diffResult, existingData);

        // 6. 更新主表基础尺码信息
        updateModelJumpYardBaseSize(modelJumpYard, settingPostVo.getBaseSizeId(), settingPostVo.getBaseSizeLabel());

        return true;
    }

    @Override
    public ObjectNode calculateModelSizeRow(String param) {
        // 1. 参数解析
        ObjectNode jsonParam;
        try {
            jsonParam = JsonUtils.parseObject(param, ObjectNode.class);
            if (jsonParam == null) {
                return JsonUtils.createJson(); // Return empty object if parsing fails
            }
        } catch (Exception e) {
            log.error("解析参数param为ObjectNode时失败: {}", param, e);
            return JsonUtils.createJson();
        }

        // 2. 基础验证和数据查询
        CalculateParams calculateParams = parseAndValidateCalculateParams(jsonParam);

        // 3. 查询并验证跳码配置
        ModelJumpYard modelJumpYard = queryAndValidateJumpYardConfig(calculateParams.modelViewDto());
        if (modelJumpYard == null) {
            return jsonParam;
        }

        // 4. 查询并验证尺码组数据
        SizeGroupData sizeGroupData = queryAndValidateSizeGroupData(calculateParams.modelSizeGroupId());
        if (sizeGroupData == null) {
            return jsonParam;
        }

        // 5. 查询并验证跳码详情
        List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList = queryAndValidateJumpYardSizeDetails(modelJumpYard, sizeGroupData.modelJumpYardSize());
        if (modelJumpYardSizeDetailList == null) {
            return jsonParam;
        }

        // 6. 准备计算数据
        JumpYardCalculationData calculationData = prepareJumpYardCalculationData(
                calculateParams.jsonParam(), modelJumpYard, modelJumpYardSizeDetailList);
        if (calculationData == null) {
            return jsonParam;
        }

        // 7. 计算并设置尺码值
        calculateAndSetSizeValues(calculateParams.jsonParam(), calculationData);

        return jsonParam;
    }

    @Override
    public void calculateModelSize(String modelId, ObjectNode objectNode) {
        try {
            // 1. 参数解析和基础验证 - 参考calculate方法
            ModelSizeTableParams tableParams = parseAndValidateModelSizeTableParams(modelId, objectNode);
            if (tableParams == null) {
                return;
            }

            // 2. 查询并验证跳码配置 - 参考calculate方法
            ModelJumpYard modelJumpYard = queryAndValidateJumpYardConfig(tableParams.modelViewDto());
            if (modelJumpYard == null) {
                return;
            }

            // 3. 计算并设置表格数据 - 核心计算逻辑
            calculateAndSetTableSizeValues(objectNode, tableParams, modelJumpYard);

        } catch (Exception e) {
            log.error("calculateModelSize error: {}", e.getMessage(), e);
            // 计算异常时不影响原有数据返回
        }
    }

    @Override
    public void syncAddModelJumpYardSetting(ModelSizeGroup groupDetail, List<ModelSizeGroupDetail> sizeGroupDetailData) {
        modelJumpYardSyncUtil.syncAddModelJumpYardSetting(groupDetail, sizeGroupDetailData);
    }

    @Override
    public void syncDelModelJumpYardSetting(String modelId, String modelSizeGroupId) {
        modelJumpYardSyncUtil.syncDelModelJumpYardSetting(modelId, modelSizeGroupId);
    }

    /**
     * 解析和验证款式尺寸表格参数
     * 参考calculate方法的parseAndValidateCalculateParams
     * 采用JSON字符串转换方法解决putPOJO导致的类型问题
     */
    private ModelSizeTableParams parseAndValidateModelSizeTableParams(String modelId, ObjectNode objectNode) {
        if (StrUtil.isBlank(modelId)) {
            log.debug("款式ID为空，跳过跳码计算");
            return null;
        }

        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            log.debug("款式信息不存在");
            return null;
        }

        try {
            // 方法1: JSON字符串转换法 - 将整个ObjectNode重新序列化并解析
            String jsonString = JsonUtils.toJsonString(objectNode);
            ObjectNode normalizedObjectNode = JsonUtils.parseObject(jsonString, ObjectNode.class);

            if (normalizedObjectNode == null || !normalizedObjectNode.has("tableConfig")) {
                log.debug("重新解析后未找到tableConfig节点");
                return null;
            }

            JsonNode tableConfigNode = normalizedObjectNode.get("tableConfig");
            if (!tableConfigNode.isObject()) {
                log.debug("重新解析后tableConfig节点不是Object类型");
                return null;
            }

            ObjectNode tableConfig = (ObjectNode) tableConfigNode;
            if (!tableConfig.has("dataSource")) {
                log.debug("重新解析后未找到dataSource节点");
                return null;
            }

            JsonNode dataSourceNode = tableConfig.get("dataSource");
            if (!dataSourceNode.isArray()) {
                log.debug("重新解析后dataSource节点不是数组格式");
                return null;
            }

            List<ModelSizeGroupDetail> modelSizeGroupDetailList = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(modelId).build());
            List<String> modelSizeLabelList = Optional.ofNullable(modelSizeGroupDetailList).orElse(List.of()).stream()
                    .map(ModelSizeGroupDetail::getModelSize).distinct().toList();

            // 使用重新解析后的节点
            return new ModelSizeTableParams(
                    normalizedObjectNode,
                    modelViewDto,
                    (ArrayNode) dataSourceNode,
                    modelSizeLabelList
            );

        } catch (Exception e) {
            log.error("解析ObjectNode时发生异常: {}", e.getMessage(), e);
            return null;
        }
    }


    /**
     * 计算并设置表格尺码值
     * 核心计算逻辑，参考calculate方法的calculateAndSetSizeValues
     */
    private void calculateAndSetTableSizeValues(ObjectNode objectNode, ModelSizeTableParams tableParams,
                                                ModelJumpYard modelJumpYard) {
        // 获取基础码标签，用于后续样式设置
        String baseSizeLabel = modelJumpYard.getBaseSizeLabel();

        // 为基础码列的表头设置样式
        applyBaseSizeHeaderStyle(tableParams.objectNode(), baseSizeLabel, tableParams.modelSizeSizeLabelList);

        // 统一从归一化节点回写（包含列头、基础码单元格、差异单元格样式）
        JsonNode modifiedTableConfig = tableParams.objectNode().get("tableConfig");
        objectNode.set("tableConfig", modifiedTableConfig);
    }

    /**
     * 为基础码列的表头应用样式
     *
     * @param objectNode         完整的对象节点
     * @param baseSizeLabel      基础码标签
     * @param modelSizeLabelList 模型尺寸组ID到模型尺寸列表的映射
     */
    private void applyBaseSizeHeaderStyle(ObjectNode objectNode, String baseSizeLabel, List<String> modelSizeLabelList) {
        try {
            // 这里传入的 objectNode 已是归一化后的节点（来自 parseAndValidateModelSizeTableParams）
            if (objectNode == null || !objectNode.has("tableConfig")) {
                return;
            }

            JsonNode tableConfigNode = objectNode.get("tableConfig");
            if (!tableConfigNode.isObject()) {
                return;
            }

            ObjectNode tableConfig = (ObjectNode) tableConfigNode;
            if (!tableConfig.has("columns")) {
                return;
            }

            JsonNode columnsNode = tableConfig.get("columns");
            if (!columnsNode.isArray()) {
                return;
            }

            ArrayNode columnsArray = (ArrayNode) columnsNode;

            // 遍历所有列，找到基础码列并设置表头样式（就地修改，不替换 tableConfig）
            for (int i = 0; i < columnsArray.size(); i++) {
                JsonNode columnNode = columnsArray.get(i);
                if (!columnNode.isObject()) {
                    continue;
                }

                ObjectNode columnObjectNode = (ObjectNode) columnNode;
                JsonNode dataIndexNode = columnObjectNode.get("dataIndex");
                if (dataIndexNode == null || !dataIndexNode.isTextual()) {
                    continue;
                }

                String dataIndex = dataIndexNode.asText();
                if (baseSizeLabel.equals(dataIndex)) {
                    ObjectNode headerStyleConfig = JsonUtils.createJson();
                    headerStyleConfig.put("backgroundColor", "#5c87e180");
                    columnObjectNode.set("headerStyle", headerStyleConfig);
                    columnObjectNode.put("valueType", "custom_dight");
                } else if (modelSizeLabelList.contains(dataIndex)) {
                    ObjectNode headerStyleConfig = JsonUtils.createJson();
                    headerStyleConfig.put("backgroundColor", "#ffe3fe80");
                    columnObjectNode.set("cellStyle", headerStyleConfig);
                    columnObjectNode.put("onBlueCellStyle", true);
                    columnObjectNode.put("valueType", "text");
                }
            }
        } catch (Exception e) {
            log.error("应用表头样式时发生异常: {}", e.getMessage(), e);
        }
    }

    /**
     * 为差异单元格应用粉色背景样式
     *
     * @param rowNode   行节点
     * @param sizeLabel 尺码标签
     */
    private void applyDifferenceCellStyle(ObjectNode rowNode, String sizeLabel) {
        // 检查行节点是否存在对应的尺码列
        if (!rowNode.has(sizeLabel)) {
            return;
        }

        // 设置差异单元格样式（粉色背景）
        ObjectNode cellConfig = JsonUtils.createJson();
        ObjectNode styleConfig = JsonUtils.createJson();
        styleConfig.put("backgroundColor", "#ffe3fe80");
        cellConfig.set("style", styleConfig);

        // 确保样式配置使用正确的键名：sizeLabel + "_cellConfig"
        String cellConfigKey = sizeLabel + "_cellConfig";
        rowNode.set(cellConfigKey, cellConfig);
    }

    /**
     * 款式尺寸表格参数容器
     * 参考CalculateParams记录类
     */
    private record ModelSizeTableParams(
            ObjectNode objectNode,
            ModelViewDto modelViewDto,
            ArrayNode dataSourceNode,
            List<String> modelSizeSizeLabelList
    ) {
    }

    /**
     * 参数解析和基础验证
     */
    private CalculateParams parseAndValidateCalculateParams(ObjectNode jsonParam) {
        String modelId = jsonParam.path("modelId").asText();
        String modelSizeGroupId = jsonParam.path("id").asText();

        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("款式信息不存在");
        }

        return new CalculateParams(jsonParam, modelViewDto, modelSizeGroupId);
    }

    /**
     * 查询并验证跳码配置
     */
    private ModelJumpYard queryAndValidateJumpYardConfig(ModelViewDto modelViewDto) {
        ModelJumpYard modelJumpYard = modelJumpYardBiz.queryByModel(
                ModelJumpYardQueryDto.builder().modelId(modelViewDto.getId()).build());
        if (modelJumpYard == null) {
            return null;
        }

        List<ModelJumpYardSize> modelJumpYardSizeList = modelJumpYardSizeBiz.queryList(
                ModelJumpYardSizeQueryDto.builder().jumpYardId(modelJumpYard.getId()).build());
        if (CollectionUtil.isEmpty(modelJumpYardSizeList)) {
            return null;
        }

        return modelJumpYard;
    }

    /**
     * 查询并验证尺码组数据
     */
    private SizeGroupData queryAndValidateSizeGroupData(String modelSizeGroupId) {
        ModelSizeGroup modelSizeGroup = modelSizeGroupBiz.queryById(modelSizeGroupId);
        if (ObjUtil.isNull(modelSizeGroup)) {
            return null;
        }

        ModelJumpYardSize modelJumpYardSize = modelJumpYardSizeBiz.queryByModel(
                ModelJumpYardSizeQueryDto.builder().modelSizeGroupId(modelSizeGroupId).build());
        if (ObjUtil.isNull(modelJumpYardSize)) {
            return null;
        }

        return new SizeGroupData(modelSizeGroup, modelJumpYardSize);
    }

    /**
     * 查询并验证跳码详情
     */
    private List<ModelJumpYardSizeDetail> queryAndValidateJumpYardSizeDetails(ModelJumpYard modelJumpYard, ModelJumpYardSize modelJumpYardSize) {
        List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList = modelJumpYardSizeDetailBiz.queryList(
                ModelJumpYardSizeDetailQueryDto.builder()
                        .jumpYardId(modelJumpYard.getId())
                        .jumpYardSizeId(modelJumpYardSize.getId())
                        .build());
        if (ObjUtil.isNull(modelJumpYardSizeDetailList)) {
            log.debug("未查询到款式跳码配置信息详情");
            return null;
        }
        return modelJumpYardSizeDetailList;
    }

    /**
     * 准备跳码计算数据
     */
    private JumpYardCalculationData prepareJumpYardCalculationData(ObjectNode jsonParam, ModelJumpYard modelJumpYard, List<ModelJumpYardSizeDetail> modelJumpYardSizeDetailList) {
        List<String> sizeLabelList = modelJumpYardSizeDetailList.stream()
                .sorted(Comparator.comparingInt(ModelJumpYardSizeDetail::getSortNum))
                .map(ModelJumpYardSizeDetail::getSizeLabel)
                .toList();

        List<String> jumpYardSizeValues = modelJumpYardSizeDetailList.stream()
                .sorted(Comparator.comparingInt(ModelJumpYardSizeDetail::getSortNum))
                .map(ModelJumpYardSizeDetail::getSizeData)
                .toList();

        int baseSizeIndex = sizeLabelList.indexOf(modelJumpYard.getBaseSizeLabel());

        // 获取基础码的实际输入值
        String baseSizeInputVal = jsonParam.path(modelJumpYard.getBaseSizeLabel()).asText();
        if (!NumberUtil.isNumber(baseSizeInputVal)) {
            log.debug("基础码输入值不是数字");
            return null;
        }
        Double baseSizeInputValDouble = Convert.toDouble(baseSizeInputVal);

        return new JumpYardCalculationData(sizeLabelList, jumpYardSizeValues, baseSizeIndex, baseSizeInputValDouble);
    }

    /**
     * 计算并设置尺码值
     * 调整后逻辑：根据传入的基础码值，计算其他尺码的新值 用新值覆盖旧值。
     */
    private void calculateAndSetSizeValues(ObjectNode jsonParam, JumpYardCalculationData calculationData) {
        for (int i = 0; i < calculationData.sizeLabelList().size(); i++) {
            String sizeLabel = calculationData.sizeLabelList().get(i);

            // 跳过基础码列，基础码是计算的基准，其值由用户输入决定，不在此处修改
            if (i == calculationData.baseSizeIndex()) {
                continue;
            }

            String ignoreLabel = sizeLabel + "_cellConfig";
            if (jsonParam.has(ignoreLabel)) {
                // 忽略此列 : 有此标记尺码不参与计算
                continue;
            }

            // 根据基础码的实际输入值，计算当前尺码的新值
            double calculatedValue = calculateJumpYardNumericValue(
                    i, calculationData.baseSizeIndex(), calculationData.jumpYardSizeValues(), calculationData.baseSizeInputValDouble());

            // 使用计算出的新值覆盖jsonParam中的旧值
            jsonParam.put(sizeLabel, calculatedValue);
        }
    }

    /**
     * 计算参数容器
     */
    private record CalculateParams(
            ObjectNode jsonParam,
            ModelViewDto modelViewDto,
            String modelSizeGroupId
    ) {
    }

    /**
     * 尺码组数据容器
     */
    private record SizeGroupData(
            ModelSizeGroup modelSizeGroup,
            ModelJumpYardSize modelJumpYardSize
    ) {
    }

    /**
     * 跳码计算数据容器
     */
    private record JumpYardCalculationData(
            List<String> sizeLabelList,
            List<String> jumpYardSizeValues,
            int baseSizeIndex,
            Double baseSizeInputValDouble
    ) {
    }

    @Override
    public void syncJumpYardSetting(ModelViewDto modelViewDto) {
        modelJumpYardSyncUtil.syncJumpYardSetting(modelViewDto);
    }


    /**
     * 查询必要数据
     */
    private QueryResult queryRequiredData(String modelId) {
        // 获取模型信息
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("未找到对应的款式");
        }
        // 查询跳码配置主表
        ModelJumpYard modelJumpYard = modelJumpYardBiz.queryByModel(ModelJumpYardQueryDto.builder().modelId(modelId).build());
        if (modelJumpYard == null) {
            throw new ServiceException("未找到对应的跳码配置");
        }

        Map<String, DataSizeViewDto> dataSizeViewDtoMap = dataSizeClient.queryMapByIds(List.of(modelJumpYard.getBaseSizeId()));
        if (dataSizeViewDtoMap == null || dataSizeViewDtoMap.isEmpty() || dataSizeViewDtoMap.get(modelJumpYard.getBaseSizeId()) == null) {
            throw new ServiceException("未找到对应的基础尺码");
        }

        DataSizeViewDto baseSize = dataSizeViewDtoMap.get(modelJumpYard.getBaseSizeId());

        // 查询尺码列表 过滤特码
        List<DataSizeViewDto> dataSizeViewList = dataSizeClient.querySizeList(DataSizeQueryDto.builder().sizeType(baseSize.getSizeType()).specialFlag(0).build());

        // 查询跳码配置基础码表
        List<ModelJumpYardSize> yardSizeList = modelJumpYardSizeBiz.queryList(ModelJumpYardSizeQueryDto.builder().jumpYardId(modelJumpYard.getId()).build());


        // 查询跳码配置基础码详情表
        List<ModelJumpYardSizeDetail> allDetails = modelJumpYardSizeDetailBiz.queryList(ModelJumpYardSizeDetailQueryDto.builder().jumpYardId(modelJumpYard.getId()).build());

        List<String> dataSizeLabel = allDetails.stream().map(ModelJumpYardSizeDetail::getSizeLabel).distinct().toList();

        return new QueryResult(
                modelViewDto,
                modelJumpYard,
                dataSizeViewList.stream().filter(dataSize -> dataSizeLabel.contains(dataSize.getName())).sorted(Comparator.comparingInt(DataSizeViewDto::getSort)).toList(),
                yardSizeList.stream().sorted(Comparator.comparingInt(ModelJumpYardSize::getSortNum)).toList(),
                allDetails
        );
    }

    /**
     * 构建表头
     */
    private List<ModelJumpYardSizeHeaderDto> buildSizeHeader(ModelViewDto modelViewDto, List<DataSizeViewDto> sizeList) {
        List<ModelJumpYardSizeHeaderDto> headers = new ArrayList<>();

        // 固定列：度量方法
        headers.add(ModelJumpYardSizeHeaderDto.builder()
                .title(TITLE_MEASUREMENT_METHOD)
                .dataIndex(COLUMN_MEASUREMENT_METHOD)
                .width(120)
                .valueType(VALUE_TYPE_TEXT)
                .build());

        // 固定列：部位代码
        headers.add(ModelJumpYardSizeHeaderDto.builder()
                .title(TITLE_PART_CODE)
                .dataIndex(COLUMN_PART_CODE)
                .width(120)
                .valueType(VALUE_TYPE_TEXT)
                .build());

        // 条件列：上下装（如果有服装类型）
        if (hasClothingType(modelViewDto)) {
            headers.add(ModelJumpYardSizeHeaderDto.builder()
                    .title(TITLE_CLOTHING_TYPE)
                    .dataIndex(COLUMN_CLOTHING_TYPE)
                    .width(100)
                    .valueType(VALUE_TYPE_SELECT)
                    .build());
        }

        // 动态列：尺码
        for (DataSizeViewDto size : sizeList) {
            headers.add(ModelJumpYardSizeHeaderDto.builder()
                    .title(size.getName())
                    .dataIndex(size.getName())
                    .width(80)
                    .valueType(VALUE_TYPE_TEXT)
                    .build());
        }

        return headers;
    }

    /**
     * 构建数据行
     */
    private List<Map<String, Object>> buildSizeDataRowsMap(QueryResult queryResult) {
        List<Map<String, Object>> dataRows = new ArrayList<>();

        // 按jumpYardSizeId分组详情数据
        Map<String, List<ModelJumpYardSizeDetail>> detailsBySizeId = queryResult.allDetails.stream()
                .collect(Collectors.groupingBy(ModelJumpYardSizeDetail::getJumpYardSizeId));

        // 遍历基础码配置
        for (ModelJumpYardSize yardSize : queryResult.yardSizeList) {
            Map<String, Object> rowMap = new LinkedHashMap<>();

            // 添加固定字段
            rowMap.put(COLUMN_JUMP_YARD_SIZE_ID, yardSize.getId());

            // 固定列：度量方法
            rowMap.put(COLUMN_MEASUREMENT_METHOD, yardSize.getMeasurementMethhod());

            // 固定列：部位代码
            rowMap.put(COLUMN_PART_CODE, yardSize.getPartCode());

            // 条件列：上下装
            if (hasClothingType(queryResult.modelViewDto)) {
                rowMap.put(COLUMN_CLOTHING_TYPE, yardSize.getUdClothingDictionaryDetailCode());
            }

            // 动态列：尺码数据
            List<ModelJumpYardSizeDetail> sizeDetails = detailsBySizeId.getOrDefault(yardSize.getId(), new ArrayList<>());
            for (ModelJumpYardSizeDetail detail : sizeDetails) {
                rowMap.put(detail.getSizeLabel(), detail.getSizeData());
            }

            dataRows.add(rowMap);
        }

        return dataRows;
    }

    /**
     * 判断是否有服装类型
     */
    private boolean hasClothingType(ModelViewDto modelViewDto) {
        return StrUtil.isNotBlank(modelViewDto.getUdClothingDictionaryDetailCode())
                && CLOTHING_TYPE_UNIVERSAL.equals(modelViewDto.getUdClothingDictionaryDetailCode());
    }

    /**
     * 查询结果记录
     */
    private record QueryResult(
            ModelViewDto modelViewDto,
            ModelJumpYard modelJumpYard,
            List<DataSizeViewDto> sizeList,
            List<ModelJumpYardSize> yardSizeList,
            List<ModelJumpYardSizeDetail> allDetails
    ) {
    }

    /**
     * 验证款式跳码配置是否存在
     */
    private ModelJumpYard validateModelJumpYardExists(String jumpYardId) {
        ModelJumpYard modelJumpYard = modelJumpYardBiz.queryById(jumpYardId);
        if (modelJumpYard == null) {
            throw new ServiceException("款式跳码配置不存在");
        }
        return modelJumpYard;
    }

    /**
     * 验证尺码是否存在
     */
    private DataSizeViewDto validateSizeExists(String sizeId) {
        Map<String, DataSizeViewDto> sizeMap = dataSizeClient.queryMapByIds(List.of(sizeId));
        DataSizeViewDto size = sizeMap != null ? sizeMap.get(sizeId) : null;
        if (size == null) {
            throw new ServiceException("尺码不存在");
        }
        return size;
    }

    /**
     * 获取排序后的尺码列表
     */
    private List<DataSizeViewDto> getSortedSizeList(DataSizeViewDto baseSize) {
        return dataSizeClient.querySizeList(DataSizeQueryDto.builder()
                        .sizeType(baseSize.getSizeType())
                        .specialFlag(0)
                        .build())
                .stream()
                .sorted(Comparator.comparingInt(DataSizeViewDto::getSort))
                .toList();
    }

    /**
     * 转换前端数据为实体结构
     */
    private ModelSettingDataContainer convertToEntityStructure(
            List<Map<String, Object>> dataRows, ModelJumpYard modelJumpYard,
            List<DataSizeViewDto> sortedSizeList, boolean needClothingType, String baseSizeLabel) {

        List<ModelJumpYardSize> sizesToSave = new ArrayList<>();
        Map<Integer, List<ModelJumpYardSizeDetail>> sizeIndexToDetailsMap = new HashMap<>();
        Set<String> allFrontendIds = new HashSet<>();

        int sizeIndex = 0;
        for (Map<String, Object> row : dataRows) {
            String jumpYardSizeId = (String) row.get(COLUMN_JUMP_YARD_SIZE_ID);
            String measurementMethhod = (String) row.get(COLUMN_MEASUREMENT_METHOD);
            if (StrUtil.isBlank(measurementMethhod)) {
                throw new ServiceException(StrUtil.format("第【{}】测量方法为空", sizeIndex + 1));
            }

            // 创建 ModelJumpYardSize 实体
            ModelJumpYardSize.ModelJumpYardSizeBuilder builder = ModelJumpYardSize.builder()
                    .jumpYardId(modelJumpYard.getId())
                    .measurementMethhod(measurementMethhod)
                    .partCode((String) row.get(COLUMN_PART_CODE))
                    .sortNum(sizeIndex + 1);

            if (needClothingType) {
                builder.udClothingDictionaryDetailCode((String) row.get(COLUMN_CLOTHING_TYPE));
            }

            // 如果有真实ID，设置到实体中
            if (StrUtil.isNotBlank(jumpYardSizeId)) {
                builder.id(jumpYardSizeId);
                allFrontendIds.add(jumpYardSizeId);
            }

            ModelJumpYardSize modelJumpYardSize = builder.build();
            sizesToSave.add(modelJumpYardSize);

            // 创建对应的详情数据
            List<ModelJumpYardSizeDetail> currentSizeDetails = new ArrayList<>();
            if (CollectionUtil.isNotEmpty(sortedSizeList)) {
                int sizeDetailIndex = 1;
                for (DataSizeViewDto size : sortedSizeList) {
                    String sizeValue = Optional.ofNullable((String) row.get(size.getName()))
                            .filter(NumberUtil::isNumber)
                            .orElse("0");

                    ModelJumpYardSizeDetail.ModelJumpYardSizeDetailBuilder detailBuilder = ModelJumpYardSizeDetail.builder()
                            .jumpYardId(modelJumpYard.getId())
                            .sizeLabel(size.getName())
                            .sizeType(baseSizeLabel.equals(size.getName()) ? 2 : 1)
                            .sizeData(baseSizeLabel.equals(size.getName()) ? "" : sizeValue)
                            .sortNum(sizeDetailIndex++);

                    // 如果有 jumpYardSizeId，直接设置；否则留空，后续再设置
                    if (StrUtil.isNotBlank(jumpYardSizeId)) {
                        detailBuilder.jumpYardSizeId(jumpYardSizeId);
                    }

                    currentSizeDetails.add(detailBuilder.build());
                }
            }
            sizeIndexToDetailsMap.put(sizeIndex, currentSizeDetails);
            sizeIndex++;
        }

        return new ModelSettingDataContainer(sizesToSave, sizeIndexToDetailsMap, allFrontendIds);
    }

    /**
     * 获取现有数据
     */
    private ModelExistingDataContainer getExistingData(String jumpYardId) {
        List<ModelJumpYardSize> existingSizes = modelJumpYardSizeBiz.queryList(
                ModelJumpYardSizeQueryDto.builder().jumpYardId(jumpYardId).build());
        List<ModelJumpYardSizeDetail> existingDetails = modelJumpYardSizeDetailBiz.queryList(
                ModelJumpYardSizeDetailQueryDto.builder().jumpYardId(jumpYardId).build());

        Map<String, List<ModelJumpYardSizeDetail>> existingDetailsMap = existingDetails.stream()
                .collect(Collectors.groupingBy(ModelJumpYardSizeDetail::getJumpYardSizeId));

        return new ModelExistingDataContainer(existingSizes, existingDetails, existingDetailsMap);
    }

    /**
     * 计算数据差异
     */
    private ModelDataDiffResult calculateDataDiff(ModelSettingDataContainer dataContainer, ModelExistingDataContainer existingData) {
        List<ModelJumpYardSize> sizesToSave = new ArrayList<>();
        List<ModelJumpYardSizeDetail> detailsToSave = new ArrayList<>();

        for (int i = 0; i < dataContainer.sizesToSave().size(); i++) {
            ModelJumpYardSize newSize = dataContainer.sizesToSave().get(i);
            String jumpYardSizeId = newSize.getId();

            if (StrUtil.isNotBlank(jumpYardSizeId)) {
                // 使用ID直接匹配
                ModelJumpYardSize existingSize = existingData.existingSizes().stream()
                        .filter(size -> jumpYardSizeId.equals(size.getId()))
                        .findFirst()
                        .orElse(null);

                if (existingSize != null) {
                    // 更新现有记录
                    sizesToSave.add(newSize);

                    // 处理对应的详情数据
                    List<ModelJumpYardSizeDetail> newDetails = dataContainer.sizeIndexToDetailsMap().get(i);
                    processModelDetailsForSave(newDetails, existingSize, existingData.existingDetailsMap(), detailsToSave);
                } else {
                    // ID存在但记录不存在，按新增处理
                    newSize.setId(null); // 清除无效ID
                    sizesToSave.add(newSize);
                }
            } else {
                // 没有ID，绝对是新增记录
                sizesToSave.add(newSize);
            }
        }

        // 确定要删除的记录：数据库中存在但前端没有提交的记录
        List<ModelJumpYardSize> sizesToDelete = existingData.existingSizes().stream()
                .filter(size -> !dataContainer.allFrontendIds().contains(size.getId()))
                .collect(Collectors.toList());

        return new ModelDataDiffResult(sizesToSave, detailsToSave, sizesToDelete, dataContainer.sizeIndexToDetailsMap());
    }

    /**
     * 处理详情数据保存（合并更新和新增）
     */
    private void processModelDetailsForSave(List<ModelJumpYardSizeDetail> newDetails, ModelJumpYardSize existingSize,
                                            Map<String, List<ModelJumpYardSizeDetail>> existingDetailsMap,
                                            List<ModelJumpYardSizeDetail> detailsToSave) {

        if (CollectionUtil.isEmpty(newDetails)) {
            return;
        }

        Map<String, ModelJumpYardSizeDetail> existingDetailMap = existingDetailsMap
                .getOrDefault(existingSize.getId(), new ArrayList<>())
                .stream()
                .collect(Collectors.toMap(ModelJumpYardSizeDetail::getSizeLabel, detail -> detail));

        for (ModelJumpYardSizeDetail newDetail : newDetails) {
            ModelJumpYardSizeDetail existingDetail = existingDetailMap.get(newDetail.getSizeLabel());
            if (existingDetail != null) {
                // 更新现有详情
                newDetail.setId(existingDetail.getId());
                newDetail.setJumpYardSizeId(existingSize.getId());
            } else {
                // 新增详情
                newDetail.setJumpYardSizeId(existingSize.getId());
            }
            detailsToSave.add(newDetail);
        }
    }

    /**
     * 执行数据库操作
     */
    private void executeDataOperations(ModelViewDto modelViewDto, ModelDataDiffResult diffResult, ModelExistingDataContainer existingData) {
        // 在批量保存前识别新增记录及其索引
        Map<Integer, ModelJumpYardSize> newSizeIndexMap = new HashMap<>();
        List<ModelJumpYardSize> newSizeList = new ArrayList<>();
        for (int i = 0; i < diffResult.sizesToSave().size(); i++) {
            ModelJumpYardSize size = diffResult.sizesToSave().get(i);
            if (size.getId() == null) {
                newSizeIndexMap.put(i, size);
                newSizeList.add(size);
            }
        }

        // 保存基础码（包含更新和新增）
        if (CollectionUtil.isNotEmpty(diffResult.sizesToSave())) {
            if (!modelJumpYardSizeBiz.saveOrUpdateBatch(diffResult.sizesToSave())) {
                throw new ServiceException("基础码批量保存失败");
            }
        }

        // 为新增的基础码设置详情关联关系
        List<ModelJumpYardSizeDetail> allDetailsToSave = new ArrayList<>(diffResult.detailsToSave());

        // 处理新增记录的详情数据 - 先设置关联关系
        for (Map.Entry<Integer, ModelJumpYardSize> entry : newSizeIndexMap.entrySet()) {
            Integer index = entry.getKey();
            ModelJumpYardSize newSize = entry.getValue();
            List<ModelJumpYardSizeDetail> newDetails = diffResult.sizeIndexToDetailsMap().get(index);
            if (CollectionUtil.isNotEmpty(newDetails)) {
                for (ModelJumpYardSizeDetail detail : newDetails) {
                    detail.setJumpYardSizeId(newSize.getId());
                    allDetailsToSave.add(detail);
                }
            }
        }

        // 保存详情数据（包含更新和新增）- 在同步前保存详情
        if (CollectionUtil.isNotEmpty(allDetailsToSave)) {
            if (!modelJumpYardSizeDetailBiz.saveOrUpdateBatch(allDetailsToSave)) {
                throw new ServiceException("基础码详情批量保存失败");
            }
        }

        // 同步新增款式尺码组（针对新增的跳码配置）- 调整到详情保存之后
        if (CollectionUtil.isNotEmpty(newSizeList)) {
            syncAddModelSizeGroup(newSizeList, modelViewDto);
        }

        // 删除多余记录
        if (!diffResult.sizesToDelete().isEmpty()) {
            List<String> sizeIdsToDelete = diffResult.sizesToDelete().stream()
                    .map(ModelJumpYardSize::getId)
                    .toList();

            List<ModelJumpYardSizeDetail> detailsToDelete = existingData.existingDetails().stream()
                    .filter(detail -> sizeIdsToDelete.contains(detail.getJumpYardSizeId()))
                    .toList();

            if (CollectionUtil.isNotEmpty(detailsToDelete)) {
                if (!modelJumpYardSizeDetailBiz.removeBatchByIds(
                        detailsToDelete.stream().map(ModelJumpYardSizeDetail::getId).toList())) {
                    throw new ServiceException("删除多余基础码详情失败");
                }
            }

            this.syncDelModelSizeGroup(sizeIdsToDelete);

            if (!modelJumpYardSizeBiz.removeBatchByIds(sizeIdsToDelete)) {
                throw new ServiceException("删除多余基础码失败");
            }
        }
    }

    /**
     * 同步新增款式尺码组
     * 当新增跳码配置时，同步创建对应的款式尺码组和详情
     *
     * @param newSizeList  新增的跳码基础码列表
     * @param modelViewDto 款式信息
     */
    private void syncAddModelSizeGroup(List<ModelJumpYardSize> newSizeList, ModelViewDto modelViewDto) {
        if (CollectionUtil.isEmpty(newSizeList)) {
            return;
        }

        for (ModelJumpYardSize newSize : newSizeList) {
            // 如果已经有关联的款式尺码组ID，说明已经同步过，跳过
            if (StrUtil.isNotBlank(newSize.getModelSizeGroupId())) {
                continue;
            }

            // 1. 创建款式尺码组
            ModelSizeGroup modelSizeGroup = createModelSizeGroupForSync(newSize, modelViewDto);
            modelSizeGroupBiz.save(modelSizeGroup);

            // 2. 更新跳码基础码的关联关系
            newSize.setModelSizeGroupId(modelSizeGroup.getId());
            modelJumpYardSizeBiz.updateById(newSize);

            // 3. 查询对应的跳码详情
            List<ModelJumpYardSizeDetail> jumpYardSizeDetails = modelJumpYardSizeDetailBiz.queryList(
                    ModelJumpYardSizeDetailQueryDto.builder()
                            .jumpYardSizeId(newSize.getId())
                            .build());

            // 4. 创建款式尺码组详情
            if (CollectionUtil.isNotEmpty(jumpYardSizeDetails)) {
                List<ModelSizeGroupDetail> sizeGroupDetails = createModelSizeGroupDetailsForSync(
                        modelViewDto, modelSizeGroup, jumpYardSizeDetails);
                modelSizeGroupDetailBiz.saveBatch(sizeGroupDetails);
            }
        }
    }

    /**
     * 为同步新增创建款式尺码组
     * 参考 createModelSizeGroup 方法，但使用跳码基础码的数据
     */
    private ModelSizeGroup createModelSizeGroupForSync(ModelJumpYardSize jumpYardSize, ModelViewDto modelViewDto) {
        return ModelSizeGroup.builder()
                .modelId(modelViewDto.getId())
                .modelCode(modelViewDto.getModelCode())
                .sizeGroupId(null)
                .detailNo(null)
                .partName(jumpYardSize.getPartCode())
                .measurementMethhod(jumpYardSize.getMeasurementMethhod())
                .specificationUnit(null)
                .tolerance(null)
                .sortNum(jumpYardSize.getSortNum())
                .build();
    }

    /**
     * 为同步新增创建款式尺码组详情
     * 参考 createModelSizeGroupDetails 方法，但简化逻辑
     */
    private List<ModelSizeGroupDetail> createModelSizeGroupDetailsForSync(
            ModelViewDto modelViewDto, ModelSizeGroup modelSizeGroup, List<ModelJumpYardSizeDetail> jumpYardSizeDetails) {
        return modelJumpYardSyncUtil.createModelSizeGroupDetailsCommon(modelViewDto, modelSizeGroup, jumpYardSizeDetails);
    }


    /**
     * 同步删除款式尺码组
     * 当删除跳码配置时，同步删除对应的款式尺码组和详情
     *
     * @param jumpYardSizeIdsToDelete 需要删除的跳码基础码ID列表
     */
    private void syncDelModelSizeGroup(List<String> jumpYardSizeIdsToDelete) {
        if (CollectionUtil.isEmpty(jumpYardSizeIdsToDelete)) {
            return;
        }

        // 1. 查询要删除的跳码基础码
        List<ModelJumpYardSize> modelJumpYardSizeToDelete = modelJumpYardSizeBiz.listByIds(jumpYardSizeIdsToDelete);
        if (CollectionUtil.isEmpty(modelJumpYardSizeToDelete)) {
            log.debug("未找到需要删除的跳码基础码");
            return;
        }

        // 2. 提取需要删除的款式尺码组ID
        List<String> modelSizeGroupIdsToDelete = modelJumpYardSizeToDelete.stream()
                .map(ModelJumpYardSize::getModelSizeGroupId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        if (CollectionUtil.isEmpty(modelSizeGroupIdsToDelete)) {
            log.debug("跳码基础码没有关联的款式尺码组，无需删除");
            return;
        }

        // 3. 批量查询并删除款式尺码组详情
        batchDeleteModelSizeGroupDetails(modelSizeGroupIdsToDelete);

        // 4. 批量删除款式尺码组
        if (!modelSizeGroupBiz.removeBatchByIds(modelSizeGroupIdsToDelete)) {
            throw new ServiceException("删除款式尺码组失败，ID: " + modelSizeGroupIdsToDelete);
        }

        log.info("同步删除款式尺码组完成，删除了 {} 个款式尺码组及对应详情", modelSizeGroupIdsToDelete.size());
    }

    /**
     * 批量删除款式尺码组详情
     *
     * @param modelSizeGroupIds 款式尺码组ID列表
     */
    private void batchDeleteModelSizeGroupDetails(List<String> modelSizeGroupIds) {
        // 批量查询所有需要删除的款式尺码组详情
        List<ModelSizeGroupDetail> allSizeGroupDetails = modelSizeGroupDetailBiz.queryList(
                ModelSizeGroupDetailQueryDto.builder()
                        .modelSizeGroupIdList(modelSizeGroupIds)
                        .build());

        if (CollectionUtil.isNotEmpty(allSizeGroupDetails)) {
            List<String> detailIdsToDelete = allSizeGroupDetails.stream()
                    .map(ModelSizeGroupDetail::getId)
                    .toList();

            if (!modelSizeGroupDetailBiz.removeBatchByIds(detailIdsToDelete)) {
                throw new ServiceException("批量删除款式尺码组详情失败");
            }

            log.debug("批量删除款式尺码组详情完成，删除了 {} 条详情记录", detailIdsToDelete.size());
        }
    }


    /**
     * 计算跳码值（数值模式）
     * 用于实际计算，基于基础码的实际数值计算各尺码的具体值
     *
     * @param currentIndex        当前尺码索引位置
     * @param baseSizeIndex       基础码索引位置
     * @param jumpYardSizeValues  跳码配置值列表
     * @param baseSizeActualValue 基础码的实际数值
     * @return 计算后的具体数值
     */
    private double calculateJumpYardNumericValue(int currentIndex, int baseSizeIndex, List<String> jumpYardSizeValues, double baseSizeActualValue) {
        double totalJumpValue = modelJumpYardSyncUtil.calculateAccumulatedJumpValue(currentIndex, baseSizeIndex, jumpYardSizeValues);
        return baseSizeActualValue + totalJumpValue;
    }

    /**
     * 更新款式跳码配置主表的基础尺码信息
     */
    private void updateModelJumpYardBaseSize(ModelJumpYard modelJumpYard, String baseSizeId, String baseSizeLabel) {
        modelJumpYardBiz.updateById(ModelJumpYard.builder()
                .id(modelJumpYard.getId())
                .baseSizeId(baseSizeId)
                .baseSizeLabel(baseSizeLabel)
                .build());
    }

    /**
     * 款式跳码设置数据容器
     */
    private record ModelSettingDataContainer(
            List<ModelJumpYardSize> sizesToSave,
            Map<Integer, List<ModelJumpYardSizeDetail>> sizeIndexToDetailsMap,
            Set<String> allFrontendIds
    ) {
    }

    /**
     * 款式跳码现有数据容器
     */
    private record ModelExistingDataContainer(
            List<ModelJumpYardSize> existingSizes,
            List<ModelJumpYardSizeDetail> existingDetails,
            Map<String, List<ModelJumpYardSizeDetail>> existingDetailsMap
    ) {
    }

    /**
     * 款式跳码数据差异结果
     */
    private record ModelDataDiffResult(
            List<ModelJumpYardSize> sizesToSave,
            List<ModelJumpYardSizeDetail> detailsToSave,
            List<ModelJumpYardSize> sizesToDelete,
            Map<Integer, List<ModelJumpYardSizeDetail>> sizeIndexToDetailsMap
    ) {
    }
}
