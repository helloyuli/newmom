package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.escm.*;
import com.cnatii.mom.third.service.EScmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * EScm调度器
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/escm")
public class EScmRemote {
    private final EScmService eScmService;

    @Autowired
    public EScmRemote(EScmService eScmService) {
        this.eScmService = eScmService;
    }

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getBomByStyleNo")
    public List<ThirdEScmBomDto> getBomByStyleNo(@RequestBody ThirdEScmQueryStyleDto queryDto) {
        return eScmService.getBomByStyleNo(queryDto);
    }

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getSizeInfo")
    public List<ThirdEScmSizeDto> getSizeInfo(@RequestBody ThirdEScmQueryStyleDto queryDto) {
        return eScmService.getSizeInfo(queryDto);
    }

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getOrderInfo")
    public List<ThirdEScmOrderDto> getOrderInfo(@RequestBody ThirdEScmQueryOrderDto queryDto) {
        return eScmService.getOrderInfo(queryDto);
    }

    /**
     * 获取面料信息
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getFabricInfo")
    public List<ThirdEScmFabricDto> getFabricInfo(@RequestBody ThirdEScmQueryMaterialDto queryDto) {
        return eScmService.getFabricInfo(queryDto);
    }

    /**
     * 获取辅料信息
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getAccessoriesInfo")
    public List<ThirdEScmAccessoriesDto> getAccessoriesInfo(@RequestBody ThirdEScmQueryMaterialDto queryDto) {
        return eScmService.getAccessoriesInfo(queryDto);
    }



    /**
     * 获取样衣管理数量
     * GetYYGLQD_CPYY
     * @param queryDto
     * @return
     */
    @PostMapping("/getModelDetailSize")
    List<ThirdEScmModelDetailSizeDto> getModelDetailSize(@RequestBody ThirdEScmQueryDetailSizeDto queryDto){
        return eScmService.getModelDetailSize(queryDto);
    }


    /**
     * 获取斐乐开发面料进度
     * GetKFJD_CPML
     * @param queryDto
     * @return
     */
    @PostMapping("/getFlModelFabricProgress")
    List<ThirdEScmModelFabricProgressDto> getFlModelFabricProgress(@RequestBody ThirdEScmQueryDetailSizeDto queryDto){
        return eScmService.getModelFabricProgress(queryDto);
    }


    /**
     * 获取安踏统筹进度跟踪
     * GetTCGDJD_CPML
     * @param queryDto
     * @return
     */
    @PostMapping("/getAntaModelFabricProgress")
    List<ThirdEScmAntaModelFabricProgressDto> getAntaModelFabricProgress(@RequestBody ThirdEScmQueryDetailSizeDto queryDto){
        return eScmService.getAntaModelFabricProgress(queryDto);
    }

    /**
     * 获取安踏开发辅料进度
     * GetKFJD_CPFL
     * @param queryDto
     * @return
     */
    @PostMapping("/getModelAccessoriesProgress")
    List<ThirdEScmModelAccessoriesProgressDto> getModelAccessoriesProgress(@RequestBody ThirdEScmQueryDetailSizeDto queryDto){
        return eScmService.getModelAccessoriesProgress(queryDto);
    }





    /**
     * 获取大货成衣进度详情
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdEscmBulkGarmentProgressDetailsDto }>
     */
    @PostMapping("/getBulkGarmentProgressDetails")
    List<ThirdEscmBulkGarmentProgressDetailsDto> getBulkGarmentProgressDetails(@RequestBody ThirdEscmBulkGarmentProgressDetailQueryDto queryDto){
        return eScmService.getBulkGarmentProgressDetails(queryDto);
    }


    /**
     * 获取款式复版任务
     * @param styleRepeatDto
     */
    @PostMapping("/getModelRepeatProgress")
    List<ThirdEScmModelRepeatProgressDto> getModelRepeatProgress(@RequestBody ThirdEScmQueryStyleRepeatDto styleRepeatDto){
        return eScmService.getModelRepeatProgress(styleRepeatDto);
    }


    /**
     *  获取FOB信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdEScmFobDto }>
     */
    @PostMapping("/getOrderFob")
    List<ThirdEScmFobDto> getOrderFob(@RequestBody ThirdEScmQueryOrderDto queryDto){
        return eScmService.getOrderFob(queryDto);
    }


    /**
     * 获取大货阶段工艺审核
     *
     * @param queryEscm
     * @return
     */
    @PostMapping("/getCraftReview")
    List<ThirdEScmCraftReviewDto> getCraftReview(@RequestBody ThirdEScmCraftReviewQueryDto queryEscm){
        return eScmService.getCraftReview(queryEscm);
    }
}
