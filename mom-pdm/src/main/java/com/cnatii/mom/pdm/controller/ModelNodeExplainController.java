package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelNodeExplainBiz;
import com.cnatii.mom.common.pdm.dto.modify.ModelNodeExplainModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import com.cnatii.mom.pdm.entity.ModelNodeExplain;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelNodeExplainMapper;
import com.cnatii.mom.pdm.service.ModelNodeExplainService;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainPutVo;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainSaveVo;
import com.cnatii.mom.pdm.vo.output.ModelNodeExplainGetVo;
import com.cnatii.mom.pdm.vo.query.ModelNodeExplainQueryVo;

import com.fasterxml.jackson.databind.node.ObjectNode;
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
 * 款式节点说明 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-node-explain")
@Tag(name = "款式节点说明")
public class ModelNodeExplainController {

    private final ModelNodeExplainService service;

    @Autowired(required = false)
    public ModelNodeExplainController(ModelNodeExplainService service) {
        this.service = service;
    }


    /**
     * 款式节点说明保存
     *
     * @param
     * @return 新增结果
     */
    @PostMapping("/save")
    @Operation(summary = "保存款式节点说明")
    public RestResult<String> saveNode(@RequestBody @Valid ModelNodeExplainSaveVo saveVo) {

        // 1、新增处理
        Boolean addFlg = service.saveNode(saveVo);

        return addFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/queryNodeExplainListByModelId")
    @Operation(summary = "(按照款查询设计说明)根据条件查询款式节点说明列表")
    public RestResult<List<ObjectNode>> queryNodeExplainListByModelId(@RequestBody @Valid ModelNodeExplainQueryVo queryModelNodeExplainVo) {

        if (StrUtil.isBlank(queryModelNodeExplainVo.getModelId())){
            throw new ServiceException("款式主键未传");
        }
        ModelNodeExplainQueryDto queryModelNodeExplainDto = ModelNodeExplainMapper.INSTANCE.queryVo2Dto(queryModelNodeExplainVo);

        return service.queryNodeExplainListByModelId(queryModelNodeExplainDto);
//        //1、信息转换处理
//        //2、查询处理
//        List<ModelNodeExplain> viewDtoList = service.queryNodeExplainListByModelId(queryModelNodeExplainDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<ModelNodeExplainGetVo> getVoList = ModelNodeExplainMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
    }





}
