package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.OrderProductionLinkClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 销售订单关联生产订单表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_order_production_link", contextId = "OrderProductionLinkClient", fallback = OrderProductionLinkClientFallback.class)
public interface OrderProductionLinkClient {

}
