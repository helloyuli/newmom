package com.cnatii.mom.product.controller;

import com.cnatii.mom.product.biz.ProductionOrderCountryBiz;
import com.cnatii.mom.product.service.ProductionOrderCountryService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 生产订单关联国家尺码 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/production-order-country-size")
@Tag(name = "生产订单关联国家尺码")
public class ProductionOrderCountrySizeController {

    @Resource
    private ProductionOrderCountryBiz biz;
    @Resource
    private ProductionOrderCountryService service;


}
