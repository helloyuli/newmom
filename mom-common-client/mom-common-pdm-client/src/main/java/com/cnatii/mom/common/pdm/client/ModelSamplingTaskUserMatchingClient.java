package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.ModelSamplingTaskUserMatchingClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 打版任务用户匹配表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_user_matching", contextId = "ModelSamplingTaskUserMatchingClient", fallback = ModelSamplingTaskUserMatchingClientFallback.class)
public interface ModelSamplingTaskUserMatchingClient {

}
