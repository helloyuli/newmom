package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanQuarterSizeDetailBiz;
import com.cnatii.mom.product.dao.MasterPlanQuarterSizeDetailDao;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterSizeDetailAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterSizeDetailModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeDetailQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterSizeDetailViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterSizeDetail;
import com.cnatii.mom.product.mapper.MasterPlanQuarterSizeDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划尺码明细 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Service
public class MasterPlanQuarterSizeDetailBizImpl extends ServiceImpl<MasterPlanQuarterSizeDetailDao, MasterPlanQuarterSizeDetail> implements MasterPlanQuarterSizeDetailBiz {

    private final MasterPlanQuarterSizeDetailDao dao;

    @Autowired(required = false)
    public MasterPlanQuarterSizeDetailBizImpl(MasterPlanQuarterSizeDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划-季度计划尺码明细信息
     *
     * @param addMasterPlanQuarterSizeDetailDto 新增主计划-季度计划尺码明细信息
     * @return 新增主计划-季度计划尺码明细信息
     */
    @Override
    public Boolean add(MasterPlanQuarterSizeDetailAddDto addMasterPlanQuarterSizeDetailDto) {
        MasterPlanQuarterSizeDetail info = MasterPlanQuarterSizeDetailMapper.INSTANCE.addDto2Entity(addMasterPlanQuarterSizeDetailDto);
        if (addMasterPlanQuarterSizeDetailDto.getIsAutoFillSpecial() != null && addMasterPlanQuarterSizeDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setMasterPlanQuarterSizeId(StringUtils.defaultString(info.getMasterPlanQuarterSizeId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-季度计划尺码明细信息
     *
     * @param addMasterPlanQuarterSizeDetailDtoList 批量新增主计划-季度计划尺码明细信息
     * @return 批量新增主计划-季度计划尺码明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanQuarterSizeDetailAddDto> addMasterPlanQuarterSizeDetailDtoList) {
        List<MasterPlanQuarterSizeDetail> infoList = MasterPlanQuarterSizeDetailMapper.INSTANCE.addDtoList2Entity(addMasterPlanQuarterSizeDetailDtoList);
        if (addMasterPlanQuarterSizeDetailDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanQuarterSizeDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanQuarterSizeDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanQuarterSizeId(StringUtils.defaultString(info.getMasterPlanQuarterSizeId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-季度计划尺码明细信息
     *
     * @param modifyMasterPlanQuarterSizeDetailDto 更新主计划-季度计划尺码明细信息
     * @return 更新主计划-季度计划尺码明细信息
     */
    @Override
    public Boolean update(MasterPlanQuarterSizeDetailModifyDto modifyMasterPlanQuarterSizeDetailDto) {
        MasterPlanQuarterSizeDetail info = MasterPlanQuarterSizeDetailMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanQuarterSizeDetailDto);
        if (modifyMasterPlanQuarterSizeDetailDto.getIsAutoFillSpecial() != null && modifyMasterPlanQuarterSizeDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanQuarterSizeDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanQuarterSizeDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-季度计划尺码明细信息
     *
     * @param id 主计划-季度计划尺码明细Id
     * @return 删除主计划-季度计划尺码明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanQuarterSizeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarterSizeDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-季度计划尺码明细 信息
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 主计划-季度计划尺码明细 信息
     */
    @Override
    public MasterPlanQuarterSizeDetail queryByModel(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto) {
        QueryWrapper<MasterPlanQuarterSizeDetail> queryWrapper = buildQueryWrapper(queryMasterPlanQuarterSizeDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-季度计划尺码明细ID查询主计划-季度计划尺码明细信息
     *
     * @param id 主计划-季度计划尺码明细ID
     * @return 根据主计划-季度计划尺码明细ID查询主计划-季度计划尺码明细信息
     */
    @Override
    public MasterPlanQuarterSizeDetail queryById(String id) {
        QueryWrapper<MasterPlanQuarterSizeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanQuarterSizeDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-季度计划尺码明细列表（不分页）
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 主计划-季度计划尺码明细列表
     */
    @Override
    public List<MasterPlanQuarterSizeDetail> queryList(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto) {

        // 1、查询主计划-季度计划尺码明细列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanQuarterSizeDetailDto));
    }


    /**
     * 分页查询主计划-季度计划尺码明细列表
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 主计划-季度计划尺码明细列表
     */
    @Override
    public PageInfo<MasterPlanQuarterSizeDetailViewDto> queryMasterPlanQuarterSizeDetailPage(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto) {
        if (queryMasterPlanQuarterSizeDetailDto.getIndex() != null && queryMasterPlanQuarterSizeDetailDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanQuarterSizeDetailDto.getIndex(), queryMasterPlanQuarterSizeDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-季度计划尺码明细列表信息
        List<MasterPlanQuarterSizeDetail> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanQuarterSizeDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanQuarterSizeDetail> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanQuarterSizeDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询主计划-季度计划尺码明细条件信息
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 查询主计划-季度计划尺码明细条件
     */
    private QueryWrapper<MasterPlanQuarterSizeDetail> buildQueryWrapper(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanQuarterSizeDetailDto);
    }
}