package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.PatrolCheckBadClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_patrol_check_bad", contextId = "PatrolCheckBadClient", fallback = PatrolCheckBadClientFallback.class)
public interface PatrolCheckBadClient {

}
