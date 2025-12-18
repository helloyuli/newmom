package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketLocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketLocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketLocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketLocationViewDto;
import com.cnatii.mom.crop.entity.SupermarketLocation;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片超市库位 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
public interface SupermarketLocationBiz extends IService<SupermarketLocation> {

    /**
     * 新增裁片超市库位信息
     *
     * @param addCropSupermarketLocationDto 新增裁片超市库位信息
     * @return 新增裁片超市库位信息
     */
    Boolean add(CropSupermarketLocationAddDto addCropSupermarketLocationDto);


    /**
     * 批量新增裁片超市库位信息
     *
     * @param addCropSupermarketLocationDtoList 批量新增裁片超市库位信息
     * @return 批量新增裁片超市库位信息
     */
    Boolean batchAdd(List<CropSupermarketLocationAddDto> addCropSupermarketLocationDtoList);


    /**
     * 更新裁片超市库位信息
     *
     * @param modifyCropSupermarketLocationDto 更新裁片超市库位信息
     * @return 更新裁片超市库位信息
     */
    Boolean update(CropSupermarketLocationModifyDto modifyCropSupermarketLocationDto);


    /**
     * 删除裁片超市库位信息
     *
     * @param id 裁片超市库位Id
     * @return 删除裁片超市库位信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片超市库位ID查询裁片超市库位信息
     *
     * @param id 裁片超市库位ID
     * @return 根据裁片超市库位ID查询裁片超市库位信息
     */
    SupermarketLocation queryById(String id);


    /**
     * 根据条件查询裁片超市库位 信息
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 裁片超市库位 信息
     */
    SupermarketLocation queryByModel(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto);


    /**
     * 查询裁片超市库位列表（不分页）
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 裁片超市库位列表
     */
    List<SupermarketLocation> queryList(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto);


    /**
     * 分页查询裁片超市库位列表
     *
     * @param queryCropSupermarketLocationDto 查询裁片超市库位dto
     * @return 裁片超市库位列表
     */
    PageInfo<CropSupermarketLocationViewDto> queryCropSupermarketLocationPage(CropSupermarketLocationQueryDto queryCropSupermarketLocationDto);

}
