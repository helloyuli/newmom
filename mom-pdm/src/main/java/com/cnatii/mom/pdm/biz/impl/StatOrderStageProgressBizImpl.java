package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.StatOrderStageProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatOrderStageProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatOrderStageProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatOrderStageProgressViewDto;
import com.cnatii.mom.pdm.biz.StatOrderStageProgressBiz;
import com.cnatii.mom.pdm.dao.StatOrderStageProgressDao;
import com.cnatii.mom.pdm.entity.StatOrderStageProgress;
import com.cnatii.mom.pdm.mapper.StatOrderStageProgressMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 订单阶段进度中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Service
public class StatOrderStageProgressBizImpl extends ServiceImpl<StatOrderStageProgressDao, StatOrderStageProgress> implements StatOrderStageProgressBiz {

    private final StatOrderStageProgressDao dao;

    @Autowired(required = false)
    public StatOrderStageProgressBizImpl(StatOrderStageProgressDao dao) {
        this.dao = dao;
    }


    /**
     * 新增订单阶段进度中间表信息
     *
     * @param addStatOrderStageProgressDto 新增订单阶段进度中间表信息
     * @return 新增订单阶段进度中间表信息
     */
    @Override
    public Boolean add(StatOrderStageProgressAddDto addStatOrderStageProgressDto) {
        StatOrderStageProgress info = StatOrderStageProgressMapper.INSTANCE.addDto2Entity(addStatOrderStageProgressDto);
        if (addStatOrderStageProgressDto.getIsAutoFillSpecial() != null && addStatOrderStageProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSamplingTaskId(StringUtils.defaultString(info.getSamplingTaskId()));
        info.setSamplingTaskNo(StringUtils.defaultString(info.getSamplingTaskNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setStageCode(StringUtils.defaultString(info.getStageCode()));
        info.setStageName(StringUtils.defaultString(info.getStageName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增订单阶段进度中间表信息
     *
     * @param addStatOrderStageProgressDtoList 批量新增订单阶段进度中间表信息
     * @return 批量新增订单阶段进度中间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StatOrderStageProgressAddDto> addStatOrderStageProgressDtoList) {
        List<StatOrderStageProgress> infoList = StatOrderStageProgressMapper.INSTANCE.addDtoList2Entity(addStatOrderStageProgressDtoList);
        if (addStatOrderStageProgressDtoList.get(0).getIsAutoFillSpecial() != null && addStatOrderStageProgressDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (StatOrderStageProgress info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSamplingTaskId(StringUtils.defaultString(info.getSamplingTaskId()));
            info.setSamplingTaskNo(StringUtils.defaultString(info.getSamplingTaskNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setStageCode(StringUtils.defaultString(info.getStageCode()));
            info.setStageName(StringUtils.defaultString(info.getStageName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新订单阶段进度中间表信息
     *
     * @param modifyStatOrderStageProgressDto 更新订单阶段进度中间表信息
     * @return 更新订单阶段进度中间表信息
     */
    @Override
    public Boolean update(StatOrderStageProgressModifyDto modifyStatOrderStageProgressDto) {
        StatOrderStageProgress info = StatOrderStageProgressMapper.INSTANCE.modifyDto2Entity(modifyStatOrderStageProgressDto);
        if (modifyStatOrderStageProgressDto.getIsAutoFillSpecial() != null && modifyStatOrderStageProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StatOrderStageProgress> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StatOrderStageProgress::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除订单阶段进度中间表信息
     *
     * @param id 订单阶段进度中间表Id
     * @return 删除订单阶段进度中间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StatOrderStageProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatOrderStageProgress::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询订单阶段进度中间表 信息
     *
     * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
     * @return 订单阶段进度中间表 信息
     */
    @Override
    public StatOrderStageProgress queryByModel(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto) {
        QueryWrapper<StatOrderStageProgress> queryWrapper = buildQueryWrapper(queryStatOrderStageProgressDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据订单阶段进度中间表ID查询订单阶段进度中间表信息
     *
     * @param id 订单阶段进度中间表ID
     * @return 根据订单阶段进度中间表ID查询订单阶段进度中间表信息
     */
    @Override
    public StatOrderStageProgress queryById(String id) {
        QueryWrapper<StatOrderStageProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatOrderStageProgress::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询订单阶段进度中间表列表（不分页）
     *
     * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
     * @return 订单阶段进度中间表列表
     */
    @Override
    public List<StatOrderStageProgress> queryList(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto) {

        // 1、查询订单阶段进度中间表列表信息
        return dao.selectList(buildQueryWrapper(queryStatOrderStageProgressDto));
    }


    /**
     * 分页查询订单阶段进度中间表列表
     *
     * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
     * @return 订单阶段进度中间表列表
     */
    @Override
    public PageInfo<StatOrderStageProgressViewDto> queryStatOrderStageProgressPage(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto) {
        if (queryStatOrderStageProgressDto.getIndex() != null && queryStatOrderStageProgressDto.getSize() != null) {
            PageHelper.startPage(queryStatOrderStageProgressDto.getIndex(), queryStatOrderStageProgressDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询订单阶段进度中间表列表信息
        List<StatOrderStageProgress> infoList = dao.selectList(buildQueryWrapper(queryStatOrderStageProgressDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StatOrderStageProgress> srcPageInfo = new PageInfo<>(infoList);

        return StatOrderStageProgressMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询订单阶段进度中间表条件信息
     *
     * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
     * @return 查询订单阶段进度中间表条件
     */
    private QueryWrapper<StatOrderStageProgress> buildQueryWrapper(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStatOrderStageProgressDto);
    }
}
