package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.crop.client.QualityTestProjectClient;
import com.cnatii.mom.common.crop.dto.query.QualityTestProjectQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.common.data.client.DataComponentClient;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.enums.crop.QualityTypeCode;
import com.cnatii.mom.common.hanger.dto.add.QualityInspectionReworkAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityInspectionReworkModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityInspectionReworkQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityInspectionReworkViewDto;
import com.cnatii.mom.hanger.biz.QualityInspectionReworkBiz;
import com.cnatii.mom.hanger.entity.QualityInspectionRework;
import com.cnatii.mom.hanger.mapper.QualityInspectionReworkMapper;
import com.cnatii.mom.hanger.service.QualityInspectionReworkService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 线外质检返工表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Service
public class QualityInspectionReworkServiceImpl implements QualityInspectionReworkService {

    @Resource
    private QualityInspectionReworkBiz biz;

    @Resource
    private DataComponentClient componentClient;

    @Resource
    private QualityTestProjectClient qualityTestProjectClient;

    /**
     * 添加记录
     *
     * @param addDto 添加dto
     */
    @Override
    public void add(QualityInspectionReworkAddDto addDto) {
        addDto.setPartCode(CollUtil.join(addDto.getPartCodeList(), ","));
        addDto.setDefectCode(CollUtil.join(addDto.getDefectCodeList(), ","));
        //写入中文
        List<DataComponentViewDto> componentList = componentClient.queryList(DataComponentQueryDto.builder().codeList(addDto.getPartCodeList()).build());
        if (CollUtil.isNotEmpty(componentList)) {
            addDto.setPartName(componentList.stream().map(DataComponentViewDto::getName).collect(Collectors.joining(",")));
        }
        List<QualityTestProjectViewDto> defectList = qualityTestProjectClient.queryListByCode(QualityTestProjectQueryDto.builder()
                .typeCode(QualityTypeCode.CROP_CHECK.getCode()).codeList(addDto.getDefectCodeList()).build());
        if (CollUtil.isNotEmpty(defectList)) {
            addDto.setDefectName(defectList.stream().map(QualityTestProjectViewDto::getName).collect(Collectors.joining(",")));
        }
        biz.add(addDto);
    }

    /**
     * 修改
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void modify(QualityInspectionReworkModifyDto modifyDto) {
        //获取当前记录
        QualityInspectionRework qualityInspectionRework = biz.queryById(modifyDto.getId());
        List<String> beforePartCodeList = List.of(qualityInspectionRework.getPartCode().split(","));
        List<String> beforeDefectCodeList = List.of(qualityInspectionRework.getDefectCode().split(","));
        if (!CollUtil.isEqualList(beforePartCodeList, modifyDto.getPartCodeList())) {
            List<DataComponentViewDto> componentList = componentClient.queryList(DataComponentQueryDto.builder().codeList(modifyDto.getPartCodeList()).build());
            if (CollUtil.isNotEmpty(componentList)) {
                modifyDto.setPartName(componentList.stream().map(DataComponentViewDto::getName).collect(Collectors.joining(",")));
            }
        }
        if (CollUtil.isEqualList(beforeDefectCodeList, modifyDto.getDefectCodeList())) {
            List<QualityTestProjectViewDto> defectList = qualityTestProjectClient.queryListByCode(QualityTestProjectQueryDto.builder()
                    .typeCode(QualityTypeCode.CROP_CHECK.getCode()).codeList(modifyDto.getDefectCodeList()).build());
            if (CollUtil.isNotEmpty(defectList)) {
                modifyDto.setDefectName(defectList.stream().map(QualityTestProjectViewDto::getName).collect(Collectors.joining(",")));
            }
        }

        if (modifyDto.getReworkQuantity() != 0) {
            modifyDto.setReworkQuantity(modifyDto.getReworkQuantity());
        }
        biz.update(modifyDto);
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link QualityInspectionReworkViewDto }>
     */
    @Override
    public List<QualityInspectionReworkViewDto> queryList(QualityInspectionReworkQueryDto queryDto) {
        List<QualityInspectionRework> reworks = biz.queryList(queryDto);
        return QualityInspectionReworkMapper.INSTANCE.entityList2ViewDtoList(reworks);
    }

    /**
     * 根据ID查询对应的质检返工详情
     *
     * @param id 本我
     * @return {@link QualityInspectionReworkViewDto }
     */
    @Override
    public QualityInspectionReworkViewDto queryById(String id) {
        QualityInspectionRework rework = biz.queryById(id);
        QualityInspectionReworkViewDto viewDto = QualityInspectionReworkMapper.INSTANCE.entity2ViewDto(rework);
        if (viewDto != null) {
            viewDto.setPartCodeList(List.of(viewDto.getPartCode().split(",")));
            viewDto.setDefectCodeList(List.of(viewDto.getDefectCode().split(",")));
        }
        return viewDto;
    }
}
