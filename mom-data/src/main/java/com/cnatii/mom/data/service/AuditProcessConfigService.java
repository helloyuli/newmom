package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.data.vo.output.AuditProcessAppointGetVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetNewVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 审核流程配置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
public interface AuditProcessConfigService {

    /**
     * 根据流程类型查询审核流程配置表
     *
     * @param queryAuditProcessConfigDto 查询参数
     * @return 审核流程配置表
     */
    AuditProcessConfigGetNewVo queryAuditProcessByType(AuditProcessConfigQueryDto queryAuditProcessConfigDto);

    /**
     * 保存或编辑流程配置(安装流程配置类型编辑)
     * @param auditProcessConfig
     * @return
     */
    Boolean saveOrUpdateByProcessType( AuditProcessConfigGetNewVo auditProcessConfig);

    /**
     * 校验查询未指定人员
     * @param queryVo
     * @return
     */
    String checkNotAppointProcess(@Valid AuditProcessConfigQueryVo queryVo);

    /**
     * 查询未指定人员
     * @param queryVo
     * @return
     */
    List<AuditProcessAppointGetVo> queryNotAppointProcess(@Valid AuditProcessConfigQueryVo queryVo);
}
