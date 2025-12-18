package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropSupermarketDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁片超市详情 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/supermarketDetail", contextId = "CropSupermarketDetailClient", fallback = CropSupermarketDetailClientFallback.class)
public interface CropSupermarketDetailClient {

}
