package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.product.biz.MasterPlanBiz;
import com.cnatii.mom.product.dao.MasterPlanDao;
import com.cnatii.mom.product.entity.MasterPlan;
import com.cnatii.mom.product.mapper.MasterPlanMapper;
import com.cnatii.mom.product.vo.output.MasterPlanIAllocationVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Service
public class MasterPlanBizImpl extends ServiceImpl<MasterPlanDao, MasterPlan> implements MasterPlanBiz {

    private final MasterPlanDao dao;

    @Autowired(required = false)
    public MasterPlanBizImpl(MasterPlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划表信息
     *
     * @param addMasterPlanDto 新增主计划表信息
     * @return 新增主计划表信息
     */
    @Override
    public Boolean add(MasterPlanAddDto addMasterPlanDto) {
        MasterPlan info = MasterPlanMapper.INSTANCE.addDto2Entity(addMasterPlanDto);
        if (addMasterPlanDto.getIsAutoFillSpecial() != null && addMasterPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addMasterPlanDto.getIsAutoFill() != null && addMasterPlanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
        info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
        info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
        info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划表信息
     *
     * @param addMasterPlanDtoList 批量新增主计划表信息
     * @return 批量新增主计划表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanAddDto> addMasterPlanDtoList) {
        List<MasterPlan> infoList = MasterPlanMapper.INSTANCE.addDtoList2Entity(addMasterPlanDtoList);
        if (addMasterPlanDtoList.get(0).getIsAutoFill() != null && addMasterPlanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addMasterPlanDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (MasterPlan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
            info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
            info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
            info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划表信息
     *
     * @param modifyMasterPlanDto 更新主计划表信息
     * @return 更新主计划表信息
     */
    @Override
    public Boolean update(MasterPlanModifyDto modifyMasterPlanDto) {
        MasterPlan info = MasterPlanMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanDto);
        if (modifyMasterPlanDto.getIsAutoFillSpecial() != null && modifyMasterPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyMasterPlanDto.getIsAutoFill() != null && modifyMasterPlanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划表信息
     *
     * @param id 主计划表Id
     * @return 删除主计划表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划表 信息
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 主计划表 信息
     */
    @Override
    public MasterPlan queryByModel(MasterPlanQueryDto queryMasterPlanDto) {
        QueryWrapper<MasterPlan> queryWrapper = buildQueryWrapper(queryMasterPlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划表ID查询主计划表信息
     *
     * @param id 主计划表ID
     * @return 根据主计划表ID查询主计划表信息
     */
    @Override
    public MasterPlan queryById(String id) {
        QueryWrapper<MasterPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划表列表（不分页）
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 主计划表列表
     */
    @Override
    public List<MasterPlan> queryList(MasterPlanQueryDto queryMasterPlanDto) {

        // 1、查询主计划表列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanDto));
    }


    /**
     * 分页查询主计划表列表
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 主计划表列表
     */
    @Override
    public PageInfo<MasterPlanViewDto> queryMasterPlanPage(MasterPlanQueryDto queryMasterPlanDto) {
        if (queryMasterPlanDto.getIndex() != null && queryMasterPlanDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanDto.getIndex(), queryMasterPlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划表列表信息
        List<MasterPlan> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlan> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<MasterPlanIAllocationVo> queryAllocationData(MasterPlanQueryDto masterPlanQueryDto) {
        return dao.queryAllocationData(masterPlanQueryDto);
    }

    @Override
    public List<MasterPlan> queryByWrapper(QueryWrapper<MasterPlan> planQueryWrapper) {
        return dao.selectList(planQueryWrapper);
    }


    /**
     * 组装查询主计划表条件信息
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 查询主计划表条件
     */
    private QueryWrapper<MasterPlan> buildQueryWrapper(MasterPlanQueryDto queryMasterPlanDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanDto);
    }
}
