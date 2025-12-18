package com.cnatii.mom.pdm.dao;

import com.cnatii.mom.pdm.entity.WorkTeam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 班组管理表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface WorkTeamDao extends BaseMapper<WorkTeam> {
    int totoalCount();

}
