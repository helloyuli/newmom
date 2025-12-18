package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.product.entity.InstructCrop;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 裁剪指令单主表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Mapper
public interface InstructCropDao extends BaseMapper<InstructCrop> {

    int totalCount(@Param(Constants.WRAPPER) QueryWrapper<InstructCrop> queryWrapper);
}
