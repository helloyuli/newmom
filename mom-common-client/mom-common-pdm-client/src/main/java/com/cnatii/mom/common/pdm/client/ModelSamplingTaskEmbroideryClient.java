package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.ModelSamplingTaskEmbroideryClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 开发订单印绣花任务表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_embroidery", contextId = "ModelSamplingTaskEmbroideryClient", fallback = ModelSamplingTaskEmbroideryClientFallback.class)
public interface ModelSamplingTaskEmbroideryClient {

}
