package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.cnatii.mom.product.entity.ProductionOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 生产订单表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Mapper
public interface ProductionOrderDao extends BaseMapper<ProductionOrder> {

    /**
     * 查询生产订单页面
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ProductionOrderViewDto }>
     */
    List<ProductionOrder> queryProductionOrderList(@Param("ew") Wrapper<ProductionOrder> queryWrapper);

}
