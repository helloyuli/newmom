package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityMeasureBiz;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskQualityMeasureService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.ModelDetailBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetNewVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.output.ModelStuffingInfoGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-quality-measure")
@Tag(name = "任务质检款式尺寸尺码表")
public class ModelSamplingTaskQualityMeasureController {

    private final ModelSamplingTaskQualityMeasureBiz biz;
    private final ModelSamplingTaskQualityMeasureService service;

    @Autowired(required = false)
    public ModelSamplingTaskQualityMeasureController(ModelSamplingTaskQualityMeasureBiz biz, ModelSamplingTaskQualityMeasureService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成任务质检款式尺寸尺码表
     *
     * @param postModelSamplingTaskQualityMeasureVo 生成任务质检款式尺寸尺码表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增任务质检款式尺寸尺码表")
    public RestResult<String> add(@RequestBody @Valid ModelSamplingTaskQualityMeasurePostVo postModelSamplingTaskQualityMeasureVo) {

        // 1、新增处理
        ModelSamplingTaskQualityMeasureAddDto addDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.postVo2Dto(postModelSamplingTaskQualityMeasureVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 查询任务质检款式尺寸尺码表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityMeasureVo 查询任务质检款式尺寸尺码表vo
     * @return 任务质检款式尺寸尺码表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询任务质检款式尺寸尺码表列表")
    public RestResult<List<ModelSamplingTaskQualityMeasureGetVo>> queryList(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {

        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);

        //2、查询处理
        List<ModelSamplingTaskQualityMeasureViewDto> viewDtoList = service.queryList(queryModelSamplingTaskQualityMeasureDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskQualityMeasureGetVo> getVoList = ModelSamplingTaskQualityMeasureMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }



    @PostMapping("/measureTab")
    @Operation(summary = "查询质检报工尺码tab页签")
    public RestResult<List<ModelSamplingTaskQualityMeasureGetVo>> measureTab(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {

        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);

        //2、查询处理
        List<ModelSamplingTaskQualityMeasureViewDto> viewDtoList = service.measureTab(queryModelSamplingTaskQualityMeasureDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskQualityMeasureGetVo> getVoList = ModelSamplingTaskQualityMeasureMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/queryPage")
    @Operation(summary = "根据条件查询任务质检款式尺寸尺码表列表")
    public RestResult<List<ModelSamplingTaskQualityMeasureGetNewVo>> queryPage(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);
        //2、查询处理
        return service.queryPage(queryModelSamplingTaskQualityMeasureDto);
    }


    @PostMapping("/updateMemo")
    @Operation(summary = "更新备注")
    public RestResult<String> updateMemo(@RequestBody ModelSamplingTaskQualityMeasurePutVo modelSamplingTaskQualityMeasurePutVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureModifyDto modifyDto = ModelSamplingTaskQualityMeasureModifyDto.builder()
                .id(modelSamplingTaskQualityMeasurePutVo.getId())
                .memo(modelSamplingTaskQualityMeasurePutVo.getMemo()).build();
        //2、查询处理
        return RestResult.success(biz.update(modifyDto) ? "更新成功" : "更新失败");
    }


    @PostMapping("/queryDetailBarcodePrintList")
    @Operation(summary = "查询样衣码打印数据")
    public RestResult<List<ModelDetailBarcodeGetVo>> queryDetailBarcodePrintList(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);
        //2、查询处理
        return RestResult.success(service.queryDetailBarcodePrintList(queryVo2Dto));
    }

    @PostMapping("/queryStuffingInfoPrintList")
    @Operation(summary = "查询填充信息打印数据")
    public RestResult<List<ModelStuffingInfoGetVo>> queryStuffingInfoPrintList(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);
        //2、查询处理
        return RestResult.success(service.queryStuffingInfoPrintList(queryVo2Dto));
    }

    @PostMapping("/updatePrintStatus")
    @Operation(summary = "更新品检报工样衣状态")
    public RestResult<String> updatePrintStatus(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);
        //2、查询处理
        return RestResult.success(service.updatePrintStatus(queryVo2Dto) ? "更新成功":"更新失败");
    }


    @PostMapping("/querySizeGroupList")
    @Operation(summary = "查询样衣码规格打印数据(单选)")
    public RestResult<ModelSamplingTaskQualityMeasureGetVo> querySizeGroupList(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);
        //2、查询处理
        return RestResult.success(service.querySizeGroupList(queryVo2Dto));
    }


    @PostMapping("/queryQualityMeasureRecord")
    @Operation(summary = "查询质检样衣报工记录")
    public RestResult<JSONObject> queryQualityMeasureRecord(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryVo) {
        // 1、新增处理
        JSONObject recordObject = service.queryQualityMeasureRecord(queryVo);
        return RestResult.success(recordObject);
    }

    @PostMapping("/querySizeGroupListBatch")
    @Operation(summary = "批量查询样衣码规格打印数据")
    public RestResult<List<ModelSamplingTaskQualityMeasureGetVo>> querySizeGroupListBatch(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryModelSamplingTaskQualityMeasureVo) {
        // 信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskQualityMeasureVo);
        // 查询处理
        return RestResult.success(service.querySizeGroupListBatch(queryVo2Dto));
    }
}
