package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodePageSearchClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 页面选项表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_page_search/${application.lower.version}", contextId = "LowerCodePageSearchClient", fallback = LowerCodePageSearchClientFallback.class)
public interface LowerCodePageSearchClient {

}
