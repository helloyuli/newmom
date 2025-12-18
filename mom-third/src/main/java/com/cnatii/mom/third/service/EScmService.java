package com.cnatii.mom.third.service;

import com.cnatii.mom.common.third.dto.escm.*;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface EScmService {
    /**
     * *
     * 获取款式信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmBomDto> getBomByStyleNo(ThirdEScmQueryStyleDto queryDto);

    /**
     * *
     * 获取款式尺码信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmSizeDto> getSizeInfo(ThirdEScmQueryStyleDto queryDto);

    /**
     * *
     * 获取订单信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmOrderDto> getOrderInfo(ThirdEScmQueryOrderDto queryDto);

    /**
     * *
     * 获取辅料信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmAccessoriesDto> getAccessoriesInfo(ThirdEScmQueryMaterialDto queryDto);

    /**
     * *
     * 获取面信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmFabricDto> getFabricInfo(ThirdEScmQueryMaterialDto queryDto);


    /**
     * *
     * 获取模型详情的尺码信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmModelDetailSizeDto> getModelDetailSize(ThirdEScmQueryDetailSizeDto queryDto);

    /**
     * *
     * 获取模型详情的面料进度信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdEScmModelFabricProgressDto> getModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDto);

    /**
     * 获取安踏开发面料进度
     * @param queryDto
     * @return
     */
    List<ThirdEScmModelAccessoriesProgressDto> getModelAccessoriesProgress(ThirdEScmQueryDetailSizeDto queryDto);


    /**
     * 获取大货成衣进度详情
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdEscmBulkGarmentProgressDetailsDto }>
     */
    List<ThirdEscmBulkGarmentProgressDetailsDto> getBulkGarmentProgressDetails(ThirdEscmBulkGarmentProgressDetailQueryDto queryDto);


    /**
     * 获取安踏统筹进度跟踪
     * GetTCGDJD_CPML
     * @param queryDto
     * @return
     */
    List<ThirdEScmAntaModelFabricProgressDto> getAntaModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDto);

    /**
     * 获取款式复版任务
     * @param styleRepeatDto
     */
    List<ThirdEScmModelRepeatProgressDto> getModelRepeatProgress(ThirdEScmQueryStyleRepeatDto styleRepeatDto);

    /**
     *  获取订单FOB
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdEScmFobDto }>
     */
    List<ThirdEScmFobDto> getOrderFob(ThirdEScmQueryOrderDto queryDto);

    /**
     * 获取大货阶段工艺审核信息
     * @param queryEscm
     * @return
     */
    List<ThirdEScmCraftReviewDto> getCraftReview(ThirdEScmCraftReviewQueryDto queryEscm);
}
