package com.cnatii.mom.common.lower.client;

import com.cnatii.mom.common.lower.client.fallback.LowerCodeTemplateClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 导入模板表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@FeignClient(value = "${application.lower.name}", path = "/mom_lower_code_template/${application.lower.version}", contextId = "LowerCodeTemplateClient", fallback = LowerCodeTemplateClientFallback.class)
public interface LowerCodeTemplateClient {

}
