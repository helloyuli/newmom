package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.product.ChangeType;
import com.cnatii.mom.common.product.dto.add.SalesOrderHisAddDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.query.SalesOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.product.dto.view.SalesOrderHisViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.OrderColorPriceBiz;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.biz.SalesOrderHisBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.entity.SalesOrderHis;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.mapper.SalesOrderHisMapper;
import com.cnatii.mom.product.service.SalesOrderHisService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 销售订单变更记录 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Service
public class SalesOrderHisServiceImpl implements SalesOrderHisService {

    @Resource
    private SalesOrderHisBiz biz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private OrderColorPriceBiz orderColorPriceBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    /**
     * 新增销售订单更新记录
     *
     * @param order 顺序
     */
    @Override
    public void createSalesOrderHis(OrderViewDto order) {
        //1. 查询当前的销售订单是否存在更新记录
        List<SalesOrderHis> salesOrderHis = biz.queryList(SalesOrderHisQueryDto.builder().salesOrderId(order.getId()).build());
        Integer changeType = ChangeType.INSERT.getCode();
        if (CollUtil.isNotEmpty(salesOrderHis)) {
            changeType = ChangeType.UPDATE.getCode();
        }
        //获取当前的款式记录
        Model model = modelBiz.queryById(order.getStyleId());

        //获取货号表
        List<OrderColorPrice> orderColorPrices = orderColorPriceBiz.queryList(OrderColorPriceQueryDto.builder().orderId(order.getId()).build());
        List<OrderColorPriceViewDto> colorPriceViewDtoList = OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(orderColorPrices);

        //获取明细表
        List<OrderDetails> detailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(order.getId()).build());
        List<OrderDetailsViewDto> detailsViewDtoList = OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(detailsList);

        List<SalesOrderHisAddDto> batchAddList = new ArrayList<>();
        //2. 如果没有则类型为新增，如果存在则类型为修改，并组装数据
        for (OrderColorPriceViewDto priceViewDto : colorPriceViewDtoList) {
            SalesOrderHisAddDto tmpAdd = new SalesOrderHisAddDto();
            tmpAdd.setSalesOrderId(order.getId());
            tmpAdd.setChangeType(changeType);
            tmpAdd.setChangeDate(LocalDateTimeUtil.format(LocalDateTimeUtil.now(), "yyyy-MM-dd HH:mm:ss"));
            tmpAdd.setModelCode(model.getModelCode());
            tmpAdd.setArticeleNo(priceViewDto.getArticleNoSuitJoint());
            tmpAdd.setCountryName(order.getCountryName());
            if (order.getDeliveryTime() != null) {
                tmpAdd.setDeliveryDate(LocalDateTimeUtil.format(order.getDeliveryTime(), "yyyy-MM-dd"));
            }
            tmpAdd.setPrice(priceViewDto.getPrice());
            //获取具体的数量
            List<String> qualityStrList = new ArrayList<>();
            if (CollUtil.isNotEmpty(detailsViewDtoList)) {
                detailsViewDtoList.stream().filter(i -> i.getArticleNoSuitJoint().equals(priceViewDto.getArticleNoSuitJoint()))
                        .sorted(Comparator.comparing(OrderDetailsViewDto::getMeasures)).collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures)).forEach((measure, tmpList) -> {
                            String tmpQualityStr = measure + "-" + tmpList.stream().filter(i -> i.getNumber() != null && i.getNumber() != 0L).mapToLong(OrderDetailsViewDto::getNumber).sum();
                            qualityStrList.add(tmpQualityStr);
                        });
            }
            tmpAdd.setSizeDetail(String.join(",", qualityStrList));
            tmpAdd.setSumQuantity(Math.toIntExact(detailsViewDtoList.stream().filter(i -> i.getArticleNoSuitJoint().equals(priceViewDto.getArticleNoSuitJoint()) && i.getNumber() != null && i.getNumber() != 0).mapToLong(OrderDetailsViewDto::getNumber).sum()));
            batchAddList.add(tmpAdd);
        }
        //3. 新增记录
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.batchAdd(batchAddList);
        }
    }

    @Override
    public List<SalesOrderHisViewDto> queryList(SalesOrderHisQueryDto queryDto) {
        List<SalesOrderHis> salesOrderHis = biz.queryList(queryDto);
        List<SalesOrderHisViewDto> viewDtoList = SalesOrderHisMapper.INSTANCE.entityList2ViewDtoList(salesOrderHis);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    private void initListResult(List<SalesOrderHisViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (SalesOrderHisViewDto salesOrderHisViewDto : viewDtoList) {
                salesOrderHisViewDto.setChangeTypeName(ChangeType.getNameByCode(salesOrderHisViewDto.getChangeType()));
            }
        }
    }
}
