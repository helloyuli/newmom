package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelSamplingTaskClientFallback;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelSamplingTaskProocessClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 类名称：款式打样任务表
 * <p>
 * 描述：pdm模型采样任务客户端
 * 创建人: lifuhao
 * 创建时间: 2024/09/23 10:51:43
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_sampling_task", contextId = "PdmModelSamplingTaskClient", fallback = PdmModelSamplingTaskClientFallback.class)
public interface PdmModelSamplingTaskClient {
    /**
     * 查询列表
     *
     * @param modelSamplingTaskQueryDto 查询参数
     * @return
     */
    @PostMapping("/queryList")
    List<ModelSamplingTaskViewDto> queryList(@RequestBody ModelSamplingTaskQueryDto modelSamplingTaskQueryDto);

    /**
     * 批量删除
     *
     * @param idList
     * @return
     */
    @PostMapping("/batchDelete")
    Boolean batchDelete(@RequestBody List<String> idList);

    /**
     * 批量更新
     *
     * @param modelSamplingTaskModifyDtos
     * @return
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<ModelSamplingTaskModifyDto> modelSamplingTaskModifyDtos);

    /**
     * 批量添加
     *
     * @param taskAddDto
     * @return
     */
    @PostMapping("/modelAddSyncTaskBatchAdd")
    Boolean modelAddSyncTaskBatchAdd(@RequestBody ModelSamplingTaskAddDto taskAddDto);

    /**
     * 批量添加
     *
     * @param taskAddDtoList
     * @return
     */
    @PostMapping("/preJobConfirmSyncTaskBatchAdd")
    Boolean preJobConfirmSyncTaskBatchAdd(@RequestBody List<ModelSamplingTaskAddDto> taskAddDtoList);

    /**
     * 批量更新
     *
     * @param modifyDto
     * @return
     */
    @PostMapping("/modelUpdateSyncTaskBatch")
    Boolean modelUpdateSyncTaskBatch(@RequestBody ModelSamplingTaskModifyDto modifyDto);
}
