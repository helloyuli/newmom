package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataProductFileClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/productFile", contextId = "DataProductFileClient", fallback = DataProductFileClientFallback.class)
public interface DataProductFileClient {

}
