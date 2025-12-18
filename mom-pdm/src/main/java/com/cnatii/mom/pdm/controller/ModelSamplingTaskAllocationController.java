package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskAllocationBiz;
import com.cnatii.mom.pdm.service.ModelSamplingTaskAllocationService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationNewVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskAllocationQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 款式打样任务缝制分配 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-allocation")
@Tag(name = "款式打样任务缝制分配")
public class ModelSamplingTaskAllocationController {

    private final ModelSamplingTaskAllocationBiz biz;
    private final ModelSamplingTaskAllocationService service;

    @Autowired(required = false)
    public ModelSamplingTaskAllocationController(ModelSamplingTaskAllocationBiz biz, ModelSamplingTaskAllocationService service) {
        this.biz = biz;
        this.service = service;
    }


    @PostMapping("/batchSave")
    @Operation(summary = "提交打样任务缝制分配")
    public RestResult<String> batchSave(@RequestBody @Valid List<ModelSamplingTaskAllocationPostVo> postVoList) {

        Boolean addFlg = service.batchSave(postVoList);

        return addFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @PostMapping("/save")
    @Operation(summary = "行-新增或者编辑班组")
    public RestResult<String> batchSave(@RequestBody @Valid ModelSamplingTaskAllocationPostVo postVo) {

        Boolean addFlg = service.batchSave(Collections.singletonList(postVo));

        return addFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @DeleteMapping("/delete/{id}")
    @Operation(summary = "行-删除")
    public RestResult<String> delete(@PathVariable String id) {
        Boolean deleteFlg = biz.delete(id);
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");

    }


    /**
     * 根据打样任务id查询款式打样任务缝制分配
     * @param queryVo
     * @return
     */
    @PostMapping("/queryTaskAllocation")
    @Operation(summary = "根据打样任务id查询款式打样任务缝制分配")
    public RestResult<List<ModelSamplingTaskAllocationGetVo>> queryTaskAllocation(@RequestBody ModelSamplingTaskAllocationQueryVo queryVo) {

        return RestResult.success(service.queryTaskAllocation(queryVo));
    }


    @PostMapping("/taskAllocationPage")
    @Operation(summary = "任务分配分页列表")
    public RestResult<List<ModelSamplingTaskAllocationNewVo>> taskAllocationPage(@RequestBody @Valid ModelSamplingTaskAllocationQueryVo queryModelSamplingTaskAllocationVo) {


        return service.taskAllocationPage(queryModelSamplingTaskAllocationVo);
    }


    @PostMapping("/afreshAllocation")
    @Operation(summary = "重新分配班组")
    public RestResult<String> afreshAllocation(@RequestBody @Valid ModelSamplingTaskAllocationPutVo putVo) {

        Boolean updateFlg = service.afreshAllocation(putVo);

        return updateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/approveAllocationWorkTeam")
    @Operation(summary = "重新分配查询-可分配班组")
    public RestResult<List<WorkTeamGetVo>> approveAllocationWorkTeam(@RequestBody @Valid ModelSamplingTaskAllocationQueryVo queryVo) {

        return service.approveAllocationWorkTeam(queryVo);
    }


    @PostMapping("/taAllocationperson")
    @Operation(summary = "缝制分配员工(同安))")
    public RestResult<String> sewingAllocationPerson(@RequestBody @Valid ModelSamplingTaskAllocationPutVo putVo) {
        Boolean updateFlg = service.sewingAllocationPerson(putVo);
        return updateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @PostMapping("/taCropAllocationTeam")
    @Operation(summary = "裁剪分配班组(同安))")
    public RestResult<String> taCropAllocationTeam(@RequestBody @Valid ModelSamplingTaskAllocationPutVo putVo) {

        Boolean updateFlg = service.taCropAllocationTeam(putVo);

        return updateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


//    @PostMapping("/taskAllocationUserListByTaskId")
//    @Operation(summary = "根据任务id查询缝制分配员工用户信息")
//    public RestResult<List<JSONObject>> taskAllocationUserListByTaskId(@RequestBody @Valid ModelSamplingTaskAllocationQueryVo queryVo) {
//
//
//        return RestResult.success(service.taskAllocationUserListByTaskId(ModelSamplingTaskAllocationQueryVo.builder().build()));
//    }

}
