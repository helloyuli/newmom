package com.cnatii.mom.product.controller;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.BiweeklyPlanStatus;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.biz.InstructFormCropSortBiz;
import com.cnatii.mom.product.mapper.InstructFormCropSortMapper;
import com.cnatii.mom.product.service.InstructFormCropSortService;
import com.cnatii.mom.product.vo.input.InstructFormCropSortPostVo;
import com.cnatii.mom.product.vo.input.InstructFormCropSortPutVo;
import com.cnatii.mom.product.vo.input.MergeVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiInstructFormSortBiweeklyExportVo;
import com.cnatii.mom.product.vo.output.ColorMeasureList;
import com.cnatii.mom.product.vo.output.InstructFormCropSortGetVo;
import com.cnatii.mom.product.vo.output.InstructFormCropSortTaskVo;
import com.cnatii.mom.product.vo.query.InstructFormCropSortQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-crop-sort")
@Tag(name = "工作指令单裁剪顺序信息表")
public class InstructFormCropSortController {

    private final InstructFormCropSortBiz biz;

    private final InstructFormCropSortService service;

    @Autowired(required = false)
    public InstructFormCropSortController(InstructFormCropSortBiz biz, InstructFormCropSortService service) {
        this.biz = biz;
        this.service = service;
    }


    @GetMapping("/queryColorMeasureByModelId/{id}")
    @Operation(summary = "根据款式id 查询颜色,尺码集合")
    public RestResult<ColorMeasureList> queryColorMeasureByModelId(@PathVariable String id) {
        log.info("InstructFormCropSortController#merge,请求参数信息为id:{}",id);
        ColorMeasureList colorMeasureList =service.queryColorMeasureByModelId(id);
        return RestResult.success(colorMeasureList);
    }




    /**
     * 合并顺序信息
     *
     * @return 删除结果
     */
    @PostMapping("/merge")
    @Operation(summary = "合并工作指令单裁剪顺序信息表")
    public RestResult<String> merge(@RequestBody @Valid List<InstructFormCropSortPostVo> instructFormCropSortPostVoList) {
        log.info("InstructFormCropSortController#merge,请求参数信息为id:{}", JsonUtils.toJsonString(instructFormCropSortPostVoList));

        // 1 转换
        List<InstructFormCropSortAddDto> indexList = InstructFormCropSortMapper.INSTANCE.postVo2DtoList(instructFormCropSortPostVoList);

        // 合并
        InstructFormCropSortPostVo instructFormCropSortPostVo = instructFormCropSortPostVoList.stream().findFirst().orElse(null);
        Boolean merge = Boolean.TRUE;
        if (instructFormCropSortPostVo != null){
            merge = service.merge(instructFormCropSortPostVo.getInstructFormId(), indexList);
        }

        return merge ? RestResult.success("合并成功") : RestResult.fail("合并失败");
    }


    /**
     * 任务合并工作指令单裁剪顺序信息表
     *
     * @return 删除结果
     */
    @PostMapping("/mergeTask")
    @Operation(summary = "任务合并工作指令单裁剪顺序信息表")
    public RestResult<String> mergeTask(@RequestBody @Valid MergeVo mergeVo) {
        log.info("InstructFormCropSortController#merge,请求参数信息为mergeVo:{}", JsonUtils.toJsonString(mergeVo));

        Boolean merge = service.mergeTask(mergeVo);

        return merge ? RestResult.success("合并成功") : RestResult.fail("合并失败");
    }


    /**
     * 拆分顺序信息
     *
     * @return 删除结果
     */
    @PostMapping("/split")
    @Operation(summary = "拆分工作指令单裁剪顺序信息表")
    public RestResult<String> split(@RequestBody @Valid List<InstructFormCropSortPostVo> instructFormCropSortPostVoList) {
        log.info("InstructFormCropSortController#split,请求参数信息为id:{}", JsonUtils.toJsonString(instructFormCropSortPostVoList));

        //1 转换
        List<InstructFormCropSortAddDto> indexList = InstructFormCropSortMapper.INSTANCE.postVo2DtoList(instructFormCropSortPostVoList);

        //2 拆分
        Boolean split = Boolean.TRUE;
        InstructFormCropSortPostVo instructFormCropSortPostVo = instructFormCropSortPostVoList.stream().findFirst().orElse(null);
        if (instructFormCropSortPostVo != null){
            split = service.split(instructFormCropSortPostVo.getInstructFormId(), indexList);
        }

        return split ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }


    /**
     * 编辑顺序号数量
     *
     * @return 编辑结果
     */
    @PostMapping("/editSortNum")
    @Operation(summary = "编辑顺序号-数量")
    @RepeatSubmit
    public RestResult<String> editSortNum(@RequestBody InstructFormCropSortPutVo instructFormCropSortPutVo ) {
        //1 转换
        InstructFormCropSortModifyDto sortModifyDto = InstructFormCropSortMapper.INSTANCE.putVo2Dto(instructFormCropSortPutVo);

        Boolean editSortNumFlg = service.editSortNum(sortModifyDto);

        return editSortNumFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 检查编辑排序编号
     *
     * @param instructFormCropSortPutVo 指示表格作物分类放伏
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/checkEditSortNum")
    @Operation(summary = "检查编辑顺序号数量")
    public RestResult<String> checkEditSortNum(@RequestBody InstructFormCropSortPutVo instructFormCropSortPutVo){
        InstructFormCropSortModifyDto sortModifyDto = InstructFormCropSortMapper.INSTANCE.putVo2Dto(instructFormCropSortPutVo);
        String returnStr = service.checkEditSortNum(sortModifyDto);
        return RestResult.success(returnStr);
    }


    /**
     * 根据条件查询工作指令单主键查询裁剪顺序信息表列表（不分页）
     *
     * @param queryInstructFormCropSortVo 根据条件查询工作指令单主键查询裁剪顺序信息表列表
     * @return 根据条件查询工作指令单主键查询裁剪顺序信息表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工作指令单主键查询裁剪顺序信息表列表")
    public RestResult<InstructFormCropSortTaskVo> queryList(@RequestBody @Valid InstructFormCropSortQueryVo queryInstructFormCropSortVo) {
        log.info("InstructFormCropSortController#queryList,请求参数信息为queryInstructFormCropSortVo:{}", JsonUtils.toJsonString(queryInstructFormCropSortVo));

        //1、信息转换处理
        InstructFormCropSortQueryDto queryInstructFormCropSortDto = InstructFormCropSortMapper.INSTANCE.queryVo2Dto(queryInstructFormCropSortVo);

        //2、查询处理
        InstructFormCropSortTaskVo viewDtoList = service.queryByInstructFormId(queryInstructFormCropSortDto);

        if (ObjectUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        return RestResult.success(viewDtoList);
    }


    @PostMapping("/querySerialNumberList")
    @Operation(summary = "根据条件查询顺序号列表")
    public RestResult<Object> querySerialNumberList(@RequestBody @Valid ObjectNode objectNode) {
        log.info("InstructFormCropSortController#querySerialNumberList,请求参数信息为objectNode:{}", JsonUtils.toJsonString(objectNode));

        return RestResult.success(service.querySerialNumberList(objectNode));
    }

    /**
     * 查询度量值列表
     *
     * @param objectNode 对象节点
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryMeasureList")
    @Operation(summary = "根据条件查询尺码列表")
    public RestResult<Object> queryMeasureList(@RequestBody ObjectNode objectNode){
        return RestResult.success(service.queryMeasureList(objectNode));
    }


    @PostMapping("/exportXls")
    @Operation(summary = "根据条件查询工作指令单主键查询裁剪顺序导出xls")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid InstructFormCropSortQueryVo queryInstructFormCropSortVo) {
        log.info("InstructFormCropSortController#queryList,请求参数信息为queryInstructFormCropSortVo:{}", JsonUtils.toJsonString(queryInstructFormCropSortVo));

        //1、信息转换处理
        InstructFormCropSortQueryDto queryInstructFormCropSortDto = InstructFormCropSortMapper.INSTANCE.queryVo2Dto(queryInstructFormCropSortVo);

        //2、校验租户

        //3、查询处理
        service.exportXls(response,queryInstructFormCropSortDto);

    }



    @PostMapping("/querySortList")
    @Operation(summary = "双周计划查询顺序号")
    public RestResult<List<InstructFormCropSortGetVo>> querySortList(@RequestBody @Valid InstructFormCropSortQueryVo queryInstructFormCropSortVo){
        //1、信息转换处理
        InstructFormCropSortQueryDto queryInstructFormCropSortDto = InstructFormCropSortMapper.INSTANCE.queryVo2Dto(queryInstructFormCropSortVo);

        List<InstructFormCropSortViewDto> viewDtoList = service.querySortList(queryInstructFormCropSortDto);

        if (ObjectUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructFormCropSortGetVo> formCropSortGetVos = InstructFormCropSortMapper.INSTANCE.viewDtoList2Vo(viewDtoList);

        formCropSortGetVos.forEach(f -> {

            if (f.getPlanStatus().equals(BiweeklyPlanStatus.ALREADY_PRODUCE.getCode())){
                f.setPlanStatusName(f.getLineAndTime());
            }else {
                f.setPlanStatusName(BiweeklyPlanStatus.getNameByCode(f.getPlanStatus()));
            }

        });

        return RestResult.success(formCropSortGetVos);
    }

    @PostMapping("/biweePlanExportXls")
    @Operation(summary = "双周计划导出顺序号")
    public void biweePlanExportXls(HttpServletResponse response, @RequestBody @Valid InstructFormCropSortQueryVo queryInstructFormCropSortVo) {
        log.info("InstructFormCropSortController#biweePlanExportXls,请求参数信息为queryInstructFormCropSortVo:{}", JsonUtils.toJsonString(queryInstructFormCropSortVo));

        if (StrUtil.isBlank(queryInstructFormCropSortVo.getInstructFormId())){
            throw new ServiceException("工作指令单未选择");
        }
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortMapper.INSTANCE.queryVo2Dto(queryInstructFormCropSortVo);


        //3、查询处理
        service.biweePlanExportXls(response,cropSortQueryDto);
    }


    @PostMapping("/biweePlanImportSort")
    @Operation(summary = "双周计划导入顺序号")
    public RestResult<List<EasyPoiInstructFormSortBiweeklyExportVo>> biweePlanImportSort(@RequestParam("file") MultipartFile file, @RequestParam("instructFormId") String instructFormId) {

        return service.biweePlanImportSort(file,instructFormId);
    }

    @PostMapping("/biweePlanToppingSort")
    @Operation(summary = "顺序号选择置顶顺序号")
    public RestResult<String> biweePlanToppingSort(@RequestBody List<String> idList) {
        Boolean topFlg = service.biweePlanToppingSort(idList);
        return topFlg ? RestResult.success("置顶成功") : RestResult.fail("置顶失败");

    }

    @PostMapping("/biweePlanDragSort")
    @Operation(summary = "顺序号拖拽排序")
    public RestResult<String> biweePlanDragSort(@RequestBody List<String> idList) {
        Boolean topFlg = service.biweePlanDragSort(idList);
        return topFlg ? RestResult.success("成功") : RestResult.fail("失败");

    }


    /**
     * 根据查询顺序号的条件查询对应款是的基础尺码数据
     * 然后进行一个退拽排序保存,后面双周计划顺序号,计划等报表查询的时候根据这个排序进行一个排序
     * @param queryInstructFormCropSortVo
     * @return
     */
    @PostMapping("/dataSizeQuery")
    @Operation(summary = "基础数据尺码查询")
    public RestResult<List<ObjectNode>> dataSizeQuery(@RequestBody @Valid InstructFormCropSortQueryVo queryInstructFormCropSortVo){
        //1、信息转换处理
        InstructFormCropSortQueryDto queryInstructFormCropSortDto = InstructFormCropSortMapper.INSTANCE.queryVo2Dto(queryInstructFormCropSortVo);

        return RestResult.success(service.dataSizeQuery(queryInstructFormCropSortDto));
    }

    @PostMapping("/modelColorQuery")
    @Operation(summary = "款式货号颜色查询")
    public RestResult<List<ObjectNode>> modelColorQuery(@RequestBody @Valid InstructFormCropSortQueryVo queryInstructFormCropSortVo){
        //1、信息转换处理
        InstructFormCropSortQueryDto queryInstructFormCropSortDto = InstructFormCropSortMapper.INSTANCE.queryVo2Dto(queryInstructFormCropSortVo);

        return RestResult.success(service.modelColorQuery(queryInstructFormCropSortDto));
    }

    /**
     * 根据查询顺序号的条件查询对应款是的基础尺码数据
     * 然后进行一个退拽排序保存,后面双周计划顺序号,计划等报表查询的时候根据这个排序进行一个排序
     * 这边单独维护一个字段，只用作计划相关的排序
     * @param param
     * @return
     */
    @PostMapping("/biweeSizePlanDragSort")
    @Operation(summary = "尺码拖拽排序")
    public RestResult<String> biweeSizePlanDragSort(@RequestBody String param) {
        Boolean topFlg = service.biweeSizePlanDragSort(param);
        return topFlg ? RestResult.success("成功") : RestResult.fail("失败");

    }

    @PostMapping("/biweeColorPlanDragSort")
    @Operation(summary = "双周计划颜色排序")
    public RestResult<String> biweeColorPlanDragSort(@RequestBody String param) {
        Boolean topFlg = service.biweeColorPlanDragSort(param);
        return topFlg ? RestResult.success("成功") : RestResult.fail("失败");

    }



    @PostMapping("/biweeQueryAppointSort")
    @Operation(summary = "查询-双周多选顺序号指定排序")
    public RestResult<List<InstructFormCropSortViewDto>> biweeQueryAppointSort(@RequestBody String param) {

        return RestResult.success(service.biweeQueryAppointSort(param));
    }


    @PostMapping("/biweeSaveAppointSort")
    @Operation(summary = "双周顺序号指定排序")
    public RestResult<String> biweeSaveAppointSort(@RequestBody String param) {
        Boolean topFlg = service.biweeSaveAppointSort(param);
        return topFlg ? RestResult.success("成功") : RestResult.fail("失败");
    }


    @PostMapping("/generateTrainPrint")
    @Operation(summary = "设置生成培训样菲票")
    public RestResult<String> generateTrainPrint(@RequestBody String param) {
        Boolean topFlg = service.generateTrainPrint(param);
        return topFlg ? RestResult.success("成功") : RestResult.fail("失败");
    }

    @PostMapping("queryTrainPrint")
    @Operation(summary = "查询培训样菲票数据")
    public RestResult<List<JSONObject>> queryTrainPrint(@RequestBody String param) {
        return RestResult.success(service.queryTrainPrint(param));

    }

    @PostMapping("/queryTabSort")
    @Operation(summary = "查询tab切换工作指令单序号排序")
    public RestResult<List<JSONObject>> queryTabSort(@RequestBody String param) {
        return RestResult.success(service.queryTabSort(param));
    }


    /**
     *  查询顺序号下拉
     *
     * @param queryVo 查询参数
     * @return {@link RestResult }<{@link List }<{@link ObjectNode }>>
     */
    @PostMapping("/optionsSortNum")
    @Operation(summary = "查询顺序号下拉")
    public RestResult<List<JSONObject>> optionsSortNum(@RequestBody @Valid InstructFormCropSortQueryVo queryVo){
        return RestResult.success(service.optionsSortNum(queryVo.getInstructFormId()));
    }


}
