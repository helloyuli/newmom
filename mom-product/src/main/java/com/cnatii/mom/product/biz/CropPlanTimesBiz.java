package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.CropPlanTimes;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
public interface CropPlanTimesBiz extends IService<CropPlanTimes> {

        /**
         * 新增裁剪计划裁次表信息
         *
         * @param addCropPlanTimesDto 新增裁剪计划裁次表信息
         * @return 新增裁剪计划裁次表信息
         */
        String add(ProductCropPlanTimesAddDto addCropPlanTimesDto);


        /**
         * 批量新增裁剪计划裁次表信息
         *
         * @param addCropPlanTimesDtoList 批量新增裁剪计划裁次表信息
         * @return 批量新增裁剪计划裁次表信息
         */
        Boolean batchAdd(List<ProductCropPlanTimesAddDto> addCropPlanTimesDtoList);


        /**
         * 更新裁剪计划裁次表信息
         *
         * @param modifyCropPlanTimesDto 更新裁剪计划裁次表信息
         * @return 更新裁剪计划裁次表信息
         */
        Boolean update(ProductCropPlanTimesModifyDto modifyCropPlanTimesDto);


        /**
         * 删除裁剪计划裁次表信息
         *
         * @param id 裁剪计划裁次表Id
         * @return 删除裁剪计划裁次表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪计划裁次表ID查询裁剪计划裁次表信息
         *
         * @param id 裁剪计划裁次表ID
         * @return 根据裁剪计划裁次表ID查询裁剪计划裁次表信息
         */
    CropPlanTimes queryById(String id);


        /**
         * 根据条件查询裁剪计划裁次表 信息
         *
         * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
         * @return 裁剪计划裁次表 信息
         */
    CropPlanTimes queryByModel(ProductCropPlanTimesQueryDto queryCropPlanTimesDto);


        /**
         * 查询裁剪计划裁次表列表（不分页）
         *
         * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
         * @return 裁剪计划裁次表列表
         */
        List<CropPlanTimes> queryList(ProductCropPlanTimesQueryDto queryCropPlanTimesDto);


        /**
         * 分页查询裁剪计划裁次表列表
         *
         * @param queryCropPlanTimesDto 查询裁剪计划裁次表dto
         * @return 裁剪计划裁次表列表
         */
        PageInfo<ProductCropPlanTimesViewDto> queryCropPlanTimesPage(ProductCropPlanTimesQueryDto queryCropPlanTimesDto);

        }
