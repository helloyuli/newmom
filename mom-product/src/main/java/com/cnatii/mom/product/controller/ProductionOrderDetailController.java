package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ProductionOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderDetailViewDto;
import com.cnatii.mom.product.biz.ProductionOrderDetailBiz;
import com.cnatii.mom.product.mapper.ProductionOrderDetailMapper;
import com.cnatii.mom.product.service.ProductionOrderDetailService;
import com.cnatii.mom.product.vo.output.ProductionOrderDetailGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderDetailQueryVo;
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
 * 生产订单详情表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/production-order-detail")
@Tag(name = "生产订单详情表")
public class ProductionOrderDetailController {

    @Resource
    private ProductionOrderDetailBiz biz;

    @Resource
    private ProductionOrderDetailService service;


    /**
     * 查询生产订单详情表列表（不分页）
     *
     * @param queryProductionOrderDetailVo 查询生产订单详情表vo
     * @return 生产订单详情表列表
     */
    @PostMapping("/queryDetailList")
    @Operation(summary = "根据条件查询生产订单详情表列表")
    public RestResult<List<ProductionOrderDetailGetVo>> queryDetailList(@RequestBody @Valid ProductionOrderDetailQueryVo queryProductionOrderDetailVo) {

        //1、信息转换处理
        ProductionOrderDetailQueryDto queryProductionOrderDetailDto = ProductionOrderDetailMapper.INSTANCE.queryVo2Dto(queryProductionOrderDetailVo);

        //2、查询处理
        List<ProductionOrderDetailViewDto> viewDtoList = service.queryDetailList(queryProductionOrderDetailDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProductionOrderDetailGetVo> getVoList = ProductionOrderDetailMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询允许产品编号
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryAllowProductNum")
    @Operation(summary = "查询可生产数明细")
    public RestResult<Object> queryAllowProductNum(@RequestBody ProductionOrderDetailQueryVo queryVo){
        ProductionOrderDetailQueryDto queryDto = ProductionOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryAllowProductNum(queryDto));
    }

}
