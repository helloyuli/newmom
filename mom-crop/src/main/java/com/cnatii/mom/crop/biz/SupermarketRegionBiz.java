package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketRegionAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketRegionModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketRegionQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketRegionViewDto;
import com.cnatii.mom.crop.entity.SupermarketRegion;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片超市区域 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
public interface SupermarketRegionBiz extends IService<SupermarketRegion> {

    /**
     * 新增裁片超市区域信息
     *
     * @param addCropSupermarketRegionDto 新增裁片超市区域信息
     * @return 新增裁片超市区域信息
     */
    Boolean add(CropSupermarketRegionAddDto addCropSupermarketRegionDto);


    /**
     * 批量新增裁片超市区域信息
     *
     * @param addCropSupermarketRegionDtoList 批量新增裁片超市区域信息
     * @return 批量新增裁片超市区域信息
     */
    Boolean batchAdd(List<CropSupermarketRegionAddDto> addCropSupermarketRegionDtoList);


    /**
     * 更新裁片超市区域信息
     *
     * @param modifyCropSupermarketRegionDto 更新裁片超市区域信息
     * @return 更新裁片超市区域信息
     */
    Boolean update(CropSupermarketRegionModifyDto modifyCropSupermarketRegionDto);


    /**
     * 删除裁片超市区域信息
     *
     * @param id 裁片超市区域Id
     * @return 删除裁片超市区域信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片超市区域ID查询裁片超市区域信息
     *
     * @param id 裁片超市区域ID
     * @return 根据裁片超市区域ID查询裁片超市区域信息
     */
    SupermarketRegion queryById(String id);


    /**
     * 根据条件查询裁片超市区域 信息
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 裁片超市区域 信息
     */
    SupermarketRegion queryByModel(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto);


    /**
     * 查询裁片超市区域列表（不分页）
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 裁片超市区域列表
     */
    List<SupermarketRegion> queryList(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto);


    /**
     * 分页查询裁片超市区域列表
     *
     * @param queryCropSupermarketRegionDto 查询裁片超市区域dto
     * @return 裁片超市区域列表
     */
    PageInfo<CropSupermarketRegionViewDto> queryCropSupermarketRegionPage(CropSupermarketRegionQueryDto queryCropSupermarketRegionDto);

}
