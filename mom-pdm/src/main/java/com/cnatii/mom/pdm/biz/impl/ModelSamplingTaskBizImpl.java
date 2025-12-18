package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式打样任务表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelSamplingTaskBizImpl extends ServiceImpl<ModelSamplingTaskDao, ModelSamplingTask> implements ModelSamplingTaskBiz {

    private final ModelSamplingTaskDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskBizImpl(ModelSamplingTaskDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式打样任务表信息
     *
     * @param addModelSamplingTaskDto 新增款式打样任务表信息
     * @return 新增款式打样任务表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskAddDto addModelSamplingTaskDto) {
        ModelSamplingTask info = ModelSamplingTaskMapper.INSTANCE.addDto2Entity(addModelSamplingTaskDto);
        if (addModelSamplingTaskDto.getIsAutoFillSpecial() != null && addModelSamplingTaskDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskDto.getIsAutoFill() != null && addModelSamplingTaskDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSamplingTaskNo(StringUtils.defaultString(info.getSamplingTaskNo()));
        info.setCurrentProcessNode(StringUtils.defaultString(info.getCurrentProcessNode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式打样任务表信息
     *
     * @param addModelSamplingTaskDtoList 批量新增款式打样任务表信息
     * @return 批量新增款式打样任务表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskAddDto> addModelSamplingTaskDtoList) {
        List<ModelSamplingTask> infoList = ModelSamplingTaskMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskDtoList);
        if (addModelSamplingTaskDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTask info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSamplingTaskNo(StringUtils.defaultString(info.getSamplingTaskNo()));
            info.setCurrentProcessNode(StringUtils.defaultString(info.getCurrentProcessNode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式打样任务表信息
     *
     * @param modifyModelSamplingTaskDto 更新款式打样任务表信息
     * @return 更新款式打样任务表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskModifyDto modifyModelSamplingTaskDto) {
        ModelSamplingTask info = ModelSamplingTaskMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskDto);
        if (modifyModelSamplingTaskDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskDto.getIsAutoFill() != null && modifyModelSamplingTaskDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTask> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTask::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式打样任务表信息
     *
     * @param id 款式打样任务表Id
     * @return 删除款式打样任务表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTask::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        QueryWrapper<ModelSamplingTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModelSamplingTask::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式打样任务表 信息
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 款式打样任务表 信息
     */
    @Override
    public ModelSamplingTask queryByModel(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {
        QueryWrapper<ModelSamplingTask> queryWrapper = buildQueryWrapper(queryModelSamplingTaskDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式打样任务表ID查询款式打样任务表信息
     *
     * @param id 款式打样任务表ID
     * @return 根据款式打样任务表ID查询款式打样任务表信息
     */
    @Override
    public ModelSamplingTask queryById(String id) {
        QueryWrapper<ModelSamplingTask> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTask::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式打样任务表列表（不分页）
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 款式打样任务表列表
     */
    @Override
    public List<ModelSamplingTask> queryList(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {

        // 1、查询款式打样任务表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskDto));
    }

    /**
     * 分页查询进度追踪信息
     *
     * @param queryModelSamplingTaskDto 分页查询进度追踪信息
     * @return 分页查询进度追踪信息
     */
    @Override
    public PageInfo<ModelSamplingTaskViewDto> queryProgressTracking(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {
        if (queryModelSamplingTaskDto.getIndex() != null && queryModelSamplingTaskDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskDto.getIndex(), queryModelSamplingTaskDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式打样任务表列表信息
        List<ModelSamplingTaskViewDto> infoList = dao.queryProgressTracking(queryModelSamplingTaskDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }

    /**
     * 查询进度跟踪列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingTaskViewDto }>
     */
    @Override
    public List<ModelSamplingTaskViewDto> queryProgressTrackingList(ModelSamplingTaskQueryDto queryDto) {
        // 1、查询款式打样任务表列表信息
        List<ModelSamplingTaskViewDto> infoList = dao.queryProgressTracking(queryDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return infoList;
    }


    /**
     * 分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 款式打样任务表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskViewDto> queryModelSamplingTaskPage(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {
        if (queryModelSamplingTaskDto.getIndex() != null && queryModelSamplingTaskDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskDto.getIndex(), queryModelSamplingTaskDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式打样任务表列表信息
        List<ModelSamplingTask> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTask> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totoalCount(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {

        return dao.totoalCount(queryModelSamplingTaskDto);
    }

    @Override
    public PageInfo<ModelSamplingTaskViewDto> queryProcessCompleteTaskPage(ModelSamplingTaskQueryDto samplingTaskQueryDto) {

        if (samplingTaskQueryDto.getIndex() != null && samplingTaskQueryDto.getSize() != null) {
            PageHelper.startPage(samplingTaskQueryDto.getIndex(), samplingTaskQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式打样任务表列表信息
        List<ModelSamplingTaskViewDto> infoList = dao.queryProcessCompleteTaskList(samplingTaskQueryDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskViewDto> srcPageInfo = new PageInfo<>(infoList);

        return srcPageInfo;
    }


    /**
     * 组装查询款式打样任务表条件信息
     *
     * @param queryModelSamplingTaskDto 查询款式打样任务表dto
     * @return 查询款式打样任务表条件
     */
    private QueryWrapper<ModelSamplingTask> buildQueryWrapper(ModelSamplingTaskQueryDto queryModelSamplingTaskDto) {
        QueryWrapper<ModelSamplingTask> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskDto);
        if (queryModelSamplingTaskDto.getLikeModelCode()!= null){
            queryWrapper.like("model_code", queryModelSamplingTaskDto.getLikeModelCode());
        }

        if (queryModelSamplingTaskDto.getIsNotBankCurrentProcessNode() != null && queryModelSamplingTaskDto.getIsNotBankCurrentProcessNode()){
            queryWrapper.ne("current_process_node", "");
        }
        return queryWrapper;
    }
}
