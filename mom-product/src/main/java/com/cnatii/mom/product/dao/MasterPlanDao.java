package com.cnatii.mom.product.dao;

import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanItemViewDto;
import com.cnatii.mom.product.entity.MasterPlan;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.product.vo.output.MasterPlanIAllocationVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 主计划表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Mapper
public interface MasterPlanDao extends BaseMapper<MasterPlan> {

    List<MasterPlanIAllocationVo> queryAllocationData(MasterPlanQueryDto masterPlanQueryDto);
}
