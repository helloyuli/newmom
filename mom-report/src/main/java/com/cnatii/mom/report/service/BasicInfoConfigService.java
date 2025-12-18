package com.cnatii.mom.report.service;

import com.cnatii.mom.report.entity.YieldApprove;

import java.time.LocalDate;
import java.util.List;

public interface BasicInfoConfigService {
    /**
     * 账单日期判断
     *
     * @param date
     * @return
     */
    int billData(LocalDate date);

    /**
     * 账单日期判断
     *
     * @param list
     * @return
     */
    void initBillData(List<YieldApprove> list);

    /**
     * 获取真实的货号
     *
     * @param articleNo 文章编号
     * @return {@link String }
     */
    String getRealArticleNo(String articleNo);

    /**
     * 手工制品无变化
     *
     * @param approveAddList 批准添加数据
     */
    void handArticleNoChange(List<YieldApprove> approveAddList);
}
