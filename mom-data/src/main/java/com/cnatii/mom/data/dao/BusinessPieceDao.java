package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.BusinessPiece;
import com.cnatii.mom.data.vo.result.BusinessPieceResultDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 业务板块库 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper
public interface BusinessPieceDao extends BaseMapper<BusinessPiece> {

    /**
     * 根据系列主键列表查询业务板块列表
     *
     * @param seriesIdList 序列id列表
     * @return {@link List}<{@link BusinessPieceResultDto}>
     */
    List<BusinessPieceResultDto> queryBusinessPieceBySeriesIdList(@Param("seriesIdList") List<String> seriesIdList);

}
