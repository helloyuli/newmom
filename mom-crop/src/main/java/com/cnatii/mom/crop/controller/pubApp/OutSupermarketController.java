package com.cnatii.mom.crop.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.crop.biz.SupermarketBiz;
import com.cnatii.mom.crop.mapper.SupermarketMapper;
import com.cnatii.mom.crop.service.SupermarketService;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * <p>
 * 裁片超市 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/supermarket")
@Tag(name = "裁片超市")
public class OutSupermarketController {

    private final SupermarketBiz biz;

    private final SupermarketService supermarketService;

    @Autowired(required = false)
    public OutSupermarketController(SupermarketBiz biz, SupermarketService supermarketService) {
        this.biz = biz;
        this.supermarketService = supermarketService;
    }

    /**
     * 查询裁片信息明细根据裁片车
     * @param queryVo
     * @return
     */
    @PostMapping("/queryPartDetailListByCar")
    @Operation(summary = "查询裁片信息明细根据裁片车")
    public RestResult<List<SupermarketMatingDeliverGetVo>> querySupermarketByCar(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto supermarketQueryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(supermarketService.querySupermarketByCar(supermarketQueryDto));
    }


    /**
     * 查询裁片信息明细根据裁片车
     * @param queryVo
     * @return
     */
    @PostMapping("/queryPartDetailListByPrint")
    @Operation(summary = "查询裁片信息明细根据菲票扫码")
    public RestResult<List<SupermarketMatingDeliverGetVo>> querySupermarketByPrint(@RequestBody SupermarketQueryVo queryVo){
        CropSupermarketQueryDto supermarketQueryDto = SupermarketMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(supermarketService.querySupermarketByPrint(supermarketQueryDto));
    }



}
