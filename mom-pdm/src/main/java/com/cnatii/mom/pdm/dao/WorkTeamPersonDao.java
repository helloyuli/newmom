package com.cnatii.mom.pdm.dao;

import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 班组人员表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface WorkTeamPersonDao extends BaseMapper<WorkTeamPerson> {
    List<WorkTeamPerson> queryCorrelationPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto);
}
