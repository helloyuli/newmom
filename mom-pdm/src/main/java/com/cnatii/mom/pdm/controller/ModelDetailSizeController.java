package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelDetailSizeMapper;
import com.cnatii.mom.pdm.service.ModelDetailSizeService;
import com.cnatii.mom.pdm.vo.input.ModelDetailSizePostVo;
import com.cnatii.mom.pdm.vo.input.ModelDetailSizePutVo;
import com.cnatii.mom.pdm.vo.output.ModelDetailSizeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelDetailSizeQueryVo;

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
 * 款式细码表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-detail-size")
@Tag(name = "款式细码表")
public class ModelDetailSizeController {

    private final ModelDetailSizeService service;

    @Autowired(required = false)
    public ModelDetailSizeController(ModelDetailSizeService service) {
        this.service = service;
    }



    /**
     * 保存款式细码表数据
     *
     * @param param
     * @return 新增结果
     */
    @PostMapping("/saveOrUpdate")
    @Operation(summary = "保存款式细码表数据")
    public RestResult<String> saveOrUpdate(@RequestBody String param) {

        Boolean saveOrUpdateFlg = service.saveOrUpdate(param,Boolean.FALSE,null);

        return saveOrUpdateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @PostMapping("/queryDetailSize")
    @Operation(summary = "查询款式细码比表数据")
    public RestResult<ObjectNode> queryDetailSize(@RequestBody @Valid ModelDetailSizeQueryVo queryModelDetailSizeVo) {
        if (queryModelDetailSizeVo.getChaseOrder() == null && queryModelDetailSizeVo.getSampleingTaskId() == null){
            queryModelDetailSizeVo.setChaseOrder(Boolean.FALSE);
        }


        return service.queryDetailSize(queryModelDetailSizeVo);
    }

    @PostMapping("/taQueryDetailSizeByTaskId")
    @Operation(summary = "查询款式细码比表数据(按照任务查询)")
    public RestResult<ObjectNode> taQueryDetailSizeByTaskId(@RequestBody @Valid ModelDetailSizeQueryVo queryModelDetailSizeVo) {

        return service.taQueryDetailSizeByTaskId(queryModelDetailSizeVo);
    }


    @PostMapping("/queryDetailSizeTemplate")
    @Operation(summary = "同安-查询款式细码比表模板")
    public RestResult<ObjectNode> queryDetailSizeTemplate(@RequestBody @Valid ModelDetailSizeQueryVo queryModelDetailSizeVo) {

        return service.queryDetailSizeTemplate(queryModelDetailSizeVo);
    }


    @PostMapping("/syncDetailSize")
    @Operation(summary = "同安-同步ESCM细码数据")
    public RestResult<String> syncDetailSize(@RequestBody @Valid ModelDetailSizeQueryVo queryModelDetailSizeVo) {

        Boolean syncSizeFlg = service.syncDetailSize(queryModelDetailSizeVo);
        return syncSizeFlg ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }



}
