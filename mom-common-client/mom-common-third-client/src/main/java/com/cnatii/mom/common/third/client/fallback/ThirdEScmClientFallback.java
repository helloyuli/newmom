package com.cnatii.mom.common.third.client.fallback;

import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * ESCM系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@Component
public class ThirdEScmClientFallback implements ThirdEScmClient {


    @Override
    public List<ThirdEScmBomDto> getBomByStyleNo(ThirdEScmQueryStyleDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ThirdEScmSizeDto> getSizeInfo(ThirdEScmQueryStyleDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ThirdEScmOrderDto> getOrderInfo(ThirdEScmQueryOrderDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ThirdEScmFabricDto> getFabricInfo(ThirdEScmQueryMaterialDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ThirdEScmAccessoriesDto> getAccessoriesInfo(ThirdEScmQueryMaterialDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<ThirdEScmModelDetailSizeDto> getModelDetailSize(ThirdEScmQueryDetailSizeDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdEScmModelFabricProgressDto> getFlModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdEScmAntaModelFabricProgressDto> getAntaModelFabricProgress(ThirdEScmQueryDetailSizeDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdEscmBulkGarmentProgressDetailsDto> getBulkGarmentProgressDetails(ThirdEscmBulkGarmentProgressDetailQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdEScmModelRepeatProgressDto> getModelRepeatProgress(ThirdEScmQueryStyleRepeatDto styleRepeatDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdEScmFobDto> getOrderFob(ThirdEScmQueryOrderDto queryDto) {
        throw new RuntimeException();
    }


    /**
     * 获取大货阶段工艺审核信息
     *
     * @param queryEscm 查询参数
     * @return {@link List }<{@link ThirdEScmCraftReviewDto }>
     */
    @Override
    public List<ThirdEScmCraftReviewDto> getCraftReview(ThirdEScmCraftReviewQueryDto queryEscm) {
        return List.of();
    }

    @Override
    public List<ThirdEScmModelAccessoriesProgressDto> getModelAccessoriesProgress(ThirdEScmQueryDetailSizeDto queryDto) {
        throw new RuntimeException();
    }
}
