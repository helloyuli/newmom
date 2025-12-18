package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataSeriesBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesBusinessPieceViewDto;
import com.cnatii.mom.data.entity.SeriesBusinessPiece;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 系列业务板块关联表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface SeriesBusinessPieceBiz extends IService<SeriesBusinessPiece> {

    /**
     * 新增系列业务板块关联表信息
     *
     * @param addSeriesBusinessPieceDto 新增系列业务板块关联表信息
     * @return 新增系列业务板块关联表信息
     */
    Boolean add(DataSeriesBusinessPieceAddDto addSeriesBusinessPieceDto);


    /**
     * 批量新增系列业务板块关联表信息
     *
     * @param addSeriesBusinessPieceDtoList 批量新增系列业务板块关联表信息
     * @return 批量新增系列业务板块关联表信息
     */
    Boolean batchAdd(List<DataSeriesBusinessPieceAddDto> addSeriesBusinessPieceDtoList);


    /**
     * 更新系列业务板块关联表信息
     *
     * @param modifySeriesBusinessPieceDto 更新系列业务板块关联表信息
     * @return 更新系列业务板块关联表信息
     */
    Boolean update(DataSeriesBusinessPieceModifyDto modifySeriesBusinessPieceDto);


    /**
     * 删除系列业务板块关联表信息
     *
     * @param id 系列业务板块关联表Id
     * @return 删除系列业务板块关联表信息
     */
    Boolean delete(String id);


    /**
     * 根据系列业务板块关联表ID查询系列业务板块关联表信息
     *
     * @param id 系列业务板块关联表ID
     * @return 根据系列业务板块关联表ID查询系列业务板块关联表信息
     */
    SeriesBusinessPiece queryById(String id);


    /**
     * 根据条件查询系列业务板块关联表 信息
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 系列业务板块关联表 信息
     */
    SeriesBusinessPiece queryByModel(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto);


    /**
     * 查询系列业务板块关联表列表（不分页）
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 系列业务板块关联表列表
     */
    List<SeriesBusinessPiece> queryList(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto);


    /**
     * 分页查询系列业务板块关联表列表
     *
     * @param querySeriesBusinessPieceDto 查询系列业务板块关联表dto
     * @return 系列业务板块关联表列表
     */
    PageInfo<DataSeriesBusinessPieceViewDto> querySeriesBusinessPiecePage(DataSeriesBusinessPieceQueryDto querySeriesBusinessPieceDto);

}
