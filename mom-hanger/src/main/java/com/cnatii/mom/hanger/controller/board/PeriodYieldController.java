package com.cnatii.mom.hanger.controller.board;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.query.PeriodYieldQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author sxm
 * @describe 时段产量报表
 * @date 2024/3/14 14:00
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/periodYield")
@Tag(name = "时段产量报表")
public class PeriodYieldController {

    @Resource
    private YieldDayService yieldDayService;

    /**
     * @describe 查询时段产量报表
     * @author sxm
     * @date 2024/3/14 14:00
     **/
    @PostMapping("/initPeriodYield")
    @Operation(summary = "渲染时段产量报表")
    public RestResult<Object> taskPerformance(@RequestBody @Valid PeriodYieldQueryVo queryVo) {
        List<List<Object>> result = yieldDayService.initPeriodYield(queryVo);
        return RestResult.success(result);
    }


    /**
     * @Description:导出时段产量报表
     * @Author: sxm
     * @Date: 2024/3/19 9:54
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "导出时段产量报表")
    public void exportExcel(@RequestBody @Valid PeriodYieldQueryVo queryVo, HttpServletResponse response) {
        yieldDayService.exportPeriodYield(queryVo, response);
    }


}
