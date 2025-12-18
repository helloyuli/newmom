package com.cnatii.mom.pdm.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskAllocation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式打样任务缝制分配 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface ModelSamplingTaskAllocationDao extends BaseMapper<ModelSamplingTaskAllocation> {
    List<ModelSamplingTaskAllocationViewDto> querySampleSummaryList(@Param(Constants.WRAPPER) QueryWrapper<ModelSamplingTaskAllocation> wrapper);
    List<ModelSamplingTaskAllocationViewDto> queryTaskItemList(@Param(Constants.WRAPPER) QueryWrapper<ModelSamplingTaskAllocation> wrapper);


}
