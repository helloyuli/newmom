package com.cnatii.mom.pdm.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.pdm.DevelopOrderStatus;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.ModelDevelopOrderGroupViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureDetailGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.poi.EasyPoiModelDevelopOrderGroupVo;
import com.cnatii.mom.pdm.vo.query.ModelDevelopOrderGroupQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.cnatii.mom.pdm.service.impl.ModelSamplingTaskProocessServiceImpl.withTableAliasMulti;

@Service
public class ModelDevelopOrderGroupQueryUtil {
    @Resource
    private ModelDevelopOrderGroupBiz modelDevelopOrderGroupBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;
    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;
    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private SampleClothingFlowLogBiz sampleClothingFlowLogBiz;
    @Resource
    private ModelSizeGroupBiz modelSizeGroupBiz;
    @Resource
    private ModelSizeGroupDetailBiz modelSizeGroupDetailBiz;

    public PageInfo<JSONObject> measurePage(ModelDevelopOrderGroupQueryDto queryDto) {
        //分页查询订单细码数据
        PageInfo<ModelDevelopOrderGroupViewDto> pageInfo;
        if (queryDto.getQuarterDictionaryDetailCode() != null
                || queryDto.getBrandId() != null
                || queryDto.getStageDictionaryDetailCode() != null
                || queryDto.getDevelopOrderStatus() != null) {
            //sql注入
            queryDto.setSortColumn(withTableAliasMulti(queryDto.getSortColumn(), "a"));
            pageInfo = modelDevelopOrderGroupBiz.queryTaskAndProocessPage(queryDto);
        } else {
            //sql注入
            queryDto.setSortColumn(queryDto.getSortColumn());
            pageInfo = modelDevelopOrderGroupBiz.queryModelDevelopOrderGroupPage(queryDto);
        }
        if (pageInfo == null) {
            return null;
        }
        //订单细码数据处理
        List<ModelDevelopOrderGroupViewDto> infoList = pageInfo.getList();
        // 初始化订单列表
        List<JSONObject> returnList = getModelDevelopOrderGroupJson(infoList);
        //返回分页数据
        PageInfo<JSONObject> returnPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(pageInfo, returnPageInfo);
        returnPageInfo.setList(returnList);
        return returnPageInfo;
    }

    public void exportDevelopOrderGroup(ModelDevelopOrderGroupQueryDto queryDto, HttpServletResponse response) {
        // 校验必要条件
        if (StrUtil.isBlank(queryDto.getBrandId())
                || StrUtil.isBlank(queryDto.getQuarterDictionaryDetailCode())) {
            throw new ServiceException("请选择品牌和季度");
        }
        // 查询对应的开发订单
        List<ModelDevelopOrderGroupViewDto> groupViewDtoList = modelDevelopOrderGroupBiz.queryTaskAndProocessList(queryDto);
        if (CollUtil.isEmpty(groupViewDtoList)) {
            throw new ServiceException("没有查询到数据");
        }
        List<EasyPoiModelDevelopOrderGroupVo> easyPoiModelDevelopOrderGroupVoList = getModelDevelopOrderGroupJson(groupViewDtoList)
                .stream()
                .map(jsonObject -> JSONObject.parseObject(jsonObject.toJSONString(), EasyPoiModelDevelopOrderGroupVo.class))
                .toList();
        ExcelUtil.exportExcel(easyPoiModelDevelopOrderGroupVoList, "订单细码导出", EasyPoiModelDevelopOrderGroupVo.class, response);


    }

    public List<ModelSamplingTaskQualityMeasureGetVo> querySizeGroupListBatch(ModelDevelopOrderGroupQueryVo queryVo) {

        if (CollUtil.isEmpty(queryVo.getIdList())) {
            throw new ServiceException("请选择要查询的订单");
        }
        //查询订单细码数据
        List<ModelDevelopOrderGroup> developOrderGroups = modelDevelopOrderGroupBiz.queryList(ModelDevelopOrderGroupQueryDto.builder().idList(queryVo.getIdList()).build());
        if (CollUtil.isEmpty(developOrderGroups)) {
            throw new ServiceException("没有查询到数据");
        }
        //过滤任务
        List<String> taskIdList = developOrderGroups.stream().map(ModelDevelopOrderGroup::getSampleingTaskId).distinct().toList();
        //过滤货号
        List<String> articleNoList = developOrderGroups.stream().map(ModelDevelopOrderGroup::getArticleNo).distinct().toList();
        //查询样衣数量
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().sampleingTaskIdList(taskIdList).articleNoList(articleNoList).build());
        if (CollUtil.isEmpty(modelDetailSizes)) {
            return Collections.emptyList();
        }
        Map<String, List<ModelDetailSize>> modelDetailSizesGroup = modelDetailSizes.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getArticleNo()));

        //过滤款式
        List<String> modelIdList = modelDetailSizes.stream().map(ModelDetailSize::getModelId).distinct().toList();
        // 查询款式尺寸组数据
        List<ModelSizeGroup> modelSizeGroups = modelSizeGroupBiz.queryList(ModelSizeGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelSizeGroups)) {
            return Collections.emptyList();
        }
        Map<String, List<ModelSizeGroup>> sizeGroupMap = modelSizeGroups.stream().collect(Collectors.groupingBy(ModelSizeGroup::getModelId));


        //查询尺寸关联尺码
        List<ModelSizeGroupDetail> modelSizeGroupDetails = modelSizeGroupDetailBiz.queryList(ModelSizeGroupDetailQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelSizeGroupDetails)) {
            return Collections.emptyList();
        }
        Map<String, ModelSizeGroupDetail> sizeGroupDetailMap = modelSizeGroupDetails.stream()
                .collect(Collectors.toMap(m -> m.getModelId() + "_" + m.getModelSize() + "_" + m.getModelSizeGroupId(), Function.identity(), (k1, k2) -> k1));

        //处理组装返回 数据
        List<ModelSamplingTaskQualityMeasureGetVo> samplingTaskQualityMeasureGetVos = new ArrayList<>();
        handleInitQUalityMeasureVoList(developOrderGroups, modelDetailSizesGroup, sizeGroupMap, sizeGroupDetailMap, samplingTaskQualityMeasureGetVos);

        return samplingTaskQualityMeasureGetVos;
    }

    private void handleInitQUalityMeasureVoList(List<ModelDevelopOrderGroup> developOrderGroups, Map<String, List<ModelDetailSize>> modelDetailSizesGroup, Map<String, List<ModelSizeGroup>> sizeGroupMap, Map<String, ModelSizeGroupDetail> sizeGroupDetailMap, List<ModelSamplingTaskQualityMeasureGetVo> samplingTaskQualityMeasureGetVos) {
        developOrderGroups.forEach(developOrderGroup -> {
            List<ModelDetailSize> modelDetailSizeList = modelDetailSizesGroup.get(developOrderGroup.getModelId() + "_" + developOrderGroup.getArticleNo());
            if (CollUtil.isEmpty(modelDetailSizeList)) {
                return;
            }


            for (ModelDetailSize modelDetailSize : modelDetailSizeList) {

                if (modelDetailSize.getQuantity() == null) {
                    return;
                }
                List<ModelSamplingTaskQualityMeasureDetailGetVo> measureDetailGetVos = new ArrayList<>();
                List<ModelSizeGroup> modelSizeGroupList = sizeGroupMap.get(modelDetailSize.getModelId());
                if (CollUtil.isNotEmpty(modelSizeGroupList)) {
                    modelSizeGroupList.forEach(modelSizeGroup -> {
                        ModelSamplingTaskQualityMeasureDetailGetVo measureDetailGetVo = new ModelSamplingTaskQualityMeasureDetailGetVo();
                        // 不存在则构建新数据
                        measureDetailGetVo.setId(null);
                        measureDetailGetVo.setSampleingTaskId(developOrderGroup.getSampleingTaskId());
                        measureDetailGetVo.setModelId(developOrderGroup.getModelId());
                        measureDetailGetVo.setModelCode(developOrderGroup.getModelCode());
                        measureDetailGetVo.setModelSizeGroupId(modelSizeGroup.getId());
//                        measureDetailGetVo.setPartName(modelSizeGroup.getPartName());
                        if (StrUtil.isBlank(modelSizeGroup.getPartName())) {
                            measureDetailGetVo.setPartName(modelSizeGroup.getMeasurementMethhod());
                        } else {
                            measureDetailGetVo.setPartName(modelSizeGroup.getPartName() + "-" + modelSizeGroup.getMeasurementMethhod());
                        }
                        measureDetailGetVo.setPartCode(modelSizeGroup.getPartName());
                        measureDetailGetVo.setMeasurementMethhod(modelSizeGroup.getMeasurementMethhod());
                        measureDetailGetVo.setSpecificationUnit(modelSizeGroup.getSpecificationUnit());
                        measureDetailGetVo.setTolerance(modelSizeGroup.getTolerance());
                        measureDetailGetVo.setMeasure(modelDetailSize.getMeasure());
                        // 设置标准尺寸数据
                        ModelSizeGroupDetail sizeGroupDetail = sizeGroupDetailMap.get(modelDetailSize.getModelId() + "_" + modelDetailSize.getMeasure() + "_" + modelSizeGroup.getId());
                        if (sizeGroupDetail != null) {
                            measureDetailGetVo.setStandardSizeData(sizeGroupDetail.getSizeData());
                        }
                        measureDetailGetVo.setActualSizeData(""); // 实际测量数据默认为空
                        measureDetailGetVos.add(measureDetailGetVo);
                    });
                    ModelSamplingTaskQualityMeasureGetVo qualityMeasureGetVo = new ModelSamplingTaskQualityMeasureGetVo();
                    qualityMeasureGetVo.setSampleingTaskId(developOrderGroup.getSampleingTaskId());
                    qualityMeasureGetVo.setMeasure(modelDetailSize.getMeasure());
                    qualityMeasureGetVo.setArticleNo(developOrderGroup.getArticleNo());
                    qualityMeasureGetVo.setColorName(developOrderGroup.getColorName());
                    qualityMeasureGetVo.setModelCode(developOrderGroup.getModelCode());
                    qualityMeasureGetVo.setModelId(developOrderGroup.getModelId());
                    qualityMeasureGetVo.setUdClothingNameJoint("款号：" + developOrderGroup.getModelCode());
                    //品名

                    qualityMeasureGetVo.setQualityMeasureDetailList(measureDetailGetVos);
                    //每个样衣数量都生成一个规格码
                    for (int i = 0; i < modelDetailSize.getQuantity(); i++) {
                        samplingTaskQualityMeasureGetVos.add(BeanUtil.copyProperties(qualityMeasureGetVo, ModelSamplingTaskQualityMeasureGetVo.class));
                    }
                }
            }

        });
    }

    /**
     * 封装订单列表
     *
     * @param infoList 列表
     * @return {@link List }<{@link JSONObject }>
     */
    private List<JSONObject> getModelDevelopOrderGroupJson(List<ModelDevelopOrderGroupViewDto> infoList) {
        //查询订单
        Map<String, ModelSamplingTask> modelSamplingTaskMap = getStringModelSamplingTaskMap(infoList);
        //查询订单细码数据
        Map<String, List<ModelDetailSize>> articleTotalMap = getArticleTotalMap(infoList);
        //查询款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder()
                .idList(infoList.stream().map(ModelDevelopOrderGroupViewDto::getModelId).distinct().toList())
                .build());
        Map<String, ModelViewDto> modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        // 查询样衣条码信息，用于获取sampleNo
        Set<String> samplingTaskIds = infoList.stream().map(ModelDevelopOrderGroupViewDto::getSampleingTaskId).collect(Collectors.toSet());
        Set<String> articleNos = infoList.stream().map(ModelDevelopOrderGroupViewDto::getArticleNo).collect(Collectors.toSet());
        List<ModelDetailBarcode> modelDetailBarcodes = new ArrayList<>();
        if (CollUtil.isNotEmpty(samplingTaskIds) && CollUtil.isNotEmpty(articleNos)) {
            modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder()
                    .sampleingTaskIdList(new ArrayList<>(samplingTaskIds))
                    .articleNoList(new ArrayList<>(articleNos))
                    .build());
        }
        // 按任务ID和货号分组样衣条码
        Map<String, List<ModelDetailBarcode>> barcodeGroupMap = modelDetailBarcodes.stream()
                .collect(Collectors.groupingBy(b -> b.getSampleingTaskId() + "_" + b.getArticleNo()));
        // 提取所有sampleNo用于查询库存流程日志
        List<String> sampleNoList = modelDetailBarcodes.stream()
                .map(ModelDetailBarcode::getSampleNo)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        // 查询库存流程日志统计入库和出库数量
        Map<String, Long> stockInCountMap = new HashMap<>();  // 入库统计
        Map<String, Long> stockOutCountMap = new HashMap<>(); // 出库统计
        if (CollUtil.isNotEmpty(sampleNoList)) {
            // 查询流程日志
            List<SampleClothingFlowLog> flowLogs = sampleClothingFlowLogBiz.queryList(
                    SampleClothingFlowLogQueryDto.builder()
                            .sampleNoList(sampleNoList)
                            .build()
            );

            if (CollUtil.isNotEmpty(flowLogs)) {
                // 统计入库记录 (状态为 STOCK 或 RETURN)
                Map<String, List<SampleClothingFlowLog>> stockInGroup = flowLogs.stream()
                        .filter(log -> StockStatus.STOCK.getCode().equals(log.getStatus()))
                        .collect(Collectors.groupingBy(SampleClothingFlowLog::getSampleNo));

                // 统计出库记录 (状态为 OUTBOUND 或 LEND)
                Map<String, List<SampleClothingFlowLog>> stockOutGroup = flowLogs.stream()
                        .filter(log -> StockStatus.OUTBOUND.getCode().equals(log.getStatus()))
                        .collect(Collectors.groupingBy(SampleClothingFlowLog::getSampleNo));

                // 计算每个sampleNo的入库和出库次数
                stockInGroup.forEach((sampleNo, logs) -> stockInCountMap.put(sampleNo, (long) logs.size()));
                stockOutGroup.forEach((sampleNo, logs) -> stockOutCountMap.put(sampleNo, (long) logs.size()));
            }
        }

        List<JSONObject> returnList = new ArrayList<>();
        infoList.forEach(info -> {
            JSONObject object = new JSONObject();
            returnList.add(object);

            ModelSamplingTask modelSamplingTask = modelSamplingTaskMap.get(info.getSampleingTaskId());
            if (modelSamplingTask == null) {
                return;
            }
            ModelViewDto modelViewDto = modelViewDtoMap.get(info.getModelId());
            if (ObjectUtil.isEmpty(modelViewDto)) {
                //新加一个，防止款式删除
                modelViewDto = ModelViewDto.builder().id(info.getModelId()).build();
            }
            //订单状态
            //款号、品名、品牌、季度、阶段、交期
            object.put("modelCode", modelSamplingTask.getModelCode());
            object.put("modelId", modelSamplingTask.getModelId());
            object.put("styleClassifyName", modelViewDto.getStyleClassifyName());
            object.put("brandName", modelViewDto.getBrandName());
            object.put("quarterDetailName", modelViewDto.getQuarterDictionaryDetailName());
            object.put("stageDetailName", modelViewDto.getStageDictionaryDetailName());
            object.put("seriesName", modelViewDto.getSeriesName());
            object.put("businessPieceName", modelViewDto.getBusinessPieceName());
            object.put("knitWovenName", modelViewDto.getKnitWovenDictionaryDetailName());
            object.put("stageDetailName", modelViewDto.getStageDictionaryDetailName() + Optional.ofNullable(modelSamplingTask.getFrequency()).filter(of -> --of > 0).map(om -> "(" + --om + ")").orElse(""));
            object.put("deliveryTime", modelSamplingTask.getDeliveryTime());
            object.put("seriesName", modelViewDto.getSeriesName());
            //主题
            object.put("topicName", modelViewDto.getTopicName());

            //订单状态
            object.put("developOrderStatusName", DevelopOrderStatus.getNameByCode(modelSamplingTask.getDevelopOrderStatus()));
            //状态、货号
            object.put("articleNo", info.getArticleNo());
            object.put("colorName", info.getColorName());
            object.put("id", info.getId());
            object.put("sampleingTaskId", info.getSampleingTaskId());
            object.put("confirmStatusName", info.getConfirmStatus() ? "已确定" : "待确定");
            object.put("memo", info.getMemo());
            object.put("createName", info.getCreateName());
            object.put("createTime", info.getCreateTime());
            object.put("updateName", info.getUpdateName());
            object.put("updateTime", info.getUpdateTime());
            // 产品线
            object.put("productLine", info.getProductLine());

            //按钮状态
            // 0-确认
            // 1-打印款条码、打印样衣码
            // 2-空 (多个货号确认，如果没有全部确认是查询不到款条码的)
            handleBtnStatus(info, object, modelSamplingTask);
            // 添加入库和出库统计信息
            String taskIdAndArticleNo = info.getSampleingTaskId() + "_" + info.getArticleNo();
            List<ModelDetailBarcode> barcodes = barcodeGroupMap.get(taskIdAndArticleNo);
            handleSetInAndOutCount(barcodes, stockInCountMap, stockOutCountMap, object);

            //尺码类型、数量
            List<ModelDetailSize> orderDetailsList = articleTotalMap.get(info.getSampleingTaskId() + "_" + info.getArticleNo());
            handleSetTotalArticleQuantity(orderDetailsList, object);
        });
        return returnList;
    }


    private Map<String, List<ModelDetailSize>> getArticleTotalMap(List<ModelDevelopOrderGroupViewDto> infoList) {
        Map<String, List<ModelDetailSize>> articleTotalMap;
        List<ModelDetailSize> developOrderDetails = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder()
                .sampleingTaskIdList(infoList.stream().map(ModelDevelopOrderGroupViewDto::getSampleingTaskId).distinct().toList())
                .build());
        if (CollUtil.isNotEmpty(developOrderDetails)) {
            articleTotalMap = developOrderDetails.stream().collect(Collectors.groupingBy(g -> g.getSampleingTaskId() + "_" + g.getArticleNo()));
        } else {
            articleTotalMap = new HashMap<>();
        }
        return articleTotalMap;
    }

    private Map<String, ModelSamplingTask> getStringModelSamplingTaskMap(List<ModelDevelopOrderGroupViewDto> infoList) {
        Map<String, ModelSamplingTask> modelSamplingTaskMap;
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder()
                .idList(infoList.stream().map(ModelDevelopOrderGroupViewDto::getSampleingTaskId).distinct().toList())
                .build());
        if (CollUtil.isNotEmpty(modelSamplingTasks)) {
            modelSamplingTaskMap = modelSamplingTasks.stream().collect(Collectors.toMap(ModelSamplingTask::getId, Function.identity()));
        } else {
            modelSamplingTaskMap = new HashMap<>();
        }
        return modelSamplingTaskMap;
    }

    private static void handleBtnStatus(ModelDevelopOrderGroupViewDto info, JSONObject object, ModelSamplingTask modelSamplingTask) {
        if (!info.getConfirmStatus()) {
            //当前行未确认
            object.put("btnsStatus", "0");
        } else if (modelSamplingTask.getTaskStatus() == 1) {
            //任务未确认，当前行已确认
            object.put("btnsStatus", "2");
        } else if (modelSamplingTask.getTaskStatus() == 2) {
            //任务已确认，当前行已确认
            object.put("btnsStatus", "1");
        }
    }

    private static void handleSetInAndOutCount(List<ModelDetailBarcode> barcodes, Map<String, Long> stockInCountMap, Map<String, Long> stockOutCountMap, JSONObject object) {
        if (CollUtil.isNotEmpty(barcodes)) {
            long totalStockIn = 0L;
            long totalStockOut = 0L;

            for (ModelDetailBarcode barcode : barcodes) {
                if (barcode.getSampleNo() != null) {
                    totalStockIn += stockInCountMap.getOrDefault(barcode.getSampleNo(), 0L);
                    totalStockOut += stockOutCountMap.getOrDefault(barcode.getSampleNo(), 0L);
                }
            }

            object.put("stockInCount", totalStockIn);   // 入库数量
            object.put("stockOutCount", totalStockOut); // 出库数量
        } else {
            object.put("stockInCount", 0L);
            object.put("stockOutCount", 0L);
        }
    }

    private static void handleSetTotalArticleQuantity(List<ModelDetailSize> orderDetailsList, JSONObject object) {
        if (CollUtil.isNotEmpty(orderDetailsList)) {
            //货号总数
            int totalArticleQuantity = orderDetailsList.stream().mapToInt(detail -> Optional.ofNullable(detail.getQuantity()).orElse(0)).sum();

            object.put("totalArticleQuantity", totalArticleQuantity);
            //尺码数量
            Map<String, List<ModelDetailSize>> measureTypeGroup = orderDetailsList.stream().map(m -> m.setMeasureType(m.getMeasureType() == null ? "" : m.getMeasureType())).collect(Collectors.groupingBy(ModelDetailSize::getMeasureType));

            //将尺码类型进行分组处理
            measureTypeGroup.forEach((measureType, detailsList) -> {
                //尺码数量
                List<JSONObject> measureTypeDetailsList = detailsList.stream().map(m ->
                        new JSONObject() {{
                            put("measure", m.getMeasure());
                            put("quantity", m.getQuantity());
                        }}).collect(Collectors.toList());

                String measureAndQuantityJoin = detailsList.stream().map(m -> m.getMeasure() + "-" + m.getQuantity()).collect(Collectors.joining(","));
                object.put(measureType, measureTypeDetailsList);
                object.put(measureType + "Name", measureAndQuantityJoin);
            });
            // 特别处理 overseas 字段，确保能被导出
            if (measureTypeGroup.containsKey("overseas")) {
                String overseasData = measureTypeGroup.get("overseas").stream()
                        .map(m -> m.getMeasure() + "-" + m.getQuantity())
                        .collect(Collectors.joining(","));
                object.put("overseasNames", overseasData);
            }
        } else {
            //总数
            object.put("totalArticleQuantity", 0);
        }
    }

}
