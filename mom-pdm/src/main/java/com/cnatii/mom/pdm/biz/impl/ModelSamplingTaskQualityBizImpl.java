package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskQualityDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQuality;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
public class ModelSamplingTaskQualityBizImpl extends ServiceImpl<ModelSamplingTaskQualityDao, ModelSamplingTaskQuality> implements ModelSamplingTaskQualityBiz {

    private final ModelSamplingTaskQualityDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskQualityBizImpl(ModelSamplingTaskQualityDao dao) {
        this.dao = dao;
    }


    /**
     * 新增打样管理样衣质检返工表信息
     *
     * @param addModelSamplingTaskQualityDto 新增打样管理样衣质检返工表信息
     * @return 新增打样管理样衣质检返工表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskQualityAddDto addModelSamplingTaskQualityDto) {
        ModelSamplingTaskQuality info = ModelSamplingTaskQualityMapper.INSTANCE.addDto2Entity(addModelSamplingTaskQualityDto);
        if (addModelSamplingTaskQualityDto.getIsAutoFillSpecial() != null && addModelSamplingTaskQualityDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskQualityDto.getIsAutoFill() != null && addModelSamplingTaskQualityDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setDefectName(StringUtils.defaultString(info.getDefectName()));
        info.setDefectCode(StringUtils.defaultString(info.getDefectCode()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增打样管理样衣质检返工表信息
     *
     * @param addModelSamplingTaskQualityDtoList 批量新增打样管理样衣质检返工表信息
     * @return 批量新增打样管理样衣质检返工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskQualityAddDto> addModelSamplingTaskQualityDtoList) {
        List<ModelSamplingTaskQuality> infoList = ModelSamplingTaskQualityMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskQualityDtoList);
        if (addModelSamplingTaskQualityDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskQualityDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskQualityDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskQualityDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskQuality info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setDefectName(StringUtils.defaultString(info.getDefectName()));
            info.setDefectCode(StringUtils.defaultString(info.getDefectCode()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新打样管理样衣质检返工表信息
     *
     * @param modifyModelSamplingTaskQualityDto 更新打样管理样衣质检返工表信息
     * @return 更新打样管理样衣质检返工表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskQualityModifyDto modifyModelSamplingTaskQualityDto) {
        ModelSamplingTaskQuality info = ModelSamplingTaskQualityMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskQualityDto);
        if (modifyModelSamplingTaskQualityDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskQualityDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskQualityDto.getIsAutoFill() != null && modifyModelSamplingTaskQualityDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskQuality> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskQuality::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除打样管理样衣质检返工表信息
     *
     * @param id 打样管理样衣质检返工表Id
     * @return 删除打样管理样衣质检返工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskQuality> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskQuality::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询打样管理样衣质检返工表 信息
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 打样管理样衣质检返工表 信息
     */
    @Override
    public ModelSamplingTaskQuality queryByModel(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto) {
        QueryWrapper<ModelSamplingTaskQuality> queryWrapper = buildQueryWrapper(queryModelSamplingTaskQualityDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据打样管理样衣质检返工表ID查询打样管理样衣质检返工表信息
     *
     * @param id 打样管理样衣质检返工表ID
     * @return 根据打样管理样衣质检返工表ID查询打样管理样衣质检返工表信息
     */
    @Override
    public ModelSamplingTaskQuality queryById(String id) {
        QueryWrapper<ModelSamplingTaskQuality> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskQuality::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询打样管理样衣质检返工表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 打样管理样衣质检返工表列表
     */
    @Override
    public List<ModelSamplingTaskQuality> queryList(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto) {

        // 1、查询打样管理样衣质检返工表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskQualityDto));
    }


    /**
     * 分页查询打样管理样衣质检返工表列表
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 打样管理样衣质检返工表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskQualityViewDto> queryModelSamplingTaskQualityPage(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto) {
        if (queryModelSamplingTaskQualityDto.getIndex() != null && queryModelSamplingTaskQualityDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskQualityDto.getIndex(), queryModelSamplingTaskQualityDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询打样管理样衣质检返工表列表信息
        List<ModelSamplingTaskQuality> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskQualityDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskQuality> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskQualityMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  分页查询打样管理样衣质检返工疵点表列表
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link ModelSamplingTaskQualityViewDto }>
     */
    @Override
    public PageInfo<ModelSamplingTaskQualityViewDto> queryQualityDefectPage(ModelSamplingTaskQualityQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询打样管理样衣质检返工表列表信息
        List<ModelSamplingTaskQuality> infoList = dao.queryQualityDefectPage(buildQueryDefectWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskQuality> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskQualityMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询打样管理样衣质检返工表条件信息
     *
     * @param qualityQueryDto 查询打样管理样衣质检返工表dto
     * @return 查询打样管理样衣质检返工表条件
     */
    private QueryWrapper<ModelSamplingTaskQuality> buildQueryDefectWrapper(ModelSamplingTaskQualityQueryDto qualityQueryDto) {
        QueryWrapper<ModelSamplingTaskQuality> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(qualityQueryDto.getStyleClassifyName())) {
            queryWrapper.eq("b.style_classify_name", qualityQueryDto.getStyleClassifyName());
        }
        if (StrUtil.isNotBlank(qualityQueryDto.getBrandId())) {
            queryWrapper.eq("b.brand_id", qualityQueryDto.getBrandId());
        }
        if (StrUtil.isNotBlank(qualityQueryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("b.quarter_dictionary_detail_code", qualityQueryDto.getQuarterDictionaryDetailCode());
        }
        if (StrUtil.isNotBlank(qualityQueryDto.getStageDictionaryDetailCode())) {
            queryWrapper.eq("b.stage_dictionary_detail_code", qualityQueryDto.getStageDictionaryDetailCode());
        }
        if (StrUtil.isNotBlank(qualityQueryDto.getLikeCreateName())) {
            queryWrapper.like("a.create_name", qualityQueryDto.getLikeCreateName());
        }
        if (StrUtil.isNotBlank(qualityQueryDto.getLikeModelCode())) {
            queryWrapper.like("a.model_code", qualityQueryDto.getLikeModelCode());
        }
        return queryWrapper;
    }


    /**
     * 组装查询打样管理样衣质检返工表条件信息
     *
     * @param queryModelSamplingTaskQualityDto 查询打样管理样衣质检返工表dto
     * @return 查询打样管理样衣质检返工表条件
     */
    private QueryWrapper<ModelSamplingTaskQuality> buildQueryWrapper(ModelSamplingTaskQualityQueryDto queryModelSamplingTaskQualityDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskQualityDto);
    }
}
