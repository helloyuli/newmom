package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanMeetingWorkshopClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_meeting_workshop", contextId = "PrePlanMeetingWorkshopClient", fallback = PrePlanMeetingWorkshopClientFallback.class)
public interface PrePlanMeetingWorkshopClient {

}
