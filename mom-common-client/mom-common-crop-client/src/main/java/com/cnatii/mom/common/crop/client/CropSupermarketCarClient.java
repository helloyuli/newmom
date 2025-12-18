package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropSupermarketCarClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁片车管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/supermarketCar", contextId = "CropSupermarketCarClient", fallback = CropSupermarketCarClientFallback.class)
public interface CropSupermarketCarClient {

}
