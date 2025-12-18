package com.cnatii.mom.hanger.dao;

import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 看板数据维护明细 Dao 接口
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Mapper
public interface KanbanMaintainDetailDao extends BaseMapper<KanbanMaintainDetail> {

    List<KanbanMaintainDetail> queryDateMaxKanbanMaintainDetail(KanbanMaintainDetailQueryDto queryDto);

}
