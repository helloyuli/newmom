package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.enums.product.MasterPlanStatusEnum;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanMonthlyBiz;
import com.cnatii.mom.product.dao.MasterPlanMonthlyDao;
import com.cnatii.mom.product.dto.add.MasterPlanMonthlyAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthly;
import com.cnatii.mom.product.mapper.MasterPlanMonthlyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-月度计划 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Service
public class MasterPlanMonthlyBizImpl extends ServiceImpl<MasterPlanMonthlyDao, MasterPlanMonthly> implements MasterPlanMonthlyBiz {

    private final MasterPlanMonthlyDao dao;

    @Autowired(required = false)
    public MasterPlanMonthlyBizImpl(MasterPlanMonthlyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主计划-月度计划信息
     *
     * @param addMasterPlanMonthlyDto 新增主计划-月度计划信息
     * @return 新增主计划-月度计划信息
     */
    @Override
    public Boolean add(MasterPlanMonthlyAddDto addMasterPlanMonthlyDto) {
        MasterPlanMonthly info = MasterPlanMonthlyMapper.INSTANCE.addDto2Entity(addMasterPlanMonthlyDto);
        if (addMasterPlanMonthlyDto.getIsAutoFillSpecial() != null && addMasterPlanMonthlyDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setMasterPlanQuarterId(StringUtils.defaultString(info.getMasterPlanQuarterId()));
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

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-月度计划信息
     *
     * @param addMasterPlanMonthlyDtoList 批量新增主计划-月度计划信息
     * @return 批量新增主计划-月度计划信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanMonthlyAddDto> addMasterPlanMonthlyDtoList) {
        List<MasterPlanMonthly> infoList = MasterPlanMonthlyMapper.INSTANCE.addDtoList2Entity(addMasterPlanMonthlyDtoList);
        if (addMasterPlanMonthlyDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanMonthlyDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanMonthly info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setMasterPlanQuarterId(StringUtils.defaultString(info.getMasterPlanQuarterId()));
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

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-月度计划信息
     *
     * @param modifyMasterPlanMonthlyDto 更新主计划-月度计划信息
     * @return 更新主计划-月度计划信息
     */
    @Override
    public Boolean update(MasterPlanMonthlyModifyDto modifyMasterPlanMonthlyDto) {
        MasterPlanMonthly info = MasterPlanMonthlyMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanMonthlyDto);
        if (modifyMasterPlanMonthlyDto.getIsAutoFillSpecial() != null && modifyMasterPlanMonthlyDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanMonthly> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanMonthly::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-月度计划信息
     *
     * @param id 主计划-月度计划Id
     * @return 删除主计划-月度计划信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanMonthly> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanMonthly::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-月度计划 信息
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 主计划-月度计划 信息
     */
    @Override
    public MasterPlanMonthly queryByModel(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto) {
        QueryWrapper<MasterPlanMonthly> queryWrapper = buildQueryWrapper(queryMasterPlanMonthlyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-月度计划ID查询主计划-月度计划信息
     *
     * @param id 主计划-月度计划ID
     * @return 根据主计划-月度计划ID查询主计划-月度计划信息
     */
    @Override
    public MasterPlanMonthly queryById(String id) {
        QueryWrapper<MasterPlanMonthly> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanMonthly::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-月度计划列表（不分页）
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 主计划-月度计划列表
     */
    @Override
    public List<MasterPlanMonthly> queryList(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto) {

        // 1、查询主计划-月度计划列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanMonthlyDto));
    }


    /**
     * 分页查询主计划-月度计划列表
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 主计划-月度计划列表
     */
    @Override
    public PageInfo<MasterPlanMonthlyViewDto> queryMasterPlanMonthlyPage(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto) {
        if (queryMasterPlanMonthlyDto.getIndex() != null && queryMasterPlanMonthlyDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanMonthlyDto.getIndex(), queryMasterPlanMonthlyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-月度计划列表信息
        List<MasterPlanMonthly> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanMonthlyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanMonthly> srcPageInfo = new PageInfo<>(infoList);

        PageInfo<MasterPlanMonthlyViewDto> dstPageInfo = MasterPlanMonthlyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);

        dstPageInfo.getList().forEach(info -> {
            info.setPlanStatusName(MasterPlanStatusEnum.getNameByCode(info.getPlanStatus()));
        });

        return dstPageInfo;
    }

    /**
     * 组装查询主计划-月度计划条件信息
     *
     * @param queryMasterPlanMonthlyDto 查询主计划-月度计划dto
     * @return 查询主计划-月度计划条件
     */
    private QueryWrapper<MasterPlanMonthly> buildQueryWrapper(MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanMonthlyDto);
    }
}
