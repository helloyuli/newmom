package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.YieldHourClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 时段产量汇总表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_yield_hour", contextId = "YieldHourClient", fallback = YieldHourClientFallback.class)
public interface YieldHourClient {

}
