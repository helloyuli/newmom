package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanMeetingClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 产前计划会议表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_meeting", contextId = "PrePlanMeetingClient", fallback = PrePlanMeetingClientFallback.class)
public interface PrePlanMeetingClient {

}
