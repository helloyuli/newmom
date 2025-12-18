package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.AuditProcessConfigConfirm;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigConfirmModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 审核流程配置确认表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
public interface AuditProcessConfigConfirmBiz extends IService<AuditProcessConfigConfirm> {

    /**
     * 新增审核流程配置确认表信息
     *
     * @param addAuditProcessConfigConfirmDto 新增审核流程配置确认表信息
     * @return 新增审核流程配置确认表信息
     */
    Boolean add(AuditProcessConfigConfirmAddDto addAuditProcessConfigConfirmDto);


    /**
     * 批量新增审核流程配置确认表信息
     *
     * @param addAuditProcessConfigConfirmDtoList 批量新增审核流程配置确认表信息
     * @return 批量新增审核流程配置确认表信息
     */
    Boolean batchAdd(List<AuditProcessConfigConfirmAddDto> addAuditProcessConfigConfirmDtoList);


    /**
     * 更新审核流程配置确认表信息
     *
     * @param modifyAuditProcessConfigConfirmDto 更新审核流程配置确认表信息
     * @return 更新审核流程配置确认表信息
     */
    Boolean update(AuditProcessConfigConfirmModifyDto modifyAuditProcessConfigConfirmDto);


    /**
     * 删除审核流程配置确认表信息
     *
     * @param id 审核流程配置确认表Id
     * @return 删除审核流程配置确认表信息
     */
    Boolean delete(String id);


    /**
     * 根据审核流程配置确认表ID查询审核流程配置确认表信息
     *
     * @param id 审核流程配置确认表ID
     * @return 根据审核流程配置确认表ID查询审核流程配置确认表信息
     */
    AuditProcessConfigConfirm queryById(String id);


    /**
     * 根据条件查询审核流程配置确认表 信息
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 审核流程配置确认表 信息
     */
    AuditProcessConfigConfirm queryByModel(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto);


    /**
     * 查询审核流程配置确认表列表（不分页）
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 审核流程配置确认表列表
     */
    List<AuditProcessConfigConfirm> queryList(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto);


    /**
     * 分页查询审核流程配置确认表列表
     *
     * @param queryAuditProcessConfigConfirmDto 查询审核流程配置确认表dto
     * @return 审核流程配置确认表列表
     */
    PageInfo<AuditProcessConfigConfirmViewDto> queryAuditProcessConfigConfirmPage(AuditProcessConfigConfirmQueryDto queryAuditProcessConfigConfirmDto);

}
