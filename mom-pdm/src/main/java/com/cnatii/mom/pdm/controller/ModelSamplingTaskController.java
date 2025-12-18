package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.NodeOperationRecordBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskChaseOrderPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskProocessPutVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskPutVo;
import com.cnatii.mom.pdm.vo.output.Column;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskRepeatSyncTaskVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
@RequestMapping("/model-sampling-task")
@Tag(name = "款式打样任务表")
public class ModelSamplingTaskController {

    private final ModelSamplingTaskBiz biz;
    private final ModelSamplingTaskService service;
    private final ModelSamplingTaskProocessService modelSamplingTaskProocessService;


    @Autowired(required = false)
    public ModelSamplingTaskController(ModelSamplingTaskBiz biz, ModelSamplingTaskService service, ModelSamplingTaskProocessService modelSamplingTaskProocessService) {
        this.biz = biz;
        this.service = service;
        this.modelSamplingTaskProocessService = modelSamplingTaskProocessService;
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

    /**
     * 分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/taDevelopOrderPage")
    @Operation(summary = "根据条件分页查询款式打样任务表列表")
    public RestResult<List<ModelSamplingTaskGetVo>> taDevelopOrderPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        return service.taDevelopOrderPage(queryModelSamplingTaskVo);
    }


    /**
     * 批量更新打样任务标志字段
     *
     * @param putVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     */
    @PostMapping("/taBatchUpdateSign")
    @Operation(summary = "批量更新打样任务标志字段")
    public RestResult<String> taDevelopOrderPage(@RequestBody @Valid ModelSamplingTaskPutVo putVo) {
        // 1.信息转换处理
        ModelSamplingTaskModifyDto modifyDto = ModelSamplingTaskMapper.INSTANCE.putVo2Dto(putVo);

        // 2.修改处理
        Boolean updateFlg = service.taBatchUpdateSign(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");

    }

    /**
     * 分页查询款式打样任务表列表
     *
     * @param taskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/taTaskPage")
    @Operation(summary = "根据条件分页查询款式打样任务表列表")
    public RestResult<List<ModelSamplingTaskGetVo>> taTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo taskVo) {
        //1、信息转换处理
        ModelSamplingTaskQueryDto queryTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(taskVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskViewDto> pageInfo = service.taTaskPage(queryTaskDto);

        List<ModelSamplingTaskGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            getVoList = ModelSamplingTaskMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式打样任务表ID查询款式打样任务表详情")
    public RestResult<ModelSamplingTaskGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelSamplingTaskGetVo viewModelSamplingTaskDto = service.queryById(id);
        return RestResult.success(viewModelSamplingTaskDto);
    }

    @PutMapping("/complete")
    @Operation(summary = "点击完成-更新款式打样任务")
    public RestResult<String> complete(@RequestBody @Valid ModelSamplingTaskPutVo putVo) {
        // 1、更新处理
        Boolean updateFlg = service.complete(putVo);
        return updateFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    @PostMapping("/modelKittingTaskPage")
    @Operation(summary = "查询款式任务齐套列表")
    public RestResult<List<ModelSamplingTaskGetVo>> modelKittingTaskPage(@RequestBody ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        return service.queryModelSamplingTaskPage(queryModelSamplingTaskVo);
    }

    @PostMapping("/fabricConfirm")
    @Operation(summary = "面/辅料齐套")
    public RestResult<String> fabricConfirm(@RequestBody ModelSamplingTaskPutVo putVo) {

        return service.fabricConfirm(putVo) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    @PostMapping("/kittingConfirm")
    @Operation(summary = "齐套确认")
    public RestResult<String> kittingConfirm(@RequestBody ModelSamplingTaskPutVo putVo) {

        if (StrUtil.isBlank(putVo.getModelId())) {
            throw new ServiceException("款式id未传");
        }
        ModelSamplingTask modelSamplingTask = biz.queryByModel(ModelSamplingTaskQueryDto.builder().modelId(putVo.getModelId()).build());
        if (ObjectUtil.isEmpty(modelSamplingTask)) {
            throw new ServiceException("当前款找不到对应任务");
        }

        ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskModifyDto
                .builder()
                .id(modelSamplingTask.getId())
                .kittingStatus(Boolean.TRUE)
                .kittingTime(LocalDateTime.now()).updateTime(LocalDateTime.now())
                .updater(LoginHelper.getUserId())
                .updateName(LoginHelper.getNickname())
                .build();
        Boolean updateFlg = biz.update(taskModifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 打样任务新增追单
     *
     * @param putVo 打样任务新增追单vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/09/26 13:51:36
     */
    @PostMapping("/chaseOrderAdd")
    @Operation(summary = "追单保存")
    public RestResult<String> chaseOrderAdd(@RequestBody ModelSamplingTaskChaseOrderPostVo putVo) {
        Boolean addFlg = service.chaseOrderAdd(putVo);
        return addFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 同安-打样任务新增追单
     *
     * @param putVo 同安-打样任务新增追单vo
     */
    @PostMapping("/developOrderAdd")
    @Operation(summary = "同安-新增开发订单")
    public RestResult<String> developOrderAdd(@RequestBody ModelSamplingTaskChaseOrderPostVo putVo) {
        Boolean addFlg = service.developOrderAdd(putVo);
        return addFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 同安-复版订单新增
     *
     * @param putVo 同安-复版订单新增
     */
    @PostMapping("/taRepeatOrderAdd")
    @Operation(summary = "同安-复版订单新增")
    public RestResult<String> taRepeatOrderAdd(@RequestBody ModelSamplingTaskChaseOrderPostVo putVo) {
        Boolean addFlg = service.taRepeatOrderAdd(putVo);
        return addFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    @GetMapping("/queryPdmStageList")
    @Operation(summary = "查询款式阶段")
    public RestResult<JSONArray> queryPdmStageList() {

        return RestResult.success(service.queryPdmStageList());
    }

    /**
     * 分页查询款式进度跟综表
     *
     * @param queryModelSamplingTaskVo 分页查询款式进度跟综表vo
     * @return 分页查询款式进度跟综表
     */
    @PostMapping("/queryProgressTracking")
    @Operation(summary = "进度跟综表")
    public RestResult<List<ModelSamplingTaskGetVo>> queryProgressTracking(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        return service.queryProgressTracking(queryModelSamplingTaskVo);

    }


    /**
     * 更新进度跟踪
     *
     * @param modelSamplingTaskGetVo 模型采样任务获取vo
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskGetVo }>>
     * @author lifuhao
     * @date 2025/05/10 09:56:37
     */
    @PostMapping("/updateProgressTracking")
    @Operation(summary = "修改进度跟综表固定日期")
    public RestResult<String> updateProgressTracking(@RequestBody @Valid ModelSamplingTaskGetVo modelSamplingTaskGetVo) {
        return service.updateProgressTracking(modelSamplingTaskGetVo) ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    /**
     * 导出进度跟踪表
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportProgressTracking")
    @Operation(summary = "导出进度跟踪表")
    public void exportProgressTracking(@RequestBody ModelSamplingTaskQueryVo queryVo, HttpServletResponse response) {
        service.exportProgressTracking(queryVo, response);
    }


    /**
     * pc我的代办任务页面
     *
     * @param queryModelSamplingTaskVo pc我的代办任务页面
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskProocessGetVo }>>
     * @author lifuhao
     * @date 2024/12/03 20:34:16
     */
    @PostMapping("/pcMySamplingTaskPage")
    @Operation(summary = "pc-我的代办任务页面")
    public RestResult<List<ModelSamplingTaskProocessGetVo>> pcMySamplingTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        return service.pcMySamplingTaskPage(queriedVo2Dto);
    }

    @PostMapping("/pcCompleteMySamplingTaskPage")
    @Operation(summary = "pc-我的已完成任务页面")
    public RestResult<List<ModelSamplingTaskProocessGetVo>> pcCompleteMySamplingTaskPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queriedVo2Dto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        return service.pcCompleteMySamplingTaskPage(queriedVo2Dto);

    }

    /**
     * 暂停
     */
    @PostMapping("/pause")
    @Operation(summary = "暂停")
    public RestResult<String> pause(@RequestBody @Valid ModelSamplingTaskPutVo putVo) {

        // 1、更新处理
        ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.pause(taskModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 中止
     */
    @PostMapping("/discontinue")
    @Operation(summary = "中止")
    public RestResult<String> discontinue(@RequestBody @Valid ModelSamplingTaskPutVo putVo) {
        // 1、更新处理
        ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.discontinue(taskModifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 取消暂定或者中止
     */
    @PostMapping("/cancelPauseAndDiscontinue")
    @Operation(summary = "取消暂定或者中止")
    public RestResult<String> cancelPauseAndDiscontinue(@RequestBody @Valid ModelSamplingTaskPutVo putVo) {
        // 1、更新处理
        ModelSamplingTaskModifyDto taskModifyDto = ModelSamplingTaskMapper.INSTANCE.putVo2Dto(putVo);
        Boolean updateFlg = service.cancelPauseAndDiscontinue(taskModifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 查询款式任务阶段数据
     */
    @PostMapping("/queryModelTaskStage")
    @Operation(summary = "查询款式任务阶段数据")
    public RestResult<List<JSONObject>> queryModelTaskStage(@RequestBody @Valid ModelSamplingTaskQueryVo queryVo) {

        return RestResult.success(service.queryModelTaskStage(queryVo));
    }

    /**
     * 新页面分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/sewingReportPage")
    @Operation(summary = "新页面分页查询款式打样任务表列表")
    public RestResult<List<JSONObject>> sewingReportPage(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo) {
        ModelSamplingTaskQueryDto queryModelSamplingTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
        return service.sewingReportPage(queryModelSamplingTaskDto);
    }

    /**
     * 新页面分页查询款式打样任务表列表
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @return 款式打样任务表列表
     */
    @PostMapping("/sewingReport/export")
    @Operation(summary = "样衣报工报表导出")
    public void sewingQueryReportExport(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo, HttpServletResponse response) {
        ModelSamplingTaskQueryDto queryModelSamplingTaskDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);
         service.sewingReportExport(queryModelSamplingTaskDto,response);
    }


    /**
     * 同安-导出开发订单对应领料单
     *
     * @param queryModelSamplingTaskVo 查询款式打样任务表vo
     * @param response 回答
     */
    @PostMapping("/taExportPicking")
    @Operation(summary = "同安-导出开发订单对应领料单")
    public void taExportPicking(@RequestBody @Valid ModelSamplingTaskQueryVo queryModelSamplingTaskVo, HttpServletResponse response) {
        // 1.信息转换
        ModelSamplingTaskQueryDto taskQueryDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskVo);

        service.taExportPicking(taskQueryDto, response);
    }


    /**
     * 同安-获取复版任务
     * @param queryVo
     */
    @PostMapping("/taSyncRepeatTask")
    @Operation(summary = "同安-同步获取复版数据")
    public RestResult<String> taSyncRepeatTask(@RequestBody @Valid ModelSamplingTaskRepeatSyncTaskVo queryVo) {
        // 1.信息转换
        return RestResult.success(service.taSyncRepeatTask(queryVo));
    }



    @PostMapping("/batchUpdateDeliveryTime")
    @Operation(summary = "批量开发订单订单交期")
    public RestResult<String> batchUpdateDeliveryTime(@RequestBody ModelSamplingTaskPutVo putVo) {
        return service.batchUpdateDeliveryTime(putVo) ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }

    /**
     *  查询款式打样任务阶段阶段下拉框
     *
     * @param queryVo 查询参数
     * @return {@link RestResult }<{@link List }<{@link Column }>>
     */
    @PostMapping("/queryOptionStage")
    @Operation(summary = "查询款式印绣花表阶段阶段下拉框")
    public RestResult<List<Column>> queryOptionStage(@RequestBody @Valid ModelSamplingTaskQueryVo queryVo) {
        // 1、信息转换处理
        ModelSamplingTaskQueryDto queryModelPrintEmbroideryDto = ModelSamplingTaskMapper.INSTANCE.queryVo2Dto(queryVo);

        List<Column> columnList = service.queryOptionStage(queryModelPrintEmbroideryDto);

        if (CollUtil.isEmpty(columnList)) {
            return RestResult.success(null);
        }

        return RestResult.success(columnList);
    }
}
