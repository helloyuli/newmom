package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelProcessLibModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.biz.ModelProcessLibBiz;
import com.cnatii.mom.product.dao.ModelProcessLibDao;
import com.cnatii.mom.product.entity.ModelProcessLib;
import com.cnatii.mom.product.mapper.ModelProcessLibMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式信息-工序表 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Service
public class ModelProcessLibBizImpl extends ServiceImpl<ModelProcessLibDao, ModelProcessLib> implements ModelProcessLibBiz {

    private final ModelProcessLibDao dao;

    @Autowired(required = false)
    public ModelProcessLibBizImpl(ModelProcessLibDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式信息-工序表信息
     *
     * @param addModelProcessLibDto 新增款式信息-工序表信息
     * @return 新增款式信息-工序表信息
     */
    @Override
    public Boolean add(ModelProcessLibAddDto addModelProcessLibDto) {
        ModelProcessLib info = ModelProcessLibMapper.INSTANCE.addDto2Entity(addModelProcessLibDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式信息-工序表信息
     *
     * @param addModelProcessLibDtoList 批量新增款式信息-工序表信息
     * @return 批量新增款式信息-工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelProcessLibAddDto> addModelProcessLibDtoList) {
        List<ModelProcessLib> infoList = ModelProcessLibMapper.INSTANCE.addDtoList2Entity(addModelProcessLibDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelProcessLib info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));

            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式信息-工序表信息
     *
     * @param modifyModelProcessLibDto 更新款式信息-工序表信息
     * @return 更新款式信息-工序表信息
     */
    @Override
    public Boolean update(ModelProcessLibModifyDto modifyModelProcessLibDto) {
        ModelProcessLib info = ModelProcessLibMapper.INSTANCE.modifyDto2Entity(modifyModelProcessLibDto);

        UpdateWrapper<ModelProcessLib> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelProcessLib::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式信息-工序表信息
     *
     * @param id 款式信息-工序表Id
     * @return 删除款式信息-工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelProcessLib> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelProcessLib::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式信息-工序表 信息
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 款式信息-工序表 信息
     */
    @Override
    public ModelProcessLib queryByModel(ModelProcessLibQueryDto queryModelProcessLibDto) {
        QueryWrapper<ModelProcessLib> queryWrapper = buildQueryWrapper(queryModelProcessLibDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式信息-工序表ID查询款式信息-工序表信息
     *
     * @param id 款式信息-工序表ID
     * @return 根据款式信息-工序表ID查询款式信息-工序表信息
     */
    @Override
    public ModelProcessLib queryById(String id) {
        QueryWrapper<ModelProcessLib> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelProcessLib::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式信息-工序表列表（不分页）
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 款式信息-工序表列表
     */
    @Override
    public List<ModelProcessLib> queryList(ModelProcessLibQueryDto queryModelProcessLibDto) {

        // 1、查询款式信息-工序表列表信息
        List<ModelProcessLib> processLibs = dao.selectList(buildQueryWrapper(queryModelProcessLibDto));
        // 获取款式下最新阶段的工序数据
        if (CollUtil.isNotEmpty(processLibs)) {
            // 获取最大的阶段
            ModelProcessLib modelProcessLib = processLibs.stream().filter(item -> item.getStage() != null).max(Comparator.comparing(ModelProcessLib::getStage)).orElse(null);
            if (modelProcessLib != null) {
                processLibs = processLibs.stream().filter(item -> modelProcessLib.getStage().equals(item.getStage())).collect(Collectors.toList());
            }
        }
        return processLibs;
    }


    /**
     * 分页查询款式信息-工序表列表
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 款式信息-工序表列表
     */
    @Override
    public PageInfo<ModelProcessLibViewDto> queryModelProcessLibPage(ModelProcessLibQueryDto queryModelProcessLibDto) {
        if (queryModelProcessLibDto.getIndex() != null && queryModelProcessLibDto.getSize() != null) {
            PageHelper.startPage(queryModelProcessLibDto.getIndex(), queryModelProcessLibDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式信息-工序表列表信息
        List<ModelProcessLib> infoList = dao.selectList(buildQueryWrapper(queryModelProcessLibDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelProcessLib> srcPageInfo = new PageInfo<>(infoList);

        return ModelProcessLibMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ModelProcessLib> dispatchList(String modelId, List<String> processLibIdList) {
        QueryWrapper<ModelProcessLib> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(modelId)) {
            queryWrapper.eq("model_id", modelId);
        }
        if (CollectionUtil.isNotEmpty(processLibIdList)) {
            queryWrapper.in("process_lib_id", processLibIdList);
        }
        queryWrapper.groupBy("model_id", "process_lib_id");
        queryWrapper.select("model_id", "process_lib_id");
        return dao.selectList(queryWrapper);
    }


    /**
     * 组装查询款式信息-工序表条件信息
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 查询款式信息-工序表条件
     */
    private QueryWrapper<ModelProcessLib> buildQueryWrapper(ModelProcessLibQueryDto queryModelProcessLibDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelProcessLibDto);
    }
}
