package com.cnatii.mom.report.controller.pubApp;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.client.OverhaulFlawClient;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawAssistQueryDto;
import com.cnatii.mom.report.vo.query.OverhaulFlawAssistQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;


/**
 * @program: mom
 * @description: 产量分析报表
 * @author: sxm
 * @create: 2024-04-07 16:53
 **/

@Slf4j
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/flawAssist")
@Tag(name = "APP-移动端瑕疵检修报表")
@RestController
public class OutOverhaulFlawAssistController {
    @Resource
    OverhaulFlawClient client;


    /**
     * @Description: 移动端品质排名
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryFlawRank"})
    @Operation(summary = "移动端品质排名")
    public RestResult<JSONArray> queryFlawRank(@RequestBody OverhaulFlawAssistQueryVo queryVo) {
        OverhaulFlawAssistQueryDto queryDto = BeanUtil.copyProperties(queryVo, OverhaulFlawAssistQueryDto.class);
        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(com.alibaba.fastjson2.JSON.toJSONString(client.queryFlawRank(queryDto)));

        return RestResult.success(objects);
    }


    /**
     * @Description: 移动端工厂品质率分析报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryAllFlawAnalysisByTodayV2"})
    @Operation(summary = "移动端工厂品质率分析仪表盘V2")
    public RestResult<JSONObject> queryAllFlawAnalysisByTodayV2(@RequestBody OverhaulFlawAssistQueryVo queryVo) {
        OverhaulFlawAssistQueryDto queryDto = BeanUtil.copyProperties(queryVo, OverhaulFlawAssistQueryDto.class);
        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(client.queryAllFlawAnalysisByTodayV2(queryDto)));

        return RestResult.success(jsonObject);
    }


    /**
     * @Description: 移动端工厂近七天品质率分析V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryNearlySevenDaysFlawAnalysisV2"})
    @Operation(summary = "移动端工厂近七天品质率分析V2")
    public RestResult<JSONArray> queryNearlySevenDaysFlawAnalysisV2(@RequestBody OverhaulFlawAssistQueryVo queryVo) {
        OverhaulFlawAssistQueryDto queryDto = BeanUtil.copyProperties(queryVo, OverhaulFlawAssistQueryDto.class);
        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(JSON.toJSONString(client.queryNearlySevenDaysFlawAnalysisV2(queryDto)));
        return RestResult.success(objects);
    }


    /**
     * @Description: 移动端合格率报表总览
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryAllFlawAnalysisV2"})
    @Operation(summary = "移动端合格率报表总览V2")
    public RestResult<JSONArray> queryAllFlawAnalysisV2(@RequestBody OverhaulFlawAssistQueryVo queryVo) {
        OverhaulFlawAssistQueryDto queryDto = BeanUtil.copyProperties(queryVo, OverhaulFlawAssistQueryDto.class);

        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(JSON.toJSONString(client.queryAllFlawAnalysisV2(queryDto)));

        return RestResult.success(objects);
    }


    /**
     * @Description: 移动端某日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryFlawAnalysisByClassRoomV2"})
    @Operation(summary = "移动端今日某课室下所有组的合格率报表V2")
    public RestResult<JSONArray> queryFlawAnalysisByClassRoomV2(@RequestBody OverhaulFlawAssistQueryVo queryVo) {
        OverhaulFlawAssistQueryDto queryDto = BeanUtil.copyProperties(queryVo, OverhaulFlawAssistQueryDto.class);
        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(JSON.toJSONString(client.queryFlawAnalysisByClassRoomV2(queryDto)));
        return RestResult.success(objects);
    }


    /**
     * @Description: 移动端某日合格率最差的五个组的报表V2
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/queryWorstFlawAnalysisV2"})
    @Operation(summary = "移动端某日合格率最差的五个组的报表V2")
    public RestResult<JSONArray> queryWorstFlawAnalysisV2(@RequestParam("day") LocalDate day) {
        JSONArray objects = com.alibaba.fastjson2.JSON.parseArray(JSON.toJSONString(client.queryWorstFlawAnalysisV2(day)));

        return RestResult.success(objects);
    }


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


    /**
     * @Description: 移动端今日某课室下所有组的合格率报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/queryFlawAnalysisByLine"})
    @Operation(summary = "移动端某日某班组下合格率报表")
    public RestResult<JSONObject> queryFlawAnalysisByLine(@RequestBody OverhaulFlawAssistQueryVo queryVo) {
        OverhaulFlawAssistQueryDto queryDto = BeanUtil.copyProperties(queryVo, OverhaulFlawAssistQueryDto.class);

        JSONObject jsonObject = JSON.parseObject(JSON.toJSONString(client.queryFlawAnalysisByLine(queryDto)));

        return RestResult.success(jsonObject);
    }

}
