package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ProductionOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.cnatii.mom.product.biz.ProductionOrderBiz;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ProductionOrderMapper;
import com.cnatii.mom.product.service.ProductionOrderService;
import com.cnatii.mom.product.vo.input.ProductionOrderPutVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.output.ProductionOrderGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderQueryVo;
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
import java.util.Map;

/**
 * <p>
 * 生产订单表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/production-order")
@Tag(name = "生产订单表")
public class ProductionOrderController {

    @Resource
    private ProductionOrderBiz biz;

    @Resource
    private ProductionOrderService service;

    /**
     * 分页查询生产订单表列表
     *
     * @param queryProductionOrderVo 查询生产订单表vo
     * @return 生产订单表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询生产订单表列表")
    public RestResult<List<ProductionOrderGetVo>> queryPage(@RequestBody @Valid ProductionOrderQueryVo queryProductionOrderVo) {

        //1、信息转换处理
        ProductionOrderQueryDto queryProductionOrderDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryProductionOrderVo);

        //2、查询处理
        PageInfo<ProductionOrderViewDto> pageInfo = service.queryPage(queryProductionOrderDto);

        List<ProductionOrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProductionOrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据id查询生产订单表")
    public RestResult<ProductionOrderGetVo> queryById(@PathVariable("id") String id){
        ProductionOrderViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }
        ProductionOrderGetVo getVo = ProductionOrderMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getVo);
    }

    /**
     * 手工关单功能
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/finishProductionOrder")
    @Operation(summary = "手工关单功能")
    public RestResult<String> finishProductionOrder(@RequestBody @Valid ProductionOrderPutVo putVo){
        service.finishProductionOrder(putVo.getId());
        return RestResult.success("关单成功");
    }

    /**
     * 查询生产单对应销售订单详情
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/querySalesOrderDetail")
    @Operation(summary = "查询生产单对应销售订单详情")
    public RestResult<Object> querySalesOrderDetail(@RequestBody ProductionOrderQueryVo queryVo){
        ProductionOrderQueryDto queryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Object result = service.querySalesOrderDetail(queryDto);
        return RestResult.success(result);
    }

    /**
     * 查询颜色汇总
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryColorSum")
    @Operation(summary = "查询颜色汇总")
    public RestResult<Object> queryColorSum(@RequestBody ProductionOrderQueryVo queryVo){
        ProductionOrderQueryDto queryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Object result = service.queryColorSum(queryDto);
        return RestResult.success(result);
    }


    /**
     * 查询国家汇总
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryCountrySum")
    @Operation(summary = "查询国家汇总")
    public RestResult<Object> queryCountrySum(@RequestBody ProductionOrderQueryVo queryVo){
        ProductionOrderQueryDto queryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Object result = service.queryCountrySum(queryDto);
        return RestResult.success(result);
    }

    /**
     * 查询加数明细
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryAddDetail")
    @Operation(summary = "查询加数明细")
    public RestResult<Object> queryAddDetail(@RequestBody ProductionOrderQueryVo queryVo){
        ProductionOrderQueryDto queryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Object result = service.queryAddQuantity(queryDto);
        return RestResult.success(result);
    }

    /**
     * 同步bom
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/syncBom")
    @Operation(summary = "同步BOM")
    public RestResult<String> syncBom(@RequestBody ProductionOrderQueryVo queryVo){
        ProductionOrderQueryDto queryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        service.syncBom(queryDto);
        return RestResult.success("同步成功");
    }


    @Operation(summary = "查询生产订单批次列表")
    @PostMapping("/queryProductionOrderStageList")
    public RestResult<List<Map<String, String>>> queryProductionOrderStageList(@RequestBody ProductionOrderQueryVo queryVo){
        List<Map<String, String>> mapList = service.queryProductionOrderStageList(queryVo.getId());
        return RestResult.success(mapList);
    }

    @Operation(summary = "查询生产订单BOM")
    @PostMapping("/queryProductionBom")
    public RestResult<List<ModelBomGetVo>> queryProductionBom(@RequestBody ProductionOrderQueryVo queryVo){
        ProductionOrderQueryDto queryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        List<ModelBomViewDto> bomViewList = service.queryProductionBom(queryDto);
        if (CollUtil.isEmpty(bomViewList)) {
            return RestResult.success(null);
        }
        List<ModelBomGetVo> modelBomGetVos = ModelBomMapper.INSTANCE.viewDtoList2Vo(bomViewList);
        return RestResult.success(modelBomGetVos);
    }

    /**
     * 同安-将生产订单同步到sap
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping(value = "/ta/synProOrderToSap")
    @Operation(summary = "同安-将生产订单同步到sap")
    public RestResult<String> taSyncOrderToSap(@RequestBody ProductionOrderQueryVo queryVo) {
        ProductionOrderQueryDto orderQueryDto = ProductionOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean syncFlag = service.taSynProOrderToSap(orderQueryDto);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }


    /**
     * 查询生产单款式下拉数据
     */
    @PostMapping(value = "/optionsModelCode")
    @Operation(summary = "查询生产单款式下拉数据")
    public RestResult<List<JSONObject>> optionsModelCode(@RequestBody ProductionOrderQueryVo queryVo) {

        return RestResult.success(service.optionsModelCode(queryVo));
    }

    /**
     * 前端应该是要调这个的，不然查询款式数据量一多会出问题
     * @param queryVo
     * @return
     */
    @PostMapping(value = "/optionsModelCodePage")
    @Operation(summary = "查询生产单款式下拉数据-分页")
    public RestResult<List<JSONObject>> optionsModelCodePage(@RequestBody ProductionOrderQueryVo queryVo) {

        //2、查询处理
        PageInfo<JSONObject> pageInfo = service.optionsModelCodePage(queryVo);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping(value = "/genMakingOrder")
    @Operation(summary = "生成生产制单接口", description = "只需要选择的生产订单ID集合")
    public RestResult<String> genMakingOrder(@RequestBody ProductionOrderQueryVo queryVo) {

        service.genMakingOrder(queryVo);

        return RestResult.success("生成成功");
    }

}
