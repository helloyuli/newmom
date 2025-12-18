package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.data.dto.add.AuditProcessAppointAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessAppointModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessAppointViewDto;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.data.dao.AuditProcessAppointDao;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.mapper.AuditProcessAppointMapper;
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
 * 审核流程配置指定表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@Service
public class AuditProcessAppointBizImpl extends ServiceImpl<AuditProcessAppointDao, AuditProcessAppoint> implements AuditProcessAppointBiz {

    private final AuditProcessAppointDao dao;

    @Autowired(required = false)
    public AuditProcessAppointBizImpl(AuditProcessAppointDao dao) {
        this.dao = dao;
    }


    /**
     * 新增审核流程配置指定表信息
     *
     * @param addAuditProcessAppointDto 新增审核流程配置指定表信息
     * @return 新增审核流程配置指定表信息
     */
    @Override
    public Boolean add(AuditProcessAppointAddDto addAuditProcessAppointDto) {
        AuditProcessAppoint info = AuditProcessAppointMapper.INSTANCE.addDto2Entity(addAuditProcessAppointDto);
        if (addAuditProcessAppointDto.getIsAutoFillSpecial() != null && addAuditProcessAppointDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCorrelationId(StringUtils.defaultString(info.getCorrelationId()));
        info.setAuditProcessConfigId(StringUtils.defaultString(info.getAuditProcessConfigId()));
        info.setProcessType(StringUtils.defaultString(info.getProcessType()));
        info.setAuditUserId(StringUtils.defaultString(info.getAuditUserId()));
        info.setAuditUserName(StringUtils.defaultString(info.getAuditUserName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增审核流程配置指定表信息
     *
     * @param addAuditProcessAppointDtoList 批量新增审核流程配置指定表信息
     * @return 批量新增审核流程配置指定表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AuditProcessAppointAddDto> addAuditProcessAppointDtoList) {
        List<AuditProcessAppoint> infoList = AuditProcessAppointMapper.INSTANCE.addDtoList2Entity(addAuditProcessAppointDtoList);
        if (addAuditProcessAppointDtoList.get(0).getIsAutoFillSpecial() != null && addAuditProcessAppointDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (AuditProcessAppoint info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCorrelationId(StringUtils.defaultString(info.getCorrelationId()));
            info.setAuditProcessConfigId(StringUtils.defaultString(info.getAuditProcessConfigId()));
            info.setProcessType(StringUtils.defaultString(info.getProcessType()));
            info.setAuditUserId(StringUtils.defaultString(info.getAuditUserId()));
            info.setAuditUserName(StringUtils.defaultString(info.getAuditUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新审核流程配置指定表信息
     *
     * @param modifyAuditProcessAppointDto 更新审核流程配置指定表信息
     * @return 更新审核流程配置指定表信息
     */
    @Override
    public Boolean update(AuditProcessAppointModifyDto modifyAuditProcessAppointDto) {
        AuditProcessAppoint info = AuditProcessAppointMapper.INSTANCE.modifyDto2Entity(modifyAuditProcessAppointDto);
        if (modifyAuditProcessAppointDto.getIsAutoFillSpecial() != null && modifyAuditProcessAppointDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AuditProcessAppoint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AuditProcessAppoint::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除审核流程配置指定表信息
     *
     * @param id 审核流程配置指定表Id
     * @return 删除审核流程配置指定表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AuditProcessAppoint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AuditProcessAppoint::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询审核流程配置指定表 信息
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 审核流程配置指定表 信息
     */
    @Override
    public AuditProcessAppoint queryByModel(AuditProcessAppointQueryDto queryAuditProcessAppointDto) {
        QueryWrapper<AuditProcessAppoint> queryWrapper = buildQueryWrapper(queryAuditProcessAppointDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据审核流程配置指定表ID查询审核流程配置指定表信息
     *
     * @param id 审核流程配置指定表ID
     * @return 根据审核流程配置指定表ID查询审核流程配置指定表信息
     */
    @Override
    public AuditProcessAppoint queryById(String id) {
        QueryWrapper<AuditProcessAppoint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AuditProcessAppoint::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询审核流程配置指定表列表（不分页）
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 审核流程配置指定表列表
     */
    @Override
    public List<AuditProcessAppoint> queryList(AuditProcessAppointQueryDto queryAuditProcessAppointDto) {

        // 1、查询审核流程配置指定表列表信息
        return dao.selectList(buildQueryWrapper(queryAuditProcessAppointDto));
    }


    /**
     * 分页查询审核流程配置指定表列表
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 审核流程配置指定表列表
     */
    @Override
    public PageInfo<AuditProcessAppointViewDto> queryAuditProcessAppointPage(AuditProcessAppointQueryDto queryAuditProcessAppointDto) {
        if (queryAuditProcessAppointDto.getIndex() != null && queryAuditProcessAppointDto.getSize() != null) {
            PageHelper.startPage(queryAuditProcessAppointDto.getIndex(), queryAuditProcessAppointDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询审核流程配置指定表列表信息
        List<AuditProcessAppoint> infoList = dao.selectList(buildQueryWrapper(queryAuditProcessAppointDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AuditProcessAppoint> srcPageInfo = new PageInfo<>(infoList);

        return AuditProcessAppointMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询审核流程配置指定表条件信息
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 查询审核流程配置指定表条件
     */
    private QueryWrapper<AuditProcessAppoint> buildQueryWrapper(AuditProcessAppointQueryDto queryAuditProcessAppointDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryAuditProcessAppointDto);
    }

}