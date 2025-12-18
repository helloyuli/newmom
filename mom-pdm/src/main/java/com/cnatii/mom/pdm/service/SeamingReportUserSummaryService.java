package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 缝制报工用户汇总表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
public interface SeamingReportUserSummaryService {


    PageInfo<SeamingReportUserSummaryViewDto> queryPage(SeamingReportUserSummaryQueryDto summaryDto);

    List<SeamingReportUserSummaryViewDto> init(SeamingReportUserSummary seamingReportUserSummary);

    /**
     * 修改报工用户
     *
     * @param summaryModifyDto 修改报工用户信息
     * @return 修改结果
     */
    Boolean updateReportPerson(SeamingReportUserSummaryModifyDto summaryModifyDto);
}
