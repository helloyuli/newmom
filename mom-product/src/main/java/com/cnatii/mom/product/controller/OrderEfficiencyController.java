package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.OrderEfficiencyBiz;
import com.cnatii.mom.common.product.dto.add.OrderEfficiencyAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.cnatii.mom.product.entity.OrderEfficiency;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.OrderEfficiencyMapper;
import com.cnatii.mom.product.service.OrderEfficiencyService;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPostVo;
import com.cnatii.mom.product.vo.input.OrderEfficiencyPutVo;
import com.cnatii.mom.product.vo.output.OrderEfficiencyGetVo;
import com.cnatii.mom.product.vo.query.OrderEfficiencyQueryVo;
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
 * 订单时效信息 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/order-efficiency")
@Tag(name = "订单时效信息")
public class OrderEfficiencyController {

    private final OrderEfficiencyBiz biz;

    private final OrderEfficiencyService service;

    @Autowired(required = false)
    public OrderEfficiencyController(OrderEfficiencyBiz biz, OrderEfficiencyService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成订单时效信息
     *
     * @param postOrderEfficiencyVo 生成订单时效信息vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增订单时效信息")
    public RestResult<String> add(@RequestBody @Valid OrderEfficiencyPostVo postOrderEfficiencyVo) {

        // 1、新增处理
        OrderEfficiencyAddDto addDto = OrderEfficiencyMapper.INSTANCE.postVo2Dto(postOrderEfficiencyVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新订单时效信息
     *
     * @param putOrderEfficiencyVo 更新订单时效信息vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新订单时效信息")
    public RestResult<String> update(@RequestBody @Valid OrderEfficiencyPutVo putOrderEfficiencyVo) {

        // 1、更新处理
        OrderEfficiencyModifyDto modifyDto = OrderEfficiencyMapper.INSTANCE.putVo2Dto(putOrderEfficiencyVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除订单时效信息
     *
     * @param id 订单时效信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除订单时效信息")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询订单时效信息列表
     *
     * @param queryOrderEfficiencyVo 查询订单时效信息vo
     * @return 订单时效信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询订单时效信息列表")
    public RestResult<List<OrderEfficiencyGetVo>> queryPage(@RequestBody @Valid OrderEfficiencyQueryVo queryOrderEfficiencyVo) {

        //1、信息转换处理
        OrderEfficiencyQueryDto queryOrderEfficiencyDto = OrderEfficiencyMapper.INSTANCE.queryVo2Dto(queryOrderEfficiencyVo);

        //2、查询处理
        PageInfo<OrderEfficiencyViewDto> pageInfo = biz.queryOrderEfficiencyPage(queryOrderEfficiencyDto);

        List<OrderEfficiencyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderEfficiencyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询订单时效信息列表（不分页）
     *
     * @param queryOrderEfficiencyVo 查询订单时效信息vo
     * @return 订单时效信息列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询订单时效信息列表")
    public RestResult<List<OrderEfficiencyGetVo>> queryList(@RequestBody @Valid OrderEfficiencyQueryVo queryOrderEfficiencyVo) {

        //1、信息转换处理
        OrderEfficiencyQueryDto queryOrderEfficiencyDto = OrderEfficiencyMapper.INSTANCE.queryVo2Dto(queryOrderEfficiencyVo);

        //2、查询处理
        List<OrderEfficiencyViewDto> viewDtoList = service.queryList(queryOrderEfficiencyDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OrderEfficiencyGetVo> getVoList = OrderEfficiencyMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询订单时效信息详情
     *
     * @param id 订单时效信息ID
     * @return 订单时效信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据订单时效信息ID查询订单时效信息详情")
    public RestResult<OrderEfficiencyGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OrderEfficiency viewOrderEfficiencyDto = biz.queryById(id);
        if (viewOrderEfficiencyDto == null) {
            return RestResult.success(null);
        }

        OrderEfficiencyGetVo getOrderEfficiencyVo = OrderEfficiencyMapper.INSTANCE.entity2Vo(viewOrderEfficiencyDto);
        return RestResult.success(getOrderEfficiencyVo);
    }

}
