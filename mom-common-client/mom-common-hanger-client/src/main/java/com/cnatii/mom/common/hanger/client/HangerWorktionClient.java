package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HangerWorktionClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂工位管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/worktion", contextId = "HangerWorktionClient", fallback = HangerWorktionClientFallback.class)
public interface HangerWorktionClient {

}
