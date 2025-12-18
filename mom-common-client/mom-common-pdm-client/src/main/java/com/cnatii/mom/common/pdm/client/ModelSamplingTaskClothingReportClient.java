package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.ModelSamplingTaskClothingReportClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检报工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_clothing_report", contextId = "ModelSamplingTaskClothingReportClient", fallback = ModelSamplingTaskClothingReportClientFallback.class)
public interface ModelSamplingTaskClothingReportClient {

}
