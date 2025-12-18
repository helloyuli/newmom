package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.SystemAppAuthorizeClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 应用授权 服务类
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/appAuthorize", contextId = "SystemAppAuthorizeClient", fallback = SystemAppAuthorizeClientFallback.class)
public interface SystemAppAuthorizeClient {

}
