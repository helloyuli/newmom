package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.crop.entity.MatingDeliver;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 配套交接表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Mapper
public interface MatingDeliverDao extends BaseMapper<MatingDeliver> {
    int totalCount(@Param(Constants.WRAPPER) QueryWrapper<MatingDeliver> queryWrapper);

}
