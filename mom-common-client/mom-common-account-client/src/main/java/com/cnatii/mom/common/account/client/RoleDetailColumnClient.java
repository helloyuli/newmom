package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.RoleDetailColumnClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 权限详情显示列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/account_role_detail_column", contextId = "RoleDetailColumnClient", fallback = RoleDetailColumnClientFallback.class)
public interface RoleDetailColumnClient {

}
