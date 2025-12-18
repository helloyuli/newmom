package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.HourlySalaryAddDto;
import com.cnatii.mom.common.report.dto.modify.HourlySalaryModifyDto;
import com.cnatii.mom.common.report.dto.query.HourlySalaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HourlySalaryViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.HourlySalaryBiz;
import com.cnatii.mom.report.dao.HourlySalaryDao;
import com.cnatii.mom.report.entity.HourlySalary;
import com.cnatii.mom.report.mapper.HourlySalaryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 计时工资表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class HourlySalaryBizImpl extends ServiceImpl<HourlySalaryDao, HourlySalary> implements HourlySalaryBiz {

    private final HourlySalaryDao dao;

    @Autowired(required = false)
    public HourlySalaryBizImpl(HourlySalaryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增计时工资表信息
     *
     * @param addHourlySalaryDto 新增计时工资表信息
     * @return 新增计时工资表信息
     */
    @Override
    public Boolean add(HourlySalaryAddDto addHourlySalaryDto) {
        HourlySalary info = HourlySalaryMapper.INSTANCE.addDto2Entity(addHourlySalaryDto);
        if (addHourlySalaryDto.getIsAutoFillSpecial() != null && addHourlySalaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addHourlySalaryDto.getIsAutoFill() != null && addHourlySalaryDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setDepartmentFullName(StringUtils.defaultString(info.getDepartmentFullName()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增计时工资表信息
     *
     * @param addHourlySalaryDtoList 批量新增计时工资表信息
     * @return 批量新增计时工资表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<HourlySalaryAddDto> addHourlySalaryDtoList) {
        List<HourlySalary> infoList = HourlySalaryMapper.INSTANCE.addDtoList2Entity(addHourlySalaryDtoList);
        if (addHourlySalaryDtoList.get(0).getIsAutoFill() != null && addHourlySalaryDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addHourlySalaryDtoList.get(0).getIsAutoFillSpecial() != null && addHourlySalaryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (HourlySalary info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setDepartmentFullName(StringUtils.defaultString(info.getDepartmentFullName()));
            info.setTitle(StringUtils.defaultString(info.getTitle()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新计时工资表信息
     *
     * @param modifyHourlySalaryDto 更新计时工资表信息
     * @return 更新计时工资表信息
     */
    @Override
    public Boolean update(HourlySalaryModifyDto modifyHourlySalaryDto) {
        HourlySalary info = HourlySalaryMapper.INSTANCE.modifyDto2Entity(modifyHourlySalaryDto);
        if (modifyHourlySalaryDto.getIsAutoFillSpecial() != null && modifyHourlySalaryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyHourlySalaryDto.getIsAutoFill() != null && modifyHourlySalaryDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<HourlySalary> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(HourlySalary::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除计时工资表信息
     *
     * @param id 计时工资表Id
     * @return 删除计时工资表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<HourlySalary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(HourlySalary::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询计时工资表 信息
     *
     * @param queryHourlySalaryDto 查询计时工资表dto
     * @return 计时工资表 信息
     */
    @Override
    public HourlySalary queryByModel(HourlySalaryQueryDto queryHourlySalaryDto) {
        QueryWrapper<HourlySalary> queryWrapper = buildQueryWrapper(queryHourlySalaryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据计时工资表ID查询计时工资表信息
     *
     * @param id 计时工资表ID
     * @return 根据计时工资表ID查询计时工资表信息
     */
    @Override
    public HourlySalary queryById(String id) {
        QueryWrapper<HourlySalary> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(HourlySalary::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询计时工资表列表（不分页）
     *
     * @param queryHourlySalaryDto 查询计时工资表dto
     * @return 计时工资表列表
     */
    @Override
    public List<HourlySalary> queryList(HourlySalaryQueryDto queryHourlySalaryDto) {

        // 1、查询计时工资表列表信息
        return dao.selectList(buildQueryWrapper(queryHourlySalaryDto));
    }


    /**
     * 分页查询计时工资表列表
     *
     * @param queryHourlySalaryDto 查询计时工资表dto
     * @return 计时工资表列表
     */
    @Override
    public PageInfo<HourlySalaryViewDto> queryHourlySalaryPage(HourlySalaryQueryDto queryHourlySalaryDto) {
        if (queryHourlySalaryDto.getIndex() != null && queryHourlySalaryDto.getSize() != null) {
            PageHelper.startPage(queryHourlySalaryDto.getIndex(), queryHourlySalaryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询计时工资表列表信息
        List<HourlySalary> infoList = dao.selectList(buildQueryWrapper(queryHourlySalaryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<HourlySalary> srcPageInfo = new PageInfo<>(infoList);

        return HourlySalaryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<HourlySalary> buildQueryWrapper(HourlySalaryQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
