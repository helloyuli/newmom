package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.ReportGroupBatchModifyDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.vo.output.ReportGroupAppGetVo;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 报工汇总表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
public interface ReportGroupService {

    PageInfo<ReportGroupViewDto> queryReportGroupPage(ReportGroupQueryDto queryReportGroupDto);

    List<ReportGroupViewDto> queryList(ReportGroupQueryDto queryReportGroupDto);

    PageInfo<ReportGroupViewDto> queryPageByGroup(ReportGroupQueryDto queryReportGroupDto);

    Boolean updateStatusGroup(String productLineId, String reportDate);

    Boolean updateStatus(ReportGroupQueryDto queryReportGroupVo);

    Boolean recordGroup(String date);

    Boolean recordGroupCrop(String date);

    String queryCfId();

    List<ReportRecordViewDto> queryDetail(String id);

    Boolean audit(ReportGroupModifyDto modifyDto);

    PageInfo<ReportGroupAppGetVo> queryPageForApp(ReportGroupQueryDto queryDto);

    List<ReportGroupViewDto> queryCfHttpList(ReportGroupQueryDto queryReportGroupDto);

    Boolean auditBatch(ReportGroupBatchModifyDto batchModifyDto);

    void queryReportGroupPageExport(ReportGroupQueryDto queryReportGroupDto, HttpServletResponse response);

    PageInfo<ReportGroupViewDto> queryReportAuditPage(ReportGroupQueryDto queryReportGroupDto);
}
