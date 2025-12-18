package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.StatSewingProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatSewingProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatSewingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatSewingProgressViewDto;
import com.cnatii.mom.pdm.biz.StatSewingProgressBiz;
import com.cnatii.mom.pdm.dao.StatSewingProgressDao;
import com.cnatii.mom.pdm.entity.StatSewingProgress;
import com.cnatii.mom.pdm.mapper.StatSewingProgressMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 缝制进度中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Service
public class StatSewingProgressBizImpl extends ServiceImpl<StatSewingProgressDao, StatSewingProgress> implements StatSewingProgressBiz {

    private final StatSewingProgressDao dao;

    @Autowired(required = false)
    public StatSewingProgressBizImpl(StatSewingProgressDao dao) {
        this.dao = dao;
    }


    /**
     * 新增缝制进度中间表信息
     *
     * @param addStatSewingProgressDto 新增缝制进度中间表信息
     * @return 新增缝制进度中间表信息
     */
    @Override
    public Boolean add(StatSewingProgressAddDto addStatSewingProgressDto) {
        StatSewingProgress info = StatSewingProgressMapper.INSTANCE.addDto2Entity(addStatSewingProgressDto);
        if (addStatSewingProgressDto.getIsAutoFillSpecial() != null && addStatSewingProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
        info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));
        info.setPersonId(StringUtils.defaultString(info.getPersonId()));
        info.setPersonName(StringUtils.defaultString(info.getPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增缝制进度中间表信息
     *
     * @param addStatSewingProgressDtoList 批量新增缝制进度中间表信息
     * @return 批量新增缝制进度中间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StatSewingProgressAddDto> addStatSewingProgressDtoList) {
        List<StatSewingProgress> infoList = StatSewingProgressMapper.INSTANCE.addDtoList2Entity(addStatSewingProgressDtoList);
        if (addStatSewingProgressDtoList.get(0).getIsAutoFillSpecial() != null && addStatSewingProgressDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (StatSewingProgress info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
            info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));
            info.setPersonId(StringUtils.defaultString(info.getPersonId()));
            info.setPersonName(StringUtils.defaultString(info.getPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新缝制进度中间表信息
     *
     * @param modifyStatSewingProgressDto 更新缝制进度中间表信息
     * @return 更新缝制进度中间表信息
     */
    @Override
    public Boolean update(StatSewingProgressModifyDto modifyStatSewingProgressDto) {
        StatSewingProgress info = StatSewingProgressMapper.INSTANCE.modifyDto2Entity(modifyStatSewingProgressDto);
        if (modifyStatSewingProgressDto.getIsAutoFillSpecial() != null && modifyStatSewingProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StatSewingProgress> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StatSewingProgress::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除缝制进度中间表信息
     *
     * @param id 缝制进度中间表Id
     * @return 删除缝制进度中间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StatSewingProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatSewingProgress::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询缝制进度中间表 信息
     *
     * @param queryStatSewingProgressDto 查询缝制进度中间表dto
     * @return 缝制进度中间表 信息
     */
    @Override
    public StatSewingProgress queryByModel(StatSewingProgressQueryDto queryStatSewingProgressDto) {
        QueryWrapper<StatSewingProgress> queryWrapper = buildQueryWrapper(queryStatSewingProgressDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据缝制进度中间表ID查询缝制进度中间表信息
     *
     * @param id 缝制进度中间表ID
     * @return 根据缝制进度中间表ID查询缝制进度中间表信息
     */
    @Override
    public StatSewingProgress queryById(String id) {
        QueryWrapper<StatSewingProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatSewingProgress::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询缝制进度中间表列表（不分页）
     *
     * @param queryStatSewingProgressDto 查询缝制进度中间表dto
     * @return 缝制进度中间表列表
     */
    @Override
    public List<StatSewingProgress> queryList(StatSewingProgressQueryDto queryStatSewingProgressDto) {

        // 1、查询缝制进度中间表列表信息
        return dao.selectList(buildQueryWrapper(queryStatSewingProgressDto));
    }


    /**
     * 分页查询缝制进度中间表列表
     *
     * @param queryStatSewingProgressDto 查询缝制进度中间表dto
     * @return 缝制进度中间表列表
     */
    @Override
    public PageInfo<StatSewingProgressViewDto> queryStatSewingProgressPage(StatSewingProgressQueryDto queryStatSewingProgressDto) {
        if (queryStatSewingProgressDto.getIndex() != null && queryStatSewingProgressDto.getSize() != null) {
            PageHelper.startPage(queryStatSewingProgressDto.getIndex(), queryStatSewingProgressDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询缝制进度中间表列表信息
        List<StatSewingProgress> infoList = dao.selectList(buildQueryWrapper(queryStatSewingProgressDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StatSewingProgress> srcPageInfo = new PageInfo<>(infoList);

        return StatSewingProgressMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询缝制进度中间表条件信息
     *
     * @param queryStatSewingProgressDto 查询缝制进度中间表dto
     * @return 查询缝制进度中间表条件
     */
    private QueryWrapper<StatSewingProgress> buildQueryWrapper(StatSewingProgressQueryDto queryStatSewingProgressDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStatSewingProgressDto);
    }
}
