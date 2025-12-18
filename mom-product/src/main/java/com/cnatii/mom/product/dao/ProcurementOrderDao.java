package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 采购销售订单 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Mapper
public interface ProcurementOrderDao extends BaseMapper<ProcurementOrder> {

    /**
     * 查询采购销售订单列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List}<{@link ProcurementOrderViewDto}>
     */
    List<ProcurementOrderViewDto> queryOrderList(@Param(Constants.WRAPPER)Wrapper<ProcurementOrder> queryWrapper);
}
