package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 裁剪任务主表(布种) Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Mapper
public interface InstructFormMarkerPropDao extends BaseMapper<InstructFormMarkerProp> {

    /**
     * 查询统计数量
     *
     * @param queryWrapper 查询条件
     * @return 查询结果
     */
    int totalCountCustomize(@Param(Constants.WRAPPER) QueryWrapper<InstructFormMarkerProp> queryWrapper);
}
