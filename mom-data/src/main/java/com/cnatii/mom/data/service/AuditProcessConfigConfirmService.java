package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;

/**
 * <p>
 * 审核流程配置确认表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
public interface AuditProcessConfigConfirmService {

    /**
     * 查询进度
     * @param queryDto
     * @return
     */
    String queryAuditProcessList(AuditProcessConfigConfirmQueryDto queryDto);

    /**
     * 确认保存流程配置
     * @param addDto
     * @return
     */
    String saveGetNextStep(AuditProcessConfigConfirmAddDto addDto);

    /**
     * 获取下一步审核节点
     *
     * @param addDto 新增dto
     * @return {@link String }
     */
    AuditProcessConfigConfirmViewDto saveGetNexProcessNodes(AuditProcessConfigConfirmAddDto addDto);
}
