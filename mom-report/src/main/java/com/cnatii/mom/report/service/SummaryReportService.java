package com.cnatii.mom.report.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.report.vo.output.ModelReportGetVo;
import com.cnatii.mom.report.vo.query.ReportCommonQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

public interface SummaryReportService {
    JSONArray lineFinishByWeekReport(ReportCommonQueryVo date);

    JSONArray lineFinishByDayReport(ReportCommonQueryVo vo);

    List<ModelReportGetVo> modelProductionScheduleMainReport(ReportCommonQueryVo queryVo);

    JSONArray modelProductionScheduleOrderSearch(String modelId);

    JSONArray modelProductionScheduleOrderReport(String modelId);

    JSONObject modelProductionScheduleHeader(ReportCommonQueryVo vo);

    JSONArray modelProductionScheduleReport(ReportCommonQueryVo vo);

    JSONArray quarterOrderProductionScheduleReport(ReportCommonQueryVo vo);

    JSONArray classRoomProductionReport(ReportCommonQueryVo vo);

    JSONArray classRoomProductionSearch();


    /**
     * 通过课室代码获取的对应的产线列表
     *
     * @param vo vo
     * @return {@link JSONArray }
     */
    JSONArray queryLineByClassRoom(ReportCommonQueryVo vo);

    /**
     * 款达成率报表
     * @param vo
     * @return
     */
    ObjectNode modelAchievingRateReport(ReportCommonQueryVo vo);

    JSONObject appQuarterOrderProductionScheduleReport(ReportCommonQueryVo vo);

    /**
     * 导出班组日产量效率报表
     *
     * @param vo       沃
     * @param response 响应
     * @author lifuhao
     * @date 2025/04/21 16:45:14
     */
    void exportDayReportList(ReportCommonQueryVo vo, HttpServletResponse response);

    /**
     * 通过课室代码获取的对应的部门列表
     *
     * @param vo 沃
     * @return {@link JSONArray }
     * @author lifuhao
     * @date 2025/06/11 14:59:14
     */
    JSONArray queryDeptByClassRoom(ReportCommonQueryVo vo);
}
