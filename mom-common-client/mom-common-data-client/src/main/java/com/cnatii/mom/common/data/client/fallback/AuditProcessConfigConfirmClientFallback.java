package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.AuditProcessConfigConfirmClient;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigConfirmModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 审核流程配置确认表
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@Component
public class AuditProcessConfigConfirmClientFallback implements AuditProcessConfigConfirmClient {

    @Override
    public List<AuditProcessConfigConfirmViewDto> queryList(AuditProcessConfigConfirmQueryDto queryDto) {
        return List.of();
    }

    @Override
    public String saveGetNextStep(AuditProcessConfigConfirmAddDto addDto) {
        throw new RuntimeException();
    }

    @Override
    public String queryAuditProcessList(AuditProcessConfigConfirmQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public AuditProcessConfigConfirmViewDto saveGetNexProcessNodes(AuditProcessConfigConfirmAddDto addDto) {
        throw new RuntimeException();
    }

    @Override
    public void deleteProcess(String id) {
        throw new RuntimeException();
    }
}
