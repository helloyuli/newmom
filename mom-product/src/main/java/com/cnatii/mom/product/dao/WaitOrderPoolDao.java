package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolViewDto;
import com.cnatii.mom.product.entity.WaitOrderPool;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 待排产订单池主表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Mapper
public interface WaitOrderPoolDao extends BaseMapper<WaitOrderPool> {

    List<WaitOrderPoolViewDto> selectOrderApproveBind(QueryWrapper<WaitOrderPool> queryOrderApproveBindWrapper);
}
