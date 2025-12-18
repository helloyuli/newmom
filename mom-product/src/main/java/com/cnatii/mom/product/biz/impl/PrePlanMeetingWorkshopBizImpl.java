package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingWorkshopAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingWorkshopModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingWorkshopQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingWorkshopViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingWorkshopBiz;
import com.cnatii.mom.product.dao.PrePlanMeetingWorkshopDao;
import com.cnatii.mom.product.entity.PrePlanMeetingWorkshop;
import com.cnatii.mom.product.mapper.PrePlanMeetingWorkshopMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
@Service
public class PrePlanMeetingWorkshopBizImpl extends ServiceImpl<PrePlanMeetingWorkshopDao, PrePlanMeetingWorkshop> implements PrePlanMeetingWorkshopBiz {

    private final PrePlanMeetingWorkshopDao dao;

    @Autowired(required = false)
    public PrePlanMeetingWorkshopBizImpl(PrePlanMeetingWorkshopDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addPrePlanMeetingWorkshopDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(PrePlanMeetingWorkshopAddDto addPrePlanMeetingWorkshopDto) {
        PrePlanMeetingWorkshop info = PrePlanMeetingWorkshopMapper.INSTANCE.addDto2Entity(addPrePlanMeetingWorkshopDto);
        if (addPrePlanMeetingWorkshopDto.getIsAutoFillSpecial() != null && addPrePlanMeetingWorkshopDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanMeetingWorkshopDto.getIsAutoFill() != null && addPrePlanMeetingWorkshopDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMeetingId(StringUtils.defaultString(info.getMeetingId()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addPrePlanMeetingWorkshopDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanMeetingWorkshopAddDto> addPrePlanMeetingWorkshopDtoList) {
        List<PrePlanMeetingWorkshop> infoList = PrePlanMeetingWorkshopMapper.INSTANCE.addDtoList2Entity(addPrePlanMeetingWorkshopDtoList);
        if (addPrePlanMeetingWorkshopDtoList.get(0).getIsAutoFill() != null && addPrePlanMeetingWorkshopDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanMeetingWorkshopDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanMeetingWorkshopDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanMeetingWorkshop info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMeetingId(StringUtils.defaultString(info.getMeetingId()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyPrePlanMeetingWorkshopDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(PrePlanMeetingWorkshopModifyDto modifyPrePlanMeetingWorkshopDto) {
        PrePlanMeetingWorkshop info = PrePlanMeetingWorkshopMapper.INSTANCE.modifyDto2Entity(modifyPrePlanMeetingWorkshopDto);
        if (modifyPrePlanMeetingWorkshopDto.getIsAutoFillSpecial() != null && modifyPrePlanMeetingWorkshopDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanMeetingWorkshopDto.getIsAutoFill() != null && modifyPrePlanMeetingWorkshopDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanMeetingWorkshop> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanMeetingWorkshop::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanMeetingWorkshop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeetingWorkshop::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryPrePlanMeetingWorkshopDto 查询dto
     * @return 信息
     */
    @Override
    public PrePlanMeetingWorkshop queryByModel(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto) {
        QueryWrapper<PrePlanMeetingWorkshop> queryWrapper = buildQueryWrapper(queryPrePlanMeetingWorkshopDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public PrePlanMeetingWorkshop queryById(String id) {
        QueryWrapper<PrePlanMeetingWorkshop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeetingWorkshop::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryPrePlanMeetingWorkshopDto 查询dto
     * @return 列表
     */
    @Override
    public List<PrePlanMeetingWorkshop> queryList(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanMeetingWorkshopDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryPrePlanMeetingWorkshopDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<PrePlanMeetingWorkshopViewDto> queryPrePlanMeetingWorkshopPage(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto) {
        if (queryPrePlanMeetingWorkshopDto.getIndex() != null && queryPrePlanMeetingWorkshopDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanMeetingWorkshopDto.getIndex(), queryPrePlanMeetingWorkshopDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<PrePlanMeetingWorkshop> infoList = dao.selectList(buildQueryWrapper(queryPrePlanMeetingWorkshopDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanMeetingWorkshop> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanMeetingWorkshopMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryPrePlanMeetingWorkshopDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<PrePlanMeetingWorkshop> buildQueryWrapper(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanMeetingWorkshopDto);
    }
}
