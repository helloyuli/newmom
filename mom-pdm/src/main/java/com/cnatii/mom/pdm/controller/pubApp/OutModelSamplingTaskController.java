package com.cnatii.mom.pdm.controller.pubApp;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.service.ModelSamplingTaskService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQueryVo;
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
 * 款式打样任务表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-sampling-task")
@Tag(name = "款式打样任务表")
public class OutModelSamplingTaskController {

    private final ModelSamplingTaskService service;

    @Autowired(required = false)
    public OutModelSamplingTaskController(ModelSamplingTaskService service) {
        this.service = service;
    }




    /**
     * 分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式打样任务表列表")
    public RestResult<List<ModelSamplingTaskGetVo>> queryPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        return service.queryModelSamplingTaskPage(queryModelSamplingTaskVo);
    }

    @PostMapping("/pageAllCount")
    @Operation(summary = "查询分页统计")
    public RestResult<Object> pageAllCount(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        return service.pageAllCount(queryModelSamplingTaskVo);
    }


    /**
     * 分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/taNotCompletePage")
    @Operation(summary = "查询不是完成的开发订单任务")
    public RestResult<List<ModelSamplingTaskGetVo>> taNotCompletePage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        return service.taNotCompletePage(queryModelSamplingTaskVo);
    }


    /**
     * 分页查询我的代办任务列表款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/mySamplingTaskPage")
    @Operation(summary = "我的代办-任务列表")
    public RestResult<List<ModelSamplingTaskGetVo>> mySamplingTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        return service.mySamplingTaskPage(queryModelSamplingTaskVo);
    }

    @PostMapping("/mySamplingTaskPageCount")
    @Operation(summary = "查询我的代办统计数量")
    public RestResult<Object> mySamplingTaskPageCount(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {

        return service.mySamplingTaskPageCount(queryModelSamplingTaskVo);
    }

    @PostMapping("/revokeTaskNode")
    @Operation(summary = "撤销对应任务的节点")
    public RestResult<String> revokeTaskNode(@RequestBody @Valid ModelSamplingTaskPutVo modelSamplingTaskPutVo) {

        return service.revokeTaskNode(modelSamplingTaskPutVo);
    }

    @GetMapping("/queryPdmStageList")
    @Operation(summary = "查询款式阶段")
    public RestResult<JSONArray> queryPdmStageList() {

        return RestResult.success(service.queryPdmStageList());
    }
}
