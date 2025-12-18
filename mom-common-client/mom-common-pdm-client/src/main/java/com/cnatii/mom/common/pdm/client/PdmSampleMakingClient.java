package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmSampleMakingClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 样衣打样管理 服务类
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdmSampleMaking", contextId = "PdmSampleMakingClient", fallback = PdmSampleMakingClientFallback.class)
public interface PdmSampleMakingClient {

}
