package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PreMeetingParticipantsClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_meeting_participants", contextId = "PreMeetingParticipantsClient", fallback = PreMeetingParticipantsClientFallback.class)
public interface PreMeetingParticipantsClient {

}
