package com.cnatii.mom.report.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.client.OverhaulFlawClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;


/**
 * @program: mom
 * @description: 产量分析报表
 * @author: sxm
 * @create: 2024-04-07 16:53
 **/

@Slf4j
@Validated
@RequestMapping("/flawAssist")
@Tag(name = "移动端瑕疵检修报表")
@RestController
public class OverhaulFlawAssistController {
    @Resource
    OverhaulFlawClient client;


    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryAllFlawAnalysisByToday"})
    @Operation(summary = "移动端工厂品质率分析报表")
    public RestResult<JSONObject> queryAllFlawAnalysisByToday() {
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(client.queryAllFlawAnalysisByToday()));
        return RestResult.success(jsonObject);
    }


    /**
     * @Description: 移动端今日生产一课-生产三课平均合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryFlawAnalysisByToday"})
    @Operation(summary = "移动端今日生产一课-生产三课平均合格率报表")
    public RestResult<JSONArray> queryFlawAnalysisByToday() {
        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(JSON.toJSONString(client.queryFlawAnalysisByToday()));
        return RestResult.success(objects);
    }


    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryFlawAnalysisByClassRoom"})
    @Operation(summary = "移动端今日某课室下所有组的合格率报表")
    public RestResult<JSONArray> queryFlawAnalysisByClassRoom(@RequestParam("classRoomCode") Integer classRoomCode, @RequestParam("day") LocalDate day) {

        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(JSON.toJSONString(client.queryFlawAnalysisByClassRoom(classRoomCode, day)));
        return RestResult.success(objects);
    }


}
