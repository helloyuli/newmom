package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityMeasureDetailBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasureDetail;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMeasureDetailMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskQualityMeasureDetailService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasureDetailPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasureDetailPutVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureDetailGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureDetailQueryVo;

import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸详情表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-quality-measure-detail")
@Tag(name = "任务质检款式尺寸详情表")
public class ModelSamplingTaskQualityMeasureDetailController {

    private final ModelSamplingTaskQualityMeasureDetailBiz biz;
    private final ModelSamplingTaskQualityMeasureDetailService service;

    @Autowired(required = false)
    public ModelSamplingTaskQualityMeasureDetailController(ModelSamplingTaskQualityMeasureDetailBiz biz, ModelSamplingTaskQualityMeasureDetailService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 提交保存尺寸详情数据
     *
     * @param putVo 生成任务质检款式尺寸详情表vo
     * @return 提交保存尺寸详情数据返回结果
     */
    @PostMapping("/submitSave")
    @Operation(summary = "提交保存尺寸详情数据")
    @RepeatSubmit
    public RestResult<String> submitSave(@RequestBody ModelSamplingTaskQualityMeasurePutVo putVo) {

        // 1、新增处理
        Boolean saveFlg = service.submitSave(putVo);

        return saveFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    /**
     * 根据任务、尺码查询尺寸详情数据
     *
     * @param queryVo 查询vo
     * @return 根据任务、尺码查询尺寸详情数据
     */
    @PostMapping("/queryMeasureDetailList")
    @Operation(summary = "根据任务、尺码查询尺寸详情数据")
    public RestResult<List<ModelSamplingTaskQualityMeasureDetailGetVo>> queryMeasureDetailList(@RequestBody @Valid ModelSamplingTaskQualityMeasureDetailQueryVo queryVo) {

        //1、信息转换处理
        ModelSamplingTaskQualityMeasureDetailQueryDto queryDto = ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        List<ModelSamplingTaskQualityMeasureDetailViewDto> viewDtoList = service.queryMeasureDetailList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskQualityMeasureDetailGetVo> getVoList = ModelSamplingTaskQualityMeasureDetailMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }





    @PostMapping("/queryTabMeasureDetail")
    @Operation(summary = "查询tab页尺码详情数据")
    public RestResult<ModelSamplingTaskQualityMeasureGetVo> queryTabMeasureDetail(@RequestBody @Valid ModelSamplingTaskQualityMeasureQueryVo queryVo) {
        //1、信息转换处理
        ModelSamplingTaskQualityMeasureQueryDto queryDto = ModelSamplingTaskQualityMeasureMapper.INSTANCE.queryVo2Dto(queryVo);
        //2、查询处理
        return  RestResult.success(service.queryTabMeasureDetail(queryDto));
    }

    /**
     * 提交保存尺寸详情数据
     *
     * @param putVo 生成任务质检款式尺寸详情表vo
     * @return 提交保存尺寸详情数据返回结果
     */
    @PostMapping("/submitNewSave")
    @Operation(summary = "提交保存尺寸详情数据")
    @RepeatSubmit
    public RestResult<String> submitNewSave(@RequestBody ModelSamplingTaskQualityMeasurePutVo putVo) {

        // 1、新增处理
        Boolean saveFlg = service.submitNewSave(putVo);

        return saveFlg ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }

}
