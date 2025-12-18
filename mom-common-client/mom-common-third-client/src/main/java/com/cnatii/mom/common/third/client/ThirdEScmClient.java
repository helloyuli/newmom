package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdEScmClientFallback;
import com.cnatii.mom.common.third.dto.escm.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * escm系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/escm", contextId = "ThirdEScmClient", fallback = ThirdEScmClientFallback.class)
public interface ThirdEScmClient {

    /**
     * 获取款式
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getBomByStyleNo")
    List<ThirdEScmBomDto> getBomByStyleNo(@RequestBody ThirdEScmQueryStyleDto queryDto);

    /**
     * 获取尺码
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getSizeInfo")
    List<ThirdEScmSizeDto> getSizeInfo(@RequestBody ThirdEScmQueryStyleDto queryDto);

    /**
     * 获取订单
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getOrderInfo")
    List<ThirdEScmOrderDto> getOrderInfo(@RequestBody ThirdEScmQueryOrderDto queryDto);

    /**
     * 获取面料信息
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getFabricInfo")
    List<ThirdEScmFabricDto> getFabricInfo(@RequestBody ThirdEScmQueryMaterialDto queryDto);

    /**
     * 获取辅料信息
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getAccessoriesInfo")
    List<ThirdEScmAccessoriesDto> getAccessoriesInfo(@RequestBody ThirdEScmQueryMaterialDto queryDto);



    /**
     * 获取样衣管理数量
     * GetYYGLQD_CPYY
     * @param queryDto
     * @return
     */
    @PostMapping("/getModelDetailSize")
    List<ThirdEScmModelDetailSizeDto> getModelDetailSize(@RequestBody ThirdEScmQueryDetailSizeDto queryDto);



    /**
     * 获取安踏开发辅料进度
     * GetKFJD_CPFL
     * @param queryDto
     * @return
     */
    @PostMapping("/getModelAccessoriesProgress")
    List<ThirdEScmModelAccessoriesProgressDto> getModelAccessoriesProgress(@RequestBody ThirdEScmQueryDetailSizeDto queryDto);

    /**
     * 获取斐乐开发面料进度
     * GetKFJD_CPML
     * @param queryDto
     * @return
     */
    @PostMapping("/getFlModelFabricProgress")
    List<ThirdEScmModelFabricProgressDto> getFlModelFabricProgress(@RequestBody ThirdEScmQueryDetailSizeDto queryDto);

    /**
     * 获取安踏统筹进度跟踪
     * GetTCGDJD_CPML
     * @param queryDto
     * @return
     */
    @PostMapping("/getAntaModelFabricProgress")
    List<ThirdEScmAntaModelFabricProgressDto> getAntaModelFabricProgress(@RequestBody ThirdEScmQueryDetailSizeDto queryDto);


    /**
     * 获取大货成衣进度详情
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdEscmBulkGarmentProgressDetailsDto }>
     */
    @PostMapping("/getBulkGarmentProgressDetails")
    List<ThirdEscmBulkGarmentProgressDetailsDto> getBulkGarmentProgressDetails(@RequestBody ThirdEscmBulkGarmentProgressDetailQueryDto queryDto);

    /**
     * 获取款式复版任务
     * @param styleRepeatDto
     */
    @PostMapping("/getModelRepeatProgress")
    List<ThirdEScmModelRepeatProgressDto> getModelRepeatProgress(@RequestBody ThirdEScmQueryStyleRepeatDto styleRepeatDto);


    /**
     * 获取订单对应的FOB
     *
     * @param queryDto 查询参数
     * @return
     */
    @PostMapping("/getOrderFob")
    List<ThirdEScmFobDto> getOrderFob(@RequestBody ThirdEScmQueryOrderDto queryDto);

    /**
     * 获取大货阶段工艺审核
     *
     * @param queryEscm
     * @return
     */
    @PostMapping("/getCraftReview")
    List<ThirdEScmCraftReviewDto> getCraftReview(@RequestBody ThirdEScmCraftReviewQueryDto queryEscm);
}
