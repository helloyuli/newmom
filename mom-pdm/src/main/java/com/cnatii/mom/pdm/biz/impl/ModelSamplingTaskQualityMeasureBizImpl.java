package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityMeasureBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskQualityMeasureDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasure;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
public class ModelSamplingTaskQualityMeasureBizImpl extends ServiceImpl<ModelSamplingTaskQualityMeasureDao, ModelSamplingTaskQualityMeasure> implements ModelSamplingTaskQualityMeasureBiz {

    private final ModelSamplingTaskQualityMeasureDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskQualityMeasureBizImpl(ModelSamplingTaskQualityMeasureDao dao) {
        this.dao = dao;
    }


    /**
     * 新增任务质检款式尺寸尺码表信息
     *
     * @param addModelSamplingTaskQualityMeasureDto 新增任务质检款式尺寸尺码表信息
     * @return 新增任务质检款式尺寸尺码表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskQualityMeasureAddDto addModelSamplingTaskQualityMeasureDto) {
        ModelSamplingTaskQualityMeasure info = ModelSamplingTaskQualityMeasureMapper.INSTANCE.addDto2Entity(addModelSamplingTaskQualityMeasureDto);
        if (addModelSamplingTaskQualityMeasureDto.getIsAutoFillSpecial() != null && addModelSamplingTaskQualityMeasureDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskQualityMeasureDto.getIsAutoFill() != null && addModelSamplingTaskQualityMeasureDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增任务质检款式尺寸尺码表信息
     *
     * @param addModelSamplingTaskQualityMeasureDtoList 批量新增任务质检款式尺寸尺码表信息
     * @return 批量新增任务质检款式尺寸尺码表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskQualityMeasureAddDto> addModelSamplingTaskQualityMeasureDtoList) {
        List<ModelSamplingTaskQualityMeasure> infoList = ModelSamplingTaskQualityMeasureMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskQualityMeasureDtoList);
        if (addModelSamplingTaskQualityMeasureDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskQualityMeasureDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskQualityMeasureDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskQualityMeasureDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskQualityMeasure info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新任务质检款式尺寸尺码表信息
     *
     * @param modifyModelSamplingTaskQualityMeasureDto 更新任务质检款式尺寸尺码表信息
     * @return 更新任务质检款式尺寸尺码表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskQualityMeasureModifyDto modifyModelSamplingTaskQualityMeasureDto) {
        ModelSamplingTaskQualityMeasure info = ModelSamplingTaskQualityMeasureMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskQualityMeasureDto);
        if (modifyModelSamplingTaskQualityMeasureDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskQualityMeasureDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskQualityMeasureDto.getIsAutoFill() != null && modifyModelSamplingTaskQualityMeasureDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskQualityMeasure> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskQualityMeasure::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除任务质检款式尺寸尺码表信息
     *
     * @param id 任务质检款式尺寸尺码表Id
     * @return 删除任务质检款式尺寸尺码表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskQualityMeasure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskQualityMeasure::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询任务质检款式尺寸尺码表 信息
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 任务质检款式尺寸尺码表 信息
     */
    @Override
    public ModelSamplingTaskQualityMeasure queryByModel(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto) {
        QueryWrapper<ModelSamplingTaskQualityMeasure> queryWrapper = buildQueryWrapper(queryModelSamplingTaskQualityMeasureDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据任务质检款式尺寸尺码表ID查询任务质检款式尺寸尺码表信息
     *
     * @param id 任务质检款式尺寸尺码表ID
     * @return 根据任务质检款式尺寸尺码表ID查询任务质检款式尺寸尺码表信息
     */
    @Override
    public ModelSamplingTaskQualityMeasure queryById(String id) {
        QueryWrapper<ModelSamplingTaskQualityMeasure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskQualityMeasure::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询任务质检款式尺寸尺码表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 任务质检款式尺寸尺码表列表
     */
    @Override
    public List<ModelSamplingTaskQualityMeasure> queryList(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto) {

        // 1、查询任务质检款式尺寸尺码表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskQualityMeasureDto));
    }


    /**
     * 分页查询任务质检款式尺寸尺码表列表
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 任务质检款式尺寸尺码表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskQualityMeasureViewDto> queryModelSamplingTaskQualityMeasurePage(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto) {
        if (queryModelSamplingTaskQualityMeasureDto.getIndex() != null && queryModelSamplingTaskQualityMeasureDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskQualityMeasureDto.getIndex(), queryModelSamplingTaskQualityMeasureDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询任务质检款式尺寸尺码表列表信息
        List<ModelSamplingTaskQualityMeasure> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskQualityMeasureDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskQualityMeasure> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskQualityMeasureMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询任务质检款式尺寸尺码表条件信息
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 查询任务质检款式尺寸尺码表条件
     */
    private QueryWrapper<ModelSamplingTaskQualityMeasure> buildQueryWrapper(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskQualityMeasureDto);
    }
}
