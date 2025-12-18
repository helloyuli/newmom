package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.UpdateStatus;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.product.biz.InstructFormCropInfoBiz;
import com.cnatii.mom.product.service.InstructFormCropInfoService;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪信息设置表 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-crop-info")
@Tag(name = "工作指令单裁剪信息设置表")
public class InstructFormCropInfoController {

    private final InstructFormCropInfoBiz biz;

    private final InstructFormCropInfoService instructFormCropInfoService;

    @Autowired(required = false)
    public InstructFormCropInfoController(InstructFormCropInfoBiz biz, InstructFormCropInfoService instructFormCropInfoService) {
        this.biz = biz;
        this.instructFormCropInfoService = instructFormCropInfoService;
    }


    /**
     * 新增模式下根据工作指令单设置主键查询自动排序后的设置列表
     *
     * @param id 新增模式下根据工作指令单设置主键查询自动排序后的设置列表
     * @return 新增结果
     */
    @GetMapping("/instructFormCropQueryAuto/{id}")
    @Operation(summary = "新增模式下根据工作指令单设置主键查询自动排序后的设置列表")
    public RestResult<List<InstructFormCropInfoVo>> instructFormCropQueryAuto(@PathVariable String id) {
        List<InstructFormCropInfoVo> instructFormCropInfoVoList = instructFormCropInfoService.instructFormCropQueryAuto(UpdateStatus.ADD, id);
        return RestResult.success(instructFormCropInfoVoList);
    }


    /**
     * 新增模式下根据工作指令单设置主键查询裁剪信息合并列表
     *
     * @param id 新增模式下根据工作指令单设置主键查询裁剪信息合并列表
     * @return 查询结果
     */
    @GetMapping("/instructFormCropMergeQuery/{id}")
    @Operation(summary = "新增模式下根据工作指令单设置主键查询裁剪信息列表")
    public RestResult<List<InstructFormCropInfoVo>> instructFormCropMergeQuery(@PathVariable String id) {
        List<InstructFormCropInfoVo> instructFormCropInfoVoList = instructFormCropInfoService.instructFormCropMergeQuery(id);
        return RestResult.success(instructFormCropInfoVoList);
    }


    /**
     * 编辑模式下根据工作指令单主键查询自动排序后的设置列表
     *
     * @param id 编辑模式下根据工作指令单主键查询自动排序后的设置列表
     * @return 新增结果
     */
    @GetMapping("/instructFormCropUpdateAuto/{id}")
    @Operation(summary = "编辑模式下根据工作指令单主键查询自动排序后的设置列表")
    public RestResult<List<InstructFormCropInfoVo>> instructFormCropUpdateAuto(@PathVariable String id) {
        List<InstructFormCropInfoVo> instructFormCropInfoVoList = instructFormCropInfoService.instructFormCropQueryAuto(UpdateStatus.UPDATE, id);
        return RestResult.success(instructFormCropInfoVoList);
    }


    @PostMapping("/queryUpdate")
    @Operation(summary = "修改层数重新计算获取数据")
    public RestResult<List<InstructFormCropInfoVo>> queryUpdate(@RequestBody @Valid List<InstructFormCropInfoVo> instructFormCropInfoVoList) {
        List<InstructFormCropInfoVo> instructFormCropInfoVos = instructFormCropInfoService.queryUpdate(instructFormCropInfoVoList);
        return RestResult.success(instructFormCropInfoVos);
    }


    /**
     * 生成工作指令单裁剪信息设置表,同时保存指令单
     *
     * @param instructFormCropInfoVoList 生成工作指令单裁剪信息设置表vo,同时保存指令单
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工作指令单裁剪信息设置表,同时保存指令单")
    public RestResult<String> add(@RequestBody @Valid List<InstructFormCropInfoVo> instructFormCropInfoVoList) {
        String instructFormId = instructFormCropInfoService.instructFormCropbatchadd(UpdateStatus.ADD, instructFormCropInfoVoList);
        return RestResult.success(instructFormId);
    }


    @PostMapping("/update")
    @Operation(summary = "修改工作指令单裁剪信息设置表,同时保存指令单")
    public RestResult<String> update(@RequestBody @Valid List<InstructFormCropInfoVo> instructFormCropInfoVoList) {
        String instructFormId = instructFormCropInfoService.instructFormCropbatchadd(UpdateStatus.UPDATE, instructFormCropInfoVoList);
        return RestResult.success(instructFormId);
    }


    /**
     * 查询工作指令单裁剪信息设置表详情
     *
     * @param id 工作指令单裁剪信息设置表ID
     * @return 工作指令单裁剪信息设置表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工作指令单裁剪信息ID查询工作指令单裁剪信息设置表详情")
    public RestResult<List<InstructFormCropInfoVo>> queryById(@PathVariable String id) {
        log.info("InstructFormCropInfoController#queryById,请求参数信息为id:{}", id);

        List<InstructFormCropInfoVo> instructFormCropInfoVoList = instructFormCropInfoService.queryInstructFormCropInfoGetReportMergerVoByInstructFormId(id);

        return RestResult.success(instructFormCropInfoVoList);
    }


}
