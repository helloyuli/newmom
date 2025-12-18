package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.product.biz.MarkerPropArticleNoMergeBiz;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropArticleNoMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.cnatii.mom.product.entity.MarkerPropArticleNoMerge;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.MarkerPropArticleNoMergeMapper;
import com.cnatii.mom.product.service.MarkerPropArticleNoMergeService;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePostVo;
import com.cnatii.mom.product.vo.input.MarkerPropArticleNoMergePutVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedBunSaveSuitVo;
import com.cnatii.mom.product.vo.output.MarkerPropArticleNoMergeGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropArticleNoMergeQueryVo;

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
 * 唛架配比货号合并裁剪主表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/marker-prop-article-no-merge")
@Tag(name = "唛架配比货号合并裁剪主表")
public class MarkerPropArticleNoMergeController {


    private final MarkerPropArticleNoMergeBiz biz;
    private final MarkerPropArticleNoMergeService service;

    @Autowired(required = false)
    public MarkerPropArticleNoMergeController(MarkerPropArticleNoMergeBiz biz, MarkerPropArticleNoMergeService service) {
        this.biz = biz;
        this.service = service;
    }

    @PostMapping("/queryMergeArticleNo")
    @Operation(summary = "查询多色合裁货号")
    public RestResult<List<CommonSelectDto>> queryMergeArticleNo(@RequestBody @Valid MarkerPropArticleNoMergeQueryVo queryVo) {
        // 1、新增处理
        return RestResult.success(service.queryMergeArticleNo(queryVo));
    }


    @PostMapping("/createMerge")
    @Operation(summary = "保存货号合裁")
    public RestResult<String> createMerge(@RequestBody @Valid MarkerPropArticleNoMergePostVo postVo) {
        // 1、新增处理
        return service.createMerge(postVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }



    @PostMapping("/queryArticleNoWorkshopType")
    @Operation(summary = "查询唛架货号车间")
    public RestResult<JSONArray> queryArticleNoWorkshopType(@RequestBody @Valid MarkerPropArticleNoMergeQueryVo queryVo) {
        // 1、新增处理
        return RestResult.success(service.queryArticleNoWorkshopType(queryVo));
    }



    @PostMapping("/saveWorkshopType")
    @Operation(summary = "保存裁剪车间")
    public RestResult<String> saveWorkshopType(@RequestBody MarkerPropArticleNoMergePutVo putVo) {

        return service.saveWorkshopType(putVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");

    }
}
