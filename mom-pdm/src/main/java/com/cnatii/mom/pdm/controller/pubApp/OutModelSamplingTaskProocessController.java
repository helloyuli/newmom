package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskProocessMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskProocessQueryVo;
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
 * 款式打样任务流程配置表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-sampling-task-proocess")
@Tag(name = "款式打样任务流程配置表")
public class OutModelSamplingTaskProocessController {

    private final ModelSamplingTaskProocessService service;

    @Autowired(required = false)
    public OutModelSamplingTaskProocessController(ModelSamplingTaskProocessService service) {
        this.service = service;
    }

    @PutMapping("/queryComplete")
    @Operation(summary = "app确认完成查询提交的节点计划时间")
    public RestResult<ModelSamplingTaskProocessGetVo> queryComplete(@RequestBody @Valid ModelSamplingTaskProocessQueryVo queryVo) {
        // 1、更新处理
        return RestResult.success(service.queryComplete(queryVo));
    }

    @PutMapping("/complete")
    @Operation(summary = "app提交完成任务节点状态")
    public RestResult<String> complete(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.appComplete(putVo);
        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }

    /**
     * 根据任务查询流程配置节点
     */

    @PostMapping("/queryTaskProocessNode")
    @Operation(summary = "根据任务查询流程配置节点")
    public RestResult<Object> queryTaskProocessNode(@RequestBody @Valid ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {

        return RestResult.success(service.queryTaskProocessNode(queryModelSamplingTaskProocessVo));
    }

    /**
     * (同安)根据任务查询流程配置节点
     * @param queryModelSamplingTaskProocessVo
     * @return
     */
    @PostMapping("/taQueryTaskProocessNode")
    @Operation(summary = "(同安)根据任务查询流程配置节点")
    public RestResult<Object> taQueryTaskProocessNode(@RequestBody @Valid ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {

        return RestResult.success(service.taQueryTaskProocessNode(queryModelSamplingTaskProocessVo));
    }


    @PostMapping("/sewingStartProduce")
    @Operation(summary = "pc-开始生产")
    public RestResult<String > sewingStartProduce(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.sewingStartProduce(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/waitTaskPage")
    @Operation(summary = "(同安)我的任务代办")
    public RestResult<List<JSONObject>> waitTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        //模糊查询我的任务代办
        queriedVo2Dto.setLikeDefaultResponsibilityPersonId(LoginHelper.getUserId());
        return service.waitTaskPage(queriedVo2Dto);
    }

    @PutMapping("/taComplete")
    @Operation(summary = "(同安)更新款式打样任务流程配置表")
    public RestResult<String> taComplete(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.taComplete(putVo);
        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }
}
