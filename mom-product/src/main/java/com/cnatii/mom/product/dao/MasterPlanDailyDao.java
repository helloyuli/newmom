package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.dto.query.MasterPlanDailyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyGanttViewDto;
import com.cnatii.mom.product.entity.MasterPlanDaily;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 主计划-日计划 Dao 接口
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper
public interface MasterPlanDailyDao extends BaseMapper<MasterPlanDaily> {

    List<MasterPlanDailyGanttViewDto> queryMasterPlanGanttDailyPage(MasterPlanDailyQueryDto queryMasterPlanDailyDto);
}
