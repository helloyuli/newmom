package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.ModelPlushBasicSizeClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 款式基码充绒量表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_plush_basic_size", contextId = "ModelPlushBasicSizeClient", fallback = ModelPlushBasicSizeClientFallback.class)
public interface ModelPlushBasicSizeClient {

}
