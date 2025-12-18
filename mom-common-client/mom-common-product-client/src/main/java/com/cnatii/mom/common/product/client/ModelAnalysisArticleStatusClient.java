package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelAnalysisArticleStatusClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 工价创建货号状态表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_article_status", contextId = "ModelAnalysisArticleStatusClient", fallback = ModelAnalysisArticleStatusClientFallback.class)
public interface ModelAnalysisArticleStatusClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @PostMapping("/queryList")
    List<ModelAnalysisArticleStatusViewDto> queryList(@RequestBody ModelAnalysisArticleStatusQueryDto queryDto);


    /**
     * 查询各个货号工价的列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @PostMapping("/queryArticleWagesList")
    List<ModelAnalysisArticleStatusViewDto> queryArticleWagesList(@RequestBody ModelAnalysisArticleStatusQueryDto queryDto);
}
