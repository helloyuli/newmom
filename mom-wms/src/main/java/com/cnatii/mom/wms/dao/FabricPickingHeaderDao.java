package com.cnatii.mom.wms.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.wms.entity.FabricPickingHeader;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 面料领料单主表 Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Mapper
public interface FabricPickingHeaderDao extends BaseMapper<FabricPickingHeader> {

}
