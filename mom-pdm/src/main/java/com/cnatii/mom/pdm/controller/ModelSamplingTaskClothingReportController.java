package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskClothingReportBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskClothingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskClothingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskClothingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskClothingReportViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskClothingReport;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskClothingReportMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskClothingReportService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskClothingReportPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskClothingReportPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskClothingReportGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskClothingReportQueryVo;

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
 * 打样管理样衣质检报工表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-clothing-report")
@Tag(name = "打样管理样衣质检报工表")
public class ModelSamplingTaskClothingReportController {

    private final ModelSamplingTaskClothingReportBiz biz;
    private final ModelSamplingTaskClothingReportService service;


    @Autowired(required = false)
    public ModelSamplingTaskClothingReportController(ModelSamplingTaskClothingReportBiz biz, ModelSamplingTaskClothingReportService service) {
        this.biz = biz;
        this.service = service;
    }

    @PostMapping("/queryReportSum")
    @Operation(summary = "查询汇总")
    public RestResult<JSONObject> queryReportSum(@RequestBody @Valid ModelSamplingTaskClothingReportQueryVo queryVo) {

        // 1、新增处理
        ModelSamplingTaskClothingReportQueryDto queryDto = ModelSamplingTaskClothingReportMapper.INSTANCE.queryVo2Dto(queryVo);

       return RestResult.success(service.queryReportSum(queryDto));
    }



    /**
     * 报工提交
     *
     * @param postModelSamplingTaskClothingReportVo 生成打样管理样衣质检报工表vo
     * @return 报工提交
     * {
     *     "sampleingTaskId": "",
     *     "reportPersonIdList": [
     *         "",
     *         ""
     *     ],
     *     "reportNum": 10,
     *     "reportDate": "2025-03-24"
     * }
     */
    @PostMapping("/reportSubmit")
    @Operation(summary = "样衣品质报工提交")
    public RestResult<String> reportSubmit(@RequestBody @Valid ModelSamplingTaskClothingReportPostVo postModelSamplingTaskClothingReportVo) {

        // 1、新增处理
        ModelSamplingTaskClothingReportAddDto addDto = ModelSamplingTaskClothingReportMapper.INSTANCE.postVo2Dto(postModelSamplingTaskClothingReportVo);

        Boolean addFlg = service.reportSubmit(addDto);

        return addFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }



}
