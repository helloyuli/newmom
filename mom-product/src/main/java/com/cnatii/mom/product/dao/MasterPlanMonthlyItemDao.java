package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemQueryDto;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 主计划-月度计划明细 Dao 接口
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper
public interface MasterPlanMonthlyItemDao extends BaseMapper<MasterPlanMonthlyItem> {

    List<MasterPlanMonthlyItem> queryMasterPlanMonthlyItemPage(MasterPlanMonthlyItemQueryDto monthlyItemQueryDto);
}
