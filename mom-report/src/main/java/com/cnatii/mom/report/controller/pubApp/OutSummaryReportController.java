package com.cnatii.mom.report.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.SummaryReportService;
import com.cnatii.mom.report.vo.output.ModelReportGetVo;
import com.cnatii.mom.report.vo.query.ReportCommonQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/report")
@Tag(name = "生产报表汇总")
@RestController
public class OutSummaryReportController {

    @Resource
    private SummaryReportService service;


    @Operation(summary = "生产报表-季度订单生产进度表")
    @PostMapping("/quarterOrderProductionScheduleReport")
    public RestResult<JSONObject> quarterOrderProductionScheduleReport(@RequestBody ReportCommonQueryVo vo) {
        if (CollUtil.isEmpty(vo.getQuarterDictionaryDetailCodeList()) || vo.getQuarterDictionaryDetailCodeList().size() == 0) {
            return RestResult.fail("季度不能为空");
        }
        JSONObject ja = service.appQuarterOrderProductionScheduleReport(vo);
        return RestResult.success(ja);
    }



}
