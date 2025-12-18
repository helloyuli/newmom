package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmWorkFileClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 生产文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_work_file", contextId = "PdmWorkFileClient", fallback = PdmWorkFileClientFallback.class)
public interface PdmWorkFileClient {

}
