package com.cnatii.mom.product.controller;

import com.cnatii.mom.product.biz.OrderAddQuantityBiz;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 销售订单加数表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/order-add-quantity")
@Tag(name = "销售订单加数表")
public class OrderAddQuantityController {

    @Resource
    private OrderAddQuantityBiz biz;

}
