package com.cnatii.mom.wms.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.entity.FabricPicking;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 面料领料单 Dao 接口
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Mapper
public interface FabricPickingDao extends BaseMapper<FabricPicking> {

    List<FabricPickingViewDto> queryFabricPickingPageCustomized(@Param(Constants.WRAPPER) QueryWrapper<FabricPicking> queryWrapper);
}
