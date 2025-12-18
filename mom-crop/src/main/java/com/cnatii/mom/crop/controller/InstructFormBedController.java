package com.cnatii.mom.crop.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.InstructFormBedBiz;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.InstructFormBedMapper;
import com.cnatii.mom.crop.service.InstructFormBedService;
import com.cnatii.mom.crop.vo.input.InstructFormBedPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormBedPutVo;
import com.cnatii.mom.crop.vo.output.Column;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedQueryVo;

import com.cnatii.mom.crop.vo.query.InstructFormPrintQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-bed")
@Tag(name = "裁剪任务床次唛架")
public class InstructFormBedController {

    private final InstructFormBedBiz biz;
    private final InstructFormBedService service;

    @Autowired(required = false)
    public InstructFormBedController(InstructFormBedBiz biz, InstructFormBedService service) {
        this.biz = biz;
        this.service = service;
    }



    @PostMapping("/updateBed")
    @Operation(summary = "更新菲票床次数据(规则)")
    public RestResult<String> updateBed(@RequestBody @Valid InstructFormBedPutVo putInstructFormBedVo) {
        Boolean updateFlg = service.updateBed(putInstructFormBedVo);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/updateBedNumPrint")
    @Operation(summary = "更新菲票床次打印计划数据(尺码)")
    public RestResult<String> updateBedNumPrint(@RequestBody JSONObject bedNumJSON) {
        Boolean updateFlg = service.updateBedNumPrint(bedNumJSON);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    @PostMapping("/queryBedNumSplitMarker")
    @Operation(summary = "查询菲票床次尺码拆分件数")
    public RestResult<JSONObject> queryBedNumSplitMarker(@RequestBody InstructFormBedQueryVo queryVo) {
        //查询菲票床次尺码拆分件数
        return RestResult.success(service.queryBedNumSplitMarker(queryVo));
    }


    @PostMapping("/updateBedNumSplitMarker")
    @Operation(summary = "更新菲票床次尺码拆分件数")
    public RestResult<String> updateBedNumSplitMarker(@RequestBody JSONObject bedNumJSON) {
        //更新菲票床次尺码拆分件数
        Boolean updateFlg = service.updateBedNumSplitMarker(bedNumJSON);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/optionsPart")
    @Operation(summary = "获取裁片下拉数据")
    public RestResult<List<JSONObject>> optionsPart(@RequestBody InstructFormBedQueryVo queryVo) {

        List<JSONObject> columnList = service.optionsPart(queryVo);
        return RestResult.success(columnList);
    }


    @PostMapping("/optionsNextId")
    @Operation(summary = "获取顺序号下拉数据")
    public RestResult<List<JSONObject>> optionsNextId(@RequestBody InstructFormBedQueryVo queryVo) {

        List<JSONObject> columnList = service.optionsNextId(queryVo);
        return RestResult.success(columnList);
    }

    @PostMapping("/optionsMeasure")
    @Operation(summary = "获取尺码下拉数据")
    public RestResult<List<JSONObject>> optionsMeasure(@RequestBody InstructFormBedQueryVo queryVo) {

        List<JSONObject> columnList = service.optionsMeasure(queryVo);
        return RestResult.success(columnList);
    }

    @PostMapping("/splitGetMaxBed")
    @Operation(summary = "拆分获取最大床次")
    public RestResult<Integer> splitGetMaxBed(@RequestBody @Valid InstructFormBedQueryVo queryVo) {
        return RestResult.success(service.splitGetMaxBed(queryVo));
    }



    @PostMapping("/splitFormBed")
    @Operation(summary = "拆分拉布剩余层数，新增床次")
    public RestResult<String> splitFormBed(@RequestBody @Valid InstructFormBedPutVo putInstructFormBedVo) {
        Boolean updateFlg = service.splitFormBed(putInstructFormBedVo);
        return updateFlg ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }


    @PostMapping("/mergeSplitFormBed")
    @Operation(summary = "多色合并裁剪拆分")
    public RestResult<String> mergeSplitFormBed(@RequestBody @Valid InstructFormBedPutVo putInstructFormBedVo) {
        Boolean updateFlg = service.mergeSplitFormBed(putInstructFormBedVo);
        return updateFlg ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }

    @PostMapping("/waitSplitQueryBed")
    @Operation(summary = "任务拆分床次查询待拉布床次")
    public RestResult<List<JSONObject>> waitSplitQueryBed(@RequestBody @Valid InstructFormBedQueryVo queryVo) {
        return RestResult.success(service.waitSplitQueryBed(queryVo));
    }
}
