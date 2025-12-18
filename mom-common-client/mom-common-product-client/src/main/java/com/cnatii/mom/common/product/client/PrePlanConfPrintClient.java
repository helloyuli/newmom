package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanConfPrintClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 产前任务-菲票表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_conf_print", contextId = "PrePlanConfPrintClient", fallback = PrePlanConfPrintClientFallback.class)
public interface PrePlanConfPrintClient {

}
