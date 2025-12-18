package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InstructSettingOrderClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工作指令单裁款式国家订单 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_instruct_setting_order", contextId = "InstructSettingOrderClient", fallback = InstructSettingOrderClientFallback.class)
public interface InstructSettingOrderClient {

}
