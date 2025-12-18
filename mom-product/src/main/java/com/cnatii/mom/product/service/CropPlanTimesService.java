package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ProductCropPlanTimesAddDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanTimesViewDto;

import java.util.List;

/**
 * <p>
 * 裁剪计划裁次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
public interface CropPlanTimesService {


    /**
     * 通过条件查询裁剪计划裁次表列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ProductCropPlanTimesViewDto}>
     */
    List<ProductCropPlanTimesViewDto> queryList(ProductCropPlanTimesQueryDto queryDto);


    /**
     * 通过条件查询指定裁次
     *
     * @param queryDto 查询dto
     * @return {@link ProductCropPlanTimesViewDto}
     */
    ProductCropPlanTimesViewDto queryModel(ProductCropPlanTimesQueryDto queryDto);

    /**
     * 创建裁次
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createTimes(ProductCropPlanTimesAddDto addDto);


    /**
     * 新增裁剪任务，无业务处理逻辑
     *
     * @param addDto 添加dto
     * @return {@link String}
     */
    String createSimpleTimes(ProductCropPlanTimesAddDto addDto);

    /**
     * 通过工作指令单创建裁次
     *
     * @param addDto 参数
     * @return {@link Boolean}
     */
    Boolean addProp(ProductCropPlanTimesAddDto addDto);

    /**
     * 删除频次
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteTimes(String id);

    /**
     * 通过裁剪计划主键和部位删除裁次
     *
     * @param propId   道具id
     * @return {@link Boolean}
     */
    Boolean deleteIndexPartCodeTimes(String propId);

    /**
     * 批量删除频次
     *
     * @param cropPlanId id列表
     */
    void batchDeleteTimes(String cropPlanId);


    /**
     * 关联顺序号
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean connectSortNumber(ProductCropPlanTimesAddDto addDto);
}
