package com.cnatii.mom.hanger.controller.board;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.service.KanbanMaintainDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @author lifuhao
 * @version 1.0
 * 描述：生产车间看板控制器
 * @date 2024/4/25 8:59
 */

@Slf4j
@RestController
@Validated
@RequestMapping("/workshop-kanban")
@Tag(name = "生产车间看板控制器")
public class WorkshopKanbanController {
    private final KanbanMaintainDetailService maintainDetailService;

    public WorkshopKanbanController(KanbanMaintainDetailService maintainDetailService) {
        this.maintainDetailService = maintainDetailService;
    }


    /**
     * @describe 近七日生产情况  默认车间维度开始
     * @author lfh
     * @date 2024/04/25 14:48
     **/
    @GetMapping("/sevenDaysWork/{worktype}")
    @Operation(summary = "近七日生产情况")
    public RestResult<Object> sevenDaysWork(@PathVariable Integer worktype) {
        JSONArray responseJa = maintainDetailService.sevenDayProduction(worktype);
        return RestResult.success(responseJa);
    }


    /**
     * @describe 车间看板中间月数据汇总
     * @author lfh
     * @date 2024/04/25 14:48
     **/
    @GetMapping("/workMonthSummary/{worktype}")
    @Operation(summary = "车间看板中间月数据汇总")
    public RestResult<Object> workMonthSummary(@PathVariable Integer worktype) {
        JSONArray responseJa = maintainDetailService.workMonthSummary(worktype);
        return RestResult.success(responseJa);
    }

    /**
     * @describe 车间看板异常信息
     * @author lfh
     * @date 2024/04/25 14:48
     **/
    @GetMapping("/abnormalInformation/{worktype}")
    @Operation(summary = "车间看板异常信息")
    public RestResult<Object> abnormalInformation(@PathVariable Integer worktype) {
        JSONArray responseJa = maintainDetailService.abnormalInformation(worktype);
        return RestResult.success(responseJa);
    }



    /**
     * @describe 在产订单生产进度
     * @author lfh
     * @date 2024/04/25 14:48
     **/
    @PostMapping("/orderProgress")
    @Operation(summary = "在产订单生产进度")
    public RestResult<Object> orderProgress(@RequestBody Map<String, Integer> worktypeMap) {
        JSONArray responseJa = maintainDetailService.orderProgress(worktypeMap.get("worktype"));
        return RestResult.success(responseJa);
    }


    /**
     * @describe 当日班组生产情况
     * @author lfh
     * @date 2024/04/25 14:48
     **/
    @GetMapping("/teamWorkProduction/{worktype}")
    @Operation(summary = "当日班组生产情况")
    public RestResult<Object> teamWorkProduction(@PathVariable Integer worktype) {
        JSONArray responseJa = maintainDetailService.teamWorkProduction(worktype);
        return RestResult.success(responseJa);
    }


}
