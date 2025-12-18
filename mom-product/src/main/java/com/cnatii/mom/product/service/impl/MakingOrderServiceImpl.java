package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.product.dto.add.MakingOrderAddDto;
import com.cnatii.mom.common.product.dto.add.MakingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.service.MakingOrderService;
import com.cnatii.mom.product.service.ModelAnalysisVersionService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产制单表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Service
public class MakingOrderServiceImpl implements MakingOrderService {

    @Autowired
    private ProductionOrderBiz productionOrderBiz;

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private ModelAnalysisVersionService versionService;

    /**
     * 生产制单上下文信息
     */
    private record MakingOrderContext(
            Map<String, List<ProductionOrderCountry>> productionOrderCountryMap,
            Map<String, List<OrderProductionLink>> orderProductionLinkMap,
            List<OrderDetails> detailList,
            Map<String, List<MakingOrder>> makingOrderMap,
            Map<String, Model> modelMap,
            Map<String, ModelAnalysis> modelAnalysisMap,
            Map<String, List<ModelAnalysisOperateAudit>> modelAnalysisOperateAuditMap,
            Map<String, List<Model>> modelCodeMap
    ) {}

    @Resource
    private MakingOrderBiz biz;
    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ProductionOrderCountryBiz productionOrderCountryBiz;

    @Resource
    private ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz;


    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;

    @Resource
    private OrderAddQuantityBiz quantityBiz;

    @Resource
    private MakingOrderDetailsBiz makingOrderDetailsBiz;


    @Resource
    private OrderBiz orderBiz;
    @Resource
    private OrderDetailsBiz orderDetailsBiz;


    @Override
    public void genMakingOrder(List<ProductionOrder> productionOrderList, List<ModelAnalysis> modelAnalysisList) {
        // 1. 数据源：生产订单手动生成生产制单后，按照款号、阶段、国家、工序版本拆分行
        // 2. 制单号生成逻辑：工序版本+国家（中国省略不现实）+补单次数（从0开始，大货为0，补单第一次为1...）

        MakingOrderContext context = initMakingOrderContext(productionOrderList, modelAnalysisList);
        List<MakingOrder> makingOrderSaveList = buildMakingOrders(productionOrderList, modelAnalysisList, context);

        if (CollUtil.isNotEmpty(makingOrderSaveList)) {
            biz.saveBatch(makingOrderSaveList);
        }
    }

    private MakingOrderContext initMakingOrderContext(List<ProductionOrder> productionOrderList, List<ModelAnalysis> modelAnalysisList) {
        List<String> productionIds = productionOrderList.stream().map(ProductionOrder::getId).toList();
        List<String> modelIdList = productionOrderList.stream().map(ProductionOrder::getModelId).toList();
        List<String> analysisIdList = modelAnalysisList.stream().map(ModelAnalysis::getId).toList();

        // 查询生产订单国家信息
        List<ProductionOrderCountry> productionOrderCountries = productionOrderCountryBiz.queryList(
            ProductionOrderCountryQueryDto.builder().productionOrderIdList(productionIds).build());
        Map<String, List<ProductionOrderCountry>> productionOrderCountryMap = productionOrderCountries.stream()
            .collect(Collectors.groupingBy(ProductionOrderCountry::getProductionOrderId));

        // 查询订单生产关联信息
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(
            OrderProductionLinkQueryDto.builder().productionOrderIdList(productionIds).build());
        List<String> orderIdList = orderProductionLinks.stream().map(OrderProductionLink::getOrderId).toList();
        Map<String, List<OrderProductionLink>> orderProductionLinkMap = orderProductionLinks.stream()
            .collect(Collectors.groupingBy(OrderProductionLink::getProductionOrderId));

        // 查询订单详情
        List<OrderDetails> detailList = orderDetailsBiz.queryList(
            OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());

        // 查询现有制单用于生成唯一key
        List<MakingOrder> makingOrderList = biz.queryList(MakingOrderQueryDto.builder()
                .modelIdList(modelIdList).build());
        Map<String, List<MakingOrder>> makingOrderMap = makingOrderList.stream()
            .collect(Collectors.groupingBy(v -> v.getModelCode() + "-" + v.getStageDictionaryDetailCode()
                + "-" + v.getCountryCode() + "-" + v.getProcessVersion()));

        // 查询款号信息
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, v -> v));

        // 查询同款号的所有款式记录用于计算补单次数
        Set<String> modelCodeSet = modelList.stream().map(Model::getModelCode).collect(Collectors.toSet());
        List<Model> allModelsSameCode = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(new ArrayList<>(modelCodeSet)).build());
        Map<String, List<Model>> modelCodeMap = allModelsSameCode.stream()
                .collect(Collectors.groupingBy(Model::getModelCode));

        // 查询版型分析审核信息
        List<ModelAnalysisOperateAudit> modelAnalysisOperateAuditList = modelAnalysisOperateAuditBiz.queryList(
            ModelAnalysisOperateAuditQueryDto.builder().analysisIdList(analysisIdList).build());
        Map<String, List<ModelAnalysisOperateAudit>> modelAnalysisOperateAuditMap = modelAnalysisOperateAuditList.stream()
            .collect(Collectors.groupingBy(ModelAnalysisOperateAudit::getAnalysisId));

        Map<String, ModelAnalysis> modelAnalysisMap = modelAnalysisList.stream()
            .collect(Collectors.toMap(ModelAnalysis::getId, v -> v));

        return new MakingOrderContext(
            productionOrderCountryMap,
            orderProductionLinkMap,
            detailList,
            makingOrderMap,
            modelMap,
            modelAnalysisMap,
                modelAnalysisOperateAuditMap,
                modelCodeMap
        );
    }

    private List<MakingOrder> buildMakingOrders(List<ProductionOrder> productionOrderList,
                                               List<ModelAnalysis> modelAnalysisList,
                                               MakingOrderContext context) {
        Set<String> uniKey = new HashSet<>();
        List<MakingOrder> makingOrderSaveList = new ArrayList<>();
        List<String> analysisIdList = modelAnalysisList.stream().map(ModelAnalysis::getId).toList();

        for (String analysisId : analysisIdList) {
            ModelAnalysis modelAnalysis = context.modelAnalysisMap.get(analysisId);
            Model model = context.modelMap.get(modelAnalysis.getModelId());
            List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits =
                context.modelAnalysisOperateAuditMap.get(analysisId);

            if (CollUtil.isEmpty(modelAnalysisOperateAudits)) {
                throw new ServiceException("款【" + model.getModelCode() + "】无版本数据，请先添加数据！" + "】");
            }

            makingOrderSaveList.addAll(createMakingOrdersForAnalysis(
                modelAnalysisOperateAudits, productionOrderList, model, context, uniKey));
        }

        return makingOrderSaveList;
    }

    private List<MakingOrder> createMakingOrdersForAnalysis(List<ModelAnalysisOperateAudit> modelAnalysisOperateAudits,
                                                           List<ProductionOrder> productionOrderList,
                                                           Model model,
                                                           MakingOrderContext context,
                                                           Set<String> uniKey) {
        List<MakingOrder> makingOrderList = new ArrayList<>();

        for (ModelAnalysisOperateAudit modelAnalysisOperateAudit : modelAnalysisOperateAudits) {
            for (ProductionOrder productionOrder : productionOrderList) {
                String produceArticleNo = modelAnalysisOperateAudit.getProduceArticleNo();

                // 获取该生产订单下的所有国家记录
                List<ProductionOrderCountry> productionOrderCountryList =
                    context.productionOrderCountryMap.get(productionOrder.getId());

                // 如果没有国家记录，跳过
                if (CollUtil.isEmpty(productionOrderCountryList)) {
                    continue;
                }

                // 遍历所有国家记录
                for (ProductionOrderCountry productionOrderCountry : productionOrderCountryList) {
                    String countryCode = productionOrderCountry.getCountryCode();
                    String countryName = productionOrderCountry.getCountryName();
                    String key = productionOrder.getModelCode() + "-" + model.getStageDictionaryDetailCode()
                        + "-" + countryCode + "-" + produceArticleNo;

                    if (uniKey.contains(key)) {
                        continue;
                    }

                    List<OrderProductionLink> orderProductionLinkList =
                        context.orderProductionLinkMap.get(productionOrder.getId());
                    if (CollUtil.isEmpty(orderProductionLinkList)) {
                        continue;
                    }

                    List<String> orderIds = orderProductionLinkList.stream().map(OrderProductionLink::getOrderId).toList();
                    List<OrderDetails> orderDetailsList = context.detailList.stream()
                        .filter(filter -> orderIds.contains(filter.getOrderId())).toList();
                    List<String> articleNo = orderDetailsList.stream().map(OrderDetails::getArticleNo).toList();

                    MakingOrder makingOrder = buildMakingOrder(
                            produceArticleNo, countryCode, countryName, productionOrder, model, articleNo, context);
                    makingOrderList.add(makingOrder);
                    uniKey.add(key);
                }
            }
        }

        return makingOrderList;
    }

    /**
     * 计算补单次数
     *
     * @param productionOrder 生产订单
     * @param modelsWithSameCode 款号列表
     * @return 补单次数，大货款式返回0，补单款式返回1,2,3...
     */
    private int calculateReproduceNumber(ProductionOrder productionOrder, List<Model> modelsWithSameCode) {
        if (CollUtil.isEmpty(modelsWithSameCode)) {
            return 0;
        }

        // 按创建时间排序
        List<Model> sortedModels = modelsWithSameCode.stream()
                .sorted(Comparator.comparing(modelItem -> modelItem.getCreateTime() != null ?
                        modelItem.getCreateTime() : modelItem.getUpdateTime()))
                .toList();

        // 检查是否全部为大货款式
        boolean allBulk = sortedModels.stream()
                .allMatch(modelItem -> "大货".equals(modelItem.getStageDictionaryDetailName()));

        // 如果全部是大货，补单次数为0（不显示）
        if (allBulk) {
            return 0;
        }

        // 如果不是大货，按创建时间排序计算补单次数
        for (int i = 0; i < sortedModels.size(); i++) {
            if (sortedModels.get(i).getId().equals(productionOrder.getModelId())) {
                return i + 1; // 补单次数从1开始
            }
        }

        return 0; // 默认值，未找到对应款式
    }

    /**
     * 生成制单号
     *
     * @param produceArticleNo 工序版本
     * @param countryCode      国家代码
     * @param reproduceNumber  补单次数
     * @return 制单号
     */
    private String generateMakingNumber(String produceArticleNo, String countryCode, int reproduceNumber) {
        StringBuilder makingNumber = new StringBuilder(produceArticleNo);

        // 国家代码处理：如果是中国则省略不显示
        if (!"CN".equals(countryCode) && countryCode != null) {
            makingNumber.append(countryCode);
        }

        // 补单次数处理：只有大于0时才显示
        if (reproduceNumber > 0) {
            makingNumber.append(reproduceNumber);
        }

        return makingNumber.toString();
    }

    private MakingOrder buildMakingOrder(String produceArticleNo, String countryCode, String countryName,
                                         ProductionOrder productionOrder, Model model, List<String> articleNo, MakingOrderContext context) {
        // 计算补单次数
        String modelCode = model.getModelCode();
        // 获取该款号的所有款式记录
        List<Model> modelsWithSameCode = context.modelCodeMap.get(modelCode);
        int reproduceNumber = calculateReproduceNumber(productionOrder, modelsWithSameCode);

        // 生成制单号
        String makingNumber = generateMakingNumber(produceArticleNo, countryCode, reproduceNumber);

        return MakingOrder.builder()
                .makingNumber(makingNumber)
                .productionNumber(productionOrder.getProductionNumber())
                .modelId(model.getId())
                .modelCode(model.getModelCode())
                .styleClassifyId(model.getStyleClassifyId())
                .styleClassifyName(model.getStyleClassifyName())
                .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                .countryCode(countryCode)
                .countryName(countryName)
                .orderQuantity(productionOrder.getOrderQuantity())
                .processVersion(produceArticleNo)
                .articleNo(String.join(", ", articleNo))
                .brandId(model.getBrandId())
                .brandName(model.getBrandName())
                .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                .syncStatus(0)
                .build();
    }

    @Override
    public Object queryMakingOrderDetail(MakingOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getId())) {
            throw new CheckedException("生产制单主键不能为空");
        }

        // 查询生产制单详情
        MakingOrder makingOrder = biz.queryById(queryDto.getId());
        if (makingOrder == null) {
            throw new CheckedException("未找到生产制单记录");
        }

        // 查询关联的订单详情数据
        List<OrderDetailsViewDto> orderDetailsViewList = getOrderDetailsByMakingOrder(makingOrder);
        if (CollUtil.isEmpty(orderDetailsViewList)) {
            throw new CheckedException("未找到关联的订单详情数据");
        }

        // 构建返回的表格数据
        JSONObject jsonObject = buildMakingOrderDetailTable(orderDetailsViewList);
        return jsonObject;
    }

    /**
     * 根据制单查询关联的订单详情
     *
     * @param makingOrder 生产制单
     * @return 订单详情列表
     */
    private List<OrderDetailsViewDto> getOrderDetailsByMakingOrder(MakingOrder makingOrder) {
        List<OrderDetailsViewDto> orderDetailsViewList = new ArrayList<>();

        // 通过生产订单号查询生产订单
        List<ProductionOrder> productionOrders = productionOrderBiz.queryList(
                ProductionOrderQueryDto.builder().productionNumber(makingOrder.getProductionNumber()).build());

        if (CollUtil.isEmpty(productionOrders)) {
            return orderDetailsViewList;
        }

        ProductionOrder productionOrder = productionOrders.get(0);

        // 查询销售订单和生产订单的关联
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(
                OrderProductionLinkQueryDto.builder().productionOrderId(productionOrder.getId()).build());

        if (CollUtil.isEmpty(orderProductionLinks)) {
            return orderDetailsViewList;
        }

        List<String> orderIdList = orderProductionLinks.stream()
                .map(OrderProductionLink::getOrderId)
                .distinct()
                .toList();

        // 查询订单详情
        List<OrderDetails> detailList = orderDetailsBiz.queryList(
                OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());

        if (CollUtil.isNotEmpty(detailList)) {
            orderDetailsViewList = OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(detailList);

            // 查询订单信息用于获取合同交期
            List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
            Map<String, Order> orderMap = orders.stream()
                    .collect(Collectors.toMap(Order::getId, Function.identity()));

            // 填充订单信息
            for (OrderDetailsViewDto orderDetailsViewDto : orderDetailsViewList) {
                if (orderMap.containsKey(orderDetailsViewDto.getOrderId())) {
                    orderDetailsViewDto.setDeliveryDate(orderMap.get(orderDetailsViewDto.getOrderId()).getDeliveryTime());
                }
            }
        }

        return orderDetailsViewList;
    }

    /**
     * 构建生产制单详情表格数据（按尺码分列）
     *
     * @param orderDetailsViewList 订单详情列表
     * @return 表格格式的JSON数据
     */
    private JSONObject buildMakingOrderDetailTable(List<OrderDetailsViewDto> orderDetailsViewList) {
        JSONObject jsonObject = new JSONObject();

        if (CollUtil.isEmpty(orderDetailsViewList)) {
            return jsonObject;
        }

        // 获取款式ID列表，用于查询尺码配置
        List<String> modelIds = orderDetailsViewList.stream()
                .map(OrderDetailsViewDto::getStyleId)
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();

        // 查询款式尺码配置
        List<ModelSize> modelSizeList = Optional.ofNullable(modelSizeBiz.queryList(
                ModelSizeQueryDto.builder().modelIdList(modelIds).build()))
                .orElseGet(List::of)
                .stream()
                .sorted(Comparator.nullsLast(Comparator.comparing(ModelSize::getSort)))
                .toList();

        // 构建表头
        Map<String, Object> columnMap = new LinkedHashMap<>();
        columnMap.put("货号", "articleNo");
        columnMap.put("合同交期", "delivery");

        // 动态添加尺码列，只添加实际存在的尺码
        Set<String> actualMeasures = orderDetailsViewList.stream()
                .map(OrderDetailsViewDto::getMeasures)
                .collect(Collectors.toSet());

        for (ModelSize modelSize : modelSizeList) {
            if (actualMeasures.contains(modelSize.getDataSizeName())) {
                columnMap.put(modelSize.getDataSizeName(), modelSize.getDataSizeName());
            }
        }

        // 按货号分组
        Map<String, List<OrderDetailsViewDto>> detailMap = orderDetailsViewList.stream()
                .collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));

        List<Map<String, Object>> dataList = new ArrayList<>();
        for (Map.Entry<String, List<OrderDetailsViewDto>> entry : detailMap.entrySet()) {
            OrderDetailsViewDto tmpView = entry.getValue().get(0);
            Map<String, Object> map = new HashMap<>();
            map.put("articleNo", tmpView.getArticleNo());
            map.put("delivery", tmpView.getDeliveryDate());

            // 按尺码统计数量
            Map<String, Long> sizeQuantityMap = entry.getValue().stream()
                    .collect(Collectors.groupingBy(
                            OrderDetailsViewDto::getMeasures,
                            Collectors.summingLong(OrderDetailsViewDto::getNumber)
                    ));

            // 动态设置各尺码数量
            for (ModelSize modelSize : modelSizeList) {
                String sizeName = modelSize.getDataSizeName();
                if (actualMeasures.contains(sizeName)) {
                    map.put(sizeName, sizeQuantityMap.getOrDefault(sizeName, 0L));
                }
            }

            dataList.add(map);
        }

        // 构建表格配置
        jsonObject = initTable(columnMap, dataList);
        return jsonObject;
    }

    /**
     * 初始化表格
     *
     * @param columnMap 列配置
     * @param dataList  数据列表
     * @return 表格JSON对象
     */
    private JSONObject initTable(Map<String, Object> columnMap, List<Map<String, Object>> dataList) {
        JSONObject tableConfig = new JSONObject();
        JSONObject table = new JSONObject();

        // 写入表头
        JSONArray column = new JSONArray();
        columnMap.forEach((name, index) -> column.add(initObj(name, index)));
        table.put("columns", column);

        // 写入数据源
        JSONArray dataSource = new JSONArray();
        for (Map<String, Object> objectMap : dataList) {
            JSONObject data = new JSONObject();
            data.putAll(objectMap);
            dataSource.add(data);
        }
        table.put("dataSource", dataSource);
        table.put("isHideOperation", true);
        table.put("isHidePagination", true);
        tableConfig.put("tableConfig", table);

        return tableConfig;
    }

    /**
     * 初始化列对象
     *
     * @param name  列名
     * @param index 列索引
     * @return 列配置对象
     */
    private JSONObject initObj(String name, Object index) {
        JSONObject obj = new JSONObject();
        obj.put("title", name);
        obj.put("dataIndex", index);
        return obj;
    }


    /**
     *  新增对应工序版本
     *
     * @param modifyDto 更新参数
     */
    @Override
    public void addAnalysisVersion(MakingOrderModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getModelId())
                || CollUtil.isEmpty(modifyDto.getArticleNoList())
                || StrUtil.isBlank(modifyDto.getProduceArticleNo())) {
            throw new ServiceException("款式主键，货号，工序版本都不能为空。");
        }
        // 获取对应的生产订单主键
        ModelAnalysisVersionAddDto versionAddDto = ModelAnalysisVersionAddDto.builder().modelId(modifyDto.getModelId())
                .produceArticleNo(modifyDto.getProduceArticleNo()).articleNoList(modifyDto.getArticleNoList()).build();
        versionService.createMakingVersion(versionAddDto);
    }

    /**
     *  查询对应工序版本
     *
     * @param queryMakingOrderDto 查询参数
     * @return {@link List }<{@link JSONObject }>
     */
    @Override
    public List<JSONObject> queryAnalysisVersion(MakingOrderQueryDto queryMakingOrderDto) {
        // 对应生产订单主键
        String id = queryMakingOrderDto.getId();
        if (StrUtil.isBlank(id)) {
            throw new ServiceException("生产订单主键不能为空。");
        }
        ProductionOrder productionOrder = productionOrderBiz.queryById(id);
        if (productionOrder == null) {
            throw new ServiceException("生产订单不存在。");
        }
        List<ModelAnalysisOperateAudit> analysisOperateAuditList = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder()
                .modelId(productionOrder.getModelId()).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).build());
        if (CollUtil.isEmpty(analysisOperateAuditList)) {
            return null;
        }

        return analysisOperateAuditList.stream().map(modelAnalysisOperateAudit -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id", modelAnalysisOperateAudit.getId());
            jsonObject.put("modelId", modelAnalysisOperateAudit.getModelId());
            jsonObject.put("productionOrderId", id);
            jsonObject.put("produceArticleNo", modelAnalysisOperateAudit.getProduceArticleNo());
            return jsonObject;
        }).toList();
    }

    /**
     *  查询生产制单详情
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    @Override
    public Object queryProductionOrderDetail(MakingOrderQueryDto queryDto) {
        // 查询生产订单
        String id = queryDto.getId();
        ProductionOrder productionOrder = productionOrderBiz.queryById(id);
        if (productionOrder == null) {
            throw new ServiceException("生产订单不存在。");
        }

        // 生产货号
        String productionArticleNo = queryDto.getProductionArticleNo();

        // 销售订单主键信息
        List<String> orderIdList = getOrderIdList(id);
        // 销售订单对应国家
        Map<String, Order> orderMap = getOrderMap(orderIdList);
        List<OrderDetailsViewDto> validOrderDetails = getOrderDetails(orderIdList, orderMap);
        if (CollUtil.isEmpty(validOrderDetails)) {
            throw new ServiceException("生产订单对应的销售订单明细不存在。");
        }
        Map<String, Map<String, List<OrderDetailsViewDto>>> sizeQuantityMap = new HashMap<>();
        // 尺码合计映射
        Map<String, Long> sizeTotalMap = new HashMap<>();
        // 国家货号映射
        Map<String, Long> countryArticleNoMap = new HashMap<>();
        for (OrderDetailsViewDto detail : validOrderDetails) {
            // 对应key值
            sizeQuantityMap.computeIfAbsent(detail.getCountryCode(), k -> new HashMap<>())
                    .computeIfAbsent(detail.getArticleNo(), k -> new ArrayList<>()).add(detail);
            // 对应key值
            sizeTotalMap.merge(detail.getMeasures(), detail.getNumber(), Long::sum);
            countryArticleNoMap.merge(detail.getCountryCode() + "_" + detail.getArticleNo(), detail.getNumber(), Long::sum);
        }

        List<String> measuresList = getMeasuresList(validOrderDetails, productionOrder.getModelId());
        if (CollUtil.isEmpty(measuresList)) {
            throw new ServiceException("没有尺码数据。");
        }

        // 封装表头数据
        List<JSONObject> columnList = new ArrayList<>(Arrays.asList(
                createColumn("序号", "sn"),
                createMakerColumn("制单名称", "makingNumber"),
                createColumn("国家", "countryName"),
                createColumn("货号", "articleNo")));
        // 尺码列
        measuresList.forEach(measure -> columnList.add(createMeasureColumn(measure)));
        // 合计列
        columnList.add(createTotalColumn());

        // 数据源
        List<JSONObject> dataSource = new ArrayList<>();
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCode(productionOrder.getModelCode()).build());
        int reproduceNumber = calculateReproduceNumber(productionOrder, modelList);
        // 对应加数逻辑
        Map<String, Long> addQuantitMap = getOrderAddQuantity(productionOrder.getId());
        // 制单明细数据
        Map<String, Long> makingSizeMap = getMakingOrderDetailsMap(productionOrder.getId());

        // 遍历对应的数据源
        final AtomicInteger[] sn = {new AtomicInteger(1)};
        sizeQuantityMap.forEach((countryCode, value) -> {
            // 获取国家对应货号的个数
            int size = value.keySet().size();
            // 对应的值
            final boolean[] isFirst = {true};
            // 默认制单名称
            String makingNumber = generateMakingNumber(productionArticleNo, countryCode, reproduceNumber);
            boolean countryFlag = Objects.equals("CN", countryCode);
            value.forEach((articleNo, v) -> {
                OrderDetailsViewDto viewDto = v.get(0);
                JSONObject dataJson = new JSONObject();
                dataJson.put("sn", sn[0].getAndIncrement());
                dataJson.put("makingNumber", makingNumber);
                dataJson.put("countryName", viewDto.getCountryName());
                dataJson.put("countryCode", viewDto.getCountryCode());
                dataJson.put("articleNo", articleNo);
                dataJson.put("colorName", viewDto.getColour());
                String prefix = countryCode + "_" + articleNo;
                dataJson.put("total", countryArticleNoMap.getOrDefault(prefix, 0L));

                dataJson.putAll(getAdjustedMap(articleNo, v, countryFlag, addQuantitMap, makingSizeMap, prefix));
                // 合并对应的单元格
                JSONObject mergeJson = new JSONObject();
                if (isFirst[0]) {
                    mergeJson.put("rowSpan", size);
                    dataJson.put("makingNumber_cellConfig", mergeJson);
                    dataJson.put("countryName_cellConfig", mergeJson);
                    isFirst[0] = false;
                } else {
                    mergeJson.put("rowSpan", 0);
                    dataJson.put("makingNumber_cellConfig", mergeJson);
                    dataJson.put("countryName_cellConfig", mergeJson);
                }
                dataSource.add(dataJson);
            });
        });

        dataSource.add(createTotalRow(sizeTotalMap, sn[0].getAndIncrement()));

        return new JSONObject().fluentPut("columns", columnList).fluentPut("dataSource", dataSource);
    }

    /**
     *  获取对应国家货号的加数和尺码明细
     *
     * @param articleNo 货号
     * @param v 详情
     * @param countryFlag 是否是中文
     * @param addQuantityMap 加数
     * @param makingSizeMap 制单明细
     * @param prefix 前缀
     * @return {@link Map }<{@link String }, {@link Long }>
     */
    private Map<String, Long> getAdjustedMap(String articleNo, List<OrderDetailsViewDto> v, boolean countryFlag, Map<String, Long> addQuantityMap, Map<String, Long> makingSizeMap, String prefix) {
        Map<String, Long> adjustedMap = new HashMap<>();
        Map<String, Long> originalMap = v.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures,
                Collectors.summingLong(OrderDetailsViewDto::getNumber)));
        for (Map.Entry<String, Long> entry : originalMap.entrySet()) {
            String measure = entry.getKey();
            Long number = entry.getValue();

            // 对应key值
            if (countryFlag) {
                Long addQuantity = addQuantityMap.getOrDefault(articleNo + "_" + measure, 0L);
                number += addQuantity;
            }
            Long makingSizeNum = makingSizeMap.getOrDefault(prefix + "_" + measure, 0L);
            number -= makingSizeNum;
            if (number < 0) {
                number = 0L;
            }

            adjustedMap.put(measure, number);
        }
        return adjustedMap;
    }

    /**
     *  获取对应订单的加数
     *
     * @param id 订单id
     * @return {@link Map }<{@link String }, {@link Long }>
     */
    private Map<String, Long> getMakingOrderDetailsMap(String id) {
        List<MakingOrderDetails> makingOrderDetails = makingOrderDetailsBiz.queryList(MakingOrderDetailsQueryDto.builder()
                .productionOrderId(id).build());
        if (CollUtil.isEmpty(makingOrderDetails)) {
            return new HashMap<>();
        }
        return makingOrderDetails.stream().collect(Collectors.groupingBy(mak -> mak.getCountryCode() + "_" + mak.getArticleNo() + "_" + mak.getMeasures(),
                Collectors.summingLong(MakingOrderDetails::getNumber)));
    }

    /**
     *  查询生产制单详情
     *
     * @param productionOrderId 订单id
     * @return {@link Map }<{@link String }, {@link Long }>
     */
    private Map<String, Long> getOrderAddQuantity(String productionOrderId) {
        List<OrderAddQuantity> orderAddQuantities = quantityBiz.queryList(OrderAddQuantityQueryDto.builder()
                .productionOrderId(productionOrderId).build());
        if (CollUtil.isEmpty(orderAddQuantities)) {
            return new HashMap<>();
        }
        return orderAddQuantities.stream().collect(Collectors.groupingBy(addQuantity -> addQuantity.getArticleNo() + "_" + addQuantity.getMeasures(),
                Collectors.summingLong(OrderAddQuantity::getNumber)));
    }

    private Map<String, Order> getOrderMap(List<String> orderIdList) {
        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().idList(orderIdList).build());
        if (CollUtil.isEmpty(orderList)) {
            throw new ServiceException("销售订单不存在。");
        }
        return orderList.stream().collect(Collectors.toMap(Order::getId, Function.identity()));
    }

    /**
     *  创建合计行
     *
     * @param sizeTotalMap 尺码合计
     * @return {@link JSONObject }
     */
    private JSONObject createTotalRow(Map<String, Long> sizeTotalMap, int sn) {
        JSONObject totalRow = new JSONObject();
        totalRow.put("sn", sn);
        totalRow.put("makingNumber", "合计");
        totalRow.put("disabled", true);
        JSONObject mergeJson = new JSONObject();
        mergeJson.put("colSpan", 4);
        totalRow.put("makingNumber_cellConfig", mergeJson);
        totalRow.putAll(sizeTotalMap);
        return totalRow;
    }

    /**
     *  获取销售订单详情
     *
     * @param orderIdList 订单id列表
     * @param orderMap 订单映射
     * @return {@link List }<{@link OrderDetails }>
     */
    private List<OrderDetailsViewDto> getOrderDetails(List<String> orderIdList, Map<String, Order> orderMap) {
        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder()
                .orderIdList(orderIdList).build());
        if (CollUtil.isEmpty(orderDetailsList)) {
            throw new ServiceException("销售订单详情不存在。");
        }
        // 数据转换
        List<OrderDetailsViewDto> detailsViewDtoList = OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetailsList);
        for (OrderDetailsViewDto viewDto : detailsViewDtoList) {
            Order order = orderMap.get(viewDto.getOrderId());
            if (order != null) {
                viewDto.setCountryName(order.getCountryName());
                viewDto.setCountryCode(order.getCountryCode());
            }
        }

        return detailsViewDtoList;
    }


    /**
     * 创建基础列配置
     */
    private JSONObject createColumn(String title, String dataIndex) {
        JSONObject column = new JSONObject();
        column.put("title", title);
        column.put("dataIndex", dataIndex);
        return column;
    }


    private JSONObject createMakerColumn(String title, String dataIndex) {
        JSONObject column = new JSONObject();
        column.put("title", title);
        column.put("dataIndex", dataIndex);
        column.put("valueType", "text");
        return column;
    }

    /**
     * 创建尺码列配置
     */
    private JSONObject createMeasureColumn(String measure) {
        JSONObject column = new JSONObject();
        column.put("title", measure);
        column.put("dataIndex", measure);
        column.put("valueType", "number");
        column.put("isColumnsTotals", true);

        JSONObject fieldProps = new JSONObject();
        fieldProps.put("onlyPositiveNumber", true);
        column.put("fieldProps", fieldProps);

        return column;
    }

    /**
     * 创建合计列配置
     */
    private JSONObject createTotalColumn() {
        JSONObject totalColumn = new JSONObject();
        totalColumn.put("title", "合计");
        totalColumn.put("dataIndex", "total");
        totalColumn.put("isRowsTotals", true);
        totalColumn.put("rowTotal", true);
        return totalColumn;
    }

    /**
     *  获取销售主键
     *
     * @param id 生成订单主键
     * @return {@link List }<{@link String }>
     */
    private List<String> getOrderIdList(String id) {
        // 查询对应的生成订单中间表
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz
                .queryList(OrderProductionLinkQueryDto.builder().productionOrderId(id).build());
        if (CollUtil.isEmpty(orderProductionLinks)) {
            throw new ServiceException("生产订单中间表不存在。");
        }
        // 提取对应的销售订单主键信息
        return orderProductionLinks.stream().map(OrderProductionLink::getOrderId).distinct().toList();
    }

    /**
     *  获取对应国家的所有尺码
     *
     * @param orderDetailsList 销售订单详情
     * @param modelId  款号
     * @return {@link List }<{@link String }>
     */
    private List<String> getMeasuresList(List<OrderDetailsViewDto> orderDetailsList, String modelId) {
        Set<String> measuresList = orderDetailsList.stream().map(OrderDetailsViewDto::getMeasures).collect(Collectors.toSet());

        // 查询对应的款式尺码数据-> 就是为了排序
        ModelSizeQueryDto modelSizeQueryDto = ModelSizeQueryDto.builder()
                .modelId(modelId).build();
        modelSizeQueryDto.setSortColumn("+sort");
        List<ModelSize> modelSizes = modelSizeBiz.queryList(modelSizeQueryDto);

        return modelSizes.stream().map(ModelSize::getDataSizeName).filter(Objects::nonNull)
                .filter(measuresList::contains).collect(Collectors.toList());
    }


    /**
     *  生产制单保存接口
     *
     * @param param 生成制单参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean addMakingOrder(String param) {
        // 1. 参数解析和基础验证
        JSONObject parseObject = validateAndParseParams(param);
        String productionOrderId = parseObject.getString("productionOrderId");
        String auditId = parseObject.getString("id");

        // 查询对应的数据信息
        ModelAnalysisOperateAudit operateAudit = modelAnalysisOperateAuditBiz.queryById(auditId);
        if (operateAudit == null) {
            throw new ServiceException("工序版本不存在。");
        }
        // 生产订单主键信息
        ProductionOrder productionOrder = productionOrderBiz.queryById(productionOrderId);
        if (productionOrder == null) {
            throw new ServiceException("生产订单不存在。");
        }

        // 查询款式信息
        Model model = modelBiz.queryById(productionOrder.getModelId());
        if (model == null) {
            throw new ServiceException("款式不存在。");
        }

        // 国家+货号+尺码 -> 数量
        Map<String, Long> sizeNumberMap = getSizeNumberMap(productionOrderId);
        // 对应数据源信息
        JSONArray dataSource = parseObject.getJSONArray("dataSource");
        if (CollUtil.isEmpty(dataSource)) {
            throw new ServiceException("数据源不存在。");
        }
        // 构建制单数据
        MakingOrderAddDto baseMakingOrder = buildBaseMakingOrder(productionOrder, model, operateAudit);

        // 根据国家进行分组
        Map<String, List<JSONObject>> countryCodeGroup = dataSource.stream()
                .map(obj -> (JSONObject) obj).collect(Collectors.groupingBy(item -> item.getString("countryCode")));
        List<String> errorList = new ArrayList<>();
        List<MakingOrderAddDto> makingOrderAddDtoList = new ArrayList<>();
        List<MakingOrderDetailsAddDto> makingOrderDetailsAddDtoList = new ArrayList<>();
        for (Map.Entry<String, List<JSONObject>> entry : countryCodeGroup.entrySet()) {
            List<JSONObject> sizeJsonList = entry.getValue();
            JSONObject sizeJson = sizeJsonList.get(0);
            String idStr = IdUtil.getSnowflakeNextIdStr();

            MakingOrderAddDto makingOrderAddDto = BeanUtil.copyProperties(baseMakingOrder, MakingOrderAddDto.class);
            makingOrderAddDto.setId(idStr);
            makingOrderAddDto.setCountryCode(sizeJson.getString("countryCode"));
            makingOrderAddDto.setCountryName(sizeJson.getString("countryName"));
            makingOrderAddDto.setMakingNumber(sizeJson.getString("makingNumber"));
            makingOrderAddDto.setProcessVersion(sizeJson.getString("processVersion"));

            Set<String> articleNoList = new HashSet<>();
            long totalOrderQuantity = 0;

            for (JSONObject size : sizeJsonList) {
                MakingOrderDetailsAddDto detailsDto = buildMakingOrderDetails(size, productionOrderId, idStr);
                if (detailsDto.getNumber() == null || detailsDto.getNumber() <= 0) {
                    continue;
                }
                processSizeItem(detailsDto, sizeNumberMap, articleNoList, errorList);
                makingOrderDetailsAddDtoList.add(detailsDto);
                totalOrderQuantity += detailsDto.getNumber();
            }

            makingOrderAddDto.setArticleNo(String.join(",", articleNoList));
            makingOrderAddDto.setOrderQuantity((int) totalOrderQuantity);
            makingOrderAddDtoList.add(makingOrderAddDto);

        }

        validateProcessingResul(errorList, makingOrderAddDtoList, makingOrderDetailsAddDtoList);
        modelAnalysisOperateAuditBiz.updateById(operateAudit.setIsOnline(true));

        return biz.batchAdd(makingOrderAddDtoList) && makingOrderDetailsBiz.batchAdd(makingOrderDetailsAddDtoList);
    }

    /**
     *  验证处理结果
     *
     * @param errorList 错误信息
     * @param makingOrderAddDtoList 添加制单数据
     * @param makingOrderDetailsAddDtoList 添加制单详情数据
     */
    private void validateProcessingResul(List<String> errorList, List<MakingOrderAddDto> makingOrderAddDtoList,
                                         List<MakingOrderDetailsAddDto> makingOrderDetailsAddDtoList) {
        if (CollUtil.isNotEmpty(errorList)) {
            throw new ServiceException(errorList.toString());
        }

        if (CollUtil.isEmpty(makingOrderAddDtoList)) {
            throw new ServiceException("生产制单没有数据可生成。");
        }

        if (CollUtil.isEmpty(makingOrderDetailsAddDtoList)) {
            throw new ServiceException("生产制单详情没有数据可生成。");
        }
    }


    /**
     *  创建生产制单详情
     *
     * @param size 尺码信息
     * @param productionOrderId 生成制单id
     * @param makingOrderId 生成制单id
     * @return {@link MakingOrderDetailsAddDto }
     */
    private MakingOrderDetailsAddDto buildMakingOrderDetails(JSONObject size, String productionOrderId, String makingOrderId) {
        return MakingOrderDetailsAddDto.builder()
                .productionOrderId(productionOrderId)
                .makingOrderId(makingOrderId)
                .articleNo(size.getString("articleNo"))
                .colour(size.getString("colour"))
                .measures(size.getString("measures"))
                .number(size.getLong("number"))
                .countryCode(size.getString("countryCode"))
                .countryName(size.getString("countryName"))
                .build();
    }


    private void processSizeItem(MakingOrderDetailsAddDto detailsDto,
                                 Map<String, Long> sizeNumberMap,
                                 Set<String> articleNoList, List<String> errorList) {
        String articleNo = detailsDto.getArticleNo();
        articleNoList.add(articleNo);

        String key = detailsDto.getCountryCode() + "_" + articleNo + "_" + detailsDto.getMeasures();
        Long allowedQuantity = sizeNumberMap.get(key);
        if (allowedQuantity == null) {
            String str = "国家：" +
                    detailsDto.getCountryName() +
                    "货号：" +
                    articleNo +
                    "尺码：" +
                    detailsDto.getMeasures()  + "在订单尺码中不存在";
            errorList.add(str);
            return;
        }

        Long number = detailsDto.getNumber();
        if (number > allowedQuantity) {
            String errorBuilder = "国家：" +
                    detailsDto.getCountryName() +
                    "货号：" +
                    articleNo +
                    "尺码：" +
                    detailsDto.getMeasures() +
                    "数量：" +
                    number +
                    "大于对应订单数量：" +
                    allowedQuantity;
            errorList.add(errorBuilder);
        }
    }



    /**
     *  构建基础生产制单
     *
     * @param productionOrder 生产订单
     * @param model 模型
     * @param analysisOperateAudit 审核
     * @return {@link MakingOrderAddDto }
     */
    private MakingOrderAddDto buildBaseMakingOrder(ProductionOrder productionOrder, Model model, ModelAnalysisOperateAudit analysisOperateAudit) {
        return MakingOrderAddDto.builder()
                .productionNumber(productionOrder.getProductionNumber())
                .modelId(model.getId())
                .modelCode(model.getModelCode())
                .styleClassifyId(model.getStyleClassifyId())
                .styleClassifyName(model.getStyleClassifyName())
                .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                .processVersion(analysisOperateAudit.getProduceArticleNo())
                .orderQuantity(productionOrder.getOrderQuantity())
                .brandId(model.getBrandId())
                .brandName(model.getBrandName())
                .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                .syncStatus(0)
                .build();
    }


    /**
     *  添加分析版本
     *
     * @param param 参数
     * @return {@link JSONObject }
     */
    private JSONObject validateAndParseParams(String param) {
        JSONObject parseObject = JSONObject.parseObject(param);
        if (!parseObject.containsKey("productionOrderId")) {
            throw new ServiceException("生产订单的ID主键未传。");
        }
        if (!parseObject.containsKey("id")) {
            throw new ServiceException("工序版本主键未传。");
        }
        return parseObject;
    }

    /**
     *  获取对应国家的所有尺码
     *
     * @param productionOrderId 生产订单主键
     * @return {@link Map }<{@link String }, {@link Long }>
     */
    private Map<String, Long> getSizeNumberMap(String productionOrderId) {
        List<String> orderIdList = getOrderIdList(productionOrderId);
        // 销售订单对应国家
        Map<String, Order> orderMap = getOrderMap(orderIdList);
        Map<String, Long> orderAddQuantity = getOrderAddQuantity(productionOrderId);
        List<OrderDetailsViewDto> validOrderDetails = getOrderDetails(orderIdList, orderMap);
        Map<String, Long> makingOrderDetailsMap = getMakingOrderDetailsMap(productionOrderId);
        // 根据国家货号尺码进行分组
        Map<String, Long> measuresNumberMap = validOrderDetails.stream().collect(Collectors.groupingBy(order -> order.getCountryCode() + "_" + order.getArticleNo() + "_" + order.getMeasures(),
                Collectors.summingLong(OrderDetailsViewDto::getNumber)));
        Map<String, Long> makingSizeMap = new HashMap<>(measuresNumberMap.size());
        for (Map.Entry<String, Long> entry : measuresNumberMap.entrySet()) {
            String key = entry.getKey();

            int firstUnderscore = key.indexOf('_');
            int secondUnderscore = key.indexOf('_', firstUnderscore + 1);
            String countryCode = key.substring(0, firstUnderscore);

            Long number = entry.getValue();

            // 中国地区特殊处理
            if ("CN".equals(countryCode)) {
                String articleNo = key.substring(firstUnderscore + 1, secondUnderscore);
                String measure = key.substring(secondUnderscore + 1);
                String articleNoSize = articleNo + "_" + measure;
                Long addQuantity = orderAddQuantity.getOrDefault(articleNoSize, 0L);
                number += addQuantity;
            }

            // 减去制单明细数量
            Long makingOrderDetailsNumber = makingOrderDetailsMap.getOrDefault(key, 0L);
            number -= makingOrderDetailsNumber;

            // 确保不为负数
            if (number < 0) {
                number = 0L;
            }

            makingSizeMap.put(key, number);
        }

        return makingSizeMap;
    }
}
