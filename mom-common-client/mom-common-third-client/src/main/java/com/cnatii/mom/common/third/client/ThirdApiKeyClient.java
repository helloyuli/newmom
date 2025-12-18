package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdApiKeyClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 三方API密钥表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third_api_key", contextId = "ThirdApiKeyClient", fallback = ThirdApiKeyClientFallback.class)
public interface ThirdApiKeyClient {

}
