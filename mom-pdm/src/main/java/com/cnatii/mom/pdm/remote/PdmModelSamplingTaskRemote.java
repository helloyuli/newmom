package com.cnatii.mom.pdm.remote;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * 类名称：款式打样任务表
 * <p>
 * 描述：pdm模型采样任务远程
 * 创建人: lifuhao
 * 创建时间: 2024/09/23 10:48:04
 */
@Slf4j
@RestController
@RequestMapping("/remote/pdm_model_sampling_task")
public class PdmModelSamplingTaskRemote {
    @Resource
    ModelSamplingTaskBiz modelSamplingTaskBiz;
    @Resource
    ModelSamplingTaskService modelSamplingTaskService;

    /**
     * 查询列表
     *
     * @param modelSamplingTaskQueryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<ModelSamplingTask> queryList(@RequestBody ModelSamplingTaskQueryDto modelSamplingTaskQueryDto) {
        return modelSamplingTaskBiz.queryList(modelSamplingTaskQueryDto);
    }

    /**
     * 批量删除
     *
     * @param idList
     * @return
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList) {

        return modelSamplingTaskService.batchDelete(idList);
    }

    /**
     * 批量更新
     *
     * @param modelSamplingTaskModifyDtos
     * @return
     */
    @PostMapping("/updateBatchById")
    public Boolean updateBatchById(@RequestBody List<ModelSamplingTaskModifyDto> modelSamplingTaskModifyDtos) {
        return modelSamplingTaskBiz.updateBatchById(ModelSamplingTaskMapper.INSTANCE.modifyDtoList2EntityList(modelSamplingTaskModifyDtos));
    }

    /**
     * 批量添加
     *
     * @param taskAddDto
     * @return
     */
    @PostMapping("/modelAddSyncTaskBatchAdd")
    public Boolean modelAddSyncTaskBatchAdd(@RequestBody ModelSamplingTaskAddDto taskAddDto) {
        return modelSamplingTaskService.modelAddSyncTaskBatchAdd(taskAddDto);
    }


    /**
     * 批量添加
     *
     * @param taskAddDtoList
     * @return
     */
    @PostMapping("/preJobConfirmSyncTaskBatchAdd")
    Boolean preJobConfirmSyncTaskBatchAdd(@RequestBody List<ModelSamplingTaskAddDto> taskAddDtoList){

       return modelSamplingTaskService.preJobConfirmSyncTaskBatchAdd(taskAddDtoList);
    }

    /**
     * 同步更新任务
     *
     * @param modifyDto 修改实体
     * @return Boolean
     */
    @PostMapping("/modelUpdateSyncTaskBatch")
    public Boolean modelUpdateSyncTaskBatch(@RequestBody ModelSamplingTaskModifyDto modifyDto) {

        return modelSamplingTaskService.modelUpdateSyncTaskBatch(modifyDto);
    }

}
