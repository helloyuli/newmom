package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.hanger.dto.add.DispatchAddDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchBiz;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatch;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchService;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchProcessGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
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
 * 工序派工货号表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-dispatch")
@Tag(name = "工序派工货号表")
public class ModelAnalysisDispatchController {

    @Resource
    private  ModelAnalysisDispatchService service;
    @Resource
    private  ModelAnalysisDispatchBiz biz;



    @PostMapping("/initDispatch")
    @Operation(summary = "初始化派工主表")
    public RestResult<String> initDispatch(@RequestBody @Valid ModelAnalysisDispatchPostVo postVo){
        ModelAnalysisDispatchAddDto dispatchAddDto = ModelAnalysisDispatchMapper.INSTANCE.postVo2Dto(postVo);
        service.initDispatch(dispatchAddDto);
        return RestResult.success("同步成功");
    }

    @PostMapping("/initUpdateDispatch")
    @Operation(summary = "初始化更新派工数据")
    public RestResult<String> initUpdateDispatch(@RequestBody @Valid ModelAnalysisDispatchPutVo putVo){
        ModelAnalysisDispatchModifyDto modifyDto = ModelAnalysisDispatchMapper.INSTANCE.putVo2Dto(putVo);
        Boolean updateDispatch = service.initUpdateDispatch(modifyDto);
        return updateDispatch ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    @PostMapping("/confirmDispatch")
    @Operation(summary = "派工确认完成" )
    public RestResult<String> confirmDispatch(@RequestBody @Valid ModelAnalysisDispatchPutVo putVo){
        ModelAnalysisDispatchModifyDto modifyDto = ModelAnalysisDispatchMapper.INSTANCE.putVo2Dto(putVo);
        service.confirmDispatch(modifyDto);
        return RestResult.success("确认成功");
    }

    @PostMapping("/revertDispatch")
    @Operation(summary = "返回派工")
    public RestResult<String> revertDispatch(@RequestBody @Valid ModelAnalysisDispatchPutVo putVo){
        ModelAnalysisDispatchModifyDto modifyDto = ModelAnalysisDispatchMapper.INSTANCE.putVo2Dto(putVo);
        service.revertDispatch(modifyDto);
        return RestResult.success("返回成功");
    }


    @PostMapping("/matingPage")
    @Operation(summary = "配套派工列表")
    public RestResult<List<ModelAnalysisDispatchGetVo>> matingPage(@RequestBody @Valid ModelAnalysisDispatchQueryVo queryModelAnalysisDispatchVo) {
        //1、信息转换处理
        ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto = ModelAnalysisDispatchMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchVo);
        //2、查询处理
        queryModelAnalysisDispatchDto.setDispatchType(Boolean.FALSE);
        PageInfo<ModelAnalysisDispatchViewDto> pageInfo = service.queryDispatchPage(queryModelAnalysisDispatchDto);

        return getListRestResult(pageInfo);
    }


    @PostMapping("/sewingPage")
    @Operation(summary = "车缝派工列表")
    public RestResult<List<ModelAnalysisDispatchGetVo>> sewingPage(@RequestBody @Valid ModelAnalysisDispatchQueryVo queryModelAnalysisDispatchVo) {

        //1、信息转换处理
        ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto = ModelAnalysisDispatchMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchVo);
        queryModelAnalysisDispatchDto.setDispatchType(Boolean.TRUE);
        //2、查询处理
        PageInfo<ModelAnalysisDispatchViewDto> pageInfo = service.queryDispatchPage(queryModelAnalysisDispatchDto);
        return getListRestResult(pageInfo);
    }


    /**
     * 查询工序派工货号表列表（不分页）
     *
     * @param queryModelAnalysisDispatchVo 查询工序派工货号表vo
     * @return 工序派工货号表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工序派工货号表列表")
    public RestResult<List<ModelAnalysisDispatchGetVo>> queryList(@RequestBody @Valid ModelAnalysisDispatchQueryVo queryModelAnalysisDispatchVo) {

        //1、信息转换处理
        ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto = ModelAnalysisDispatchMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchVo);

        //2、查询处理
        List<ModelAnalysisDispatch> viewDtoList = biz.queryList(queryModelAnalysisDispatchDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisDispatchGetVo> getVoList = ModelAnalysisDispatchMapper.INSTANCE.entityList2VoList(viewDtoList);
        getVoList.forEach(f -> {
            f.setDispatchCode(ScanCodeType.AD.getCode()+ f.getId());
        });
        return RestResult.success(getVoList);
    }



    /**
     * 查询工序派工货号表详情
     *
     * @param id 工序派工货号表ID
     * @return 工序派工货号表信息
     */
    @GetMapping("/queryDetailById/{id}")
    @Operation(summary = "根据工序派工货号表ID查询工序派工货号表详情")
    public RestResult<ModelAnalysisDispatchGetVo> queryDetailById(@PathVariable String id) {

        //1、查询处理
        ModelAnalysisDispatchViewDto viewDto = service.queryDetailById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }
        ModelAnalysisDispatchGetVo getModelAnalysisDispatchVo = ModelAnalysisDispatchMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getModelAnalysisDispatchVo);
    }




    private static RestResult<List<ModelAnalysisDispatchGetVo>> getListRestResult(PageInfo<ModelAnalysisDispatchViewDto> pageInfo) {
        List<ModelAnalysisDispatchGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisDispatchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 配套同步派工-查询当前货号工序下的配套工段(同安)
     * @param queryVo
     * @return
     */
    @PostMapping("/queryDataWorkshopList")
    @Operation(summary = "工序编排-配套同步派工-查询当前货号工序下的配套工段(同安)")
    public RestResult<List<JSONObject>> queryDataWorkshopList(@RequestBody @Valid ModelAnalysisDispatchQueryVo queryVo){
        return RestResult.success(service.queryDataWorkshopList(ModelAnalysisDispatchMapper.INSTANCE.queryVo2Dto(queryVo)));
    }

    /**
     * 工序编排-按工段同步配套派工(新)(同安)
     * @param postVo
     * @return
     */
    @PostMapping("/initPtDispatchNew")
    @Operation(summary = "工序编排-按工段同步配套派工(新)(同安)")
    public RestResult<String> initPtDispatchNew(@RequestBody @Valid ModelAnalysisDispatchPostVo postVo){
        ModelAnalysisDispatchAddDto dispatchAddDto = ModelAnalysisDispatchMapper.INSTANCE.postVo2Dto(postVo);
        service.initPtDispatchNew(dispatchAddDto);
        return RestResult.success("同步成功");
    }

}
