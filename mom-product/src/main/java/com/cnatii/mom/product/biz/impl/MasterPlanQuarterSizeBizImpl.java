package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanQuarterSizeBiz;
import com.cnatii.mom.product.dao.MasterPlanQuarterSizeDao;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterSizeAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterSizeModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterSizeViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterSize;
import com.cnatii.mom.product.mapper.MasterPlanQuarterSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划尺码 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Service
public class MasterPlanQuarterSizeBizImpl extends ServiceImpl<MasterPlanQuarterSizeDao, MasterPlanQuarterSize> implements MasterPlanQuarterSizeBiz {

    private final MasterPlanQuarterSizeDao dao;

    @Autowired(required = false)
    public MasterPlanQuarterSizeBizImpl(MasterPlanQuarterSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划-季度计划尺码信息
     *
     * @param addMasterPlanQuarterSizeDto 新增主计划-季度计划尺码信息
     * @return 新增主计划-季度计划尺码信息
     */
    @Override
    public Boolean add(MasterPlanQuarterSizeAddDto addMasterPlanQuarterSizeDto) {
        MasterPlanQuarterSize info = MasterPlanQuarterSizeMapper.INSTANCE.addDto2Entity(addMasterPlanQuarterSizeDto);
        if (addMasterPlanQuarterSizeDto.getIsAutoFillSpecial() != null && addMasterPlanQuarterSizeDto.getIsAutoFillSpecial()) {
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
     * 批量新增主计划-季度计划尺码信息
     *
     * @param addMasterPlanQuarterSizeDtoList 批量新增主计划-季度计划尺码信息
     * @return 批量新增主计划-季度计划尺码信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanQuarterSizeAddDto> addMasterPlanQuarterSizeDtoList) {
        List<MasterPlanQuarterSize> infoList = MasterPlanQuarterSizeMapper.INSTANCE.addDtoList2Entity(addMasterPlanQuarterSizeDtoList);
        if (addMasterPlanQuarterSizeDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanQuarterSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanQuarterSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanQuarterId(StringUtils.defaultString(info.getMasterPlanQuarterId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-季度计划尺码信息
     *
     * @param modifyMasterPlanQuarterSizeDto 更新主计划-季度计划尺码信息
     * @return 更新主计划-季度计划尺码信息
     */
    @Override
    public Boolean update(MasterPlanQuarterSizeModifyDto modifyMasterPlanQuarterSizeDto) {
        MasterPlanQuarterSize info = MasterPlanQuarterSizeMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanQuarterSizeDto);
        if (modifyMasterPlanQuarterSizeDto.getIsAutoFillSpecial() != null && modifyMasterPlanQuarterSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanQuarterSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanQuarterSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-季度计划尺码信息
     *
     * @param id 主计划-季度计划尺码Id
     * @return 删除主计划-季度计划尺码信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanQuarterSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarterSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-季度计划尺码 信息
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 主计划-季度计划尺码 信息
     */
    @Override
    public MasterPlanQuarterSize queryByModel(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto) {
        QueryWrapper<MasterPlanQuarterSize> queryWrapper = buildQueryWrapper(queryMasterPlanQuarterSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-季度计划尺码ID查询主计划-季度计划尺码信息
     *
     * @param id 主计划-季度计划尺码ID
     * @return 根据主计划-季度计划尺码ID查询主计划-季度计划尺码信息
     */
    @Override
    public MasterPlanQuarterSize queryById(String id) {
        QueryWrapper<MasterPlanQuarterSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarterSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-季度计划尺码列表（不分页）
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 主计划-季度计划尺码列表
     */
    @Override
    public List<MasterPlanQuarterSize> queryList(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto) {

        // 1、查询主计划-季度计划尺码列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanQuarterSizeDto));
    }


    /**
     * 分页查询主计划-季度计划尺码列表
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 主计划-季度计划尺码列表
     */
    @Override
    public PageInfo<MasterPlanQuarterSizeViewDto> queryMasterPlanQuarterSizePage(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto) {
        if (queryMasterPlanQuarterSizeDto.getIndex() != null && queryMasterPlanQuarterSizeDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanQuarterSizeDto.getIndex(), queryMasterPlanQuarterSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-季度计划尺码列表信息
        List<MasterPlanQuarterSize> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanQuarterSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanQuarterSize> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanQuarterSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询主计划-季度计划尺码条件信息
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 查询主计划-季度计划尺码条件
     */
    private QueryWrapper<MasterPlanQuarterSize> buildQueryWrapper(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanQuarterSizeDto);
    }
}