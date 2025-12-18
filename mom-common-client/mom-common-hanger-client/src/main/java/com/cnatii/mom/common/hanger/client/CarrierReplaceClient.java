package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.CarrierReplaceClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 吊挂衣架更换表流水信息 服务类
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_carrier_replace", contextId = "CarrierReplaceClient", fallback = CarrierReplaceClientFallback.class)
public interface CarrierReplaceClient {

}
