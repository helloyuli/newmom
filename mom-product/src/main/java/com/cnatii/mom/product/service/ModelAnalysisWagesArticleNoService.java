package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;

import java.util.List;

/**
 * <p>
 * 工序工价提交货号记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
public interface ModelAnalysisWagesArticleNoService {

    List<ReportRecordCropUnSyncViewDto> queryReportRecordCropUnSync();

}
