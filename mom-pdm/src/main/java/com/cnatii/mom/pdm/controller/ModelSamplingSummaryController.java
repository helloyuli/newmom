package com.cnatii.mom.pdm.controller;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.pdm.service.ModelSamplingSummaryService;
import com.cnatii.mom.pdm.vo.output.ModelSamplingSummaryGetVo;
import jakarta.servlet.http.HttpServletResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-summary")
@RequiredArgsConstructor
@Tag(name = "开发管理样衣汇总表")
public class ModelSamplingSummaryController {

    private final ModelSamplingSummaryService service;


    /**
     * 根据条件查询款式样衣汇总表
     *
     * @param queryDto 样衣汇总表查询条件
     * @return {@link RestResult }<{@link List }<{@link ModelQueryDto }>>
     * @author lifuhao
     * @date 2025/08/14 20:47:28
     */
    @PostMapping("/queryModelSamplingSummary")
    @Operation(summary = "根据条件查询款式样衣汇总表")
    public RestResult<List<ModelSamplingSummaryGetVo>> queryModelSamplingSummary(@RequestBody @Valid ModelQueryDto queryDto) {
        return RestResult.success(service.queryModelSamplingSummary(queryDto));
    }


    /**
     * 根据条件查询款式样衣汇总明细表 （二级菜单）
     *
     * @param queryDto 样衣汇总表明细查询条件
     * @return {@link RestResult }<{@link List }<{@link ModelQueryDto }>>
     * @author lifuhao
     * @date 2025/08/14 20:47:28
     */
    @PostMapping("/queryModelSamplingSummaryDetail")
    @Operation(summary = "查询款式样衣汇总明细表")
    public RestResult<List<ModelSamplingSummaryGetVo>> queryModelSamplingSummaryDetail(@RequestBody @Valid ModelQueryDto queryDto) {
        return RestResult.success(service.queryModelSamplingSummaryDetail(queryDto));
    }

    /**
     * 查询款式样衣汇总明细版师汇总信息 （三级菜单）
     *
     * @param queryDto 样衣汇总表明细版师汇总查询条件
     * @return {@link RestResult }<{@link List }<{@link ModelQueryDto }>>
     * @author lifuhao
     * @date 2025/08/14 20:47:28
     */
    @PostMapping("/queryModelSamplingPatternMakerSummary")
    @Operation(summary = "查询款式样衣汇总明细版师汇总信息")
    public RestResult<List<ModelSamplingSummaryGetVo>> queryModelSamplingPatternMakerSummary(@RequestBody @Valid ModelQueryDto queryDto) {
        return RestResult.success(service.queryModelSamplingPatternMakerSummary(queryDto));
    }

    /**
     * 配送表-导出
     *
     * @return
     */
    @PostMapping("/modelSamplingSummaryExport")
    @Operation(summary = "配送报表主表数据导出")
    public void modelSamplingSummaryExport(@RequestBody ModelQueryDto queryDto, HttpServletResponse response) {
        service.modelSamplingSummaryExport(queryDto, response);
    }
}
