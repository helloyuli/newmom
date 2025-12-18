package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanConfJobClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 产前计划-当前计划任务表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_conf_job", contextId = "PrePlanConfJobClient", fallback = PrePlanConfJobClientFallback.class)
public interface PrePlanConfJobClient {

}
