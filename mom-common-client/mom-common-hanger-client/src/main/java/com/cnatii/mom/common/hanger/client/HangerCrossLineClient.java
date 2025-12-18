package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerCrossLineClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂跨线配置 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/crossLine", contextId = "HangerCrossLineClient", fallback = HangerCrossLineClientFallback.class)
public interface HangerCrossLineClient {

}
