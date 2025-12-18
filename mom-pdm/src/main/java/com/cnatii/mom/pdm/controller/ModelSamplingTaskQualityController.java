package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQuality;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskMapper;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskQualityService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityQueryVo;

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
 * 打样管理样衣质检返工表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-quality")
@Tag(name = "打样管理样衣质检返工表")
public class ModelSamplingTaskQualityController {

    private final ModelSamplingTaskQualityBiz biz;
    private final ModelSamplingTaskQualityService service;

    @Autowired(required = false)
    public ModelSamplingTaskQualityController(ModelSamplingTaskQualityBiz biz, ModelSamplingTaskQualityService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成打样管理样衣质检返工表
     *
     * @param postVo 生成打样管理样衣质检返工表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增打样管理样衣质检返工表")
    public RestResult<String> add(@RequestBody @Valid ModelSamplingTaskQualityPostVo postVo) {


        boolean allSuccess = service.saveTaskQuality(postVo);
        return allSuccess ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    @PostMapping("/queryQualityRecord")
    @Operation(summary = "查询质检返工记录")
    public RestResult<JSONObject>   queryQualityRecord(@RequestBody @Valid ModelSamplingTaskQualityQueryVo queryVo) {
        // 1、新增处理
        JSONObject recordObject = service.queryQualityRecord(queryVo);
        return RestResult.success(recordObject);
    }


    /**
     *  查询质检返工疵点记录
     *
     * @param queryVo 查询参数
     * @return {@link RestResult }<{@link List }<{@link ModelSamplingTaskQualityGetVo }>>
     */
    @PostMapping("/queryQualityDefect")
    @Operation(summary = "查询质检返工疵点记录")
    public RestResult<List<ModelSamplingTaskQualityGetVo>> queryQualityDefect(@RequestBody @Valid ModelSamplingTaskQualityQueryVo queryVo) {
        // 1、数据转换
        ModelSamplingTaskQualityQueryDto queryDto = ModelSamplingTaskQualityMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskQualityViewDto> pageInfo = service.queryQualityDefect(queryDto);

        List<ModelSamplingTaskQualityGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && CollUtil.isNotEmpty(pageInfo.getList())) {
            getVoList = ModelSamplingTaskQualityMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);

    }


}
