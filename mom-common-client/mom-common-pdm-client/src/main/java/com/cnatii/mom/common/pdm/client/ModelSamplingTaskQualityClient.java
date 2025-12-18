package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.ModelSamplingTaskQualityClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_quality", contextId = "ModelSamplingTaskQualityClient", fallback = ModelSamplingTaskQualityClientFallback.class)
public interface ModelSamplingTaskQualityClient {

}
