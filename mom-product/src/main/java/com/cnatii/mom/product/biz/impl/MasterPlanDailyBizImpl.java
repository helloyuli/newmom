package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanDailyBiz;
import com.cnatii.mom.product.biz.MasterPlanMonthlyItemBiz;
import com.cnatii.mom.product.dao.MasterPlanDailyDao;
import com.cnatii.mom.product.dto.add.MasterPlanDailyAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanDailyModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanDailyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyGanttViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyViewDto;
import com.cnatii.mom.product.entity.MasterPlanDaily;
import com.cnatii.mom.product.mapper.MasterPlanDailyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-日计划 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class MasterPlanDailyBizImpl extends ServiceImpl<MasterPlanDailyDao, MasterPlanDaily> implements MasterPlanDailyBiz {

    @Resource
    private MasterPlanDailyDao dao;
    @Resource
    private MasterPlanMonthlyItemBiz masterPlanMonthlyItemBiz;


    /**
     * 新增主计划-日计划信息
     *
     * @param addMasterPlanDailyDto 新增主计划-日计划信息
     * @return 新增主计划-日计划信息
     */
    @Override
    public Boolean add(MasterPlanDailyAddDto addMasterPlanDailyDto) {
        MasterPlanDaily info = MasterPlanDailyMapper.INSTANCE.addDto2Entity(addMasterPlanDailyDto);
        if (addMasterPlanDailyDto.getIsAutoFillSpecial() != null && addMasterPlanDailyDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setMasterPlanMonthlyId(StringUtils.defaultString(info.getMasterPlanMonthlyId()));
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
        info.setTeamId(StringUtils.defaultString(info.getTeamId()));
        info.setTeamName(StringUtils.defaultString(info.getTeamName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setMeasuresDetail(StringUtils.defaultString(info.getMeasuresDetail()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-日计划信息
     *
     * @param addMasterPlanDailyDtoList 批量新增主计划-日计划信息
     * @return 批量新增主计划-日计划信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanDailyAddDto> addMasterPlanDailyDtoList) {
        List<MasterPlanDaily> infoList = MasterPlanDailyMapper.INSTANCE.addDtoList2Entity(addMasterPlanDailyDtoList);
        if (addMasterPlanDailyDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanDailyDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanDaily info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanMonthlyId(StringUtils.defaultString(info.getMasterPlanMonthlyId()));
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
            info.setTeamId(StringUtils.defaultString(info.getTeamId()));
            info.setTeamName(StringUtils.defaultString(info.getTeamName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setMeasuresDetail(StringUtils.defaultString(info.getMeasuresDetail()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-日计划信息
     *
     * @param modifyMasterPlanDailyDto 更新主计划-日计划信息
     * @return 更新主计划-日计划信息
     */
    @Override
    public Boolean update(MasterPlanDailyModifyDto modifyMasterPlanDailyDto) {
        MasterPlanDaily info = MasterPlanDailyMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanDailyDto);
        if (modifyMasterPlanDailyDto.getIsAutoFillSpecial() != null && modifyMasterPlanDailyDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanDaily> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanDaily::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-日计划信息
     *
     * @param id 主计划-日计划Id
     * @return 删除主计划-日计划信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanDaily> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanDaily::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-日计划 信息
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 主计划-日计划 信息
     */
    @Override
    public MasterPlanDaily queryByModel(MasterPlanDailyQueryDto queryMasterPlanDailyDto) {
        QueryWrapper<MasterPlanDaily> queryWrapper = buildQueryWrapper(queryMasterPlanDailyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-日计划ID查询主计划-日计划信息
     *
     * @param id 主计划-日计划ID
     * @return 根据主计划-日计划ID查询主计划-日计划信息
     */
    @Override
    public MasterPlanDaily queryById(String id) {
        QueryWrapper<MasterPlanDaily> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanDaily::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-日计划列表（不分页）
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 主计划-日计划列表
     */
    @Override
    public List<MasterPlanDaily> queryList(MasterPlanDailyQueryDto queryMasterPlanDailyDto) {

        // 1、查询主计划-日计划列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanDailyDto));
    }


    /**
     * 分页查询主计划-日计划列表
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 主计划-日计划列表
     */
    @Override
    public PageInfo<MasterPlanDailyViewDto> queryMasterPlanDailyPage(MasterPlanDailyQueryDto queryMasterPlanDailyDto) {
        if (queryMasterPlanDailyDto.getIndex() != null && queryMasterPlanDailyDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanDailyDto.getIndex(), queryMasterPlanDailyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-日计划列表信息
        List<MasterPlanDaily> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanDailyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanDaily> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanDailyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public PageInfo<MasterPlanDailyGanttViewDto> queryMasterPlanGanttDailyPage(MasterPlanDailyQueryDto queryMasterPlanDailyDto) {
        if (queryMasterPlanDailyDto.getIndex() != null && queryMasterPlanDailyDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanDailyDto.getIndex(), queryMasterPlanDailyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-日计划列表信息
        List<MasterPlanDailyGanttViewDto> infoList = dao.queryMasterPlanGanttDailyPage(queryMasterPlanDailyDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        return new PageInfo<>(infoList);
    }


    /**
     * 组装查询主计划-日计划条件信息
     *
     * @param queryMasterPlanDailyDto 查询主计划-日计划dto
     * @return 查询主计划-日计划条件
     */
    private QueryWrapper<MasterPlanDaily> buildQueryWrapper(MasterPlanDailyQueryDto queryMasterPlanDailyDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanDailyDto);
    }
}
