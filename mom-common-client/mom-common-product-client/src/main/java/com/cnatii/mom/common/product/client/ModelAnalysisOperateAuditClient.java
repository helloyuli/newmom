package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisOperateAuditClientFallback;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_operate_audit", contextId = "ModelAnalysisOperateAuditClient", fallback = ModelAnalysisOperateAuditClientFallback.class)
public interface ModelAnalysisOperateAuditClient {

    /**
     * 查询列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<ModelAnalysisOperateAuditViewDto> queryList(@RequestBody ModelAnalysisOperateAuditQueryDto queryDto);

    /**
     * 批量更新审核状态
     *
     * @param auditModifyDtos
     */
    @PostMapping("/updateBatchAuditStatus")
    void updateBatchAuditStatus(@RequestBody List<ModelAnalysisOperateAuditModifyDto> auditModifyDtos);
}
