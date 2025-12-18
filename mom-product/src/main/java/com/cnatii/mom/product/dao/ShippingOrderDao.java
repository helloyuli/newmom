package com.cnatii.mom.product.dao;

import com.cnatii.mom.product.entity.ShippingOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 发货单主表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Mapper
public interface ShippingOrderDao extends BaseMapper<ShippingOrder> {

}
