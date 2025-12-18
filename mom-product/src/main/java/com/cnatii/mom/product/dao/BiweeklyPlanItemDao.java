package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 双周计划明细表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Mapper
public interface BiweeklyPlanItemDao extends BaseMapper<BiweeklyPlanItem> {

}
