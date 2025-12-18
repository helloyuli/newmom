package com.cnatii.mom.crop.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.MatingDeliverBiz;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.cnatii.mom.crop.entity.MatingDeliver;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.MatingDeliverMapper;
import com.cnatii.mom.crop.service.MatingDeliverService;
import com.cnatii.mom.crop.vo.input.MatingDeliverPostVo;
import com.cnatii.mom.crop.vo.input.MatingDeliverPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverQueryVo;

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
 * 配套交接表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/mating-deliver")
@Tag(name = "配套交接表")
public class MatingDeliverController {

    private final MatingDeliverService service;

    @Autowired(required = false)
    public MatingDeliverController(MatingDeliverService service) {
        this.service = service;
    }




    /**
     * 分页查询配套交接表列表
     *
     * @param queryMatingDeliverVo 查询配套交接表vo
     * @return 配套交接表列表
     */
    @PostMapping("/queryPage")
    @Operation(summary = "根据条件分页查询配套交接表列表")
    public RestResult<List<MatingDeliverGetVo>> queryPage(@RequestBody @Valid MatingDeliverQueryVo queryMatingDeliverVo) {

        //1、信息转换处理
        MatingDeliverQueryDto queryMatingDeliverDto = MatingDeliverMapper.INSTANCE.queryVo2Dto(queryMatingDeliverVo);

        //2、查询处理
        PageInfo<MatingDeliverViewDto> pageInfo = service.queryMatingDeliverPage(queryMatingDeliverDto);
        List<MatingDeliverGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MatingDeliverMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询配套交接审批流程
     * @param queryMatingDeliverVo
     * @return
     */
    @PostMapping("/queryAuditList")
    @Operation(summary = "查询配套审核进度数据")
    public RestResult<List<JSONObject>> queryAuditProcessList(@RequestBody @Valid MatingDeliverQueryVo queryMatingDeliverVo) {
        //1、信息转换处理
        MatingDeliverQueryDto queryMatingDeliverDto = MatingDeliverMapper.INSTANCE.queryVo2Dto(queryMatingDeliverVo);
        //2、查询处理
        return RestResult.success(service.queryAuditProcessList(queryMatingDeliverDto));
    }


    @PostMapping("/audit")
    @Operation(summary = "审核")
    @RepeatSubmit
    public RestResult<String> audit(@RequestBody @Valid MatingDeliverPutVo putVo) {

        // 1、新增处理
        MatingDeliverModifyDto modifyDto = MatingDeliverMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.audit(modifyDto);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


}
