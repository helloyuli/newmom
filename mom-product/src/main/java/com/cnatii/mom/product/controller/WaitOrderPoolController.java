package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.ProduceWaitOrderStatus;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.product.biz.WaitOrderPoolBiz;
import com.cnatii.mom.product.entity.WaitOrderPool;
import com.cnatii.mom.product.mapper.WaitOrderPoolMapper;
import com.cnatii.mom.product.service.WaitOrderPoolService;
import com.cnatii.mom.product.vo.input.WaitOrderPoolPutVo;
import com.cnatii.mom.product.vo.output.WaitOrderPoolGetVo;
import com.cnatii.mom.product.vo.output.WaitOrderPoolItemGetVo;
import com.cnatii.mom.product.vo.query.WaitOrderPoolQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 待排产订单池主表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/wait-order-pool")
@Tag(name = "待排产订单池主表")
public class WaitOrderPoolController {

    private final WaitOrderPoolBiz biz;
    private final WaitOrderPoolService service;

    @Autowired(required = false)
    public WaitOrderPoolController(WaitOrderPoolBiz biz, WaitOrderPoolService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 待排产订单池
     * @param orderPoolQueryVo
     * @return
     */
    @PostMapping("/syncWaitOrderPool")
    @Operation(summary = "同步订单池数据")
    public RestResult<Boolean> syncWaitOrderPool(@RequestBody WaitOrderPoolQueryVo orderPoolQueryVo){
        log.info("OrderController#waitOrderPool,请求参数信息为queryOrderVo:{}", JsonUtils.toJsonString(orderPoolQueryVo));

        WaitOrderPoolQueryDto poolQueryDto = WaitOrderPoolMapper.INSTANCE.queryVo2Dto(orderPoolQueryVo);

        return RestResult.success(service.syncWaitOrderPool(poolQueryDto));
    }


    /**
     * 待排产订单池
     * @param orderPoolQueryVo
     * @return
     */
    @PostMapping("/waitOrderPoolList")
    @Operation(summary = "待排产订单池列表")
    public RestResult<List<WaitOrderPoolItemGetVo>> waitOrderPoolList(@RequestBody WaitOrderPoolQueryVo orderPoolQueryVo){
        log.info("OrderController#waitOrderPool,请求参数信息为queryOrderVo:{}", JsonUtils.toJsonString(orderPoolQueryVo));

        WaitOrderPoolQueryDto poolQueryDto = WaitOrderPoolMapper.INSTANCE.queryVo2Dto(orderPoolQueryVo);

        return RestResult.success(service.waitOrderPoolList(poolQueryDto));
    }



    /**
     *  绑定订单查询可绑定的数据(待排查、计划中) (未保存列表)
     */
    @PostMapping("/queryOrderApproveBindList")
    @Operation(summary = "绑定订单查询可绑定的数据(待排查、计划中)")
    public RestResult<List<WaitOrderPoolGetVo>> queryOrderApproveBindList(@RequestBody WaitOrderPoolQueryVo orderPoolQueryVo){
        WaitOrderPoolQueryDto poolQueryDto = WaitOrderPoolMapper.INSTANCE.queryVo2Dto(orderPoolQueryVo);
        List<WaitOrderPool> waitOrderPools = service.queryOrderApproveBindList(poolQueryDto);
        if (CollUtil.isEmpty(waitOrderPools)){
            return RestResult.success(null);
        }

        List<WaitOrderPoolGetVo> poolGetVos = WaitOrderPoolMapper.INSTANCE.entityList2VoList(waitOrderPools);
        //转换名称
        poolGetVos.forEach(f -> f.setProduceStatusName(ProduceWaitOrderStatus.getNameByCode(f.getProduceStatus())));

        return RestResult.success(poolGetVos);
    }



    /**
     * 待排订单池预下单与其他订单绑定()
     * @param waitOrderPoolPutVo
     * @return
     */
    @PostMapping("/bindOrderPool")
    @Operation(summary = "待排订单池预下单与其他订单绑定")
    public RestResult<String> bindOrderPool(@RequestBody WaitOrderPoolPutVo waitOrderPoolPutVo){

        WaitOrderPoolModifyDto modifyDto = WaitOrderPoolMapper.INSTANCE.putVo2Dto(waitOrderPoolPutVo);

        Boolean bindFlg = service.bindOrderPool(modifyDto);
        return bindFlg ? RestResult.success("绑定成功") : RestResult.fail("绑定失败");
    }



    @PostMapping("/secureBindOrderPool")
    @Operation(summary = "解除绑定")
    public RestResult<String> secureBindOrderPool(@RequestBody WaitOrderPoolPutVo waitOrderPoolPutVo){

        WaitOrderPoolModifyDto modifyDto = WaitOrderPoolMapper.INSTANCE.putVo2Dto(waitOrderPoolPutVo);
        Boolean secureFlg = service.secureBindOrderPool(modifyDto);
        return secureFlg ? RestResult.success("解除成功") : RestResult.fail("解除失败");

    }


    /**
     *  绑定订单查询可绑定的数据(待排查、计划中) (未保存列表)
     */
    @PostMapping("/queryMergeOrderPoolBindList")
    @Operation(summary = "合并待排订单的数据(待排产)")
    public RestResult<List<WaitOrderPoolGetVo>> queryMergeOrderPoolBindList(@RequestBody WaitOrderPoolQueryVo orderPoolQueryVo){
        WaitOrderPoolQueryDto poolQueryDto = WaitOrderPoolMapper.INSTANCE.queryVo2Dto(orderPoolQueryVo);
        List<WaitOrderPool> list = service.queryMergeOrderPoolBindList(poolQueryDto);
        if (list == null){
            return RestResult.success(null);
        }

        List<WaitOrderPoolGetVo> getVoList = WaitOrderPoolMapper.INSTANCE.entityList2VoList(list);
        getVoList.forEach(f -> f.setProduceStatusName(ProduceWaitOrderStatus.getNameByCode(f.getProduceStatus())));

        return RestResult.success(getVoList);
    }


    @PostMapping("/mergeOrderPool")
    @Operation(summary = "合并待排订单")
    public RestResult<String> mergeOrderPool(@RequestBody WaitOrderPoolPutVo waitOrderPoolPutVo){

        WaitOrderPoolModifyDto modifyDto = WaitOrderPoolMapper.INSTANCE.putVo2Dto(waitOrderPoolPutVo);
        Boolean mergeFlg = service.mergeOrderPool(modifyDto);
        return mergeFlg ? RestResult.success("合并成功") : RestResult.fail("合并失败");

    }

    @PostMapping("/secureMergeOrderPool")
    @Operation(summary = "解除合并订单")
    public RestResult<String> secureMergeOrderPool(@RequestBody WaitOrderPoolPutVo waitOrderPoolPutVo){

        WaitOrderPoolModifyDto modifyDto = WaitOrderPoolMapper.INSTANCE.putVo2Dto(waitOrderPoolPutVo);
        Boolean secureFlg = service.secureMergeOrderPool(modifyDto);
        return secureFlg ? RestResult.success("解除成功") : RestResult.fail("解除失败");

    }



    @PostMapping("/splitMergeOrderList")
    @Operation(summary = "查询拆分合并待排订单列表")
    public RestResult<List<WaitOrderPoolGetVo>> splitMergeOrderList(@RequestBody WaitOrderPoolQueryVo poolQueryVo){

        WaitOrderPoolQueryDto waitOrderPoolQueryDto = WaitOrderPoolMapper.INSTANCE.queryVo2Dto(poolQueryVo);
        List<WaitOrderPool> waitOrderPoolList = service.splitMergeOrderList(waitOrderPoolQueryDto);
        if (CollUtil.isEmpty(waitOrderPoolList)){
            return RestResult.success(null);
        }

        return RestResult.success(WaitOrderPoolMapper.INSTANCE.entityList2VoList(waitOrderPoolList));

    }


    @PostMapping("/splitMergeOrderPool")
    @Operation(summary = "拆分合并待排订单")
    public RestResult<String> splitMergeOrderPool(@RequestBody WaitOrderPoolPutVo waitOrderPoolPutVo){

        WaitOrderPoolModifyDto modifyDto = WaitOrderPoolMapper.INSTANCE.putVo2Dto(waitOrderPoolPutVo);
        Boolean splitFlg = service.splitMergeOrderPool(modifyDto);
        return splitFlg ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");


    }




    /**
     * 待排查订单-预排产主计划
     * @return
     */
    @RepeatSubmit
    @PostMapping("/beforehandScheduling")
    @Operation(summary = "待排产订单-预排产主计划")
    public RestResult<String> beforehandScheduling(@RequestBody WaitOrderPoolPutVo waitOrderPoolPutVo){

        log.info("WaitOrderPoolController#beforehandScheduling,请求参数信息为waitOrderPoolPutVo:{}", JsonUtils.toJsonString(waitOrderPoolPutVo));


        if (CollUtil.isEmpty(waitOrderPoolPutVo.getWaitOrderPoolItemIdList())){
            throw new ServiceException("预排产未选择数据");
        }

        List<String> waitOrderPoolItemIdList = waitOrderPoolPutVo.getWaitOrderPoolItemIdList();
        Boolean  beforehandSchedulingFlg = service.beforehandScheduling(waitOrderPoolItemIdList);
        return beforehandSchedulingFlg ? RestResult.success("排产成功") : RestResult.fail("排产失败");

    }

    @PostMapping("/importUpdate")
    @Operation(summary = "主计划导入修改SAH")
    public RestResult<String> importUpdate(@RequestParam("file") MultipartFile file){
        Boolean importFlg = service.importUpdate(file);
        return importFlg ? RestResult.success("导入成功") : RestResult.fail("导入失败");

    }

}
