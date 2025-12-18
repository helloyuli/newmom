package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ModelAnalysisOperateAuditClient;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Component
public class ModelAnalysisOperateAuditClientFallback implements ModelAnalysisOperateAuditClient {

    @Override
    public List<ModelAnalysisOperateAuditViewDto> queryList(ModelAnalysisOperateAuditQueryDto queryDto) {
        return List.of();
    }

    /**
     * 批量更新审核状态
     *
     * @param auditModifyDtos
     */
    @Override
    public void updateBatchAuditStatus(List<ModelAnalysisOperateAuditModifyDto> auditModifyDtos) {
        throw new RuntimeException();
    }
}
