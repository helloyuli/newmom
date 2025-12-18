package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.BirdStorageClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 鸟勾存储站位库存 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_bird_storage", contextId = "BirdStorageClient", fallback = BirdStorageClientFallback.class)
public interface BirdStorageClient {

}
