package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.service.TAHangerService;
import com.cnatii.mom.hanger.vo.output.TAHangerDetailAggregateVo;
import com.cnatii.mom.hanger.vo.output.TAHangerLineOutputSummaryVo;
import com.cnatii.mom.hanger.vo.query.TAHangerDetailAggregateQueryVo;
import com.cnatii.mom.hanger.vo.query.TAHangerLineAggregateQueryVo;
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

import java.io.IOException;
import java.util.List;

/**
 * <p>
 * 吊挂站位管理 前端控制器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/taHanger")
@Tag(name = "同安吊挂接口")
public class TaHangerController {
    @Resource
    private TAHangerService taHangerService;

    /**
     * 查询同安产量线别聚合数据
     * 按组别分组并统计数量汇总
     *
     * @param queryVo 查询参数
     * @return 组别数量汇总列表
     */
    @PostMapping("/queryLineAggregateData")
    @Operation(summary = "查询同安产量线别聚合数据")
    public RestResult<List<TAHangerLineOutputSummaryVo>> queryLineAggregateData(@RequestBody TAHangerLineAggregateQueryVo queryVo) throws IOException {
        return RestResult.success(taHangerService.queryLineAggregateData(queryVo.getStartTime(), queryVo.getEndTime()));
    }

    /**
     * 查询同安产量明细聚合数据
     * 按制单号、款号、颜色、尺码、工序号、代码、工号、姓名、站位、组别、工序名称分组并统计数量汇总
     *
     * @param queryVo 查询参数
     * @return 产量明细聚合结果列表
     */
    @PostMapping("/queryDetailAggregateData")
    @Operation(summary = "查询同安产量明细聚合数据")
    public RestResult<List<TAHangerDetailAggregateVo>> queryDetailAggregateData(@RequestBody TAHangerDetailAggregateQueryVo queryVo) throws IOException {
        return RestResult.success(taHangerService.queryDetailAggregateData(queryVo));
    }

    /**
     * 导出同安产量明细聚合数据
     *
     * @param param 查询产量上报数据
     */
    @PostMapping("/exportDetailAggregateData")
    @Operation(summary = "导出报工数据")
    public void export(@RequestBody @Valid TAHangerDetailAggregateQueryVo param, HttpServletResponse response) throws IOException {
        taHangerService.exportDetailAggregateData(param, response);
    }

}
