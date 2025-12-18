package com.cnatii.mom.report.controller;


import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.HomePageService;
import com.cnatii.mom.report.vo.output.QuarterDataGetVo;
import com.cnatii.mom.report.vo.query.HomePageQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 首页
 *
 * @author WangY
 * @date 2024/09/09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/homePage")
@Tag(name = "首页")
public class HomePageController {


    @Resource
    private HomePageService homePageService;


    /**
     * 月份数据
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/monthData")
    @Operation(summary = "月份数据")
    public RestResult<JSONObject> monthData(){
        JSONObject jsonObject = homePageService.monthData();
        return RestResult.success(jsonObject);
    }

    /**
     * 季度数据
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/quarterData")
    @Operation(summary = "季度数据")
    public RestResult<List<QuarterDataGetVo>> quarterData(@RequestBody HomePageQueryVo vo){
        List<QuarterDataGetVo> quarterDataGetVos = homePageService.quarterData(vo);
        return RestResult.success(quarterDataGetVos);
    }


    /**
     * 班组日数据
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/groupDayData")
    @Operation(summary = "班组日数据")
    public RestResult<JSONArray> groupDayData(){
        JSONArray objects = homePageService.groupDayData();
        return RestResult.success(objects);
    }

    /**
     * 产量汇总(七天)
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/yieldSummaryBySevenDay")
    @Operation(summary = "产量汇总(七天)")
    public RestResult<JSONArray> yieldSummaryBySevenDay(){
        JSONArray objects = homePageService.yieldSummaryBySevenDay();
        return RestResult.success(objects);
    }

    /**
     * 产量汇总(月度汇总)
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/yieldSummaryByMonth")
    @Operation(summary = "产量汇总(月度汇总)")
    public RestResult<JSONArray> yieldSummaryByMonth(){
        JSONArray objects = homePageService.yieldSummaryByMonth();
        return RestResult.success(objects);
    }

    /**
     * 质量数据
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/qualityData")
    @Operation(summary = "质检部数据")
    public RestResult<JSONObject> qualityData(@RequestBody HomePageQueryVo vo){
        JSONObject jsonObject = homePageService.qualityData(vo);
        return RestResult.success(jsonObject);
    }

    /**
     * 修复历史数据:删除redis不过期key
     *
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/fixDeleteRedisKeys")
    @Operation(summary = "修复历史数据:删除redis不过期key")
    public RestResult<String> fixDeleteRedisKeys(@RequestParam("key") String key){
        Boolean aBoolean = homePageService.fixDeleteRedisKeys(key);
        return RestResult.success(aBoolean?"删除key成功":"删除key失败");
    }
}
