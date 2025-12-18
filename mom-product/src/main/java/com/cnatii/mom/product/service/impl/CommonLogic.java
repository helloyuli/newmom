package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.data.TzMesSizeEnum;
import com.cnatii.mom.common.enums.data.ZzMesSizeEnum;
import com.cnatii.mom.common.enums.product.DefaultProcessConfig;
import com.cnatii.mom.common.enums.product.PrePlanConfType;
import com.cnatii.mom.common.enums.product.PrePlanConfigStatus;
import com.cnatii.mom.common.enums.product.Stage;
import com.cnatii.mom.common.pdm.client.*;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.*;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.*;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 公共逻辑抽取类
 *
 * @author WangY
 * @date 2023/09/23
 */
@Component
public class CommonLogic {

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private OrderBiz orderBiz;

    @Resource
    private OrderDetailsBiz detailsBiz;

    @Resource
    private OrderColorPriceBiz priceBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private PrePlanConfBiz prePlanConfBiz;


    @Resource
    private PdmModelNodeExplainClient modelNodeExplainClient;

    @Resource
    private PdmModelPlushFillingClient modelPlushFillingClient;

    @Resource
    private PdmModelPrintEmbroideryClient modelPrintEmbroideryClient;

    @Resource
    private ModelBomItemBiz modelBomItemBiz;

    @Resource
    private PdmModelSizeGroupClient modelSizeGroupClient;

    @Resource
    private PdmModelSizeGroupDetailClient modelSizeGroupDetailClient;

    @Resource
    private PdmModelDetailSizeClient modelDetailSizeClient;


    @Resource
    private PdmModelConfirmClient pdmModelConfirmClient;

    @Resource
    private PrePlanSizeBiz prePlanSizeBiz;

    @Resource
    private ProductionOrderBiz productionOrderBiz;

    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;

    /**
     * 订单新增页面生成动态表格方法
     *
     * @param styleId    样式id
     * @param orderId    订单id
     * @param updateFlag 更新标志
     * @return {@link Object}
     */
    public Object mixTrendsTable(String styleId, String orderId, Boolean updateFlag) {
        JSONObject returnObj = JSONUtil.createObj();
        if (StrUtil.isBlank(orderId)) {
            return returnObj;
        }
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isNotEmpty(modelSizes)){
            modelSizes = modelSizes.stream().sorted(Comparator.comparing(ModelSize::getSort)).toList();
        }
        //获取动态表格原始数据
        List<OrderColorPrice> orderColorPriceList = priceBiz.queryList(OrderColorPriceQueryDto.builder().orderId(orderId).build());
        List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(orderId).build());
        //整理数据
        Map<String, List<OrderDetails>> articleMap = null;
        if (CollUtil.isNotEmpty(orderDetails)) {
            articleMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo));
        }

        //拼接表头
        JSONArray columns = JSONUtil.createArray();
        //货号
        columns.add(mixColumnObject("articleNo", "货号"));
        //颜色
        columns.add(mixColumnObject("color", "颜色"));
        HashMap<String, Object> fieldPropsMap = new HashMap<>();
        if (Boolean.TRUE.equals(updateFlag)) {
            //金额
            fieldPropsMap.put("needFloat", Boolean.TRUE);
            fieldPropsMap.put("min", 0);
            columns.add(mixColumnPointObject("amount", "金额", "number", fieldPropsMap));
        }
        //尺码
        int i = 1;
        Map<String, String> sizeDataMap = new HashMap<>();
        for (ModelSize viewDto : modelSizes) {
            fieldPropsMap = new HashMap<>();
            fieldPropsMap.put("complexBool", Boolean.TRUE);
            fieldPropsMap.put("min", 0);
            columns.add(mixColumnPointObject("size" + i, viewDto.getDataSizeName(), "number", fieldPropsMap));
            sizeDataMap.put(viewDto.getDataSizeName(), "size" + i);
            i++;
        }
        // 添加合计列
        columns.add(mixColumnPointObject("total", "合计", "number", fieldPropsMap));

        returnObj.set("columns", columns);
        //拼接数据
        JSONArray dataSource = JSONUtil.createArray();
        handleDataSource(updateFlag, orderColorPriceList, articleMap, sizeDataMap, dataSource);
        // 添加合计行
        JSONObject totalRow = JSONUtil.createObj();
        totalRow.set("articleNo", "合计");
        totalRow.set("color", "color");

        // 配置货号字段的 cellConfig，colSpan 为 2
        HashMap<String, Integer> articleNo_cellConfig = new HashMap<>();
        articleNo_cellConfig.put("colSpan", 2);
        totalRow.set("articleNo_cellConfig", articleNo_cellConfig);

        // 配置颜色字段的 cellConfig，colSpan 为 0
        HashMap<String, Integer> color_cellConfig = new HashMap<>();
        color_cellConfig.put("colSpan", 0);
        totalRow.set("color_cellConfig", color_cellConfig);
        totalRow.set("disabled",true);

        // 初始化每个尺码的合计值
        Map<String, Integer> sizeTotals = new HashMap<>();
        for (String sizeKey : sizeDataMap.values()) {
            sizeTotals.put(sizeKey, 0);
        }
        handleSetSizeTotals(dataSource, sizeTotals);

        // 设置每个尺码的合计值到合计行
        for (Map.Entry<String, Integer> entry : sizeTotals.entrySet()) {
            totalRow.set(entry.getKey(), entry.getValue());
        }

        // 计算总合计值
        int grandTotal = sizeTotals.values().stream().mapToInt(Integer::intValue).sum();
        totalRow.set("total", grandTotal);

        // 将合计行添加到数据源
        dataSource.add(totalRow);
        returnObj.set("dataSource", dataSource);

        return returnObj;
    }

    private static void handleDataSource(Boolean updateFlag, List<OrderColorPrice> orderColorPriceList, Map<String, List<OrderDetails>> articleMap, Map<String, String> sizeDataMap, JSONArray dataSource) {
        //货号排序
        List<OrderColorPrice> orderColorPrices = orderColorPriceList.stream().sorted(Comparator.comparing(OrderColorPrice::getArticleNo)).toList();
        for (OrderColorPrice orderColorPrice : orderColorPrices) {
            JSONObject tmpDataSource = JSONUtil.createObj();
            tmpDataSource.set("articleNo", orderColorPrice.getArticleNo());
            tmpDataSource.set("color", orderColorPrice.getColour());
            if (Boolean.TRUE.equals(updateFlag)) {
                tmpDataSource.set("amount", orderColorPrice.getPrice());
            }
            int total = 0; // 用于存储每行的合计值
            if (CollUtil.isNotEmpty(articleMap)) {
                List<OrderDetails> details = articleMap.get(orderColorPrice.getArticleNo());
                if (CollUtil.isNotEmpty(details)) {
                    for (OrderDetails detail : details) {
                        String sizeKey = sizeDataMap.get(detail.getMeasures());
                        if (StrUtil.isNotBlank(sizeKey)) {
                            tmpDataSource.set(sizeKey, detail.getNumber());
                            total += detail.getNumber(); // 累加每个尺码的数量到合计值
                        }
                    }
                }
            }
            tmpDataSource.set("total", total);// 设置合计值
            dataSource.add(tmpDataSource);
        }
    }

    private static void handleSetSizeTotals(JSONArray dataSource, Map<String, Integer> sizeTotals) {
        // 计算每个尺码的合计值
        for (int j = 0; j < dataSource.size(); j++) {
            JSONObject row = dataSource.getJSONObject(j);
            for (Map.Entry<String, Integer> entry : sizeTotals.entrySet()) {
                String key = entry.getKey();
                // 获取值并处理可能的null情况
                Object valueObj = row.get(key);
                if (valueObj != null) {
                    int value = 0;
                    if (valueObj instanceof Number) {
                        value = ((Number) valueObj).intValue();
                    } else if (valueObj instanceof String) {
                        try {
                            value = Integer.parseInt((String) valueObj);
                        } catch (NumberFormatException e) {
                            // 如果转换失败，保持默认值0
                        }
                    }
                    entry.setValue(entry.getValue() + value);
                }
            }
        }
    }


    /**
     * 拼接表头对象
     *
     * @param dataIndex 数据索引
     * @param name      名称
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnObject(String dataIndex, String name) {
        JSONObject obj = JSONUtil.createObj();
        obj.set("dataIndex", dataIndex);
        obj.set("title", name);
        return obj;
    }

    /**
     * 拼装需要输出等格式的动态表格拼装
     *
     * @param dataIndex  数据索引
     * @param name       名称
     * @param valueType  值类型
     * @param fieldProps 野外道具
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnPointObject(String dataIndex, String name, String valueType, Map<String, Object> fieldProps) {
        JSONObject obj = this.mixColumnObject(dataIndex, name);
        obj.set("valueType", valueType);
        JSONObject fieldProp = JSONUtil.createObj();
        if (CollUtil.isNotEmpty(fieldProps)) {
            fieldProp.putAll(fieldProps);
        }
        obj.set("fieldProps", fieldProp);
        return obj;
    }

    /**
     * 获取款式主键的键值对
     *
     * @param modelIdList 型号id列表
     * @return {@link Map}<{@link String}, {@link Model}>
     */
    public Map<String, Model> getModelMap(List<String> modelIdList) {
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)) {
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }
        return modelMap;
    }

    /**
     * 获取款式视图键值对
     *
     * @param modelIdList 型号id列表
     * @return {@link Map }<{@link String }, {@link ModelViewDto }>
     */
    public Map<String, ModelViewDto> getModelViewMap(List<String> modelIdList){
        Map<String, ModelViewDto> modelMap = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                List<ModelViewDto> modelViewList = ModelMapper.INSTANCE.entityList2ViewDtoList(modelList);
                modelMap = modelViewList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
            }
        }
        return modelMap;
    }


    /**
     * 获取模型颜色图
     * 获取款式颜色的键值对
     *
     * @param articleNoList 文章编号列表
     * @return {@link Map}<{@link String}, {@link ModelColourGroup}>
     */
    public Map<String, ModelColourGroup> getModelColorMap(List<String> articleNoList, List<String> modelIdList) {
        Map<String, ModelColourGroup> colorMap = null;
        if (CollUtil.isNotEmpty(articleNoList)) {
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).colourArticleNoList(articleNoList).build());
            if (CollUtil.isNotEmpty(modelColourGroups)) {
                colorMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity(), (k1, k2) -> k2));
            }
        }
        return colorMap;
    }

    /**
     * 获取模型bom列表
     *
     * @param modelIdList 型号id列表
     * @return {@link Map}<{@link String}, {@link List}<{@link ModelBom}>>
     */
    public Map<String, List<ModelBom>> getModelBomList(List<String> modelIdList) {
        Map<String, List<ModelBom>> bomList = null;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelBomList)) {
                bomList = modelBomList.stream().collect(Collectors.groupingBy(ModelBom::getModelId));
            }
        }
        return bomList;
    }


    /**
     * 获取尺码列表
     *
     * @param modelId 型号id
     * @return {@link List}<{@link String}>
     */
    public List<String> getSizeList(String modelId) {
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(modelId).build());
        if (CollUtil.isEmpty(modelSizes)) {
            return null;
        }
        return modelSizes.stream().map(ModelSize::getDataSizeName).toList();
    }


    /**
     * 获取文件的键值对
     *
     * @param idList   id列表
     * @param fileNode 文件节点
     * @return {@link Map}<{@link String}, {@link WorkFile}>
     */
    public Map<String, List<WorkFile>> getWorkFileMap(List<String> idList, String fileNode) {
        Map<String, List<WorkFile>> fileMap = null;
        if (CollUtil.isNotEmpty(idList)) {
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(idList).fileNode(fileNode).build());
            if (CollUtil.isNotEmpty(workFiles)) {
                fileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
            }
        }
        return fileMap;
    }


    /**
     * 计算测定件资
     * 公式: 测定件资 = 36000 / 测定时间 * 工价
     *
     * @param wage        工价
     * @param measureTime 测定时间
     * @return {@link BigDecimal}
     */
    public BigDecimal computeMeasurePrice(BigDecimal wage, Integer measureTime) {
        BigDecimal fixDate = new BigDecimal("36000");
        BigDecimal bigDecimalMeasureTime;
        if (measureTime == null || measureTime == 0) {
            return new BigDecimal(0);
        } else {
            bigDecimalMeasureTime = new BigDecimal(measureTime);
        }
        if (wage == null) {
            return new BigDecimal(0);
        }
        return fixDate.divide(bigDecimalMeasureTime, 4, RoundingMode.HALF_UP).multiply(wage).setScale(4, RoundingMode.HALF_UP);
    }


    /**
     * 计算工价
     * 工价 = 秒标准工价 * 订单系数 * 标准时间 + 异常单价
     * 秒标准工价默认0.00165
     * 工价四舍五入保留四位小数
     *
     * @param standTime        标准时间
     * @param orderCoefficient 订单系数
     * @param secondStandTime  秒标准工价
     * @param abnormalPrice    异常单价
     * @return {@link BigDecimal}
     */
    public BigDecimal computeWage(BigDecimal secondStandTime, BigDecimal standTime, BigDecimal orderCoefficient, BigDecimal abnormalPrice) {
        if (abnormalPrice == null) {
            abnormalPrice = new BigDecimal(0);
        }
        if (secondStandTime == null) {
            secondStandTime = new BigDecimal(0);
        }
        if (standTime == null) {
            standTime = new BigDecimal(0);
        }
        if (orderCoefficient == null) {
            orderCoefficient = new BigDecimal(0);
        }
        return standTime.multiply(orderCoefficient).multiply(secondStandTime).setScale(3, RoundingMode.HALF_UP).add(abnormalPrice);
    }


    /**
     * 计算标准时间
     * 标准时间= (基准时间 + 异常时间) * 款宽放 * 难易系数
     * 标准时间四舍五入取整
     *
     * @param standTime       基准时间等同与当前分析时间
     * @param timeAllowance   款宽放
     * @param diffCoefficient 难易系数
     * @return {@link BigDecimal}
     */
    public BigDecimal computeStandTimeHasFloat(BigDecimal standTime, Integer abnormalTime, BigDecimal timeAllowance, BigDecimal diffCoefficient) {
        BigDecimal abnormalTimeNow;
        if (standTime == null) {
            standTime = new BigDecimal(0);
        }
        if (timeAllowance == null) {
            timeAllowance = new BigDecimal(0);
        }
        if (diffCoefficient == null) {
            diffCoefficient = new BigDecimal(0);
        }
        if (abnormalTime == null) {
            abnormalTimeNow = new BigDecimal(0);
        } else {
            abnormalTimeNow = new BigDecimal(abnormalTime);
        }

        return (standTime.add(abnormalTimeNow)).multiply(timeAllowance).multiply(diffCoefficient).setScale(2, RoundingMode.HALF_UP);
    }


    /**
     * 计算标准时间
     * 标准时间= (基准时间 + 异常时间) * 款宽放 * 难易系数
     * 标准时间四舍五入取整
     *
     * @param standTime       基准时间等同与当前分析时间
     * @param timeAllowance   款宽放
     * @param diffCoefficient 难易系数
     * @return {@link BigDecimal}
     */
    public Integer computeStandTime(BigDecimal standTime, Integer abnormalTime, BigDecimal timeAllowance, BigDecimal diffCoefficient) {
        BigDecimal abnormalTimeNow;
        if (standTime == null) {
            standTime = new BigDecimal(0);
        }
        if (timeAllowance == null) {
            timeAllowance = new BigDecimal(0);
        }
        if (diffCoefficient == null) {
            diffCoefficient = new BigDecimal(0);
        }
        if (abnormalTime == null) {
            abnormalTimeNow = new BigDecimal(0);
        } else {
            abnormalTimeNow = new BigDecimal(abnormalTime);
        }

        return (standTime.add(abnormalTimeNow)).multiply(timeAllowance).multiply(diffCoefficient).setScale(0, RoundingMode.HALF_UP).intValue();
    }


    public void judgeNextNode(String planId, String modelId){
        List<PrePlanConf> confList = prePlanConfBiz.queryList(PrePlanConfQueryDto.builder()
                .activeFlag(Boolean.TRUE).planId(planId).neStatus(PrePlanConfigStatus.FINISHED.getByteCode()).build());
        if (CollUtil.isNotEmpty(confList)) {
            int minSort = confList.stream().mapToInt(PrePlanConf::getSort).min().orElse(0);
            List<PrePlanConf> updateList = new ArrayList<>();
            for (PrePlanConf prePlanConf : confList) {
                if (prePlanConf.getSort() == minSort) {
                    prePlanConf.setStatus(PrePlanConfigStatus.UNFINISHED.getByteCode());
                    updateList.add(prePlanConf);
                }
            }
            if (CollUtil.isNotEmpty(updateList)) {
                prePlanConfBiz.updateBatchById(updateList);
            }

            if (CollUtil.isNotEmpty(updateList)) {
                List<PrePlanConf> defaultProcessList = updateList.stream().filter(i -> Objects.equals(i.getProcessName(),
                        DefaultProcessConfig.DEVELOPMENT_SAMPLE.getName())).toList();
                if (CollUtil.isNotEmpty(defaultProcessList)) {
                    Model oldModel = modelBiz.queryById(modelId);
                    //获取销样阶段的跟单人和版师
                    Model model = modelBiz.queryByModel(ModelQueryDto.builder().modelCode(oldModel.getModelCode())
                            .stageDictionaryDetailCode(Stage.SALES_SAMPLE.getCode()).build());
                    if (model == null) {
                        throw new CheckedException("找不到对应款是销样阶段的数据");
                    }
                    //获取封样的产前计划计划完成时间
                    PrePlanConf prePlanConf = prePlanConfBiz.queryByModel(PrePlanConfQueryDto.builder().planId(planId)
                            .processName(PrePlanConfType.PREPLAN_SEALED.getName()).build());
                    if (prePlanConf == null) {
                        throw new CheckedException("找不到对应的封样");
                    }
                    //查询出原始的款式信息
                    String newModelId = IdUtil.getSnowflakeNextIdStr();
                    ModelAddDto modelAddDto = ModelMapper.INSTANCE.entity2AddDto(oldModel);
                    modelAddDto.setId(newModelId);
                    modelAddDto.setStageDictionaryDetailCode(Stage.SEALED_SAMPLE.getCode());
                    modelAddDto.setStageDictionaryDetailName(Stage.SEALED_SAMPLE.getName());
                    modelAddDto.setMerchandiser(model.getMerchandiser());
                    modelAddDto.setMerchandiserName(model.getMerchandiserName());
                    modelAddDto.setPatternMaker(model.getPatternMaker());
                    modelAddDto.setPatternMakerName(model.getPatternMakerName());
                    modelAddDto.setDeliveryDate(prePlanConf.getPlanFinishDate());
                    modelBiz.add(modelAddDto);
                    //复制色组
                    Map<String, String> newColourGroupIdMap = copyColorGroup(oldModel, newModelId);
                    //复制细码表
                    copyDetailSize(oldModel, newModelId, newColourGroupIdMap,planId);
                    //复制尺寸表
                    copySize(oldModel, newModelId);
                    //复制尺寸信息
                    copySizeGroup(oldModel, newModelId);
                    //取大货阶段的bom
                    copyBom(oldModel, newModelId, newColourGroupIdMap);
                    //复制印绣花信息
                    copyPrintEmbroidery(oldModel, newModelId);
                    //复制充绒表
                    copyPlushFilling(oldModel, newModelId);
                    //复制设计说明
                    copyNodeExplain(oldModel, newModelId);
                    //生成打样任务
                    this.confirm(newModelId);
                }
            }

        }
    }

    /**
     * 确认款式
     *
     * @param id 本我
     * @return {@link Boolean }
     */
    public Boolean confirm(String id) {

        Model model = modelBiz.queryById(id);

        if (model == null){
            throw new ServiceException("查询不到款式");
        }
        // 校验跟单员、交期不填写不能生成打样任务
        if (StrUtil.isBlank(model.getMerchandiser()) || model.getDeliveryDate() == null){
            throw new CheckedException(model.getModelCode()+"跟单员、交期不填写不能生成打样任务");
        }

        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().modelCode(model.getModelCode()).modelStatus(Boolean.TRUE).build());
        if (StrUtil.isBlank(model.getPatternMaker()) && CollUtil.isNotEmpty(models)) {
            Model findFirstModel = models.stream().filter(f -> StrUtil.isNotBlank(f.getPatternMaker())).findFirst().orElse(null);
            if (findFirstModel != null) {
                model.setPatternMaker(findFirstModel.getPatternMaker());
                model.setPatternMakerName(findFirstModel.getPatternMakerName());
            }
        }

        model.setModelStatus(Boolean.TRUE);
        boolean updateFlg = modelBiz.updateById(model);

        //保存款式确认数据
        boolean saveFlg = pdmModelConfirmClient.save(ModelConfirmAddDto.builder().modelId(id).confirmStatus(Boolean.TRUE).modelCode(model.getModelCode()).confirmType(1).build());

        return updateFlg && saveFlg;
    }


    private void copyNodeExplain(Model oldModel, String newModelId) {
        List<ModelNodeExplainViewDto> explainViewDtoList = modelNodeExplainClient.queryList(ModelNodeExplainQueryDto.builder().modelId(oldModel.getId()).build());
        List<ModelNodeExplainAddDto> batchAddNodeExplainList = new ArrayList<>();
        if (CollUtil.isNotEmpty(explainViewDtoList)) {
            for (ModelNodeExplainViewDto explainViewDto : explainViewDtoList) {
                ModelNodeExplainAddDto tmpAddDto = ProductFeignMapper.INSTANCE.nodeExplainView2Dto(explainViewDto);
                tmpAddDto.setModelId(newModelId);
                batchAddNodeExplainList.add(tmpAddDto);
            }
        }
        if (CollUtil.isNotEmpty(batchAddNodeExplainList)) {
            modelNodeExplainClient.batchAdd(batchAddNodeExplainList);
        }
    }

    private void copyPlushFilling(Model oldModel, String newModelId) {
        List<ModelPlushFillingViewDto> fillingViewDtoList = modelPlushFillingClient.queryList(ModelPlushFillingQueryDto.builder().modelId(oldModel.getId()).build());
        List<ModelPlushFillingAddDto> batchPlushFillingAddList = new ArrayList<>();
        if (CollUtil.isNotEmpty(fillingViewDtoList)) {
            for (ModelPlushFillingViewDto fillingViewDto : fillingViewDtoList) {
                ModelPlushFillingAddDto fillingView2Dto = ProductFeignMapper.INSTANCE.plushFillingView2Dto(fillingViewDto);
                fillingView2Dto.setModelId(newModelId);
                batchPlushFillingAddList.add(fillingView2Dto);
            }
        }
        if (CollUtil.isNotEmpty(batchPlushFillingAddList)) {
            modelPlushFillingClient.batchAdd(batchPlushFillingAddList);
        }
    }

    private void copyPrintEmbroidery(Model oldModel, String newModelId) {
        List<ModelPrintEmbroideryAddDto> batchPrintEmbroideryAddList = new ArrayList<>();
        List<ModelPrintEmbroideryViewDto> printEmbroideryViewDtoList = modelPrintEmbroideryClient.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(oldModel.getId()).build());
        if (CollUtil.isNotEmpty(printEmbroideryViewDtoList)) {
            for (ModelPrintEmbroideryViewDto embroideryViewDto : printEmbroideryViewDtoList) {
                ModelPrintEmbroideryAddDto modelPrintEmbroideryAddDto = ProductFeignMapper.INSTANCE.printEmbroideryView2Dto(embroideryViewDto);
                modelPrintEmbroideryAddDto.setModelId(newModelId);
                batchPrintEmbroideryAddList.add(modelPrintEmbroideryAddDto);
            }
        }
        if (CollUtil.isNotEmpty(batchPrintEmbroideryAddList)) {
            modelPrintEmbroideryClient.batchAdd(batchPrintEmbroideryAddList);
        }
    }

    private void copyBom(Model oldModel, String newModelId, Map<String, String> newColourGroupIdMap) {
        Model bulkModel = modelBiz.queryByModel(ModelQueryDto.builder().modelCode(oldModel.getModelCode())
                .stageDictionaryDetailCode(Stage.BULK_PRODUCTION.getCode()).build());
        if (bulkModel == null) {
            throw new CheckedException("找不到大货阶段的款");
        }
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(bulkModel.getId()).build());
        if (CollUtil.isEmpty(modelBomList)) {
            throw new CheckedException("找不到大货阶段的bom");
        }
        List<ModelBomItem> modelBomItemList = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(bulkModel.getId()).build());
        Map<String, List<ModelBomItem>> bomItemMap = null;
        if (CollUtil.isNotEmpty(modelBomItemList)) {
            bomItemMap = modelBomItemList.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));
        }
        List<ModelBomAddDto> batchBomAdd = new ArrayList<>();
        List<ModelBomItemAddDto> batchBomItemAddList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelBomList)) {
            for (ModelBom modelBom : modelBomList) {
                ModelBomAddDto modelBomAddDto = ModelBomMapper.INSTANCE.entity2AddDto(modelBom);
                modelBomAddDto.setModelId(newModelId);
                modelBomAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                batchBomAdd.add(modelBomAddDto);
                if (CollUtil.isNotEmpty(bomItemMap) && bomItemMap.containsKey(modelBom.getId())) {
                    List<ModelBomItem> tmpBomItem = bomItemMap.get(modelBom.getId());
                    for (ModelBomItem modelBomItem : tmpBomItem) {
                        ModelBomItemAddDto modelBomItemAddDto = ModelBomItemMapper.INSTANCE.entity2AddDto(modelBomItem);
                        modelBomItemAddDto.setModelId(newModelId);
                        modelBomItemAddDto.setModelBomId(modelBomAddDto.getId());
                        if (CollUtil.isNotEmpty(newColourGroupIdMap) && newColourGroupIdMap.containsKey(modelBomItem.getModelColourGroupId())) {
                            modelBomItemAddDto.setModelColourGroupId(newColourGroupIdMap.get(modelBomItem.getModelColourGroupId()));
                        }
                        batchBomItemAddList.add(modelBomItemAddDto);
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(batchBomAdd)) {
            modelBomBiz.batchAdd(batchBomAdd);
        }
        if (CollUtil.isNotEmpty(batchBomItemAddList)) {
            modelBomItemBiz.batchAdd(batchBomItemAddList);
        }
    }

    private void copySizeGroup(Model oldModel, String newModelId) {
        List<ModelSizeGroupAddDto> sizeGroupAddList = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> sizeGroupDetailAddList = new ArrayList<>();
        List<ModelSizeGroupViewDto> modelSizeGroupViewList = modelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().modelId(oldModel.getId()).build());
        if (CollUtil.isNotEmpty(modelSizeGroupViewList)) {
            List<ModelSizeGroupDetailViewDto> modelSizeGroupDetailViewList = modelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(oldModel.getId()).build());
            Map<String, List<ModelSizeGroupDetailViewDto>> sizeDetailMap = null;
            if (CollUtil.isNotEmpty(modelSizeGroupDetailViewList)) {
                sizeDetailMap = modelSizeGroupDetailViewList.stream().collect(Collectors.groupingBy(ModelSizeGroupDetailViewDto::getModelSizeGroupId));
            }
            for (ModelSizeGroupViewDto sizeGroupViewDto : modelSizeGroupViewList) {
                ModelSizeGroupAddDto modelSizeGroupAddDto = ProductFeignMapper.INSTANCE.sizeGroupView2AddDto(sizeGroupViewDto);
                modelSizeGroupAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                modelSizeGroupAddDto.setModelId(newModelId);
                sizeGroupAddList.add(modelSizeGroupAddDto);
                if (CollUtil.isNotEmpty(sizeDetailMap) && sizeDetailMap.containsKey(sizeGroupViewDto.getId())) {
                    List<ModelSizeGroupDetailAddDto> sizeGroupDetailAddDtoList = ProductFeignMapper.INSTANCE.sizeGroupDetailView2AddDto(sizeDetailMap.get(sizeGroupViewDto.getId()));
                    for (ModelSizeGroupDetailAddDto modelSizeGroupDetailAddDto : sizeGroupDetailAddDtoList) {
                        modelSizeGroupDetailAddDto.setModelSizeGroupId(modelSizeGroupAddDto.getId());
                        modelSizeGroupDetailAddDto.setModelId(newModelId);
                        sizeGroupDetailAddList.add(modelSizeGroupDetailAddDto);
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(sizeGroupAddList)) {
            modelSizeGroupClient.batchAdd(sizeGroupAddList);
        }
        if (CollUtil.isNotEmpty(sizeGroupDetailAddList)) {
            modelSizeGroupDetailClient.batchAdd(sizeGroupDetailAddList);
        }
    }

    private void copySize(Model oldModel, String newModelId) {
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(oldModel.getId()).build());
        List<ModelSizeAddDto> batchModelSizeAddList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelSizeList)) {
            for (ModelSize modelSize : modelSizeList) {
                ModelSizeAddDto tmpAddDto = ModelSizeMapper.INSTANCE.entity2AddDto(modelSize);
                tmpAddDto.setModelId(newModelId);
                batchModelSizeAddList.add(tmpAddDto);
            }
        }
        if (CollUtil.isNotEmpty(batchModelSizeAddList)) {
            modelSizeBiz.batchAdd(batchModelSizeAddList);
        }
    }

    private void copyDetailSize(Model oldModel, String newModelId, Map<String, String> newColourGroupIdMap, String planId) {
        List<ModelDetailSizeViewDto> modelDetailSizes = modelDetailSizeClient.queryList(ModelDetailSizeQueryDto.builder().modelId(oldModel.getId()).build());
        List<ModelDetailSizeAddDto> batchDetailSizeAddList = new ArrayList<>();
        List<ModelColourGroup> colourGroupModifyList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(newModelId).build());
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            Map<String, PrePlanSize> sizeMap = null;
            List<PrePlanSize> prePlanSizes = prePlanSizeBiz.queryList(PrePlanSizeQueryDto.builder().planId(planId).build());
            if (CollUtil.isNotEmpty(prePlanSizes)) {
                sizeMap = prePlanSizes.stream().collect(Collectors.toMap(i -> i.getArticleNo() + i.getMeasure(), Function.identity()));
            }
            //获取产前计划尺码表的数量
            for (ModelDetailSizeViewDto modelDetailSize : modelDetailSizes) {
                ModelDetailSizeAddDto tmpAdd = ProductFeignMapper.INSTANCE.view2AddDto(modelDetailSize);
                tmpAdd.setModelId(newModelId);
                String remark = "";
                if (CollUtil.isNotEmpty(newColourGroupIdMap) && newColourGroupIdMap.containsKey(tmpAdd.getColorGroupId())) {
                    tmpAdd.setColorGroupId(newColourGroupIdMap.get(tmpAdd.getColorGroupId()));
                }
                if (CollUtil.isNotEmpty(sizeMap) && sizeMap.containsKey(modelDetailSize.getArticleNo() + modelDetailSize.getMeasure())) {
                    PrePlanSize prePlanSize = sizeMap.get(modelDetailSize.getArticleNo() + modelDetailSize.getMeasure());
                    tmpAdd.setQuantity(prePlanSize.getSealedSampleNum() + prePlanSize.getInternalInspectNum() + prePlanSize.getExternalInspectNum() + prePlanSize.getOtherNum());
                    remark = "封样("+prePlanSize.getSealedSampleNum()+"件),内检("+prePlanSize.getInternalInspectNum()+"件),外检("+prePlanSize.getExternalInspectNum()+"件),其他("+prePlanSize.getOtherNum()+"件),";
                    if (CollUtil.isNotEmpty(colourGroupModifyList)) {
                        for (ModelColourGroup modelColourGroup : colourGroupModifyList) {
                            if (modelColourGroup.getId().equals(tmpAdd.getColorGroupId())) {
                                modelColourGroup.setRemark(remark);
                            }
                        }
                    }
                }
                batchDetailSizeAddList.add(tmpAdd);
            }
        }
        if (CollUtil.isNotEmpty(colourGroupModifyList)) {
            modelColourGroupBiz.updateBatchById(colourGroupModifyList);
        }
        if (CollUtil.isNotEmpty(batchDetailSizeAddList)) {
            modelDetailSizeClient.batchAdd(batchDetailSizeAddList);
        }
    }

    private Map<String, String> copyColorGroup(Model oldModel, String newModelId) {
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(oldModel.getId()).build());
        Map<String, String> newColourGroupIdMap = new HashMap<>();
        List<ModelColourGroupAddDto> modelColourGroupAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            for (ModelColourGroup modelColourGroup : modelColourGroups) {
                ModelColourGroupAddDto modelColourGroupAddDto = ModelColourGroupMapper.INSTANCE.entity2AddDto(modelColourGroup);
                modelColourGroupAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                modelColourGroupAddDto.setModelId(newModelId);
                newColourGroupIdMap.put(modelColourGroup.getId(), modelColourGroupAddDto.getId());
                modelColourGroupAddDtoList.add(modelColourGroupAddDto);
            }
        }
        if (CollUtil.isNotEmpty(modelColourGroupAddDtoList)) {
            modelColourGroupBiz.batchAdd(modelColourGroupAddDtoList);
        }
        return newColourGroupIdMap;
    }

    /**
     * 计算排单时间
     * 排单时间=(基准时间+异常时间）*0.7（可修改）
     *
     * @param analysisTime 分析时间等同于基准时间
     * @param abnormalTime 异常时间
     * @return {@link Integer }
     */
    public Integer computeLeadTime(Integer analysisTime, Integer abnormalTime) {
        BigDecimal analysisTimeBigDecimal;
        BigDecimal abnormalTimeBigdecimal;
        if (analysisTime == null) {
            analysisTimeBigDecimal = new BigDecimal(0);
        } else {
            analysisTimeBigDecimal = new BigDecimal(analysisTime);
        }
        if (abnormalTime == null) {
            abnormalTimeBigdecimal = new BigDecimal(0);
        } else {
            abnormalTimeBigdecimal = new BigDecimal(abnormalTime);
        }
        return (analysisTimeBigDecimal.add(abnormalTimeBigdecimal)).multiply(new BigDecimal("0.7")).intValue();
    }

    /**
     * 品牌转换为sap品牌
     *
     * @param brand 品牌
     * @return {@link String }
     */
    public String brandToSapBrand(String brand) {
        if (StrUtil.isBlank(brand)) {
            return null;
        }
        return switch (brand) {
            case "安踏大货" -> "ANTA";
            case "安踏儿童" -> "ANTA KIDS";
            case "安踏PLUS" -> "ANTA PLUS";
            case "斐乐大货" -> "FLIA";
            case "斐乐儿童" -> "FILA KIDS";
            case "斐乐潮牌" -> "FLIA";
            case "斐乐专业运动" -> "FLIA";
            case "斯潘迪" -> "Sprandi";
            case "小笑牛" -> "Kingkow";
            case "安踏赞助" -> "安踏赞助";
            case "赞助" -> "赞助";
            case "安踏快反" -> "ANTA";
            case "安踏" -> "ANTA";
            default -> null;
        };
    }


    /**
     * 品牌名称转换为品牌尺码组
     *
     * @param brand 品牌
     * @return {@link String }
     */
    public String brandToBrandSize(String brand) {
        if (StrUtil.isBlank(brand)) {
            return null;
        }
        return switch (brand) {
            case "安踏大货" -> "大货";
            case "安踏儿童" -> "童装";
            case "安踏PLUS" -> "A+";
            case "斐乐大货" -> "斐乐";
            case "斐乐儿童" -> "童装";
            case "斐乐潮牌" -> "斐乐";
            case "斐乐专业运动" -> "斐乐";
            case "斯潘迪" -> "大货";
            case "安踏赞助" -> "安踏赞助";
            case "赞助" -> "赞助";
            case "安踏快反" -> "大货";
            case "安踏" -> "大货";
            default -> null;
        };
    }


    /**
     * 通过品牌尺寸类型转换成SAP的尺寸标题
     *
     * @param brandSize 品牌规模
     * @param size      大小
     * @return {@link String }
     */
    public String brandSizeToSapSizeTitle(String brandSize, String size) {
        if (StrUtil.isBlank(brandSize)) {
            return null;
        }
        if (StrUtil.isBlank(size)) {
            return null;
        }
        return switch (brandSize) {
            case "大货" -> getDHSize(size);
            case "童装" -> getTZSize(size);
            case "A+", "斐乐" -> getFilaSize(size);
            case "赞助" -> getZZSize(size);
            default -> null;
        };
    }

    private static String getZZSize(String size) {
        return ZzMesSizeEnum.getCodeByName(size);
    }

    private static String getFilaSize(String size) {
        return switch (size) {
            case "F" -> "SIZE01";
            case "XS" -> "SIZE02";
            case "S" -> "SIZE03";
            case "M" -> "SIZE04";
            case "L" -> "SIZE05";
            case "XL" -> "SIZE06";
            case "2XL" -> "SIZE07";
            case "3XL" -> "SIZE08";
            case "4XL" -> "SIZE09";
            default -> null;
        };
    }

    private static String getTZSize(String size) {
        return TzMesSizeEnum.getCodeByName(size);
    }

    private static String getDHSize(String size) {
        return switch (size) {
            case "F" -> "SIZE01";
            case "3XS" -> "SIZE02";
            case "2XS" -> "SIZE03";
            case "XS" -> "SIZE04";
            case "S" -> "SIZE05";
            case "M" -> "SIZE06";
            case "L" -> "SIZE07";
            case "XL" -> "SIZE08";
            case "2XL" -> "SIZE09";
            case "3XL" -> "SIZE10";
            case "4XL" -> "SIZE11";
            case "5XL" -> "SIZE12";
            case "6XL" -> "SIZE13";
            default -> null;
        };
    }


    /**
     * 检查款号是否可以通过修改第5位或第1位匹配数据库中的款号
     *
     * @param modelCode 原始款号
     * @return 匹配到的款号列表
     */
    public List<String> matchingModelCode(String modelCode, List<Character> REPLACEMENT_LETTERS, String number) {
        // 用于存储匹配到的款号
        List<String> matches = new ArrayList<>();

        if (StrUtil.isNotBlank(modelCode) && modelCode.length() >= 5) {
            // 规则1：更换第5位为A/B/C/D字母
            for (char c : REPLACEMENT_LETTERS) {
                String modifiedStyleNumber = modelCode.substring(0, 4) + c + modelCode.substring(5);
                matches.add(modifiedStyleNumber);
            }
            // 规则2：第一位改成8
            String modifiedStyleNumber = number + modelCode.substring(1);
            matches.add(modifiedStyleNumber);
        }

        return matches;
    }

    /**
     * 获取订单号
     * todo 暂时先写一个私有方法，之后提取到一个专门的主键服务
     *
     * @param quarter 季度
     * @return {@link String}
     */
    public String getOrderNumber(String quarter) {
        String orderNumberBefore = "SO";

        if (StrUtil.isBlank(quarter)) {
            throw new ServiceException("款式中的季度不能为空");
        }

        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0


        String orderNumber = orderNumberBefore + LocalDateTime.now().getYear() + quarter + getRealNumber(i);

        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqOrderNumber(orderNumber).build());
        if (CollUtil.isNotEmpty(orders)) {
            getOrderNumber(quarter);
        }
        return orderNumber;
    }

    /**
     * 获取订单后四位随机数，如果不足四位则补零
     *
     * @param number 我
     * @return {@link String}
     */
    private String getRealNumber(int number) {
        String numberStr = String.valueOf(number);
        if (numberStr.length() == 4) {
            return numberStr;
        }
        if (numberStr.length() < 4) {
            return "0".repeat(4 - numberStr.length()) + numberStr;
        }
        return "";
    }


    /**
     * 获取生产单号
     * todo 暂时先写一个私有方法，之后提取到一个专门的主键服务
     *
     * @return {@link String}
     */
    public String getProductionNumber() {
        String productionNumberBefore = "WO";

        //当前日期
        LocalDate now = LocalDate.now();
        //获取年份
        int year = now.getYear();
        //获取月份
        String monthValue = now.getMonthValue() < 10 ? "0" + now.getMonthValue() : String.valueOf(now.getMonthValue());

        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String productionNumber = productionNumberBefore + year + monthValue + getRealNumber(i);

        List<ProductionOrder> orders = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().productionNumber(productionNumber).build());
        if (CollUtil.isNotEmpty(orders)) {
            return getProductionNumber();
        }
        return productionNumber;
    }


    /**
     *  获取订单分组
     *
     * @param productionOrderIdList 生产单ID列表
     * @return {@link Map }<{@link String }, {@link List }<{@link OrderViewDto }>>
     */
    public Map<String, List<OrderViewDto>> getOrderGroup(List<String> productionOrderIdList) {
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto
                .builder().productionOrderIdList(productionOrderIdList).build());
        if (CollUtil.isEmpty(orderProductionLinks)) {
            return new HashMap<>();
        }

        // 提取并去重订单ID
        List<String> orderIdList = orderProductionLinks.stream()
                .map(OrderProductionLink::getOrderId).toList();

        // 查询订单及详情信息
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
        List<OrderViewDto> orderViewDtoList = OrderMapper.INSTANCE.entityList2ViewDtoList(orders);
        initOrderDetailView(orderViewDtoList);

        // 创建订单ID到订单视图的映射
        Map<String, OrderViewDto> orderViewDtoMap = orderViewDtoList.stream().collect(Collectors.toMap(OrderViewDto::getId, Function.identity()));

        // 按生产订单ID分组订单视图
        Map<String, List<OrderViewDto>> orderGroup = new HashMap<>();
        for (OrderProductionLink link : orderProductionLinks) {
            String productionOrderId = link.getProductionOrderId();
            OrderViewDto orderViewDto = orderViewDtoMap.get(link.getOrderId());
            if (orderViewDto == null) {
                continue;
            }
            orderGroup.computeIfAbsent(productionOrderId, k -> new ArrayList<>()).add(orderViewDto);
        }

        return orderGroup;
    }


    /**
     * 初始化订单详细信息视图
     *
     * @param orderViewDtoList 按顺序查看数据列表
     */
    private void initOrderDetailView(List<OrderViewDto> orderViewDtoList) {
        if (CollUtil.isNotEmpty(orderViewDtoList)) {
            List<String> orderIdList = orderViewDtoList.stream().map(OrderViewDto::getId).toList();
            List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
            Map<String, List<OrderDetails>> orderDetailMap = null;
            if (CollUtil.isNotEmpty(orderDetails)) {
                orderDetailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
            }

            for (OrderViewDto orderViewDto : orderViewDtoList) {
                if (CollUtil.isNotEmpty(orderDetailMap) && orderDetailMap.containsKey(orderViewDto.getId())) {
                    orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetailMap.get(orderViewDto.getId())));
                }
            }
        }
    }


    /**
     *  获取生产单对应的销售订单
     *
     * @param productionOrderId 生产单主键
     * @return {@link List }<{@link Order }>
     */
    public List<Order> getOrderList(String productionOrderId) {
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz
                .queryList(OrderProductionLinkQueryDto.builder().productionOrderId(productionOrderId).build());
        if (CollUtil.isEmpty(orderProductionLinks)) {
            return null;
        }
        List<String> orderIdList = orderProductionLinks.stream().map(OrderProductionLink::getOrderId).distinct().toList();

        //获取对应的销售订单明细
        return orderBiz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
    }
}
