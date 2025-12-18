package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InspectionClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 巡检管理主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_inspection", contextId = "InspectionClient", fallback = InspectionClientFallback.class)
public interface InspectionClient {

}
