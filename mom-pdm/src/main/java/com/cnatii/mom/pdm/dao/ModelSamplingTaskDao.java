package com.cnatii.mom.pdm.dao;

import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 款式打样任务表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface ModelSamplingTaskDao extends BaseMapper<ModelSamplingTask> {

    int totoalCount(ModelSamplingTaskQueryDto queryModelSamplingTaskDto);

    List<ModelSamplingTaskViewDto> queryProcessCompleteTaskList(ModelSamplingTaskQueryDto samplingTaskQueryDto);

    List<ModelSamplingTaskViewDto> queryProgressTracking(ModelSamplingTaskQueryDto samplingTaskQueryDto);
}
