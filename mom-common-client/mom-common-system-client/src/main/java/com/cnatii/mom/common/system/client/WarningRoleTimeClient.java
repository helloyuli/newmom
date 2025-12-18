package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.WarningRoleTimeClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 消息预警规则时间表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/system_warning_role_time", contextId = "WarningRoleTimeClient", fallback = WarningRoleTimeClientFallback.class)
public interface WarningRoleTimeClient {

}
