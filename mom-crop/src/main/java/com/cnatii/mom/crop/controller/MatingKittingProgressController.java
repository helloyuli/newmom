package com.cnatii.mom.crop.controller;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.MatingKittingProgressBiz;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.crop.entity.MatingKittingProgress;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.MatingKittingProgressMapper;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import com.cnatii.mom.crop.vo.input.MatingKittingProgressPostVo;
import com.cnatii.mom.crop.vo.input.MatingKittingProgressPutVo;
import com.cnatii.mom.crop.vo.output.MatingKittingProgressGetVo;
import com.cnatii.mom.crop.vo.query.MatingKittingProgressQueryVo;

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
 * 配套齐套进度记录表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/mating-kitting-progress")
@Tag(name = "配套齐套进度记录表")
public class MatingKittingProgressController {

    private final MatingKittingProgressBiz biz;
    private final MatingKittingProgressService service;

    @Autowired(required = false)
    public MatingKittingProgressController(MatingKittingProgressBiz biz, MatingKittingProgressService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 分页查询配套齐套进度记录表列表
     *
     * @param queryMatingKittingProgressVo 查询配套齐套进度记录表vo
     * @return 配套齐套进度记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询配套齐套进度记录表列表")
    public RestResult<Object> queryPage(@RequestBody @Valid MatingKittingProgressQueryVo queryMatingKittingProgressVo) {

        //1、信息转换处理
        MatingKittingProgressQueryDto queryMatingKittingProgressDto = MatingKittingProgressMapper.INSTANCE.queryVo2Dto(queryMatingKittingProgressVo);

        //2、查询处理
        PageInfo<MatingKittingProgressViewDto> pageInfo = service.queryMatingKittingProgressPage(queryMatingKittingProgressDto);

        List<MatingKittingProgressGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MatingKittingProgressMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);


        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data",getVoList);
        JSONObject mergeNode = getFooterTotal(getVoList);

        returnNode.putPOJO("footerTotal",mergeNode);


        return RestResult.success(returnNode, page);
    }

    private static JSONObject getFooterTotal(List<MatingKittingProgressGetVo> getVoList) {
        JSONObject mergeNode = new JSONObject();
        mergeNode.put("modelCode","合计");
        mergeNode.put("modelCode_cellConfig", new JSONObject(){{
            put("colSpan", 7);
        }});

        JSONObject colSpan = new JSONObject() {{
            put("colSpan", 0);
        }};
        mergeNode.put("styleClassifyName", "styleClassifyName");
        mergeNode.put("styleClassifyName_cellConfig", colSpan);

        mergeNode.put("brandName", "brandName");
        mergeNode.put("brandName_cellConfig", colSpan);

        mergeNode.put("quarterDictionaryDetailName", "quarterDictionaryDetailName");
        mergeNode.put("quarterDictionaryDetailName_cellConfig", colSpan);

        mergeNode.put("countryName", "countryName");
        mergeNode.put("countryName_cellConfig", colSpan);

        mergeNode.put("articleNo", "articleNo");
        mergeNode.put("articleNo_cellConfig", colSpan);

        mergeNode.put("measures", "measures");
        mergeNode.put("measures_cellConfig", colSpan);

        mergeNode.put("orderNum", getVoList.stream().filter(item -> item.getOrderNum() != null).mapToInt(MatingKittingProgressGetVo::getOrderNum).sum());
        mergeNode.put("cropReportNum", getVoList.stream().filter(item -> item.getCropReportNum() != null).mapToInt(MatingKittingProgressGetVo::getCropReportNum).sum());
        mergeNode.put("bianhaoReportNum", getVoList.stream().filter(item -> item.getBianhaoReportNum() != null).mapToInt(MatingKittingProgressGetVo::getBianhaoReportNum).sum());
        mergeNode.put("inspectNum", getVoList.stream().filter(item -> item.getInspectNum() != null).mapToInt(MatingKittingProgressGetVo::getInspectNum).sum());
        mergeNode.put("dispatchOutNum", getVoList.stream().filter(item -> item.getDispatchOutNum() != null).mapToInt(MatingKittingProgressGetVo::getDispatchOutNum).sum());
        mergeNode.put("dispatchInNum", getVoList.stream().filter(item -> item.getDispatchInNum() != null).mapToInt(MatingKittingProgressGetVo::getDispatchInNum).sum());
        mergeNode.put("dispatchInspectNum", getVoList.stream().filter(item -> item.getDispatchInspectNum() != null).mapToInt(MatingKittingProgressGetVo::getDispatchInspectNum).sum());
        mergeNode.put("cropReportRecordNum", getVoList.stream().filter(item -> item.getCropReportRecordNum() != null).mapToInt(MatingKittingProgressGetVo::getCropReportRecordNum).sum());
        mergeNode.put("kittingNum", getVoList.stream().filter(item -> item.getKittingNum() != null).mapToInt(MatingKittingProgressGetVo::getKittingNum).sum());
        mergeNode.put("kittingDeliverNum", getVoList.stream().filter(item -> item.getKittingDeliverNum() != null).mapToInt(MatingKittingProgressGetVo::getKittingDeliverNum).sum());
        return mergeNode;
    }


}
