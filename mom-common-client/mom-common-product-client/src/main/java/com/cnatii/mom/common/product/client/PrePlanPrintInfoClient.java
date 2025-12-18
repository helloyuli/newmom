package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanPrintInfoClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 产前计划-印绣花信息 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_print_info", contextId = "PrePlanPrintInfoClient", fallback = PrePlanPrintInfoClientFallback.class)
public interface PrePlanPrintInfoClient {

}
