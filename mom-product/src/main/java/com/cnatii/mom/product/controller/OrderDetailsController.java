package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.add.OrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.OrderDetailsBiz;
import com.cnatii.mom.product.entity.OrderDetails;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.OrderDetailsService;
import com.cnatii.mom.product.vo.input.OrderDetailsPostVo;
import com.cnatii.mom.product.vo.input.OrderDetailsPutVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.OrderDetailsGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.OrderDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 销售订单详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/orderDetails")
@Tag(name = "销售订单详情表")
public class OrderDetailsController {

    private final OrderDetailsBiz biz;
    @Resource
    private OrderDetailsService service;

    @Autowired(required = false)
    public OrderDetailsController(OrderDetailsBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成销售订单详情表
     *
     * @param postOrderDetailsVo 生成销售订单详情表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增销售订单详情表")
    public RestResult<String> add(@RequestBody @Valid OrderDetailsPostVo postOrderDetailsVo) {
        log.info("OrderDetailsController#add,请求参数信息为postOrderDetailsVo:{}", JsonUtils.toJsonString(postOrderDetailsVo));

        // 1、新增处理
        OrderDetailsAddDto addDto = OrderDetailsMapper.INSTANCE.postVo2Dto(postOrderDetailsVo);


        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新销售订单详情表
     *
     * @param putOrderDetailsVo 更新销售订单详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新销售订单详情表")
    public RestResult<String> update(@RequestBody @Valid OrderDetailsPutVo putOrderDetailsVo) {
        log.info("OrderDetailsController#update,请求参数信息为putOrderDetailsVo:{}", JsonUtils.toJsonString(putOrderDetailsVo));

        // 1、更新处理
        OrderDetailsModifyDto modifyDto = OrderDetailsMapper.INSTANCE.putVo2Dto(putOrderDetailsVo);


        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除销售订单详情表
     *
     * @param id 销售订单详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除销售订单详情表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("OrderDetailsController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询销售订单详情表列表
     *
     * @param queryOrderDetailsVo 查询销售订单详情表vo
     * @return 销售订单详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询销售订单详情表列表")
    public RestResult<List<OrderDetailsGetVo>> queryPage(@RequestBody @Valid OrderDetailsQueryVo queryOrderDetailsVo) {
        log.info("OrderDetailsController#queryPage,请求参数信息为queryOrderDetailsVo:{}", JsonUtils.toJsonString(queryOrderDetailsVo));

        //1、信息转换处理
        OrderDetailsQueryDto queryOrderDetailsDto = OrderDetailsMapper.INSTANCE.queryVo2Dto(queryOrderDetailsVo);

        //2、校验租户

        //3、查询处理
        PageInfo<OrderDetailsViewDto> pageInfo = biz.queryOrderDetailsPage(queryOrderDetailsDto);

        List<OrderDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询销售订单详情表列表（不分页）
     *
     * @param queryOrderDetailsVo 查询销售订单详情表vo
     * @return 销售订单详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询销售订单详情表列表")
    public RestResult<List<OrderDetailsGetVo>> queryList(@RequestBody @Valid OrderDetailsQueryVo queryOrderDetailsVo) {
        log.info("OrderDetailsController#queryList,请求参数信息为queryOrderDetailsVo:{}", JsonUtils.toJsonString(queryOrderDetailsVo));

        //1、信息转换处理
        OrderDetailsQueryDto queryOrderDetailsDto = OrderDetailsMapper.INSTANCE.queryVo2Dto(queryOrderDetailsVo);

        //2、校验租户

        //3、查询处理
        List<OrderDetails> viewDtoList = biz.queryList(queryOrderDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OrderDetailsGetVo> getVoList = OrderDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询销售订单详情表列表（调拨下拉框使用）
     *
     * @param queryOrderDetailsVo 查询销售订单详情表vo
     * @return 销售订单详情表列表
     */
    @PostMapping("/transferArticleNo")
    @Operation(summary = "查询销售订单详情表列表（调拨下拉框使用）")
    public RestResult<List<OrderDetailsGetVo>> transferArticleNo(@RequestBody @Valid OrderDetailsQueryVo queryOrderDetailsVo) {
        List<OrderDetailsGetVo> viewDtoList = service.transferArticleNo(OrderDetailsMapper.INSTANCE.queryVo2Dto(queryOrderDetailsVo));
        return RestResult.success(viewDtoList);
    }

    /**
     * 查询销售订单详情表详情
     *
     * @param id 销售订单详情表ID
     * @return 销售订单详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据销售订单详情表ID查询销售订单详情表详情")
    public RestResult<OrderDetailsGetVo> queryById(@PathVariable String id) {
        log.info("OrderDetailsController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        OrderDetails viewOrderDetailsDto = biz.queryById(id);
        if (viewOrderDetailsDto == null) {
            return RestResult.success(null);
        }

        OrderDetailsGetVo getOrderDetailsVo = OrderDetailsMapper.INSTANCE.entity2Vo(viewOrderDetailsDto);
        return RestResult.success(getOrderDetailsVo);
    }

    @PostMapping("/statistic/page")
    @Operation(summary = "根据条件分页查询款式基础信息列表")
    public RestResult<List<ModelGetVo>> queryPage(@RequestBody @Valid ModelQueryVo queryModelVo) {

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ModelViewDto> pageInfo = service.pageOrderStatistic(queryModelDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @GetMapping("/measure/{styleId}")
    @Operation(summary = "尺码明细数量", description = "styleId例子:ff481255fdbb4bf989346ecb38955869")
    public RestResult<Object> measureDetails(@PathVariable("styleId") String styleId) {
        Object pageInfo = service.measureDetails(styleId);
        return RestResult.success(pageInfo);
    }

    @GetMapping("/measure/group/{styleId}")
    @Operation(summary = "尺码汇总数量", description = "styleId例子:ff481255fdbb4bf989346ecb38955869")
    public RestResult<Object> measureGroupBy(@PathVariable("styleId") String styleId) {
        Object pageInfo = service.measureGroupBy(styleId);
        return RestResult.success(pageInfo);
    }

    @GetMapping("/measure/countryGroup/{styleId}")
    @Operation(summary = "国家尺码汇总数量")
    public RestResult<Object> measureCountryGroupBy(@PathVariable("styleId") String styleId) {
        Object pageInfo = service.measureCountryGroupBy(styleId);
        return RestResult.success(pageInfo);
    }

    /**
     * 通过订单主键查询颜色尺码订单数量详情
     *
     * @param orderId 订单id
     * @return {@link RestResult}<{@link Object}>
     */
    @GetMapping("/detailList/{orderId}")
    @Operation(description = "通过订单主键查询颜色尺码订单数量详情")
    public RestResult<Object> queryDetailList(@PathVariable("orderId") String orderId) {
        return RestResult.success(service.queryMeasureList(orderId));
    }


    /**
     * 修改订单数量
     *
     * @param requestParam
     * @return 结果
     */
    @PostMapping("/changeOrderNum")
    @Operation(summary = "修改订单数量")
    public RestResult<String> changeOrderNum(@RequestBody String requestParam) {
        log.info("OrderController#changeOrderNum,请求参数信息为requestParam:{}", requestParam);
        Boolean bool = service.changeOrderNum(requestParam);
        return bool ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    /**
     * 根据条件查询销售订单详情
     *
     * @Author: sxm
     * @Date: 2024/4/26 10:39
     */
    @PostMapping("/queryRrHttpList")
    RestResult<List<OrderDetailsViewDto>> queryList(@RequestBody OrderDetailsQueryDto queryDto) {
        List<OrderDetails> orderDetails = biz.queryList(queryDto);
        return RestResult.success(OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetails));
    }
}
