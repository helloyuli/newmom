package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.CarrierLogClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 吊挂衣架流水表信息 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_carrier_log", contextId = "CarrierLogClient", fallback = CarrierLogClientFallback.class)
public interface CarrierLogClient {

}
