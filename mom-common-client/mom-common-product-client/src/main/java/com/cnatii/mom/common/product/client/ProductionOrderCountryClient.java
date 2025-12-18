package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.fallback.ProductionOrderCountryClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@FeignClient(value = "${application.product.name}", path = "/remote/product_production_order_country", contextId = "ProductionOrderCountryClient", fallback = ProductionOrderCountryClientFallback.class)
public interface ProductionOrderCountryClient {

}
