package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanInspectAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanInspectViewDto;
import com.cnatii.mom.product.biz.PrePlanInspectBiz;
import com.cnatii.mom.product.dao.PrePlanInspectDao;
import com.cnatii.mom.product.entity.PrePlanInspect;
import com.cnatii.mom.product.mapper.PrePlanInspectMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 封样品检 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Service
public class PrePlanInspectBizImpl extends ServiceImpl<PrePlanInspectDao, PrePlanInspect> implements PrePlanInspectBiz {

    private final PrePlanInspectDao dao;

    @Autowired(required = false)
    public PrePlanInspectBizImpl(PrePlanInspectDao dao) {
        this.dao = dao;
    }


    /**
     * 新增封样品检信息
     *
     * @param addPrePlanInspectDto 新增封样品检信息
     * @return 新增封样品检信息
     */
    @Override
    public Boolean add(PrePlanInspectAddDto addPrePlanInspectDto) {
        PrePlanInspect info = PrePlanInspectMapper.INSTANCE.addDto2Entity(addPrePlanInspectDto);
        if (addPrePlanInspectDto.getIsAutoFillSpecial() != null && addPrePlanInspectDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanInspectDto.getIsAutoFill() != null && addPrePlanInspectDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setInspectNo(StringUtils.defaultString(info.getInspectNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setInternalInspecPerson(StringUtils.defaultString(info.getInternalInspecPerson()));
        info.setInternalInspecPersonName(StringUtils.defaultString(info.getInternalInspecPersonName()));
        info.setInternalInspecMemo(StringUtils.defaultString(info.getInternalInspecMemo()));
        info.setExternalInspecPerson(StringUtils.defaultString(info.getExternalInspecPerson()));
        info.setExternalInspecPersonName(StringUtils.defaultString(info.getExternalInspecPersonName()));
        info.setExternalInspecMemo(StringUtils.defaultString(info.getExternalInspecMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增封样品检信息
     *
     * @param addPrePlanInspectDtoList 批量新增封样品检信息
     * @return 批量新增封样品检信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanInspectAddDto> addPrePlanInspectDtoList) {
        List<PrePlanInspect> infoList = PrePlanInspectMapper.INSTANCE.addDtoList2Entity(addPrePlanInspectDtoList);
        if (addPrePlanInspectDtoList.get(0).getIsAutoFill() != null && addPrePlanInspectDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanInspectDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanInspectDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanInspect info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setInspectNo(StringUtils.defaultString(info.getInspectNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setInternalInspecPerson(StringUtils.defaultString(info.getInternalInspecPerson()));
            info.setInternalInspecPersonName(StringUtils.defaultString(info.getInternalInspecPersonName()));
            info.setInternalInspecMemo(StringUtils.defaultString(info.getInternalInspecMemo()));
            info.setExternalInspecPerson(StringUtils.defaultString(info.getExternalInspecPerson()));
            info.setExternalInspecPersonName(StringUtils.defaultString(info.getExternalInspecPersonName()));
            info.setExternalInspecMemo(StringUtils.defaultString(info.getExternalInspecMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新封样品检信息
     *
     * @param modifyPrePlanInspectDto 更新封样品检信息
     * @return 更新封样品检信息
     */
    @Override
    public Boolean update(PrePlanInspectModifyDto modifyPrePlanInspectDto) {
        PrePlanInspect info = PrePlanInspectMapper.INSTANCE.modifyDto2Entity(modifyPrePlanInspectDto);
        if (modifyPrePlanInspectDto.getIsAutoFillSpecial() != null && modifyPrePlanInspectDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanInspectDto.getIsAutoFill() != null && modifyPrePlanInspectDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanInspect> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanInspect::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除封样品检信息
     *
     * @param id 封样品检Id
     * @return 删除封样品检信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanInspect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanInspect::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询封样品检 信息
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 封样品检 信息
     */
    @Override
    public PrePlanInspect queryByModel(PrePlanInspectQueryDto queryPrePlanInspectDto) {
        QueryWrapper<PrePlanInspect> queryWrapper = buildQueryWrapper(queryPrePlanInspectDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据封样品检ID查询封样品检信息
     *
     * @param id 封样品检ID
     * @return 根据封样品检ID查询封样品检信息
     */
    @Override
    public PrePlanInspect queryById(String id) {
        QueryWrapper<PrePlanInspect> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanInspect::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询封样品检列表（不分页）
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 封样品检列表
     */
    @Override
    public List<PrePlanInspect> queryList(PrePlanInspectQueryDto queryPrePlanInspectDto) {

        // 1、查询封样品检列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanInspectDto));
    }


    /**
     * 分页查询封样品检列表
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 封样品检列表
     */
    @Override
    public PageInfo<PrePlanInspectViewDto> queryPrePlanInspectPage(PrePlanInspectQueryDto queryPrePlanInspectDto) {
        if (queryPrePlanInspectDto.getIndex() != null && queryPrePlanInspectDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanInspectDto.getIndex(), queryPrePlanInspectDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询封样品检列表信息
        List<PrePlanInspect> infoList = dao.selectList(buildQueryWrapper(queryPrePlanInspectDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanInspect> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanInspectMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询封样品检条件信息
     *
     * @param queryPrePlanInspectDto 查询封样品检dto
     * @return 查询封样品检条件
     */
    private QueryWrapper<PrePlanInspect> buildQueryWrapper(PrePlanInspectQueryDto queryPrePlanInspectDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanInspectDto);
    }
}
