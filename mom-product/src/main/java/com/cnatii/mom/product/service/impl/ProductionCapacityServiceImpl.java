package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dto.add.ProductionCapacityAddDto;
import com.cnatii.mom.product.dto.query.ProductionCapacityQueryDto;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.ProductionCapacityService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产产能表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class ProductionCapacityServiceImpl implements ProductionCapacityService {

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ModelAnalysisProcessBiz modelAnalysisProcessBiz;

    @Resource
    private ProductionCapacityBiz productionCapacityBiz;
    @Resource
    private OrderBiz orderBiz;
    @Resource
    private ProductionOrderBiz productionOrderBiz;
    @Resource
    private OrderDetailsBiz orderDetailsBiz;
    @Resource
    private OrderAddQuantityBiz orderAddQuantityBiz;
    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;


    @Override
    public Map<String, BigDecimal> genProductionCapacityAndGet(List<String> productionNumberList) {
        if (CollUtil.isEmpty(productionNumberList)) {
            return Collections.emptyMap();
        }

        List<ProductionOrder> productionOrderList = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().productionNumberList(productionNumberList).build());
        if (CollUtil.isEmpty(productionOrderList)) {
            return Collections.emptyMap();
        }

        List<String> modelIdList = productionOrderList.stream().map(ProductionOrder::getModelId).distinct().toList();

        // 1. 确保产能记录存在
        this.genProductionCapacity(modelIdList);

        // 2. 查询一次，获取所有相关的产能记录
        List<ProductionCapacity> productionCapacityList = productionCapacityBiz.queryList(ProductionCapacityQueryDto.builder()
                .modelIdList(modelIdList).build());

        // 3. 刷新数据，并直接返回更新后的列表
        List<ProductionCapacity> updatedProductionCapacityList = this.refreshProductionCapacity(productionOrderList, productionCapacityList);

        // 4. 使用内存中的最新数据生成结果，无需再次查询数据库
        return updatedProductionCapacityList.stream()
                .collect(Collectors.toMap(ProductionCapacity::getModelId, ProductionCapacity::getProductionCapacity, (a, b) -> b));
    }

    private List<ProductionCapacity> refreshProductionCapacity(List<ProductionOrder> productionOrderList, List<ProductionCapacity> productionCapacityList) {
        if (CollUtil.isEmpty(productionCapacityList)) {
            return Collections.emptyList();
        }

        List<String> modelIdList = productionCapacityList.stream().map(ProductionCapacity::getModelId).distinct().toList();

        // 获取订单数量
        Map<String, Integer> modelIdAndOrderNumMap = this.getModelIdAndOrderNumMap(productionOrderList);
        // 获取缝制工时
        Map<String, Double> modelIdAndSewingHoursMap = this.getSewingHoursMap(modelIdList);

        List<ProductionCapacity> updateProductionCapacityList = new ArrayList<>();
        for (ProductionCapacity productionCapacity : productionCapacityList) {
            Double sewingHours = modelIdAndSewingHoursMap.getOrDefault(productionCapacity.getModelId(), 0.0);
            BigDecimal ieCapacity = BigDecimal.ZERO;
            if (sewingHours > 0) {
                ieCapacity = BigDecimal.valueOf(36000).divide(BigDecimal.valueOf(sewingHours), 2, RoundingMode.HALF_DOWN);
            }

            // 更新传入列表中的对象状态
            productionCapacity.setTotalOrderNum(modelIdAndOrderNumMap.getOrDefault(productionCapacity.getModelId(), 0));
            productionCapacity.setSewingHours(BigDecimal.valueOf(sewingHours));
            productionCapacity.setIeCapacity(ieCapacity);

            // 创建用于数据库更新的DTO
            updateProductionCapacityList.add(ProductionCapacity.builder()
                    .id(productionCapacity.getId())
                    .totalOrderNum(productionCapacity.getTotalOrderNum())
                    .sewingHours(productionCapacity.getSewingHours())
                    .ieCapacity(ieCapacity)
                    .build());
        }

        if (CollUtil.isNotEmpty(updateProductionCapacityList)) {
            productionCapacityBiz.updateBatchById(updateProductionCapacityList);
        }
        // 返回被修改过的列表
        return productionCapacityList;
    }

    private Map<String, Double> getSewingHoursMap(List<String> modelIdList) {
        List<ModelAnalysisProcess> analysisProcessList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                .modelIdList(modelIdList)
                .workshopNo("CF")
                .versionNumber(1)
                .build());

        return CollUtil.emptyIfNull(analysisProcessList).stream()
                .filter(p -> ObjUtil.isNotNull(p.getTimeAllowance()))
                .collect(Collectors.groupingBy(
                        ModelAnalysisProcess::getModelId,
                        Collectors.summingDouble(p -> p.getTimeAllowance().doubleValue())
                ));
    }

    private void genProductionCapacity(List<String> modelIdList) {
        if (CollUtil.isEmpty(modelIdList)) {
            return;
        }

        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isEmpty(modelList)) {
            return;
        }

        List<ProductionCapacity> existProductionCapacityList = productionCapacityBiz.queryList(ProductionCapacityQueryDto.builder()
                .modelIdList(modelIdList).build());
        List<String> existModelIdList = CollUtil.isEmpty(existProductionCapacityList) ? List.of() : existProductionCapacityList.stream().map(ProductionCapacity::getModelId).toList();

        List<ProductionCapacityAddDto> addProductionCapacityDtoList = modelList.stream()
                .filter(model -> !existModelIdList.contains(model.getId()))
                .map(model -> ProductionCapacityAddDto.builder()
                        .modelId(model.getId())
                        .modelCode(model.getModelCode())
                        .styleClassifyId(model.getStyleClassifyId())
                        .styleClassifyName(model.getStyleClassifyName())
                        .brandId(model.getBrandId())
                        .brandName(model.getBrandName())
                        .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                        .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                        .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                        .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                        .knitWovenDictionaryDetailName(model.getKnitWovenDictionaryDetailName())
                        .knitWovenDictionaryDetailCode(model.getKnitWovenDictionaryDetailCode())
                        .totalOrderNum(0)
                        .sewingHours(BigDecimal.ZERO)
                        .ieCapacity(BigDecimal.ZERO)
                        .productionCapacity(BigDecimal.ZERO)
                        .build()
                ).toList();

        if (CollUtil.isNotEmpty(addProductionCapacityDtoList)) {
            productionCapacityBiz.batchAdd(addProductionCapacityDtoList);
        }
    }

    private Map<String, Integer> getModelIdAndOrderNumMap(List<ProductionOrder> productionOrderList) {
    List<String> productionOrderIds = productionOrderList.stream()
            .map(ProductionOrder::getId)
            .distinct()
            .toList();

    if (CollUtil.isEmpty(productionOrderIds)) {
        return Collections.emptyMap();
    }

    // 1. 一次性获取所有相关数据
    // 获取生产订单加数
    Map<String, List<OrderAddQuantity>> addQuantityMap = this.getOrderAddQuantityMap(productionOrderIds);

    // 查询销售订单和生产订单中间表
    List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder()
            .productionOrderIdList(productionOrderIds).build());
    Map<String, List<String>> prodToSalesOrderIdMap = CollUtil.emptyIfNull(orderProductionLinks).stream()
            .collect(Collectors.groupingBy(OrderProductionLink::getProductionOrderId,
                    Collectors.mapping(OrderProductionLink::getOrderId, Collectors.toList())));

    // 获取所有关联的销售订单ID
    List<String> allSalesOrderIds = orderProductionLinks.stream().map(OrderProductionLink::getOrderId).distinct().toList();
    if (CollUtil.isEmpty(allSalesOrderIds)) {
        // 如果没有关联的销售订单，只需处理加数
        Map<String, Integer> modelIdToOrderNum = new HashMap<>();
        for (ProductionOrder productionOrder : productionOrderList) {
            int totalNum = CollUtil.emptyIfNull(addQuantityMap.get(productionOrder.getId())).stream()
                    .mapToInt(q -> q.getNumber().intValue())
                    .sum();
            if (totalNum > 0) {
                modelIdToOrderNum.merge(productionOrder.getModelId(), totalNum, Integer::sum);
            }
        }
        return modelIdToOrderNum;
    }

    // 获取销售订单详情
    Map<String, List<OrderDetails>> salesOrderDetailsMap = CollUtil.emptyIfNull(orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(allSalesOrderIds).build()))
            .stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));

    // 获取销售订单主信息并构建Map以便快速查找
    Map<String, Order> salesOrderMap = CollUtil.emptyIfNull(orderBiz.queryList(OrderQueryDto.builder().idList(allSalesOrderIds).build()))
            .stream().collect(Collectors.toMap(Order::getId, order -> order, (a, b) -> a));


    // 2. 聚合计算每个款号的总订单数
    Map<String, Integer> modelIdToOrderNum = new HashMap<>();
    for (ProductionOrder productionOrder : productionOrderList) {
        String modelId = productionOrder.getModelId();
        String prodOrderId = productionOrder.getId();
        int totalNum = 0;

        // a. 累加生产订单加数
        totalNum += CollUtil.emptyIfNull(addQuantityMap.get(prodOrderId)).stream()
                .mapToInt(q -> q.getNumber().intValue())
                .sum();

        // b. 累加匹配的销售订单数量
        List<String> relatedSalesOrderIds = prodToSalesOrderIdMap.get(prodOrderId);
        if (CollUtil.isNotEmpty(relatedSalesOrderIds)) {
            for (String salesOrderId : relatedSalesOrderIds) {
                Order salesOrder = salesOrderMap.get(salesOrderId);
                // 关键优化：通过Map直接查找，并进行批次匹配
                if (salesOrder != null && ObjUtil.equals(salesOrder.getOrderBatch(), productionOrder.getLastOrderBatch())) {
                    totalNum += CollUtil.emptyIfNull(salesOrderDetailsMap.get(salesOrderId)).stream()
                            .mapToInt(d -> d.getNumber().intValue())
                            .sum();
                }
            }
        }
        if (totalNum > 0) {
            modelIdToOrderNum.merge(modelId, totalNum, Integer::sum);
        }
    }

    return modelIdToOrderNum;
}

    private Map<String, List<OrderAddQuantity>> getOrderAddQuantityMap(List<String> productionOrderIds) {
        List<OrderAddQuantity> allArderAddQuantityList = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder()
                .productionOrderIdList(productionOrderIds).build());
        return Optional.ofNullable(allArderAddQuantityList).orElseGet(List::of)
                .stream().collect(Collectors.groupingBy(OrderAddQuantity::getProductionOrderId));
    }
}
