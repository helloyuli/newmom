package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.product.biz.MasterPlanSettingBiz;
import com.cnatii.mom.product.dao.MasterPlanSettingDao;
import com.cnatii.mom.product.dto.add.MasterPlanSettingAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanSettingModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanSettingQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanSettingViewDto;
import com.cnatii.mom.product.entity.MasterPlanSetting;
import com.cnatii.mom.product.mapper.MasterPlanSettingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主计划-预排设置 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Service
public class MasterPlanSettingBizImpl extends ServiceImpl<MasterPlanSettingDao, MasterPlanSetting> implements MasterPlanSettingBiz {

    private final MasterPlanSettingDao dao;

    @Autowired(required = false)
    public MasterPlanSettingBizImpl(MasterPlanSettingDao dao) {
        this.dao = dao;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveSetting(MasterPlanSettingAddDto addDto) {
        List<MasterPlanSetting> list = dao.selectList(QueryWrapperUtil.buildQueryWrapper(MasterPlanSettingQueryDto.builder().build()));
        
        if (CollUtil.isEmpty(list)) {
            return this.add(addDto);
        }
        
        MasterPlanSetting first = list.get(0);
        boolean result = this.update(MasterPlanSettingModifyDto.builder()
                .id(first.getId())
                .flexibleType(addDto.getFlexibleType())
                .flexibleDays(addDto.getFlexibleDays())
                .build());
        
        if (list.size() > 1) {
            List<String> delIds = list.stream()
                    .skip(1)
                    .map(MasterPlanSetting::getId)
                    .toList();
            this.removeBatchByIds(delIds);
        }
        
        return result;
    }

    /**
     * 新增主计划-预排设置信息
     *
     * @param addMasterPlanSettingDto 新增主计划-预排设置信息
     * @return 新增主计划-预排设置信息
     */
    @Override
    public Boolean add(MasterPlanSettingAddDto addMasterPlanSettingDto) {
        MasterPlanSetting info = MasterPlanSettingMapper.INSTANCE.addDto2Entity(addMasterPlanSettingDto);
        if (addMasterPlanSettingDto.getIsAutoFillSpecial() != null && addMasterPlanSettingDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主计划-预排设置信息
     *
     * @param addMasterPlanSettingDtoList 批量新增主计划-预排设置信息
     * @return 批量新增主计划-预排设置信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MasterPlanSettingAddDto> addMasterPlanSettingDtoList) {
        List<MasterPlanSetting> infoList = MasterPlanSettingMapper.INSTANCE.addDtoList2Entity(addMasterPlanSettingDtoList);
        if (addMasterPlanSettingDtoList.get(0).getIsAutoFillSpecial() != null && addMasterPlanSettingDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MasterPlanSetting info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新主计划-预排设置信息
     *
     * @param modifyMasterPlanSettingDto 更新主计划-预排设置信息
     * @return 更新主计划-预排设置信息
     */
    @Override
    public Boolean update(MasterPlanSettingModifyDto modifyMasterPlanSettingDto) {
        MasterPlanSetting info = MasterPlanSettingMapper.INSTANCE.modifyDto2Entity(modifyMasterPlanSettingDto);
        if (modifyMasterPlanSettingDto.getIsAutoFillSpecial() != null && modifyMasterPlanSettingDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MasterPlanSetting> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MasterPlanSetting::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主计划-预排设置信息
     *
     * @param id 主计划-预排设置Id
     * @return 删除主计划-预排设置信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MasterPlanSetting> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanSetting::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主计划-预排设置 信息
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 主计划-预排设置 信息
     */
    @Override
    public MasterPlanSetting queryByModel(MasterPlanSettingQueryDto queryMasterPlanSettingDto) {
        QueryWrapper<MasterPlanSetting> queryWrapper = buildQueryWrapper(queryMasterPlanSettingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主计划-预排设置ID查询主计划-预排设置信息
     *
     * @param id 主计划-预排设置ID
     * @return 根据主计划-预排设置ID查询主计划-预排设置信息
     */
    @Override
    public MasterPlanSetting queryById(String id) {
        QueryWrapper<MasterPlanSetting> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MasterPlanSetting::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主计划-预排设置列表（不分页）
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 主计划-预排设置列表
     */
    @Override
    public List<MasterPlanSetting> queryList(MasterPlanSettingQueryDto queryMasterPlanSettingDto) {

        // 1、查询主计划-预排设置列表信息
        return dao.selectList(buildQueryWrapper(queryMasterPlanSettingDto));
    }


    /**
     * 分页查询主计划-预排设置列表
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 主计划-预排设置列表
     */
    @Override
    public PageInfo<MasterPlanSettingViewDto> queryMasterPlanSettingPage(MasterPlanSettingQueryDto queryMasterPlanSettingDto) {
        if (queryMasterPlanSettingDto.getIndex() != null && queryMasterPlanSettingDto.getSize() != null) {
            PageHelper.startPage(queryMasterPlanSettingDto.getIndex(), queryMasterPlanSettingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主计划-预排设置列表信息
        List<MasterPlanSetting> infoList = dao.selectList(buildQueryWrapper(queryMasterPlanSettingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MasterPlanSetting> srcPageInfo = new PageInfo<>(infoList);

        return MasterPlanSettingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询主计划-预排设置条件信息
     *
     * @param queryMasterPlanSettingDto 查询主计划-预排设置dto
     * @return 查询主计划-预排设置条件
     */
    private QueryWrapper<MasterPlanSetting> buildQueryWrapper(MasterPlanSettingQueryDto queryMasterPlanSettingDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMasterPlanSettingDto);
    }
}