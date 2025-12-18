package com.cnatii.mom.pdm.controller.pubApp;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.pdm.mapper.SeamingReportMapper;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryHoursWagesMapper;
import com.cnatii.mom.pdm.service.SeamingReportService;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryHoursWagesService;
import com.cnatii.mom.pdm.vo.input.SeamingReportPostVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportPutVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesBatchPutVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportAndBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportQueryVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryHoursWagesQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 缝制报工表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/seaming-report")
@Tag(name = "缝制报工")
public class OutSeamingReportController {

    private final SeamingReportService service;

    private final SeamingReportUserSummaryHoursWagesService seamingReportUserSummaryHoursWagesService;


    @Autowired(required = false)
    public OutSeamingReportController(SeamingReportService service, SeamingReportUserSummaryHoursWagesService seamingReportUserSummaryHoursWagesService) {
        this.service = service;
        this.seamingReportUserSummaryHoursWagesService = seamingReportUserSummaryHoursWagesService;
    }


    @PostMapping("/queryReportList")
    @Operation(summary = "查询缝制报工列表")
    public RestResult<List<SeamingReportAndBarcodeGetVo>> querySewReportList(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {


        return RestResult.success(service.querySewReportList(querySeamingReportVo));
    }

    @PostMapping("/taQueryReportList")
    @Operation(summary = "(同安)查询缝制报工列表")
    public RestResult<List<SeamingReportAndBarcodeGetVo>> taQueryReportList(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {


        return RestResult.success(service.taQueryReportList(querySeamingReportVo));
    }


    /**
     * 生成缝制报工表
     *
     * @param postSeamingReportVo 生成缝制报工表vo
     * @return 新增结果
     */
    @PostMapping("/submitCreate")
    @Operation(summary = "提交新增缝制报工")
    public RestResult<String> submitCreate(@RequestBody @Valid SeamingReportPostVo postSeamingReportVo) {

        // 1、新增处理
        SeamingReportAddDto addDto = SeamingReportMapper.INSTANCE.postVo2Dto(postSeamingReportVo);

        Boolean addFlg = service.submitCreate(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/taSubmitCreate")
    @Operation(summary = "(同安)提交新增缝制报工")
    public RestResult<String> taSubmitCreate(@RequestBody @Valid SeamingReportPostVo postSeamingReportVo) {

        // 1、新增处理
        SeamingReportAddDto addDto = SeamingReportMapper.INSTANCE.postVo2Dto(postSeamingReportVo);

        Boolean addFlg = service.taSubmitCreate(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    @PostMapping("/taBatchSubmitCreate")
    @Operation(summary = "(同安)批量提交新增缝制报工")
    public RestResult<String> taBatchSubmitCreate(@RequestBody @Valid SeamingReportPostVo postSeamingReportVo) {
        // 1、新增处理
        SeamingReportAddDto addDto = SeamingReportMapper.INSTANCE.postVo2Dto(postSeamingReportVo);

        Boolean addFlg = service.taBatchSubmitCreate(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/taSelectBatchSubmitCreate")
    @Operation(summary = "(同安)批量提交新增缝制报工")
    public RestResult<String> taSelectBatchSubmitCreate(@RequestBody @Valid SeamingReportPostVo postSeamingReportVo) {
        // 1、新增处理
        SeamingReportAddDto addDto = SeamingReportMapper.INSTANCE.postVo2Dto(postSeamingReportVo);

        Boolean addFlg = service.taSelectBatchSubmitCreate(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 生成缝制报工表
     *
     * @param postSeamingReportVo 生成缝制报工表vo
     * @return 新增结果
     */
    @PostMapping("/submitSpecifyAllocation")
    @Operation(summary = "提交新增指定分配")
    public RestResult<String> submitSpecifyAllocation(@RequestBody @Valid SeamingReportPostVo postSeamingReportVo) {

        // 1、新增处理
        SeamingReportAddDto addDto = SeamingReportMapper.INSTANCE.postVo2Dto(postSeamingReportVo);

        Boolean addFlg = service.submitSpecifyAllocation(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/queryReportUserRecordList")
    @Operation(summary = "查询报工用户记录列表")
    public RestResult<List<SeamingReportGetVo>> queryReportUserRecordList(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {

        //防止后面会查询全部的报工记录，这里先直接给登录人弄报工的

        return RestResult.success(service.queryReportRecordList(SeamingReportQueryVo.builder()
                .modelId(querySeamingReportVo.getModelId())
                .reportDateList(querySeamingReportVo.getReportDateList())
                .build()));
    }

    /**
     * 查询报工审核列表
     * @param querySeamingReportVo
     * @return
     */
    @PostMapping("/queryReportExamineList")
    @Operation(summary = "查询报工审核列表")
    public RestResult<List<SeamingReportGetVo>> queryReportExamineList(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {


        return RestResult.success(service.queryReportExamineList(querySeamingReportVo));
    }

    @PutMapping("/batchExamine")
    @Operation(summary = "报工批量审核")
    public RestResult<String> batchExamine(@RequestBody @Valid List<SeamingReportPutVo> putVoList) {

        // 1、更新处理
        List<SeamingReportModifyDto> modifyDtoList = SeamingReportMapper.INSTANCE.putVoList2Dto(putVoList);

        Boolean updateFlg = service.batchExamine(modifyDtoList,Boolean.FALSE);

        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PutMapping("/examine")
    @Operation(summary = "报工审核")
    public RestResult<String> batchExamine(@RequestBody @Valid SeamingReportPutVo putVo) {

        // 1、更新处理
        SeamingReportModifyDto modifyDto = SeamingReportMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.batchExamine(Collections.singletonList(modifyDto),Boolean.FALSE);
        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }



    @PutMapping("/taBatchExamine")
    @Operation(summary = "(同安)报工批量审核")
    public RestResult<String> taBatchExamine(@RequestBody @Valid List<SeamingReportPutVo> putVoList) {

        // 1、更新处理
        List<SeamingReportModifyDto> modifyDtoList = SeamingReportMapper.INSTANCE.putVoList2Dto(putVoList);

        Boolean updateFlg = service.batchExamine(modifyDtoList,Boolean.TRUE);

        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PutMapping("/taExamine")
    @Operation(summary = "(同安)报工审核")
    public RestResult<String> taExamine(@RequestBody @Valid SeamingReportPutVo putVo) {

        // 1、更新处理
        SeamingReportModifyDto modifyDto = SeamingReportMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.batchExamine(Collections.singletonList(modifyDto),Boolean.TRUE);
        return updateFlg ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    @PostMapping("/queryReportUserRecordCountList")
    @Operation(summary = "查询报工用户记录汇总列表")
    public RestResult<List<SeamingReportGetVo>> queryReportUserRecordCountList(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {

        //防止后面会查询全部的报工记录，这里先直接给登录人弄报工的

        return RestResult.success(service.queryReportRecordCountList(SeamingReportQueryVo.builder()
                .reportDateList(querySeamingReportVo.getReportDateList())
                .reportStatus(querySeamingReportVo.getReportStatus())
                .build()));
    }


    @PostMapping("/user-summary-hours-wages/batchSave")
    @Operation(summary = "样衣报工：协助 异常工时维护")
    public RestResult<String> userSummaryHoursWagesBatchSave(@RequestBody @Valid SeamingReportUserSummaryHoursWagesBatchPutVo batchPutVo) {

        Boolean saveOrUpdateFlg = seamingReportUserSummaryHoursWagesService.batchSaveOrUpdate(batchPutVo);

        return saveOrUpdateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/queryReportPersonName")
    @Operation(summary = "查询样衣报工人姓名")
    public RestResult<List<SeamingReportGetVo>> queryReportPersonName(@RequestBody @Valid SeamingReportQueryVo querySeamingReportVo) {


        List<SeamingReportGetVo> seamingReportGetVos = service.queryReportPersonName(querySeamingReportVo);

        return RestResult.success(seamingReportGetVos);
    }

    @PostMapping("/queryUserList")
    @Operation(summary = "查询样衣已经报工员工")
    public RestResult<List<JSONObject>> queryUserList(@RequestBody SeamingReportQueryVo querySeamingReportVo) {
        //1、信息转换处理
        //2、查询处理
        List<JSONObject> viewDtoList = service.queryUserList(querySeamingReportVo);
        return RestResult.success(viewDtoList);
    }


    @PostMapping("/taDeleteSeamingReport")
    @Operation(summary = "删除报工记录(同安)")
    public RestResult<String> taDeleteSeamingReport(@RequestBody SeamingReportQueryVo querySeamingReportVo) {
        return RestResult.success(service.taDeleteSeamingReport(querySeamingReportVo) ? "删除成功" : "删除失败");
    }
}
