package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanMeetingNotesClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 会议注意事项表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_meeting_notes", contextId = "PrePlanMeetingNotesClient", fallback = PrePlanMeetingNotesClientFallback.class)
public interface PrePlanMeetingNotesClient {

}
