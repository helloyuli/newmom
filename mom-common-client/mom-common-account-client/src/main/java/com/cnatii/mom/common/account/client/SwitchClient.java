package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.SwitchClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 功能开关表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/account_switch", contextId = "SwitchClient", fallback = SwitchClientFallback.class)
public interface SwitchClient {

}
