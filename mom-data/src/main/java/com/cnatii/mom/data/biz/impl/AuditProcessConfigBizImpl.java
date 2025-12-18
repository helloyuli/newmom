package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.data.dao.AuditProcessConfigDao;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.mapper.AuditProcessConfigMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 审核流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Service
public class AuditProcessConfigBizImpl extends ServiceImpl<AuditProcessConfigDao, AuditProcessConfig> implements AuditProcessConfigBiz {

    private final AuditProcessConfigDao dao;

    @Autowired(required = false)
    public AuditProcessConfigBizImpl(AuditProcessConfigDao dao) {
        this.dao = dao;
    }


    /**
     * 新增审核流程配置表信息
     *
     * @param addAuditProcessConfigDto 新增审核流程配置表信息
     * @return 新增审核流程配置表信息
     */
    @Override
    public Boolean add(AuditProcessConfigAddDto addAuditProcessConfigDto) {
        AuditProcessConfig info = AuditProcessConfigMapper.INSTANCE.addDto2Entity(addAuditProcessConfigDto);
        if (addAuditProcessConfigDto.getIsAutoFillSpecial() != null && addAuditProcessConfigDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcessType(StringUtils.defaultString(info.getProcessType()));
        info.setAccountRoleId(StringUtils.defaultString(info.getAccountRoleId()));
        info.setAccountRoleName(StringUtils.defaultString(info.getAccountRoleName()));
        info.setAppointUserId(StringUtils.defaultString(info.getAppointUserId()));
        info.setAppointUserName(StringUtils.defaultString(info.getAppointUserName()));
        info.setReminderMethod(StringUtils.defaultString(info.getReminderMethod()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增审核流程配置表信息
     *
     * @param addAuditProcessConfigDtoList 批量新增审核流程配置表信息
     * @return 批量新增审核流程配置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AuditProcessConfigAddDto> addAuditProcessConfigDtoList) {
        List<AuditProcessConfig> infoList = AuditProcessConfigMapper.INSTANCE.addDtoList2Entity(addAuditProcessConfigDtoList);
        if (addAuditProcessConfigDtoList.get(0).getIsAutoFillSpecial() != null && addAuditProcessConfigDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (AuditProcessConfig info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcessType(StringUtils.defaultString(info.getProcessType()));
            info.setAccountRoleId(StringUtils.defaultString(info.getAccountRoleId()));
            info.setAccountRoleName(StringUtils.defaultString(info.getAccountRoleName()));
            info.setAppointUserId(StringUtils.defaultString(info.getAppointUserId()));
            info.setAppointUserName(StringUtils.defaultString(info.getAppointUserName()));
            info.setReminderMethod(StringUtils.defaultString(info.getReminderMethod()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新审核流程配置表信息
     *
     * @param modifyAuditProcessConfigDto 更新审核流程配置表信息
     * @return 更新审核流程配置表信息
     */
    @Override
    public Boolean update(AuditProcessConfigModifyDto modifyAuditProcessConfigDto) {
        AuditProcessConfig info = AuditProcessConfigMapper.INSTANCE.modifyDto2Entity(modifyAuditProcessConfigDto);
        if (modifyAuditProcessConfigDto.getIsAutoFillSpecial() != null && modifyAuditProcessConfigDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AuditProcessConfig> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AuditProcessConfig::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除审核流程配置表信息
     *
     * @param id 审核流程配置表Id
     * @return 删除审核流程配置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AuditProcessConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AuditProcessConfig::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询审核流程配置表 信息
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 审核流程配置表 信息
     */
    @Override
    public AuditProcessConfig queryByModel(AuditProcessConfigQueryDto queryAuditProcessConfigDto) {
        QueryWrapper<AuditProcessConfig> queryWrapper = buildQueryWrapper(queryAuditProcessConfigDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据审核流程配置表ID查询审核流程配置表信息
     *
     * @param id 审核流程配置表ID
     * @return 根据审核流程配置表ID查询审核流程配置表信息
     */
    @Override
    public AuditProcessConfig queryById(String id) {
        QueryWrapper<AuditProcessConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AuditProcessConfig::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询审核流程配置表列表（不分页）
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 审核流程配置表列表
     */
    @Override
    public List<AuditProcessConfig> queryList(AuditProcessConfigQueryDto queryAuditProcessConfigDto) {

        // 1、查询审核流程配置表列表信息
        return dao.selectList(buildQueryWrapper(queryAuditProcessConfigDto));
    }


    /**
     * 分页查询审核流程配置表列表
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 审核流程配置表列表
     */
    @Override
    public PageInfo<AuditProcessConfigViewDto> queryAuditProcessConfigPage(AuditProcessConfigQueryDto queryAuditProcessConfigDto) {
        if (queryAuditProcessConfigDto.getIndex() != null && queryAuditProcessConfigDto.getSize() != null) {
            PageHelper.startPage(queryAuditProcessConfigDto.getIndex(), queryAuditProcessConfigDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询审核流程配置表列表信息
        List<AuditProcessConfig> infoList = dao.selectList(buildQueryWrapper(queryAuditProcessConfigDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AuditProcessConfig> srcPageInfo = new PageInfo<>(infoList);

        return AuditProcessConfigMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询审核流程配置表条件信息
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 查询审核流程配置表条件
     */
    private QueryWrapper<AuditProcessConfig> buildQueryWrapper(AuditProcessConfigQueryDto queryAuditProcessConfigDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryAuditProcessConfigDto);
    }

}