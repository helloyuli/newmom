package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessBiz;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchProcessService;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchProcessGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工序派工工序表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-dispatch-process")
@Tag(name = "工序派工工序表")
public class ModelAnalysisDispatchProcessController {

    private final ModelAnalysisDispatchProcessBiz biz;
    private final ModelAnalysisDispatchProcessService service;

    @Autowired(required = false)
    public ModelAnalysisDispatchProcessController(ModelAnalysisDispatchProcessBiz biz, ModelAnalysisDispatchProcessService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 查询工序派工工序表列表查询详情工序信息
     *
     * @param queryModelAnalysisDispatchProcessVo 查询工序派工工序表vo
     * @return 工序派工工序表列表
     */
    @PostMapping("/queryDetailList")
    @Operation(summary = "根据条件查询工序派工工序表列表")
        public RestResult<List<ModelAnalysisDispatchProcessGetVo>> queryDetailList(@RequestBody @Valid ModelAnalysisDispatchProcessQueryVo queryModelAnalysisDispatchProcessVo) {

        //1、信息转换处理
        ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto = ModelAnalysisDispatchProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchProcessVo);

        //2、查询处理
        List<ModelAnalysisDispatchProcessViewDto> viewDtoList = service.queryDetailList(queryModelAnalysisDispatchProcessDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisDispatchProcessGetVo> getVoList = ModelAnalysisDispatchProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/batchQueryDetailList")
    @Operation(summary = "批量派工查询工序")
    public RestResult<List<ModelAnalysisDispatchProcessGetVo>> batchQueryDetailList(@RequestBody @Valid ModelAnalysisDispatchProcessQueryVo queryModelAnalysisDispatchProcessVo) {

        //1、信息转换处理
        ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto = ModelAnalysisDispatchProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchProcessVo);

        //2、查询处理
        List<ModelAnalysisDispatchProcessViewDto> viewDtoList = service.batchQueryDetailList(queryModelAnalysisDispatchProcessDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisDispatchProcessGetVo> getVoList = ModelAnalysisDispatchProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    @PostMapping("/optionsSort")
    @Operation(summary = "获取顺序号下拉数据")
    public RestResult<List<JSONObject>> optionsSort(@RequestBody ModelAnalysisDispatchProcessQueryVo queryVo) {
        //1、信息转换处理
        List<JSONObject> columnList = service.optionsSort(queryVo);
        return RestResult.success(columnList);
    }

    @PostMapping("/importExcel")
    @Operation(summary = "派工工序导入")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file, @RequestParam("dispatchId") String dispatchId) {
        //1、信息转换处理
        service.importExcel(file,dispatchId);
        return RestResult.success("导入成功");
    }

    @PostMapping("/exportExcel")
    @Operation(summary = "派工工序导出")
    public void exportExcel(@RequestBody ModelAnalysisDispatchProcessQueryVo queryVo, HttpServletResponse  response) {
        //1、信息转换处理
        ModelAnalysisDispatchProcessQueryDto queryDto = ModelAnalysisDispatchProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        //1、信息转换处理
        service.exportExcel(queryDto,response);
    }


    /**
     * 查询工序派工工序表列表查询详情工序信息
     *
     * @param queryVo 查询工序派工工序表vo
     * @return 工序派工工序表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工序派工工序表列表")
    public RestResult<List<ModelAnalysisDispatchProcessGetVo>> queryList(@RequestBody @Valid ModelAnalysisDispatchProcessQueryVo queryVo) {

        //1、信息转换处理
        ModelAnalysisDispatchProcessQueryDto queryDto = ModelAnalysisDispatchProcessMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        List<ModelAnalysisDispatchProcessViewDto> viewDtoList = service.queryList(queryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisDispatchProcessGetVo> getVoList = ModelAnalysisDispatchProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        getVoList.forEach(f -> {
            f.setDispatchProcessCode(ScanCodeType.DP.getCode() + f.getId());
        });
        return RestResult.success(getVoList);
    }


    @PostMapping("/batchQueryArticleNoDetail")
    @Operation(summary = "批量派工查询货号组装详情")
    public RestResult<JSONObject> batchQueryArticleNoDetail(@RequestBody @Valid ModelAnalysisDispatchProcessQueryVo queryModelAnalysisDispatchProcessVo) {

        //1、信息转换处理
        ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto = ModelAnalysisDispatchProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchProcessVo);

        //2、查询处理
        JSONObject viewJSON = service.batchQueryArticleNoDetail(queryModelAnalysisDispatchProcessDto);

        return RestResult.success(viewJSON);

    }
}
