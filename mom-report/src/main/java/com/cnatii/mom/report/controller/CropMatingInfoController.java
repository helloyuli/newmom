package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.service.CropMatingInfoService;
import com.cnatii.mom.report.vo.output.CropMatingGetVo;
import com.cnatii.mom.report.vo.query.CropMatingInfoQueryVo;
import com.cnatii.mom.report.vo.query.SpreaderClothInfoQueryVo;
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

/**
 * @program: mom
 * @description: 裁剪配套用量核对表
 * @author: sxm
 * @create: 2024-04-10 14:26
 **/
@Slf4j
@RestController
@Validated
@RequestMapping("/cropMatingInfo")
@Tag(name = "裁剪配套用量核对表")
public class CropMatingInfoController {

    @Resource
    CropMatingInfoService service;


    /**
     * @Description: 裁剪配套主报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Operation(summary = "裁剪配套主报表")
    @PostMapping("/cropMatingPrimaryReport")
    public RestResult<CropMatingGetVo> cropMatingPrimaryReport(@RequestBody @Valid CropMatingInfoQueryVo vo) {
        CropMatingGetVo getVo = service.cropMatingPrimaryReport(vo);
        return RestResult.success(getVo);
    }


    /**
     * @Description: 裁剪配套主报表导出
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Operation(summary = "裁剪配套主报表导出")
    @PostMapping("/cropMatingPrimaryReportExport")
    public void cropMatingPrimaryReportExport(@RequestBody @Valid CropMatingInfoQueryVo vo, HttpServletResponse response) throws IOException {
        service.cropMatingPrimaryReportExport(vo, response);
    }


    /**
     * @Description: 裁剪配套子报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Operation(summary = "裁剪配套子报表")
    @PostMapping("/cropMatingLesserReport")
    public RestResult<CropMatingGetVo> cropMatingLesserReport(@RequestBody @Valid CropMatingInfoQueryVo vo) {
        CropMatingGetVo getVo = service.cropMatingLesserReport(vo);
        return RestResult.success(getVo);
    }

    /**
     * @Description: 裁剪配套裁剪任务卷包明细报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Operation(summary = "裁剪配套裁剪任务卷包明细报表")
    @PostMapping("/spreaderDetailClothReport")
    public RestResult<CropMatingGetVo> spreaderDetailClothReport(@RequestBody @Valid SpreaderClothInfoQueryVo queryVo) {
        CropMatingGetVo getVo = service.spreaderDetailClothReport(queryVo.getInstructFormIdList());
        return RestResult.success(getVo);
    }

}
