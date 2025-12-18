package com.cnatii.mom.report.controller;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.YearProductionReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @program: mom_git
 * @description: 年度生产总结报表
 * @author: sxm
 * @create: 2024-04-19 10:37
 **/
@Slf4j
@Validated
@RequestMapping("/yearProduction")
@Tag(name = "年度生产总结报表")
@RestController
public class YearProductionReportController {

    @Resource
    private YearProductionReportService service;


    /**
     * @Description: 年度生产总结报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Operation(summary = "年度生产总结报表")
    @PostMapping("/summaryReport")
    public RestResult<JSONArray> summaryReport(@RequestBody String param) {
        if (StrUtil.isBlank(param)) {
            return RestResult.fail("请选择年度");
        }
        JSONObject jsonObject = JSONObject.parseObject(param);
        if (!jsonObject.containsKey("year")) {
            return RestResult.fail("请选择年度");
        }
        String yearStr = jsonObject.getString("year");
        if (!StrUtil.isNumeric(yearStr)) {
            return RestResult.fail("请选择年度");
        }

        Integer year = jsonObject.getInteger("year");
        JSONArray ja = service.summaryReport(year);
        return RestResult.success(ja);
    }


}
