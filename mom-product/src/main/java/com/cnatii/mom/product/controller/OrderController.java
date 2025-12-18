package com.cnatii.mom.product.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.OrderAddDto;
import com.cnatii.mom.common.product.dto.add.OrderSyncAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAndOrderViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.OrderService;
import com.cnatii.mom.product.service.OrderTaService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.OrderGetVo;
import com.cnatii.mom.product.vo.query.OrderQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 销售订单表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/order")
@Tag(name = "销售订单表")
public class OrderController {

    @Resource
    private OrderService service;

    @Resource
    private OrderTaService orderTaService;


    /**
     * 生成销售订单表
     *
     * @param postOrderVo 生成销售订单表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增销售订单表")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid OrderPostVo postOrderVo) {
        log.info("OrderController#add,请求参数信息为postOrderVo:{}", JsonUtils.toJsonString(postOrderVo));

        // 1、新增处理
        OrderAddDto addDto = OrderMapper.INSTANCE.postVo2Dto(postOrderVo);
        addDto.setSource(Source.INSERT.getCode());


        String orderNumber = service.insertOrder(addDto);

        return StrUtil.isNotBlank(orderNumber) ? RestResult.success("新增成功,销售订单号为:" + orderNumber) : RestResult.fail("新增失败");
    }


    /**
     * 更新销售订单表
     *
     * @param putOrderVo 更新销售订单表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新销售订单表")
    public RestResult<String> update(@RequestBody @Valid OrderPutVo putOrderVo) {
        log.info("OrderController#update,请求参数信息为putOrderVo:{}", JsonUtils.toJsonString(putOrderVo));

        // 1、更新处理
        OrderModifyDto modifyDto = OrderMapper.INSTANCE.putVo2Dto(putOrderVo);

        Boolean updateFlg = service.updateOrder(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 更新销售订单表
     *
     * @param putOrderVo 更新销售订单表vo
     * @return 更新结果
     */
    @PutMapping("/updateById")
    @Operation(summary = "更新销售订单基本信息")
    public RestResult<String> updateById(@RequestBody @Valid OrderPutVo putOrderVo) {
        // 1、更新处理
        OrderModifyDto modifyDto = OrderMapper.INSTANCE.putVo2Dto(putOrderVo);

        Boolean updateFlg = service.updateOrderById(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除销售订单表
     *
     * @param id 销售订单表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除销售订单表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OrderController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteOrder(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询销售订单表列表
     *
     * @param queryOrderVo 查询销售订单表vo
     * @return 销售订单表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询销售订单表列表")
    public RestResult<List<OrderGetVo>> queryPage(@RequestBody @Valid OrderQueryVo queryOrderVo) {

        //1、信息转换处理
        OrderQueryDto queryOrderDto = OrderMapper.INSTANCE.queryVo2Dto(queryOrderVo);

        //2、查询处理
        PageInfo<OrderViewDto> pageInfo = service.queryPage(queryOrderDto);

        List<OrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        List<TotalVO> totalList = service.queryPageTotal(queryOrderDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page, totalList);
    }

    /**
     * 分页查询销售订单表列表 （调拨下拉使用）
     *
     * @param queryOrderVo 查询销售订单表vo
     * @return 销售订单表列表
     */
    @PostMapping("/transferModelCode")
    @Operation(summary = "分页查询销售订单表列表(调拨下拉使用)")
    public RestResult<List<OrderGetVo>> transferModelCode(@RequestBody @Valid OrderQueryVo queryOrderVo) {
        log.info("OrderController#queryPage,请求参数信息为queryOrderVo:{}", JsonUtils.toJsonString(queryOrderVo));

        //1、信息转换处理
        OrderQueryDto queryOrderDto = OrderMapper.INSTANCE.queryVo2Dto(queryOrderVo);
        PageInfo<OrderViewDto> pageInfo = service.transferModelCode(queryOrderDto);
        List<OrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 分页查询采购订单
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link List}<{@link OrderGetVo}>>
     */
    @PostMapping("/queryPurchaseOrderPage")
    @Operation(summary = "分页查询采购订单")
    public RestResult<List<OrderGetVo>> queryPurchaseOrderPage(@RequestBody @Valid OrderQueryVo queryVo) {
        log.info("OrderController#queryPurchaseOrderPage,请求参数信息为queryOrderVo:{}", JsonUtils.toJsonString(queryVo));

        //1、信息转换处理
        OrderQueryDto queryOrderDto = OrderMapper.INSTANCE.queryVo2Dto(queryVo);

        //3、查询处理
        PageInfo<OrderViewDto> pageInfo = service.queryPurchaseOrderPage(queryOrderDto);

        List<OrderGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询销售订单表详情
     *
     * @param id 销售订单表ID
     * @return 销售订单表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据销售订单表ID查询销售订单表详情")
    public RestResult<OrderGetVo> queryById(@PathVariable String id) {
        log.info("OrderController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        OrderViewDto viewOrderDto = service.queryById(id);
        if (viewOrderDto == null) {
            return RestResult.success(null);
        }

        //是否免费(前端回显使用)
        if (viewOrderDto.getFreeFlag()) {
            viewOrderDto.setFreeFlagName("是");
        } else {
            viewOrderDto.setFreeFlagName("否");
        }

        OrderGetVo getOrderVo = OrderMapper.INSTANCE.viewDto2Vo(viewOrderDto);
        return RestResult.success(getOrderVo);
    }

    /**
     * 同步ESCM订单信息
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncOrderInfo")
    @Operation(summary = "同步ESCM订单信息")
    public RestResult<String> syncOrderInfo(@RequestBody OrderSyncPostVo postVo) {
        OrderSyncAddDto orderSyncAddDto = OrderMapper.INSTANCE.syncVo2Dto(postVo);

        Boolean syncFlag = service.syncOrderInfo(orderSyncAddDto);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    /**
     * 同步AISC订单信息
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncOrderInfoByAisc")
    @Operation(summary = "同步AISC订单信息")
    public RestResult<String> syncOrderInfoByAisc(@RequestBody OrderSyncPostVo postVo) {
        OrderSyncAddDto orderSyncAddDto = OrderMapper.INSTANCE.syncVo2Dto(postVo);

        Boolean syncFlag = service.syncOrderInfoByAisc(orderSyncAddDto);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    /**
     * 同步赞助Mes订单信息
     *
     * @param param 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncOrderInfoByZZMes")
    @Operation(summary = "同步赞助Mes订单信息")
    public RestResult<String> syncOrderInfoByZZMes(@RequestBody @Valid ThirdZZMesQueryOrderParam param) {
        if (StrUtil.isBlank(param.getSeriesName())) {
            throw new CheckedException("系列不可为空!");
        }
        return RestResult.success(service.syncOrderInfoByZZMes(param));
    }

    /**
     * 批量导入订单
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importOrder")
    @Operation(summary = "批量导入订单")
    public RestResult<String> importOrder(@RequestParam("file") MultipartFile file) {
        service.importExcel(file);
        return RestResult.success("导入成功");
    }


    /**
     * 出口订单
     *
     * @param queryOrderVo 查询订单vo
     * @param response     响应
     */
    @PostMapping("/exportOrder")
    @Operation(summary = "按照条件导出订单")
    public void exportOrder(@RequestBody OrderQueryVo queryOrderVo, HttpServletResponse response) {
        log.info("OrderController#exportOrder,请求参数信息为queryOrderVo:{}", JsonUtils.toJsonString(queryOrderVo));
        OrderQueryDto queryOrderDto = OrderMapper.INSTANCE.queryVo2Dto(queryOrderVo);

        service.exportOrder(queryOrderDto, response);
    }


    /**
     * MRP计算 按订单id查询款式信息和订单信息
     *
     * @param id id
     * @return {@link ModelAndOrderViewDto}
     */
    @GetMapping(value = "/queryOrderAndModelById/{id}")
    @Operation(summary = "按订单id查询款式信息和订单信息")
    public RestResult<ModelAndOrderViewDto> queryOrderAndModelById(@PathVariable("id") String id) {
        return RestResult.success(service.queryOrderAndModelById(id));
    }

    /**
     * 将订单同步到sap
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping(value = "/syncOrderToSap")
    @Operation(summary = "将订单同步到sap")
    public RestResult<String> syncOrderToSap(@RequestBody OrderQueryVo queryVo) {
        OrderQueryDto orderQueryDto = OrderMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean syncFlag = service.syncOrderToSap(orderQueryDto);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    /**
     * 订单批量审核
     *
     * @param auditBatchVo 审批批量vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping(value = "/ta/orderAuditBatch")
    @Operation(summary = "订单批量审核-同安")
    public RestResult<String> orderAuditBatch(@RequestBody @Valid OrderAuditBatchVo auditBatchVo) {
        service.orderAuditBatch(auditBatchVo);
        return RestResult.success(Boolean.TRUE.equals(auditBatchVo.getAuditFlag()) ? "审核成功" : "反审核成功");
    }


    /**
     * 批量修改订单信息
     *
     * @param auditBatchVo 审核批vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping(value = "/ta/modifyInfo")
    @Operation(summary = "批量修改订单信息-同安")
    public RestResult<String> batchModifyInfo(@RequestBody @Valid OrderAuditBatchVo auditBatchVo) {
        orderTaService.batchModifyInfo(auditBatchVo);
        return RestResult.success("修改成功");
    }

    /**
     * 批量导入订单
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping(value = "/ta/importExcel")
    @Operation(summary = "批量导入订单-同安")
    public RestResult<String> taImportExcel(@RequestParam("file") MultipartFile file) {
        orderTaService.importExcel(file);
        return RestResult.success("导入成功");
    }

    /**
     * 批量导入销售订单 修改工厂交期
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping(value = "/ta/importOrderExcel")
    @Operation(summary = "批量导入销售订单-同安", description = "修改工厂交期")
    public RestResult<String> taImportOrderExcel(@RequestParam("file") MultipartFile file) {
        orderTaService.taImportOrderExcel(file);
        return RestResult.success("导入成功");
    }

    /**
     * 批量导出订单
     *
     * @param response 响应
     * @param queryVo  查询vo
     */
    @PostMapping(value = "/ta/exportExcel")
    @Operation(summary = "批量导出订单-同安")
    public void taExportExcel(HttpServletResponse response,
                              @RequestBody OrderQueryVo queryVo) {
        OrderQueryDto queryDto = OrderMapper.INSTANCE.queryVo2Dto(queryVo);
        orderTaService.exportExcel(response, queryDto);
    }

    /**
     * 批量导出销售订单
     *
     * @param response 响应
     * @param queryVo  查询vo
     */
    @PostMapping(value = "/ta/exportOrderExcel")
    @Operation(summary = "批量导出销售订单-同安")
    public void exportOrderExcel(HttpServletResponse response,
                                 @RequestBody OrderQueryVo queryVo) {
        OrderQueryDto queryDto = OrderMapper.INSTANCE.queryVo2Dto(queryVo);
        orderTaService.exportOrderExcel(response, queryDto);
    }


    /**
     * 同安-获取订单接口
     *
     * @param syncPostVo 同步后vo
     */
    @PostMapping(value = "/ta/syncOrder")
    @Operation(summary = "获取订单接口-同安")
    public RestResult<String> taSyncOrder(@RequestBody @Valid OrderSyncTaPostVo syncPostVo) {
        orderTaService.syncOrder(syncPostVo);
        return RestResult.success("同步成功");
    }


    /**
     * 更新订单接口-同安
     *
     * @param syncPostVo 同步后vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping(value = "/ta/syncUpdateOrder")
    @Operation(summary = "更新订单接口-同安")
    public RestResult<String> taSyncUpdateOrder(@RequestBody @Valid OrderSyncTaPostVo syncPostVo) {
        orderTaService.syncUpdateOrder(syncPostVo);
        return RestResult.success("同步成功");
    }

    /**
     * 更新源单ID
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/getEscmId")
    @Operation(summary = "更新源单ID-同安")
    public RestResult<String> getEscmId(@RequestBody @Valid OrderGetEscmIdPostVo queryVo) {
        service.getEscmId(queryVo);
        return RestResult.success("同步成功");
    }


    /**
     * 查询列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link OrderGetVo }>>
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询订单列表")
    public RestResult<List<OrderGetVo>> queryList(@RequestBody OrderQueryVo queryVo) {
        OrderQueryDto queryDto = OrderMapper.INSTANCE.queryVo2Dto(queryVo);
        List<OrderViewDto> viewDtoList = service.queryList(queryDto);
        return RestResult.success(OrderMapper.INSTANCE.viewDtoList2Vo(viewDtoList));
    }



    /**
     * 通过生产订单查询销售订单
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link OrderGetVo }>>
     */
    @PostMapping("/queryListByProductionOrder")
    @Operation(summary = "查询订单列表")
    public RestResult<List<OrderGetVo>> queryListByProductionOrder(@RequestBody OrderQueryVo queryVo) {
        OrderQueryDto queryDto = OrderMapper.INSTANCE.queryVo2Dto(queryVo);
        List<OrderViewDto> viewDtoList = service.queryListByProductionOrder(queryDto);
        return RestResult.success(OrderMapper.INSTANCE.viewDtoList2Vo(viewDtoList));
    }
    

    /**
     *  同安-获取Fob
     *
     * @param postVo vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping(value = "/ta/getFob")
    @Operation(summary = "同安-获取Fob")
    public RestResult<String> taGetFob(@RequestBody @Valid OrderFobPostVo postVo) {
        orderTaService.taGetFob(postVo);
        return RestResult.success("获取FOB成功");
    }

}
