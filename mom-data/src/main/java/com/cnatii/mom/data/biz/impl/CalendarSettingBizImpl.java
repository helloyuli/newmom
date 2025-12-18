package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.CalendarSettingAddDto;
import com.cnatii.mom.common.data.dto.modify.CalendarSettingModifyDto;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.CalendarSettingBiz;
import com.cnatii.mom.data.dao.CalendarSettingDao;
import com.cnatii.mom.data.entity.CalendarSetting;
import com.cnatii.mom.data.mapper.CalendarSettingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 日历设置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@Service
public class CalendarSettingBizImpl extends ServiceImpl<CalendarSettingDao, CalendarSetting> implements CalendarSettingBiz {

    private final CalendarSettingDao dao;

    @Autowired(required = false)
    public CalendarSettingBizImpl(CalendarSettingDao dao) {
        this.dao = dao;
    }


    /**
     * 新增日历设置表信息
     *
     * @param addCalendarSettingDto 新增日历设置表信息
     * @return 新增日历设置表信息
     */
    @Override
    public Boolean add(CalendarSettingAddDto addCalendarSettingDto) {
        CalendarSetting info = CalendarSettingMapper.INSTANCE.addDto2Entity(addCalendarSettingDto);
        if (addCalendarSettingDto.getIsAutoFillSpecial() != null && addCalendarSettingDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCalendarSettingDto.getIsAutoFill() != null && addCalendarSettingDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setChineseMonth(StringUtils.defaultString(info.getChineseMonth()));
        info.setChineseMonthName(StringUtils.defaultString(info.getChineseMonthName()));
        info.setChineseDayName(StringUtils.defaultString(info.getChineseDayName()));
        info.setTerm(StringUtils.defaultString(info.getTerm()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增日历设置表信息
     *
     * @param addCalendarSettingDtoList 批量新增日历设置表信息
     * @return 批量新增日历设置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CalendarSettingAddDto> addCalendarSettingDtoList) {
        List<CalendarSetting> infoList = CalendarSettingMapper.INSTANCE.addDtoList2Entity(addCalendarSettingDtoList);
        if (addCalendarSettingDtoList.get(0).getIsAutoFill() != null && addCalendarSettingDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCalendarSettingDtoList.get(0).getIsAutoFillSpecial() != null && addCalendarSettingDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (CalendarSetting info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setChineseMonth(StringUtils.defaultString(info.getChineseMonth()));
            info.setChineseMonthName(StringUtils.defaultString(info.getChineseMonthName()));
            info.setChineseDayName(StringUtils.defaultString(info.getChineseDayName()));
            info.setTerm(StringUtils.defaultString(info.getTerm()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新日历设置表信息
     *
     * @param modifyCalendarSettingDto 更新日历设置表信息
     * @return 更新日历设置表信息
     */
    @Override
    public Boolean update(CalendarSettingModifyDto modifyCalendarSettingDto) {
        CalendarSetting info = CalendarSettingMapper.INSTANCE.modifyDto2Entity(modifyCalendarSettingDto);
        if (modifyCalendarSettingDto.getIsAutoFillSpecial() != null && modifyCalendarSettingDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCalendarSettingDto.getIsAutoFill() != null && modifyCalendarSettingDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<CalendarSetting> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CalendarSetting::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除日历设置表信息
     *
     * @param id 日历设置表Id
     * @return 删除日历设置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CalendarSetting> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CalendarSetting::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询日历设置表 信息
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 日历设置表 信息
     */
    @Override
    public CalendarSetting queryByModel(CalendarSettingQueryDto queryCalendarSettingDto) {
        QueryWrapper<CalendarSetting> queryWrapper = buildQueryWrapper(queryCalendarSettingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据日历设置表ID查询日历设置表信息
     *
     * @param id 日历设置表ID
     * @return 根据日历设置表ID查询日历设置表信息
     */
    @Override
    public CalendarSetting queryById(String id) {
        QueryWrapper<CalendarSetting> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CalendarSetting::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询日历设置表列表（不分页）
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 日历设置表列表
     */
    @Override
    public List<CalendarSetting> queryList(CalendarSettingQueryDto queryCalendarSettingDto) {

        // 1、查询日历设置表列表信息
        return dao.selectList(buildQueryWrapper(queryCalendarSettingDto));
    }


    /**
     * 分页查询日历设置表列表
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 日历设置表列表
     */
    @Override
    public PageInfo<CalendarSettingViewDto> queryCalendarSettingPage(CalendarSettingQueryDto queryCalendarSettingDto) {
        if (queryCalendarSettingDto.getIndex() != null && queryCalendarSettingDto.getSize() != null) {
            PageHelper.startPage(queryCalendarSettingDto.getIndex(), queryCalendarSettingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询日历设置表列表信息
        List<CalendarSetting> infoList = dao.selectList(buildQueryWrapper(queryCalendarSettingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CalendarSetting> srcPageInfo = new PageInfo<>(infoList);

        return CalendarSettingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Long count(CalendarSettingQueryDto queryDto) {
        QueryWrapper<CalendarSetting> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("year_num",queryDto.getYearNum());
        return this.count(queryWrapper);
    }


    /**
     * 组装查询日历设置表条件信息
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 查询日历设置表条件
     */
    private QueryWrapper<CalendarSetting> buildQueryWrapper(CalendarSettingQueryDto queryCalendarSettingDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryCalendarSettingDto);
    }
}
