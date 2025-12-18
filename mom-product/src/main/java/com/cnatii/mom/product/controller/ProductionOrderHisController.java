package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ProductionOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderHisViewDto;
import com.cnatii.mom.product.biz.ProductionOrderHisBiz;
import com.cnatii.mom.product.mapper.ProductionOrderHisMapper;
import com.cnatii.mom.product.service.ProductionOrderHisService;
import com.cnatii.mom.product.vo.output.ProductionOrderHisGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderHisQueryVo;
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
 * 生产订单变更记录 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/production-order-his")
@Tag(name = "生产订单变更记录")
public class ProductionOrderHisController {

    @Resource
    private ProductionOrderHisBiz biz;

    @Resource
    private ProductionOrderHisService service;

    /**
     * 查询生产订单变更记录列表（不分页）
     *
     * @param queryProductionOrderHisVo 查询生产订单变更记录vo
     * @return 生产订单变更记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询生产订单变更记录列表")
    public RestResult<List<ProductionOrderHisGetVo>> queryList(@RequestBody @Valid ProductionOrderHisQueryVo queryProductionOrderHisVo) {

        //1、信息转换处理
        ProductionOrderHisQueryDto queryProductionOrderHisDto = ProductionOrderHisMapper.INSTANCE.queryVo2Dto(queryProductionOrderHisVo);

        //2、查询处理
        List<ProductionOrderHisViewDto> viewDtoList = service.queryList(queryProductionOrderHisDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProductionOrderHisGetVo> getVoList = ProductionOrderHisMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
