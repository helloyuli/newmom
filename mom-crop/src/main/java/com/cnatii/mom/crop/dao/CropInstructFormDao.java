package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 裁剪任务单  Dao 接口 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 Dao 接口 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Mapper
public interface CropInstructFormDao extends BaseMapper<CropInstructForm> {

    List<InstructFormRelationViewDto> queryBedNumGroup(InstructFormRelationQueryDto queryDto);

    List<InstructFormRelationViewDto> queryBedNumGroupNew(InstructFormRelationQueryDto queryDto);
}
