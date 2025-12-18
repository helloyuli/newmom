package com.cnatii.mom.product.controller;

import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.product.biz.BiweeklyPlanDateBiz;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlanDate;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.BiweeklyPlanDateMapper;
import com.cnatii.mom.product.service.BiweeklyPlanDateService;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDatePostVo;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDatePutVo;
import com.cnatii.mom.product.vo.output.BiweeklyPlanDateGetVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanDateQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 双周计划日期关联表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/biweekly-plan-date")
@Tag(name = "双周计划日期关联表")
public class BiweeklyPlanDateController {


    @Resource
    private BiweeklyPlanDateService biweeklyPlanDateService;

    @PostMapping("/biweePlanImportDate")
    @Operation(summary = "双周计划导入顺序号时间产量")
    public RestResult<String> biweePlanImportDate(@RequestParam("file") MultipartFile file,
                                             @RequestParam("biweeklyPlanId") String biweeklyPlanId,
                                             @RequestParam("deptId") String deptId,
                                             @RequestParam("plantTimeList")  String plantTimeListStr) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<LocalDate> plantTimeDateList = new ArrayList<>();

        List<String> plantTimeList = JSONArray.parseArray(plantTimeListStr, String.class);
        if (CollUtil.isEmpty(plantTimeList) || plantTimeList.size() == 0){
            throw new ServiceException("选择时间区间");
        }
        for (String localDateStr : plantTimeList) {
            LocalDate plantTime = LocalDate.parse(localDateStr, formatter);
            plantTimeDateList.add(plantTime);
        }

        return RestResult.success(biweeklyPlanDateService.biweePlanImportDate(file, biweeklyPlanId,deptId,plantTimeDateList));
    }

    @GetMapping("/datePostpone/{productBiweeklyPlanDateId}")
    @Operation(summary = "双周计划日期顺延一天")
    public RestResult<String> datePostpone(@PathVariable String productBiweeklyPlanDateId) {

        Boolean datePostponeFlg = biweeklyPlanDateService.datePostpone(productBiweeklyPlanDateId);

        return datePostponeFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @PostMapping("/datePostponeItem")
    @Operation(summary = "双周计划明细日期顺延一天")
    public RestResult<String> datePostponeItem(@RequestBody BiweeklyPlanDatePutVo datePutVo) {

        Boolean datePostponeFlg = biweeklyPlanDateService.datePostponeItem(datePutVo);

        return datePostponeFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    @PutMapping("/updatePlanDate")
    @Operation(summary = "修改双周计划日期数据")
    public RestResult<String> updatePlanDate(@RequestBody BiweeklyPlanDatePutVo datePutVo) {

        BiweeklyPlanDateModifyDto dateModifyDto = BiweeklyPlanDateMapper.INSTANCE.putVo2Dto(datePutVo);

        return  RestResult.success(biweeklyPlanDateService.updatePlanDate(dateModifyDto));
    }

    @PutMapping("/batchUpdatePlanDate")
    @Operation(summary = "批量修改双周计划日期数据")
    public RestResult<String> batchUpdatePlanDate(@RequestBody BiweeklyPlanDatePutVo datePutVo) {

        BiweeklyPlanDateModifyDto dateModifyDto = BiweeklyPlanDateMapper.INSTANCE.putVo2Dto(datePutVo);

        return  RestResult.success(biweeklyPlanDateService.batchUpdatePlanDate(dateModifyDto));
    }

    @PutMapping("/fixHistoryData")
    @Operation(summary = "修复双周计划历史数据")
    public RestResult<String> fixHistoryData() {
        biweeklyPlanDateService.fixHistoryData();
        return RestResult.success("修复成功");
    }


    @PutMapping("/fixHistoryData2")
    @Operation(summary = "修复双周计划历史数据2")
    public RestResult<String> fixHistoryData2() {
        biweeklyPlanDateService.fixHistoryData2();
        return RestResult.success("修复成功");
    }
}
