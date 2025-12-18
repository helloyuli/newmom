package com.cnatii.mom.product.controller;

import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.biz.ProcurementOrderBiz;
import com.cnatii.mom.common.product.dto.add.ProcurementOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ProcurementOrderMapper;
import com.cnatii.mom.product.service.ProcurementOrderService;
import com.cnatii.mom.product.vo.input.ProcurementOrderPostVo;
import com.cnatii.mom.product.vo.input.ProcurementOrderPutVo;
import com.cnatii.mom.product.vo.output.OrderGetVo;
import com.cnatii.mom.product.vo.output.ProcurementOrderGetVo;
import com.cnatii.mom.product.vo.query.ProcurementOrderQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 采购销售订单 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/procurementOrder")
@Tag(name = "采购销售订单")
public class ProcurementOrderController {

    private final ProcurementOrderBiz biz;

    private final ProcurementOrderService service;
    @Autowired(required = false)
    public ProcurementOrderController(ProcurementOrderBiz biz, ProcurementOrderService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 创建采购订单
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/createProcurementOrder")
    @Operation(summary = "测试的时候临时生成待采订单")
    public RestResult<String> createProcurementOrder(@RequestBody ProcurementOrderQueryVo queryVo){
        ProcurementOrderQueryDto queryDto = ProcurementOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean createFlag = service.createProcurementOrder(queryDto);
        return createFlag?RestResult.success("创建成功"):RestResult.fail("创建失败");
    }



    /**
     * 分页查询采购销售订单列表
     *
     * @param queryProcurementOrderVo 查询采购销售订单vo
     * @return 采购销售订单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询采购销售订单列表")
    public RestResult<List<ProcurementOrderGetVo>> queryPage(@RequestBody @Valid ProcurementOrderQueryVo queryProcurementOrderVo) {

        //1、信息转换处理
        ProcurementOrderQueryDto queryProcurementOrderDto = ProcurementOrderMapper.INSTANCE.queryVo2Dto(queryProcurementOrderVo);

        //3、查询处理
        PageInfo<ProcurementOrderViewDto> pageInfo = service.queryProcurementOrderPage(queryProcurementOrderDto);

        List<ProcurementOrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcurementOrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询订单页面
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link List}<{@link JSONObject}>>
     */
    @PostMapping("/queryOrderPage")
    @Operation(summary = "根据条件分页查询采购销售订单列表")
    public RestResult<List<JSONObject>> queryOrderPage(@RequestBody @Valid ProcurementOrderQueryVo queryVo){
        //1、信息转换处理
        ProcurementOrderQueryDto queryProcurementOrderDto = ProcurementOrderMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
        PageInfo<JSONObject> pageInfo = service.queryOrderPage(queryProcurementOrderDto);
        if (pageInfo ==  null) {
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    /**
     * 查询采购销售订单列表（不分页）
     *
     * @param queryProcurementOrderVo 查询采购销售订单vo
     * @return 采购销售订单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询采购销售订单列表")
    public RestResult<List<ProcurementOrderGetVo>> queryList(@RequestBody @Valid ProcurementOrderQueryVo queryProcurementOrderVo) {

        //1、信息转换处理
        ProcurementOrderQueryDto queryProcurementOrderDto = ProcurementOrderMapper.INSTANCE.queryVo2Dto(queryProcurementOrderVo);

        //2、查询处理
        List<ProcurementOrder> viewDtoList = biz.queryList(queryProcurementOrderDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcurementOrderGetVo> getVoList = ProcurementOrderMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询采购销售订单详情
     *
     * @param id 采购销售订单ID
     * @return 采购销售订单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据采购销售订单ID查询采购销售订单详情")
    public RestResult<ProcurementOrderGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ProcurementOrder viewProcurementOrderDto = biz.queryById(id);
        if (viewProcurementOrderDto == null) {
            return RestResult.success(null);
        }

        ProcurementOrderGetVo getProcurementOrderVo = ProcurementOrderMapper.INSTANCE.entity2Vo(viewProcurementOrderDto);
        return RestResult.success(getProcurementOrderVo);
    }


    /**
     * 采购销售订单作废
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     * @author lifuhao
     * @date 2024/08/01 16:52:40
     */
    @PostMapping("/procurementOrderDelete")
    @Operation(summary = "采购销售订单作废")
    @RepeatSubmit
    public RestResult<String> procurementOrderDelete(@RequestBody @Valid ProcurementOrderQueryVo queryVo){
        //1、信息转换处理
        ProcurementOrderQueryDto queryProcurementOrderDto = ProcurementOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        return service.procurementOrderDelete(queryProcurementOrderDto)? RestResult.success("作废成功") : RestResult.fail("作废失败");
    }


    /**
     * 采购销售订单重构
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     * @author lifuhao
     * @date 2024/08/01 16:52:40
     */
    @PostMapping("/procurementOrderReconfiguration")
    @Operation(summary = "采购销售订单重构")
    @RepeatSubmit
    public RestResult<String> procurementOrderReconfiguration(@RequestBody @Valid ProcurementOrderQueryVo queryVo){
        //1、信息转换处理
        ProcurementOrderQueryDto queryProcurementOrderDto = ProcurementOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        return service.orderReconfiguration(queryProcurementOrderDto)? RestResult.success("重构成功") : RestResult.fail("重构失败");
    }

}
