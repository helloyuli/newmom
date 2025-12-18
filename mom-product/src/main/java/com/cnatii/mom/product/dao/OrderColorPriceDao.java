package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.OrderColorPrice;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 销售订单颜色金额表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper
public interface OrderColorPriceDao extends BaseMapper<OrderColorPrice> {

}
