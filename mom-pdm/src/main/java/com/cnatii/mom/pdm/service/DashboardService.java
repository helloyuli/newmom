package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.vo.output.StatAnnualStatisticsGetVo;
import com.cnatii.mom.pdm.vo.output.StatOrderStageProgressGetVo;
import com.cnatii.mom.pdm.vo.output.StatQuarterAnalysisGetVo;
import com.cnatii.mom.pdm.vo.output.StatSewingProgressGetVo;
import com.cnatii.mom.pdm.vo.output.StatWorkProgressGetVo;
import com.cnatii.mom.pdm.vo.query.StatAnnualStatisticsQueryVo;
import com.cnatii.mom.pdm.vo.query.StatOrderStageProgressQueryVo;
import com.cnatii.mom.pdm.vo.query.StatQuarterAnalysisQueryVo;
import com.cnatii.mom.pdm.vo.query.StatSewingProgressQueryVo;
import com.cnatii.mom.pdm.vo.query.StatWorkProgressQueryVo;

import java.util.List;

/**
 * <p>
 * 研发管理大屏 服务接口
 * </p>
 *
 * @author hucj
 * @since 2025-12-05
 */
public interface DashboardService {

    /**
     * 获取研发统计数据
     *
     * @param queryVo 查询参数
     * @return 研发统计数据（单对象）
     */
    RestResult<StatAnnualStatisticsGetVo> getStatistics(StatAnnualStatisticsQueryVo queryVo);

    /**
     * 获取季度数据分析
     *
     * @param queryVo 查询参数
     * @return 季度数据分析
     */
    RestResult<StatQuarterAnalysisGetVo> getQuarterData(StatQuarterAnalysisQueryVo queryVo);

    /**
     * 获取工作进度统计
     *
     * @param queryVo 查询参数
     * @return 工作进度统计
     */
    RestResult<StatWorkProgressGetVo> getWorkProgress(StatWorkProgressQueryVo queryVo);

    /**
     * 获取缝制进度
     *
     * @param queryVo 查询参数
     * @return 缝制进度（按班组分组的嵌套结构）
     */
    RestResult<StatSewingProgressGetVo> getSewingProgress(StatSewingProgressQueryVo queryVo);

    /**
     * 分页查询订单进度分析
     *
     * @param queryVo 查询参数
     * @return 订单进度分析分页数据
     */
    RestResult<List<StatOrderStageProgressGetVo>> getOrderProgressPage(StatOrderStageProgressQueryVo queryVo);
}
