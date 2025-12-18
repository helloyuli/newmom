package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanItemViewDto;
import com.cnatii.mom.pdm.biz.SchedulingPlanItemBiz;
import com.cnatii.mom.pdm.dao.SchedulingPlanItemDao;
import com.cnatii.mom.pdm.entity.SchedulingPlanItem;
import com.cnatii.mom.pdm.mapper.SchedulingPlanItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 排产计划明细表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Service
public class SchedulingPlanItemBizImpl extends ServiceImpl<SchedulingPlanItemDao, SchedulingPlanItem> implements SchedulingPlanItemBiz {

    private final SchedulingPlanItemDao dao;

    @Autowired(required = false)
    public SchedulingPlanItemBizImpl(SchedulingPlanItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增排产计划明细表信息
     *
     * @param addSchedulingPlanItemDto 新增排产计划明细表信息
     * @return 新增排产计划明细表信息
     */
    @Override
    public Boolean add(SchedulingPlanItemAddDto addSchedulingPlanItemDto) {
        SchedulingPlanItem info = SchedulingPlanItemMapper.INSTANCE.addDto2Entity(addSchedulingPlanItemDto);
        if (addSchedulingPlanItemDto.getIsAutoFillSpecial() != null && addSchedulingPlanItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSchedulingPlanItemDto.getIsAutoFill() != null && addSchedulingPlanItemDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSchedulingPlanId(StringUtils.defaultString(info.getSchedulingPlanId()));
        info.setSamplingTaskId(StringUtils.defaultString(info.getSamplingTaskId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增排产计划明细表信息
     *
     * @param addSchedulingPlanItemDtoList 批量新增排产计划明细表信息
     * @return 批量新增排产计划明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SchedulingPlanItemAddDto> addSchedulingPlanItemDtoList) {
        List<SchedulingPlanItem> infoList = SchedulingPlanItemMapper.INSTANCE.addDtoList2Entity(addSchedulingPlanItemDtoList);
        if (addSchedulingPlanItemDtoList.get(0).getIsAutoFill() != null && addSchedulingPlanItemDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSchedulingPlanItemDtoList.get(0).getIsAutoFillSpecial() != null && addSchedulingPlanItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SchedulingPlanItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSchedulingPlanId(StringUtils.defaultString(info.getSchedulingPlanId()));
            info.setSamplingTaskId(StringUtils.defaultString(info.getSamplingTaskId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setWorkTeamId(StringUtils.defaultString(info.getWorkTeamId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新排产计划明细表信息
     *
     * @param modifySchedulingPlanItemDto 更新排产计划明细表信息
     * @return 更新排产计划明细表信息
     */
    @Override
    public Boolean update(SchedulingPlanItemModifyDto modifySchedulingPlanItemDto) {
        SchedulingPlanItem info = SchedulingPlanItemMapper.INSTANCE.modifyDto2Entity(modifySchedulingPlanItemDto);
        if (modifySchedulingPlanItemDto.getIsAutoFillSpecial() != null && modifySchedulingPlanItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySchedulingPlanItemDto.getIsAutoFill() != null && modifySchedulingPlanItemDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SchedulingPlanItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SchedulingPlanItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除排产计划明细表信息
     *
     * @param id 排产计划明细表Id
     * @return 删除排产计划明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SchedulingPlanItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingPlanItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询排产计划明细表 信息
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 排产计划明细表 信息
     */
    @Override
    public SchedulingPlanItem queryByModel(SchedulingPlanItemQueryDto querySchedulingPlanItemDto) {
        QueryWrapper<SchedulingPlanItem> queryWrapper = buildQueryWrapper(querySchedulingPlanItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据排产计划明细表ID查询排产计划明细表信息
     *
     * @param id 排产计划明细表ID
     * @return 根据排产计划明细表ID查询排产计划明细表信息
     */
    @Override
    public SchedulingPlanItem queryById(String id) {
        QueryWrapper<SchedulingPlanItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SchedulingPlanItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询排产计划明细表列表（不分页）
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 排产计划明细表列表
     */
    @Override
    public List<SchedulingPlanItem> queryList(SchedulingPlanItemQueryDto querySchedulingPlanItemDto) {

        // 1、查询排产计划明细表列表信息
        return dao.selectList(buildQueryWrapper(querySchedulingPlanItemDto));
    }


    /**
     * 分页查询排产计划明细表列表
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 排产计划明细表列表
     */
    @Override
    public PageInfo<SchedulingPlanItemViewDto> querySchedulingPlanItemPage(SchedulingPlanItemQueryDto querySchedulingPlanItemDto) {
        if (querySchedulingPlanItemDto.getIndex() != null && querySchedulingPlanItemDto.getSize() != null) {
            PageHelper.startPage(querySchedulingPlanItemDto.getIndex(), querySchedulingPlanItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询排产计划明细表列表信息
        List<SchedulingPlanItem> infoList = dao.selectList(buildQueryWrapper(querySchedulingPlanItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SchedulingPlanItem> srcPageInfo = new PageInfo<>(infoList);

        return SchedulingPlanItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询排产计划明细表条件信息
     *
     * @param querySchedulingPlanItemDto 查询排产计划明细表dto
     * @return 查询排产计划明细表条件
     */
    private QueryWrapper<SchedulingPlanItem> buildQueryWrapper(SchedulingPlanItemQueryDto querySchedulingPlanItemDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySchedulingPlanItemDto);
    }
}
