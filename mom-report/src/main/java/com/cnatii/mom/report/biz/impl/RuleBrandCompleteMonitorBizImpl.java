package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.RuleBrandCompleteMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandCompleteMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandCompleteMonitorQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleBrandCompleteMonitorViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.RuleBrandCompleteMonitorBiz;
import com.cnatii.mom.report.dao.RuleBrandCompleteMonitorDao;
import com.cnatii.mom.report.entity.RuleBrandCompleteMonitor;
import com.cnatii.mom.report.mapper.RuleBrandCompleteMonitorMapper;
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
 * 品牌完成情况总览 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@Service
public class RuleBrandCompleteMonitorBizImpl extends ServiceImpl<RuleBrandCompleteMonitorDao, RuleBrandCompleteMonitor> implements RuleBrandCompleteMonitorBiz {

    private final RuleBrandCompleteMonitorDao dao;

    @Autowired(required = false)
    public RuleBrandCompleteMonitorBizImpl(RuleBrandCompleteMonitorDao dao) {
        this.dao = dao;
    }


    /**
     * 新增品牌完成情况总览信息
     *
     * @param addRuleBrandCompleteMonitorDto 新增品牌完成情况总览信息
     * @return 新增品牌完成情况总览信息
     */
    @Override
    public Boolean add(RuleBrandCompleteMonitorAddDto addRuleBrandCompleteMonitorDto) {
        RuleBrandCompleteMonitor info = RuleBrandCompleteMonitorMapper.INSTANCE.addDto2Entity(addRuleBrandCompleteMonitorDto);
        if (addRuleBrandCompleteMonitorDto.getIsAutoFillSpecial() != null && addRuleBrandCompleteMonitorDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRuleBrandCompleteMonitorDto.getIsAutoFill() != null && addRuleBrandCompleteMonitorDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setRuleFactoryDataKanbanId(StringUtils.defaultString(info.getRuleFactoryDataKanbanId()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增品牌完成情况总览信息
     *
     * @param addRuleBrandCompleteMonitorDtoList 批量新增品牌完成情况总览信息
     * @return 批量新增品牌完成情况总览信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RuleBrandCompleteMonitorAddDto> addRuleBrandCompleteMonitorDtoList) {
        List<RuleBrandCompleteMonitor> infoList = RuleBrandCompleteMonitorMapper.INSTANCE.addDtoList2Entity(addRuleBrandCompleteMonitorDtoList);
        if (addRuleBrandCompleteMonitorDtoList.get(0).getIsAutoFill() != null && addRuleBrandCompleteMonitorDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addRuleBrandCompleteMonitorDtoList.get(0).getIsAutoFillSpecial() != null && addRuleBrandCompleteMonitorDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (RuleBrandCompleteMonitor info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRuleFactoryDataKanbanId(StringUtils.defaultString(info.getRuleFactoryDataKanbanId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新品牌完成情况总览信息
     *
     * @param modifyRuleBrandCompleteMonitorDto 更新品牌完成情况总览信息
     * @return 更新品牌完成情况总览信息
     */
    @Override
    public Boolean update(RuleBrandCompleteMonitorModifyDto modifyRuleBrandCompleteMonitorDto) {
        RuleBrandCompleteMonitor info = RuleBrandCompleteMonitorMapper.INSTANCE.modifyDto2Entity(modifyRuleBrandCompleteMonitorDto);
        if (modifyRuleBrandCompleteMonitorDto.getIsAutoFillSpecial() != null && modifyRuleBrandCompleteMonitorDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRuleBrandCompleteMonitorDto.getIsAutoFill() != null && modifyRuleBrandCompleteMonitorDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RuleBrandCompleteMonitor> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RuleBrandCompleteMonitor::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除品牌完成情况总览信息
     *
     * @param id 品牌完成情况总览Id
     * @return 删除品牌完成情况总览信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RuleBrandCompleteMonitor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RuleBrandCompleteMonitor::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询品牌完成情况总览 信息
     *
     * @param queryRuleBrandCompleteMonitorDto 查询品牌完成情况总览dto
     * @return 品牌完成情况总览 信息
     */
    @Override
    public RuleBrandCompleteMonitor queryByModel(RuleBrandCompleteMonitorQueryDto queryRuleBrandCompleteMonitorDto) {
        QueryWrapper<RuleBrandCompleteMonitor> queryWrapper = buildQueryWrapper(queryRuleBrandCompleteMonitorDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据品牌完成情况总览ID查询品牌完成情况总览信息
     *
     * @param id 品牌完成情况总览ID
     * @return 根据品牌完成情况总览ID查询品牌完成情况总览信息
     */
    @Override
    public RuleBrandCompleteMonitor queryById(String id) {
        QueryWrapper<RuleBrandCompleteMonitor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RuleBrandCompleteMonitor::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询品牌完成情况总览列表（不分页）
     *
     * @param queryRuleBrandCompleteMonitorDto 查询品牌完成情况总览dto
     * @return 品牌完成情况总览列表
     */
    @Override
    public List<RuleBrandCompleteMonitor> queryList(RuleBrandCompleteMonitorQueryDto queryRuleBrandCompleteMonitorDto) {

        // 1、查询品牌完成情况总览列表信息
        return dao.selectList(buildQueryWrapper(queryRuleBrandCompleteMonitorDto));
    }


    /**
     * 分页查询品牌完成情况总览列表
     *
     * @param queryRuleBrandCompleteMonitorDto 查询品牌完成情况总览dto
     * @return 品牌完成情况总览列表
     */
    @Override
    public PageInfo<RuleBrandCompleteMonitorViewDto> queryRuleBrandCompleteMonitorPage(RuleBrandCompleteMonitorQueryDto queryRuleBrandCompleteMonitorDto) {
        if (queryRuleBrandCompleteMonitorDto.getIndex() != null && queryRuleBrandCompleteMonitorDto.getSize() != null) {
            PageHelper.startPage(queryRuleBrandCompleteMonitorDto.getIndex(), queryRuleBrandCompleteMonitorDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询品牌完成情况总览列表信息
        List<RuleBrandCompleteMonitor> infoList = dao.selectList(buildQueryWrapper(queryRuleBrandCompleteMonitorDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RuleBrandCompleteMonitor> srcPageInfo = new PageInfo<>(infoList);

        return RuleBrandCompleteMonitorMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<RuleBrandCompleteMonitor> buildQueryWrapper(RuleBrandCompleteMonitorQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
