package com.cnatii.mom.product.dao;

import com.cnatii.mom.product.entity.OrderProductionLink;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 销售订单关联生产订单表 Dao 接口
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@Mapper
public interface OrderProductionLinkDao extends BaseMapper<OrderProductionLink> {

}
