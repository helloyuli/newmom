package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.vo.result.BrandResultDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 品牌表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper
public interface BrandDao extends BaseMapper<Brand> {

    /**
     * 通过业务板块主键查询品牌信息
     *
     * @param pieceIdList 工件id
     * @return {@link List}<{@link BrandDao}>
     */
    List<BrandResultDto> queryListByBusinessPieceIdList(@Param("pieceIdList") List<String> pieceIdList);

}
