package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropSupermarketLocationClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁片超市库位 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/supermarketLocation", contextId = "CropSupermarketLocationClient", fallback = CropSupermarketLocationClientFallback.class)
public interface CropSupermarketLocationClient {

}
