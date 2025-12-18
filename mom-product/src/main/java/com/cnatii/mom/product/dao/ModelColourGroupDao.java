package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.entity.ModelColourGroup;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联色域 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper
public interface ModelColourGroupDao extends BaseMapper<ModelColourGroup> {
    List<ModelColourGroupViewDto> queryModelColourGroupByModelId(ModelColourGroupQueryDto modelColourGroupQueryDto);
}
