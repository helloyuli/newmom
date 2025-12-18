package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountRoleDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 角色权限明细表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/roleDetail", contextId = "AccountRoleDetailClient", fallback = AccountRoleDetailClientFallback.class)
public interface AccountRoleDetailClient {

}
