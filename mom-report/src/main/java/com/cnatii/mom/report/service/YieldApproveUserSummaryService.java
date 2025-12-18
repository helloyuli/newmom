package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.YieldApproveUserSummaryQueryDto;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 吊挂产量上报汇总表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
public interface YieldApproveUserSummaryService {
    /**
     * 导出
     *
     * @param param    查询参数
     * @param response 响应
     */
    void export(YieldApproveUserSummaryQueryDto param, HttpServletResponse response);

    /**
     * 初始化汇总表
     *
     * @param articleNo 货号
     */
    void initSummary(String articleNo);
}
