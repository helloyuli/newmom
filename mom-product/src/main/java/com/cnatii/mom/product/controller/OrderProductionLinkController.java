package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.OrderProductionLinkBiz;
import com.cnatii.mom.common.product.dto.add.OrderProductionLinkAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderProductionLinkModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderProductionLinkQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderProductionLinkViewDto;
import com.cnatii.mom.product.entity.OrderProductionLink;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.OrderProductionLinkMapper;
import com.cnatii.mom.product.vo.input.OrderProductionLinkPostVo;
import com.cnatii.mom.product.vo.input.OrderProductionLinkPutVo;
import com.cnatii.mom.product.vo.output.OrderProductionLinkGetVo;
import com.cnatii.mom.product.vo.query.OrderProductionLinkQueryVo;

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
 * 销售订单关联生产订单表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/order-production-link")
@Tag(name = "销售订单关联生产订单表")
public class OrderProductionLinkController {

    private final OrderProductionLinkBiz biz;

    @Autowired(required = false)
    public OrderProductionLinkController(OrderProductionLinkBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成销售订单关联生产订单表
     *
     * @param postOrderProductionLinkVo 生成销售订单关联生产订单表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增销售订单关联生产订单表")
    public RestResult<String> add(@RequestBody @Valid OrderProductionLinkPostVo postOrderProductionLinkVo) {

        // 1、新增处理
        OrderProductionLinkAddDto addDto = OrderProductionLinkMapper.INSTANCE.postVo2Dto(postOrderProductionLinkVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新销售订单关联生产订单表
     *
     * @param putOrderProductionLinkVo 更新销售订单关联生产订单表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新销售订单关联生产订单表")
    public RestResult<String> update(@RequestBody @Valid OrderProductionLinkPutVo putOrderProductionLinkVo) {

        // 1、更新处理
        OrderProductionLinkModifyDto modifyDto = OrderProductionLinkMapper.INSTANCE.putVo2Dto(putOrderProductionLinkVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除销售订单关联生产订单表
     *
     * @param id 销售订单关联生产订单表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除销售订单关联生产订单表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询销售订单关联生产订单表列表
     *
     * @param queryOrderProductionLinkVo 查询销售订单关联生产订单表vo
     * @return 销售订单关联生产订单表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询销售订单关联生产订单表列表")
    public RestResult<List<OrderProductionLinkGetVo>> queryPage(@RequestBody @Valid OrderProductionLinkQueryVo queryOrderProductionLinkVo) {

        //1、信息转换处理
        OrderProductionLinkQueryDto queryOrderProductionLinkDto = OrderProductionLinkMapper.INSTANCE.queryVo2Dto(queryOrderProductionLinkVo);

        //2、查询处理
        PageInfo<OrderProductionLinkViewDto> pageInfo = biz.queryOrderProductionLinkPage(queryOrderProductionLinkDto);

        List<OrderProductionLinkGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderProductionLinkMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询销售订单关联生产订单表列表（不分页）
     *
     * @param queryOrderProductionLinkVo 查询销售订单关联生产订单表vo
     * @return 销售订单关联生产订单表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询销售订单关联生产订单表列表")
    public RestResult<List<OrderProductionLinkGetVo>> queryList(@RequestBody @Valid OrderProductionLinkQueryVo queryOrderProductionLinkVo) {

        //1、信息转换处理
        OrderProductionLinkQueryDto queryOrderProductionLinkDto = OrderProductionLinkMapper.INSTANCE.queryVo2Dto(queryOrderProductionLinkVo);

        //2、查询处理
        List<OrderProductionLink> viewDtoList = biz.queryList(queryOrderProductionLinkDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OrderProductionLinkGetVo> getVoList = OrderProductionLinkMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询销售订单关联生产订单表详情
     *
     * @param id 销售订单关联生产订单表ID
     * @return 销售订单关联生产订单表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据销售订单关联生产订单表ID查询销售订单关联生产订单表详情")
    public RestResult<OrderProductionLinkGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        OrderProductionLink viewOrderProductionLinkDto = biz.queryById(id);
        if (viewOrderProductionLinkDto == null) {
            return RestResult.success(null);
        }

        OrderProductionLinkGetVo getOrderProductionLinkVo = OrderProductionLinkMapper.INSTANCE.entity2Vo(viewOrderProductionLinkDto);
        return RestResult.success(getOrderProductionLinkVo);
    }

}
