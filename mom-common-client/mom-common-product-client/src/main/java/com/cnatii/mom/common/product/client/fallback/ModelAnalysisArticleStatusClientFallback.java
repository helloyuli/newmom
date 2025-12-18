package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ModelAnalysisArticleStatusClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 工价创建货号状态表
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Component
public class ModelAnalysisArticleStatusClientFallback implements ModelAnalysisArticleStatusClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @Override
    public List<ModelAnalysisArticleStatusViewDto> queryList(ModelAnalysisArticleStatusQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询各个货号工价的列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @Override
    public List<ModelAnalysisArticleStatusViewDto> queryArticleWagesList(ModelAnalysisArticleStatusQueryDto queryDto) {
        throw new RuntimeException();
    }
}
