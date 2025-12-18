package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PreMeetingDetailsClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前会议记录-会议记录明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}",path = "/remote/product_pre_meeting_details", contextId = "PreMeetingDetailsClient", fallback = PreMeetingDetailsClientFallback.class)
public interface PreMeetingDetailsClient {

}
