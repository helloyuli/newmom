package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.InstructSettingSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingSortViewDto;
import com.cnatii.mom.product.biz.InstructSettingSortBiz;
import com.cnatii.mom.product.dao.InstructSettingSortDao;
import com.cnatii.mom.product.entity.InstructSettingSort;
import com.cnatii.mom.product.mapper.InstructSettingSortMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工作指令单裁款式设置 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
@Service
public class InstructSettingSortBizImpl extends ServiceImpl<InstructSettingSortDao, InstructSettingSort> implements InstructSettingSortBiz {

    private final InstructSettingSortDao dao;

    @Autowired(required = false)
    public InstructSettingSortBizImpl(InstructSettingSortDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工作指令单裁款式设置信息
     *
     * @param addInstructSettingSortDto 新增工作指令单裁款式设置信息
     * @return 新增工作指令单裁款式设置信息
     */
    @Override
    public InstructSettingSort add(InstructSettingSortAddDto addInstructSettingSortDto) {
        InstructSettingSort info = InstructSettingSortMapper.INSTANCE.addDto2Entity(addInstructSettingSortDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setMergingRuleBrandId(StringUtils.defaultString(info.getMergingRuleBrandId()));
        info.setCountryIdJoint(StringUtils.defaultString(info.getCountryIdJoint()));
        info.setCountryNameJoint(StringUtils.defaultString(info.getCountryNameJoint()));
        info.setBatchNo(StringUtils.defaultString(info.getBatchNo()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));

        if (dao.insert(info) < 0){
            throw new ServiceException("保存失败");
        }

        return info;
    }


    /**
     * 批量新增工作指令单裁款式设置信息
     *
     * @param addInstructSettingSortDtoList 批量新增工作指令单裁款式设置信息
     * @return 批量新增工作指令单裁款式设置信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructSettingSortAddDto> addInstructSettingSortDtoList) {
        List<InstructSettingSort> infoList = InstructSettingSortMapper.INSTANCE.addDtoList2Entity(addInstructSettingSortDtoList);

        int size = infoList.size();
        int count = 0;
        for (InstructSettingSort info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setMergingRuleBrandId(StringUtils.defaultString(info.getMergingRuleBrandId()));
            info.setCountryIdJoint(StringUtils.defaultString(info.getCountryIdJoint()));
            info.setCountryNameJoint(StringUtils.defaultString(info.getCountryNameJoint()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setBatchNo(StringUtils.defaultString(info.getBatchNo()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工作指令单裁款式设置信息
     *
     * @param modifyInstructSettingSortDto 更新工作指令单裁款式设置信息
     * @return 更新工作指令单裁款式设置信息
     */
    @Override
    public Boolean update(InstructSettingSortModifyDto modifyInstructSettingSortDto) {
        InstructSettingSort info = InstructSettingSortMapper.INSTANCE.modifyDto2Entity(modifyInstructSettingSortDto);

        UpdateWrapper<InstructSettingSort> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructSettingSort::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工作指令单裁款式设置信息
     *
     * @param id 工作指令单裁款式设置Id
     * @return 删除工作指令单裁款式设置信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructSettingSort> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSettingSort::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工作指令单裁款式设置 信息
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 工作指令单裁款式设置 信息
     */
    @Override
    public InstructSettingSort queryByModel(InstructSettingSortQueryDto queryInstructSettingSortDto) {
        QueryWrapper<InstructSettingSort> queryWrapper = buildQueryWrapper(queryInstructSettingSortDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工作指令单裁款式设置ID查询工作指令单裁款式设置信息
     *
     * @param id 工作指令单裁款式设置ID
     * @return 根据工作指令单裁款式设置ID查询工作指令单裁款式设置信息
     */
    @Override
    public InstructSettingSort queryById(String id) {
        QueryWrapper<InstructSettingSort> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructSettingSort::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工作指令单裁款式设置列表（不分页）
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 工作指令单裁款式设置列表
     */
    @Override
    public List<InstructSettingSort> queryList(InstructSettingSortQueryDto queryInstructSettingSortDto) {

        // 1、查询工作指令单裁款式设置列表信息
        return dao.selectList(buildQueryWrapper(queryInstructSettingSortDto));
    }


    /**
     * 分页查询工作指令单裁款式设置列表
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 工作指令单裁款式设置列表
     */
    @Override
    public PageInfo<InstructSettingSortViewDto> queryInstructSettingSortPage(InstructSettingSortQueryDto queryInstructSettingSortDto) {
        if (queryInstructSettingSortDto.getIndex() != null && queryInstructSettingSortDto.getSize() != null) {
            PageHelper.startPage(queryInstructSettingSortDto.getIndex(), queryInstructSettingSortDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工作指令单裁款式设置列表信息
        List<InstructSettingSort> infoList = dao.selectList(buildQueryWrapper(queryInstructSettingSortDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructSettingSort> srcPageInfo = new PageInfo<>(infoList);

        return InstructSettingSortMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工作指令单裁款式设置条件信息
     *
     * @param queryInstructSettingSortDto 查询工作指令单裁款式设置dto
     * @return 查询工作指令单裁款式设置条件
     */
    private QueryWrapper<InstructSettingSort> buildQueryWrapper(InstructSettingSortQueryDto queryInstructSettingSortDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryInstructSettingSortDto);
    }
}
