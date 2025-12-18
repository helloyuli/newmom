package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.SummaryReportService;
import com.cnatii.mom.report.vo.output.ModelReportGetVo;
import com.cnatii.mom.report.vo.query.ReportCommonQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/**
 * @program: mom_git
 * @description: 生产报表汇总
 * @author: sxm
 * @create: 2024-04-19 10:37
 **/
@Slf4j
@Validated
@RequestMapping("/report")
@Tag(name = "生产报表汇总")
@RestController
public class SummaryReportController {

    @Resource
    private SummaryReportService service;


    /**
     * @Description: 周各组完成情况报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "周各组完成情况报表")
    @PostMapping("/lineFinishByWeekReport")
    public RestResult<JSONArray> lineFinishByWeekReport(@RequestBody ReportCommonQueryVo vo) {
        JSONArray ja = service.lineFinishByWeekReport(vo);
        return RestResult.success(ja);
    }


    /**
     * @Description: 班组日产量效率报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "班组日产量效率报表")
    @PostMapping("/lineFinishByDayReport")
    public RestResult<JSONArray> lineFinishByDayReport(@RequestBody ReportCommonQueryVo vo) {
        if (vo.getDate() == null) {
            vo.setDate(LocalDate.now().plusDays(1));
        }
        JSONArray ja = service.lineFinishByDayReport(vo);
        return RestResult.success(ja);
    }

    @PostMapping("/exportDayReportList")
    @Operation(summary = "导出班组日产量效率报表")
    public void exportDayReportList(@RequestBody ReportCommonQueryVo vo, HttpServletResponse response){
        service.exportDayReportList(vo, response);
    }


    /**
     * @Description: 款班组生产进度报表->主报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "款班组生产进度报表->主报表")
    @PostMapping("/modelProductionScheduleMainReport")
    public RestResult<List<ModelReportGetVo>> modelProductionScheduleMainReport(@RequestBody ReportCommonQueryVo vo) {
        List<ModelReportGetVo> outVo = service.modelProductionScheduleMainReport(vo);
        if (CollUtil.isEmpty(outVo)) {
            return RestResult.success(null);
        }
        return RestResult.success(outVo);
    }

    /**
     * @Description: 款班组生产进度报表->订单信息报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "款班组生产进度报表->订单信息报表")
    @PostMapping("/modelProductionScheduleOrderReport")
    public RestResult<JSONArray> modelProductionScheduleOrderReport(@RequestBody ReportCommonQueryVo vo) {
        if (StrUtil.isBlank(vo.getModelId())) {
            return RestResult.fail("款式主键不能为空");
        }
        JSONArray ja = service.modelProductionScheduleOrderReport(vo.getModelId());
        return RestResult.success(ja);
    }

    /**
     * @Description: 款班组生产进度报表->生产完成信息报表货号的查询条件
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "款班组生产进度报表->生产完成信息报表货号的查询条件")
    @PostMapping("/modelProductionScheduleSearch")
    public RestResult<JSONArray> modelProductionScheduleOrderSearch(@RequestBody ReportCommonQueryVo vo) {
        if (StrUtil.isBlank(vo.getModelId())) {
            return RestResult.fail("款式主键不能为空");
        }
        JSONArray ja = service.modelProductionScheduleOrderSearch(vo.getModelId());
        return RestResult.success(ja);
    }


    /**
     * @Description: 款班组生产进度报表->生产完成信息报表表头
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "款班组生产进度报表->生产完成信息报表表头")
    @PostMapping("/modelProductionScheduleHeader")
    public RestResult<JSONObject> modelProductionScheduleHeader(@RequestBody ReportCommonQueryVo vo) {
        if (StrUtil.isBlank(vo.getModelId())) {
            return RestResult.fail("款式主键不能为空");
        }
        if (StrUtil.isBlank(vo.getArticleNo())) {
            return RestResult.fail("货号不能为空");
        }
        JSONObject jb = service.modelProductionScheduleHeader(vo);
        return RestResult.success(jb);
    }


    /**
     * @Description: 款班组生产进度报表->生产完成信息报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "款班组生产进度报表->生产完成信息报表")
    @PostMapping("/modelProductionScheduleReport")
    public RestResult<JSONArray> modelProductionScheduleReport(@RequestBody ReportCommonQueryVo vo) {
        if (StrUtil.isBlank(vo.getModelId())) {
            return RestResult.fail("款式主键不能为空");
        }
        if (StrUtil.isBlank(vo.getArticleNo())) {
            return RestResult.fail("货号不能为空");
        }
        JSONArray ja = service.modelProductionScheduleReport(vo);
        return RestResult.success(ja);
    }


    /**
     * @Description: 季度订单生产进度表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "生产报表-季度订单生产进度表")
    @PostMapping("/quarterOrderProductionScheduleReport")
    public RestResult<JSONArray> quarterOrderProductionScheduleReport(@RequestBody ReportCommonQueryVo vo) {
        if (CollUtil.isEmpty(vo.getQuarterDictionaryDetailCodeList())) {
            return RestResult.fail("季度不能为空");
        }
        JSONArray ja = service.quarterOrderProductionScheduleReport(vo);
        return RestResult.success(ja);
    }

    /**
     * @Description: 车间月产值报表课室组别筛选条件
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "车间月产值报表课室组别筛选条件")
    @PostMapping("/classRoomProductionSearch")
    public RestResult<JSONArray> classRoomProductionSearch() {
        JSONArray ja = service.classRoomProductionSearch();
        return RestResult.success(ja);
    }

    /**
     * 通过课室代码获取的对应的产线列表
     *
     * @param vo vo
     * @return {@link RestResult }<{@link JSONArray }>
     */
    @Operation(summary = "通过课室代码获取的对应的产线列表")
    @PostMapping("/queryLineByClassRoom")
    public RestResult<JSONArray> queryLineByClassRoom(@RequestBody ReportCommonQueryVo vo){
        JSONArray objects = service.queryLineByClassRoom(vo);
        return RestResult.success(objects);
    }

    /**
     * 通过课室代码获取的对应的部门列表
     *
     * @param vo vo
     * @return {@link RestResult }<{@link JSONArray }>
     */
    @Operation(summary = "通过课室代码获取的对应的部门列表")
    @PostMapping("/queryDeptByClassRoom")
    public RestResult<JSONArray> queryDeptByClassRoom(@RequestBody ReportCommonQueryVo vo){
        JSONArray objects = service.queryDeptByClassRoom(vo);
        return RestResult.success(objects);
    }


    /**
     * @Description: 车间月产值报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "车间月产值报表")
    @PostMapping("/classRoomProductionReport")
    public RestResult<JSONArray> classRoomProductionReport(@RequestBody ReportCommonQueryVo vo) {
        JSONArray ja = service.classRoomProductionReport(vo);
        return RestResult.success(ja);
    }

    @Operation(summary = "款式达成率报表")
    @PostMapping("/modelAchievingRateReport")
    public RestResult<ObjectNode> modelAchievingRateReport(@RequestBody ReportCommonQueryVo vo) {
        ObjectNode ja = service.modelAchievingRateReport(vo);
        return  RestResult.success(ja);
    }



}
