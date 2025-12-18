package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.cnatii.mom.product.biz.ModelComponentBiz;
import com.cnatii.mom.product.dao.ModelComponentDao;
import com.cnatii.mom.product.entity.ModelComponent;
import com.cnatii.mom.product.mapper.ModelComponentMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部件表 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Service
public class ModelComponentBizImpl extends ServiceImpl<ModelComponentDao, ModelComponent> implements ModelComponentBiz {

    private final ModelComponentDao dao;

    @Autowired(required = false)
    public ModelComponentBizImpl(ModelComponentDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基础信息-部件表信息
     *
     * @param addModelComponentDto 新增款式基础信息-部件表信息
     * @return 新增款式基础信息-部件表信息
     */
    @Override
    public Boolean add(ModelComponentAddDto addModelComponentDto) {
        ModelComponent info = ModelComponentMapper.INSTANCE.addDto2Entity(addModelComponentDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式基础信息-部件表信息
     *
     * @param addModelComponentDtoList 批量新增款式基础信息-部件表信息
     * @return 批量新增款式基础信息-部件表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelComponentAddDto> addModelComponentDtoList) {
        List<ModelComponent> infoList = ModelComponentMapper.INSTANCE.addDtoList2Entity(addModelComponentDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelComponent info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式基础信息-部件表信息
     *
     * @param modifyModelComponentDto 更新款式基础信息-部件表信息
     * @return 更新款式基础信息-部件表信息
     */
    @Override
    public Boolean update(ModelComponentModifyDto modifyModelComponentDto) {
        ModelComponent info = ModelComponentMapper.INSTANCE.modifyDto2Entity(modifyModelComponentDto);

        UpdateWrapper<ModelComponent> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelComponent::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基础信息-部件表信息
     *
     * @param id 款式基础信息-部件表Id
     * @return 删除款式基础信息-部件表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelComponent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelComponent::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基础信息-部件表 信息
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 款式基础信息-部件表 信息
     */
    @Override
    public ModelComponent queryByModel(ModelComponentQueryDto queryModelComponentDto) {
        QueryWrapper<ModelComponent> queryWrapper = buildQueryWrapper(queryModelComponentDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基础信息-部件表ID查询款式基础信息-部件表信息
     *
     * @param id 款式基础信息-部件表ID
     * @return 根据款式基础信息-部件表ID查询款式基础信息-部件表信息
     */
    @Override
    public ModelComponent queryById(String id) {
        QueryWrapper<ModelComponent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelComponent::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基础信息-部件表列表（不分页）
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 款式基础信息-部件表列表
     */
    @Override
    public List<ModelComponent> queryList(ModelComponentQueryDto queryModelComponentDto) {

        // 1、查询款式基础信息-部件表列表信息
        return dao.selectList(buildQueryWrapper(queryModelComponentDto));
    }


    /**
     * 分页查询款式基础信息-部件表列表
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 款式基础信息-部件表列表
     */
    @Override
    public PageInfo<ModelComponentViewDto> queryModelComponentPage(ModelComponentQueryDto queryModelComponentDto) {
        if (queryModelComponentDto.getIndex() != null && queryModelComponentDto.getSize() != null) {
            PageHelper.startPage(queryModelComponentDto.getIndex(), queryModelComponentDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基础信息-部件表列表信息
        List<ModelComponent> infoList = dao.selectList(buildQueryWrapper(queryModelComponentDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelComponent> srcPageInfo = new PageInfo<>(infoList);

        return ModelComponentMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式基础信息-部件表条件信息
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 查询款式基础信息-部件表条件
     */
    private QueryWrapper<ModelComponent> buildQueryWrapper(ModelComponentQueryDto queryModelComponentDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelComponentDto);
    }
}
