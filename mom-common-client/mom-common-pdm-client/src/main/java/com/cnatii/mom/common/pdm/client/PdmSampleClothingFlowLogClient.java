package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmSampleClothingFlowLogClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 样衣流向日志 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_sample_clothing_flow_log", contextId = "PdmSampleClothingFlowLogClient", fallback = PdmSampleClothingFlowLogClientFallback.class)
public interface PdmSampleClothingFlowLogClient {

}
