package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelSamplingTaskProocessClientFallback;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task_proocess", contextId = "PdmModelSamplingTaskProocessClient", fallback = PdmModelSamplingTaskProocessClientFallback.class)
public interface PdmModelSamplingTaskProocessClient {

    /**
     * 同步新增的流程配置到任务的流程配置
     *
     * @param dataProocessConfigId
     */
    @PostMapping("/syncTaskProocess")
    void syncTaskProocess(@RequestParam("dataProocessConfigId") String dataProocessConfigId);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingTaskProocessViewDto }>
     * @author lifuhao
     * @date 2024/12/05 11:28:52
     */
    @PostMapping("/queryList")
    public List<ModelSamplingTaskProocessViewDto> queryList(@RequestBody ModelSamplingTaskProocessQueryDto queryDto);


    /**
     * 批量更新
     *
     * @param modelSamplingTaskProocessModifyDtoList 模型采样任务过程修改数据到列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/05 11:31:59
     */
    @PostMapping("/batchUpdate")
    public Boolean batchUpdate(@RequestBody List<ModelSamplingTaskProocessModifyDto> modelSamplingTaskProocessModifyDtoList);
}
