package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskAllocationModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskAllocationQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskAllocationBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskAllocationDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskAllocation;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskAllocationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式打样任务缝制分配 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelSamplingTaskAllocationBizImpl extends ServiceImpl<ModelSamplingTaskAllocationDao, ModelSamplingTaskAllocation> implements ModelSamplingTaskAllocationBiz {

    private final ModelSamplingTaskAllocationDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskAllocationBizImpl(ModelSamplingTaskAllocationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式打样任务缝制分配信息
     *
     * @param addModelSamplingTaskAllocationDto 新增款式打样任务缝制分配信息
     * @return 新增款式打样任务缝制分配信息
     */
    @Override
    public Boolean add(ModelSamplingTaskAllocationAddDto addModelSamplingTaskAllocationDto) {
        ModelSamplingTaskAllocation info = ModelSamplingTaskAllocationMapper.INSTANCE.addDto2Entity(addModelSamplingTaskAllocationDto);
        if (addModelSamplingTaskAllocationDto.getIsAutoFillSpecial() != null && addModelSamplingTaskAllocationDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskAllocationDto.getIsAutoFill() != null && addModelSamplingTaskAllocationDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
        info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式打样任务缝制分配信息
     *
     * @param addModelSamplingTaskAllocationDtoList 批量新增款式打样任务缝制分配信息
     * @return 批量新增款式打样任务缝制分配信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskAllocationAddDto> addModelSamplingTaskAllocationDtoList) {
        List<ModelSamplingTaskAllocation> infoList = ModelSamplingTaskAllocationMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskAllocationDtoList);
        if (addModelSamplingTaskAllocationDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskAllocationDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskAllocationDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskAllocationDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskAllocation info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
            info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式打样任务缝制分配信息
     *
     * @param modifyModelSamplingTaskAllocationDto 更新款式打样任务缝制分配信息
     * @return 更新款式打样任务缝制分配信息
     */
    @Override
    public Boolean update(ModelSamplingTaskAllocationModifyDto modifyModelSamplingTaskAllocationDto) {
        ModelSamplingTaskAllocation info = ModelSamplingTaskAllocationMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskAllocationDto);
        if (modifyModelSamplingTaskAllocationDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskAllocationDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskAllocationDto.getIsAutoFill() != null && modifyModelSamplingTaskAllocationDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskAllocation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskAllocation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式打样任务缝制分配信息
     *
     * @param id 款式打样任务缝制分配Id
     * @return 删除款式打样任务缝制分配信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskAllocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskAllocation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式打样任务缝制分配 信息
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配 信息
     */
    @Override
    public ModelSamplingTaskAllocation queryByModel(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto) {
        QueryWrapper<ModelSamplingTaskAllocation> queryWrapper = buildQueryWrapper(queryModelSamplingTaskAllocationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式打样任务缝制分配ID查询款式打样任务缝制分配信息
     *
     * @param id 款式打样任务缝制分配ID
     * @return 根据款式打样任务缝制分配ID查询款式打样任务缝制分配信息
     */
    @Override
    public ModelSamplingTaskAllocation queryById(String id) {
        QueryWrapper<ModelSamplingTaskAllocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskAllocation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式打样任务缝制分配列表（不分页）
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配列表
     */
    @Override
    public List<ModelSamplingTaskAllocation> queryList(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto) {

        // 1、查询款式打样任务缝制分配列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskAllocationDto));
    }


    /**
     * 分页查询款式打样任务缝制分配列表
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 款式打样任务缝制分配列表
     */
    @Override
    public PageInfo<ModelSamplingTaskAllocationViewDto> queryModelSamplingTaskAllocationPage(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto) {
        if (queryModelSamplingTaskAllocationDto.getIndex() != null && queryModelSamplingTaskAllocationDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskAllocationDto.getIndex(), queryModelSamplingTaskAllocationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式打样任务缝制分配列表信息
        List<ModelSamplingTaskAllocation> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskAllocationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskAllocation> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskAllocationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     *  查询打样任务缝制分配列表关联打样任务
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link ModelSamplingTaskAllocationViewDto }>
     */
    @Override
    public List<ModelSamplingTaskAllocationViewDto> querySampleSummaryList(ModelSamplingTaskAllocationQueryDto queryDto) {
        return dao.querySampleSummaryList(buildTaskWrapper(queryDto));
    }

    @Override
    public PageInfo<ModelSamplingTaskAllocationViewDto> queryTaskItemPage(ModelSamplingTaskAllocationQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<ModelSamplingTaskAllocationViewDto> infoList = dao.queryTaskItemList(buildSampleDetailsWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        return new PageInfo<>(infoList);
    }

    /**
     *  查询打样任务缝制分配列表关联打样任务详情
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link ModelSamplingTaskAllocationViewDto }>
     */
    @Override
    public List<ModelSamplingTaskAllocationViewDto> queryTaskItemList(ModelSamplingTaskAllocationQueryDto queryDto) {
        return dao.queryTaskItemList(buildSampleDetailsWrapper(queryDto));
    }

    /**
     *  构建查询打样任务缝制分配详情条件
     *
     * @param queryDto 查询参数
     * @return {@link QueryWrapper }<{@link ModelSamplingTaskAllocation }>
     */
    private QueryWrapper<ModelSamplingTaskAllocation> buildSampleDetailsWrapper(ModelSamplingTaskAllocationQueryDto queryDto) {
        QueryWrapper<ModelSamplingTaskAllocation> queryWrapper = getAllocationQueryWrapper(queryDto);
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getQuarterDictionaryDetailCodeList())) {
            queryWrapper.in("c.quarter_dictionary_detail_code", queryDto.getQuarterDictionaryDetailCodeList());
        }
        if (CollUtil.isNotEmpty(queryDto.getBrandIdList())) {
            queryWrapper.in("c.brand_id", queryDto.getBrandIdList());
        }

        if (CollUtil.isNotEmpty(queryDto.getStageDictionaryDetailCodeList())) {
            queryWrapper.in("c.stage_dictionary_detail_code", queryDto.getStageDictionaryDetailCodeList());
        }

        if (CollUtil.isNotEmpty(queryDto.getStyleClassifyNameList())) {
            queryWrapper.in("c.style_classify_name", queryDto.getStyleClassifyNameList());
        }

        if (queryDto.getSamplingStatus() != null) {
            queryWrapper.eq("c.sampling_status", queryDto.getSamplingStatus());
        }

        if (StrUtil.isNotBlank(queryDto.getColorName())) {
            queryWrapper.like("b.color_name", queryDto.getColorName());
        }

        return queryWrapper;
    }


    /**
     *  构建查询打样任务缝制分配条件
     *
     * @param queryDto 查询参数
     * @return {@link QueryWrapper }<{@link ModelSamplingTaskAllocation }>
     */
    private QueryWrapper<ModelSamplingTaskAllocation> buildTaskWrapper(ModelSamplingTaskAllocationQueryDto queryDto) {
        QueryWrapper<ModelSamplingTaskAllocation> queryWrapper = getAllocationQueryWrapper(queryDto);
        if (StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq("b.quarter_dictionary_detail_code", queryDto.getQuarterDictionaryDetailCode());
        }
        if (StrUtil.isNotBlank(queryDto.getBrandId())) {
            queryWrapper.eq("b.brand_id", queryDto.getBrandId());
        }
        if (StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())) {
            queryWrapper.eq("b.stage_dictionary_detail_code", queryDto.getStageDictionaryDetailCode());
        }
        queryWrapper.eq("b.del_flag", 0);
        return queryWrapper;
    }

    private QueryWrapper<ModelSamplingTaskAllocation> getAllocationQueryWrapper(ModelSamplingTaskAllocationQueryDto queryDto) {
        QueryWrapper<ModelSamplingTaskAllocation> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(queryDto.getWorkTeamId())) {
            queryWrapper.eq("a.work_team_id", queryDto.getWorkTeamId());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.like("a.model_code", queryDto.getModelCode());
        }

        if (CollUtil.isNotEmpty(queryDto.getSampleingTaskIdList())) {
            queryWrapper.in("a.sampleing_task_id", queryDto.getSampleingTaskIdList());
        }

        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", queryDto.getEndCreateTime());
        }
        return queryWrapper;
    }


    /**
     * 组装查询款式打样任务缝制分配条件信息
     *
     * @param queryModelSamplingTaskAllocationDto 查询款式打样任务缝制分配dto
     * @return 查询款式打样任务缝制分配条件
     */
    private QueryWrapper<ModelSamplingTaskAllocation> buildQueryWrapper(ModelSamplingTaskAllocationQueryDto queryModelSamplingTaskAllocationDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskAllocationDto);
    }
}
