package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.SystemAppWhiteClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 应用接口白名单 服务类
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/appWhite", contextId = "SystemAppWhiteClient", fallback = SystemAppWhiteClientFallback.class)
public interface SystemAppWhiteClient {

}
