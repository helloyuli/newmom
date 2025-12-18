package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodePageButtonClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 页面按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_page_button/${application.lower.version}", contextId = "LowerCodePageButtonClient", fallback = LowerCodePageButtonClientFallback.class)
public interface LowerCodePageButtonClient {

}
