package com.cnatii.mom.report.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 工厂大数据看板服务类
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
public interface KanbanFactoryDataService {

    /**
     * 今日概览数据-实时
     * @return
     */
    ObjectNode todayOverview();

    /**
     * 本周概览数据
     * @return
     */
    JSONObject weekOverview();

    /**
     * 本周质量效率数据
     * @return
     */
    JSONObject weekQualityEfficiency();

    /**
     * 数据筛选
     * @return
     */
    JSONObject dataScreening();

    /**
     * 季度品牌完成情况总览
     * @return
     */
    JSONObject quarterBrandComplete();

    /**
     * 订单完成数、今日生产数
     * @return
     */
    JSONObject orderNumAndPeopleNum();

    /**
     * 在产监控
     * @return
     */
    JSONObject quarterBrandMonitor();

    /**
     * 品牌占比监控
     * @return
     */
    JSONArray brandProportion();

    /**
     * 月产量走势
     * @return
     */
    JSONObject monthYieldTrend();

    /**
     * 检验数量比对
     * @return
     */
    JSONArray punctualSummary();



}
