package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.AuditProcessAppointAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessAppointModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessAppointViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 审核流程配置指定表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
public interface AuditProcessAppointBiz extends IService<AuditProcessAppoint> {

    /**
     * 新增审核流程配置指定表信息
     *
     * @param addAuditProcessAppointDto 新增审核流程配置指定表信息
     * @return 新增审核流程配置指定表信息
     */
    Boolean add(AuditProcessAppointAddDto addAuditProcessAppointDto);


    /**
     * 批量新增审核流程配置指定表信息
     *
     * @param addAuditProcessAppointDtoList 批量新增审核流程配置指定表信息
     * @return 批量新增审核流程配置指定表信息
     */
    Boolean batchAdd(List<AuditProcessAppointAddDto> addAuditProcessAppointDtoList);


    /**
     * 更新审核流程配置指定表信息
     *
     * @param modifyAuditProcessAppointDto 更新审核流程配置指定表信息
     * @return 更新审核流程配置指定表信息
     */
    Boolean update(AuditProcessAppointModifyDto modifyAuditProcessAppointDto);


    /**
     * 删除审核流程配置指定表信息
     *
     * @param id 审核流程配置指定表Id
     * @return 删除审核流程配置指定表信息
     */
    Boolean delete(String id);


    /**
     * 根据审核流程配置指定表ID查询审核流程配置指定表信息
     *
     * @param id 审核流程配置指定表ID
     * @return 根据审核流程配置指定表ID查询审核流程配置指定表信息
     */
    AuditProcessAppoint queryById(String id);


    /**
     * 根据条件查询审核流程配置指定表 信息
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 审核流程配置指定表 信息
     */
    AuditProcessAppoint queryByModel(AuditProcessAppointQueryDto queryAuditProcessAppointDto);


    /**
     * 查询审核流程配置指定表列表（不分页）
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 审核流程配置指定表列表
     */
    List<AuditProcessAppoint> queryList(AuditProcessAppointQueryDto queryAuditProcessAppointDto);


    /**
     * 分页查询审核流程配置指定表列表
     *
     * @param queryAuditProcessAppointDto 查询审核流程配置指定表dto
     * @return 审核流程配置指定表列表
     */
    PageInfo<AuditProcessAppointViewDto> queryAuditProcessAppointPage(AuditProcessAppointQueryDto queryAuditProcessAppointDto);

}
