package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodeModelClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 页面模块表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_model/${application.lower.version}", contextId = "LowerCodeModelClient", fallback = LowerCodeModelClientFallback.class)
public interface LowerCodeModelClient {

}
