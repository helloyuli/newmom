package com.cnatii.mom.pdm.service;

import com.cnatii.mom.pdm.entity.StatAnnualStatistics;

/**
 * <p>
 * 研发年度统计中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatAnnualStatisticsService {

    /**
     * 获取最新的统计数据
     *
     * @param year 统计年份
     * @return 统计数据
     */
    StatAnnualStatistics getLatestStatistics(Integer year);

    /**
     * 刷新年度统计数据
     *
     * @param year 统计年份
     * @return 刷新后的统计数据
     */
    StatAnnualStatistics refreshDataStatAnnualStatistics(Integer year);

}
