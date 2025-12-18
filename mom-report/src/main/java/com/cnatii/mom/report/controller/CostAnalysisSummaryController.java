package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.query.CostAnalysisSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.CostAnalysisSummaryViewDto;
import com.cnatii.mom.report.mapper.CostAnalysisSummaryMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.CostAnalysisSummaryService;
import com.cnatii.mom.report.vo.output.CostAnalysisSummaryGetVo;
import com.cnatii.mom.report.vo.query.CostAnalysisSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 成本分析汇总表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cost-analysis-summary")
@Tag(name = "成本分析汇总表")
public class CostAnalysisSummaryController {

    @Resource
    private CostAnalysisSummaryService service;


    /**
     * 分页查询成本分析汇总表列表
     *
     * @param queryCostAnalysisSummaryVo 查询成本分析汇总表vo
     * @return 成本分析汇总表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询成本分析汇总表列表")
    public RestResult<List<CostAnalysisSummaryGetVo>> queryPage(@RequestBody @Valid CostAnalysisSummaryQueryVo queryCostAnalysisSummaryVo) {

        //1、信息转换处理
        CostAnalysisSummaryQueryDto queryCostAnalysisSummaryDto = CostAnalysisSummaryMapper.INSTANCE.queryVo2Dto(queryCostAnalysisSummaryVo);

        //2、查询处理
        PageInfo<CostAnalysisSummaryViewDto> pageInfo = service.queryPage(queryCostAnalysisSummaryDto);

        List<CostAnalysisSummaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CostAnalysisSummaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }




    /**
     * 表格导出
     *
     * @param requestVo 请求vo
     * @param response  响应
     */
    @PostMapping("/exportExcel")
    @Operation(summary = "excel导出")
    public void exportExcel(@RequestBody CostAnalysisSummaryQueryVo requestVo, HttpServletResponse response){
        CostAnalysisSummaryQueryDto queryDto = CostAnalysisSummaryMapper.INSTANCE.queryVo2Dto(requestVo);
        service.exportExcel(queryDto, response);
    }

    /**
     * 表格导入
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "excel导入")
    public RestResult<String> importExcel(@RequestPart("file")MultipartFile file){
        service.importExcel(file);
        return RestResult.success("导入成功");
    }

}
