package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedNumAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedNumModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumAlreadyViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropBedNumBiz extends IService<MarkerPropBedNum> {

    /**
     * 新增唛架配比床次尺码数量表信息
     *
     * @param addMarkerPropBedNumDto 新增唛架配比床次尺码数量表信息
     * @return 新增唛架配比床次尺码数量表信息
     */
    Boolean add(MarkerPropBedNumAddDto addMarkerPropBedNumDto);


    /**
     * 批量新增唛架配比床次尺码数量表信息
     *
     * @param addMarkerPropBedNumDtoList 批量新增唛架配比床次尺码数量表信息
     * @return 批量新增唛架配比床次尺码数量表信息
     */
    Boolean batchAdd(List<MarkerPropBedNumAddDto> addMarkerPropBedNumDtoList);


    /**
     * 更新唛架配比床次尺码数量表信息
     *
     * @param modifyMarkerPropBedNumDto 更新唛架配比床次尺码数量表信息
     * @return 更新唛架配比床次尺码数量表信息
     */
    Boolean update(MarkerPropBedNumModifyDto modifyMarkerPropBedNumDto);


    /**
     * 删除唛架配比床次尺码数量表信息
     *
     * @param id 唛架配比床次尺码数量表Id
     * @return 删除唛架配比床次尺码数量表信息
     */
    Boolean delete(String id);


    /**
     * 根据唛架配比床次尺码数量表ID查询唛架配比床次尺码数量表信息
     *
     * @param id 唛架配比床次尺码数量表ID
     * @return 根据唛架配比床次尺码数量表ID查询唛架配比床次尺码数量表信息
     */
    MarkerPropBedNum queryById(String id);


    /**
     * 根据条件查询唛架配比床次尺码数量表 信息
     *
     * @param queryMarkerPropBedNumDto 查询唛架配比床次尺码数量表dto
     * @return 唛架配比床次尺码数量表 信息
     */
    MarkerPropBedNum queryByModel(MarkerPropBedNumQueryDto queryMarkerPropBedNumDto);


    /**
     * 查询唛架配比床次尺码数量表列表（不分页）
     *
     * @param queryMarkerPropBedNumDto 查询唛架配比床次尺码数量表dto
     * @return 唛架配比床次尺码数量表列表
     */
    List<MarkerPropBedNum> queryList(MarkerPropBedNumQueryDto queryMarkerPropBedNumDto);


    /**
     * 分页查询唛架配比床次尺码数量表列表
     *
     * @param queryMarkerPropBedNumDto 查询唛架配比床次尺码数量表dto
     * @return 唛架配比床次尺码数量表列表
     */
    PageInfo<MarkerPropBedNumViewDto> queryMarkerPropBedNumPage(MarkerPropBedNumQueryDto queryMarkerPropBedNumDto);


    List<MarkerPropBedNumViewDto> selectBedNum(String productInstructCropId,String batchId, String oldArticleNo, String partCode,String selectPartCode);

    /**
     * 查询麦架配比已排数量
     * @param styleId
     * @return
     */
    List<MarkerPropBedNumAlreadyViewDto> selectAlreadyMeasureAmount(String styleId);


    List<MarkerPropBedNumAlreadyViewDto> selectAlreadyMeasureAmountByInstructCropId(String productInstructCropId);


}
