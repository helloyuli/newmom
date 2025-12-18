package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructBindDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_bind_detail", contextId = "InstructBindDetailClient", fallback = InstructBindDetailClientFallback.class)
public interface InstructBindDetailClient {

}
