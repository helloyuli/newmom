package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.BirdStorageDetailsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别) 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_bird_storage_details", contextId = "BirdStorageDetailsClient", fallback = BirdStorageDetailsClientFallback.class)
public interface BirdStorageDetailsClient {

}
