package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodeInterfaceClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 页面接口表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_interface/${application.lower.version}", contextId = "LowerCodeInterfaceClient", fallback = LowerCodeInterfaceClientFallback.class)
public interface LowerCodeInterfaceClient {

}
