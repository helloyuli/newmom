package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.InterfaceTabulationClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 接口列表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/system_interface_tabulation", contextId = "InterfaceTabulationClient", fallback = InterfaceTabulationClientFallback.class)
public interface InterfaceTabulationClient {

}
