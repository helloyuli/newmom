package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.MenuButtonInterfaceClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 菜单按钮接口表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/account_menu_button_interface", contextId = "MenuButtonInterfaceClient", fallback = MenuButtonInterfaceClientFallback.class)
public interface MenuButtonInterfaceClient {

}
