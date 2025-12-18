package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.data.entity.BusinessPiece;
import com.cnatii.mom.data.vo.result.BusinessPieceResultDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 业务板块库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface BusinessPieceBiz extends IService<BusinessPiece> {

    /**
     * 新增业务板块库信息
     *
     * @param addBusinessPieceDto 新增业务板块库信息
     * @return 新增业务板块库信息
     */
    String add(DataBusinessPieceAddDto addBusinessPieceDto);


    /**
     * 批量新增业务板块库信息
     *
     * @param addBusinessPieceDtoList 批量新增业务板块库信息
     * @return 批量新增业务板块库信息
     */
    Boolean batchAdd(List<DataBusinessPieceAddDto> addBusinessPieceDtoList);


    /**
     * 更新业务板块库信息
     *
     * @param modifyBusinessPieceDto 更新业务板块库信息
     * @return 更新业务板块库信息
     */
    Boolean update(DataBusinessPieceModifyDto modifyBusinessPieceDto);


    /**
     * 删除业务板块库信息
     *
     * @param id 业务板块库Id
     * @return 删除业务板块库信息
     */
    Boolean delete(String id);


    /**
     * 根据业务板块库ID查询业务板块库信息
     *
     * @param id 业务板块库ID
     * @return 根据业务板块库ID查询业务板块库信息
     */
    BusinessPiece queryById(String id);


    /**
     * 根据条件查询业务板块库 信息
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 业务板块库 信息
     */
    BusinessPiece queryByModel(DataBusinessPieceQueryDto queryBusinessPieceDto);


    /**
     * 查询业务板块库列表（不分页）
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    List<BusinessPiece> queryList(DataBusinessPieceQueryDto queryBusinessPieceDto);


    /**
     * 分页查询业务板块库列表
     *
     * @param queryBusinessPieceDto 查询业务板块库dto
     * @return 业务板块库列表
     */
    PageInfo<DataBusinessPieceViewDto> queryBusinessPiecePage(DataBusinessPieceQueryDto queryBusinessPieceDto);

    /**
     * 根据系列主键列表查询业务板块列表
     *
     * @param seriesIdList 序列id列表
     * @return {@link List}<{@link BusinessPieceResultDto}>
     */
    List<BusinessPieceResultDto> queryBusinessPieceBySeriesIdList(List<String> seriesIdList);

}
