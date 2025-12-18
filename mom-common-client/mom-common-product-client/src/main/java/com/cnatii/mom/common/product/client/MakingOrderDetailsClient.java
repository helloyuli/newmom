package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MakingOrderDetailsClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 生产制单详情表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-12-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_making_order_details", contextId = "MakingOrderDetailsClient", fallback = MakingOrderDetailsClientFallback.class)
public interface MakingOrderDetailsClient {

}
