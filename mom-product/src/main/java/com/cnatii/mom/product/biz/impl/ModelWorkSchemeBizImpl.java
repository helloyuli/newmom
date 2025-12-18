package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkSchemeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.cnatii.mom.product.biz.ModelWorkSchemeBiz;
import com.cnatii.mom.product.dao.ModelWorkSchemeDao;
import com.cnatii.mom.product.entity.ModelWorkScheme;
import com.cnatii.mom.product.mapper.ModelWorkSchemeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式-加工方案 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Service
public class ModelWorkSchemeBizImpl extends ServiceImpl<ModelWorkSchemeDao, ModelWorkScheme> implements ModelWorkSchemeBiz {

    private final ModelWorkSchemeDao dao;

    @Autowired(required = false)
    public ModelWorkSchemeBizImpl(ModelWorkSchemeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式-加工方案信息
     *
     * @param addModelWorkSchemeDto 新增款式-加工方案信息
     * @return 新增款式-加工方案信息
     */
    @Override
    public String add(ModelWorkSchemeAddDto addModelWorkSchemeDto) {
        ModelWorkScheme info = ModelWorkSchemeMapper.INSTANCE.addDto2Entity(addModelWorkSchemeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCorpNote(StringUtils.defaultString(info.getCorpNote()));
        return dao.insert(info) > 0 ? info.getId() : null;
    }


    /**
     * 批量新增款式-加工方案信息
     *
     * @param addModelWorkSchemeDtoList 批量新增款式-加工方案信息
     * @return 批量新增款式-加工方案信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelWorkSchemeAddDto> addModelWorkSchemeDtoList) {
        List<ModelWorkScheme> infoList = ModelWorkSchemeMapper.INSTANCE.addDtoList2Entity(addModelWorkSchemeDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelWorkScheme info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCorpNote(StringUtils.defaultString(info.getCorpNote()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式-加工方案信息
     *
     * @param modifyModelWorkSchemeDto 更新款式-加工方案信息
     * @return 更新款式-加工方案信息
     */
    @Override
    public Boolean update(ModelWorkSchemeModifyDto modifyModelWorkSchemeDto) {
        ModelWorkScheme info = ModelWorkSchemeMapper.INSTANCE.modifyDto2Entity(modifyModelWorkSchemeDto);

        UpdateWrapper<ModelWorkScheme> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelWorkScheme::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式-加工方案信息
     *
     * @param id 款式-加工方案Id
     * @return 删除款式-加工方案信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelWorkScheme> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkScheme::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式-加工方案 信息
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 款式-加工方案 信息
     */
    @Override
    public ModelWorkScheme queryByModel(ModelWorkSchemeQueryDto queryModelWorkSchemeDto) {
        QueryWrapper<ModelWorkScheme> queryWrapper = buildQueryWrapper(queryModelWorkSchemeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式-加工方案ID查询款式-加工方案信息
     *
     * @param id 款式-加工方案ID
     * @return 根据款式-加工方案ID查询款式-加工方案信息
     */
    @Override
    public ModelWorkScheme queryById(String id) {
        QueryWrapper<ModelWorkScheme> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkScheme::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式-加工方案列表（不分页）
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 款式-加工方案列表
     */
    @Override
    public List<ModelWorkScheme> queryList(ModelWorkSchemeQueryDto queryModelWorkSchemeDto) {

        // 1、查询款式-加工方案列表信息
        return dao.selectList(buildQueryWrapper(queryModelWorkSchemeDto));
    }


    /**
     * 分页查询款式-加工方案列表
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 款式-加工方案列表
     */
    @Override
    public PageInfo<ModelWorkSchemeViewDto> queryModelWorkSchemePage(ModelWorkSchemeQueryDto queryModelWorkSchemeDto) {
        if (queryModelWorkSchemeDto.getIndex() != null && queryModelWorkSchemeDto.getSize() != null) {
            PageHelper.startPage(queryModelWorkSchemeDto.getIndex(), queryModelWorkSchemeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式-加工方案列表信息
        List<ModelWorkScheme> infoList = dao.selectList(buildQueryWrapper(queryModelWorkSchemeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelWorkScheme> srcPageInfo = new PageInfo<>(infoList);

        return ModelWorkSchemeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ModelWorkScheme> selectModelCode(String modelCode) {
        QueryWrapper<ModelWorkScheme> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("DISTINCT model_id, model_code").likeRight("model_code", modelCode);
        List<ModelWorkScheme> modelWorkSchemes = dao.selectList(queryWrapper);
        return modelWorkSchemes;
    }


    /**
     * 组装查询款式-加工方案条件信息
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 查询款式-加工方案条件
     */
    private QueryWrapper<ModelWorkScheme> buildQueryWrapper(ModelWorkSchemeQueryDto queryModelWorkSchemeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelWorkSchemeDto);
    }
}
