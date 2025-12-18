package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureDetailViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityMeasureDetailBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskQualityMeasureDetailDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasureDetail;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸详情表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
public class ModelSamplingTaskQualityMeasureDetailBizImpl extends ServiceImpl<ModelSamplingTaskQualityMeasureDetailDao, ModelSamplingTaskQualityMeasureDetail> implements ModelSamplingTaskQualityMeasureDetailBiz {

    private final ModelSamplingTaskQualityMeasureDetailDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskQualityMeasureDetailBizImpl(ModelSamplingTaskQualityMeasureDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增任务质检款式尺寸详情表信息
     *
     * @param addModelSamplingTaskQualityMeasureDetailDto 新增任务质检款式尺寸详情表信息
     * @return 新增任务质检款式尺寸详情表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskQualityMeasureDetailAddDto addModelSamplingTaskQualityMeasureDetailDto) {
        ModelSamplingTaskQualityMeasureDetail info = ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.addDto2Entity(addModelSamplingTaskQualityMeasureDetailDto);
        if (addModelSamplingTaskQualityMeasureDetailDto.getIsAutoFillSpecial() != null && addModelSamplingTaskQualityMeasureDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskQualityMeasureDetailDto.getIsAutoFill() != null && addModelSamplingTaskQualityMeasureDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setQualityMeasureId(StringUtils.defaultString(info.getQualityMeasureId()));
        info.setModelSizeGroupId(StringUtils.defaultString(info.getModelSizeGroupId()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setStandardSizeData(StringUtils.defaultString(info.getStandardSizeData()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));
        info.setActualSizeData(StringUtils.defaultString(info.getActualSizeData()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增任务质检款式尺寸详情表信息
     *
     * @param addModelSamplingTaskQualityMeasureDetailDtoList 批量新增任务质检款式尺寸详情表信息
     * @return 批量新增任务质检款式尺寸详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskQualityMeasureDetailAddDto> addModelSamplingTaskQualityMeasureDetailDtoList) {
        List<ModelSamplingTaskQualityMeasureDetail> infoList = ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskQualityMeasureDetailDtoList);
        if (addModelSamplingTaskQualityMeasureDetailDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskQualityMeasureDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskQualityMeasureDetailDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskQualityMeasureDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskQualityMeasureDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setQualityMeasureId(StringUtils.defaultString(info.getQualityMeasureId()));
            info.setModelSizeGroupId(StringUtils.defaultString(info.getModelSizeGroupId()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setStandardSizeData(StringUtils.defaultString(info.getStandardSizeData()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));
            info.setActualSizeData(StringUtils.defaultString(info.getActualSizeData()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新任务质检款式尺寸详情表信息
     *
     * @param modifyModelSamplingTaskQualityMeasureDetailDto 更新任务质检款式尺寸详情表信息
     * @return 更新任务质检款式尺寸详情表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskQualityMeasureDetailModifyDto modifyModelSamplingTaskQualityMeasureDetailDto) {
        ModelSamplingTaskQualityMeasureDetail info = ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskQualityMeasureDetailDto);
        if (modifyModelSamplingTaskQualityMeasureDetailDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskQualityMeasureDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskQualityMeasureDetailDto.getIsAutoFill() != null && modifyModelSamplingTaskQualityMeasureDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskQualityMeasureDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskQualityMeasureDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除任务质检款式尺寸详情表信息
     *
     * @param id 任务质检款式尺寸详情表Id
     * @return 删除任务质检款式尺寸详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskQualityMeasureDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskQualityMeasureDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询任务质检款式尺寸详情表 信息
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 任务质检款式尺寸详情表 信息
     */
    @Override
    public ModelSamplingTaskQualityMeasureDetail queryByModel(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto) {
        QueryWrapper<ModelSamplingTaskQualityMeasureDetail> queryWrapper = buildQueryWrapper(queryModelSamplingTaskQualityMeasureDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据任务质检款式尺寸详情表ID查询任务质检款式尺寸详情表信息
     *
     * @param id 任务质检款式尺寸详情表ID
     * @return 根据任务质检款式尺寸详情表ID查询任务质检款式尺寸详情表信息
     */
    @Override
    public ModelSamplingTaskQualityMeasureDetail queryById(String id) {
        QueryWrapper<ModelSamplingTaskQualityMeasureDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskQualityMeasureDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询任务质检款式尺寸详情表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 任务质检款式尺寸详情表列表
     */
    @Override
    public List<ModelSamplingTaskQualityMeasureDetail> queryList(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto) {

        // 1、查询任务质检款式尺寸详情表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskQualityMeasureDetailDto));
    }


    /**
     * 分页查询任务质检款式尺寸详情表列表
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 任务质检款式尺寸详情表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskQualityMeasureDetailViewDto> queryModelSamplingTaskQualityMeasureDetailPage(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto) {
        if (queryModelSamplingTaskQualityMeasureDetailDto.getIndex() != null && queryModelSamplingTaskQualityMeasureDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskQualityMeasureDetailDto.getIndex(), queryModelSamplingTaskQualityMeasureDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询任务质检款式尺寸详情表列表信息
        List<ModelSamplingTaskQualityMeasureDetail> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskQualityMeasureDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskQualityMeasureDetail> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询任务质检款式尺寸详情表条件信息
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 查询任务质检款式尺寸详情表条件
     */
    private QueryWrapper<ModelSamplingTaskQualityMeasureDetail> buildQueryWrapper(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskQualityMeasureDetailDto);
    }
}
