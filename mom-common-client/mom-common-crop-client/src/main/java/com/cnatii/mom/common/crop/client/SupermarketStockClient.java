package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.SupermarketStockClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁片库存表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/supermarketStock", contextId = "SupermarketStockClient", fallback = SupermarketStockClientFallback.class)
public interface SupermarketStockClient {

}
