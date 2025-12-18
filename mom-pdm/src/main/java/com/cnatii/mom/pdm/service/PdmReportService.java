package com.cnatii.mom.pdm.service;


import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.vo.input.SampleCapacityPutVo;
import com.cnatii.mom.pdm.vo.output.*;
import com.cnatii.mom.pdm.vo.query.SampleCapacityQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * pdm报表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface PdmReportService {

    /**
     *  样衣产能汇总
     *
     * @param sampleCapacitySummaryVo 查询vo
     * @return {@link PageInfo }<{@link SampleCapacitySummaryVo }>
     */
    RestResult<List<SampleCapacitySummaryVo>> sampleCapacitySummary(SampleCapacityQueryVo sampleCapacitySummaryVo);

    /**
     *  样衣产能汇总报表导出
     *
     * @param putVo 查询vo
     */
    void sampleCapacitySummaryExport(SampleCapacityQueryVo putVo, HttpServletResponse response);

    /**
     *  样衣产能明细
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link SampleCapacitySummaryVo }>>
     */
    RestResult<List<SampleCapacitySummaryVo>> sampleCapacityDetailPage(SampleCapacityQueryVo putVo);


    /**
     *  样衣产能明细报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    void sampleCapacityDetailExport(SampleCapacityQueryVo putVo, HttpServletResponse response);

    /**
     *  跟单汇总
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    RestResult<List<TaskProcessSummaryGetVo>> taskProcessSummary(SampleCapacityQueryVo putVo);

    /**
     *  跟单员订单汇总报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    void taskProcessSummaryExport(SampleCapacityQueryVo putVo, HttpServletResponse response);

    /**
     *  跟单员订单明细报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    RestResult<List<TaskProcessDetailGetVo>> taskProcessDetailPage(SampleCapacityQueryVo putVo);

    /**
     *  跟单员订单汇总报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    void taskProcessDetailExport(SampleCapacityQueryVo putVo, HttpServletResponse response);

    /**
     *  品质问题报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    RestResult<List<QualitySummaryGetVo>> qualitySummary(SampleCapacityQueryVo putVo);

    /**
     *  品质问题报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    void qualitySummaryExport(SampleCapacityQueryVo putVo, HttpServletResponse response);

    /**
     * 订单中单率报表
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link JSONObject }>>
     */
    RestResult<List<OrderSingleRateGetVo>> orderSingleRate(SampleCapacityQueryVo putVo);

    /**
     *  订单中单率报表导出
     *
     * @param putVo 查询vo
     * @param response 响应
     */
    void orderSingleRateExport(SampleCapacityQueryVo putVo, HttpServletResponse response);
}
