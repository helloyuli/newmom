package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodePageComponentClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 页面组件表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_page_component/${application.lower.version}", contextId = "LowerCodePageComponentClient", fallback = LowerCodePageComponentClientFallback.class)
public interface LowerCodePageComponentClient {

}
