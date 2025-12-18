package com.cnatii.mom.pdm.utils;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.WorkFileNode;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushBasicSizeBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingDetailBiz;
import com.cnatii.mom.pdm.biz.WorkFileBiz;
import com.cnatii.mom.pdm.entity.ModelPlushBasicSize;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.entity.WorkFile;
import com.cnatii.mom.pdm.vo.query.ModelPlushFillingQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
@Slf4j
public class ModelPlushFillingQueryUtil {


    private final ModelPlushFillingBiz biz;
    private final ModelPlushFillingDetailBiz modelPlushFillingDetailBiz;
    private final ModelPlushBasicSizeBiz modelPlushBasicSizeBiz;
    private final WorkFileBiz workFileBiz;
    @Resource
    private final ProductModelSizeClient productModelSizeClient;
    @Resource
    private final DataSizeClient dataSizeClient;
    @Resource
    private final ProductModelClient productModelClient;

    public Object queryDetailByModelId(ModelPlushFillingQueryVo fillingQueryVo) {
        String modelId = fillingQueryVo.getModelId();

        Boolean source;
        if (Objects.equals("2", fillingQueryVo.getSource())) {
            source = Boolean.FALSE;
        } else {
            source = Boolean.TRUE;
        }
        //查询款式尺码信息
        List<String> measureList = getMeasureList(modelId);

        ObjectNode formItemPropsNode = JsonUtils.createJson().putPOJO("rules", JsonUtils.createArrayJson().add(JsonUtils.createJson().put("required", true).put("message", "必填")));

        //组装表头(标题)数据
        List<ObjectNode> columnsArray = new ArrayList<>(1);
        List<ObjectNode> footerEditColumns = new ArrayList<>(1);
        ObjectNode columns = getJsonNodes(formItemPropsNode, "样片名称", "partName");
        columns.put("readonly", true);
        columnsArray.add(columns);
        footerEditColumns.add(columns);

        columns = getJsonNodes(formItemPropsNode, "裁片数量", "number");
        columnsArray.add(columns);
        footerEditColumns.add(getJsonNodes(formItemPropsNode, "裁片数量", "number").put("readonly", true));

        columns = getJsonNodes(formItemPropsNode, "充绒比例", "ratio");
        columnsArray.add(columns);
        footerEditColumns.add(getJsonNodes(formItemPropsNode, "充绒比例", "ratio").put("readonly", true));

        ObjectNode detailColumns = JsonUtils.createJson().putPOJO("rules", JsonUtils.createArrayJson().add(JsonUtils.createJson().put("required", true).put("message", "必填")));;
        // 组装表单项属性  (支持尺码列数据可以点击)
        detailColumns.put("isDetialInfoModal", true);
        detailColumns.putPOJO("modalConfig", JsonUtils.createJson().put("targetId", "style-management-develop-proofing-development-manager-velvet-table-size-detail")
                .put("dataIndexKey", "sizeName").set("paramsKeys", JsonUtils.createJson().arrayNode().add("id").add("modelId")));

        ObjectNode measureColumns = JsonUtils.createJson();
        // 组装表单项属性  (支持尺码列数据可以点击)
        measureColumns.put("isDetialInfoModal", true);
        measureColumns.putPOJO("modalConfig", JsonUtils.createJson().put("targetId", "style-management-develop-proofing-development-manager-velvet-table-size-detail")
                .put("dataIndexKey", "sizeName").set("paramsKeys", JsonUtils.createJson().arrayNode().add("id").add("modelId")));

        //可变尺码数据(组装表头)
        for (String measure : measureList) {
            columns = JsonUtils.createJson();
            columns.put("dataIndex", measure);
            columns.put("title", measure);
            columns.put("width", 90);

            ObjectNode footerColumn = JsonUtils.createJson();
            footerColumn.put("dataIndex", measure);
            footerColumn.put("title", measure);
            footerColumn.put("width", 90);
            footerEditColumns.add(footerColumn);
            if (!source) {
                columns.putPOJO("formItemProps", detailColumns);
            } else {
                columns.putPOJO("formItemProps", measureColumns);
            }
//                columns.put("valueType","text");
            columnsArray.add(columns);
        }


        //数据源设置
        List<ObjectNode> dataSourceArray = new ArrayList<>();
        List<ObjectNode> footerTotal = new ArrayList<>();
        List<ObjectNode> footerEditTotal = new ArrayList<>();
        ModelPlushFillingQueryDto plushFillingQueryDto = ModelPlushFillingQueryDto.builder().modelId(modelId).build();
        plushFillingQueryDto.setSortColumn("+createTime");
        plushFillingQueryDto.setSortColumn("+sort");
        List<ModelPlushFilling> modelPlushFillings = biz.queryList(plushFillingQueryDto);
        if (CollUtil.isNotEmpty(modelPlushFillings)) {

            List<ModelPlushFillingDetail> fillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(modelId).build());
            Map<String, List<ModelPlushFillingDetail>> detailDataListGroup = fillingDetails.stream().collect(Collectors.groupingBy(ModelPlushFillingDetail::getPlushFillingId));

            for (ModelPlushFilling modelPlushFilling : modelPlushFillings) {

                ObjectNode dataSource = JsonUtils.createJson();
                dataSourceArray.add(dataSource);

                dataSource.put("id", modelPlushFilling.getId());
                dataSource.put("key", modelPlushFilling.getId());
                dataSource.put("modelId", modelPlushFilling.getModelId());
                dataSource.put("modelCode", modelPlushFilling.getModelCode());
                dataSource.put("partName", modelPlushFilling.getPartName());
                dataSource.put("number", modelPlushFilling.getNumber());
                dataSource.put("ratio", modelPlushFilling.getRatio());
                //遍历尺码数据
                List<ModelPlushFillingDetail> plushFillingDetails = detailDataListGroup.get(modelPlushFilling.getId());
                for (ModelPlushFillingDetail modelPlushFillingDetail : plushFillingDetails) {
                    if (source) {
                        dataSource.put(modelPlushFillingDetail.getMeasure(), modelPlushFillingDetail.getSizeTotalArea());
                        //请求来源 1-样片面积总表 2-充绒用量表
                        dataSource.put("source", "1");
                    } else {
                        dataSource.put("source", "2");
                        dataSource.put(modelPlushFillingDetail.getMeasure(), modelPlushFillingDetail.getSizeFillingAmountUsage() != null ? modelPlushFillingDetail.getSizeFillingAmountUsage().setScale(1, BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO);
                    }
                }
            }

            // 按照尺码分组
            Map<String, List<ModelPlushFillingDetail>> measuresGroup = fillingDetails.stream().collect(Collectors.groupingBy(ModelPlushFillingDetail::getMeasure));
            // 裁片数量合计
            BigDecimal numberSum = BigDecimal.ZERO;
            BigDecimal ratioSum = BigDecimal.ZERO;
            for (ModelPlushFilling modelPlushFilling : modelPlushFillings) {
                numberSum = numberSum.add(new BigDecimal(modelPlushFilling.getNumber()));
                ratioSum = ratioSum.add(modelPlushFilling.getRatio());
            }
            ObjectNode dataSource = JsonUtils.createJson();
            footerTotal.add(dataSource);
            String id = IdUtil.getSnowflakeNextIdStr();
            dataSource.put("id", id);
            dataSource.put("key", id);
            dataSource.put("modelId", fillingDetails.get(0).getModelId());
            dataSource.put("modelCode", fillingDetails.get(0).getModelCode());
            dataSource.put("partName", "合计");
            dataSource.put("number", numberSum);
            dataSource.put("ratio", ratioSum);
            // 合计,充绒量 加粗显示
//            dataSource.putPOJO("rowStyle", JsonUtils.createJson().putPOJO("style", JsonUtils.createJson().put("fontWeight", "bold")));
            measuresGroup.forEach((measure, detailList) -> {
                BigDecimal sizeFillingAmountAll = BigDecimal.ZERO;
                if (source) {
                    sizeFillingAmountAll = detailList.stream().filter(d -> d.getSizeTotalArea() != null).map(ModelPlushFillingDetail::getSizeTotalArea).reduce(BigDecimal.ZERO, BigDecimal::add);
                } else {
                    sizeFillingAmountAll = detailList.stream().filter(d -> d.getSizeFillingAmountUsage() != null).map(ModelPlushFillingDetail::getSizeFillingAmountUsage).reduce(BigDecimal.ZERO, BigDecimal::add);
                }
                dataSource.put(measure, sizeFillingAmountAll);
            });

            // 查询基码数据
            List<ModelPlushBasicSize> modelPlushBasicSizes = modelPlushBasicSizeBiz.queryList(ModelPlushBasicSizeQueryDto.builder().modelId(fillingQueryVo.getModelId()).build());
            // 充绒量
            ObjectNode node = JsonUtils.createJson();
            String id1 = IdUtil.getSnowflakeNextIdStr();
            node.put("id", id1);
            node.put("key", id1);
            node.put("modelId", fillingDetails.get(0).getModelId());
            node.put("modelCode", fillingDetails.get(0).getModelCode());
            node.put("partName", "每平方厘米充绒量");
            node.put("number", CollUtil.isNotEmpty(modelPlushBasicSizes) ? modelPlushBasicSizes.get(0).getFillingPerSquareCentimeter() : BigDecimal.ZERO);
            node.put("ratio", "充绒量");
            node.putPOJO("partName_cellConfig", JsonUtils.createJson().put("readOnly", true));
            node.putPOJO("number_cellConfig", JsonUtils.createJson().put("readOnly", true));
            node.putPOJO("ratio_cellConfig", JsonUtils.createJson().put("readOnly", true));
            node.putPOJO("operation_cellConfig", JsonUtils.createJson().put("readOnly", true));
            measuresGroup.forEach((measure, detailList) -> {
                node.put(measure, detailList.get(0).getSizeFillingAmount());
            });
            footerEditTotal.add(node);
        }


        //返回数据组装
        ObjectNode tableConfig = JsonUtils.createJson();
        tableConfig.putPOJO("columns", columnsArray);
        tableConfig.putPOJO("dataSource", dataSourceArray);
        tableConfig.putPOJO("footerTotal", footerTotal);
        tableConfig.putPOJO("footerEditTotal", footerEditTotal);
        tableConfig.putPOJO("footerEditColumns", footerEditColumns);

        //返回数据
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("tableConfig", tableConfig);
//        returnNode.putPOJO("isHideOperation",true);

        return returnNode;
    }

    private ObjectNode getJsonNodes(ObjectNode formItemPropsNode, String title, String dataIndex) {
        ObjectNode columns = JsonUtils.createJson();
        columns.put("dataIndex", dataIndex);
        columns.put("title", title);
        columns.putPOJO("formItemProps", formItemPropsNode);
        columns.put("width", 220);
        return columns;
    }

    public void export(ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response) {
        //查询款式充绒表
        ModelPlushFillingQueryDto fillingQueryDto = ModelPlushFillingQueryDto.builder().modelId(fillingQueryVo.getModelId()).build();
        fillingQueryDto.setSortColumn("+createTime");
        List<ModelPlushFilling> modelPlushFillings = biz.queryList(fillingQueryDto);
        if (CollUtil.isEmpty(modelPlushFillings)) {
            throw new ServiceException("没有款式充绒数据");
        }

        //数据查询
        ModelPlushFillingDetailQueryDto fillingDetailQueryDto = ModelPlushFillingDetailQueryDto.builder().modelId(fillingQueryVo.getModelId()).build();
        List<ModelPlushFillingDetail> plushFillingDetails = modelPlushFillingDetailBiz.queryList(fillingDetailQueryDto);
        if (CollUtil.isEmpty(plushFillingDetails)) {
            throw new ServiceException("没有款式充绒数据");
        }
        Map<String, List<ModelPlushFillingDetail>> detailDataListGroup = plushFillingDetails.stream().sorted(Comparator.comparing(ModelPlushFillingDetail::getMeasure)).collect(Collectors.groupingBy(ModelPlushFillingDetail::getPlushFillingId));


        //数据查询
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(fillingQueryVo.getModelId()).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
        List<String> sizeIdList = sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeId).toList();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build());
        List<String> measureList = dataSizeViewDtos.stream().sorted(Comparator.comparing(DataSizeViewDto::getSort)).map(DataSizeViewDto::getName).toList();


        //表头标题组装
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("样片名称", "partName"));
        headList.add(new ExcelExportEntity("裁片数量", "number"));
        headList.add(new ExcelExportEntity("充绒比例", "ratio"));
        for (String measure : measureList) {
            headList.add(new ExcelExportEntity(measure, measure));
        }
//        List<ModelPlushFillingDetail> fillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(modelId).build());
//        Map<String, List<ModelPlushFillingDetail>> detailDataListGroup = fillingDetails.stream().sorted(Comparator.comparing(ModelPlushFillingDetail::getMeasure)).collect(Collectors.groupingBy(ModelPlushFillingDetail::getPlushFillingId));
        //列表数据组装
        List<Map<String, Object>> datas = new ArrayList<>();
        for (ModelPlushFilling modelPlushFilling : modelPlushFillings) {
            Map<String, Object> map = new HashMap<>(measureList.size() + 5);
            map.put("partName", modelPlushFilling.getPartName());
            map.put("number", modelPlushFilling.getNumber());
            map.put("ratio", modelPlushFilling.getRatio());

            List<ModelPlushFillingDetail> fillingDetails = detailDataListGroup.get(modelPlushFilling.getId());
            Map<String, BigDecimal> measureAndDataMap = fillingDetails.stream().filter(d -> d.getSizeFillingAmountUsage() != null).collect(Collectors.toMap(ModelPlushFillingDetail::getMeasure, ModelPlushFillingDetail::getSizeFillingAmountUsage));
            for (String measure : measureList) {
                map.put(measure, measureAndDataMap.containsKey(measure) ? measureAndDataMap.get(measure) : "");
            }
            datas.add(map);
        }


        //导出数据
        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
            String fileName = "款式充绒导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
    }

    public RestResult<ObjectNode> sizeAndPlushUsagePreview(ModelPlushFillingQueryVo fillingQueryVo) {
        // 参数校验
        if (StrUtil.isBlank(fillingQueryVo.getModelId())) {
            throw new ServiceException("款式id为空");
        }
        if (StrUtil.isBlank(fillingQueryVo.getSizeName())) {
            throw new ServiceException("尺码信息为空");
        }
        // 查询款式信息
        ModelViewDto modelViewDto = productModelClient.queryById(fillingQueryVo.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("没有找到对应的款式信息");
        }
        // 查询尺码信息
        List<ModelPlushFillingDetail> modelPlushFillingDetails = modelPlushFillingDetailBiz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(fillingQueryVo.getModelId()).measure(fillingQueryVo.getSizeName()).build());
        if (CollUtil.isEmpty(modelPlushFillingDetails)) {
            throw new ServiceException("没有找到对应的尺码信息");
        }
        Map<String, ModelPlushFilling> modelPlushFillingMap = new HashMap<>();
        List<String> plushFillingIdList = modelPlushFillingDetails.stream().map(ModelPlushFillingDetail::getPlushFillingId).distinct().toList();
        if (CollUtil.isNotEmpty(plushFillingIdList)) {
            List<ModelPlushFilling> modelPlushFillings = biz.queryList(ModelPlushFillingQueryDto.builder().idList(plushFillingIdList).build());
            if (CollUtil.isNotEmpty(modelPlushFillings)) {
                modelPlushFillingMap = modelPlushFillings.stream().collect(Collectors.toMap(ModelPlushFilling::getId, Function.identity(), (k, v) -> v));
            }
        }

        // 过滤当前裁片 当前尺码的数据 只有一条
        List<String> imageList = new ArrayList<>();
        List<ModelPlushFillingDetail> modelPlushFillingDetailList = modelPlushFillingDetails.stream().filter(d -> d.getPlushFillingId().equals(fillingQueryVo.getId())).toList();
        if (CollUtil.isNotEmpty(modelPlushFillingDetailList)) {
            ModelPlushFillingDetail modelPlushFillingDetail = modelPlushFillingDetailList.get(0);
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkId(modelPlushFillingDetail.getModelId())
                    .fileNode(WorkFileNode.PROCESS_DRAWING.getCode())
                    .fileType(FileType.IMAGE.getCode()).build());
            if (CollUtil.isNotEmpty(workFiles)) {
                imageList.add(workFiles.get(0).getUrl());
            }
        }

        // 查询基码数据
        List<ModelPlushBasicSize> modelPlushBasicSizes = modelPlushBasicSizeBiz.queryList(ModelPlushBasicSizeQueryDto.builder().modelId(fillingQueryVo.getModelId()).build());

        ObjectNode result = JsonUtils.createJson();
        // 款号
        result.put("modelCode", modelViewDto.getModelCode());
        // 尺码
        result.put("sizeName", fillingQueryVo.getSizeName());
        // 单位绒量
        if (CollUtil.isNotEmpty(modelPlushBasicSizes)) {
            ModelPlushBasicSize modelPlushBasicSize = modelPlushBasicSizes.get(0);
            result.put("unitVelvetQuantity", modelPlushBasicSize.getFillingPerSquareCentimeter() != null ?
                    modelPlushBasicSize.getFillingPerSquareCentimeter().toPlainString() : "");
        } else {
            result.put("unitVelvetQuantity", "");
        }
        // 绒色
        result.put("velvetColor", "");
        // 绒规格
        result.put("velvetSpecifications", "");
        // 单件总量
        result.put("totalQuantityPerPiece", modelPlushFillingDetails.get(0).getSizeFillingAmount() != null ?
                modelPlushFillingDetails.get(0).getSizeFillingAmount().toPlainString() : "");
        // 图片
        result.putPOJO("imageList", imageList);
        ArrayNode plushFillingListNode = JsonUtils.createJson().arrayNode();
        for (ModelPlushFillingDetail modelPlushFillingDetail : modelPlushFillingDetails) {
            if (modelPlushFillingMap.containsKey(modelPlushFillingDetail.getPlushFillingId())) {
                ModelPlushFilling modelPlushFilling = modelPlushFillingMap.get(modelPlushFillingDetail.getPlushFillingId());
                ObjectNode obejctNode = JsonUtils.createJson();
                // 样片名称
                obejctNode.put("partName", modelPlushFilling.getPartName());
                // 裁片数量
                obejctNode.put("number", modelPlushFilling.getNumber());
                // 面积
                obejctNode.put("sizeTotalArea", modelPlushFillingDetail.getSizeTotalArea());
                // 充绒比例
                obejctNode.put("ratio", modelPlushFilling.getRatio());
                // 单片容量
                obejctNode.put("sizeFillingAmount", modelPlushFillingDetail.getSizeFillingAmountUsage() != null ?
                        modelPlushFillingDetail.getSizeFillingAmountUsage().setScale(1, BigDecimal.ROUND_HALF_UP).toPlainString() : "");
                plushFillingListNode.add(obejctNode);
            }
        }
        result.set("plushFillingList", plushFillingListNode);
        return RestResult.success(result);
    }

    public void sizeAndPlushUsagePreviewExport(ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response) {

        RestResult<ObjectNode> objectNodeRestResult = sizeAndPlushUsagePreview(fillingQueryVo);

        ObjectNode objectNode = objectNodeRestResult.getBody();

        // 处理图片
        String urlStr = "";
        if (objectNode.has("imageList")) {
            List<String> imageList = JsonUtils.parseArray(objectNode.get("imageList").toString(), String.class);
            urlStr = imageList.get(0);
        }

        ArrayNode plushFillingListNode = objectNode.withArray("plushFillingList");
        Map<String, Object> headerMap = new HashMap<>();
        headerMap.put("modelCode", objectNode.get("modelCode").asText());
        headerMap.put("sizeName", objectNode.get("sizeName").asText());
        headerMap.put("unitVelvetQuantity", objectNode.get("unitVelvetQuantity").asText());
        headerMap.put("velvetColor", objectNode.get("velvetColor").asText());
        headerMap.put("velvetSpecifications", objectNode.get("velvetSpecifications").asText());
        headerMap.put("totalQuantityPerPiece", objectNode.get("totalQuantityPerPiece").asText());
        headerMap.put("imageList", urlStr);
        List<Map<String, Object>> bodyList = new ArrayList<>();
        for (int i = 0; i < plushFillingListNode.size(); i++) {
            Map<String, Object> bodyMap = new HashMap<>();
            ObjectNode plushFillingNode = (ObjectNode) plushFillingListNode.get(i);
            bodyMap.put("partName", plushFillingNode.get("partName").asText());
            bodyMap.put("number", plushFillingNode.get("number").asText());
            bodyMap.put("sizeTotalArea", plushFillingNode.get("sizeTotalArea").asText());
            bodyMap.put("ratio", plushFillingNode.get("ratio").asText());
            bodyMap.put("sizeFillingAmount", plushFillingNode.get("sizeFillingAmount").asText());
            bodyList.add(bodyMap);
        }

        try {
            ExcelUtil.templateExcelExport(response, "尺码充绒用量表", "/excel/plushFillingPoiTemplate.xlsx", headerMap, bodyList);
        } catch (Exception e) {
            throw new ServiceException("导出失败");
        }

    }

    public void exportPlushFilling(ModelPlushFillingQueryDto queryDto, HttpServletResponse response) {
        // 样衣面积总表为第一个sheet页
        ModelViewDto modelViewDto = getModelViewDto(queryDto);
        // 获取当前款号
        String modelCode = modelViewDto.getModelCode();
        // 查询款式信息尺码
        String modelId = modelViewDto.getId();
        List<String> measureList = getExportMeasureList(modelId);
        // 查询主表数据
        List<ModelPlushFilling> modelPlushFillings = getModelPlushFillings(modelId);
        // 查询明细数据
        List<ModelPlushFillingDetail> modelPlushFillingDetails = modelPlushFillingDetailBiz.
                queryList(ModelPlushFillingDetailQueryDto.builder().modelId(modelId).build());

        // 预先创建Map并设置初始容量，避免频繁扩容
        Map<String, BigDecimal> fillingAmountMap = new HashMap<>(modelPlushFillingDetails.size());
        Map<String, ModelPlushFillingDetail> fillingDetailMap = new HashMap<>(modelPlushFillingDetails.size());

        if (CollUtil.isNotEmpty(modelPlushFillingDetails)) {
            for (ModelPlushFillingDetail plush : modelPlushFillingDetails) {
                String measure = plush.getMeasure();
                fillingAmountMap.put(measure, plush.getSizeFillingAmount());
                fillingDetailMap.put(plush.getPlushFillingId() + "-" + measure, plush);
            }
        }

        // 创建workbook，XSSFWorkbook创建的是.xlsx后缀文件，HSSFWorkbook创建的是.xls后缀文件
        XSSFWorkbook workbook = new XSSFWorkbook();
        // 创建sheet，并命名
        XSSFSheet firstSheet = workbook.createSheet("样衣面积总表");
        // 取消网格线显示
        firstSheet.setDisplayGridlines(false);

        // 样式复用优化
        XSSFCellStyle headerStyle = getXssfCellStyle(workbook);

        XSSFCellStyle centerBorderStyle = createCenterBorderCellStyle(workbook);
        XSSFCellStyle centerStyle = getCellStyle(workbook);
        // 列数
        int columnNum = measureList.size() + 3;
        int dataSizeStartIndex = 3;

        // 填充第一个表头
        XSSFRow headerRow = firstSheet.createRow(0);
        XSSFCell headerRowCell = headerRow.createCell(0);
        headerRowCell.setCellValue(modelCode + "-样片面积总表");
        headerRowCell.setCellStyle(headerStyle);
        mergeCells(firstSheet, 0, 0, 0, columnNum - 1);

        //第二行 -》 充绒总用量
        XSSFRow totalAmount = firstSheet.createRow(1);
        XSSFCell totalAmountCell = totalAmount.createCell(0);
        totalAmountCell.setCellValue("充绒总用量");
        totalAmountCell.setCellStyle(centerStyle);
        mergeCellsBorder(firstSheet, 1, 1, 0, 2);

        for (int i = 0; i < measureList.size(); i++) {
            String size = measureList.get(i);
            BigDecimal amount = fillingAmountMap.getOrDefault(size, BigDecimal.ZERO);
            XSSFCell sizeMountCell = totalAmount.createCell(dataSizeStartIndex + i);
            cellNum(amount, sizeMountCell);
            sizeMountCell.setCellStyle(centerBorderStyle);
        }
        // 第三行
        XSSFRow thirdRow = firstSheet.createRow(2);
        XSSFCell thirdRowOneCell = thirdRow.createCell(0);
        thirdRowOneCell.setCellValue("样片名称");
        thirdRowOneCell.setCellStyle(centerBorderStyle);
        XSSFCell thirdRowTwoCell = thirdRow.createCell(1);
        thirdRowTwoCell.setCellValue("裁片数量");
        thirdRowTwoCell.setCellStyle(centerBorderStyle);
        XSSFCell thirdRowThreeCell = thirdRow.createCell(2);
        thirdRowThreeCell.setCellValue("充绒比例");
        thirdRowThreeCell.setCellStyle(centerBorderStyle);
        for (int i = 0; i < measureList.size(); i++) {
            String size = measureList.get(i);
            XSSFCell sizeCell = thirdRow.createCell(dataSizeStartIndex + i);
            sizeCell.setCellValue(size);
            sizeCell.setCellStyle(centerBorderStyle);
        }
        int rowNum = 3;
        int initialCapacity = modelPlushFillings.size();
        // 预先创建所有行
        for (int i = 0; i < initialCapacity; i++) {
            firstSheet.createRow(rowNum + i);
        }
        for (ModelPlushFilling filling : modelPlushFillings) {
            XSSFRow row = firstSheet.getRow(rowNum++);
            if (row == null) {
                row = firstSheet.createRow(rowNum - 1);
            }

            XSSFCell partNameCell = row.createCell(0);
            partNameCell.setCellValue(filling.getPartName());
            partNameCell.setCellStyle(centerBorderStyle);

            XSSFCell cutPiecesNumCell = row.createCell(1);
            cellNum(new BigDecimal(filling.getNumber()), cutPiecesNumCell);
            cutPiecesNumCell.setCellStyle(centerBorderStyle);

            XSSFCell ratioCell = row.createCell(2);
            BigDecimal ratio = filling.getRatio();
            cellNum(ratio, ratioCell);
            ratioCell.setCellStyle(centerBorderStyle);

            for (int i = 0; i < measureList.size(); i++) {
                String size = measureList.get(i);
                ModelPlushFillingDetail fillingDetail = fillingDetailMap.get(filling.getId() + "-" + size);
                XSSFCell sizeCell = row.createCell(dataSizeStartIndex + i);
                if (fillingDetail != null) {
                    BigDecimal fillingAmount = fillingDetail.getSizeTotalArea();
                    cellRetainNum(fillingAmount, sizeCell);
                }
                sizeCell.setCellStyle(centerBorderStyle);
            }
        }


        // 查询单位容量
        BigDecimal unitCapacity = getCapacity(modelId);

        // 图片查询
        String imageUrl = getImageUrl(modelId);
        XSSFCellStyle wrapTextStyle = createWrapTextStyle(workbook);
        XSSFCellStyle headerMeasureStyle = getCellStyle(workbook);
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 16);
        headerMeasureStyle.setFont(font);

        // 后几个shett页按照尺码进行创建
        for (String measure : measureList) {
            // 创建sheet，并命名
            XSSFSheet sheet = workbook.createSheet(measure);

            // 表头
            createHeaderRow(sheet, workbook, measure);

            // 款号、尺码、单位容量行
            createModelInfoRow(sheet, workbook, modelCode, measure, unitCapacity);

            // 第三行信息
            createThirdInfoRow(sheet, workbook, fillingAmountMap, measure);

            // 表头行
            createHeaderRowWithWrapText(sheet, wrapTextStyle);

            // 数据行
            int rowMeasure = fillDataRow(sheet, workbook, modelPlushFillings, fillingDetailMap, measure);

            // 合并图片单元格
            mergeCellsBorder(sheet, 5, rowMeasure - 1, 5, 8);
            // 插入图片
            if (StrUtil.isNotBlank(imageUrl)) {
                // 插入图片到第六行第六列
                ExcelUtil.insertImageToCell(workbook, sheet, imageUrl, 5, 5, List.of(3, Math.max(rowMeasure - 7, 0)));
            }
        }

        try {
            // 设置响应头
            String fileName = modelCode + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ignored) {
            }
        }
    }

    private ModelViewDto getModelViewDto(ModelPlushFillingQueryDto queryDto) {
        ModelViewDto modelViewDto = productModelClient.queryById(queryDto.getModelId());
        if (modelViewDto == null) {
            throw new ServiceException("款式信息查询不到");
        }
        return modelViewDto;
    }

    private BigDecimal getCapacity(String modelId) {
        ModelPlushBasicSize plushBasicSize = modelPlushBasicSizeBiz.queryByModel(ModelPlushBasicSizeQueryDto.builder()
                .modelId(modelId).build());
        BigDecimal unitCapacity = null;
        if (plushBasicSize != null) {
            unitCapacity = plushBasicSize.getFillingPerSquareCentimeter();
        }
        return unitCapacity;
    }


    /**
     * 表头行
     *
     * @param sheet    sheet
     * @param workbook 工作簿
     * @param measure  尺码
     */
    private void createHeaderRow(XSSFSheet sheet, XSSFWorkbook workbook, String measure) {
        XSSFRow plushRow = sheet.createRow(0);
        XSSFCell plushRowCell = plushRow.createCell(0);
        plushRowCell.setCellValue("充绒用量表");

        XSSFCellStyle headerMeasureStyle = getCellStyle(workbook);
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 16);
        headerMeasureStyle.setFont(font);
        plushRowCell.setCellStyle(headerMeasureStyle);

        mergeCells(sheet, 0, 0, 0, 8);
    }

    /**
     * 款号、尺码、单位容量行
     *
     * @param sheet        sheet
     * @param workbook     工作博
     * @param modelCode    款号
     * @param measure      尺码
     * @param unitCapacity 单位容量
     */
    private void createModelInfoRow(XSSFSheet sheet, XSSFWorkbook workbook,
                                    String modelCode, String measure, BigDecimal unitCapacity) {
        XSSFRow modelCodeRow = sheet.createRow(1);
        XSSFCellStyle wrapTextStyle = createWrapTextStyle(workbook);

        // 款号
        XSSFCell modelCodeCell = modelCodeRow.createCell(0);
        modelCodeCell.setCellValue("款号：");
        modelCodeCell.setCellStyle(wrapTextStyle);
        XSSFCell modelCodeCellVale = modelCodeRow.createCell(1);
        modelCodeCellVale.setCellValue(modelCode);
        modelCodeCellVale.setCellStyle(wrapTextStyle);
        mergeCellsBorder(sheet, 1, 1, 1, 2);

        // 尺码
        XSSFCell measureCell = modelCodeRow.createCell(3);
        measureCell.setCellValue("尺码：");
        measureCell.setCellStyle(wrapTextStyle);
        XSSFCell measureCellValue = modelCodeRow.createCell(4);
        measureCellValue.setCellValue(measure);
        measureCellValue.setCellStyle(wrapTextStyle);
        mergeCellsBorder(sheet, 1, 1, 4, 5);

        // 单位容量
        XSSFCell unitCapacityCell = modelCodeRow.createCell(6);
        unitCapacityCell.setCellValue("单位绒量:");
        sheet.setColumnWidth(6, 4000);
        unitCapacityCell.setCellStyle(wrapTextStyle);
        XSSFCell unitCapacityCellValue = modelCodeRow.createCell(7);
        unitCapacityCellValue.setCellValue(unitCapacity == null ? "" : unitCapacity + " g/c㎡");
        unitCapacityCellValue.setCellStyle(wrapTextStyle);
        mergeCellsBorder(sheet, 1, 1, 7, 8);
    }

    /**
     * 第三行信息
     *
     * @param sheet            表格
     * @param workbook         工作博
     * @param fillingAmountMap 充绒量
     * @param measure          尺码
     */
    private void createThirdInfoRow(XSSFSheet sheet, XSSFWorkbook workbook,
                                    Map<String, BigDecimal> fillingAmountMap, String measure) {
        XSSFRow thirdMeasureRow = sheet.createRow(2);
        XSSFCellStyle wrapTextStyle = createWrapTextStyle(workbook);

        // 绒色
        XSSFCell colorCell = thirdMeasureRow.createCell(0);
        colorCell.setCellValue("绒  色：");
        colorCell.setCellStyle(wrapTextStyle);
        mergeCellsBorder(sheet, 2, 2, 1, 2);

        // 绒规格
        XSSFCell specCell = thirdMeasureRow.createCell(3);
        specCell.setCellValue("绒规格：");
        specCell.setCellStyle(wrapTextStyle);
        sheet.setColumnWidth(3, 2500);
        mergeCellsBorder(sheet, 2, 2, 4, 5);

        // 单件总量
        XSSFCell totalPiecesCell = thirdMeasureRow.createCell(6);
        totalPiecesCell.setCellValue("单件总量:");
        totalPiecesCell.setCellStyle(wrapTextStyle);

        XSSFCell totalAmountCellValue = thirdMeasureRow.createCell(7);
        BigDecimal bigDecimal = fillingAmountMap.get(measure);
        totalAmountCellValue.setCellValue(bigDecimal == null ? "" : bigDecimal + " g");
        totalAmountCellValue.setCellStyle(wrapTextStyle);
        mergeCellsBorder(sheet, 2, 2, 7, 8);
    }


    /**
     * 表格数据填充
     *
     * @param sheet              表格
     * @param workbook           工作簿
     * @param modelPlushFillings 充绒用量
     * @param fillingDetailMap   充绒用量明细
     * @param measure            尺码
     * @return int 行数
     */
    private int fillDataRow(XSSFSheet sheet, XSSFWorkbook workbook,
                            List<ModelPlushFilling> modelPlushFillings,
                            Map<String, ModelPlushFillingDetail> fillingDetailMap,
                            String measure) {
        XSSFCellStyle centerBorderStyle = createCenterBorderCellStyle(workbook);
        int rowMeasure = 5;

        for (ModelPlushFilling filling : modelPlushFillings) {
            // 创建行从第六行开始
            XSSFRow row = sheet.createRow(rowMeasure++);

            // 样片名称
            XSSFCell partNameCell = row.createCell(0);
            partNameCell.setCellValue(filling.getPartName());
            partNameCell.setCellStyle(centerBorderStyle);

            // 裁片数量
            XSSFCell numberCell = row.createCell(1);
            cellNum(new BigDecimal(filling.getNumber()), numberCell);
            numberCell.setCellStyle(centerBorderStyle);

            ModelPlushFillingDetail fillingDetail = fillingDetailMap.get(filling.getId() + "-" + measure);

            // 面积
            XSSFCell areaCell = row.createCell(2);
            // 单片充绒量
            XSSFCell singleAmountCell = row.createCell(4);
            if (fillingDetail != null) {
                cellNum(fillingDetail.getSizeTotalArea(), areaCell);
                cellRetainNum(fillingDetail.getSizeFillingAmountUsage(), singleAmountCell);
            }
            areaCell.setCellStyle(centerBorderStyle);
            singleAmountCell.setCellStyle(centerBorderStyle);

            // 充绒比例
            XSSFCell ratioCell = row.createCell(3);
            cellNum(filling.getRatio(), ratioCell);
            ratioCell.setCellStyle(centerBorderStyle);
        }

        return rowMeasure;
    }

    /**
     * 获取充绒工艺图片URL
     *
     * @param modelId 款式ID
     * @return 图片URL
     */
    private String getImageUrl(String modelId) {
        WorkFile workFile = workFileBiz.queryByModel(WorkFileQueryDto.builder()
                .linkId(modelId)
                .fileNode(WorkFileNode.PROCESS_DRAWING.getCode())
                .fileType(FileType.IMAGE.getCode())
                .build());
        return workFile != null ? workFile.getUrl() : "";
    }

    private List<ModelPlushFilling> getModelPlushFillings(String modelId) {
        ModelPlushFillingQueryDto plushFillingQueryDto = ModelPlushFillingQueryDto.builder().modelId(modelId).build();
        plushFillingQueryDto.setSortColumn("+createTime");
        plushFillingQueryDto.setSortColumn("+sort");
        List<ModelPlushFilling> modelPlushFillings = biz.queryList(plushFillingQueryDto);
        if (CollUtil.isEmpty(modelPlushFillings)) {
            throw new ServiceException("充绒表数据为空");
        }
        return modelPlushFillings;
    }

    /**
     * 获取样式
     *
     * @param workbook 工作簿
     * @return {@link XSSFCellStyle }
     */
    private XSSFCellStyle getXssfCellStyle(XSSFWorkbook workbook) {
        XSSFCellStyle headerStyle = workbook.createCellStyle();
        XSSFFont headerFont = workbook.createFont();
        headerFont.setFontHeightInPoints((short) 16);
        headerStyle.setFont(headerFont);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        return headerStyle;
    }


    /**
     * 充绒表头
     *
     * @param sheet         表格
     * @param wrapTextStyle 样式
     */
    private void createHeaderRowWithWrapText(XSSFSheet sheet, XSSFCellStyle wrapTextStyle) {
        XSSFRow headRow = sheet.createRow(4);

        XSSFCell firstColumn = headRow.createCell(0);
        firstColumn.setCellValue("样片\n名称");
        firstColumn.setCellStyle(wrapTextStyle);

        XSSFCell secondColumn = headRow.createCell(1);
        secondColumn.setCellValue("裁片\n数量");
        secondColumn.setCellStyle(wrapTextStyle);

        XSSFCell thirdColumn = headRow.createCell(2);
        thirdColumn.setCellValue("面积\n（CM2）");
        thirdColumn.setCellStyle(wrapTextStyle);

        XSSFCell fourthColumn = headRow.createCell(3);
        fourthColumn.setCellValue("充绒\n比例");
        fourthColumn.setCellStyle(wrapTextStyle);

        XSSFCell fifthColumn = headRow.createCell(4);
        fifthColumn.setCellValue("单片绒量\n" + "（G）");
        sheet.setColumnWidth(4, 2500);
        fifthColumn.setCellStyle(wrapTextStyle);

        XSSFCell sixthColumn = headRow.createCell(5);
        sixthColumn.setCellValue("图 片");
        sixthColumn.setCellStyle(wrapTextStyle);
        mergeCellsBorder(sheet, 4, 4, 5, 8);
    }

    /**
     * 填入数据
     *
     * @param fillingAmount 充绒表数据
     * @param sizeCell      填入的数据
     */
    private static void cellNum(BigDecimal fillingAmount, XSSFCell sizeCell) {
        if (fillingAmount != null) {
            sizeCell.setCellValue(fillingAmount.doubleValue());
        } else {
            sizeCell.setCellValue("");
        }
    }

    /**
     * 填入数据
     *
     * @param fillingAmount 充绒表数据
     * @param sizeCell      填入的数据
     */
    private static void cellRetainNum(BigDecimal fillingAmount, XSSFCell sizeCell) {
        if (fillingAmount != null) {
            sizeCell.setCellValue(fillingAmount.setScale(1, RoundingMode.HALF_UP).doubleValue());
        } else {
            sizeCell.setCellValue("");
        }
    }


    /**
     * 合并单元格
     *
     * @param sheet    表格
     * @param startRow 开始行
     * @param endRow   结束行
     * @param startCol 列开始
     * @param endCol   列结束
     */
    private void mergeCells(XSSFSheet sheet, int startRow, int endRow, int startCol, int endCol) {
        if (startRow == endRow && startCol == endCol) {
            // 单元格不需要合并，直接返回
            return;
        }
        sheet.addMergedRegion(new CellRangeAddress(startRow, endRow, startCol, endCol));
    }

    /**
     * 合并单元格并设置边框
     *
     * @param sheet    表格
     * @param startRow 开始行
     * @param endRow   结束行
     * @param startCol 列开始
     * @param endCol   列结束
     */
    private void mergeCellsBorder(XSSFSheet sheet, int startRow, int endRow, int startCol, int endCol) {
        if (startRow == endRow && startCol == endCol) {
            // 单元格不需要合并，直接返回
            return;
        }
        CellRangeAddress region = new CellRangeAddress(startRow, endRow, startCol, endCol);
        sheet.addMergedRegion(region);

        // 为合并区域设置边框
        RegionUtil.setBorderTop(BorderStyle.THIN, region, sheet);
        RegionUtil.setBorderBottom(BorderStyle.THIN, region, sheet);
        RegionUtil.setBorderLeft(BorderStyle.THIN, region, sheet);
        RegionUtil.setBorderRight(BorderStyle.THIN, region, sheet);
    }


    /**
     * 创建居中、边框样式
     *
     * @param workbook 工作簿
     * @return {@link XSSFCellStyle }
     */
    private XSSFCellStyle createCenterBorderCellStyle(XSSFWorkbook workbook) {
        XSSFCellStyle cellStyle = getCellStyle(workbook);
        // 设置边框
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);
        return cellStyle;
    }


    /**
     * 创建自动换行样式
     *
     * @param workbook 工作簿
     * @return {@link XSSFCellStyle }
     */
    private XSSFCellStyle createWrapTextStyle(XSSFWorkbook workbook) {
        XSSFCellStyle cellStyle = getCellStyle(workbook);
        cellStyle.setWrapText(true);

        // 设置边框
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);

        // 设置字体加粗
        setBold(workbook, cellStyle);

        return cellStyle;
    }


    /**
     * 获取样式
     *
     * @param workbook 工作簿
     * @return {@link XSSFCellStyle }
     */
    private XSSFCellStyle getCellStyle(XSSFWorkbook workbook) {
        XSSFCellStyle centerStyle = workbook.createCellStyle();
        centerStyle.setAlignment(HorizontalAlignment.CENTER);
        centerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        return centerStyle;
    }


    /**
     * 设置字体加粗
     *
     * @param workbook  工作簿
     * @param cellStyle 样式
     */
    private void setBold(XSSFWorkbook workbook, XSSFCellStyle cellStyle) {
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        cellStyle.setFont(font);
    }

    /**
     * 获取尺码列表集合
     *
     * @param modelId 款ID
     * @return {@link List }<{@link String }>
     */
    private List<String> getMeasureList(String modelId) {
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtos)) {
            throw new ServiceException("款没有维护尺码数据");
        }
        // 尺码排序：按照 ModelSizeViewDto 的 sort 字段排序
        List<ModelSizeViewDto> sortlist = sizeViewDtos.stream()
                .sorted(Comparator.comparing(ModelSizeViewDto::getSort))
                .toList();

        // 获取排序后的 dataSizeId 列表
        List<String> sizeIdList = sortlist.stream()
                .map(ModelSizeViewDto::getDataSizeId)
                .distinct()
                .toList();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().idList(sizeIdList).build());
        // 构建 id -> DataSizeViewDto 的映射
        Map<String, DataSizeViewDto> dataSizeViewDtoMap = dataSizeViewDtos.stream()
                .collect(Collectors.toMap(DataSizeViewDto::getId, Function.identity(), (existing, replacement) -> existing));

        // 按照 sizeIdList 的顺序组装 measureList
        List<String> measureList = new ArrayList<>();
        for (String dataSizeId : sizeIdList) {
            DataSizeViewDto dto = dataSizeViewDtoMap.get(dataSizeId);
            if (dto != null) {
                measureList.add(dto.getName());
            }
        }
        return measureList;
    }


    /**
     * 获取尺码列表集合
     *
     * @param modelId 款ID
     * @return {@link List }<{@link String }>
     */
    private List<String> getExportMeasureList(String modelId) {
        List<ModelSizeViewDto> sizeViewDtoList = productModelSizeClient.querySizeList(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(sizeViewDtoList)) {
            throw new ServiceException("款没有维护尺码数据");
        }

        List<String> measureList = new ArrayList<>();
        for (ModelSizeViewDto sizeViewDto : sizeViewDtoList) {
            measureList.add(sizeViewDto.getDataSizeName());
        }

        return measureList;
    }
}
