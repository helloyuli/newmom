package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.RuleBrandOrderMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandOrderMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandOrderMonitorQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleBrandOrderMonitorViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.RuleBrandOrderMonitorBiz;
import com.cnatii.mom.report.dao.RuleBrandOrderMonitorDao;
import com.cnatii.mom.report.entity.RuleBrandOrderMonitor;
import com.cnatii.mom.report.mapper.RuleBrandOrderMonitorMapper;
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
 * 品牌在线监控 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@Service
public class RuleBrandOrderMonitorBizImpl extends ServiceImpl<RuleBrandOrderMonitorDao, RuleBrandOrderMonitor> implements RuleBrandOrderMonitorBiz {

    private final RuleBrandOrderMonitorDao dao;

    @Autowired(required = false)
    public RuleBrandOrderMonitorBizImpl(RuleBrandOrderMonitorDao dao) {
        this.dao = dao;
    }


    /**
     * 新增品牌在线监控信息
     *
     * @param addRuleBrandOrderMonitorDto 新增品牌在线监控信息
     * @return 新增品牌在线监控信息
     */
    @Override
    public Boolean add(RuleBrandOrderMonitorAddDto addRuleBrandOrderMonitorDto) {
        RuleBrandOrderMonitor info = RuleBrandOrderMonitorMapper.INSTANCE.addDto2Entity(addRuleBrandOrderMonitorDto);
        if (addRuleBrandOrderMonitorDto.getIsAutoFillSpecial() != null && addRuleBrandOrderMonitorDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addRuleBrandOrderMonitorDto.getIsAutoFill() != null && addRuleBrandOrderMonitorDto.getIsAutoFill()) {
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
     * 批量新增品牌在线监控信息
     *
     * @param addRuleBrandOrderMonitorDtoList 批量新增品牌在线监控信息
     * @return 批量新增品牌在线监控信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<RuleBrandOrderMonitorAddDto> addRuleBrandOrderMonitorDtoList) {
        List<RuleBrandOrderMonitor> infoList = RuleBrandOrderMonitorMapper.INSTANCE.addDtoList2Entity(addRuleBrandOrderMonitorDtoList);
        if (addRuleBrandOrderMonitorDtoList.get(0).getIsAutoFill() != null && addRuleBrandOrderMonitorDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addRuleBrandOrderMonitorDtoList.get(0).getIsAutoFillSpecial() != null && addRuleBrandOrderMonitorDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (RuleBrandOrderMonitor info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setRuleFactoryDataKanbanId(StringUtils.defaultString(info.getRuleFactoryDataKanbanId()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新品牌在线监控信息
     *
     * @param modifyRuleBrandOrderMonitorDto 更新品牌在线监控信息
     * @return 更新品牌在线监控信息
     */
    @Override
    public Boolean update(RuleBrandOrderMonitorModifyDto modifyRuleBrandOrderMonitorDto) {
        RuleBrandOrderMonitor info = RuleBrandOrderMonitorMapper.INSTANCE.modifyDto2Entity(modifyRuleBrandOrderMonitorDto);
        if (modifyRuleBrandOrderMonitorDto.getIsAutoFillSpecial() != null && modifyRuleBrandOrderMonitorDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyRuleBrandOrderMonitorDto.getIsAutoFill() != null && modifyRuleBrandOrderMonitorDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<RuleBrandOrderMonitor> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(RuleBrandOrderMonitor::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除品牌在线监控信息
     *
     * @param id 品牌在线监控Id
     * @return 删除品牌在线监控信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<RuleBrandOrderMonitor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RuleBrandOrderMonitor::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询品牌在线监控 信息
     *
     * @param queryRuleBrandOrderMonitorDto 查询品牌在线监控dto
     * @return 品牌在线监控 信息
     */
    @Override
    public RuleBrandOrderMonitor queryByModel(RuleBrandOrderMonitorQueryDto queryRuleBrandOrderMonitorDto) {
        QueryWrapper<RuleBrandOrderMonitor> queryWrapper = buildQueryWrapper(queryRuleBrandOrderMonitorDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据品牌在线监控ID查询品牌在线监控信息
     *
     * @param id 品牌在线监控ID
     * @return 根据品牌在线监控ID查询品牌在线监控信息
     */
    @Override
    public RuleBrandOrderMonitor queryById(String id) {
        QueryWrapper<RuleBrandOrderMonitor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(RuleBrandOrderMonitor::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询品牌在线监控列表（不分页）
     *
     * @param queryRuleBrandOrderMonitorDto 查询品牌在线监控dto
     * @return 品牌在线监控列表
     */
    @Override
    public List<RuleBrandOrderMonitor> queryList(RuleBrandOrderMonitorQueryDto queryRuleBrandOrderMonitorDto) {

        // 1、查询品牌在线监控列表信息
        return dao.selectList(buildQueryWrapper(queryRuleBrandOrderMonitorDto));
    }


    /**
     * 分页查询品牌在线监控列表
     *
     * @param queryRuleBrandOrderMonitorDto 查询品牌在线监控dto
     * @return 品牌在线监控列表
     */
    @Override
    public PageInfo<RuleBrandOrderMonitorViewDto> queryRuleBrandOrderMonitorPage(RuleBrandOrderMonitorQueryDto queryRuleBrandOrderMonitorDto) {
        if (queryRuleBrandOrderMonitorDto.getIndex() != null && queryRuleBrandOrderMonitorDto.getSize() != null) {
            PageHelper.startPage(queryRuleBrandOrderMonitorDto.getIndex(), queryRuleBrandOrderMonitorDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询品牌在线监控列表信息
        List<RuleBrandOrderMonitor> infoList = dao.selectList(buildQueryWrapper(queryRuleBrandOrderMonitorDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<RuleBrandOrderMonitor> srcPageInfo = new PageInfo<>(infoList);

        return RuleBrandOrderMonitorMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<RuleBrandOrderMonitor> buildQueryWrapper(RuleBrandOrderMonitorQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
