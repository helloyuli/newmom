package com.cnatii.mom.report.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.client.ProductModelPartClient;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.common.report.dto.add.MatingStatisticPartOperateAddDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticPartOperateViewDto;
import com.cnatii.mom.report.biz.MatingStatisticPartOperateBiz;
import com.cnatii.mom.report.entity.MatingStatisticPartOperate;
import com.cnatii.mom.report.mapper.MatingStatisticPartOperateMapper;
import com.cnatii.mom.report.service.MatingStatisticPartOperateService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 报工记录配套裁片参与表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@Service
public class MatingStatisticPartOperateServiceImpl implements MatingStatisticPartOperateService {

    @Resource
    private ProductModelPartClient modelPartClient;

    @Resource
    private MatingStatisticPartOperateBiz biz;

    @Override
    public List<MatingStatisticPartOperateViewDto> queryPartOperateStatusList(MatingStatisticPartOperateQueryDto queryDto) {

        String modelId = queryDto.getModelId();

        if (StrUtil.isBlank(modelId)){
            throw new ServiceException("款式必填");
        }

        List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelPartViewDtoList)){
            throw new ServiceException("没有裁片数据");
        }

        MatingStatisticPartOperateQueryDto operateQueryDto = MatingStatisticPartOperateQueryDto.builder()
                .eqModelId(modelId)
                .build();
        List<MatingStatisticPartOperate> partOperates = biz.queryList(operateQueryDto);
        Map<String, MatingStatisticPartOperate> partOperateStatusMap = new HashMap<>();
        if (CollUtil.isNotEmpty(partOperates)){
            partOperateStatusMap = partOperates.stream().collect(Collectors.toMap(MatingStatisticPartOperate::getModelPartId,Function.identity()));
        }

        List<MatingStatisticPartOperateViewDto> operateArrayList = new ArrayList<>();
        for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {

            MatingStatisticPartOperateViewDto partOperateViewDto = MatingStatisticPartOperateViewDto.builder().build();


            partOperateViewDto.setModelId(modelId);
            partOperateViewDto.setModelPartId(modelPartViewDto.getId());
            partOperateViewDto.setModelPartName(modelPartViewDto.getPartName());

            MatingStatisticPartOperate partOperate = partOperateStatusMap.get(modelPartViewDto.getId());
            if (partOperate != null){
                partOperateViewDto.setId(partOperate.getId());
                partOperateViewDto.setUseStatus(partOperate.getUseStatus());
            }else {
                partOperateViewDto.setUseStatus(0);
            }

            operateArrayList.add(partOperateViewDto);
        }

        return operateArrayList;
    }

    @Override
    public Boolean savePartOperate(MatingStatisticPartOperateAddDto addDto) {
        String modelId = addDto.getModelId();
        //先删除之前的
        List<MatingStatisticPartOperate> matingStatisticPartOperates = biz.queryList(MatingStatisticPartOperateQueryDto.builder().eqModelId(modelId).build());
        if (CollUtil.isNotEmpty(matingStatisticPartOperates)){
            List<String> matingStatisticPartOperateIdList = matingStatisticPartOperates.stream().map(MatingStatisticPartOperate::getId).toList();
            biz.removeBatchByIds(matingStatisticPartOperateIdList);
        }

        //
        List<String> modelPartIdList = addDto.getModelPartIdList();
        ModelPartQueryDto partQueryDto = ModelPartQueryDto.builder().modelId(modelId).build();
        if (CollUtil.isNotEmpty(modelPartIdList) && modelPartIdList.size() > 0){
            partQueryDto.setIdList(modelPartIdList);

            List<ModelPartViewDto> modelPartViewDtoList = modelPartClient.queryList(partQueryDto);
            if (CollUtil.isEmpty(modelPartViewDtoList)){
                throw new ServiceException("没有裁片数据");
            }
            List<MatingStatisticPartOperateAddDto> partOperateAddDtos = new ArrayList<>(modelPartViewDtoList.size());
            for (ModelPartViewDto modelPartViewDto : modelPartViewDtoList) {
                MatingStatisticPartOperateAddDto partOperateAddDto = MatingStatisticPartOperateAddDto.builder().build();
                partOperateAddDto.setModelId(modelId);
                partOperateAddDto.setModelPartId(modelPartViewDto.getId());
                partOperateAddDto.setModelPartName(modelPartViewDto.getPartName());
                partOperateAddDto.setUseStatus(BooleanEnum.YES.getCode().intValue());

                partOperateAddDtos.add(partOperateAddDto);
            }

            biz.batchAdd(partOperateAddDtos);
        }

        return true;
    }

}
