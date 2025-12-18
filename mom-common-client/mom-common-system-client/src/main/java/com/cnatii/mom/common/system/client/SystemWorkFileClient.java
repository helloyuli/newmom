package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.client.fallback.SystemWorkFileClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 公共文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/system_work_file", contextId = "WorkFileClient", fallback = SystemWorkFileClientFallback.class)
public interface SystemWorkFileClient {

}
