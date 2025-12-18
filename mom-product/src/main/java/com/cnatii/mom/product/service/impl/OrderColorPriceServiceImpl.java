package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.product.dto.modify.OrderColorPriceModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.product.biz.OrderBiz;
import com.cnatii.mom.product.biz.OrderColorPriceBiz;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.mapper.OrderColorPriceMapper;
import com.cnatii.mom.product.service.OrderColorPriceService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * <p>
 * 销售订单颜色金额表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class OrderColorPriceServiceImpl implements OrderColorPriceService {


    private final OrderColorPriceBiz biz;

    private final OrderBiz orderBiz;

    private final OrderDetailsBiz detailsBiz;

    @Autowired
    public OrderColorPriceServiceImpl(OrderColorPriceBiz biz, OrderBiz orderBiz, OrderDetailsBiz detailsBiz) {
        this.biz = biz;
        this.orderBiz = orderBiz;
        this.detailsBiz = detailsBiz;
    }


    /**
     * 查询订单颜色列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link OrderColorPriceViewDto}>
     */
    @Override
    public List<OrderColorPriceViewDto> queryList(OrderColorPriceQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getOrderId())) {
            return null;
        }
        List<OrderColorPrice> priceList = biz.queryList(OrderColorPriceQueryDto.builder().orderId(queryDto.getOrderId()).build());
        if (CollUtil.isEmpty(priceList)) {
            return null;
        }
        List<OrderColorPriceViewDto> viewDtoList = OrderColorPriceMapper.INSTANCE.entityList2ViewDtoList(priceList);
        initListResult(viewDtoList, queryDto.getOrderId());
        return viewDtoList;
    }

    /**
     * 分页查询订单颜色列表    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link OrderColorPriceViewDto}>
     */
    @Override
    public PageInfo<OrderColorPriceViewDto> queryPage(OrderColorPriceQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getOrderId())) {
            return null;
        }
        PageInfo<OrderColorPriceViewDto> pageInfo = biz.queryOrderColorPricePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList(), queryDto.getOrderId());
        return pageInfo;
    }

    @Override
    public void changeTaxRate(OrderColorPriceModifyDto modifyDto) {
        if (modifyDto.getTaxRate() == null) {
            throw new CheckedException("税率不能为空");
        }
        biz.update(modifyDto);
    }


    /**
     * 初始化列表查询对象
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<OrderColorPriceViewDto> viewDtoList, String orderId) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            Order order = orderBiz.queryById(orderId);

            List<OrderDetails> orderDetails = detailsBiz.queryList(OrderDetailsQueryDto.builder().orderId(orderId).build());
            Map<String, List<OrderDetails>> detailMap = null;
            if (CollUtil.isNotEmpty(orderDetails)) {
                detailMap = orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getArticleNo));
            }
            if (CollUtil.isNotEmpty(viewDtoList)) {
                if (CollUtil.isNotEmpty(detailMap)) {
                    for (OrderColorPriceViewDto orderColorPriceViewDto : viewDtoList) {
                        orderColorPriceViewDto.setStyleNum(Optional.ofNullable(orderColorPriceViewDto.getStyleNum()).filter(StrUtil::isNotBlank).orElse(orderColorPriceViewDto.getArticleNo()));
                        List<OrderDetails> tmpDetail = detailMap.get(orderColorPriceViewDto.getArticleNo());
                        if (CollUtil.isNotEmpty(tmpDetail)) {
                            orderColorPriceViewDto.setSumNumber(tmpDetail.stream()
                                    .map(OrderDetails::getNumber)
                                    .filter(Objects::nonNull)
                                    .mapToLong(Long::longValue)
                                    .sum());
                        }

                        if (order!= null){
                            orderColorPriceViewDto.setConfirmContractDate(order.getConfirmContractDate());
                            orderColorPriceViewDto.setProspectQuantity(order.getProspectQuantity());
                            orderColorPriceViewDto.setDeliveryTime(order.getDeliveryTime());
                            orderColorPriceViewDto.setMemo(order.getMemo());
                        }
                    }
                }
            }
        }
    }
}
