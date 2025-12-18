package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketCarAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketCarModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketCarQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketCarViewDto;
import com.cnatii.mom.crop.entity.SupermarketCar;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片车管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
public interface SupermarketCarBiz extends IService<SupermarketCar> {

    /**
     * 新增裁片车管理信息
     *
     * @param addCropSupermarketCarDto 新增裁片车管理信息
     * @return 新增裁片车管理信息
     */
    Boolean add(CropSupermarketCarAddDto addCropSupermarketCarDto);


    /**
     * 批量新增裁片车管理信息
     *
     * @param addCropSupermarketCarDtoList 批量新增裁片车管理信息
     * @return 批量新增裁片车管理信息
     */
    Boolean batchAdd(List<CropSupermarketCarAddDto> addCropSupermarketCarDtoList);


    /**
     * 更新裁片车管理信息
     *
     * @param modifyCropSupermarketCarDto 更新裁片车管理信息
     * @return 更新裁片车管理信息
     */
    Boolean update(CropSupermarketCarModifyDto modifyCropSupermarketCarDto);


    /**
     * 删除裁片车管理信息
     *
     * @param id 裁片车管理Id
     * @return 删除裁片车管理信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片车管理ID查询裁片车管理信息
     *
     * @param id 裁片车管理ID
     * @return 根据裁片车管理ID查询裁片车管理信息
     */
    SupermarketCar queryById(String id);


    /**
     * 根据条件查询裁片车管理 信息
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 裁片车管理 信息
     */
    SupermarketCar queryByModel(CropSupermarketCarQueryDto queryCropSupermarketCarDto);


    /**
     * 查询裁片车管理列表（不分页）
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 裁片车管理列表
     */
    List<SupermarketCar> queryList(CropSupermarketCarQueryDto queryCropSupermarketCarDto);


    /**
     * 分页查询裁片车管理列表
     *
     * @param queryCropSupermarketCarDto 查询裁片车管理dto
     * @return 裁片车管理列表
     */
    PageInfo<CropSupermarketCarViewDto> queryCropSupermarketCarPage(CropSupermarketCarQueryDto queryCropSupermarketCarDto);

}
