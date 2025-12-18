package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.Series;
import com.cnatii.mom.data.vo.result.SeriesResultDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 系列表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper
public interface SeriesDao extends BaseMapper<Series> {

    /**
     * 通过主题主键查询系列列表
     *
     * @param topicIdList 主题id列表
     * @return {@link List}<{@link SeriesResultDto}>
     */
    List<SeriesResultDto> querySeriesByTopicIdList(@Param("topicIdList") List<String> topicIdList);

}
