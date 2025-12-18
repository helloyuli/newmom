package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.RoleLogClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 角色调整记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/account_role_log", contextId = "RoleLogClient", fallback = RoleLogClientFallback.class)
public interface RoleLogClient {

}
