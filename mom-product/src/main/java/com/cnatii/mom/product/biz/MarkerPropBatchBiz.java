package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MarkerPropBatchAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBatchModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBatchQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBatchViewDto;
import com.cnatii.mom.product.entity.MarkerPropBatch;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 唛架配比批次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
public interface MarkerPropBatchBiz extends IService<MarkerPropBatch> {

    /**
     * 新增唛架配比批次表信息
     *
     * @param addMarkerPropBatchDto 新增唛架配比批次表信息
     * @return 新增唛架配比批次表信息
     */
    Boolean add(MarkerPropBatchAddDto addMarkerPropBatchDto);


    /**
     * 批量新增唛架配比批次表信息
     *
     * @param addMarkerPropBatchDtoList 批量新增唛架配比批次表信息
     * @return 批量新增唛架配比批次表信息
     */
    Boolean batchAdd(List<MarkerPropBatchAddDto> addMarkerPropBatchDtoList);


    /**
     * 更新唛架配比批次表信息
     *
     * @param modifyMarkerPropBatchDto 更新唛架配比批次表信息
     * @return 更新唛架配比批次表信息
     */
    Boolean update(MarkerPropBatchModifyDto modifyMarkerPropBatchDto);


    /**
     * 删除唛架配比批次表信息
     *
     * @param id 唛架配比批次表Id
     * @return 删除唛架配比批次表信息
     */
    Boolean delete(String id);


    /**
     * 根据唛架配比批次表ID查询唛架配比批次表信息
     *
     * @param id 唛架配比批次表ID
     * @return 根据唛架配比批次表ID查询唛架配比批次表信息
     */
    MarkerPropBatch queryById(String id);


    /**
     * 根据条件查询唛架配比批次表 信息
     *
     * @param queryMarkerPropBatchDto 查询唛架配比批次表dto
     * @return 唛架配比批次表 信息
     */
    MarkerPropBatch queryByModel(MarkerPropBatchQueryDto queryMarkerPropBatchDto);


    /**
     * 查询唛架配比批次表列表（不分页）
     *
     * @param queryMarkerPropBatchDto 查询唛架配比批次表dto
     * @return 唛架配比批次表列表
     */
    List<MarkerPropBatch> queryList(MarkerPropBatchQueryDto queryMarkerPropBatchDto);


    /**
     * 分页查询唛架配比批次表列表
     *
     * @param queryMarkerPropBatchDto 查询唛架配比批次表dto
     * @return 唛架配比批次表列表
     */
    PageInfo<MarkerPropBatchViewDto> queryMarkerPropBatchPage(MarkerPropBatchQueryDto queryMarkerPropBatchDto);

}
