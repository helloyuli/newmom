package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.YieldApproveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSummaryViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 吊挂产量上报汇总表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
public interface YieldApproveSummaryService {

    /**
     * 初始化汇总表
     *
     * @param articleNo 货号
     */
    void initSummary(String articleNo);

    /**
     * 分页查询吊挂产量上报汇总表列表
     * @param queryYieldApproveSummaryDto
     * @return
     */
    PageInfo<YieldApproveSummaryViewDto> queryYieldApproveSummaryPage(YieldApproveSummaryQueryDto queryYieldApproveSummaryDto);
}
