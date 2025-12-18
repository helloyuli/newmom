package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 唛架床次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropBedBiz extends IService<MarkerPropBed> {

        /**
         * 新增唛架床次表信息
         *
         * @param addMarkerPropBedDto 新增唛架床次表信息
         * @return 新增唛架床次表信息
         */
        String add(MarkerPropBedAddDto addMarkerPropBedDto);


    /**
     * 批量新增唛架床次表信息
     *
     * @param addMarkerPropBedDtoList 批量新增唛架床次表信息
     * @return 批量新增唛架床次表信息
     */
    Boolean batchAdd(List<MarkerPropBedAddDto> addMarkerPropBedDtoList);


    /**
     * 更新唛架床次表信息
     *
     * @param modifyMarkerPropBedDto 更新唛架床次表信息
     * @return 更新唛架床次表信息
     */
    Boolean update(MarkerPropBedModifyDto modifyMarkerPropBedDto);


    /**
     * 删除唛架床次表信息
     *
     * @param id 唛架床次表Id
     * @return 删除唛架床次表信息
     */
    Boolean delete(String id);


    /**
     * 根据唛架床次表ID查询唛架床次表信息
     *
     * @param id 唛架床次表ID
     * @return 根据唛架床次表ID查询唛架床次表信息
     */
    MarkerPropBed queryById(String id);


    /**
     * 根据条件查询唛架床次表 信息
     *
     * @param queryMarkerPropBedDto 查询唛架床次表dto
     * @return 唛架床次表 信息
     */
    MarkerPropBed queryByModel(MarkerPropBedQueryDto queryMarkerPropBedDto);


    /**
     * 查询唛架床次表列表（不分页）
     *
     * @param queryMarkerPropBedDto 查询唛架床次表dto
     * @return 唛架床次表列表
     */
    List<MarkerPropBed> queryList(MarkerPropBedQueryDto queryMarkerPropBedDto);


    /**
     * 批量查询唛架床次表列表（不分页）
     *
     * @param markerPropBedQueryDtoList 查询唛架床次表dto
     * @return 唛架床次表列表
     */
    List<MarkerPropBed> queryBatchList(List<MarkerPropBedQueryDto> markerPropBedQueryDtoList);

    /**
     * 分页查询唛架床次表列表
     *
     * @param queryMarkerPropBedDto 查询唛架床次表dto
     * @return 唛架床次表列表
     */
    PageInfo<MarkerPropBedViewDto> queryMarkerPropBedPage(MarkerPropBedQueryDto queryMarkerPropBedDto);

    List<MarkerPropBedViewDto> selectBed(String productInstructCropId,String batchId, String oldArticleNo, String partCode,String selectPartCode);


    /**
     * 查询总数
     *
     * @param queryDto 查询参数
     * @return 总数
     */
    long totalCount(MarkerPropBedQueryDto queryDto);

    /**
     * 获取对应条件所有的床次
     * @param queryDto
     * @return
     */
    List<Integer> allBedCode(MarkerPropBedQueryDto queryDto);

    /**
     * 获取所有MarkerPropBed
     * @param propBedQueryDto
     * @return
     */
    List<MarkerPropBed> getAllMarkerPropBed(MarkerPropBedQueryDto propBedQueryDto);

}
