package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.SalesOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.SalesOrderHisViewDto;
import com.cnatii.mom.product.biz.SalesOrderHisBiz;
import com.cnatii.mom.product.mapper.SalesOrderHisMapper;
import com.cnatii.mom.product.service.SalesOrderHisService;
import com.cnatii.mom.product.vo.output.SalesOrderHisGetVo;
import com.cnatii.mom.product.vo.query.SalesOrderHisQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 销售订单变更记录 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sales-order-his")
@Tag(name = "销售订单变更记录")
public class SalesOrderHisController {

    @Resource
    private SalesOrderHisBiz biz;

    @Resource
    private SalesOrderHisService service;

    /**
     * 查询销售订单变更记录列表（不分页）
     *
     * @param querySalesOrderHisVo 查询销售订单变更记录vo
     * @return 销售订单变更记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询销售订单变更记录列表")
    public RestResult<List<SalesOrderHisGetVo>> queryList(@RequestBody @Valid SalesOrderHisQueryVo querySalesOrderHisVo) {

        //1、信息转换处理
        SalesOrderHisQueryDto querySalesOrderHisDto = SalesOrderHisMapper.INSTANCE.queryVo2Dto(querySalesOrderHisVo);

        //2、查询处理
        List<SalesOrderHisViewDto> viewDtoList = service.queryList(querySalesOrderHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SalesOrderHisGetVo> getVoList = SalesOrderHisMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
