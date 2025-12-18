package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryBiz;
import com.cnatii.mom.pdm.dao.SeamingReportUserSummaryDao;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 缝制报工用户汇总表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Service
public class SeamingReportUserSummaryBizImpl extends ServiceImpl<SeamingReportUserSummaryDao, SeamingReportUserSummary> implements SeamingReportUserSummaryBiz {

    private final SeamingReportUserSummaryDao dao;

    @Autowired(required = false)
    public SeamingReportUserSummaryBizImpl(SeamingReportUserSummaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增缝制报工用户汇总表信息
     *
     * @param addSeamingReportUserSummaryDto 新增缝制报工用户汇总表信息
     * @return 新增缝制报工用户汇总表信息
     */
    @Override
    public Boolean add(SeamingReportUserSummaryAddDto addSeamingReportUserSummaryDto) {
        SeamingReportUserSummary info = SeamingReportUserSummaryMapper.INSTANCE.addDto2Entity(addSeamingReportUserSummaryDto);
        if (addSeamingReportUserSummaryDto.getIsAutoFillSpecial() != null && addSeamingReportUserSummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
        info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));
        info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
        info.setReportPersonWorkNo(StringUtils.defaultString(info.getReportPersonWorkNo()));
        info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增缝制报工用户汇总表信息
     *
     * @param addSeamingReportUserSummaryDtoList 批量新增缝制报工用户汇总表信息
     * @return 批量新增缝制报工用户汇总表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SeamingReportUserSummaryAddDto> addSeamingReportUserSummaryDtoList) {
        List<SeamingReportUserSummary> infoList = SeamingReportUserSummaryMapper.INSTANCE.addDtoList2Entity(addSeamingReportUserSummaryDtoList);
        if (!addSeamingReportUserSummaryDtoList.isEmpty() && addSeamingReportUserSummaryDtoList.get(0).getIsAutoFillSpecial() != null && addSeamingReportUserSummaryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (SeamingReportUserSummary info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
            info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));
            info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
            info.setReportPersonWorkNo(StringUtils.defaultString(info.getReportPersonWorkNo()));
            info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新缝制报工用户汇总表信息
     *
     * @param modifySeamingReportUserSummaryDto 更新缝制报工用户汇总表信息
     * @return 更新缝制报工用户汇总表信息
     */
    @Override
    public Boolean update(SeamingReportUserSummaryModifyDto modifySeamingReportUserSummaryDto) {
        SeamingReportUserSummary info = SeamingReportUserSummaryMapper.INSTANCE.modifyDto2Entity(modifySeamingReportUserSummaryDto);
        if (modifySeamingReportUserSummaryDto.getIsAutoFillSpecial() != null && modifySeamingReportUserSummaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SeamingReportUserSummary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SeamingReportUserSummary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除缝制报工用户汇总表信息
     *
     * @param id 缝制报工用户汇总表Id
     * @return 删除缝制报工用户汇总表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SeamingReportUserSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeamingReportUserSummary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询缝制报工用户汇总表 信息
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 缝制报工用户汇总表 信息
     */
    @Override
    public SeamingReportUserSummary queryByModel(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto) {
        QueryWrapper<SeamingReportUserSummary> queryWrapper = buildQueryWrapper(querySeamingReportUserSummaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据缝制报工用户汇总表ID查询缝制报工用户汇总表信息
     *
     * @param id 缝制报工用户汇总表ID
     * @return 根据缝制报工用户汇总表ID查询缝制报工用户汇总表信息
     */
    @Override
    public SeamingReportUserSummary queryById(String id) {
        QueryWrapper<SeamingReportUserSummary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeamingReportUserSummary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询缝制报工用户汇总表列表（不分页）
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 缝制报工用户汇总表列表
     */
    @Override
    public List<SeamingReportUserSummary> queryList(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto) {

        // 1、查询缝制报工用户汇总表列表信息
        return dao.selectList(buildQueryWrapper(querySeamingReportUserSummaryDto));
    }


    /**
     * 分页查询缝制报工用户汇总表列表
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 缝制报工用户汇总表列表
     */
    @Override
    public PageInfo<SeamingReportUserSummaryViewDto> querySeamingReportUserSummaryPage(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto) {
        if (querySeamingReportUserSummaryDto.getIndex() != null && querySeamingReportUserSummaryDto.getSize() != null) {
            PageHelper.startPage(querySeamingReportUserSummaryDto.getIndex(), querySeamingReportUserSummaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询缝制报工用户汇总表列表信息
        List<SeamingReportUserSummary> infoList = dao.selectList(buildQueryWrapper(querySeamingReportUserSummaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SeamingReportUserSummary> srcPageInfo = new PageInfo<>(infoList);

        return SeamingReportUserSummaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询缝制报工用户汇总表条件信息
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 查询缝制报工用户汇总表条件
     */
    private QueryWrapper<SeamingReportUserSummary> buildQueryWrapper(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySeamingReportUserSummaryDto);
    }
}