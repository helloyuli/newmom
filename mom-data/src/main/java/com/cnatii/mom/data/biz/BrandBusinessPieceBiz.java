package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataBrandBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandBusinessPieceViewDto;
import com.cnatii.mom.data.entity.BrandBusinessPiece;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 业务板块品牌关联表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface BrandBusinessPieceBiz extends IService<BrandBusinessPiece> {

    /**
     * 新增业务板块品牌关联表信息
     *
     * @param addBrandBusinessPieceDto 新增业务板块品牌关联表信息
     * @return 新增业务板块品牌关联表信息
     */
    Boolean add(DataBrandBusinessPieceAddDto addBrandBusinessPieceDto);


    /**
     * 批量新增业务板块品牌关联表信息
     *
     * @param addBrandBusinessPieceDtoList 批量新增业务板块品牌关联表信息
     * @return 批量新增业务板块品牌关联表信息
     */
    Boolean batchAdd(List<DataBrandBusinessPieceAddDto> addBrandBusinessPieceDtoList);


    /**
     * 更新业务板块品牌关联表信息
     *
     * @param modifyBrandBusinessPieceDto 更新业务板块品牌关联表信息
     * @return 更新业务板块品牌关联表信息
     */
    Boolean update(DataBrandBusinessPieceModifyDto modifyBrandBusinessPieceDto);


    /**
     * 删除业务板块品牌关联表信息
     *
     * @param id 业务板块品牌关联表Id
     * @return 删除业务板块品牌关联表信息
     */
    Boolean delete(String id);


    /**
     * 根据业务板块品牌关联表ID查询业务板块品牌关联表信息
     *
     * @param id 业务板块品牌关联表ID
     * @return 根据业务板块品牌关联表ID查询业务板块品牌关联表信息
     */
    BrandBusinessPiece queryById(String id);


    /**
     * 根据条件查询业务板块品牌关联表 信息
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 业务板块品牌关联表 信息
     */
    BrandBusinessPiece queryByModel(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto);


    /**
     * 查询业务板块品牌关联表列表（不分页）
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 业务板块品牌关联表列表
     */
    List<BrandBusinessPiece> queryList(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto);


    /**
     * 分页查询业务板块品牌关联表列表
     *
     * @param queryBrandBusinessPieceDto 查询业务板块品牌关联表dto
     * @return 业务板块品牌关联表列表
     */
    PageInfo<DataBrandBusinessPieceViewDto> queryBrandBusinessPiecePage(DataBrandBusinessPieceQueryDto queryBrandBusinessPieceDto);

}
