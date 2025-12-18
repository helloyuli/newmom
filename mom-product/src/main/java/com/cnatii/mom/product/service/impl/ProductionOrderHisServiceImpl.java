package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.ChangeType;
import com.cnatii.mom.common.product.dto.add.ProductionOrderHisAddDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderHisViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.biz.ProductionOrderBiz;
import com.cnatii.mom.product.biz.ProductionOrderHisBiz;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.entity.ProductionOrder;
import com.cnatii.mom.product.entity.ProductionOrderHis;
import com.cnatii.mom.product.mapper.ProductionOrderHisMapper;
import com.cnatii.mom.product.service.ModelSizeService;
import com.cnatii.mom.product.service.ProductionOrderHisService;
import jakarta.annotation.Resource;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产订单变更记录 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Log4j2
@Service
public class ProductionOrderHisServiceImpl implements ProductionOrderHisService {

    @Resource
    private ProductionOrderHisBiz biz;

    @Resource
    private ProductionOrderBiz orderBiz;

    @Resource
    private ModelSizeService modelSizeService;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private CommonLogic commonLogic;

    /**
     * 创建生产订单变更记录
     *
     * @param productionOrderViewDto 生产订单视图dto
     */
    @Override
    public void createProductionOrderHis(ProductionOrderViewDto productionOrderViewDto) {
        List<ProductionOrderHis> productionOrderHis = biz.queryList(ProductionOrderHisQueryDto.builder().productionOrdderId(productionOrderViewDto.getId()).build());
        Integer changeType = ChangeType.INSERT.getCode();
        if (CollUtil.isNotEmpty(productionOrderHis)) {
            changeType = ChangeType.UPDATE.getCode();
        }

        //获取所有的销售订单
//        List<Order> orderList = orderBiz.queryList(OrderQueryDto.builder().productNumber(productionOrderViewDto.getProductionNumber()).build());
        List<Order> orderList = commonLogic.getOrderList(productionOrderViewDto.getId());
        List<OrderDetails> orderDetailsList = new ArrayList<>();
        if (CollUtil.isNotEmpty(orderList)) {
            List<String> orderIdList = orderList.stream().map(Order::getId).toList();
            orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        }
        List<ProductionOrderHisAddDto> batchAddList = new ArrayList<>();
        //获取所有销售订单明细数据
        List<OrderDetails> finalOrderDetailsList = orderDetailsList;
        Integer finalChangeType = changeType;
        orderList.stream().collect(Collectors.groupingBy(i->i.getCountryName() + i.getDeliveryTime())).forEach((param, tmpList)->{
            List<String> tmpOrderIdList = tmpList.stream().map(Order::getId).toList();

            Order order = tmpList.get(0);

            finalOrderDetailsList.stream().filter(i->tmpOrderIdList.contains(i.getOrderId())).collect(Collectors.groupingBy(OrderDetails::getArticleNoSuitJoint)).forEach((articleNo, tmpDetailList)->{
                ProductionOrderHisAddDto tmpHis = new ProductionOrderHisAddDto();
                tmpHis.setProductionOrdderId(productionOrderViewDto.getId());
                tmpHis.setChangeType(finalChangeType);
                tmpHis.setChangeDate(LocalDateTimeUtil.format(LocalDateTimeUtil.now(), "yyyy-MM-dd HH:mm:ss"));
                tmpHis.setLastOrderBatch(productionOrderViewDto.getLastOrderBatch());
                tmpHis.setLastOrderBatchName(productionOrderViewDto.getLastOrderBatchName());
                tmpHis.setModelCode(productionOrderViewDto.getModelCode());
                tmpHis.setArticleNo(articleNo);
                tmpHis.setCountryName(order.getCountryName());
                tmpHis.setDeliveryDate(LocalDateTimeUtil.format(order.getDeliveryTime(), "yyyy-MM-dd"));
                //获取具体的数量
                List<String> qualityStrList = new ArrayList<>();
                if (CollUtil.isNotEmpty(tmpDetailList)) {
                    tmpDetailList.stream().sorted(Comparator.comparing(OrderDetails::getMeasures)).collect(Collectors.groupingBy(OrderDetails::getMeasures)).forEach((measure, tmpSizeDetailList) -> {
                                String tmpQualityStr = measure + "-" + tmpSizeDetailList.stream().filter(i -> i.getNumber() != null && i.getNumber() != 0L).mapToLong(OrderDetails::getNumber).sum();
                                qualityStrList.add(tmpQualityStr);
                            });
                }
                tmpHis.setSizeDetail(String.join(",", qualityStrList));
                tmpHis.setSumQuantity(Math.toIntExact(tmpDetailList.stream().filter(i -> i.getNumber() != null && i.getNumber() != 0L).mapToLong(OrderDetails::getNumber).sum()));
                batchAddList.add(tmpHis);
            });
        });
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.batchAdd(batchAddList);
        }
    }

    @Override
    public List<ProductionOrderHisViewDto> queryList(ProductionOrderHisQueryDto queryDto) {
        ProductionOrder productionOrder = orderBiz.queryById(queryDto.getProductionOrdderId());
        if (productionOrder == null) {
            throw new ServiceException("生产订单不存在");
        }

        // 查询全部变更记录，不再按lastOrderBatch过滤
        List<ProductionOrderHis> productionOrderHis = biz.queryList(queryDto);
        List<ProductionOrderHisViewDto> viewDtoList = ProductionOrderHisMapper.INSTANCE.entityList2ViewDtoList(productionOrderHis);
        initListResult(viewDtoList);
        return viewDtoList;
    }


    private void initListResult(List<ProductionOrderHisViewDto> viewDtoList){
        if (CollUtil.isEmpty(viewDtoList)) {
            return;
        }

        // 获取变更类型名称
        viewDtoList.forEach(i -> i.setChangeTypeName(ChangeType.getNameByCode(i.getChangeType())));


        List<String> productionOrderIdList = viewDtoList.stream().map(ProductionOrderHisViewDto::getProductionOrdderId).distinct().toList();
        List<ProductionOrder> productionOrderList = orderBiz.queryList(ProductionOrderQueryDto.builder().idList(productionOrderIdList).build());
        if (CollUtil.isEmpty(productionOrderList)) {
            return;
        }

        Map<String, String> productionOrderMap = productionOrderList.stream().collect(Collectors.toMap(ProductionOrder::getId, ProductionOrder::getModelId));

        List<String> modelIds = productionOrderList.stream().map(ProductionOrder::getModelId).distinct().toList();
        List<ModelSizeViewDto> modelSizeViewDtoList = modelSizeService.queryList(ModelSizeQueryDto.builder().modelIdList(modelIds).build());
        if (CollUtil.isEmpty(modelSizeViewDtoList)) {
            return;
        }

        Map<String, List<ModelSizeViewDto>> modelSizeMap = modelSizeViewDtoList.stream()
                .collect(Collectors.groupingBy(ModelSizeViewDto::getModelId,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream().sorted(Comparator.comparing(ModelSizeViewDto::getSort, Comparator.nullsLast(Comparator.naturalOrder()))).toList()
                        )
                ));
        for (ProductionOrderHisViewDto viewDto : viewDtoList) {
            String sizeDetail = viewDto.getSizeDetail();
            if (StrUtil.isBlank(sizeDetail)) {
                continue;
            }

            String[] sizeDetailArr = sizeDetail.split(",");
            if (sizeDetailArr.length <= 1) {
                continue;
            }

            String modelId = productionOrderMap.get(viewDto.getProductionOrdderId());
            if (StrUtil.isBlank(modelId)) {
                continue;
            }
            List<ModelSizeViewDto> modelSizeList = modelSizeMap.getOrDefault(modelId, Collections.emptyList());
            if (CollUtil.isEmpty(modelSizeList)) {
                continue;
            }

            // 按 modelSizeList 顺序重新排序 sizeDetail
            Map<String, String> sizeMap = Arrays.stream(sizeDetailArr)
                    .collect(Collectors.toMap(
                            s -> s.split("-")[0],
                            s -> s.split("-")[1],
                            (a, b) -> a
                    ));

            String sortedSizeDetail = modelSizeList.stream()
                    .filter(size -> sizeMap.containsKey(size.getDataSizeName()))
                    .map(size -> size.getDataSizeName() + "-" + sizeMap.get(size.getDataSizeName()))
                    .collect(Collectors.joining(","));

            viewDto.setSizeDetail(sortedSizeDetail);
        }
    }
}
