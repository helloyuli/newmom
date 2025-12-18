package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructBindClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_bind", contextId = "InstructBindClient", fallback = InstructBindClientFallback.class)
public interface InstructBindClient {

}
