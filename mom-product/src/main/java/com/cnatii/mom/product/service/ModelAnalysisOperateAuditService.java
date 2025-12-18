package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
public interface ModelAnalysisOperateAuditService {


    /**
     * 查询审核完成/未完成货号列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    List<String> queryArticleNoList(ModelAnalysisOperateAuditQueryDto queryDto);

    /**
     *  查询审核完成/未完成的版本列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    List<String> queryVersionList(ModelAnalysisOperateAuditQueryDto queryDto);

    /**
     *  查询审核列表
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return {@link List }<{@link ModelAnalysisOperateAudit }>
     */
    List<ModelAnalysisOperateAuditViewDto> queryAuditList(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto);
}
