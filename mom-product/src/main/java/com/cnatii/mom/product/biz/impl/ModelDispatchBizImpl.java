package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchViewDto;
import com.cnatii.mom.product.biz.ModelDispatchBiz;
import com.cnatii.mom.product.dao.ModelDispatchDao;
import com.cnatii.mom.product.entity.ModelDispatch;
import com.cnatii.mom.product.mapper.ModelDispatchMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式信息-派工 服务实现类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Service
public class ModelDispatchBizImpl extends ServiceImpl<ModelDispatchDao, ModelDispatch> implements ModelDispatchBiz {

    private final ModelDispatchDao dao;

    @Autowired(required = false)
    public ModelDispatchBizImpl(ModelDispatchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式信息-派工信息
     *
     * @param addModelDispatchDto 新增款式信息-派工信息
     * @return 新增款式信息-派工信息
     */
    @Override
    public Boolean add(ModelDispatchAddDto addModelDispatchDto) {
        ModelDispatch info = ModelDispatchMapper.INSTANCE.addDto2Entity(addModelDispatchDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
        info.setUserIds(StringUtils.defaultString(info.getUserIds()));
        info.setUserNames(StringUtils.defaultString(info.getUserNames()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式信息-派工信息
     *
     * @param addModelDispatchDtoList 批量新增款式信息-派工信息
     * @return 批量新增款式信息-派工信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelDispatchAddDto> addModelDispatchDtoList) {
        List<ModelDispatch> infoList = ModelDispatchMapper.INSTANCE.addDtoList2Entity(addModelDispatchDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelDispatch info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setProcessLibId(StringUtils.defaultString(info.getProcessLibId()));
            info.setUserIds(StringUtils.defaultString(info.getUserIds()));
            info.setUserNames(StringUtils.defaultString(info.getUserNames()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式信息-派工信息
     *
     * @param modifyModelDispatchDto 更新款式信息-派工信息
     * @return 更新款式信息-派工信息
     */
    @Override
    public Boolean update(ModelDispatchModifyDto modifyModelDispatchDto) {
        ModelDispatch info = ModelDispatchMapper.INSTANCE.modifyDto2Entity(modifyModelDispatchDto);

        UpdateWrapper<ModelDispatch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelDispatch::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式信息-派工信息
     *
     * @param id 款式信息-派工Id
     * @return 删除款式信息-派工信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelDispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDispatch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式信息-派工 信息
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 款式信息-派工 信息
     */
    @Override
    public ModelDispatch queryByModel(ModelDispatchQueryDto queryModelDispatchDto) {
        QueryWrapper<ModelDispatch> queryWrapper = buildQueryWrapper(queryModelDispatchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式信息-派工ID查询款式信息-派工信息
     *
     * @param id 款式信息-派工ID
     * @return 根据款式信息-派工ID查询款式信息-派工信息
     */
    @Override
    public ModelDispatch queryById(String id) {
        QueryWrapper<ModelDispatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDispatch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式信息-派工列表（不分页）
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 款式信息-派工列表
     */
    @Override
    public List<ModelDispatch> queryList(ModelDispatchQueryDto queryModelDispatchDto) {

        // 1、查询款式信息-派工列表信息
        return dao.selectList(buildQueryWrapper(queryModelDispatchDto));
    }


    /**
     * 分页查询款式信息-派工列表
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 款式信息-派工列表
     */
    @Override
    public PageInfo<ModelDispatchViewDto> queryModelDispatchPage(ModelDispatchQueryDto queryModelDispatchDto) {
        if (queryModelDispatchDto.getIndex() != null && queryModelDispatchDto.getSize() != null) {
            PageHelper.startPage(queryModelDispatchDto.getIndex(), queryModelDispatchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式信息-派工列表信息
        List<ModelDispatch> infoList = dao.selectList(buildQueryWrapper(queryModelDispatchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelDispatch> srcPageInfo = new PageInfo<>(infoList);

        return ModelDispatchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ModelDispatch> dispatchList(List<String> modelIdAllList, Boolean isDispatch) {
        QueryWrapper<ModelDispatch> queryWrapper = new QueryWrapper<>();
        if (CollectionUtil.isNotEmpty(modelIdAllList)) {
            queryWrapper.in("model_id", modelIdAllList);
        }
        if (Boolean.TRUE.equals(isDispatch)) {
            queryWrapper.ne("user_ids", "");
        }
        queryWrapper.groupBy("model_id");
        queryWrapper.select("model_id");
        return dao.selectList(queryWrapper);
    }

    @Override
    public Boolean batchDeleteByModelId(String modelId) {
        UpdateWrapper<ModelDispatch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelDispatch::getModelId, modelId).set(ModelDispatch::getDelFlag, 1);
        return dao.update(null, updateWrapper) > 0;
    }

    /**
     * 组装查询款式信息-派工条件信息
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 查询款式信息-派工条件
     */
    private QueryWrapper<ModelDispatch> buildQueryWrapper(ModelDispatchQueryDto queryModelDispatchDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelDispatchDto);
    }
}
