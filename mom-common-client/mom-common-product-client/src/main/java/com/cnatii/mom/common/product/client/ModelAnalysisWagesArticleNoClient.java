package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 工序工价提交货号记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_analysis_wages_article_no", contextId = "ModelAnalysisWagesArticleNoClient")

public interface ModelAnalysisWagesArticleNoClient {
    @PostMapping("/queryReportRecordCropUnSync")
    List<ReportRecordCropUnSyncViewDto> queryReportRecordCropUnSync(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId);

    @PostMapping("/queryList")
    List<ModelAnalysisWagesArticleNoViewDto> queryList(ModelAnalysisWagesArticleNoQueryDto queryDto);
}
