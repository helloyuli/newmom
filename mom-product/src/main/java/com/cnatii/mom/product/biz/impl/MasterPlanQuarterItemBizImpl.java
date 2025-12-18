package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanQuarterItemBiz;
import com.cnatii.mom.product.dao.MasterPlanQuarterItemDao;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterItemModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterItemQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterItem;
import com.cnatii.mom.product.mapper.MasterPlanQuarterItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划明细 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Service
public class MasterPlanQuarterItemBizImpl extends ServiceImpl<MasterPlanQuarterItemDao, MasterPlanQuarterItem> implements MasterPlanQuarterItemBiz {

    private final MasterPlanQuarterItemDao dao;

    @Autowired(required = false)
    public MasterPlanQuarterItemBizImpl(MasterPlanQuarterItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划-季度计划明细信息
     *
     * @param addMasterPlanQuarterItemDto 新增主计划-季度计划明细信息
     * @return 新增主计划-季度计划明细信息
     */
    @Override
    public Boolean add(MasterPlanQuarterItemAddDto addMasterPlanQuarterItemDto) {
        MasterPlanQuarterItem info = MasterPlanQuarterItemMapper.INSTANCE.addDto2Entity(addMasterPlanQuarterItemDto);
        if (addMasterPlanQuarterItemDto.getIsAutoFillSpecial() != null && addMasterPlanQuarterItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setMasterPlanQuarterId(StringUtils.defaultString(info.getMasterPlanQuarterId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-季度计划明细信息
     *
     * @param addMasterPlanQuarterItemDtoList 批量新增主计划-季度计划明细信息
     * @return 批量新增主计划-季度计划明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanQuarterItemAddDto> addMasterPlanQuarterItemDtoList) {
        List<MasterPlanQuarterItem> infoList = MasterPlanQuarterItemMapper.INSTANCE.addDtoList2Entity(addMasterPlanQuarterItemDtoList);
        if (addMasterPlanQuarterItemDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanQuarterItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanQuarterItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanQuarterId(StringUtils.defaultString(info.getMasterPlanQuarterId()));
            info.setTeamId(StringUtils.defaultString(info.getTeamId()));
            info.setTeamName(StringUtils.defaultString(info.getTeamName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-季度计划明细信息
     *
     * @param modifyMasterPlanQuarterItemDto 更新主计划-季度计划明细信息
     * @return 更新主计划-季度计划明细信息
     */
    @Override
    public Boolean update(MasterPlanQuarterItemModifyDto modifyMasterPlanQuarterItemDto) {
        MasterPlanQuarterItem info = MasterPlanQuarterItemMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanQuarterItemDto);
        if (modifyMasterPlanQuarterItemDto.getIsAutoFillSpecial() != null && modifyMasterPlanQuarterItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanQuarterItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanQuarterItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-季度计划明细信息
     *
     * @param id 主计划-季度计划明细Id
     * @return 删除主计划-季度计划明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanQuarterItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarterItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-季度计划明细 信息
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 主计划-季度计划明细 信息
     */
    @Override
    public MasterPlanQuarterItem queryByModel(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto) {
        QueryWrapper<MasterPlanQuarterItem> queryWrapper = buildQueryWrapper(queryMasterPlanQuarterItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-季度计划明细ID查询主计划-季度计划明细信息
     *
     * @param id 主计划-季度计划明细ID
     * @return 根据主计划-季度计划明细ID查询主计划-季度计划明细信息
     */
    @Override
    public MasterPlanQuarterItem queryById(String id) {
        QueryWrapper<MasterPlanQuarterItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarterItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-季度计划明细列表（不分页）
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 主计划-季度计划明细列表
     */
    @Override
    public List<MasterPlanQuarterItem> queryList(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto) {

        // 1、查询主计划-季度计划明细列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanQuarterItemDto));
    }


    /**
     * 分页查询主计划-季度计划明细列表
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 主计划-季度计划明细列表
     */
    @Override
    public PageInfo<MasterPlanQuarterItemViewDto> queryMasterPlanQuarterItemPage(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto) {
        if (queryMasterPlanQuarterItemDto.getIndex() != null && queryMasterPlanQuarterItemDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanQuarterItemDto.getIndex(), queryMasterPlanQuarterItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-季度计划明细列表信息
        List<MasterPlanQuarterItem> infoList = dao.queryQuarterItemPage(queryMasterPlanQuarterItemDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanQuarterItem> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanQuarterItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<MasterPlanQuarterItem> queryLatestPlanOfflineDateByTeamIds(List<String> teamIdList) {
        if (CollUtil.isEmpty(teamIdList)) {
            return List.of();
        }

        return dao.queryLatestPlanOfflineDateByTeamIds(teamIdList);
    }


    /**
     * 组装查询主计划-季度计划明细条件信息
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 查询主计划-季度计划明细条件
     */
    private QueryWrapper<MasterPlanQuarterItem> buildQueryWrapper(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanQuarterItemDto);
    }
}
