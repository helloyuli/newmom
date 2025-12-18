package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanViewDto;
import com.cnatii.mom.product.biz.PrePlanBiz;
import com.cnatii.mom.product.dao.PrePlanDao;
import com.cnatii.mom.product.entity.PrePlan;
import com.cnatii.mom.product.mapper.PrePlanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 产前计划 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanBizImpl extends ServiceImpl<PrePlanDao, PrePlan> implements PrePlanBiz {

    private final PrePlanDao dao;

    @Autowired(required = false)
    public PrePlanBizImpl(PrePlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划信息
     *
     * @param addPrePlanDto 新增产前计划信息
     * @return 新增产前计划信息
     */
    @Override
    public Boolean add(PrePlanAddDto addPrePlanDto) {
        PrePlan info = PrePlanMapper.INSTANCE.addDto2Entity(addPrePlanDto);
        if (addPrePlanDto.getIsAutoFillSpecial() != null && addPrePlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanDto.getIsAutoFill() != null && addPrePlanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanNo(StringUtils.defaultString(info.getPlanNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前计划信息
     *
     * @param addPrePlanDtoList 批量新增产前计划信息
     * @return 批量新增产前计划信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanAddDto> addPrePlanDtoList) {
        List<PrePlan> infoList = PrePlanMapper.INSTANCE.addDtoList2Entity(addPrePlanDtoList);
        if (addPrePlanDtoList.get(0).getIsAutoFill() != null && addPrePlanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanNo(StringUtils.defaultString(info.getPlanNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划信息
     *
     * @param modifyPrePlanDto 更新产前计划信息
     * @return 更新产前计划信息
     */
    @Override
    public Boolean update(PrePlanModifyDto modifyPrePlanDto) {
        PrePlan info = PrePlanMapper.INSTANCE.modifyDto2Entity(modifyPrePlanDto);
        if (modifyPrePlanDto.getIsAutoFillSpecial() != null && modifyPrePlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanDto.getIsAutoFill() != null && modifyPrePlanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划信息
     *
     * @param id 产前计划Id
     * @return 删除产前计划信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划 信息
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 产前计划 信息
     */
    @Override
    public PrePlan queryByModel(PrePlanQueryDto queryPrePlanDto) {
        QueryWrapper<PrePlan> queryWrapper = buildQueryWrapper(queryPrePlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划ID查询产前计划信息
     *
     * @param id 产前计划ID
     * @return 根据产前计划ID查询产前计划信息
     */
    @Override
    public PrePlan queryById(String id) {
        QueryWrapper<PrePlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划列表（不分页）
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 产前计划列表
     */
    @Override
    public List<PrePlan> queryList(PrePlanQueryDto queryPrePlanDto) {

        // 1、查询产前计划列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanDto));
    }


    /**
     * 分页查询产前计划列表
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 产前计划列表
     */
    @Override
    public PageInfo<PrePlanViewDto> queryPrePlanPage(PrePlanQueryDto queryPrePlanDto) {
        if (queryPrePlanDto.getIndex() != null && queryPrePlanDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanDto.getIndex(), queryPrePlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划列表信息
        List<PrePlan> infoList = dao.selectList(buildQueryWrapper(queryPrePlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlan> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前计划条件信息
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 查询产前计划条件
     */
    private QueryWrapper<PrePlan> buildQueryWrapper(PrePlanQueryDto queryPrePlanDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanDto);
    }
}
