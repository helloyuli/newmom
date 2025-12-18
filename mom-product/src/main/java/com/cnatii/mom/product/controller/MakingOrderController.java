package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.modify.MakingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import com.cnatii.mom.product.biz.MakingOrderBiz;
import com.cnatii.mom.product.entity.MakingOrder;
import com.cnatii.mom.product.mapper.MakingOrderMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MakingOrderService;
import com.cnatii.mom.product.vo.input.MakingOrderPutVo;
import com.cnatii.mom.product.vo.output.MakingOrderGetVo;
import com.cnatii.mom.product.vo.query.MakingOrderQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 生产制单表 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/making-order")
@Tag(name = "生产制单表")
public class MakingOrderController {

    @Resource
    private MakingOrderBiz biz;
    @Resource
    private MakingOrderService service;


    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询生产制单表列表")
    public RestResult<List<MakingOrderGetVo>> queryPage(@RequestBody @Valid MakingOrderQueryVo queryMakingOrderVo) {

        //1、信息转换处理
        MakingOrderQueryDto queryMakingOrderDto = MakingOrderMapper.INSTANCE.queryVo2Dto(queryMakingOrderVo);

        //2、查询处理
        PageInfo<MakingOrderViewDto> pageInfo = biz.queryMakingOrderPage(queryMakingOrderDto);

        List<MakingOrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MakingOrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/syncHanger")
    @Operation(summary = "同步吊挂")
    public RestResult<String> add(@RequestBody @Valid MakingOrderQueryVo orderQueryVo) {
        if (CollUtil.isEmpty(orderQueryVo.getIdList())) {
            throw new ServiceException("请选择需要同步的记录");
        }
        return RestResult.success("同步吊挂成功");
    }

    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据生产制单表ID查询生产制单表详情")
    public RestResult<MakingOrderGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        MakingOrder viewMakingOrderDto = biz.queryById(id);
        if (viewMakingOrderDto == null) {
            return RestResult.success(null);
        }

        MakingOrderGetVo getMakingOrderVo = MakingOrderMapper.INSTANCE.entity2Vo(viewMakingOrderDto);
        return RestResult.success(getMakingOrderVo);
    }

    /**
     * 查询生产制单详情
     *
     * @param queryVo 查询参数
     * @return 表格格式的制单详情数据
     */
    @PostMapping("/queryMakingOrderDetail")
    @Operation(summary = "查询生产制单详情")
    public RestResult<Object> queryMakingOrderDetail(@RequestBody MakingOrderQueryVo queryVo) {
        // 1、信息转换处理
        MakingOrderQueryDto queryMakingOrderDto = MakingOrderMapper.INSTANCE.queryVo2Dto(queryVo);

        // 2、查询处理
        Object result = service.queryMakingOrderDetail(queryMakingOrderDto);

        return RestResult.success(result);
    }

    /**
     * 新增对应工序版本
     */
    @PostMapping("/addAnalysisVersion")
    @Operation(summary = "新增对应工序版本")
    public RestResult<String> addAnalysisVersion(@RequestBody @Valid MakingOrderPutVo putVo) {
        // 1、信息转换处理
        MakingOrderModifyDto modifyDto = MakingOrderMapper.INSTANCE.putVo2Dto(putVo);

        // 2、查询处理
        service.addAnalysisVersion(modifyDto);

        return RestResult.success("新增工序版本成功");
    }

    /**
     * 查询对应的工序版本
     */
    @PostMapping("/queryAnalysisVersion")
    @Operation(summary = "查询对应的工序版本")
    public RestResult<List<JSONObject>> queryAnalysisVersion(@RequestBody @Valid MakingOrderQueryVo queryVo) {
        // 1、信息转换处理
        MakingOrderQueryDto queryMakingOrderDto = MakingOrderMapper.INSTANCE.queryVo2Dto(queryVo);

        // 2、查询处理
        List<JSONObject> result = service.queryAnalysisVersion(queryMakingOrderDto);

        return RestResult.success(result);
    }


    /**
     *  查询对应生产订单数据明细
     *
     * @param queryVo 查询dto
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryProductionOrderDetail")
    @Operation(summary = "查询对应的生产订单数据明细")
    public RestResult<Object> queryProductionOrderDetail(@RequestBody @Valid MakingOrderQueryVo queryVo) {
        // 1、信息转换处理
        MakingOrderQueryDto queryMakingOrderDto = MakingOrderMapper.INSTANCE.queryVo2Dto(queryVo);

        // 2、查询处理
        Object result = service.queryProductionOrderDetail(queryMakingOrderDto);

        return RestResult.success(result);
    }


    /**
     *  生产制单保存接口
     *
     * @param param 参数
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/addMakingOrder")
    @Operation(summary = "生产制单保存接口")
    public RestResult<String> addMakingOrder(@RequestBody String param) {
        // 保存处理
        Boolean result = service.addMakingOrder(param);

        return result ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


}
