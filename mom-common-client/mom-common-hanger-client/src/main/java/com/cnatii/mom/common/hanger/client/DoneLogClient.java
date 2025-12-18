package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.DoneLogClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂完工流水表信息 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_done_log", contextId = "DoneLogClient", fallback = DoneLogClientFallback.class)
public interface DoneLogClient {

}
