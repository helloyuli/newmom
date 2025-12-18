package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.MessageConsumptionClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 消息消费表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/system_message_consumption", contextId = "MessageConsumptionClient", fallback = MessageConsumptionClientFallback.class)
public interface MessageConsumptionClient {

}
