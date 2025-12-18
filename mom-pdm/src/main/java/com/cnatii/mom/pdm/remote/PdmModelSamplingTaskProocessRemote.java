package com.cnatii.mom.pdm.remote;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskProocessAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskProocessMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式打样任务流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@RestController
@RequestMapping("/remote/pdm_model_sampling_task_proocess")
@RequiredArgsConstructor
public class PdmModelSamplingTaskProocessRemote {

    private final DataProcessConfigClient dataProcessConfigClient;
    private final ProductModelClient productModelClient;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    /**
     * 同步新增的流程配置到任务的流程配置
     * @param dataProocessConfigId
     */
    @PostMapping("/syncTaskProocess")
    void syncTaskProocess(@RequestParam("dataProocessConfigId") String dataProocessConfigId){
        //查询需要同步的数据
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().id(dataProocessConfigId).build());

        //查询待生产和装备中的任务，同步流程配置
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().samplingStatusList(Arrays.asList(SamplingTaskStatus.PREPARE.getCode(), SamplingTaskStatus.WAIT.getCode())).build());
        if (CollUtil.isNotEmpty(modelSamplingTasks)){

            List<String> taskIdList = new ArrayList<>();
            List<ModelSamplingTaskProocess> samplingTaskProocessList = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskIdList(modelSamplingTasks.stream().map(ModelSamplingTask::getId).toList()).dataProcessConfigId(dataProocessConfigId).build());
            if (CollUtil.isNotEmpty(samplingTaskProocessList)){
                taskIdList = samplingTaskProocessList.stream().map(ModelSamplingTaskProocess::getSampleingTaskId).toList();
            }

            //查询款式信息
            List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelSamplingTasks.stream().map(ModelSamplingTask::getModelId).toList()).build());
            //过滤款式映射关系
            Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                modelViewDtoMap = modelViewDtoList.stream().filter(i -> StrUtil.isNotBlank(i.getId())).collect(Collectors.toMap(ModelViewDto::getId, i -> i));
            }

            List<ModelSamplingTaskProocessAddDto> taskProocessAddDtos = new ArrayList<>(modelSamplingTasks.size() * processConfigViewDtos.size());
            for (ModelSamplingTask modelSamplingTask : modelSamplingTasks) {

                //从删除状态新增过来不用新增这边的数据
                if (CollUtil.isNotEmpty(taskIdList) && taskIdList.contains(modelSamplingTask.getId())) {
                    continue;
                }
                Map<String, ModelViewDto> finalLocalDateMap = modelViewDtoMap;
                List<ModelSamplingTaskProocessAddDto> proocessAddDtos = processConfigViewDtos.stream().map(m -> {
                    ModelSamplingTaskProocessAddDto proocessAddDto = BeanUtil.copyProperties(m, ModelSamplingTaskProocessAddDto.class);
                    proocessAddDto.setModelId(modelSamplingTask.getModelId());
                    proocessAddDto.setModelCode(modelSamplingTask.getModelCode());
                    proocessAddDto.setSampleingTaskId(modelSamplingTask.getId());
                    proocessAddDto.setDataProcessConfigId(m.getId());

                    if (finalLocalDateMap.containsKey(modelSamplingTask.getModelId())) {
                        ModelViewDto modelViewDto = finalLocalDateMap.get(modelSamplingTask.getModelId());
                        if (modelViewDto != null) {
                            proocessAddDto.setKnitWovenCode(modelViewDto.getKnitWovenDictionaryDetailCode());
                            proocessAddDto.setBusinessPieceId(modelViewDto.getBusinessPieceId());
                            proocessAddDto.setSeriesName(modelViewDto.getSeriesName());
                            LocalDate deliveryDate = modelViewDto.getDeliveryDate();
                            if (deliveryDate != null) {
                                if (m.getPlanBeginTime() != null) {
                                    proocessAddDto.setPlanBeginDateTime(deliveryDate.minusDays(m.getPlanBeginTime()));
                                }
                                if (m.getPlanFinishTime() != null) {
                                    proocessAddDto.setPlanFinishDateTime(deliveryDate.minusDays(m.getPlanFinishTime()));
                                }
                            }
                        }
                    }

                    proocessAddDto.setCreator(null);
                    proocessAddDto.setCreateName(null);
                    proocessAddDto.setUpdater(null);
                    proocessAddDto.setUpdateName(null);
                    proocessAddDto.setUpdateTime(null);
                    return proocessAddDto;
                }).toList();

                //添加数据
                taskProocessAddDtos.addAll(proocessAddDtos);
            }
            //批量新增任务流程配置数据
            modelSamplingTaskProocessBiz.batchAdd(taskProocessAddDtos);
        }

    }


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingTaskProocessViewDto }>
     * @author lifuhao
     * @date 2024/12/05 11:28:52
     */
    @PostMapping("/queryList")
    public List<ModelSamplingTaskProocessViewDto> queryList(@RequestBody ModelSamplingTaskProocessQueryDto queryDto){
        List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = modelSamplingTaskProocessBiz.queryList(queryDto);
        return ModelSamplingTaskProocessMapper.INSTANCE.entityList2ViewDtoList(modelSamplingTaskProocesses);
    }


    /**
     * 批量更新
     *
     * @param modelSamplingTaskProocessModifyDtoList 模型采样任务过程修改数据到列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/05 11:31:59
     */
    @PostMapping("/batchUpdate")
    public Boolean batchUpdate(@RequestBody List<ModelSamplingTaskProocessModifyDto> modelSamplingTaskProocessModifyDtoList){
        List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = ModelSamplingTaskProocessMapper.INSTANCE.modifyDtoList2Entity(modelSamplingTaskProocessModifyDtoList);
        return modelSamplingTaskProocessBiz.updateBatchById(modelSamplingTaskProocesses);
    }
}
