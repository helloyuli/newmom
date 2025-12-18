package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;
import com.cnatii.mom.common.pdm.client.PdmModelSizeGroupClient;
import com.cnatii.mom.common.pdm.client.PdmModelSizeGroupDetailClient;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.biz.SizeRecordBiz;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.entity.SizeRecord;
import com.cnatii.mom.hanger.mapper.SizeRecordMapper;
import com.cnatii.mom.hanger.service.SizeRecordService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.rmi.server.ServerCloneException;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 线外质检尺码记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Service
public class SizeRecordServiceImpl implements SizeRecordService {

    @Resource
    private SizeRecordBiz biz;

    @Resource
    private PdmModelSizeGroupClient pdmModelSizeGroupClient;

    @Resource
    private PdmModelSizeGroupDetailClient pdmModelSizeGroupDetailClient;

    @Resource
    private DispatchBiz dispatchBiz;

    /**
     * 添加记录
     *
     * @param addDto 添加dto
     */
    @Override
    public void add(SizeRecordAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getPartList())) {
            throw new ServiceException("部位列表不能为空");
        }
        List<SizeRecord> sizeRecords = biz.queryList(SizeRecordQueryDto.builder().dispatchId(addDto.getDispatchId()).measures(addDto.getMeasures()).build());
        if (CollUtil.isNotEmpty(sizeRecords)) {
            biz.remove(new LambdaQueryWrapper<SizeRecord>().in(SizeRecord::getId, sizeRecords.stream().map(SizeRecord::getId).toList()));
        }
        for (SizeRecordAddDto sizeRecordAddDto : addDto.getPartList()) {
            sizeRecordAddDto.setMeasures(addDto.getMeasures());
            sizeRecordAddDto.setDispatchId(addDto.getDispatchId());
        }
        biz.batchAdd(addDto.getPartList());
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link SizeRecordViewDto }>
     */
    @Override
    public List<SizeRecordViewDto> queryList(SizeRecordQueryDto queryDto) {
        List<SizeRecord> sizeRecords = biz.queryList(queryDto);
        List<SizeRecordViewDto> viewDtoList = SizeRecordMapper.INSTANCE.entityList2ViewDtoList(sizeRecords);
        if (CollUtil.isEmpty(viewDtoList)) {
            //查询派工记录
            Dispatch dispatch = dispatchBiz.queryById(queryDto.getDispatchId());

            List<ModelSizeGroupDetailViewDto> sizeGroupDetail = pdmModelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().
                    modelId(dispatch.getModelId()).modelSize(queryDto.getMeasures()).build());
            if (CollUtil.isNotEmpty(sizeGroupDetail)) {
                List<String> sizeGroupId = sizeGroupDetail.stream().map(ModelSizeGroupDetailViewDto::getModelSizeGroupId).distinct().toList();
                List<ModelSizeGroupViewDto> groupList = pdmModelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().idList(sizeGroupId).build());
                if (CollUtil.isNotEmpty(groupList)) {
                    for (ModelSizeGroupViewDto modelSizeGroupViewDto : groupList) {
                        SizeRecordViewDto sizeRecordViewDto = new SizeRecordViewDto();
                        sizeRecordViewDto.setId(IdUtil.fastSimpleUUID());
                        sizeRecordViewDto.setMeasures(queryDto.getMeasures());
                        sizeRecordViewDto.setDispatchId(queryDto.getDispatchId());
                        sizeRecordViewDto.setPartName(modelSizeGroupViewDto.getPartName());
                        ModelSizeGroupDetailViewDto tmpDetail = sizeGroupDetail.stream().filter(i -> Objects.equals(i.getModelSizeGroupId(), modelSizeGroupViewDto.getId())).findFirst().orElse(null);
                        if (tmpDetail != null) {
                            sizeRecordViewDto.setRealDimension(new BigDecimal(tmpDetail.getSizeData()));
                        }
                        viewDtoList.add(sizeRecordViewDto);
                    }
                }
            }
        }
        return viewDtoList;
    }
}
