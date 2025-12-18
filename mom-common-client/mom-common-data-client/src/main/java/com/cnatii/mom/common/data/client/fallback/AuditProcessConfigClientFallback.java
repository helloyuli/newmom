package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.AuditProcessConfigClient;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 审核流程配置表
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Component
public class AuditProcessConfigClientFallback implements AuditProcessConfigClient {

    /**
     * 查询审核流程配置列表
     * @param queryAuditProcessConfigDto
     * @return
     */
    @Override
    public List<AuditProcessConfigViewDto> queryAuditProcessConfigList(AuditProcessConfigQueryDto queryAuditProcessConfigDto) {
        throw new RuntimeException();
    }

    /**
     * 获取第一个节点对应审批入
     *
     * @param queryDto 查询dto
     * @return {@link AuditProcessConfigViewDto }
     */
    @Override
    public AuditProcessConfigViewDto queryGetFirstStep(AuditProcessConfigQueryDto queryDto) {
        throw new RuntimeException();
    }
}
