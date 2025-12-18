package com.cnatii.mom.pdm.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.pdm.entity.ModelDevelopOrderGroup;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQuality;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Mapper
public interface ModelSamplingTaskQualityDao extends BaseMapper<ModelSamplingTaskQuality> {

    List<ModelSamplingTaskQuality> queryQualityDefectPage(@Param(Constants.WRAPPER) QueryWrapper<ModelSamplingTaskQuality> queryWrapper);
}
