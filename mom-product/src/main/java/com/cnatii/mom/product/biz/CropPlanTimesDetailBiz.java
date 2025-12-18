package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.CropPlanTimesDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanTimesDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
public interface CropPlanTimesDetailBiz extends IService<CropPlanTimesDetail> {

        /**
         * 新增裁剪计划裁次详情表信息
         *
         * @param addCropPlanTimesDetailDto 新增裁剪计划裁次详情表信息
         * @return 新增裁剪计划裁次详情表信息
         */
        Boolean add(ProductCropPlanTimesDetailAddDto addCropPlanTimesDetailDto);


        /**
         * 批量新增裁剪计划裁次详情表信息
         *
         * @param addCropPlanTimesDetailDtoList 批量新增裁剪计划裁次详情表信息
         * @return 批量新增裁剪计划裁次详情表信息
         */
        Boolean batchAdd(List<ProductCropPlanTimesDetailAddDto> addCropPlanTimesDetailDtoList);


        /**
         * 更新裁剪计划裁次详情表信息
         *
         * @param modifyCropPlanTimesDetailDto 更新裁剪计划裁次详情表信息
         * @return 更新裁剪计划裁次详情表信息
         */
        Boolean update(ProductCropPlanTimesDetailModifyDto modifyCropPlanTimesDetailDto);


        /**
         * 删除裁剪计划裁次详情表信息
         *
         * @param id 裁剪计划裁次详情表Id
         * @return 删除裁剪计划裁次详情表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪计划裁次详情表ID查询裁剪计划裁次详情表信息
         *
         * @param id 裁剪计划裁次详情表ID
         * @return 根据裁剪计划裁次详情表ID查询裁剪计划裁次详情表信息
         */
    CropPlanTimesDetail queryById(String id);


        /**
         * 根据条件查询裁剪计划裁次详情表 信息
         *
         * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
         * @return 裁剪计划裁次详情表 信息
         */
    CropPlanTimesDetail queryByModel(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto);


        /**
         * 查询裁剪计划裁次详情表列表（不分页）
         *
         * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
         * @return 裁剪计划裁次详情表列表
         */
        List<CropPlanTimesDetail> queryList(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto);


        /**
         * 分页查询裁剪计划裁次详情表列表
         *
         * @param queryCropPlanTimesDetailDto 查询裁剪计划裁次详情表dto
         * @return 裁剪计划裁次详情表列表
         */
        PageInfo<ProductCropPlanTimesDetailViewDto> queryCropPlanTimesDetailPage(ProductCropPlanTimesDetailQueryDto queryCropPlanTimesDetailDto);

        }
