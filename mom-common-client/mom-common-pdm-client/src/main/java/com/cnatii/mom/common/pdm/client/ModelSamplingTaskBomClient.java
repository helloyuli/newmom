package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.fallback.ModelSamplingTaskBomClientFallback;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 开发订单打样物料数据 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@FeignClient(value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_bom", contextId = "ModelSamplingTaskBomClient", fallback = ModelSamplingTaskBomClientFallback.class)
public interface ModelSamplingTaskBomClient {

    @PostMapping("/syncTaskBom")
    Boolean syncTaskBom(@RequestBody ModelSamplingTaskBomModifyDto modifyDto);
}
