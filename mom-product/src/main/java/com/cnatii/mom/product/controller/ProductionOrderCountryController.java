package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryInfoViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryProductOrderViewDto;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ProductionOrderCountryInfoMapper;
import com.cnatii.mom.product.mapper.ProductionOrderCountrySizeMapper;
import com.cnatii.mom.product.service.ProductionOrderCountryService;
import com.cnatii.mom.product.vo.output.ProductionOrderCountryInfoGetVo;
import com.cnatii.mom.product.vo.output.ProductionOrderCountryProductOrderGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderCountryInfoQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 生产订单关联国家 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/production-order-country")
@Tag(name = "生产订单关联国家")
public class ProductionOrderCountryController {

    @Resource
    private ProductionOrderCountryService service;


    /**
     * 分页查询生产订单关联国家列表
     *
     * @param queryProductionOrderCountryVo 查询生产订单关联国家vo
     * @return 生产订单关联国家列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询生产订单关联国家列表")
    public RestResult<List<ProductionOrderCountryInfoGetVo>> queryPage(@RequestBody @Valid ProductionOrderCountryInfoQueryVo queryProductionOrderCountryVo) {

        //1、信息转换处理
        ProductionOrderCountryInfoQueryDto queryProductionOrderCountryDto = ProductionOrderCountryInfoMapper.INSTANCE.queryVo2Dto(queryProductionOrderCountryVo);

        //2、查询处理
        PageInfo<ProductionOrderCountryInfoViewDto> pageInfo = service.queryProductionOrderCountryInfoPage(queryProductionOrderCountryDto);

        List<ProductionOrderCountryInfoGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProductionOrderCountryInfoMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据id查询生产订单关联国家列表")
    public RestResult<ProductionOrderCountryInfoGetVo> queryById(@PathVariable("id") String id) {
        ProductionOrderCountryInfoViewDto viewDto = service.queryProductionOrderCountryInfoById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }
        ProductionOrderCountryInfoGetVo getVo = ProductionOrderCountryInfoMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getVo);
    }


    @PostMapping("/size-list")
    @Operation(summary = "根据id查询生产订单关联国家尺码列表")
    public RestResult<Object> sizeList(@RequestBody @Valid ProductionOrderCountryInfoQueryVo productionOrderCountryInfoQueryVo) {
        Object list = service.queryCountrySizeList(productionOrderCountryInfoQueryVo.getId());
        return RestResult.success(list);
    }


    @PostMapping("/product-order")
    @Operation(summary = "根据id查询生产订单关联销售订单列表")
    public RestResult<List<ProductionOrderCountryProductOrderGetVo>> productOrderList(@RequestBody @Valid ProductionOrderCountryInfoQueryVo productionOrderCountryInfoQueryVo) {
        List<ProductionOrderCountryProductOrderViewDto> list = service.queryProductOrderList(productionOrderCountryInfoQueryVo.getId());
        if (CollectionUtil.isEmpty(list)) {
            return RestResult.success(null);
        }
        List<ProductionOrderCountryProductOrderGetVo> getVo = ProductionOrderCountrySizeMapper.INSTANCE.viewDto2ProductOrderVo(list);
        return RestResult.success(getVo);
    }

    @PostMapping(value = "/ta/syncOrderToSap")
    @Operation(summary = "同安-将销售订单同步到sap")
    public RestResult<String> taSyncOrderToSap(@RequestBody ProductionOrderCountryInfoQueryVo queryVo) {
        ProductionOrderCountryInfoQueryDto orderQueryDto = ProductionOrderCountryInfoMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean syncFlag = service.taSyncOrderToSap(orderQueryDto);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    @PostMapping(value = "/ta/exportExcel")
    @Operation(summary = "批量导出订单信息-同安")
    public void taExportExcel(HttpServletResponse response, @RequestBody ProductionOrderCountryInfoQueryVo queryVo) {
        ProductionOrderCountryInfoQueryDto orderQueryDto = ProductionOrderCountryInfoMapper.INSTANCE.queryVo2Dto(queryVo);
        service.taExportExcel(response, orderQueryDto);
    }

}
