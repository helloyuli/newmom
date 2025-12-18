package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodePageHeaderClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 页面列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_page_header/${application.lower.version}", contextId = "LowerCodePageHeaderClient", fallback = LowerCodePageHeaderClientFallback.class)
public interface LowerCodePageHeaderClient {

}
