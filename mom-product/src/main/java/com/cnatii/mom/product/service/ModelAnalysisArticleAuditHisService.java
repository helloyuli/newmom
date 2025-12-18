package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleAuditHisViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 工价审核记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
public interface ModelAnalysisArticleAuditHisService {

    /**
     * 分页查询审核日志
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisArticleAuditHisViewDto }>
     */
    PageInfo<ModelAnalysisArticleAuditHisViewDto> queryPage(ModelAnalysisArticleAuditHisQueryDto queryDto);
}
