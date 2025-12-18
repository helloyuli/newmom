package com.cnatii.mom.report.service;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;

import java.util.List;

/**
 * @Description: 年度生产总结报表
 * @Author: sxm
 * @Date: 2024/4/10 14:55
 */
public interface YearProductionReportService {

    /**
     * @Description: 年度生产总结报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    JSONArray summaryReport(Integer year);


    /**
     * @Description: 年度生产总结
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    List<YearProductionViewDto> queryList(Integer year);

    /**
     * @Description: 批量删除主次表数据
     * @Author: sxm
     * @Date: 2024/4/25 13:13
     */
    void batchDel(List<YearProductionViewDto> oldParentList);
}
