package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterItemQueryDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划明细 Dao 接口
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Mapper
public interface MasterPlanQuarterItemDao extends BaseMapper<MasterPlanQuarterItem> {


    List<MasterPlanQuarterItem> queryQuarterItemPage(MasterPlanQuarterItemQueryDto build);

    List<MasterPlanQuarterItem> queryLatestPlanOfflineDateByTeamIds(@Param("teamIds") List<String> teamIds);

}
