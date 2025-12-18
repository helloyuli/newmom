package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanBiz;
import com.cnatii.mom.product.dao.BiweeklyPlanDao;
import com.cnatii.mom.product.entity.BiweeklyPlan;
import com.cnatii.mom.product.mapper.BiweeklyPlanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 双周计划表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Service
public class BiweeklyPlanBizImpl extends ServiceImpl<BiweeklyPlanDao, BiweeklyPlan> implements BiweeklyPlanBiz {

    private final BiweeklyPlanDao dao;

    @Autowired(required = false)
    public BiweeklyPlanBizImpl(BiweeklyPlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增双周计划表信息
     *
     * @param addBiweeklyPlanDto 新增双周计划表信息
     * @return 新增双周计划表信息
     */
    @Override
    public Boolean add(BiweeklyPlanAddDto addBiweeklyPlanDto) {
        BiweeklyPlan info = BiweeklyPlanMapper.INSTANCE.addDto2Entity(addBiweeklyPlanDto);
        if (addBiweeklyPlanDto.getIsAutoFillSpecial() != null && addBiweeklyPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBiweeklyPlanDto.getIsAutoFill() != null && addBiweeklyPlanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
        info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
        info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增双周计划表信息
     *
     * @param addBiweeklyPlanDtoList 批量新增双周计划表信息
     * @return 批量新增双周计划表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BiweeklyPlanAddDto> addBiweeklyPlanDtoList) {
        List<BiweeklyPlan> infoList = BiweeklyPlanMapper.INSTANCE.addDtoList2Entity(addBiweeklyPlanDtoList);
        if (addBiweeklyPlanDtoList.get(0).getIsAutoFill() != null && addBiweeklyPlanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBiweeklyPlanDtoList.get(0).getIsAutoFillSpecial() != null && addBiweeklyPlanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BiweeklyPlan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
            info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
            info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新双周计划表信息
     *
     * @param modifyBiweeklyPlanDto 更新双周计划表信息
     * @return 更新双周计划表信息
     */
    @Override
    public Boolean update(BiweeklyPlanModifyDto modifyBiweeklyPlanDto) {
        BiweeklyPlan info = BiweeklyPlanMapper.INSTANCE.modifyDto2Entity(modifyBiweeklyPlanDto);
        if (modifyBiweeklyPlanDto.getIsAutoFillSpecial() != null && modifyBiweeklyPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBiweeklyPlanDto.getIsAutoFill() != null && modifyBiweeklyPlanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BiweeklyPlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BiweeklyPlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除双周计划表信息
     *
     * @param id 双周计划表Id
     * @return 删除双周计划表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BiweeklyPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询双周计划表 信息
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 双周计划表 信息
     */
    @Override
    public BiweeklyPlan queryByModel(BiweeklyPlanQueryDto queryBiweeklyPlanDto) {
        QueryWrapper<BiweeklyPlan> queryWrapper = buildQueryWrapper(queryBiweeklyPlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据双周计划表ID查询双周计划表信息
     *
     * @param id 双周计划表ID
     * @return 根据双周计划表ID查询双周计划表信息
     */
    @Override
    public BiweeklyPlan queryById(String id) {
        QueryWrapper<BiweeklyPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询双周计划表列表（不分页）
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 双周计划表列表
     */
    @Override
    public List<BiweeklyPlan> queryList(BiweeklyPlanQueryDto queryBiweeklyPlanDto) {

        // 1、查询双周计划表列表信息
        return dao.selectList(buildQueryWrapper(queryBiweeklyPlanDto));
    }


    /**
     * 分页查询双周计划表列表
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 双周计划表列表
     */
    @Override
    public PageInfo<BiweeklyPlanViewDto> queryBiweeklyPlanPage(BiweeklyPlanQueryDto queryBiweeklyPlanDto) {
        if (queryBiweeklyPlanDto.getIndex() != null && queryBiweeklyPlanDto.getSize() != null) {
            PageHelper.startPage(queryBiweeklyPlanDto.getIndex(), queryBiweeklyPlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询双周计划表列表信息
        List<BiweeklyPlan> infoList = dao.selectList(buildQueryWrapper(queryBiweeklyPlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BiweeklyPlan> srcPageInfo = new PageInfo<>(infoList);

        return BiweeklyPlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<BiweeklyPlan> queryBiweeklyPlanEntityPage(BiweeklyPlanQueryDto planQueryDto) {
        if (planQueryDto.getIndex() != null && planQueryDto.getSize() != null) {
            PageHelper.startPage(planQueryDto.getIndex(), planQueryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询双周计划表列表信息
        List<BiweeklyPlan> infoList = dao.selectList(buildQueryWrapper(planQueryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }


    /**
     * 组装查询双周计划表条件信息
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 查询双周计划表条件
     */
    private QueryWrapper<BiweeklyPlan> buildQueryWrapper(BiweeklyPlanQueryDto queryBiweeklyPlanDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryBiweeklyPlanDto);
    }
}
