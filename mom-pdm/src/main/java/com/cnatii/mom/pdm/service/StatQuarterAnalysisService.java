package com.cnatii.mom.pdm.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.pdm.entity.StatQuarterAnalysis;

import java.util.List;

/**
 * <p>
 * 季度数据分析中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatQuarterAnalysisService {

    /**
     * 获取当前年份的季度列表
     *
     * @return 季度列表
     */
    List<String> getCurrYearQuarterList();

    /**
     * 根据查询条件获取季度数据分析列表
     *
     * @param wrapper 查询条件
     * @return 季度数据分析列表
     */
    List<StatQuarterAnalysis> selectList(LambdaQueryWrapper<StatQuarterAnalysis> wrapper);

    /**
     * 刷新季度统计数据
     * 从业务数据源汇总统计指标并更新中间表
     *
     * @return 刷新后的统计数据列表
     */
    List<StatQuarterAnalysis> refreshDataStatQuarterAnalysis();

}
