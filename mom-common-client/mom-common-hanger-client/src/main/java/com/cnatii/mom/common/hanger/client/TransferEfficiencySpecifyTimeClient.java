package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.TransferEfficiencySpecifyTimeClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 转款效率指定时间表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_transfer_efficiency_specify_time", contextId = "TransferEfficiencySpecifyTimeClient", fallback = TransferEfficiencySpecifyTimeClientFallback.class)
public interface TransferEfficiencySpecifyTimeClient {

}
