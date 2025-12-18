package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.product.biz.ModelAnalysisArticleWorkshopStatusBiz;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleWorkshopStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleWorkshopStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleWorkshopStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleWorkshopStatusViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisArticleWorkshopStatus;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleStatusMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleWorkshopStatusMapper;
import com.cnatii.mom.product.service.ModelAnalysisArticleWorkshopStatusService;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleStatusPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleWorkshopStatusPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleWorkshopStatusPutVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPushVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisArticleWorkshopStatusGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleWorkshopStatusQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 工价创建货号工段状态表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-article-workshop-status")
@Tag(name = "工价创建货号工段状态表")
public class ModelAnalysisArticleWorkshopStatusController {

    private final ModelAnalysisArticleWorkshopStatusBiz biz;
    private final ModelAnalysisArticleWorkshopStatusService service;

    @Autowired(required = false)
    public ModelAnalysisArticleWorkshopStatusController(ModelAnalysisArticleWorkshopStatusBiz biz, ModelAnalysisArticleWorkshopStatusService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 提交确认
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitConfirm")
    @Operation(summary = "提交确认")
    public RestResult<String> submitConfirm(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        service.submitConfirm(addDto);
        return RestResult.success("提交成功");
    }

    /**
     * 批量确认
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchConfirm")
    @Operation(summary = "批量确认")
    public RestResult<String> batchConfirm(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        service.batchConfirm(addDto);
        return RestResult.success("确认成功");
    }


    /**
     * 提交确认
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/deApproveConfirm")
    @Operation(summary = "反审核提交")
    public RestResult<String> deApproveConfirm(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        service.deApproveConfirm(addDto);
        return RestResult.success("反审成功");
    }

    /**
     * 批量确认
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchDeApproveConfirm")
    @Operation(summary = "批量反审核提交")
    public RestResult<String> batchDeApproveConfirm(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        service.batchDeApproveConfirm(addDto);
        return RestResult.success("反审成功");
    }



    /**
     * 提交审核
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitAudit")
    @Operation(summary = "提交审核")
    public RestResult<String> submitAudit(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        service.submitAudit(addDto);
        return RestResult.success("提交成功");
    }


    /**
     * 批量审核
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchAudit")
    @Operation(summary = "批量审核")
    public RestResult<String> batchAudit(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        service.batchAudit(addDto);
        return RestResult.success("批量审核成功");
    }



    /**
     * 款式配套工序提交工价
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/submitWage")
    @Operation(summary = "款式配套工序提交工价")
    @RepeatSubmit
    public RestResult<String> submitCropWage(@RequestBody ModelAnalysisArticleWorkshopStatusPutVo putVo) {
        return service.submitCropWage(putVo) ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }

    /**
     * 修改是否按照货号推送工价设置
     *
     * @param postVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/splitArticleNoPush")
    @Operation(summary = "修改是否按照货号推送工价设置")
    public RestResult<String> splitArticleNoPush(@RequestBody ModelAnalysisArticleWorkshopStatusPostVo postVo) {
        ModelAnalysisArticleWorkshopStatusAddDto addDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.postVo2Dto(postVo);
        return service.splitArticleNoPush(addDto) ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    @PostMapping("/importWagesExcel")
    @Operation(summary = "工段工价导入")
    public RestResult<String> importWagesExcel(@RequestPart(name = "file") MultipartFile file) {
        service.importWagesExcel(file);
        return RestResult.success("导入成功");
    }

    @PostMapping("/exportWagesExcel")
    @Operation(summary = "工段工价导出")
    public void exportWagesExcel(@RequestBody ModelAnalysisArticleWorkshopStatusQueryVo queryVo, HttpServletResponse response) {
        service.exportWagesExcel(queryVo,response);
    }

    @PostMapping("/workshopPricePreview")
    @Operation(summary = "工段工价预览")
    public RestResult<JSONObject> workshopPricePreview(@RequestBody ModelAnalysisArticleWorkshopStatusQueryVo queryVo) {
        ModelAnalysisArticleWorkshopStatusQueryDto queryDto = ModelAnalysisArticleWorkshopStatusMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.workshopPricePreview(queryDto));
    }

    @PostMapping("/exportWagesPreview")
    @Operation(summary = "导出工价预览")
    public void exportWagesPreview(@RequestBody ModelAnalysisArticleWorkshopStatusQueryVo queryVo, HttpServletResponse response) {
        service.exportWagesPreview(queryVo,response);
    }

}
