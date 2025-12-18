package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataProcessLibHisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工序库历史表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/processLibHis", contextId = "DataProcessLibHisClient", fallback = DataProcessLibHisClientFallback.class)
public interface DataProcessLibHisClient {

}
