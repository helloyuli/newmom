package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingDeptViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingDeptBiz;
import com.cnatii.mom.product.dao.PrePlanMeetingDeptDao;
import com.cnatii.mom.product.entity.PrePlanMeetingDept;
import com.cnatii.mom.product.mapper.PrePlanMeetingDeptMapper;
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
public class PrePlanMeetingDeptBizImpl extends ServiceImpl<PrePlanMeetingDeptDao, PrePlanMeetingDept> implements PrePlanMeetingDeptBiz {

    private final PrePlanMeetingDeptDao dao;

    @Autowired(required = false)
    public PrePlanMeetingDeptBizImpl(PrePlanMeetingDeptDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addPrePlanMeetingDeptDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(PrePlanMeetingDeptAddDto addPrePlanMeetingDeptDto) {
        PrePlanMeetingDept info = PrePlanMeetingDeptMapper.INSTANCE.addDto2Entity(addPrePlanMeetingDeptDto);
        if (addPrePlanMeetingDeptDto.getIsAutoFillSpecial() != null && addPrePlanMeetingDeptDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanMeetingDeptDto.getIsAutoFill() != null && addPrePlanMeetingDeptDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMeetingId(StringUtils.defaultString(info.getMeetingId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setDeptUserId(StringUtils.defaultString(info.getDeptUserId()));
        info.setDeptUserName(StringUtils.defaultString(info.getDeptUserName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addPrePlanMeetingDeptDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanMeetingDeptAddDto> addPrePlanMeetingDeptDtoList) {
        List<PrePlanMeetingDept> infoList = PrePlanMeetingDeptMapper.INSTANCE.addDtoList2Entity(addPrePlanMeetingDeptDtoList);
        if (addPrePlanMeetingDeptDtoList.get(0).getIsAutoFill() != null && addPrePlanMeetingDeptDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanMeetingDeptDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanMeetingDeptDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanMeetingDept info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMeetingId(StringUtils.defaultString(info.getMeetingId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setDeptUserId(StringUtils.defaultString(info.getDeptUserId()));
            info.setDeptUserName(StringUtils.defaultString(info.getDeptUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyPrePlanMeetingDeptDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(PrePlanMeetingDeptModifyDto modifyPrePlanMeetingDeptDto) {
        PrePlanMeetingDept info = PrePlanMeetingDeptMapper.INSTANCE.modifyDto2Entity(modifyPrePlanMeetingDeptDto);
        if (modifyPrePlanMeetingDeptDto.getIsAutoFillSpecial() != null && modifyPrePlanMeetingDeptDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanMeetingDeptDto.getIsAutoFill() != null && modifyPrePlanMeetingDeptDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanMeetingDept> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanMeetingDept::getId, info.getId());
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
        QueryWrapper<PrePlanMeetingDept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeetingDept::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryPrePlanMeetingDeptDto 查询dto
     * @return 信息
     */
    @Override
    public PrePlanMeetingDept queryByModel(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto) {
        QueryWrapper<PrePlanMeetingDept> queryWrapper = buildQueryWrapper(queryPrePlanMeetingDeptDto);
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
    public PrePlanMeetingDept queryById(String id) {
        QueryWrapper<PrePlanMeetingDept> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeetingDept::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryPrePlanMeetingDeptDto 查询dto
     * @return 列表
     */
    @Override
    public List<PrePlanMeetingDept> queryList(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanMeetingDeptDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryPrePlanMeetingDeptDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<PrePlanMeetingDeptViewDto> queryPrePlanMeetingDeptPage(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto) {
        if (queryPrePlanMeetingDeptDto.getIndex() != null && queryPrePlanMeetingDeptDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanMeetingDeptDto.getIndex(), queryPrePlanMeetingDeptDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<PrePlanMeetingDept> infoList = dao.selectList(buildQueryWrapper(queryPrePlanMeetingDeptDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanMeetingDept> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanMeetingDeptMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询条件信息
     *
     * @param queryPrePlanMeetingDeptDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<PrePlanMeetingDept> buildQueryWrapper(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanMeetingDeptDto);
    }
}
