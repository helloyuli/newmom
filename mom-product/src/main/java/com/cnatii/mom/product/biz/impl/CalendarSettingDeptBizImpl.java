package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.product.biz.CalendarSettingDeptBiz;
import com.cnatii.mom.product.dao.CalendarSettingDeptDao;
import com.cnatii.mom.product.entity.CalendarSettingDept;
import com.cnatii.mom.product.mapper.CalendarSettingDeptMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 班组部门-日历设置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@Service
public class CalendarSettingDeptBizImpl extends ServiceImpl<CalendarSettingDeptDao, CalendarSettingDept> implements CalendarSettingDeptBiz {

    private final CalendarSettingDeptDao dao;

    @Autowired(required = false)
    public CalendarSettingDeptBizImpl(CalendarSettingDeptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增班组部门-日历设置表信息
     *
     * @param addCalendarSettingDeptDto 新增班组部门-日历设置表信息
     * @return 新增班组部门-日历设置表信息
     */
    @Override
    public Boolean add(CalendarSettingDeptAddDto addCalendarSettingDeptDto) {
        CalendarSettingDept info = CalendarSettingDeptMapper.INSTANCE.addDto2Entity(addCalendarSettingDeptDto);
        if (addCalendarSettingDeptDto.getIsAutoFillSpecial() != null && addCalendarSettingDeptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addCalendarSettingDeptDto.getIsAutoFill() != null && addCalendarSettingDeptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDataCalendarSettingId(StringUtils.defaultString(info.getDataCalendarSettingId()));
        info.setAccountDeptId(StringUtils.defaultString(info.getAccountDeptId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增班组部门-日历设置表信息
     *
     * @param addCalendarSettingDeptDtoList 批量新增班组部门-日历设置表信息
     * @return 批量新增班组部门-日历设置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<CalendarSettingDeptAddDto> addCalendarSettingDeptDtoList) {
        List<CalendarSettingDept> infoList = CalendarSettingDeptMapper.INSTANCE.addDtoList2Entity(addCalendarSettingDeptDtoList);
        if (addCalendarSettingDeptDtoList.get(0).getIsAutoFill() != null && addCalendarSettingDeptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addCalendarSettingDeptDtoList.get(0).getIsAutoFillSpecial() != null && addCalendarSettingDeptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (CalendarSettingDept info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDataCalendarSettingId(StringUtils.defaultString(info.getDataCalendarSettingId()));
            info.setAccountDeptId(StringUtils.defaultString(info.getAccountDeptId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新班组部门-日历设置表信息
     *
     * @param modifyCalendarSettingDeptDto 更新班组部门-日历设置表信息
     * @return 更新班组部门-日历设置表信息
     */
    @Override
    public Boolean update(CalendarSettingDeptModifyDto modifyCalendarSettingDeptDto) {
        CalendarSettingDept info = CalendarSettingDeptMapper.INSTANCE.modifyDto2Entity(modifyCalendarSettingDeptDto);
        if (modifyCalendarSettingDeptDto.getIsAutoFillSpecial() != null && modifyCalendarSettingDeptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyCalendarSettingDeptDto.getIsAutoFill() != null && modifyCalendarSettingDeptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<CalendarSettingDept> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CalendarSettingDept::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除班组部门-日历设置表信息
     *
     * @param id 班组部门-日历设置表Id
     * @return 删除班组部门-日历设置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CalendarSettingDept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CalendarSettingDept::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询班组部门-日历设置表 信息
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 班组部门-日历设置表 信息
     */
    @Override
    public CalendarSettingDept queryByModel(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto) {
        QueryWrapper<CalendarSettingDept> queryWrapper = buildQueryWrapper(queryCalendarSettingDeptDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据班组部门-日历设置表ID查询班组部门-日历设置表信息
     *
     * @param id 班组部门-日历设置表ID
     * @return 根据班组部门-日历设置表ID查询班组部门-日历设置表信息
     */
    @Override
    public CalendarSettingDept queryById(String id) {
        QueryWrapper<CalendarSettingDept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CalendarSettingDept::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询班组部门-日历设置表列表（不分页）
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 班组部门-日历设置表列表
     */
    @Override
    public List<CalendarSettingDept> queryList(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto) {

        // 1、查询班组部门-日历设置表列表信息
        return dao.selectList(buildQueryWrapper(queryCalendarSettingDeptDto));
    }


    /**
     * 分页查询班组部门-日历设置表列表
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 班组部门-日历设置表列表
     */
    @Override
    public PageInfo<CalendarSettingDeptViewDto> queryCalendarSettingDeptPage(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto) {
        if (queryCalendarSettingDeptDto.getIndex() != null && queryCalendarSettingDeptDto.getSize() != null) {
            PageHelper.startPage(queryCalendarSettingDeptDto.getIndex(), queryCalendarSettingDeptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询班组部门-日历设置表列表信息
        List<CalendarSettingDept> infoList = dao.selectList(buildQueryWrapper(queryCalendarSettingDeptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CalendarSettingDept> srcPageInfo = new PageInfo<>(infoList);

        return CalendarSettingDeptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询班组部门-日历设置表条件信息
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 查询班组部门-日历设置表条件
     */
    private QueryWrapper<CalendarSettingDept> buildQueryWrapper(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryCalendarSettingDeptDto);
    }
}
