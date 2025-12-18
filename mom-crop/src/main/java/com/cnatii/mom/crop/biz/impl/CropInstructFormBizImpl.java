package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.crop.biz.CropInstructFormBiz;
import com.cnatii.mom.crop.dao.CropInstructFormDao;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 裁剪任务单 服务实现类 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 服务实现类 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class CropInstructFormBizImpl extends ServiceImpl<CropInstructFormDao, CropInstructForm> implements CropInstructFormBiz {

    private final CropInstructFormDao dao;

    @Autowired(required = false)
    public CropInstructFormBizImpl(CropInstructFormDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪任务单信息
     *
     * @param addCropCropInstructFormDto 新增裁剪任务单信息
     * @return 新增裁剪任务单信息
     */
    @Override
    public Boolean add(CropInstructFormAddDto addCropCropInstructFormDto) {
        CropInstructForm info = InstructFormMapper.INSTANCE.addDto2Entity(addCropCropInstructFormDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setTaskNum(StringUtils.defaultString(info.getTaskNum()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setSpreaderId(StringUtils.defaultString(info.getSpreaderId()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setSpreaderName(StringUtils.defaultString(info.getSpreaderName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪任务单信息
     *
     * @param addCropCropInstructFormDtoList 批量新增裁剪任务单信息
     * @return 批量新增裁剪任务单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<Integer, List<CropInstructForm>> batchAdd(List<CropInstructFormAddDto> addCropCropInstructFormDtoList) {
        List<CropInstructForm> infoList = InstructFormMapper.INSTANCE.addDtoList2Entity(addCropCropInstructFormDtoList);

        int size = infoList.size();
        int count = 0;
        for (CropInstructForm info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setTaskNum(StringUtils.defaultString(info.getTaskNum()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setCropPlanTimesId(StringUtils.defaultString(info.getCropPlanTimesId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setSpreaderId(StringUtils.defaultString(info.getSpreaderId()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setSpreaderName(StringUtils.defaultString(info.getSpreaderName()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));

            count += dao.insert(info);
        }

        Map<Integer, List<CropInstructForm>> map = new HashMap<>();
        map.put(count, infoList);
        return map;
    }


    /**
     * 更新裁剪任务单信息
     *
     * @param modifyCropCropInstructFormDto 更新裁剪任务单信息
     * @return 更新裁剪任务单信息
     */
    @Override
    public Boolean update(CropInstructFormModifyDto modifyCropCropInstructFormDto) {
        CropInstructForm info = InstructFormMapper.INSTANCE.modifyDto2Entity(modifyCropCropInstructFormDto);

        UpdateWrapper<CropInstructForm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CropInstructForm::getId, info.getId());
        if (modifyCropCropInstructFormDto.getCropStatus() != null && modifyCropCropInstructFormDto.getCropStatus().equals(CropStatus.WAITCROP.getValue())) {
            updateWrapper.set("crop_reality_start_time", null);
            updateWrapper.set("crop_reality_end_time", null);
        }
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪任务单信息
     *
     * @param id 裁剪任务单Id
     * @return 删除裁剪任务单信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CropInstructForm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropInstructForm::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪任务单 信息
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单 信息
     */
    @Override
    public CropInstructForm queryByModel(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        QueryWrapper<CropInstructForm> queryWrapper = buildQueryWrapper(queryCropCropInstructFormDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪任务单ID查询裁剪任务单信息
     *
     * @param id 裁剪任务单ID
     * @return 根据裁剪任务单ID查询裁剪任务单信息
     */
    @Override
    public CropInstructForm queryById(String id) {
        QueryWrapper<CropInstructForm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropInstructForm::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪任务单列表（不分页）
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单列表
     */
    @Override
    public List<CropInstructForm> queryList(CropInstructFormQueryDto queryCropCropInstructFormDto) {

        // 1、查询裁剪任务单列表信息
        return dao.selectList(buildQueryWrapper(queryCropCropInstructFormDto));
    }

    /**
     * 分页查询裁剪任务单列表
     *
     * @param queryCropCropInstructFormDto 查询裁剪任务单dto
     * @return 裁剪任务单列表
     */
    @Override
    public PageInfo<CropInstructFormViewDto> queryCropInstructFormPage(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        if (queryCropCropInstructFormDto.getIndex() != null && queryCropCropInstructFormDto.getSize() != null) {
            PageHelper.startPage(queryCropCropInstructFormDto.getIndex(), queryCropCropInstructFormDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询裁剪任务单列表信息
        List<CropInstructForm> infoList = dao.selectList(buildQueryWrapper(queryCropCropInstructFormDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        PageInfo<CropInstructForm> srcPageInfo = new PageInfo<>(infoList);

        return InstructFormMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<CropInstructForm> queryListSpreader(CropInstructFormQueryDto queryCropCropInstructFormDto) {
        return dao.selectList(buildQueryWrapper(queryCropCropInstructFormDto));
    }

    /**
     * 查询所有的床次 给分包报工使用
     *
     * @return
     */
    @Override
    public PageInfo<InstructFormRelationViewDto> queryBedNumGroup(InstructFormRelationQueryDto queryDto) {

        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询裁剪任务单列表信息

        List<InstructFormRelationViewDto> formRelationViewDtos = dao.queryBedNumGroup(queryDto);

        if (CollUtil.isEmpty(formRelationViewDtos)) {
            return null;
        }
        PageInfo<InstructFormRelationViewDto> srcPageInfo = new PageInfo<>(formRelationViewDtos);


        return srcPageInfo;
    }

    @Override
    public PageInfo<InstructFormRelationViewDto> queryBedNumGroupNew(InstructFormRelationQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        // 1、查询裁剪任务单列表信息

        List<InstructFormRelationViewDto> formRelationViewDtos = dao.queryBedNumGroupNew(queryDto);

        if (CollUtil.isEmpty(formRelationViewDtos)) {
            return null;
        }
        PageInfo<InstructFormRelationViewDto> srcPageInfo = new PageInfo<>(formRelationViewDtos);


        return srcPageInfo;
    }

    @Override
    public List<InstructFormRelationViewDto> queryInstructFormList(InstructFormRelationQueryDto queryDto) {
        return dao.queryBedNumGroupNew(queryDto);
    }
    /**
     * 组装查询裁剪任务单条件信息
     *
     * @param queryCropInstructFormDto 查询裁剪任务单dto
     * @return 查询裁剪任务单条件
     */
    private QueryWrapper<CropInstructForm> buildQueryWrapper(CropInstructFormQueryDto queryCropInstructFormDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryCropInstructFormDto);
    }

}
