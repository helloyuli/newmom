package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;
import com.cnatii.mom.common.report.dto.view.DailyAssetVolumeViewDto;
import com.cnatii.mom.report.mapper.DailyAssetVolumeMapper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.DailyAssetVolumeService;
import com.cnatii.mom.report.service.FinanceReportService;
import com.cnatii.mom.report.vo.output.DailyAssetVolumeGetVo;
import com.cnatii.mom.report.vo.query.FinanceReportQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 财务报表-控制器
 *
 * @author WangY
 * @date 2024/09/12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/finance-report")
@Tag(name = "财务报表")
public class FinanceReportController {

    @Resource
    private FinanceReportService service;

    @Resource
    private DailyAssetVolumeService dailyAssetVolumeService;

    /**
     * 每日件资产量报表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/dailyAssetVolumeReport")
    @Operation(summary = "每日件资产量报表")
    public RestResult<List<DailyAssetVolumeGetVo>> dailyAssetVolumeReport(@RequestBody FinanceReportQueryVo queryVo){
        PageInfo<DailyAssetVolumeViewDto> pageInfo = service.dailyAssetVolumeReport(queryVo);

        List<DailyAssetVolumeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DailyAssetVolumeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 重新计算工资
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/reComputeWages")
    @Operation(summary = "重新计算工资")
    public RestResult<String> reComputeWages(@RequestBody FinanceReportQueryVo queryVo){
        DailyAssetVolumeBatchAddDto batchAddDto = new DailyAssetVolumeBatchAddDto();
        if (CollUtil.isNotEmpty(queryVo.getDateList())) {
            LocalDate startDate = LocalDate.parse(queryVo.getDateList().get(0));
            LocalDate endDate = LocalDate.parse(queryVo.getDateList().get(1));
            batchAddDto.setDateSpaceList(CollUtil.toList(startDate, endDate));
        }
        batchAddDto.setModelCode(queryVo.getModelCode());
        dailyAssetVolumeService.batchAdd(batchAddDto);
        return RestResult.success("重新计算成功");
    }

    /**
     * 导出每日资产量报告
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportDailyAssetVolumeReport")
    @Operation(summary = "导出每日件资产量报表")
    public void exportDailyAssetVolumeReport(@RequestBody FinanceReportQueryVo queryVo, HttpServletResponse response){
        service.exportDailyAssetVolumeReport(queryVo, response);
    }

    /**
     * 车间生产报表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/workshopProductionReport")
    @Operation(summary = "车间生产报表")
    public RestResult<JSONArray> workshopProductionReport(@RequestBody FinanceReportQueryVo queryVo){
        JSONArray objects = service.workshopProductionReport(queryVo);
        return RestResult.success(objects);
    }

    /**
     * 导出车间生产报表
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportWorkshopProductionReport")
    @Operation(summary = "导出车间生产报表")
    public void exportWorkshopProductionReport(@RequestBody FinanceReportQueryVo queryVo, HttpServletResponse response){
        service.exportWorkshopProductionReport(queryVo, response);
    }


    /**
     * 通过excel导入考勤
     *
     * @param file  文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importAttend")
    @Operation(summary = "导入考勤")
    public RestResult<String> importAttend(@RequestParam("file") MultipartFile file){
        Boolean flag = service.importAttend(file);
        return flag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    /**
     *  更新考勤
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateAttend")
    @Operation(summary = "更新考勤")
    public RestResult<String> updateAttend(@RequestBody FinanceReportQueryVo queryVo){
        Boolean flag = service.updateAttend(queryVo);
        return  flag ? RestResult.success("更新成功") :RestResult.fail("更新失败");
    }


    /**
     *  获取每日资产量报表(一级页面)
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link DailyAssetVolumeGetVo }>>
     */
    @PostMapping("/topDailyAssetVolumeReport")
    @Operation(summary = "获取每日资产量报表(一级页面)")
    public RestResult<List<DailyAssetVolumeGetVo>> topDailyAssetVolumeReport(@RequestBody FinanceReportQueryVo queryVo){

        PageInfo<DailyAssetVolumeViewDto> pageInfo = service.topDailyAssetVolumeReport(queryVo);
        List<DailyAssetVolumeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DailyAssetVolumeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     *  导出每日资产量报表(一级页面)
     *
     * @param queryVo 查询vo
     * @param response 响应
     */
    @PostMapping("/exportTopDailyAsset")
    @Operation(summary = "导出每日资产量报表(一级页面)")
    public void exportTopDailyAsset(@RequestBody FinanceReportQueryVo queryVo, HttpServletResponse response){
        service.exportTopDailyAsset(queryVo, response);
    }


}
