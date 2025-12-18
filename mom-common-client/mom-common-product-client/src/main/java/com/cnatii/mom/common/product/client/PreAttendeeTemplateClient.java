package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PreAttendeeTemplateClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员模板表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}",path = "/remote/product_pre_attendee_template", contextId = "PreAttendeeTemplateClient", fallback = PreAttendeeTemplateClientFallback.class)
public interface PreAttendeeTemplateClient {

}
