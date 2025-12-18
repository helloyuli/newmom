package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.SimpleMenuClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 快捷菜单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/account_simple_menu", contextId = "SimpleMenuClient", fallback = SimpleMenuClientFallback.class)
public interface SimpleMenuClient {

}
