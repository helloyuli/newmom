package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.ClothingTypeAddDto;
import com.cnatii.mom.common.data.dto.modify.ClothingTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import com.cnatii.mom.data.entity.ClothingType;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 针布类别 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
public interface ClothingTypeBiz extends IService<ClothingType> {

    /**
     * 新增针布类别信息
     *
     * @param addClothingTypeDto 新增针布类别信息
     * @return 新增针布类别信息
     */
    Boolean add(ClothingTypeAddDto addClothingTypeDto);


    /**
     * 批量新增针布类别信息
     *
     * @param addClothingTypeDtoList 批量新增针布类别信息
     * @return 批量新增针布类别信息
     */
    Boolean batchAdd(List<ClothingTypeAddDto> addClothingTypeDtoList);


    /**
     * 更新针布类别信息
     *
     * @param modifyClothingTypeDto 更新针布类别信息
     * @return 更新针布类别信息
     */
    Boolean update(ClothingTypeModifyDto modifyClothingTypeDto);


    /**
     * 删除针布类别信息
     *
     * @param id 针布类别Id
     * @return 删除针布类别信息
     */
    Boolean delete(String id);


    /**
     * 根据针布类别ID查询针布类别信息
     *
     * @param id 针布类别ID
     * @return 根据针布类别ID查询针布类别信息
     */
    ClothingType queryById(String id);


    /**
     * 根据条件查询针布类别 信息
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 针布类别 信息
     */
    ClothingType queryByModel(ClothingTypeQueryDto queryClothingTypeDto);


    /**
     * 查询针布类别列表（不分页）
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 针布类别列表
     */
    List<ClothingType> queryList(ClothingTypeQueryDto queryClothingTypeDto);


    /**
     * 分页查询针布类别列表
     *
     * @param queryClothingTypeDto 查询针布类别dto
     * @return 针布类别列表
     */
    PageInfo<ClothingTypeViewDto> queryClothingTypePage(ClothingTypeQueryDto queryClothingTypeDto);

}
