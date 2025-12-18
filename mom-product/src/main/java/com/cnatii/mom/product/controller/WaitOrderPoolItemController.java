package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.product.biz.WaitOrderPoolItemBiz;
import com.cnatii.mom.common.product.dto.add.WaitOrderPoolItemAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolItemModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.cnatii.mom.product.entity.WaitOrderPoolItem;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.WaitOrderPoolItemMapper;
import com.cnatii.mom.product.mapper.WaitOrderPoolMapper;
import com.cnatii.mom.product.service.WaitOrderPoolItemService;
import com.cnatii.mom.product.vo.input.WaitOrderPoolItemPostVo;
import com.cnatii.mom.product.vo.input.WaitOrderPoolItemPutVo;
import com.cnatii.mom.product.vo.input.WaitOrderPoolPutVo;
import com.cnatii.mom.product.vo.output.WaitOrderPoolItemGetVo;
import com.cnatii.mom.product.vo.query.WaitOrderPoolItemQueryVo;
import com.cnatii.mom.product.vo.query.WaitOrderPoolQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 待排产订单池订单明细表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/wait-order-pool-item")
@Tag(name = "待排产订单池订单明细表")
public class WaitOrderPoolItemController {

    private final WaitOrderPoolItemBiz biz;
    private final WaitOrderPoolItemService service;

    @Autowired(required = false)
    public WaitOrderPoolItemController(WaitOrderPoolItemBiz biz, WaitOrderPoolItemService service) {
        this.biz = biz;
        this.service = service;
    }




    /**
     * 更新待排产订单池订单明细表
     *
     * @param putWaitOrderPoolItemVo 更新待排产订单池订单明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新待排产订单池订单明细表")
    public RestResult<String> update(@RequestBody @Valid WaitOrderPoolItemPutVo putWaitOrderPoolItemVo) {

        // 1、更新处理
        WaitOrderPoolItemModifyDto modifyDto = WaitOrderPoolItemMapper.INSTANCE.putVo2Dto(putWaitOrderPoolItemVo);

        Boolean updateFlg = service.updateItem(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PutMapping("/updateSah")
    @Operation(summary = "更新待排产订单SAH")
    public RestResult<String> updateSah(@RequestBody @Valid WaitOrderPoolItemPutVo putWaitOrderPoolItemVo) {

        // 1、更新处理
        WaitOrderPoolItemModifyDto modifyDto = WaitOrderPoolItemMapper.INSTANCE.putVo2Dto(putWaitOrderPoolItemVo);

        Boolean updateFlg = service.updateSah(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/querySplitDeliveryTimeList")
    @Operation(summary = "查询拆分合并订单的交期列表")
    public RestResult<List<WaitOrderPoolItemGetVo>> querySplitDeliveryTimeList(@RequestBody WaitOrderPoolItemQueryVo queryVo){

        WaitOrderPoolItemQueryDto itemQueryDto = WaitOrderPoolItemMapper.INSTANCE.queryVo2Dto(queryVo);
        List<WaitOrderPoolItemViewDto> poolItemViewDtos = service.querySplitDeliveryTimeList(itemQueryDto);
        List<WaitOrderPoolItemGetVo>  voList = WaitOrderPoolItemMapper.INSTANCE.viewDtoList2Vo(poolItemViewDtos);

        return RestResult.success(voList);

    }

    @PostMapping("/splitDeliveryTime")
    @Operation(summary = "拆分合并订单的交期")
    public RestResult<String> splitDeliveryTime(@RequestBody List<WaitOrderPoolItemPutVo> itemPutVoList){

        List<WaitOrderPoolItemModifyDto> modifyDtoList = WaitOrderPoolItemMapper.INSTANCE.putVoList2DtoList(itemPutVoList);

        Boolean flg = service.splitDeliveryTime(modifyDtoList);

        return RestResult.success("");

    }

}
