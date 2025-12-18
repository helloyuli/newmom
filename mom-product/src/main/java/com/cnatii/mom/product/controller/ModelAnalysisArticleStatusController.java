package com.cnatii.mom.product.controller;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.AnalysisArticleStatus;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleStatusMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisArticleStatusService;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleStatusPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleStatusPutVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleStatusQueryVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 工价创建货号状态表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelAnalysisArticleStatus")
@Tag(name = "工价创建货号状态表")
public class ModelAnalysisArticleStatusController {

    @Resource
    private ModelAnalysisArticleStatusService modelAnalysisArticleStatusService;


    /**
     * 修改工价创建货号状态表
     */
    @PostMapping("/update")
    @Operation(summary = "修改工价创建货号状态表")
    public RestResult<String> update(@RequestBody ModelAnalysisArticleStatusPutVo modelAnalysisArticleStatusPutVo) {
        ModelAnalysisArticleStatusModifyDto modifyDto = ModelAnalysisArticleStatusMapper.INSTANCE.putVo2Dto(modelAnalysisArticleStatusPutVo);
        return modelAnalysisArticleStatusService.update(modifyDto) ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 提交确认
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitConfirm")
    @Operation(summary = "提交确认")
    public RestResult<String> submitConfirm(@RequestBody ModelAnalysisArticleStatusPostVo postVo) {
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.submitConfirm(addDto);
        return RestResult.success("提交成功");
    }


    /**
     * 同安-工价创建提交确认
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taSubmitConfirm")
    @Operation(summary = "同安-工价创建提交确认")
    public RestResult<String> taSubmitConfirm(@RequestBody ModelAnalysisArticleStatusPostVo postVo) {
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.taSubmitConfirm(addDto);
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
    public RestResult<String> batchConfirm(@RequestBody ModelAnalysisArticleStatusPostVo postVo) {
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.batchConfirm(addDto);
        return RestResult.success("确认成功");
    }

    /**
     * 提交审核
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitAudit")
    @Operation(summary = "提交审核")
    public RestResult<String> submitAudit(@RequestBody ModelAnalysisArticleStatusPostVo postVo) {
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.submitAudit(addDto);
        return RestResult.success("提交成功");
    }


    /**
     * 同安-提交审核
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taSubmitAudit")
    @Operation(summary = "同安-提交审核")
    public RestResult<String> taSubmitAudit(@RequestBody ModelAnalysisArticleStatusPostVo postVo) {
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.taSubmitAudit(addDto);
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
    public RestResult<String> batchAudit(@RequestBody ModelAnalysisArticleStatusPostVo postVo) {
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.batchAudit(addDto);
        return RestResult.success("批量审核成功");
    }

    /**
     * 工序备注通知
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/noticeMemoProcess")
    @Operation(summary = "工序备注通知")
    public RestResult<String> noticeMemoProcess(@RequestBody ModelAnalysisProcessQueryVo queryVo) {
        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        modelAnalysisArticleStatusService.noticeMemoProcess(queryDto);
        return RestResult.success("通知成功");
    }


    /**
     * 工序备注通知（版本）
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/noticeMemoVersionProcess")
    @Operation(summary = "工序备注通知（版本）")
    public RestResult<String> noticeMemoVersionProcess(@RequestBody ModelAnalysisProcessQueryVo queryVo) {
        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        modelAnalysisArticleStatusService.noticeMemoVersionProcess(queryDto);
        return RestResult.success("通知成功");
    }


    /**
     * 工价创建反审核
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/counterAudit")
    @Operation(summary = "工价创建反审核")
    public RestResult<String> counterAudit(@RequestBody ModelAnalysisArticleStatusPostVo postVo){
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.counterAudit(addDto);
        return RestResult.success("反审核成功");
    }



    /**
     * 同安-工价创建反审核
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taCounterAudit")
    @Operation(summary = "同安-工价创建反审核")
    public RestResult<String> taCounterAudit(@RequestBody ModelAnalysisArticleStatusPostVo postVo){
        ModelAnalysisArticleStatusAddDto addDto = ModelAnalysisArticleStatusMapper.INSTANCE.postVo2Dto(postVo);
        modelAnalysisArticleStatusService.taCounterAudit(addDto);
        return RestResult.success("反审核成功");
    }

    /**
     * 状态选择
     *
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/statusSelect")
    @Operation(summary = "工价创建状态审核下拉")
    public RestResult<JSONArray> statusSelect(){
        AnalysisArticleStatus[] analysisArticleStatuses = AnalysisArticleStatus.values();
        JSONArray jsonArray = new JSONArray();
        for (AnalysisArticleStatus status : analysisArticleStatuses) {
            JSONObject tmpObj = new JSONObject();
            tmpObj.put("code", status.getCode());
            tmpObj.put("name", status.getName());
            if (!AnalysisArticleStatus.CREATED_NO_UPLOAD.getCode().equals(status.getCode())) {
                jsonArray.add(tmpObj);
            }
        }
        return RestResult.success(jsonArray);
    }


    /**
     *  同安-工价创建审核进度
     *
     * @param articleStatusId 工价创建状态表主键
     * @return {@link RestResult }<{@link Object }>
     */
    @GetMapping("/taReviewProgress/{articleStatusId}")
    @Operation(summary = "同安-工价创建审核进度")
    public RestResult<Object> taReviewProgress(@PathVariable String articleStatusId) {

        return RestResult.success(modelAnalysisArticleStatusService.taReviewProgress(articleStatusId));
    }

}
