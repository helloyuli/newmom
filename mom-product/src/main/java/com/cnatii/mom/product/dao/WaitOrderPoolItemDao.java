package com.cnatii.mom.product.dao;

import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.product.entity.WaitOrderPoolItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 待排产订单池订单明细表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Mapper
public interface WaitOrderPoolItemDao extends BaseMapper<WaitOrderPoolItem> {

    Integer sumOrderNumByModel(WaitOrderPoolItemQueryDto queryDto);
}
