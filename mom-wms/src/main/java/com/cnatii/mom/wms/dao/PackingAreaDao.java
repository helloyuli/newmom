package com.cnatii.mom.wms.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.entity.PackingArea;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 成品仓装箱区表 Dao 接口
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Mapper
public interface PackingAreaDao extends BaseMapper<PackingArea> {

    List<PackingAreaViewDto> queryFinishReportPage(@Param(Constants.WRAPPER) QueryWrapper<PackingArea> areaQueryWrapper);
}
