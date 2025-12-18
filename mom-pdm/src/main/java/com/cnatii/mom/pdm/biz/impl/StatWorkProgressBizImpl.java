package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.StatWorkProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatWorkProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatWorkProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatWorkProgressViewDto;
import com.cnatii.mom.pdm.biz.StatWorkProgressBiz;
import com.cnatii.mom.pdm.dao.StatWorkProgressDao;
import com.cnatii.mom.pdm.entity.StatWorkProgress;
import com.cnatii.mom.pdm.mapper.StatWorkProgressMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工作进度统计中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Service
public class StatWorkProgressBizImpl extends ServiceImpl<StatWorkProgressDao, StatWorkProgress> implements StatWorkProgressBiz {

    private final StatWorkProgressDao dao;

    @Autowired(required = false)
    public StatWorkProgressBizImpl(StatWorkProgressDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作进度统计中间表信息
     *
     * @param addStatWorkProgressDto 新增工作进度统计中间表信息
     * @return 新增工作进度统计中间表信息
     */
    @Override
    public Boolean add(StatWorkProgressAddDto addStatWorkProgressDto) {
        StatWorkProgress info = StatWorkProgressMapper.INSTANCE.addDto2Entity(addStatWorkProgressDto);
        if (addStatWorkProgressDto.getIsAutoFillSpecial() != null && addStatWorkProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPersonId(StringUtils.defaultString(info.getPersonId()));
        info.setPersonName(StringUtils.defaultString(info.getPersonName()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
        info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工作进度统计中间表信息
     *
     * @param addStatWorkProgressDtoList 批量新增工作进度统计中间表信息
     * @return 批量新增工作进度统计中间表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<StatWorkProgressAddDto> addStatWorkProgressDtoList) {
        List<StatWorkProgress> infoList = StatWorkProgressMapper.INSTANCE.addDtoList2Entity(addStatWorkProgressDtoList);
        if (addStatWorkProgressDtoList.get(0).getIsAutoFillSpecial() != null && addStatWorkProgressDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (StatWorkProgress info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPersonId(StringUtils.defaultString(info.getPersonId()));
            info.setPersonName(StringUtils.defaultString(info.getPersonName()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
            info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工作进度统计中间表信息
     *
     * @param modifyStatWorkProgressDto 更新工作进度统计中间表信息
     * @return 更新工作进度统计中间表信息
     */
    @Override
    public Boolean update(StatWorkProgressModifyDto modifyStatWorkProgressDto) {
        StatWorkProgress info = StatWorkProgressMapper.INSTANCE.modifyDto2Entity(modifyStatWorkProgressDto);
        if (modifyStatWorkProgressDto.getIsAutoFillSpecial() != null && modifyStatWorkProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<StatWorkProgress> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(StatWorkProgress::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工作进度统计中间表信息
     *
     * @param id 工作进度统计中间表Id
     * @return 删除工作进度统计中间表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<StatWorkProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatWorkProgress::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作进度统计中间表 信息
     *
     * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
     * @return 工作进度统计中间表 信息
     */
    @Override
    public StatWorkProgress queryByModel(StatWorkProgressQueryDto queryStatWorkProgressDto) {
        QueryWrapper<StatWorkProgress> queryWrapper = buildQueryWrapper(queryStatWorkProgressDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作进度统计中间表ID查询工作进度统计中间表信息
     *
     * @param id 工作进度统计中间表ID
     * @return 根据工作进度统计中间表ID查询工作进度统计中间表信息
     */
    @Override
    public StatWorkProgress queryById(String id) {
        QueryWrapper<StatWorkProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StatWorkProgress::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工作进度统计中间表列表（不分页）
     *
     * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
     * @return 工作进度统计中间表列表
     */
    @Override
    public List<StatWorkProgress> queryList(StatWorkProgressQueryDto queryStatWorkProgressDto) {

        // 1、查询工作进度统计中间表列表信息
        return dao.selectList(buildQueryWrapper(queryStatWorkProgressDto));
    }


    /**
     * 分页查询工作进度统计中间表列表
     *
     * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
     * @return 工作进度统计中间表列表
     */
    @Override
    public PageInfo<StatWorkProgressViewDto> queryStatWorkProgressPage(StatWorkProgressQueryDto queryStatWorkProgressDto) {
        if (queryStatWorkProgressDto.getIndex() != null && queryStatWorkProgressDto.getSize() != null) {
            PageHelper.startPage(queryStatWorkProgressDto.getIndex(), queryStatWorkProgressDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作进度统计中间表列表信息
        List<StatWorkProgress> infoList = dao.selectList(buildQueryWrapper(queryStatWorkProgressDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<StatWorkProgress> srcPageInfo = new PageInfo<>(infoList);

        return StatWorkProgressMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工作进度统计中间表条件信息
     *
     * @param queryStatWorkProgressDto 查询工作进度统计中间表dto
     * @return 查询工作进度统计中间表条件
     */
    private QueryWrapper<StatWorkProgress> buildQueryWrapper(StatWorkProgressQueryDto queryStatWorkProgressDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryStatWorkProgressDto);
    }
}
