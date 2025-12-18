package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.DispatchProcessPersonClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 派工工序员工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_dispatch_process_person", contextId = "DispatchProcessPersonClient", fallback = DispatchProcessPersonClientFallback.class)
public interface DispatchProcessPersonClient {

}
