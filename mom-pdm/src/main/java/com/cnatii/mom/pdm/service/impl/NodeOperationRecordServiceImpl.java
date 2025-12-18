package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.ProcessType;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.NodeOperationRecordQueryDto;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.biz.NodeOperationRecordBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.entity.NodeOperationRecord;
import com.cnatii.mom.pdm.service.NodeOperationRecordService;
import com.cnatii.mom.pdm.vo.query.NodeOperationRecordQueryVo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 打样任务-色组节点操作记录 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@Service
@RequiredArgsConstructor
public class NodeOperationRecordServiceImpl implements NodeOperationRecordService {

    private final NodeOperationRecordBiz biz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private DataProcessConfigClient dataProcessConfigClient;
    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/02/11 11:02:17
     */
    @Override
    public Boolean add(NodeOperationRecordAddDto addDto) {

        if (StrUtil.isNotBlank(addDto.getCurrentProcessNode()) && StrUtil.isNotBlank(addDto.getSampleingTaskId())){
            List<ModelSamplingTaskProocess> modelSamplingTaskProocesses = modelSamplingTaskProocessBiz
                    .queryList(ModelSamplingTaskProocessQueryDto.builder().sampleingTaskId(addDto.getSampleingTaskId())
                    .dataProcessConfigId(addDto.getCurrentProcessNode()).build());
            if (CollUtil.isNotEmpty(modelSamplingTaskProocesses)){
                addDto.setTaskProocessId(modelSamplingTaskProocesses.get(0).getId());
            }
        }
        addDto.setCompletionTime(LocalDateTime.now());
        biz.add(addDto);

        return true;
    }



    @Override
    public List<JSONObject> queryWaitColorList(NodeOperationRecordQueryVo queryVo) {

        //字段判断
        if (StrUtil.isBlank(queryVo.getModelId()) || StrUtil.isBlank(queryVo.getSampleingTaskId())){
            throw new ServiceException("款主键:modelId,任务主键:sampleingTaskId不能为空");
        }
        if (StrUtil.isBlank(queryVo.getDataProcessConfigId())  && queryVo.getFabricOrAccessoriesStatus() == null){
            throw new ServiceException("流程主键:dataProcessConfigId,面辅料状态:fabricOrAccessoriesStatus不能同时为空");
        }


        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(queryVo.getSampleingTaskId());

        //校验并查询打样配置流程主键
        String dataProcessConfigId = getDataProcessConfigId(queryVo);
        if (StrUtil.isBlank(dataProcessConfigId)) {
            return null;
        }

        //查询
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelId(modelSamplingTask.getModelId()).build());
        if (CollUtil.isEmpty(modelColourGroupViewDtos)){
            throw new ServiceException("查询不到货号信息");
        }


        //获取已经确认的货号
        List<NodeOperationRecord> nodeOperationRecords = biz.queryList(NodeOperationRecordQueryDto
                .builder()
                .sampleingTaskId(queryVo.getSampleingTaskId())
                .taskProocessId(dataProcessConfigId)
                .build());

        List<String> colorGroupIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(nodeOperationRecords)){
            colorGroupIdList.addAll(nodeOperationRecords.stream().map(NodeOperationRecord::getColorGroupId).distinct().toList());
        }

        List<JSONObject> waitColorList = new ArrayList<>();
        for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtos) {
            //如果对应流程已确认过的货号,不做处理
            if (colorGroupIdList.contains(modelColourGroupViewDto.getId())){
                continue;
            }

            //新增勾选剩余货号流程
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("colorGroupId", modelColourGroupViewDto.getId());
            jsonObject.put("colourArticleNo", modelColourGroupViewDto.getColourArticleNo());
            jsonObject.put("colorGroupName", modelColourGroupViewDto.getColourDetails());
            jsonObject.put("sampleingTaskId", queryVo.getSampleingTaskId());
            jsonObject.put("dataProcessConfigId", dataProcessConfigId);
            waitColorList.add(jsonObject);
        }

        return waitColorList;
    }

    private String getDataProcessConfigId(NodeOperationRecordQueryVo queryVo) {
        String dataProcessConfigId = queryVo.getDataProcessConfigId();
        if (StrUtil.isNotBlank(queryVo.getDataProcessConfigId())){
            List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder().id(queryVo.getDataProcessConfigId()).build());
            if (CollUtil.isEmpty(processConfigViewDtos)){
                throw new ServiceException("查询不到流程信息");
            }
            //校验是否是面料收货与辅料收货，如果不是不需要查询货号套装
            ProcessConfigViewDto processConfigViewDto = processConfigViewDtos.get(0);
            if (!"面料收货".equals(processConfigViewDto.getProcessName())){
                return null;
            }
            dataProcessConfigId = processConfigViewDto.getId();
        }

        if (queryVo.getFabricOrAccessoriesStatus() != null){
            if (queryVo.getFabricOrAccessoriesStatus()){
                //查询辅料
                List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder()
                        .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                        .processName("辅料收货").build());
                if (CollUtil.isEmpty(processConfigViewDtos)){
                    throw new ServiceException("查询不到流程信息");
                }
                dataProcessConfigId = processConfigViewDtos.get(0).getId();
            }else {
                //查询面料
                List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto.builder()
                        .processType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue())
                        .processName("面料收货").build());
                if (CollUtil.isEmpty(processConfigViewDtos)){
                    throw new ServiceException("查询不到流程信息");
                }
                dataProcessConfigId = processConfigViewDtos.get(0).getId();
            }
        }
        return dataProcessConfigId;
    }
}
