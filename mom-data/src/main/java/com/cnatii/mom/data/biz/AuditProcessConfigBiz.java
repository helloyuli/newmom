package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 审核流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
public interface AuditProcessConfigBiz extends IService<AuditProcessConfig> {

    /**
     * 新增审核流程配置表信息
     *
     * @param addAuditProcessConfigDto 新增审核流程配置表信息
     * @return 新增审核流程配置表信息
     */
    Boolean add(AuditProcessConfigAddDto addAuditProcessConfigDto);


    /**
     * 批量新增审核流程配置表信息
     *
     * @param addAuditProcessConfigDtoList 批量新增审核流程配置表信息
     * @return 批量新增审核流程配置表信息
     */
    Boolean batchAdd(List<AuditProcessConfigAddDto> addAuditProcessConfigDtoList);


    /**
     * 更新审核流程配置表信息
     *
     * @param modifyAuditProcessConfigDto 更新审核流程配置表信息
     * @return 更新审核流程配置表信息
     */
    Boolean update(AuditProcessConfigModifyDto modifyAuditProcessConfigDto);


    /**
     * 删除审核流程配置表信息
     *
     * @param id 审核流程配置表Id
     * @return 删除审核流程配置表信息
     */
    Boolean delete(String id);


    /**
     * 根据审核流程配置表ID查询审核流程配置表信息
     *
     * @param id 审核流程配置表ID
     * @return 根据审核流程配置表ID查询审核流程配置表信息
     */
    AuditProcessConfig queryById(String id);


    /**
     * 根据条件查询审核流程配置表 信息
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 审核流程配置表 信息
     */
    AuditProcessConfig queryByModel(AuditProcessConfigQueryDto queryAuditProcessConfigDto);


    /**
     * 查询审核流程配置表列表（不分页）
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 审核流程配置表列表
     */
    List<AuditProcessConfig> queryList(AuditProcessConfigQueryDto queryAuditProcessConfigDto);


    /**
     * 分页查询审核流程配置表列表
     *
     * @param queryAuditProcessConfigDto 查询审核流程配置表dto
     * @return 审核流程配置表列表
     */
    PageInfo<AuditProcessConfigViewDto> queryAuditProcessConfigPage(AuditProcessConfigQueryDto queryAuditProcessConfigDto);

}
