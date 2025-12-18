package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 裁剪任务单分配表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
@Mapper
public interface InstructFormAllocationDao extends BaseMapper<InstructFormAllocation> {

    List<InstructFormAllocation> querySelectPage(@Param(Constants.WRAPPER) QueryWrapper<CropInstructForm> buildFormQueryWrapper);
}
