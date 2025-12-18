package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskProocessMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskProocessQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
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
@RequestMapping("/model-sampling-task-proocess")
@Tag(name = "款式打样任务流程配置表")
public class ModelSamplingTaskProocessController {

    private final ModelSamplingTaskProocessService service;

    @Autowired(required = false)
    public ModelSamplingTaskProocessController(ModelSamplingTaskProocessService service) {
        this.service = service;
    }


    @PutMapping("/batchUpdate")
    @Operation(summary = "批量保存款式流程配置")
    public RestResult<String> batchUpdate(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {

        if (CollUtil.isEmpty(putVo.getTableData())) {
            throw new ServiceException("没有数据可编辑");
        }
        // 1、更新处理
        List<ModelSamplingTaskProocessModifyDto> modifyDtoList = ModelSamplingTaskProocessMapper.INSTANCE.putVoList2Dto(putVo.getTableData());
        Boolean updateFlg = service.batchUpdate(modifyDtoList);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PutMapping("/complete")
    @Operation(summary = "更新款式打样任务流程配置表")
    public RestResult<String> complete(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.complete(putVo);
        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    @PutMapping("/batchComplete")
    @Operation(summary = "批量更新款式打样任务流程配置表")
    public RestResult<String> batchComplete(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.batchComplete(putVo);
        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    /**
     *  添加问题描述
     *
     * @param putVo vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/addProcessProblemDescribe")
    @Operation(summary = "添加问题描述")
    public RestResult<String> addProblemDescribe(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.addProcessProblemDescribe(putVo);

        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    @PutMapping("/taComplete")
    @Operation(summary = "(同安)更新款式打样任务流程配置表")
    public RestResult<String> taComplete(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.taComplete(putVo);
        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    @PutMapping("/taBatchComplete")
    @Operation(summary = "(同安)批量更新款式打样任务流程配置表")
    public RestResult<String> taBatchComplete(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.taBatchComplete(putVo);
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
     */

    @PostMapping("/taQueryTaskProocessNode")
    @Operation(summary = "(同安)根据任务查询流程配置节点")
    public RestResult<Object> taQueryTaskProocessNode(@RequestBody @Valid ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {

        return RestResult.success(service.taQueryTaskProocessNode(queryModelSamplingTaskProocessVo));
    }


    /**
     * 更新款式打样任务流程配置表
     *
     * @param putModelSamplingTaskProocessVo 更新款式打样任务流程配置表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式打样任务流程配置表")
    public RestResult<String> update(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.batchUpdate(Collections.singletonList(modifyDto));

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PutMapping("/batchUpdateMakerPerson")
    @Operation(summary = "(同安)批量编辑打版人")
    public RestResult<String> batchUpdateMakerPerson(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.batchUpdateMakerPerson(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 查询款式打样任务流程配置表列表（不分页）
     *
     * @param queryModelSamplingTaskProocessVo 查询款式打样任务流程配置表vo
     * @return 款式打样任务流程配置表列表
     */
    @PostMapping("/queryProcessListByTaskId")
    @Operation(summary = "根据条件查询款式打样任务流程配置表列表")
    public RestResult<List<ModelSamplingTaskProocessGetVo>> queryList(@RequestBody @Valid ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {

        if (StrUtil.isBlank(queryModelSamplingTaskProocessVo.getSampleingTaskId())) {
            throw new ServiceException("列表任务主键为空");
        }

        //1、信息转换处理
        ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto = ModelSamplingTaskProocessMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskProocessVo);


        return RestResult.success(service.queryList(queryModelSamplingTaskProocessDto));
    }


    @PostMapping("/queryNodeExplainListByModelId")
    @Operation(summary = "根据条件查询款式打样任务流程配置表列表")
    public RestResult<List<ModelSamplingTaskProocessGetVo>> queryNodeExplainList(@RequestBody @Valid ModelSamplingTaskProocessQueryVo queryModelSamplingTaskProocessVo) {

        if (StrUtil.isBlank(queryModelSamplingTaskProocessVo.getModelId())) {
            throw new ServiceException("款式主键为空");
        }

        //1、信息转换处理
        ModelSamplingTaskProocessQueryDto queryModelSamplingTaskProocessDto = ModelSamplingTaskProocessMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskProocessVo);


        return RestResult.success(service.queryList(queryModelSamplingTaskProocessDto));
    }


    @PutMapping("/batchUpdatePersonId")
    @Operation(summary = "批量更新版师责任人")
    public RestResult<String> batchUpdatePersonId(@RequestBody @Valid ModelSamplingTaskProocessPutVo modelSamplingTaskProocessPutVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(modelSamplingTaskProocessPutVo);
        Boolean updateFlg = service.batchUpdatePersonId(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/patternMakerPage")
    @Operation(summary = "pc-打版任务(版师)")
    public RestResult<List<JSONObject>>
    patternMakerPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        return service.patternMakerPage(queriedVo2Dto);
    }

    @PostMapping("/exportPatternMakerPage")
    @Operation(summary = "pc-导出打版任务(版师)")
    public void exportPatternMakerPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo, HttpServletResponse response) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        service.exportPatternMakerPage(queriedVo2Dto, response);
    }


    @PostMapping("/updatePatternMakerPersonId")
    @Operation(summary = "pc-修改版师人员数据")
    public RestResult<String> updatePatternMakerPersonId(@RequestBody @Valid ModelSamplingTaskProocessPutVo modelSamplingTaskProocessPutVo) {
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(modelSamplingTaskProocessPutVo);
        return service.updatePatternMakerPersonId(modifyDto);
    }

    @PostMapping("/updateDevelopOrderPersonId")
    @Operation(summary = "pc-修改开发订单跟单人")
    public RestResult<String> updateDevelopOrderPersonId(@RequestBody @Valid ModelSamplingTaskProocessPutVo modelSamplingTaskProocessPutVo) {
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(modelSamplingTaskProocessPutVo);
        return service.updateDevelopOrderPersonId(modifyDto);
    }


    @PostMapping("/waitTaskPage")
    @Operation(summary = "pc-任务代办")
    public RestResult<List<JSONObject>> waitTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        return service.waitTaskPage(queriedVo2Dto);
    }
    @PostMapping("/taskExport")
    @Operation(summary = "(同安)我的任务代办导出")
    public void waitTaskExport(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo, HttpServletResponse response) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        service.waitTaskExport(queriedVo2Dto,response);
    }

    @PostMapping("/matingPage")
    @Operation(summary = "pc-配套管理")
    public RestResult<List<JSONObject>> matingPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        return service.matingPage(queriedVo2Dto);
    }

    @PostMapping("/updateMatingProgress")
    @Operation(summary = "更新配套物料库存进度(同安)")
    public RestResult<String> updateMatingProgress(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.updateMatingProgress(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/updateStartCropStatus")
    @Operation(summary = "修改裁剪流程状态(开始裁剪)")
    public RestResult<String> updateStartCropStatus(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.updateStartCropStatus(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     *  批量修改裁剪流程状态(开始裁剪)
     *
     * @param vo vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchUpdateStartCropStatus")
    @Operation(summary = "批量修改裁剪流程状态(开始裁剪)")
    public RestResult<String> batchUpdateStartCropStatus(@RequestBody @Valid ModelSamplingTaskProocessPutVo vo) {
        // 1.信息转换
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(vo);

        // 2.逻辑处理
        Boolean updateFlg = service.batchUpdateStartCropStatus(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/updateEndCropStatus")
    @Operation(summary = "修改裁剪流程状态(取消裁剪)")
    public RestResult<String> updateEndCropStatus(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.updateEndCropStatus(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/cropTaskPage")
    @Operation(summary = "pc-裁剪任务")
    public RestResult<List<JSONObject>> pcMySamplingTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        return service.cropTaskPage(queriedVo2Dto);
    }

    @PostMapping("/completeCropStatus")
    @Operation(summary = "全部完成裁剪")
    public RestResult<String> completeCropStatus(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.completeCropStatus(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/partCompleteCropStatus")
    @Operation(summary = "部分完成裁剪")
    public RestResult<String> partCompleteCropStatus(@RequestBody @Valid ModelSamplingTaskProocessPutVo putProocessVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putProocessVo);
        Boolean updateFlg = service.partCompleteCropStatus(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


//
//    @PostMapping("/pcMySamplingTaskPage")
//    @Operation(summary = "pc-印绣花任务")
//    public RestResult<List<JSONObject>> pcMySamplingTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
//        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
//
//        return service.pcMySamplingTaskPage(queriedVo2Dto);
//    }


    @PostMapping("/kittingPage")
    @Operation(summary = "pc-齐套管理")
    public RestResult<List<JSONObject>> kittingPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        return service.kittingPage(queriedVo2Dto);
    }


    @PostMapping("/kittingCompleteConfirm")
    @Operation(summary = "pc-齐套确认")
    public RestResult<String> kittingCompleteConfirm(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.kittingCompleteConfirm(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     *  pc-齐套撤回
     *
     * @param putModelSamplingTaskProocessVo vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/kittingCompleteWithdraw")
    @Operation(summary = "pc-齐套撤回")
    public RestResult<String> kittingCompleteWithdraw(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.kittingCompleteWithdraw(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/kittingCompleteBatchConfirm")
    @Operation(summary = "pc-齐套批量确认")
    public RestResult<String> kittingCompleteBatchConfirm(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.kittingCompleteBatchConfirm(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/sewingPage")
    @Operation(summary = "pc-缝制任务")
    public RestResult<List<JSONObject>> sewingPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        return service.sewingPage(queriedVo2Dto);
    }

    @PostMapping("/sewingConfirm")
    @Operation(summary = "pc-开始生产|完成生产")
    public RestResult<String> sewingConfirm(@RequestBody @Valid ModelSamplingTaskProocessPutVo putModelSamplingTaskProocessVo) {
        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putModelSamplingTaskProocessVo);
        Boolean updateFlg = service.sewingConfirm(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PutMapping("/updateMemo")
    @Operation(summary = "编辑流程备注")
    public RestResult<String> updateMemo(@RequestBody @Valid ModelSamplingTaskProocessPutVo putVo) {

        // 1、更新处理
        ModelSamplingTaskProocessModifyDto modifyDto = ModelSamplingTaskProocessMapper.INSTANCE.putVo2Dto(putVo);
        Boolean updateFlg = service.updateMemo(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 长汀
     * @param putVo
     * @return
     */
    @PostMapping("/rollbackFrontProcess")
    @Operation(summary = "pc-撤销任务计进入上一个节点")
    public RestResult<String> rollbackFrontProcess(@RequestBody ModelSamplingTaskProocessPutVo putVo) {

        return service.rollbackFrontProcess(putVo) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/taRollbackFrontProcess")
    @Operation(summary = "(同安)pc-撤销任务计进入上一个节点")
    public RestResult<String> taRollbackFrontProcess(@RequestBody ModelSamplingTaskProocessPutVo putVo) {

        return service.taRollbackFrontProcess(putVo) ? RestResult.success("撤回成功") : RestResult.fail("撤回失败");
    }
}
