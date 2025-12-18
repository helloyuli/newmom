package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.entity.BaseTypeConstants;
import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.TaxRate;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.add.OrderAddDto;
import com.cnatii.mom.common.product.dto.add.OrderColorPriceAddDto;
import com.cnatii.mom.common.product.dto.add.OrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.add.OrderSyncAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdAiscClient;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderFobDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscQueryOrderFobParam;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmFobDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryOrderDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncOrderDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncOrderLineDto;
import com.cnatii.mom.common.third.dto.sap.ThirdSapSyncTaOrderParam;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.decorator.ExcelExportDecorator;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.cnatii.mom.product.service.OrderService;
import com.cnatii.mom.product.service.OrderTaService;
import com.cnatii.mom.product.service.SalesOrderHisService;
import com.cnatii.mom.product.vo.input.OrderAuditBatchVo;
import com.cnatii.mom.product.vo.input.OrderFobPostVo;
import com.cnatii.mom.product.vo.input.OrderSyncTaPostVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiOrderViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 订单逻辑-同安
 *
 * @author WangY
 * @date 2025/06/17
 */
@Service
public class OrderTaServiceImpl implements OrderTaService {

    private static final Logger log = LoggerFactory.getLogger(OrderTaServiceImpl.class);
    @Resource
    private OrderBiz orderBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private DataReceiveWarehouseClient dataReceiveWarehouseClient;

    @Resource
    private DataCountryClient dataCountryClient;

    @Resource
    private DataUnitClient dataUnitClient;

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private CommonLogic commonLogic;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;
    @Resource
    private OrderColorPriceBiz orderColorPriceBiz;
    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private OrderService orderService;
    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private ExcelExportDecorator excelExportDecorator;

    @Resource
    private SalesOrderHisService salesOrderHisService;

    @Resource
    private ProductionOrderCountryBiz countryBiz;

    @Resource
    private ProductionOrderCountrySizeBiz countrySizeBiz;

    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;

    @Resource
    private ThirdEScmClient eScmClient;

    @Resource
    private ThirdAiscClient aiscClient;

    @Resource
    private DataCustomerClient customerClient;

    @Resource
    private ThirdSapClient sapClient;

    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;

    /**
     * 批量修改订单信息
     *
     * @param auditBatchVo 审核批vo
     */
    @Override
    public void batchModifyInfo(OrderAuditBatchVo auditBatchVo) {
        if (auditBatchVo.getDeliveryTime() == null) {
            throw new CheckedException("请输入合同交期");
        }

        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().idList(auditBatchVo.getIdList()).build());
        if (CollUtil.isEmpty(orders) || orders.size() != auditBatchVo.getIdList().size()) {
            throw new CheckedException("存在异常的销售订单信息，请复核数据信息");
        }

        for (Order order : orders) {
            order.setDeliveryTime(auditBatchVo.getDeliveryTime());
        }

        orderBiz.updateBatchById(orders);
    }

    /**
     * 导入表格
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        //起始的sheet
        params.setStartSheetIndex(0);
        //表头行数
        params.setTitleRows(0);
        //是否校验
        params.setNeedVerify(false);
        try {
            List<Map<String, Object>> importList = ExcelImportUtil.importExcel(file.getInputStream(), Map.class, params);
            //校验数据
            checkData(importList);
            //解析并保存数据
            resolveAndSave(importList);

        } catch (Exception e) {
            throw new CheckedException("导入失败 : " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void taImportOrderExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        //起始的sheet
        params.setStartSheetIndex(0);
        //表头行数
        params.setTitleRows(0);
        //是否校验
        params.setNeedVerify(false);
        try {
            List<EasyPoiOrderViewDto> importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiOrderViewDto.class, params);
            if (CollUtil.isEmpty(importList)) {
                throw new CheckedException("导入销售订单数据为空！");
            }

            List<Order> orders = importList.stream().map(i -> Order.builder()
                            .orderNumber(i.getOrderNumber())
                            .factoryDeliveryTime(i.getFactoryDeliveryTime())
                            .build())
                    .filter(i -> StrUtil.isNotBlank(i.getOrderNumber()) && i.getFactoryDeliveryTime() != null)
                    .toList();

            List<List<Order>> list = ListUtil.split(orders, 1000);
            for (List<Order> i : list) {
                if (CollUtil.isEmpty(i)) {
                    continue;
                }

                Map<String, LocalDate> factoryDeliveryTimeMap = i.stream().collect(Collectors.toMap(Order::getOrderNumber, Order::getFactoryDeliveryTime, (a, b) -> a));
                List<String> orderNumberList = i.stream().map(Order::getOrderNumber).filter(StrUtil::isNotBlank).toList();
                List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().orderNumberList(orderNumberList).build());
                if (CollUtil.isEmpty(orderList)) {
                    throw new CheckedException("存在异常的订单数据，请复核数据信息");
                }

                orderBiz.updateBatchById(orderList.stream().map(order -> Order.builder()
                        .id(order.getId())
                        .factoryDeliveryTime(factoryDeliveryTimeMap.get(order.getOrderNumber()))
                        .build()).toList());

            }
        } catch (Exception e) {
            throw new CheckedException("导入失败 : " + e.getMessage());
        }
    }

    /**
     * 导出表格
     *
     * @param response 响应
     * @param queryDto 查询dto
     */
    @Override
    public void exportExcel(HttpServletResponse response, OrderQueryDto queryDto) {
        List<ExcelExportEntity> entityList = new ArrayList<>();
        //根据查询条件先查询数据
        List<OrderViewDto> exportDataList = initExportData(queryDto);

        // 获取尺码列信息和款式-尺码类型映射
        ExcelExportDecorator.ExportSizeInfo exportSizeInfo = excelExportDecorator.buildExportSizeInfo(exportDataList);
        List<ExcelExportDecorator.SizeColumn> globalSizeColumnList = exportSizeInfo.columns();
        Map<String, String> styleIdToSizeTypeCodeMap = exportSizeInfo.styleIdToSizeTypeCodeMap();

        //添加导出列
        initExportColumn(entityList, globalSizeColumnList);

        //写入数据
        List<Map<String, Object>> dataList = new ArrayList<>();
        writeExportData(dataList, exportDataList, globalSizeColumnList, styleIdToSizeTypeCodeMap);

        //创建导出参数
        ExportParams params = new ExportParams();
        params.setType(ExcelType.HSSF);

        //创建sheet
        try {
            String filename = "销售订单 " + DateUtil.format(new Date(), "yyyy-MM-dd HH-mm-ss");
            Workbook sheets = ExcelExportUtil.exportExcel(params, entityList, dataList);
            response.setCharacterEncoding("utf-8");
            response.setHeader("Content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, "UTF-8").replace("+", "%20") + ".xls");
            sheets.write(response.getOutputStream());
        } catch (IOException e) {
            log.error("OrderTaServiceImpl.exportExcel:{}", e.getMessage());
            throw new CheckedException("导出失败");
        }
    }

    @Override
    public void exportOrderExcel(HttpServletResponse response, OrderQueryDto queryDto) {
        List<String> idList = queryDto.getIdList();
        List<OrderViewDto> exportDataList;
        if (CollUtil.isEmpty(idList)) {
            queryDto.setIndex(1);
            queryDto.setSize(10000);
            if (!orderService.initQuery(queryDto)) {
                throw new CheckedException("无数据导出");
            }

            PageInfo<OrderViewDto> pageInfo = orderService.queryPage(queryDto);
            exportDataList = pageInfo != null ? pageInfo.getList() : new ArrayList<>();
        } else {
            // 根据idList查询数据
            PageInfo<OrderViewDto> pageInfo = orderService.queryPage(OrderQueryDto.builder()
                    .idList(idList)
                    .index(1)
                    .size(idList.size())
                    .build());
            exportDataList = pageInfo != null ? pageInfo.getList() : new ArrayList<>();
        }

        if (CollUtil.isEmpty(exportDataList)) {
            throw new CheckedException("当前条件未查询到需要导出的订单数据");
        }

        // 转换为导出对象列表
        List<EasyPoiOrderViewDto> easyPoiOrderList = OrderMapper.INSTANCE.viewList2EasyPoiOrderList(exportDataList);

        try {

            String filename = "销售订单" + DateUtil.format(new Date(), DatePattern.PURE_DATETIME_PATTERN);
            ExcelUtil.exportExcel(easyPoiOrderList, filename, EasyPoiOrderViewDto.class, response);
        } catch (Exception e) {
            log.error("OrderTaServiceImpl.exportOrderExcel:{}", e.getMessage());
            throw new CheckedException("导出失败");
        }
    }

    /**
     * 同步订单
     *
     * @param syncPostVo 同步后vo
     */
    @Override
    public void syncOrder(OrderSyncTaPostVo syncPostVo) {
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(syncPostVo.getBrandId());
        OrderSyncAddDto orderSyncAddDto = OrderMapper.INSTANCE.taSyncVo2SyncAddDto(syncPostVo);
        switch (dataBrandViewDto.getBrandName()) {
            case "斐乐":
            case "斐乐童装":
                orderService.syncOrderInfo(orderSyncAddDto);
                break;
            case "安踏":
            case "安踏大货":
            case "安踏儿童":
            case "安踏快反":
                orderSyncAddDto = new OrderSyncAddDto();
                orderSyncAddDto.setQuarter(syncPostVo.getQuarter());
                orderSyncAddDto.setStage(syncPostVo.getStage());
                orderSyncAddDto.setBrandId(syncPostVo.getBrandId());
                orderSyncAddDto.setOrderBatch(syncPostVo.getOrderBatch());
                orderSyncAddDto.setModelCode(syncPostVo.getModelCode());
                orderService.syncOrderInfoByAisc(orderSyncAddDto);
                break;
            case "赞助":
                orderService.syncOrderInfoByZZMes(ThirdZZMesQueryOrderParam.builder()
                        .stageDictionaryDetailCode(syncPostVo.getStage())
                        .modelCode(syncPostVo.getModelCode())
                        .seriesName(syncPostVo.getSeriesName())
                        .build());
                break;
            default:
                throw new CheckedException("匹配不到同步订单的规则");
        }
    }

    @Override
    public void syncUpdateOrder(OrderSyncTaPostVo syncPostVo) {
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(syncPostVo.getBrandId());
        OrderSyncAddDto orderSyncAddDto = OrderMapper.INSTANCE.taSyncVo2SyncAddDto(syncPostVo);
        switch (dataBrandViewDto.getBrandName()) {
            case "斐乐":
            case "斐乐童装":
                orderSyncAddDto.setUpdateFlag(true);
                orderService.syncOrderInfo(orderSyncAddDto);
                break;
            case "安踏大货":
            case "安踏儿童":
            case "安踏快反":
                orderSyncAddDto = new OrderSyncAddDto();
                orderSyncAddDto.setQuarter(syncPostVo.getQuarter());
                orderSyncAddDto.setStage(syncPostVo.getStage());
                orderSyncAddDto.setBrandId(syncPostVo.getBrandId());
                orderSyncAddDto.setOrderBatch(syncPostVo.getOrderBatch());
                orderSyncAddDto.setModelCode(syncPostVo.getModelCode());
                orderSyncAddDto.setUpdateFlag(true);
                orderService.syncOrderInfoByAisc(orderSyncAddDto);
                break;
            case "赞助":
                orderService.syncOrderInfoByZZMes(ThirdZZMesQueryOrderParam.builder()
                        .stageDictionaryDetailCode(syncPostVo.getStage())
                        .modelCode(syncPostVo.getModelCode())
                        .seriesName(syncPostVo.getSeriesName())
                        .build());
                break;
            default:
                throw new CheckedException("匹配不到同步订单的规则");
        }
    }

    /**
     * 同步fob
     *
     * @param postVo postVo
     */
    @Override
    public void taGetFob(OrderFobPostVo postVo) {
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(postVo.getBrandId());
        OrderSyncAddDto orderSyncAddDto = OrderMapper.INSTANCE.fobPostV2SyncAddDto(postVo);
        switch (dataBrandViewDto.getBrandName()) {
            case "斐乐":
            case "斐乐童装":
                getEscmFob(orderSyncAddDto);
                break;
            case "安踏大货":
            case "安踏儿童":
            case "安踏快反":
                getAsicFob(orderSyncAddDto);
                break;
            default:
                throw new CheckedException("匹配不到同步订单的规则");
        }

    }

    /**
     * 获取ASIC的fob
     *
     * @param orderSyncAddDto 同步订单
     */
    private void getAsicFob(OrderSyncAddDto orderSyncAddDto) {
        if (StrUtil.isBlank(orderSyncAddDto.getModelCode())) {
            throw new CheckedException("请输入款号");
        }

        // 查询款式信息
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder()
                .modelCode(orderSyncAddDto.getModelCode()).quarterDictionaryDetailCode(orderSyncAddDto.getQuarter()).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new CheckedException("请输入正确的款号,查询不到款号款式信息！");
        }
        Map<String, String> modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Model::getModelCode));

        List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();
        // 查询金额表
        List<OrderColorPrice> orderColorPriceList = orderColorPriceBiz.
                queryList(OrderColorPriceQueryDto.builder().styleIdList(modelIdList).build());
        List<OrderColorPrice> updateList = new ArrayList<>();
        for (OrderColorPrice colorPrice : orderColorPriceList) {
            String modelCode = modelMap.get(colorPrice.getStyleId());
            if (StrUtil.isBlank(modelCode)) {
                continue;
            }

            if (StrUtil.isBlank(colorPrice.getPoNumber()) || StrUtil.isBlank(colorPrice.getLineItem())) {
                continue;
            }

            ThirdAiscQueryOrderFobParam queryDto = ThirdAiscQueryOrderFobParam.builder()
                    .styleCode(orderSyncAddDto.getModelCode())
                    .poNo(colorPrice.getPoNumber())
                    .poRowNo(colorPrice.getLineItem())
                    .skc(colorPrice.getArticleNo())
                    .build();
            List<ThirdAiscOrderFobDto> orderFob = aiscClient.getOrderFob(queryDto);
            if (CollUtil.isEmpty(orderFob)) {
                continue;
            }

            orderFob.stream().findFirst().ifPresent(orderFobDto -> {
                updateList.add(OrderColorPrice.builder().id(colorPrice.getId()).fobPrice(orderFobDto.getUnitPrice()).build());

            });

        }

        if (CollUtil.isNotEmpty(updateList)) {
            orderColorPriceBiz.updateBatchById(updateList);
        }

    }

    /**
     * 获取ESCM的fob
     *
     * @param orderSyncAddDto 同步订单
     */
    private void getEscmFob(OrderSyncAddDto orderSyncAddDto) {
        //获取参数的中文
        List<DataDictionaryDetailViewDto> dictDetailList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto
                .builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.ORDER_BATCH.getCode(), SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.QUARTER.getCode()))
                .build());
        // 获取季节
        DataDictionaryDetailViewDto quarter = useDictMapGetData(dictDetailList, SelectDataSource.QUARTER.getCode(), orderSyncAddDto.getQuarter());
        // 获取阶段
        DataDictionaryDetailViewDto stage = null;
        if (StrUtil.isNotBlank(orderSyncAddDto.getStage())) {
            stage = useDictMapGetData(dictDetailList, SelectDataSource.DEVELOPMENT_PHASE.getCode(), orderSyncAddDto.getStage());
        }
        // 查询品牌
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(orderSyncAddDto.getBrandId());
        ThirdEScmQueryOrderDto queryDto = ThirdEScmQueryOrderDto.builder()
                .brand(dataBrandViewDto.getEscmBrandName())
                .Season(quarter.getDictName())
                .styleNo(orderSyncAddDto.getModelCode())
                .build();
        if (stage != null) {
            queryDto.setStage(stage.getDictName());
        }

        List<ThirdEScmFobDto> orderFobList = eScmClient.getOrderFob(queryDto);
        if (CollUtil.isEmpty(orderFobList)) {
            throw new ServiceException("获取不到ESCM的FOB数据");
        }
        Set<String> styleNoSet = orderFobList.stream().map(ThirdEScmFobDto::getStyleNo).filter(Objects::nonNull).collect(Collectors.toSet());
        if (CollUtil.isEmpty(styleNoSet)) {
            throw new ServiceException("获取不到ESCM的款号数据为空");
        }

        // 构建款式查询条件
        ModelQueryDto modelQueryDto = ModelQueryDto.builder().modelCodeList(new ArrayList<>(styleNoSet)).quarterDictionaryDetailCode(quarter.getDictCode())
                .brandId(dataBrandViewDto.getId())
                .build();
        if (stage != null) {
            modelQueryDto.setStageDictionaryDetailCode(stage.getDictCode());
        }
        List<Model> modelList = modelBiz.queryList(modelQueryDto);
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("查询款式信息为空");
        }
        Map<String, List<String>> modelGroup = modelList.stream()
                .collect(Collectors.groupingBy(
                        model -> model.getModelCode() + "-" + model.getQuarterDictionaryDetailName() + "-" + model.getStageDictionaryDetailName(),
                        Collectors.mapping(Model::getId, Collectors.toList())));
        List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();
        //  获取订单颜色价格
        Map<String, List<OrderColorPrice>> orderColorPriceGroup = getOrderColorPriceGroup(modelIdList);

        List<OrderColorPrice> updateOrderColorPrices = new ArrayList<>();
        for (ThirdEScmFobDto eScmFobDto : orderFobList) {
            // 款式key值
            String styleId = eScmFobDto.getStyleNo() + "-" + eScmFobDto.getSeason() + "-" + eScmFobDto.getStage();
            String styleNum = eScmFobDto.getStyleNum();
            if (StrUtil.isBlank(styleNum)) {
                continue;
            }
            styleNum = styleNum.contains("-") ? styleNum.replace("-", "") : styleNum;

            List<String> modelIds = modelGroup.get(styleId);
            if (CollUtil.isEmpty(modelIds)) {
                continue;
            }
            for (String modelId : modelIds) {
                String orderPriceKey = modelId + "-" + styleNum;
                List<OrderColorPrice> orderColorPriceList = orderColorPriceGroup.get(orderPriceKey);
                if (CollUtil.isEmpty(orderColorPriceList)) {
                    continue;
                }
                List<OrderColorPrice> colorPrices = orderColorPriceList.stream()
                        .map(price -> OrderColorPrice.builder().id(price.getId())
                                .fobPrice(eScmFobDto.getFilaFob())
                                .fobUnit(eScmFobDto.getFobUnit())
                                .taxRate(eScmFobDto.getTaxRate())
                                .build()
                        ).toList();
                updateOrderColorPrices.addAll(colorPrices);
            }
        }

        if (CollUtil.isNotEmpty(updateOrderColorPrices)) {
            orderColorPriceBiz.updateBatchById(updateOrderColorPrices);
        }
    }

    /**
     * 获取订单颜色价格
     *
     * @param modelIdList 款式id
     * @return {@link Map }<{@link String }, {@link List }<{@link OrderColorPrice }>>
     */
    private Map<String, List<OrderColorPrice>> getOrderColorPriceGroup(List<String> modelIdList) {
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().styleIdList(modelIdList).build());
        if (CollUtil.isEmpty(orders)) {
            throw new ServiceException("查询销售订单信息为空");
        }

        // 批量查询所有相关的OrderColorPrice
        List<OrderColorPrice> orderColorPrices = orderColorPriceBiz.queryList(OrderColorPriceQueryDto.builder()
                .orderIdList(orders.stream().map(Order::getId).distinct().collect(Collectors.toList()))
                .build());

        return orderColorPrices.stream()
                .collect(Collectors.groupingBy(price -> price.getStyleId() + "-" + price.getArticleNo()));
    }

    /**
     * 同安-将订单同步到sap
     *
     * @param orderQueryDto 查询参数
     * @return {@link Boolean }
     */
    @Override
    @Deprecated
    @Transactional(rollbackFor = Exception.class)
    public Boolean taSyncOrderToSap(OrderQueryDto orderQueryDto) {
        List<String> productNumberList = new ArrayList<>();

        List<OrderViewDto> orders = checkOrder(orderQueryDto, productNumberList);
        // 查询生产订单关联国家表
        List<ProductionOrderCountry> productionOrderCountryList = countryBiz.queryList(ProductionOrderCountryQueryDto
                .builder()
                .productionNumberList(productNumberList)
                .build());
        if (CollUtil.isEmpty(productionOrderCountryList)) {
            throw new ServiceException("同步失败，合并生产订单关联国家失败");
        }

        Map<String, ProductionOrderCountry> productionOrderCountryMap = productionOrderCountryList.stream()
                .collect(Collectors.toMap(ProductionOrderCountry::getId, Function.identity()));

        // 销售订单根据生产订单号+国家+翻单标识进行分组
        Map<String, List<OrderViewDto>> orderMap = orders.stream()
                .collect(Collectors.groupingBy(order -> order.getProductNumber() + "-" + order.getCountryCode() + "-" + order.getReplicationStatus()));
        // 获取基础信息配置里面的数据
        BasicInfoConfigDto basicInfoCong = getBasicInfoCong(LoginHelper.getTenantId(), BasicInfoConfigCodeEnum.SAPDATA.getCode());
        Map<String, DataCustomerViewDto> customerMap = getCustomerMap(orders);

        Map<String, Model> modelMap = getModelMap(productionOrderCountryList);

        // 获取可同步的订单数据集合
        List<ThirdSapSyncTaOrderParam> thirdSapSyncTaOrderParamList =
                getthirdSapSyncTaOrderParamList(productionOrderCountryList, orderMap, basicInfoCong, customerMap, modelMap);

        if (CollUtil.isEmpty(thirdSapSyncTaOrderParamList)) {
            throw new ServiceException("没有可同步的订单");
        }

        Map<String, List<ThirdSapSyncOrderLineDto>> thirdSapSyncOrderLineMap = new HashMap<>();
        List<ThirdSapSyncOrderDto> thirdSapSyncOrderDtos = sapClient.pushTaOrder(thirdSapSyncTaOrderParamList);
        List<ProductionOrderCountry> updateProductionOrderCountryList = new ArrayList<>();
        if (CollUtil.isNotEmpty(thirdSapSyncOrderDtos)) {
            for (ThirdSapSyncOrderDto thirdSapSyncOrderDto : thirdSapSyncOrderDtos) {
                if (!"S02".equals(thirdSapSyncOrderDto.getMsgType())) {
                    throw new ServiceException("SAP同步订单失败: " + thirdSapSyncOrderDto.getMsgText());
                }

                ProductionOrderCountry orderCountry = productionOrderCountryMap.get(thirdSapSyncOrderDto.getMesVbelp());
                if (orderCountry == null) {
                    continue;
                }
                if (StrUtil.isNotBlank(thirdSapSyncOrderDto.getVbeln()) && StrUtil.isNotBlank(thirdSapSyncOrderDto.getPosnr())) {
                    continue;
                }
                orderCountry.setVbeln(thirdSapSyncOrderDto.getVbeln());
                orderCountry.setPosnr(thirdSapSyncOrderDto.getPosnr());
                updateProductionOrderCountryList.add(orderCountry);
                thirdSapSyncOrderLineMap.put(orderCountry.getId(), thirdSapSyncOrderDto.getLines());
            }
        }

        boolean flag = false;
        if (CollUtil.isNotEmpty(updateProductionOrderCountryList)) {
            flag = countryBiz.updateBatchById(updateProductionOrderCountryList);
        }

        // 维护尺码行号
        this.productionOrderCountrySizeSaveLine(thirdSapSyncOrderLineMap);

        return flag;
    }

    private List<ThirdSapSyncTaOrderParam> getthirdSapSyncTaOrderParamList(List<ProductionOrderCountry> productionOrderCountryList,
                                                                           Map<String, List<OrderViewDto>> orderMap, BasicInfoConfigDto basicInfoCong,
                                                                           Map<String, DataCustomerViewDto> customerMap, Map<String, Model> modelMap) {
        List<ThirdSapSyncTaOrderParam> thirdSapSyncTaOrderParamList = new ArrayList<>();

        for (ProductionOrderCountry orderCountry : productionOrderCountryList) {
            String orderKey = orderCountry.getProductionNumber() + "-" + orderCountry.getCountryCode() + "-" + orderCountry.getReplicationStatus();
            List<OrderViewDto> orderViewDtoList = orderMap.get(orderKey);
            if (CollUtil.isEmpty(orderViewDtoList)) {
                continue;
            }

            String[] orderStrResult = getOrderStr(orderViewDtoList);
            String customerId = orderStrResult[0];
            String serviceCustomerId = orderStrResult[1];

            ThirdSapSyncTaOrderParam sapSyncTaOrderParam = new ThirdSapSyncTaOrderParam();

            sapSyncTaOrderParam.setFshMgAt1(orderCountry.getSuitModelCode());
            if (StrUtil.isNotBlank(orderCountry.getSuit())) {
                sapSyncTaOrderParam.setMatnr(orderCountry.getArticleNo() + "/" + orderCountry.getSuit());
            } else {
                sapSyncTaOrderParam.setMatnr(orderCountry.getArticleNo());
            }
            sapSyncTaOrderParam.setAuart(OrderType.Z021.getCode());
            sapSyncTaOrderParam.setVkorg(basicInfoCong.getExdStr1());
            sapSyncTaOrderParam.setWerks(basicInfoCong.getName());
            sapSyncTaOrderParam.setVtweg(String.valueOf(10));
            sapSyncTaOrderParam.setSpart(SpartType.SPART_FZ.getCode());

            if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(customerId)) {
                sapSyncTaOrderParam.setKunnr(customerMap.get(customerId).getCode());
            }

            if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(serviceCustomerId)) {
                sapSyncTaOrderParam.setKunwe(customerMap.get(serviceCustomerId).getCode());
            }

            sapSyncTaOrderParam.setKvgr3(KvgrBatchType.KVGR_BATCH_ZZD.getCode());

            String stageDictionaryDetailName = Optional.ofNullable(modelMap.getOrDefault(orderCountry.getModelId(), new Model()).getStageDictionaryDetailName()).orElse("");
            setKvgr1(stageDictionaryDetailName, sapSyncTaOrderParam);

            OrderViewDto orderViewDto = orderViewDtoList.get(0);
            sapSyncTaOrderParam.setKvgr2(KvgrBrandType.getNameByCode(commonLogic.brandToSapBrand(orderViewDto.getBrandName())));
            sapSyncTaOrderParam.setKvgr22(KvgrSizeType.getNameByCode(commonLogic.brandToBrandSize(orderViewDto.getBrandName())));
            sapSyncTaOrderParam.setZstage(orderViewDto.getStageDictionaryDetailName());
            sapSyncTaOrderParam.setBstnk(orderViewDto.getCustomerExample());
            // 与种苗确认 SAP里该字段没有使用不重要 故取订单的交期（不准确）
            sapSyncTaOrderParam.setEdatu(LocalDateTimeUtil.format(orderViewDto.getDeliveryTime(), "yyyyMMdd"));
            sapSyncTaOrderParam.setUmson("");
            //非免费行项目，必须填写，固定为Z001
            sapSyncTaOrderParam.setKschl("Z001");

            if (CollUtil.isNotEmpty(orderViewDto.getPriceList())) {
                orderViewDto.getPriceList().stream().filter(price -> price.getArticleNo().equals(orderCountry.getArticleNo()))
                        .findFirst().ifPresent(price -> {
                            sapSyncTaOrderParam.setKbetr(String.valueOf(Optional.ofNullable(price.getFobPrice()).orElse(BigDecimal.ZERO)));
                        });
            }

            // 获取尺码信息
            List<OrderDetailsViewDto> orderDetailsViewDtoList = new ArrayList<>();
            for (OrderViewDto viewDto : orderViewDtoList) {
                if (CollUtil.isEmpty(viewDto.getDetailList())) {
                    continue;
                }
                List<OrderDetailsViewDto> orderDetailsViewDtos = viewDto.getDetailList()
                        .stream().filter(detail -> detail.getArticleNo().equals(orderCountry.getArticleNo()))
                        .toList();
                orderDetailsViewDtoList.addAll(orderDetailsViewDtos);
            }

            if (CollUtil.isNotEmpty(orderDetailsViewDtoList)) {
                sapSyncTaOrderParam.setKwmeng(String.valueOf(orderDetailsViewDtoList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum()));
                orderDetailsViewDtoList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures, Collectors.summingLong(OrderDetailsViewDto::getNumber))).forEach((measures, number) -> {
                    String title = commonLogic.brandSizeToSapSizeTitle(sapSyncTaOrderParam.getKvgr22(), measures);
                    if (StrUtil.isNotBlank(title)) {
                        title = StrUtil.upperFirst(title.toLowerCase());
                        ReflectUtil.invoke(sapSyncTaOrderParam, "set" + title, String.valueOf(number));
                    }
                });
            }

            sapSyncTaOrderParam.setAudat(LocalDateTimeUtil.format(orderCountry.getCreateTime().toLocalDate(), "yyyyMMdd"));
            sapSyncTaOrderParam.setVrkme(orderViewDto.getOrderUnitName());
            sapSyncTaOrderParam.setMesVbeln(orderCountry.getProductionNumber());
            sapSyncTaOrderParam.setMesVbelp(orderCountry.getId());

            if (StrUtil.isNotBlank(orderCountry.getVbeln()) && StrUtil.isNotBlank(orderCountry.getPosnr())) {
                sapSyncTaOrderParam.setType("U");
                sapSyncTaOrderParam.setVbelnCr(orderCountry.getVbeln());
                sapSyncTaOrderParam.setPosnrCr(orderCountry.getPosnr());
            } else {
                sapSyncTaOrderParam.setType("I");
            }

            thirdSapSyncTaOrderParamList.add(sapSyncTaOrderParam);
        }
        return thirdSapSyncTaOrderParamList;
    }

    private static void setKvgr1(String stageDictionaryDetailName, ThirdSapSyncTaOrderParam sapSyncTaOrderParam) {
        if (stageDictionaryDetailName.contains("补单")) {
            sapSyncTaOrderParam.setKvgr1("20");
        } else if (stageDictionaryDetailName.contains("补款")) {
            sapSyncTaOrderParam.setKvgr1("30");
        } else {
            sapSyncTaOrderParam.setKvgr1("10");
        }
    }

    private Map<String, Model> getModelMap(List<ProductionOrderCountry> productionOrderCountryList) {
        if (CollectionUtil.isEmpty(productionOrderCountryList)) {
            return Collections.emptyMap();
        }

        List<String> modelIdList = productionOrderCountryList.stream().map(ProductionOrderCountry::getModelId).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isEmpty(modelIdList)) {
            return Collections.emptyMap();
        }

        return commonLogic.getModelMap(modelIdList);
    }

    /**
     * 维护生产订单国家尺码的SAP行号信息
     * <p>
     * 该方法用于将SAP系统返回的订单行号信息同步到本地数据库的生产订单国家尺码表中。
     * 通过尺码匹配，将SAP的vbelp字段更新到对应的尺码记录中。
     * </p>
     *
     * @param thirdSapSyncOrderLineMap SAP同步订单行号数据映射表
     *                                 key: 生产订单国家ID
     *                                 value: 该国家对应的SAP订单行号列表
     */
    private void productionOrderCountrySizeSaveLine(Map<String, List<ThirdSapSyncOrderLineDto>> thirdSapSyncOrderLineMap) {
        // 1. 参数校验：检查SAP行号数据是否为空
        if (CollectionUtil.isEmpty(thirdSapSyncOrderLineMap)) {
            return;
        }

        // 2. 提取有效的生产订单国家ID列表（过滤空值）
        List<String> productionOrderCountryIdList = thirdSapSyncOrderLineMap.keySet().stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(productionOrderCountryIdList)) {
            return;
        }

        // 3. 查询相关的生产订单国家尺码数据
        List<ProductionOrderCountrySize> productionOrderCountrySizeList = countrySizeBiz.queryList(
                ProductionOrderCountrySizeQueryDto.builder()
                        .productionOrderCountryIdList(productionOrderCountryIdList)
                        .build());

        if (CollUtil.isEmpty(productionOrderCountrySizeList)) {
            return;
        }

        // 4. 构建数据映射关系，提高查询效率
        // 4.1 按生产订单国家ID分组
        Map<String, List<ProductionOrderCountrySize>> productionOrderCountrySizeMap = productionOrderCountrySizeList.stream()
                .collect(Collectors.groupingBy(ProductionOrderCountrySize::getProductionOrderCountryId));

        // 5. 待更新的尺码行号数据列表
        List<ProductionOrderCountrySize> updateProductionOrderCountrySizeList = new ArrayList<>();

        // 6. 遍历每个生产订单国家，处理SAP行号同步
        for (Map.Entry<String, List<ProductionOrderCountrySize>> entry : productionOrderCountrySizeMap.entrySet()) {
            String productionOrderCountryId = entry.getKey();
            List<ProductionOrderCountrySize> productionOrderCountrySizes = entry.getValue();

            // 6.1 检查本地尺码数据是否为空
            if (CollectionUtil.isEmpty(productionOrderCountrySizes)) {
                continue;
            }

            // 6.2 获取该国家对应的SAP行号数据
            List<ThirdSapSyncOrderLineDto> thirdSapSyncOrderLines = thirdSapSyncOrderLineMap.get(productionOrderCountryId);
            if (CollUtil.isEmpty(thirdSapSyncOrderLines)) {
                continue;
            }

            // 6.3 构建尺码到生产订单国家尺码的映射，用于快速查找
            Map<String, ProductionOrderCountrySize> sizeToProductionOrderCountrySizeMap = productionOrderCountrySizes.stream()
                    .collect(Collectors.toMap(
                            ProductionOrderCountrySize::getMeasures,
                            productionOrderCountrySize -> productionOrderCountrySize,
                            // 处理尺码重复的情况（理论上不应该出现）
                            (existing, replacement) -> existing
                    ));

            // 6.4 遍历SAP行号数据，匹配并更新本地尺码记录
            for (ThirdSapSyncOrderLineDto thirdSapSyncOrderLineDto : thirdSapSyncOrderLines) {
                String sapSize = thirdSapSyncOrderLineDto.getSize();
                String sapVbelp = thirdSapSyncOrderLineDto.getVbelp();

                // 检查SAP尺码和行号是否为空
                if (StrUtil.isBlank(sapSize) || StrUtil.isBlank(sapVbelp)) {
                    continue;
                }

                // 通过尺码匹配本地记录
                ProductionOrderCountrySize productionOrderCountrySize = sizeToProductionOrderCountrySizeMap.get(sapSize);
                if (productionOrderCountrySize == null) {
                    // 未找到匹配的尺码记录，可能是数据不一致，记录日志但继续处理
                    continue;
                }

                // 6.5 更新SAP行号信息
                productionOrderCountrySize.setVbelp(sapVbelp);
                updateProductionOrderCountrySizeList.add(productionOrderCountrySize);
            }
        }

        // 7. 批量更新数据库中的尺码行号信息
        if (CollUtil.isNotEmpty(updateProductionOrderCountrySizeList)) {
            boolean updateResult = countrySizeBiz.updateBatchById(updateProductionOrderCountrySizeList);
            if (!updateResult) {
                // 批量更新失败，这里可以添加错误日志记录或异常处理
                throw new ServiceException("生产订单国家尺码SAP行号批量更新失败");
            }
        }
    }

    /**
     *  获取值
     *
     * @param orderViewDtoList 订单信息
     * @return String数组，按顺序包含：[customerId, serviceCustomerId, countryCode]
     */
    private String[] getOrderStr(List<OrderViewDto> orderViewDtoList) {
        String customerId = "";
        String serviceCustomerId = "";
        String countryCode = "";

        for (OrderViewDto orderViewDto : orderViewDtoList) {
            if (StrUtil.isNotBlank(orderViewDto.getCustomerId())) {
                customerId = orderViewDto.getCustomerId();
            }
            if (StrUtil.isNotBlank(orderViewDto.getServiceCustomerId())) {
                serviceCustomerId = orderViewDto.getServiceCustomerId();
            }
            if (StrUtil.isNotBlank(orderViewDto.getCountryCode())) {
                countryCode = orderViewDto.getCountryCode();
            }

            // 如果所有值都找到了，可以提前结束循环
            if (StrUtil.isNotBlank(customerId) && StrUtil.isNotBlank(serviceCustomerId) && StrUtil.isNotBlank(countryCode)) {
                break;
            }
        }

        return new String[]{customerId, serviceCustomerId, countryCode};
    }


    /**
     * 获取订单的供应商
     *
     * @param orders 订单列表
     * @return {@link Map }<{@link String }, {@link DataCustomerViewDto }>
     */
    private Map<String, DataCustomerViewDto> getCustomerMap(List<OrderViewDto> orders) {
        Map<String, DataCustomerViewDto> customerMap = null;
        if (CollUtil.isNotEmpty(orders)) {
            //客户与送达方
            List<String> allCustomerId = new ArrayList<>(orders.stream().map(OrderViewDto::getCustomerId).distinct().toList());
            allCustomerId.addAll(orders.stream().map(OrderViewDto::getServiceCustomerId).distinct().toList());
            if (CollUtil.isNotEmpty(allCustomerId)) {
                List<DataCustomerViewDto> customerList = customerClient.queryList(DataCustomerQueryDto.builder().idList(
                        allCustomerId.stream().filter(StrUtil::isNotBlank).distinct().toList()
                ).build());
                if (CollUtil.isNotEmpty(customerList)) {
                    customerMap = customerList.stream().collect(Collectors.toMap(DataCustomerViewDto::getId, Function.identity()));
                }
            }
        }
        return customerMap;
    }

    /**
     * sap同步订单
     *
     * @param tenantId 租户id
     * @param sapData  sap数据
     * @return {@link String }
     */
    private BasicInfoConfigDto getBasicInfoCong(String tenantId, String sapData) {
        List<BasicInfoConfigDto> basicInfoConfigDtoList = dataBasicInfoConfigClient
                .queryListByParentCode(tenantId, sapData);

        if (CollUtil.isEmpty(basicInfoConfigDtoList)) {
            return BasicInfoConfigDto.builder().name("1C01").exdStr1("1C10").build();
        }

        for (BasicInfoConfigDto configDto : basicInfoConfigDtoList) {
            if (tenantId.equals(configDto.getCode())) {
                return configDto;
            }
        }

        return BasicInfoConfigDto.builder().name("1C01").exdStr1("1C10").build();
    }

    /**
     * 同安-检查订单
     *
     * @param orderQueryDto 查询参数
     * @return {@link List }<{@link Order }>
     */
    private List<OrderViewDto> checkOrder(OrderQueryDto orderQueryDto, List<String> productionNumberList) {
        if (CollUtil.isEmpty(orderQueryDto.getIdList())) {
            throw new ServiceException("请选择要同步的订单！");
        }
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder()
                .idList(orderQueryDto.getIdList()).auditStatus(true).orderBatch(OrderBatchEnum.OFFICIAL_ORDER.getCode()).build());
        if (CollUtil.isEmpty(orders)) {
            throw new ServiceException("查询不到批次为正式订单对应的销售订单！");
        }
        // 判断是否存在未审核的订单
        List<String> unAuditCode = new ArrayList<>();
        for (Order order : orders) {
            if (!order.getAuditStatus()) {
                unAuditCode.add(order.getOrderNumber());
            }
            if (StrUtil.isNotBlank(order.getProductNumber())) {
                productionNumberList.addAll(Arrays.asList(order.getProductNumber().split(",")));
            }

        }

        if (CollUtil.isNotEmpty(unAuditCode)) {
            throw new ServiceException("存在未审核的订单：" + String.join(",", unAuditCode));
        }

        // 查询对应的关联中间表找出对应的生产订单因为同步SAP是用生产对应的数量;
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.
                queryList(OrderProductionLinkQueryDto.builder().productionNumberList(productionNumberList).build());
        List<String> orderIdList = orderProductionLinks.stream()
                .map(OrderProductionLink::getOrderId).distinct().toList();
        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
        return getOrderViewDtoList(orderList);
    }

    /**
     * 销售订单列表
     *
     * @param orders 订单列表
     * @return {@link List }<{@link OrderViewDto }>
     */
    private List<OrderViewDto> getOrderViewDtoList(List<Order> orders) {
        List<String> orderIdList = orders.stream().map(Order::getId).distinct().toList();
        Map<String, List<OrderDetails>> orderDetailGroup = getOrderDetailGroup(orderIdList);
        List<OrderViewDto> orderViewDtoList = OrderMapper.INSTANCE.entityList2ViewDtoList(orders);
        Map<String, Model> modelMap = commonLogic.getModelMap(orderViewDtoList.stream().map(OrderViewDto::getStyleId).toList());

        //获取交期
        List<OrderColorPrice> orderColorPriceList = orderColorPriceBiz.queryList(OrderColorPriceQueryDto
                .builder().orderIdList(orderIdList).build());
        Map<String, List<OrderColorPrice>> orderColorPriceGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(orderColorPriceList)) {
            orderColorPriceGroup = orderColorPriceList.stream().collect(Collectors.groupingBy(OrderColorPrice::getOrderId));
        }

        List<String> stageList = CollUtil.toList("首样", "头版", "一选", "二选", "销样", "封样", "大货", "其他");
        for (OrderViewDto viewDto : orderViewDtoList) {
            viewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetailGroup.getOrDefault(viewDto.getId(), new ArrayList<>())));
            viewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(orderColorPriceGroup.getOrDefault(viewDto.getId(), new ArrayList<>())));
            Model model = modelMap.get(viewDto.getStyleId());
            if (model != null) {
                viewDto.setModelCode(model.getModelCode());
                viewDto.setBrandName(model.getBrandName());
                viewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
            viewDto.setReplicationStatus(0);
            if (!CollUtil.contains(stageList, viewDto.getStageDictionaryDetailName())) {
                viewDto.setReplicationStatus(1);
            }
        }
        return orderViewDtoList;
    }

    /**
     * 订单列表转换成视图列表
     *
     * @param orderIdList 订单列表
     * @return {@link Map }<{@link String }, {@link List }<{@link OrderDetails }>>
     */
    private Map<String, List<OrderDetails>> getOrderDetailGroup(List<String> orderIdList) {

        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        if (CollUtil.isEmpty(orderDetails)) {
            throw new ServiceException("查询不到对应的销售订单尺码明细！");
        }
        return orderDetails.stream()
                .filter(s -> s.getNumber() != null)
                .collect(Collectors.groupingBy(OrderDetails::getOrderId));
    }


    /**
     * 通过字典MAP获取指定key对应的数据
     *
     * @param dictDetailList dict详细列表
     * @param selectCode     选择代码
     * @param paramCode      param代码
     * @return {@link DataDictionaryDetailViewDto}
     */
    private DataDictionaryDetailViewDto useDictMapGetData(List<DataDictionaryDetailViewDto> dictDetailList, String selectCode, String paramCode) {
        return dictDetailList.stream().filter(i -> i.getDictionaryCode().equals(selectCode) && i.getDictCode().equals(paramCode))
                .findFirst().orElse(null);
    }

    /**
     * 初始化导出数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderViewDto }>
     */
    private List<OrderViewDto> initExportData(OrderQueryDto queryDto) {
        List<Order> orders;
        if (CollUtil.isNotEmpty(queryDto.getIdList())) {
            orders = orderBiz.queryList(OrderQueryDto.builder().idList(queryDto.getIdList()).build());
        } else {
            if (!orderService.initQuery(queryDto)) {
                throw new CheckedException("无数据导出");
            }
            orders = orderBiz.queryList(queryDto);
        }
        if (CollUtil.isEmpty(orders)) {
            throw new CheckedException("无数据导出");
        }

        List<OrderViewDto> orderViewDtoList = OrderMapper.INSTANCE.entityList2ViewDtoList(orders);
        //查询颜色尺码列表
        List<String> orderIdList = orderViewDtoList.stream().map(OrderViewDto::getId).distinct().toList();
        List<OrderColorPrice> orderColorPrices = orderColorPriceBiz.queryList(OrderColorPriceQueryDto.builder().orderIdList(orderIdList).build());
        Map<String, List<OrderColorPrice>> colorPriceMap = null;
        if (CollUtil.isNotEmpty(orderColorPrices)) {
            colorPriceMap = orderColorPrices.stream().collect(Collectors.groupingBy(OrderColorPrice::getOrderId));
        }

        //查询订单明细表
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        Map<String, List<OrderDetails>> orderDetailsMap = null;
        if (CollUtil.isNotEmpty(orderDetails)) {
            orderDetailsMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));
        }

        for (OrderViewDto orderViewDto : orderViewDtoList) {
            if (CollUtil.isNotEmpty(orderDetailsMap) && orderDetailsMap.containsKey(orderViewDto.getId())) {
                List<OrderDetails> tmpOrderDetails = orderDetailsMap.get(orderViewDto.getId());
                orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(tmpOrderDetails));
                orderViewDto.setOrderQuality(tmpOrderDetails.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetails::getNumber).sum());
            }
            if (CollUtil.isNotEmpty(colorPriceMap) && colorPriceMap.containsKey(orderViewDto.getId())) {
                List<OrderColorPrice> tmpOrderColorPrice = colorPriceMap.get(orderViewDto.getId());
                orderViewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(tmpOrderColorPrice));
            }
        }

        return orderViewDtoList;
    }

    /**
     * 写入导出数据
     *
     * @param dataList       数据列表
     * @param exportDataList 导出数据列表
     */
    private void writeExportData(List<Map<String, Object>> dataList, List<OrderViewDto> exportDataList, List<ExcelExportDecorator.SizeColumn> globalSizeColumnList, Map<String, String> styleIdToSizeTypeCodeMap) {
        if (CollUtil.isNotEmpty(exportDataList)) {
            List<String> modelIdList = exportDataList.stream().map(OrderViewDto::getStyleId).distinct().toList();
            Map<String, ModelViewDto> modelViewMap = commonLogic.getModelViewMap(modelIdList);

            // 按款号和货号排序
            exportDataList.sort((order1, order2) -> {
                // 获取款号进行第一级排序
                String styleNo1 = Optional.ofNullable(order1.getStyleId())
                        .map(modelViewMap::get)
                        .map(ModelViewDto::getModelCode)
                        .orElse("");

                String styleNo2 = Optional.ofNullable(order2.getStyleId())
                        .map(modelViewMap::get)
                        .map(ModelViewDto::getModelCode)
                        .orElse("");

                int styleCompare = styleNo1.compareTo(styleNo2);
                if (styleCompare != 0) {
                    return styleCompare;
                }

                // 款号相同，按第一个货号进行第二级排序
                String articleNo1 = CollUtil.isNotEmpty(order1.getPriceList()) ?
                        order1.getPriceList().get(0).getArticleNo() : "";
                String articleNo2 = CollUtil.isNotEmpty(order2.getPriceList()) ?
                        order2.getPriceList().get(0).getArticleNo() : "";

                return articleNo1.compareTo(articleNo2);
            });

            for (OrderViewDto orderViewDto : exportDataList) {
                if (CollUtil.isNotEmpty(orderViewDto.getPriceList())) {
                    for (OrderColorPriceViewDto orderColorPriceViewDto : orderViewDto.getPriceList()) {
                        Map<String, Object> data = new HashMap<>();
                        //id
                        data.put("orderNumber", orderViewDto.getOrderNumber());
                        //销售需求单号
                        data.put("salesRequirementId", orderColorPriceViewDto.getSalesRequirementId());
                        //销售需求行号
                        data.put("salesRequirementLineNum", orderColorPriceViewDto.getSalesRequirementLineNum());
                        //采购单号
                        data.put("poNumber", orderColorPriceViewDto.getPoNumber());
                        //行项目号
                        data.put("lineItem", orderColorPriceViewDto.getLineItem());

                        if (CollUtil.isNotEmpty(modelViewMap) && modelViewMap.containsKey(orderViewDto.getStyleId())) {
                            ModelViewDto modelViewDto = modelViewMap.get(orderViewDto.getStyleId());
                            //款号
                            data.put("styleNo", modelViewDto.getModelCode());
                            //季度
                            data.put("quarter", modelViewDto.getQuarterDictionaryDetailName());
                            //品牌
                            data.put("brand", modelViewDto.getBrandName());
                            //品名
                            data.put("styleClassify", modelViewDto.getStyleClassifyName());
                            //阶段
                            data.put("stage", modelViewDto.getStageDictionaryDetailName());
                            //针梭织
                            data.put("knitWoven", modelViewDto.getKnitWovenDictionaryDetailName());
                            //业务板块
                            data.put("businessPiece", modelViewDto.getBusinessPieceName());
                            //系列
                            data.put("series", modelViewDto.getSeriesName());
                            //特殊工艺
                            data.put("specialProcess", modelViewDto.getSpecialProcess());
                        }
                        //开发款号
                        data.put("developmentStyleNo", orderViewDto.getDevelopmentStyleNo());
                        //订单批次
                        data.put("orderBatchName", orderViewDto.getOrderBatchName());
                        //应季属性
                        data.put("seasonalType", orderViewDto.getSeasonalType());
                        //子系列
                        data.put("subSeries", orderViewDto.getSubSeries());
                        //开发成品供应商
                        data.put("finishedProductSupplier", orderViewDto.getFinishedProductSupplier());
                        //国家
                        data.put("countryName", orderViewDto.getCountryName());
                        //国家代码
                        data.put("countryCode", orderViewDto.getCountryCode());
                        //仓库
                        data.put("warehouseName", orderViewDto.getWarehouseName());
                        //货号
                        data.put("articleNo", orderColorPriceViewDto.getArticleNo());
                        //开发货号
                        data.put("styleNum", orderColorPriceViewDto.getStyleNum());
                        //颜色
                        data.put("colour", orderColorPriceViewDto.getColour());
                        //零售价
                        data.put("price", orderColorPriceViewDto.getPrice());
                        //二选备料数量
                        data.put("secondOptionMaterialQuantity", orderColorPriceViewDto.getSecondOptionMaterialQuantity());
                        //模糊数量
                        data.put("prospectQuantity", orderViewDto.getProspectQuantity());
                        //精准数量
                        data.put("accurateQuantity", orderColorPriceViewDto.getAccurateQuantity());
                        //订单数量
                        data.put("orderQuality", orderViewDto.getOrderQuality());
                        //订单单位
                        data.put("orderUnit", orderViewDto.getOrderUnitName());
                        //合同交期
                        data.put("deliveryTime", orderViewDto.getDeliveryTime());
                        //材料要求配套期
                        data.put("fabricConfirmation", orderColorPriceViewDto.getFabricConfirmation());
                        //供应链需求合同期
                        data.put("scmRequiredContractDate", orderColorPriceViewDto.getScmRequiredContractDate());
                        //供应商采购主体编码
                        data.put("procurementEntityCode", orderColorPriceViewDto.getProcurementEntityCode());
                        //供应商采购主体
                        data.put("supplierProcurementEntity", orderColorPriceViewDto.getSupplierProcurementEntity());
                        //主责方
                        data.put("responsibleParty", orderColorPriceViewDto.getResponsibleParty());
                        //原因分类
                        data.put("reasonCategory", orderColorPriceViewDto.getReasonCategory());
                        //二级供应商
                        data.put("secondarySupplier", orderColorPriceViewDto.getSecondarySupplier());
                        //成衣厂复期
                        data.put("garmentFactoryConfirmationPeriod", orderColorPriceViewDto.getGarmentFactoryConfirmationPeriod());
                        //成衣厂复材料期
                        data.put("garmentFactoryMaterialConfirmationPeriod", orderColorPriceViewDto.getGarmentFactoryMaterialConfirmationPeriod());
                        //要求最晚材料配套期限
                        data.put("latestMaterialMatchingPeriod", orderColorPriceViewDto.getLatestMaterialMatchingPeriod());
                        //FILA生产周期
                        data.put("filaProductionCycle", orderColorPriceViewDto.getFilaProductionCycle());
                        //备注
                        data.put("memo", orderColorPriceViewDto.getMemo());
                        //写入尺码 - 按基础尺码表排序
                        excelExportDecorator.addSortedSizeData(data, orderViewDto, orderColorPriceViewDto, globalSizeColumnList, styleIdToSizeTypeCodeMap);

                        dataList.add(data);
                    }
                }
            }
        }
    }

    /**
     * 初始化导出列
     *
     * @param entityList 实体名单
     */
    private void initExportColumn(List<ExcelExportEntity> entityList, List<ExcelExportDecorator.SizeColumn> globalSizeColumnList) {
        entityList.add(new ExcelExportEntity("销售订单号", "orderNumber"));
        entityList.add(new ExcelExportEntity("销售需求单号", "salesRequirementId"));
        entityList.add(new ExcelExportEntity("销售需求行号", "salesRequirementLineNum"));
        entityList.add(new ExcelExportEntity("采购单号", "poNumber"));
        entityList.add(new ExcelExportEntity("行项目号", "lineItem"));
        entityList.add(new ExcelExportEntity("款号", "styleNo"));
        entityList.add(new ExcelExportEntity("开发款号", "developmentStyleNo"));
        entityList.add(new ExcelExportEntity("季度", "quarter"));
        entityList.add(new ExcelExportEntity("品牌", "brand"));
        entityList.add(new ExcelExportEntity("品名", "styleClassify"));
        entityList.add(new ExcelExportEntity("阶段", "stage"));
        entityList.add(new ExcelExportEntity("订单批次", "orderBatchName"));
        entityList.add(new ExcelExportEntity("应季属性", "seasonalType"));
        entityList.add(new ExcelExportEntity("针梭织", "knitWoven"));
        entityList.add(new ExcelExportEntity("业务板块", "businessPiece"));
        entityList.add(new ExcelExportEntity("系列", "series"));
        entityList.add(new ExcelExportEntity("子系列", "subSeries"));
        entityList.add(new ExcelExportEntity("成品供应商", "finishedProductSupplier"));
        entityList.add(new ExcelExportEntity("国家代码", "countryCode"));
        entityList.add(new ExcelExportEntity("国家", "countryName"));
        entityList.add(new ExcelExportEntity("仓库", "warehouseName"));
        entityList.add(new ExcelExportEntity("货号", "articleNo"));
        entityList.add(new ExcelExportEntity("开发货号", "styleNum"));
        entityList.add(new ExcelExportEntity("颜色", "colour"));
        entityList.add(new ExcelExportEntity("零售价", "price"));
        entityList.add(new ExcelExportEntity("二选备料数量", "secondOptionMaterialQuantity"));
        entityList.add(new ExcelExportEntity("模糊数量", "prospectQuantity"));
        entityList.add(new ExcelExportEntity("精准数量", "accurateQuantity"));
        entityList.add(new ExcelExportEntity("订单数量", "orderQuality"));
        entityList.add(new ExcelExportEntity("订单单位", "orderUnit"));
        entityList.add(new ExcelExportEntity("合同交期", "deliveryTime"));
        entityList.add(new ExcelExportEntity("材料要求配套期", "fabricConfirmation"));
        entityList.add(new ExcelExportEntity("特殊工艺", "specialProcess"));
        entityList.add(new ExcelExportEntity("供应链需求合同期", "scmRequiredContractDate"));
        entityList.add(new ExcelExportEntity("供应商采购主体编码", "procurementEntityCode"));
        entityList.add(new ExcelExportEntity("供应商采购主体", "supplierProcurementEntity"));
        entityList.add(new ExcelExportEntity("主责方", "responsibleParty"));
        entityList.add(new ExcelExportEntity("原因分类", "reasonCategory"));
        entityList.add(new ExcelExportEntity("二级供应商", "secondarySupplier"));
        entityList.add(new ExcelExportEntity("成衣厂复期", "garmentFactoryConfirmationPeriod"));
        entityList.add(new ExcelExportEntity("成衣厂复材料期", "garmentFactoryMaterialConfirmationPeriod"));
        entityList.add(new ExcelExportEntity("要求最晚材料配套期", "latestMaterialMatchingPeriod"));
        entityList.add(new ExcelExportEntity("FILA生产周期", "filaProductionCycle"));
        entityList.add(new ExcelExportEntity("备注", "memo"));
        //写入尺码表头 - 按基础尺码表排序
        for (ExcelExportDecorator.SizeColumn column : globalSizeColumnList) {
            ExcelExportEntity sizeEntity = new ExcelExportEntity(column.displayName(), column.uniqueId());
            // 设置单元格格式为整数数值类型
            sizeEntity.setNumFormat("0");
            sizeEntity.setType(BaseTypeConstants.DOUBLE_TYPE);
            entityList.add(sizeEntity);
        }
    }

    /**
     * 检查数据
     *
     * @param importList 导入列表
     */
    private void checkData(List<Map<String, Object>> importList) {
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("导入数据为空，请检查当前导入的文件");
        }
        //检查款号
        checkColumn(importList, "款号");
        //检查季度
        checkColumn(importList, "季度");
        //检查阶段
        checkColumn(importList, "阶段");
        //检查订单属性
        checkColumn(importList, "订单属性");
        //检查订单批次
        checkColumn(importList, "订单批次");
        //检查客户名称
        checkColumn(importList, "客户名称");
        //检查销售国家
        checkColumn(importList, "销售国家");
        //检查计量单位
        checkColumn(importList, "计量单位");
        //检查合同交期
        checkColumn(importList, "合同交期");
        //检查货号
        checkColumn(importList, "货号");
        //检查零售价
        checkColumn(importList, "零售价");
    }

    /**
     * 检验空字段
     *
     * @param importList 导入列表
     * @param columnName 列名
     */
    private void checkColumn(List<Map<String, Object>> importList, String columnName) {
        List<String> modelCodeBlankList = importList.stream().map(i -> Convert.toStr(i.get(columnName))).filter(StrUtil::isBlank).toList();
        if (CollUtil.isNotEmpty(modelCodeBlankList)) {
            throw new CheckedException("存在" + columnName + "为空的记录，请检查");
        }
    }


    /**
     * 数据转换
     *
     * @param importList 导入列表
     * @return {@link List }<{@link OrderAddDto }>
     */
    private void resolveAndSave(List<Map<String, Object>> importList) {
        List<OrderAddDto> batchAddList = new ArrayList<>();
        List<OrderColorPriceAddDto> batchColorPricesList = new ArrayList<>();
        List<OrderDetailsAddDto> batchAddDetailList = new ArrayList<>();
        if (CollUtil.isEmpty(importList)) {
            return;
        }
        //获取所有的款号以及款号的键值对
        List<String> modelCodeList = importList.stream().map(i -> Convert.toStr(i.get("款号"))).distinct().toList();
        Map<String, List<Model>> modelMap = null;
        Map<String, List<ModelSize>> modelSizeMap = null;
        Map<String, List<ModelColourGroup>> modelColourGroupMap = null;
        HashMap<String, String> oldArticleAndSuitJoint = new HashMap<>();
        if (CollUtil.isNotEmpty(modelCodeList)) {
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                modelMap = modelList.stream().collect(Collectors.groupingBy(i -> i.getModelCode() + i.getQuarterDictionaryDetailName() + i.getStageDictionaryDetailName()));
            }
            //获取款式的所有尺码
            List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();
            modelSizeMap = getModelSizeMap(modelIdList, modelSizeMap);

            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelColourGroups)) {
                modelColourGroupMap = modelColourGroups.stream().collect(Collectors.groupingBy(ModelColourGroup::getColourArticleNo));
            }
            getOldArticleAndSuitJoint(oldArticleAndSuitJoint, modelColourGroups);

        }
        //获取阶段的键值对
        Map<String, List<DataDictionaryDetailViewDto>> dictMap = getStageAndQuarteMap();

        //获取客商档案的键值对
        Map<String, List<DataCustomerViewDto>> customerMap = getDataCustomerMap(importList);

        //获取入库仓库的键值对
        Map<String, List<DataReceiveWarehouseViewDto>> warehouseMap = getReceiveWarehouseMap(importList);

        // 获取国家键值对
        Map<String, List<DataCountryViewDto>> countryMap = getDataCountryMap(importList);

        // 获取单位信息键值对
        Map<String, List<DataUnitViewDto>> unitMap = getDataUnitMap(importList);

        for (Map<String, Object> objMap : importList) {
            OrderAddDto orderAddDto = initOrderInfo(objMap, modelMap, dictMap, warehouseMap, customerMap, countryMap, unitMap, batchAddList);
            //写入货号订单表
            OrderColorPriceAddDto colorPriceAddDto = initColorPriceInfo(objMap, orderAddDto, oldArticleAndSuitJoint, modelColourGroupMap, batchColorPricesList);
            //写入明细表
            initDetailInfo(objMap, modelSizeMap, orderAddDto, colorPriceAddDto, batchAddDetailList);
        }
        //保存数据
        List<Order> orders = null;
        List<OrderColorPrice> orderColorPrices = null;
        List<OrderDetails> orderDetails = null;
        if (CollUtil.isNotEmpty(batchAddList)) {
            orders = orderBiz.batchAdd(batchAddList);
        }
        if (CollUtil.isNotEmpty(batchColorPricesList)) {
            orderColorPrices = orderColorPriceBiz.batchAdd(batchColorPricesList);
        }
        if (CollUtil.isNotEmpty(batchAddDetailList)) {
            orderDetails = orderDetailsBiz.batchAdd(batchAddDetailList);
        }

        //写入订单变更记录
        updateOrder(orders, orderColorPrices, orderDetails);
    }

    /**
     * 写入订单变更记录
     * @param orders
     * @param orderColorPrices
     * @param orderDetails
     */
    private void updateOrder(List<Order> orders, List<OrderColorPrice> orderColorPrices, List<OrderDetails> orderDetails) {
        if (CollUtil.isNotEmpty(orders)) {
            for (Order order : orders) {
                OrderViewDto orderViewDto = OrderMapper.INSTANCE.entity2ViewDto(order);
                if (CollUtil.isNotEmpty(orderColorPrices)) {
                    List<OrderColorPrice> tmpPriceList = orderColorPrices.stream().filter(i -> i.getOrderId().equals(orderViewDto.getId())).toList();
                    orderViewDto.setPriceList(OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(tmpPriceList));
                }
                if (CollUtil.isNotEmpty(orderDetails)) {
                    List<OrderDetails> tmpDetailList = orderDetails.stream().filter(i -> i.getOrderId().equals(orderViewDto.getId())).toList();
                    orderViewDto.setDetailList(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(tmpDetailList));
                }
                salesOrderHisService.createSalesOrderHis(orderViewDto);
            }
        }
    }

    private Map<String, List<ModelSize>> getModelSizeMap(List<String> modelIdList, Map<String, List<ModelSize>> modelSizeMap) {
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelSizeList)) {
            modelSizeMap = modelSizeList.stream().collect(Collectors.groupingBy(ModelSize::getModelId));
        }
        return modelSizeMap;
    }

    /**
     * 获取单位信息键值对
     * @param importList
     * @return
     */
    private Map<String, List<DataUnitViewDto>> getDataUnitMap(List<Map<String, Object>> importList) {
        List<String> unitNameList = importList.stream().map(i -> Convert.toStr(i.get("计量单位"))).distinct().toList();
        Map<String, List<DataUnitViewDto>> unitMap = null;
        if (CollUtil.isNotEmpty(unitNameList)) {
            List<DataUnitViewDto> unitList = dataUnitClient.queryUnitList(DataUnitQueryDto.builder().nameList(unitNameList).build());
            if (CollUtil.isNotEmpty(unitList)) {
                unitMap = unitList.stream().collect(Collectors.groupingBy(DataUnitViewDto::getName));
            }
        }
        return unitMap;
    }

    /**
     * 获取国家键值对
     * @param importList
     * @return
     */
    private Map<String, List<DataCountryViewDto>> getDataCountryMap(List<Map<String, Object>> importList) {
        List<String> countryNameList = importList.stream().map(i -> Convert.toStr(i.get("销售国家"))).distinct().toList();
        Map<String, List<DataCountryViewDto>> countryMap = null;
        if (CollUtil.isNotEmpty(countryNameList)) {
            List<DataCountryViewDto> countryViewDtoList = dataCountryClient.queryList(DataCountryQueryDto.builder().nameList(countryNameList).build());
            if (CollUtil.isNotEmpty(countryViewDtoList)) {
                countryMap = countryViewDtoList.stream().collect(Collectors.groupingBy(DataCountryViewDto::getName));
            }
        }
        return countryMap;
    }

    /**
     * 获取入库仓库的键值对
     * @param importList
     * @return
     */
    private Map<String, List<DataReceiveWarehouseViewDto>> getReceiveWarehouseMap(List<Map<String, Object>> importList) {
        List<String> warehouseNameList = importList.stream().map(i -> Convert.toStr(i.get("入库仓库"))).filter(StrUtil::isNotBlank).toList();
        Map<String, List<DataReceiveWarehouseViewDto>> warehouseMap = null;
        if (CollUtil.isNotEmpty(warehouseNameList)) {
            List<DataReceiveWarehouseViewDto> warehouseViewDtoList = dataReceiveWarehouseClient.queryList(DataReceiveWarehouseQueryDto.builder().nameList(warehouseNameList).build());
            if (CollUtil.isNotEmpty(warehouseViewDtoList)) {
                warehouseMap = warehouseViewDtoList.stream().collect(Collectors.groupingBy(DataReceiveWarehouseViewDto::getName));
            }
        }
        return warehouseMap;
    }

    /**
     * 获取客商档案的键值对
     * @param importList
     * @return
     */
    private Map<String, List<DataCustomerViewDto>> getDataCustomerMap(List<Map<String, Object>> importList) {
        List<String> customerNameList = importList.stream().filter(i -> StrUtil.isNotBlank(Convert.toStr(i.get("客户名称")))).map(i -> Convert.toStr(i.get("客户名称"))).toList();
        List<String> serviceCustomerNameList = importList.stream().filter(i -> StrUtil.isNotBlank(Convert.toStr(i.get("送达方")))).map(i -> Convert.toStr(i.get("送达方"))).toList();
        Map<String, List<DataCustomerViewDto>> customerMap = null;
        if (CollUtil.isNotEmpty(customerNameList)) {
            if (CollUtil.isNotEmpty(serviceCustomerNameList)) {
                customerNameList.addAll(serviceCustomerNameList);
            }
            List<DataCustomerViewDto> customerViewDtoList = dataCustomerClient.queryList(DataCustomerQueryDto.builder().nameList(customerNameList).build());
            if (CollUtil.isNotEmpty(customerViewDtoList)) {
                customerMap = customerViewDtoList.stream().collect(Collectors.groupingBy(DataCustomerViewDto::getName));
            }
        }
        return customerMap;
    }


    /**
     * 获取阶段的键值对
     * @return
     */
    private Map<String, List<DataDictionaryDetailViewDto>> getStageAndQuarteMap() {
        List<DataDictionaryDetailViewDto> dictList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.DEVELOPMENT_PHASE.getCode(),
                        SelectDataSource.QUARTER.getCode(), SelectDataSource.SALES_TYPE.getCode(),
                        SelectDataSource.ORDER_PROPERTIES.getCode(), SelectDataSource.ORDER_BATCH.getCode())).build());
        Map<String, List<DataDictionaryDetailViewDto>> dictMap = null;
        if (CollUtil.isNotEmpty(dictList)) {
            dictMap = dictList.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictionaryCode));
        }
        return dictMap;
    }

    /**
     * init详细信息
     *
     * @param objMap             obj地图
     * @param modelSizeMap       模型尺寸图
     * @param orderAddDto        订购添加数据
     * @param colorPriceAddDto   颜色价格添加到
     * @param batchAddDetailList 批量添加详细列表
     */
    private void initDetailInfo(Map<String, Object> objMap, Map<String, List<ModelSize>> modelSizeMap, OrderAddDto orderAddDto, OrderColorPriceAddDto colorPriceAddDto, List<OrderDetailsAddDto> batchAddDetailList) {
        if (CollUtil.isNotEmpty(modelSizeMap) && modelSizeMap.containsKey(orderAddDto.getStyleId())) {
            List<ModelSize> modelSizeList = modelSizeMap.get(orderAddDto.getStyleId());
            for (ModelSize modelSize : modelSizeList) {
                if (objMap.containsKey(modelSize.getDataSizeName())) {
                    OrderDetailsAddDto orderDetailsAddDto = new OrderDetailsAddDto();
                    orderDetailsAddDto.setStyleId(orderAddDto.getStyleId());
                    orderDetailsAddDto.setOrderId(orderAddDto.getId());
                    orderDetailsAddDto.setArticleNo(colorPriceAddDto.getArticleNo());
                    orderDetailsAddDto.setArticleNoSuitJoint(colorPriceAddDto.getArticleNoSuitJoint());
                    orderDetailsAddDto.setColour(colorPriceAddDto.getColour());
                    orderDetailsAddDto.setMeasures(modelSize.getDataSizeName());
                    orderDetailsAddDto.setNumber(Convert.toLong(objMap.get(modelSize.getDataSizeName())));
                    batchAddDetailList.add(orderDetailsAddDto);
                }
            }
        }
    }

    /**
     * init颜色价格信息
     *
     * @param objMap                 obj地图
     * @param orderAddDto            订购添加数据
     * @param oldArticleAndSuitJoint 旧物品和西装接头
     * @param modelColourGroupMap    模型颜色组图
     * @param batchColorPricesList   批量颜色价格表
     * @return {@link OrderColorPriceAddDto }
     */
    private OrderColorPriceAddDto initColorPriceInfo(Map<String, Object> objMap, OrderAddDto orderAddDto, HashMap<String, String> oldArticleAndSuitJoint, Map<String, List<ModelColourGroup>> modelColourGroupMap, List<OrderColorPriceAddDto> batchColorPricesList) {
        OrderColorPriceAddDto colorPriceAddDto = new OrderColorPriceAddDto();
        //写入货号订单表主键
        colorPriceAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        //写入订单主键
        colorPriceAddDto.setOrderId(orderAddDto.getId());
        //写入款式主键
        colorPriceAddDto.setStyleId(orderAddDto.getStyleId());
        //写入货号
        colorPriceAddDto.setArticleNo(Convert.toStr(objMap.get("货号")));
        //套装标识的货号
        colorPriceAddDto.setArticleNoSuitJoint(oldArticleAndSuitJoint.getOrDefault(colorPriceAddDto.getArticleNo(), colorPriceAddDto.getArticleNo()));
        //零售价
        colorPriceAddDto.setPrice(Convert.toBigDecimal(objMap.get("零售价")));
        //税率
        colorPriceAddDto.setTaxRate(new BigDecimal(TaxRate.TAX_RATE_13.getCode()));
        //写入颜色
        if (CollUtil.isNotEmpty(modelColourGroupMap) && modelColourGroupMap.containsKey(colorPriceAddDto.getArticleNo())) {
            colorPriceAddDto.setColour(modelColourGroupMap.get(colorPriceAddDto.getArticleNo()).get(0).getColourDetails());
        }
        batchColorPricesList.add(colorPriceAddDto);
        return colorPriceAddDto;
    }

    /**
     * 初始化订单信息
     *
     * @param objMap       obj地图
     * @param modelMap     模型图
     * @param dictMap      dict文件夹
     * @param warehouseMap 仓库地图
     * @param customerMap  客户地图
     * @param countryMap   国家地图
     * @param unitMap      单位地图
     * @param batchAddList 批量添加列表
     * @return {@link OrderAddDto }
     */
    private OrderAddDto initOrderInfo(Map<String, Object> objMap, Map<String, List<Model>> modelMap, Map<String, List<DataDictionaryDetailViewDto>> dictMap, Map<String, List<DataReceiveWarehouseViewDto>> warehouseMap, Map<String, List<DataCustomerViewDto>> customerMap, Map<String, List<DataCountryViewDto>> countryMap, Map<String, List<DataUnitViewDto>> unitMap, List<OrderAddDto> batchAddList) {
        OrderAddDto orderAddDto = new OrderAddDto();

        //写入订单主键
        orderAddDto.setId(IdUtil.getSnowflakeNextIdStr());

        //写入订单编号
        orderAddDto.setOrderNumber(commonLogic.getOrderNumber(Convert.toStr(objMap.get("季度"))));

        //写入款式属性
        writeStyleProperties(objMap, modelMap, orderAddDto);

        //写入订单属性
        writeOrderProperties(objMap, dictMap, orderAddDto);

        //订单批次
        writeOrderBatch(objMap, dictMap, orderAddDto);

        //写入销售类型
        writeSalesType(objMap, dictMap, orderAddDto);

        //写入入库仓库
        writeWareHouse(objMap, warehouseMap, orderAddDto);

        //写入客户
        writeCustomer(objMap, customerMap, orderAddDto);

        //写入送达方
        writeServiceCustomer(objMap, customerMap, orderAddDto);

        //写入国家
        writeCountry(objMap, countryMap, orderAddDto);

        //合同交期
        String deliveryStr = Convert.toStr(objMap.get("合同交期"));
        orderAddDto.setDeliveryTime(LocalDateTimeUtil.parseDate(deliveryStr, DatePattern.NORM_DATE_PATTERN));

        //下单时间
        orderAddDto.setOrderTime(LocalDate.now());

        //是否免费
        orderAddDto.setFreeFlag("是".equals(Convert.toStr(objMap.get("是否免费"))));

        //客户参考
        orderAddDto.setCustomerExample(Convert.toStr(objMap.get("客户参考")));

        //计量单位
        writeUnit(objMap, unitMap, orderAddDto);

        //备注
        orderAddDto.setMemo(Convert.toStr(objMap.get("备注")));
        batchAddList.add(orderAddDto);
        return orderAddDto;
    }

    private static void writeOrderBatch(Map<String, Object> objMap, Map<String, List<DataDictionaryDetailViewDto>> dictMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(dictMap) && dictMap.containsKey(SelectDataSource.ORDER_BATCH.getCode())) {
            List<DataDictionaryDetailViewDto> orderPropertiesDict = dictMap.get(SelectDataSource.ORDER_BATCH.getCode());
            for (DataDictionaryDetailViewDto tmpDict : orderPropertiesDict) {
                if (tmpDict.getDictName().equals(Convert.toStr(objMap.get("订单批次")))) {
                    orderAddDto.setOrderBatch(tmpDict.getDictCode());
                    orderAddDto.setOrderBatchName(tmpDict.getDictName());
                    break;
                }
            }
        }
    }

    /**
     * 写入单位
     *
     * @param objMap      obj地图
     * @param unitMap     单位地图
     * @param orderAddDto 订购添加数据
     */
    private void writeUnit(Map<String, Object> objMap, Map<String, List<DataUnitViewDto>> unitMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(unitMap) && unitMap.containsKey(Convert.toStr(objMap.get("计量单位")))) {
            List<DataUnitViewDto> unitList = unitMap.get(Convert.toStr(objMap.get("计量单位")));
            DataUnitViewDto unit = unitList.get(0);
            orderAddDto.setOrderUnit(unit.getId());
            orderAddDto.setOrderUnitName(unit.getCode());
        }
    }

    /**
     * 写入国家
     *
     * @param objMap      obj地图
     * @param countryMap  国家地图
     * @param orderAddDto 订购添加数据
     */
    private void writeCountry(Map<String, Object> objMap, Map<String, List<DataCountryViewDto>> countryMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(countryMap) && countryMap.containsKey(Convert.toStr(objMap.get("销售国家")))) {
            List<DataCountryViewDto> countryViewDtoList = countryMap.get(Convert.toStr(objMap.get("销售国家")));
            orderAddDto.setCountryId(countryViewDtoList.get(0).getId());
            orderAddDto.setCountryCode(countryViewDtoList.get(0).getCode());
            orderAddDto.setCountryName(countryViewDtoList.get(0).getName());
        }
    }

    /**
     * 写入服务商
     *
     * @param objMap      obj地图
     * @param customerMap 客户地图
     * @param orderAddDto 订购添加数据
     */
    private void writeServiceCustomer(Map<String, Object> objMap, Map<String, List<DataCustomerViewDto>> customerMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(Convert.toStr(objMap.get("送达方")))) {
            List<DataCustomerViewDto> customerList = customerMap.get(Convert.toStr(objMap.get("送达方")));
            DataCustomerViewDto customer = customerList.get(0);
            orderAddDto.setServiceCustomerId(customer.getId());
            orderAddDto.setServiceCustomerName(customer.getName());
        }
    }

    /**
     * 写入客户
     *
     * @param objMap      obj地图
     * @param customerMap 客户地图
     * @param orderAddDto 订购添加数据
     */
    private void writeCustomer(Map<String, Object> objMap, Map<String, List<DataCustomerViewDto>> customerMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(customerMap) && customerMap.containsKey(Convert.toStr(objMap.get("客户名称")))) {
            List<DataCustomerViewDto> customerList = customerMap.get(Convert.toStr(objMap.get("客户名称")));
            DataCustomerViewDto customer = customerList.get(0);
            orderAddDto.setCustomerId(customer.getId());
            orderAddDto.setCustomerName(customer.getName());
        }
    }

    /**
     * 写入收货仓
     *
     * @param objMap       obj地图
     * @param warehouseMap 仓库地图
     * @param orderAddDto  订购添加数据
     */
    private void writeWareHouse(Map<String, Object> objMap, Map<String, List<DataReceiveWarehouseViewDto>> warehouseMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(warehouseMap) && warehouseMap.containsKey(Convert.toStr(objMap.get("入库仓库")))) {
            List<DataReceiveWarehouseViewDto> warehouseList = warehouseMap.get(Convert.toStr(objMap.get("入库仓库")));
            DataReceiveWarehouseViewDto warehouse = warehouseList.get(0);
            orderAddDto.setWarehouseId(warehouse.getId());
            orderAddDto.setWarehouseName(warehouse.getName());
        }
    }

    /**
     * 写销售类型
     *
     * @param objMap      obj地图
     * @param dictMap     dict文件夹
     * @param orderAddDto 订购添加数据
     */
    private void writeSalesType(Map<String, Object> objMap, Map<String, List<DataDictionaryDetailViewDto>> dictMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(dictMap) && dictMap.containsKey(SelectDataSource.SALES_TYPE.getCode())) {
            List<DataDictionaryDetailViewDto> salesTypeDict = dictMap.get(SelectDataSource.SALES_TYPE.getCode());
            for (DataDictionaryDetailViewDto tmpDict : salesTypeDict) {
                if (tmpDict.getDictName().equals(Convert.toStr(objMap.get("销售类型")))) {
                    orderAddDto.setSaleType(tmpDict.getDictCode());
                    orderAddDto.setSaleTypeName(tmpDict.getDictName());
                    break;
                }
            }
        }
    }

    /**
     * 写入订单属性
     *
     * @param objMap      obj地图
     * @param dictMap     dict文件夹
     * @param orderAddDto 订购添加数据
     */
    private void writeOrderProperties(Map<String, Object> objMap, Map<String, List<DataDictionaryDetailViewDto>> dictMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(dictMap) && dictMap.containsKey(SelectDataSource.ORDER_PROPERTIES.getCode())) {
            List<DataDictionaryDetailViewDto> orderPropertiesDict = dictMap.get(SelectDataSource.ORDER_PROPERTIES.getCode());
            for (DataDictionaryDetailViewDto tmpDict : orderPropertiesDict) {
                if (tmpDict.getDictName().equals(Convert.toStr(objMap.get("订单属性")))) {
                    orderAddDto.setOrderAttribute(tmpDict.getDictCode());
                    orderAddDto.setOrderAttributeName(tmpDict.getDictName());
                    break;
                }
            }
        }
    }

    /**
     * 写入款式属性
     *
     * @param objMap      obj地图
     * @param modelMap    模型图
     * @param orderAddDto 订购添加数据
     */
    private void writeStyleProperties(Map<String, Object> objMap, Map<String, List<Model>> modelMap, OrderAddDto orderAddDto) {
        if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(Convert.toStr(objMap.get("款号")) + Convert.toStr(objMap.get("季度")) + Convert.toStr(objMap.get("阶段")))) {
            List<Model> modelList = modelMap.get(Convert.toStr(objMap.get("款号")) + Convert.toStr(objMap.get("季度")) + Convert.toStr(objMap.get("阶段")));
            Model model = modelList.get(0);
            orderAddDto.setStyleId(model.getId());

        }
    }

    /**
     * 把旧衣服拿出来装接头
     *
     * @param oldArticleAndSuitJoint 旧物品和西装接头
     * @param modelColourGroups      模型颜色组
     */
    private void getOldArticleAndSuitJoint(Map<String, String> oldArticleAndSuitJoint, List<ModelColourGroup> modelColourGroups) {
        if (CollUtil.isNotEmpty(modelColourGroups)) {
            Map<String, Set<String>> setMap = modelColourGroups.stream().filter(s -> StrUtil.isNotBlank(s.getOldArticleNo())).collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo, Collectors.mapping(ModelColourGroup::getColourArticleNo, Collectors.toSet())));
            setMap.forEach((oldArticleNo, colourSet) -> oldArticleAndSuitJoint.put(oldArticleNo, String.join(",", colourSet)));
        }
    }
}
