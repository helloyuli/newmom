package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.product.entity.Order;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 销售订单表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper
public interface OrderDao extends BaseMapper<Order> {


    Long countModels(OrderQueryDto queryDto);

    Long countOrders(OrderQueryDto queryDto);

    Long countSkus(OrderQueryDto queryDto);
}
