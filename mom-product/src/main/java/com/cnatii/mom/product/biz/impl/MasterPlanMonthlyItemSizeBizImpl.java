package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanMonthlyItemSizeBiz;
import com.cnatii.mom.product.dao.MasterPlanMonthlyItemSizeDao;
import com.cnatii.mom.product.dto.add.MasterPlanMonthlyItemSizeAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyItemSizeModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemSizeViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItemSize;
import com.cnatii.mom.product.mapper.MasterPlanMonthlyItemSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-月度计划明细尺码 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class MasterPlanMonthlyItemSizeBizImpl extends ServiceImpl<MasterPlanMonthlyItemSizeDao, MasterPlanMonthlyItemSize> implements MasterPlanMonthlyItemSizeBiz {

    private final MasterPlanMonthlyItemSizeDao dao;

    @Autowired(required = false)
    public MasterPlanMonthlyItemSizeBizImpl(MasterPlanMonthlyItemSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划-月度计划明细尺码信息
     *
     * @param addMasterPlanMonthlyItemSizeDto 新增主计划-月度计划明细尺码信息
     * @return 新增主计划-月度计划明细尺码信息
     */
    @Override
    public Boolean add(MasterPlanMonthlyItemSizeAddDto addMasterPlanMonthlyItemSizeDto) {
        MasterPlanMonthlyItemSize info = MasterPlanMonthlyItemSizeMapper.INSTANCE.addDto2Entity(addMasterPlanMonthlyItemSizeDto);
        if (addMasterPlanMonthlyItemSizeDto.getIsAutoFillSpecial() != null && addMasterPlanMonthlyItemSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setMasterPlanMonthlyItemId(StringUtils.defaultString(info.getMasterPlanMonthlyItemId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-月度计划明细尺码信息
     *
     * @param addMasterPlanMonthlyItemSizeDtoList 批量新增主计划-月度计划明细尺码信息
     * @return 批量新增主计划-月度计划明细尺码信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanMonthlyItemSizeAddDto> addMasterPlanMonthlyItemSizeDtoList) {
        List<MasterPlanMonthlyItemSize> infoList = MasterPlanMonthlyItemSizeMapper.INSTANCE.addDtoList2Entity(addMasterPlanMonthlyItemSizeDtoList);
        if (addMasterPlanMonthlyItemSizeDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanMonthlyItemSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanMonthlyItemSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanMonthlyItemId(StringUtils.defaultString(info.getMasterPlanMonthlyItemId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-月度计划明细尺码信息
     *
     * @param modifyMasterPlanMonthlyItemSizeDto 更新主计划-月度计划明细尺码信息
     * @return 更新主计划-月度计划明细尺码信息
     */
    @Override
    public Boolean update(MasterPlanMonthlyItemSizeModifyDto modifyMasterPlanMonthlyItemSizeDto) {
        MasterPlanMonthlyItemSize info = MasterPlanMonthlyItemSizeMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanMonthlyItemSizeDto);
        if (modifyMasterPlanMonthlyItemSizeDto.getIsAutoFillSpecial() != null && modifyMasterPlanMonthlyItemSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanMonthlyItemSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanMonthlyItemSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-月度计划明细尺码信息
     *
     * @param id 主计划-月度计划明细尺码Id
     * @return 删除主计划-月度计划明细尺码信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanMonthlyItemSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanMonthlyItemSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-月度计划明细尺码 信息
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 主计划-月度计划明细尺码 信息
     */
    @Override
    public MasterPlanMonthlyItemSize queryByModel(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto) {
        QueryWrapper<MasterPlanMonthlyItemSize> queryWrapper = buildQueryWrapper(queryMasterPlanMonthlyItemSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-月度计划明细尺码ID查询主计划-月度计划明细尺码信息
     *
     * @param id 主计划-月度计划明细尺码ID
     * @return 根据主计划-月度计划明细尺码ID查询主计划-月度计划明细尺码信息
     */
    @Override
    public MasterPlanMonthlyItemSize queryById(String id) {
        QueryWrapper<MasterPlanMonthlyItemSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanMonthlyItemSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-月度计划明细尺码列表（不分页）
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 主计划-月度计划明细尺码列表
     */
    @Override
    public List<MasterPlanMonthlyItemSize> queryList(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto) {

        // 1、查询主计划-月度计划明细尺码列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanMonthlyItemSizeDto));
    }


    /**
     * 分页查询主计划-月度计划明细尺码列表
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 主计划-月度计划明细尺码列表
     */
    @Override
    public PageInfo<MasterPlanMonthlyItemSizeViewDto> queryMasterPlanMonthlyItemSizePage(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto) {
        if (queryMasterPlanMonthlyItemSizeDto.getIndex() != null && queryMasterPlanMonthlyItemSizeDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanMonthlyItemSizeDto.getIndex(), queryMasterPlanMonthlyItemSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-月度计划明细尺码列表信息
        List<MasterPlanMonthlyItemSize> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanMonthlyItemSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanMonthlyItemSize> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanMonthlyItemSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询主计划-月度计划明细尺码条件信息
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 查询主计划-月度计划明细尺码条件
     */
    private QueryWrapper<MasterPlanMonthlyItemSize> buildQueryWrapper(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanMonthlyItemSizeDto);
    }
}