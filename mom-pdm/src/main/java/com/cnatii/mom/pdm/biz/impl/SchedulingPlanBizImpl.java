package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanViewDto;
import com.cnatii.mom.pdm.biz.SchedulingPlanBiz;
import com.cnatii.mom.pdm.dao.SchedulingPlanDao;
import com.cnatii.mom.pdm.entity.SchedulingPlan;
import com.cnatii.mom.pdm.mapper.SchedulingPlanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 排产计划主表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Service
public class SchedulingPlanBizImpl extends ServiceImpl<SchedulingPlanDao, SchedulingPlan> implements SchedulingPlanBiz {

    private final SchedulingPlanDao dao;

    @Autowired(required = false)
    public SchedulingPlanBizImpl(SchedulingPlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增排产计划主表信息
     *
     * @param addSchedulingPlanDto 新增排产计划主表信息
     * @return 新增排产计划主表信息
     */
    @Override
    public String add(SchedulingPlanAddDto addSchedulingPlanDto) {
        SchedulingPlan info = SchedulingPlanMapper.INSTANCE.addDto2Entity(addSchedulingPlanDto);
        if (addSchedulingPlanDto.getIsAutoFillSpecial() != null && addSchedulingPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSchedulingPlanDto.getIsAutoFill() != null && addSchedulingPlanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
        info.setWorkTeamCode(StringUtils.defaultString(info.getWorkTeamCode()));
        info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));

        return dao.insert(info) > 0 ? info.getId() : null;
    }


    /**
     * 批量新增排产计划主表信息
     *
     * @param addSchedulingPlanDtoList 批量新增排产计划主表信息
     * @return 批量新增排产计划主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SchedulingPlanAddDto> addSchedulingPlanDtoList) {
        List<SchedulingPlan> infoList = SchedulingPlanMapper.INSTANCE.addDtoList2Entity(addSchedulingPlanDtoList);
        if (addSchedulingPlanDtoList.get(0).getIsAutoFill() != null && addSchedulingPlanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSchedulingPlanDtoList.get(0).getIsAutoFillSpecial() != null && addSchedulingPlanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SchedulingPlan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));
            info.setWorkTeamCode(StringUtils.defaultString(info.getWorkTeamCode()));
            info.setWorkTeamName(StringUtils.defaultString(info.getWorkTeamName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新排产计划主表信息
     *
     * @param modifySchedulingPlanDto 更新排产计划主表信息
     * @return 更新排产计划主表信息
     */
    @Override
    public Boolean update(SchedulingPlanModifyDto modifySchedulingPlanDto) {
        SchedulingPlan info = SchedulingPlanMapper.INSTANCE.modifyDto2Entity(modifySchedulingPlanDto);
        if (modifySchedulingPlanDto.getIsAutoFillSpecial() != null && modifySchedulingPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySchedulingPlanDto.getIsAutoFill() != null && modifySchedulingPlanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SchedulingPlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SchedulingPlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除排产计划主表信息
     *
     * @param id 排产计划主表Id
     * @return 删除排产计划主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SchedulingPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingPlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询排产计划主表 信息
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 排产计划主表 信息
     */
    @Override
    public SchedulingPlan queryByModel(SchedulingPlanQueryDto querySchedulingPlanDto) {
        QueryWrapper<SchedulingPlan> queryWrapper = buildQueryWrapper(querySchedulingPlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据排产计划主表ID查询排产计划主表信息
     *
     * @param id 排产计划主表ID
     * @return 根据排产计划主表ID查询排产计划主表信息
     */
    @Override
    public SchedulingPlan queryById(String id) {
        QueryWrapper<SchedulingPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingPlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询排产计划主表列表（不分页）
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 排产计划主表列表
     */
    @Override
    public List<SchedulingPlan> queryList(SchedulingPlanQueryDto querySchedulingPlanDto) {

        // 1、查询排产计划主表列表信息
        return dao.selectList(buildQueryWrapper(querySchedulingPlanDto));
    }


    /**
     * 分页查询排产计划主表列表
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 排产计划主表列表
     */
    @Override
    public PageInfo<SchedulingPlanViewDto> querySchedulingPlanPage(SchedulingPlanQueryDto querySchedulingPlanDto) {
        if (querySchedulingPlanDto.getIndex() != null && querySchedulingPlanDto.getSize() != null) {
            PageHelper.startPage(querySchedulingPlanDto.getIndex(), querySchedulingPlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询排产计划主表列表信息
        List<SchedulingPlan> infoList = dao.selectList(buildQueryWrapper(querySchedulingPlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SchedulingPlan> srcPageInfo = new PageInfo<>(infoList);

        return SchedulingPlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询排产计划主表条件信息
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 查询排产计划主表条件
     */
    private QueryWrapper<SchedulingPlan> buildQueryWrapper(SchedulingPlanQueryDto querySchedulingPlanDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySchedulingPlanDto);
    }
}
