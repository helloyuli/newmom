package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.StatQuarterAnalysisAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatQuarterAnalysisModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatQuarterAnalysisQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatQuarterAnalysisViewDto;
import com.cnatii.mom.pdm.biz.StatQuarterAnalysisBiz;
import com.cnatii.mom.pdm.dao.StatQuarterAnalysisDao;
import com.cnatii.mom.pdm.entity.StatQuarterAnalysis;
import com.cnatii.mom.pdm.mapper.StatQuarterAnalysisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 季度数据分析中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Service
public class StatQuarterAnalysisBizImpl extends ServiceImpl<StatQuarterAnalysisDao, StatQuarterAnalysis> implements StatQuarterAnalysisBiz {

    private final StatQuarterAnalysisDao dao;

    @Autowired(required = false)
    public StatQuarterAnalysisBizImpl(StatQuarterAnalysisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增季度数据分析中间表信息
     *
     * @param addStatQuarterAnalysisDto 新增季度数据分析中间表信息
     * @return 新增季度数据分析中间表信息
     */
    @Override
    public Boolean add(StatQuarterAnalysisAddDto addStatQuarterAnalysisDto) {
        StatQuarterAnalysis info = StatQuarterAnalysisMapper.INSTANCE.addDto2Entity(addStatQuarterAnalysisDto);
        if (addStatQuarterAnalysisDto.getIsAutoFillSpecial() != null && addStatQuarterAnalysisDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setStageCode(StringUtils.defaultString(info.getStageCode()));
        info.setStageName(StringUtils.defaultString(info.getStageName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增季度数据分析中间表信息
     *
     * @param addStatQuarterAnalysisDtoList 批量新增季度数据分析中间表信息
     * @return 批量新增季度数据分析中间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StatQuarterAnalysisAddDto> addStatQuarterAnalysisDtoList) {
        List<StatQuarterAnalysis> infoList = StatQuarterAnalysisMapper.INSTANCE.addDtoList2Entity(addStatQuarterAnalysisDtoList);
        if (addStatQuarterAnalysisDtoList.get(0).getIsAutoFillSpecial() != null && addStatQuarterAnalysisDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (StatQuarterAnalysis info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setStageCode(StringUtils.defaultString(info.getStageCode()));
            info.setStageName(StringUtils.defaultString(info.getStageName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新季度数据分析中间表信息
     *
     * @param modifyStatQuarterAnalysisDto 更新季度数据分析中间表信息
     * @return 更新季度数据分析中间表信息
     */
    @Override
    public Boolean update(StatQuarterAnalysisModifyDto modifyStatQuarterAnalysisDto) {
        StatQuarterAnalysis info = StatQuarterAnalysisMapper.INSTANCE.modifyDto2Entity(modifyStatQuarterAnalysisDto);
        if (modifyStatQuarterAnalysisDto.getIsAutoFillSpecial() != null && modifyStatQuarterAnalysisDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StatQuarterAnalysis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StatQuarterAnalysis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除季度数据分析中间表信息
     *
     * @param id 季度数据分析中间表Id
     * @return 删除季度数据分析中间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StatQuarterAnalysis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatQuarterAnalysis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询季度数据分析中间表 信息
     *
     * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
     * @return 季度数据分析中间表 信息
     */
    @Override
    public StatQuarterAnalysis queryByModel(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto) {
        QueryWrapper<StatQuarterAnalysis> queryWrapper = buildQueryWrapper(queryStatQuarterAnalysisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据季度数据分析中间表ID查询季度数据分析中间表信息
     *
     * @param id 季度数据分析中间表ID
     * @return 根据季度数据分析中间表ID查询季度数据分析中间表信息
     */
    @Override
    public StatQuarterAnalysis queryById(String id) {
        QueryWrapper<StatQuarterAnalysis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatQuarterAnalysis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询季度数据分析中间表列表（不分页）
     *
     * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
     * @return 季度数据分析中间表列表
     */
    @Override
    public List<StatQuarterAnalysis> queryList(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto) {

        // 1、查询季度数据分析中间表列表信息
        return dao.selectList(buildQueryWrapper(queryStatQuarterAnalysisDto));
    }


    /**
     * 分页查询季度数据分析中间表列表
     *
     * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
     * @return 季度数据分析中间表列表
     */
    @Override
    public PageInfo<StatQuarterAnalysisViewDto> queryStatQuarterAnalysisPage(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto) {
        if (queryStatQuarterAnalysisDto.getIndex() != null && queryStatQuarterAnalysisDto.getSize() != null) {
            PageHelper.startPage(queryStatQuarterAnalysisDto.getIndex(), queryStatQuarterAnalysisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询季度数据分析中间表列表信息
        List<StatQuarterAnalysis> infoList = dao.selectList(buildQueryWrapper(queryStatQuarterAnalysisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StatQuarterAnalysis> srcPageInfo = new PageInfo<>(infoList);

        return StatQuarterAnalysisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询季度数据分析中间表条件信息
     *
     * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
     * @return 查询季度数据分析中间表条件
     */
    private QueryWrapper<StatQuarterAnalysis> buildQueryWrapper(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStatQuarterAnalysisDto);
    }
}
