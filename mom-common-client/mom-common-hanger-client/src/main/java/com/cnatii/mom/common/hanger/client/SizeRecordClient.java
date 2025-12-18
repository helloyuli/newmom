package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.SizeRecordClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 线外质检尺码记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_size_record", contextId = "SizeRecordClient", fallback = SizeRecordClientFallback.class)
public interface SizeRecordClient {

}
