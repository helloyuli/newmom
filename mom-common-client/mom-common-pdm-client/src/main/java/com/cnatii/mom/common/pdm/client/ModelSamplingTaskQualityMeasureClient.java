package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.ModelSamplingTaskQualityMeasureClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_quality_measure", contextId = "ModelSamplingTaskQualityMeasureClient", fallback = ModelSamplingTaskQualityMeasureClientFallback.class)
public interface ModelSamplingTaskQualityMeasureClient {

}
