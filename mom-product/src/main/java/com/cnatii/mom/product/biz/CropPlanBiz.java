package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.CropPlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪计划主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
public interface CropPlanBiz extends IService<CropPlan> {

    /**
     * 新增裁剪计划主表信息
     *
     * @param addCropPlanDto 新增裁剪计划主表信息
     * @return 新增裁剪计划主表信息
     */
    String add(ProductCropPlanAddDto addCropPlanDto);


    /**
     * 批量新增裁剪计划主表信息
     *
     * @param addCropPlanDtoList 批量新增裁剪计划主表信息
     * @return 批量新增裁剪计划主表信息
     */
    Boolean batchAdd(List<ProductCropPlanAddDto> addCropPlanDtoList);


    /**
     * 更新裁剪计划主表信息
     *
     * @param modifyCropPlanDto 更新裁剪计划主表信息
     * @return 更新裁剪计划主表信息
     */
    Boolean update(ProductCropPlanModifyDto modifyCropPlanDto);


    /**
     * 删除裁剪计划主表信息
     *
     * @param id 裁剪计划主表Id
     * @return 删除裁剪计划主表信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪计划主表ID查询裁剪计划主表信息
     *
     * @param id 裁剪计划主表ID
     * @return 根据裁剪计划主表ID查询裁剪计划主表信息
     */
    CropPlan queryById(String id);


    /**
     * 根据条件查询裁剪计划主表 信息
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表 信息
     */
    CropPlan queryByModel(ProductCropPlanQueryDto queryCropPlanDto);


    /**
     * 查询裁剪计划主表列表（不分页）
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表列表
     */
    List<CropPlan> queryList(ProductCropPlanQueryDto queryCropPlanDto);


    /**
     * 分页查询裁剪计划主表列表
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表列表
     */
    PageInfo<ProductCropPlanViewDto> queryCropPlanPage(ProductCropPlanQueryDto queryCropPlanDto);

}
