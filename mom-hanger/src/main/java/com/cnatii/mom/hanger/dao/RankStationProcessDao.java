package com.cnatii.mom.hanger.dao;

import com.cnatii.mom.common.hanger.dto.view.RankStationProcessViewDto;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 人机排位站位工序表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Mapper
public interface RankStationProcessDao extends BaseMapper<RankStationProcess> {


    /**
     * 查询已经存在站位下的工序信息
     *
     * @param rankId 等级id
     * @return {@link List}<{@link RankStationProcessViewDto}>
     */
    List<RankStationProcessViewDto> queryExistStationProcess(@Param("rankId") String rankId);
}
