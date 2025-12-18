package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.product.OrderBatchEnum;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderAddQuantityQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderDetailViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ProductionOrderDetailMapper;
import com.cnatii.mom.product.service.ProductionOrderDetailService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 生产订单详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Service
public class ProductionOrderDetailServiceImpl implements ProductionOrderDetailService {

    @Resource
    private ProductionOrderDetailBiz biz;
    @Resource
    private ProductionOrderBiz productionOrderBiz;
    @Resource
    private OrderBiz orderBiz;
    @Resource
    private OrderAddQuantityBiz orderAddQuantityBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private OrderAddQuantityBiz quantityBiz;

    @Override
    public List<ProductionOrderDetailViewDto> queryDetailList(ProductionOrderDetailQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getProductionOrderId())) {
            throw new CheckedException("生产订单主键不能为空");
        }
        List<ProductionOrderDetail> detailList = biz.queryList(queryDto);
        List<ProductionOrderDetailViewDto> resultList = ProductionOrderDetailMapper.INSTANCE.entityList2ViewDtoList(detailList);
        return initListResult(resultList, queryDto.getProductionOrderId());
    }

    @Override
    public Object queryAllowProductNum(ProductionOrderDetailQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getProductionOrderId())) {
            throw new CheckedException("生产订单主键不能为空");
        }
        List<OrderDetailsViewDto> orderDetailsViewList = getOrderDetailList(queryDto);
        JSONObject jsonObject = new JSONObject();
        if (CollUtil.isNotEmpty(orderDetailsViewList)) {

            //写入表头
            Map<String, Object> columnMap = new LinkedHashMap<>();
            columnMap.put("序号", "id");
            columnMap.put("货号", "articleNo");
            columnMap.put("颜色", "color");
            for (String measure : orderDetailsViewList.stream().map(OrderDetailsViewDto::getMeasures).distinct().toList()) {
                columnMap.put(measure, measure);
            }

            List<Map<String, Object>> dataList = new ArrayList<>();
            int i = 1;
            Map<String, List<OrderDetailsViewDto>> detailMap = orderDetailsViewList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));
            for (Map.Entry<String, List<OrderDetailsViewDto>> entry : detailMap.entrySet()) {
                OrderDetailsViewDto tmpView = entry.getValue().get(0);
                Map<String, Object> map = new HashMap<>();
                map.put("id", i);
                map.put("articleNo", tmpView.getArticleNo());
                map.put("color", tmpView.getColour());
                entry.getValue().stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, measureList) -> {
                    map.put(measure, measureList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum());
                });
                i++;
                dataList.add(map);
            }
            jsonObject = initTable(columnMap, dataList);
        }
        return jsonObject;
    }

    private List<OrderDetailsViewDto> getOrderDetailList(ProductionOrderDetailQueryDto queryDto){
        getArticleNo(queryDto);

        List<OrderDetailsViewDto> returnList = new ArrayList<>();
        //1. 查询对应的生产单
        ProductionOrder productionOrder = productionOrderBiz.queryById(queryDto.getProductionOrderId());
        //2. 查询对应的销售订单
//        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().productNumber(productionOrder.getProductionNumber()).build());
        List<Order> orders = commonLogic.getOrderList(productionOrder.getId());
        //3. 查询对应的销售订单详情
        List<String> orderIdList = orders.stream().map(Order::getId).toList();
        List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
        //4. 获取已生产的键值对
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productionOrderId(productionOrder.getId()).build());
        Map<String, List<InstructSettingOrder>> settingOrderMap = null;
        if (CollUtil.isNotEmpty(instructSettingOrders)) {
            settingOrderMap = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getMeasures));
        }
        //5. 处理数据
        Map<String, List<InstructSettingOrder>> finalSettingOrderMap = settingOrderMap;
        orderDetails.stream().filter(i->i.getArticleNoSuitJoint().equals(queryDto.getArticleNo())).collect(Collectors.groupingBy(OrderDetails::getMeasures)).forEach((measure, tmpList)->{
            OrderDetails tmpDetail = tmpList.get(0);

            long allowNum = 0L;
            //计算可生产数
            long allNumber = tmpList.stream().filter(i -> i.getNumber() != null && i.getNumber() != 0).mapToLong(OrderDetails::getNumber).sum();

            if (CollUtil.isNotEmpty(finalSettingOrderMap) && finalSettingOrderMap.containsKey( measure)) {
                List<InstructSettingOrder> tmpSettingOrderList = finalSettingOrderMap.get(measure);
                long alreadyNum = tmpSettingOrderList.stream().mapToLong(InstructSettingOrder::getOrderNum).sum();
                allowNum = allNumber > alreadyNum ? allNumber - alreadyNum : 0;
            }else {
                allowNum = allNumber;
            }

            OrderDetailsViewDto tmpView = new OrderDetailsViewDto();
            tmpView.setArticleNo(tmpDetail.getArticleNo());
            tmpView.setArticleNoSuitJoint(tmpDetail.getArticleNoSuitJoint());
            tmpView.setColour(tmpDetail.getColour());
            tmpView.setMeasures( measure);

            tmpView.setNumber(allowNum);
            returnList.add(tmpView);
        });

        return returnList;
    }

    /**
     * 拆分货号
     *
     * @param queryDto 查询参数
     */
    private void getArticleNo(ProductionOrderDetailQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getArticleNo())) {
            if (queryDto.getArticleNo().contains("/T")) {
                queryDto.setArticleNo(queryDto.getArticleNo().split("/T")[0]);
            }
        }
    }


    private JSONObject initTable(Map<String, Object> columnMap, List<Map<String, Object>> dataList) {
        JSONObject tableConfig = new JSONObject();
        JSONObject table = new JSONObject();
        //写入表头
        JSONArray column = new JSONArray();
        columnMap.forEach((name, index) -> column.add(initObj(name, index)));
        table.put("columns", column);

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


    private JSONObject initObj(String name, Object index) {
        JSONObject obj = new JSONObject();
        obj.put("title", name);
        obj.put("dataIndex", index);
        return obj;
    }

    /**
     * 初始化列表查询结果
     *
     * @param resultList 结果列表
     */
    private List<ProductionOrderDetailViewDto> initListResult(List<ProductionOrderDetailViewDto> resultList, String productionOrderId) {
        //获取当前的生产订单
        ProductionOrder productionOrder = productionOrderBiz.queryById(productionOrderId);
        //获取所有的销售订单
        List<OrderAddQuantity> addQuantityList = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder().productionOrderId(productionOrder.getId()).build());

        //获取当前生产单的已生产数
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productionOrderId(productionOrder.getId()).build());


        for (ProductionOrderDetailViewDto viewDto : resultList) {
            if (CollUtil.isNotEmpty(addQuantityList)) {
                viewDto.setAddQuantity(Math.toIntExact(addQuantityList.stream().filter(i -> i.getArticleNo().equals(viewDto.getArticleNo()) && i.getNumber() != 0).mapToLong(OrderAddQuantity::getNumber).sum()));
            }

            Integer allowProductionQuantity = getAllowProductionQuantity(viewDto, productionOrder);
            Integer alreadyProductionQuantity = 0;
            if (CollUtil.isNotEmpty(instructSettingOrders)) {
                 alreadyProductionQuantity = Math.toIntExact(instructSettingOrders.stream().filter(i -> i.getArticleNo().equals(viewDto.getArticleNo()))
                         .mapToLong(InstructSettingOrder::getSumNum).sum());
            }
            viewDto.setAllowProductionQuantity(allowProductionQuantity - alreadyProductionQuantity);
            if (StrUtil.isNotBlank(productionOrder.getSuit())) {
                viewDto.setArticleNo(viewDto.getArticleNo() + "/" + productionOrder.getSuit());
            }
            viewDto.setAlreadyProductionQuantity(alreadyProductionQuantity);
        }

        return resultList.stream().sorted(Comparator.comparing(ProductionOrderDetailViewDto::getArticleNo, Comparator.nullsLast(Comparator.naturalOrder()))).toList();
    }

    private static Integer getAllowProductionQuantity(ProductionOrderDetailViewDto viewDto, ProductionOrder productionOrder) {
        Integer allowProductionQuantity = 0;
        if (OrderBatchEnum.OFFICIAL_ORDER.getName().equals(productionOrder.getLastOrderBatchName())) {
            allowProductionQuantity = viewDto.getConfirmOrderQuantity();
        } else if (OrderBatchEnum.FINAL_ORDER.getName().equals(productionOrder.getLastOrderBatchName())) {
            allowProductionQuantity = viewDto.getFinalOrderQuantity();
        } else if (OrderBatchEnum.INITIAL_ORDER.getName().equals(productionOrder.getLastOrderBatchName())) {
            allowProductionQuantity = viewDto.getFirstOrderQuantity();
        } else if (OrderBatchEnum.ADVANCE_ORDER.getName().equals(productionOrder.getLastOrderBatchName())) {
            allowProductionQuantity = viewDto.getPreOrderQuantity();
        }
        return allowProductionQuantity;
    }
}
