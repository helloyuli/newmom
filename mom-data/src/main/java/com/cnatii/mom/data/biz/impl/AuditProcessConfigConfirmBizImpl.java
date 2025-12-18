package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigConfirmModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.data.biz.AuditProcessConfigConfirmBiz;
import com.cnatii.mom.data.dao.AuditProcessConfigConfirmDao;
import com.cnatii.mom.data.entity.AuditProcessConfigConfirm;
import com.cnatii.mom.data.mapper.AuditProcessConfigConfirmMapper;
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
 * 审核流程配置确认表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@Service
public class AuditProcessConfigConfirmBizImpl extends ServiceImpl<AuditProcessConfigConfirmDao, AuditProcessConfigConfirm> implements AuditProcessConfigConfirmBiz {

    private final AuditProcessConfigConfirmDao dao;

    @Autowired(required = false)
    public AuditProcessConfigConfirmBizImpl(AuditProcessConfigConfirmDao dao) {
        this.dao = dao;
    }


    /**
     * 新增审核流程配置确认表信息
     *
     * @param addAuditProcessConfigConfirmDto 新增审核流程配置确认表信息
     * @return 新增审核流程配置确认表信息
     */
    @Override
    public Boolean add(AuditProcessConfigConfirmAddDto addAuditProcessConfigConfirmDto) {
        AuditProcessConfigConfirm info = AuditProcessConfigConfirmMapper.INSTANCE.addDto2Entity(addAuditProcessConfigConfirmDto);
        if (addAuditProcessConfigConfirmDto.getIsAutoFillSpecial() != null && addAuditProcessConfigConfirmDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setCorrelationId(StringUtils.defaultString(info.getCorrelationId()));
        info.setAuditProcessConfigId(StringUtils.defaultString(info.getAuditProcessConfigId()));
        info.setProcessType(StringUtils.defaultString(info.getProcessType()));
        info.setModel(StringUtils.defaultString(info.getModel()));
        info.setAuditUserId(StringUtils.defaultString(info.getAuditUserId()));
        info.setAuditUserName(StringUtils.defaultString(info.getAuditUserName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增审核流程配置确认表信息
     *
     * @param addAuditProcessConfigConfirmDtoList 批量新增审核流程配置确认表信息
     * @return 批量新增审核流程配置确认表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AuditProcessConfigConfirmAddDto> addAuditProcessConfigConfirmDtoList) {
        List<AuditProcessConfigConfirm> infoList = AuditProcessConfigConfirmMapper.INSTANCE.addDtoList2Entity(addAuditProcessConfigConfirmDtoList);
        if (addAuditProcessConfigConfirmDtoList.get(0).getIsAutoFillSpecial() != null && addAuditProcessConfigConfirmDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (AuditProcessConfigConfirm info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCorrelationId(StringUtils.defaultString(info.getCorrelationId()));
            info.setAuditProcessConfigId(StringUtils.defaultString(info.getAuditProcessConfigId()));
            info.setProcessType(StringUtils.defaultString(info.getProcessType()));
            info.setModel(StringUtils.defaultString(info.getModel()));
            info.setAuditUserId(StringUtils.defaultString(info.getAuditUserId()));
            info.setAuditUserName(StringUtils.defaultString(info.getAuditUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新审核流程配置确认表信息
     *
     * @param modifyAuditProcessConfigConfirmDto 更新审核流程配置确认表信息
     * @return 更新审核流程配置确认表信息
     */
    @Override
    public Boolean update(AuditProcessConfigConfirmModifyDto modifyAuditProcessConfigConfirmDto) {
        AuditProcessConfigConfirm info = AuditProcessConfigConfirmMapper.INSTANCE.modifyDto2Entity(modifyAuditProcessConfigConfirmDto);
        if (modifyAuditProcessConfigConfirmDto.getIsAutoFillSpecial() != null && modifyAuditProcessConfigConfirmDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AuditProcessConfigConfirm> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AuditProcessConfigConfirm::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除审核流程配置确认表信息
     *
     * @param id 审核流程配置确认表Id
     * @return 删除审核流程配置确认表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AuditProcessConfigConfirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AuditProcessConfigConfirm::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询审核流程配置确认表 信息
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 审核流程配置确认表 信息
     */
    @Override
    public AuditProcessConfigConfirm queryByModel(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto) {
        QueryWrapper<AuditProcessConfigConfirm> queryWrapper = buildQueryWrapper(queryAuditProcessConfigConfirmDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据审核流程配置确认表ID查询审核流程配置确认表信息
     *
     * @param id 审核流程配置确认表ID
     * @return 根据审核流程配置确认表ID查询审核流程配置确认表信息
     */
    @Override
    public AuditProcessConfigConfirm queryById(String id) {
        QueryWrapper<AuditProcessConfigConfirm> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AuditProcessConfigConfirm::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询审核流程配置确认表列表（不分页）
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 审核流程配置确认表列表
     */
    @Override
    public List<AuditProcessConfigConfirm> queryList(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto) {

        // 1、查询审核流程配置确认表列表信息
        return dao.selectList(buildQueryWrapper(queryAuditProcessConfigConfirmDto));
    }


    /**
     * 分页查询审核流程配置确认表列表
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 审核流程配置确认表列表
     */
    @Override
    public PageInfo<AuditProcessConfigConfirmViewDto> queryAuditProcessConfigConfirmPage(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto) {
        if (queryAuditProcessConfigConfirmDto.getIndex() != null && queryAuditProcessConfigConfirmDto.getSize() != null) {
            PageHelper.startPage(queryAuditProcessConfigConfirmDto.getIndex(), queryAuditProcessConfigConfirmDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询审核流程配置确认表列表信息
        List<AuditProcessConfigConfirm> infoList = dao.selectList(buildQueryWrapper(queryAuditProcessConfigConfirmDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AuditProcessConfigConfirm> srcPageInfo = new PageInfo<>(infoList);

        return AuditProcessConfigConfirmMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询审核流程配置确认表条件信息
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 查询审核流程配置确认表条件
     */
    private QueryWrapper<AuditProcessConfigConfirm> buildQueryWrapper(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryAuditProcessConfigConfirmDto);
    }

}
