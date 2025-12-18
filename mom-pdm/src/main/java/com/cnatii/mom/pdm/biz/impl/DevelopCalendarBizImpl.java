package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.DevelopCalendarAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopCalendarModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopCalendarViewDto;
import com.cnatii.mom.pdm.biz.DevelopCalendarBiz;
import com.cnatii.mom.pdm.dao.DevelopCalendarDao;
import com.cnatii.mom.pdm.entity.DevelopCalendar;
import com.cnatii.mom.pdm.mapper.DevelopCalendarMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 开发日历 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
public class DevelopCalendarBizImpl extends ServiceImpl<DevelopCalendarDao, DevelopCalendar> implements DevelopCalendarBiz {

    private final DevelopCalendarDao dao;

    @Autowired(required = false)
    public DevelopCalendarBizImpl(DevelopCalendarDao dao) {
        this.dao = dao;
    }


    /**
     * 新增开发日历信息
     *
     * @param addDevelopCalendarDto 新增开发日历信息
     * @return 新增开发日历信息
     */
    @Override
    public Boolean add(DevelopCalendarAddDto addDevelopCalendarDto) {
        DevelopCalendar info = DevelopCalendarMapper.INSTANCE.addDto2Entity(addDevelopCalendarDto);
        if (addDevelopCalendarDto.getIsAutoFillSpecial() != null && addDevelopCalendarDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDevelopCalendarDto.getIsAutoFill() != null && addDevelopCalendarDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDataCalendarSettingId(StringUtils.defaultString(info.getDataCalendarSettingId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发日历信息
     *
     * @param addDevelopCalendarDtoList 批量新增开发日历信息
     * @return 批量新增开发日历信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DevelopCalendarAddDto> addDevelopCalendarDtoList) {
        List<DevelopCalendar> infoList = DevelopCalendarMapper.INSTANCE.addDtoList2Entity(addDevelopCalendarDtoList);
        if (addDevelopCalendarDtoList.get(0).getIsAutoFill() != null && addDevelopCalendarDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDevelopCalendarDtoList.get(0).getIsAutoFillSpecial() != null && addDevelopCalendarDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DevelopCalendar info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDataCalendarSettingId(StringUtils.defaultString(info.getDataCalendarSettingId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发日历信息
     *
     * @param modifyDevelopCalendarDto 更新开发日历信息
     * @return 更新开发日历信息
     */
    @Override
    public Boolean update(DevelopCalendarModifyDto modifyDevelopCalendarDto) {
        DevelopCalendar info = DevelopCalendarMapper.INSTANCE.modifyDto2Entity(modifyDevelopCalendarDto);
        if (modifyDevelopCalendarDto.getIsAutoFillSpecial() != null && modifyDevelopCalendarDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDevelopCalendarDto.getIsAutoFill() != null && modifyDevelopCalendarDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DevelopCalendar> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DevelopCalendar::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除开发日历信息
     *
     * @param id 开发日历Id
     * @return 删除开发日历信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DevelopCalendar> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevelopCalendar::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发日历 信息
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 开发日历 信息
     */
    @Override
    public DevelopCalendar queryByModel(DevelopCalendarQueryDto queryDevelopCalendarDto) {
        QueryWrapper<DevelopCalendar> queryWrapper = buildQueryWrapper(queryDevelopCalendarDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发日历ID查询开发日历信息
     *
     * @param id 开发日历ID
     * @return 根据开发日历ID查询开发日历信息
     */
    @Override
    public DevelopCalendar queryById(String id) {
        QueryWrapper<DevelopCalendar> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevelopCalendar::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发日历列表（不分页）
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 开发日历列表
     */
    @Override
    public List<DevelopCalendar> queryList(DevelopCalendarQueryDto queryDevelopCalendarDto) {

        // 1、查询开发日历列表信息
        return dao.selectList(buildQueryWrapper(queryDevelopCalendarDto));
    }


    /**
     * 分页查询开发日历列表
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 开发日历列表
     */
    @Override
    public PageInfo<DevelopCalendarViewDto> queryDevelopCalendarPage(DevelopCalendarQueryDto queryDevelopCalendarDto) {
        if (queryDevelopCalendarDto.getIndex() != null && queryDevelopCalendarDto.getSize() != null) {
            PageHelper.startPage(queryDevelopCalendarDto.getIndex(), queryDevelopCalendarDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发日历列表信息
        List<DevelopCalendar> infoList = dao.selectList(buildQueryWrapper(queryDevelopCalendarDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DevelopCalendar> srcPageInfo = new PageInfo<>(infoList);

        return DevelopCalendarMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询开发日历条件信息
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 查询开发日历条件
     */
    private QueryWrapper<DevelopCalendar> buildQueryWrapper(DevelopCalendarQueryDto queryDevelopCalendarDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDevelopCalendarDto);
    }
}
