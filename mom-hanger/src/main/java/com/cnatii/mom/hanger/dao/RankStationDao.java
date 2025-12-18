package com.cnatii.mom.hanger.dao;

import com.cnatii.mom.hanger.entity.RankStation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 人机排位站位表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Mapper
public interface RankStationDao extends BaseMapper<RankStation> {

    RankStation joinQuery(@Param("rankId") String rankId, @Param("articleNo") String articleNo, @Param("stationId") String stationId);
}
