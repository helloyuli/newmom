package com.cnatii.mom.report.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.biz.AssessedEfficiencyBiz;
import com.cnatii.mom.common.report.dto.add.AssessedEfficiencyAddDto;
import com.cnatii.mom.common.report.dto.modify.AssessedEfficiencyModifyDto;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.view.AssessedEfficiencyViewDto;
import com.cnatii.mom.report.entity.AssessedEfficiency;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.AssessedEfficiencyMapper;
import com.cnatii.mom.report.service.AssessedEfficiencyService;
import com.cnatii.mom.report.vo.input.AssessedEfficiencyPostVo;
import com.cnatii.mom.report.vo.input.AssessedEfficiencyPutVo;
import com.cnatii.mom.report.vo.output.AssessedEfficiencyGetVo;
import com.cnatii.mom.report.vo.query.AssessedEfficiencyQueryVo;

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
 * 核定效率维护表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/assessedEfficiency")
@Tag(name = "核定效率维护表")
public class AssessedEfficiencyController {


    @Resource
    private AssessedEfficiencyService service;


    /**
     * 生成核定效率维护表
     *
     * @param postAssessedEfficiencyVo 生成核定效率维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增核定效率维护表")
    public RestResult<String> add(@RequestBody @Valid AssessedEfficiencyPostVo postAssessedEfficiencyVo) {
        // 1、新增处理
        AssessedEfficiencyAddDto addDto = AssessedEfficiencyMapper.INSTANCE.postVo2Dto(postAssessedEfficiencyVo);
        service.create(addDto);
        return RestResult.success("新增成功");
    }

    /**
     * 动态查询核定效率表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link AssessedEfficiencyGetVo }>>
     */
    @PostMapping("/queryAssessedEfficiencyList")
    @Operation(summary = "动态查询核定效率表")
    public RestResult<List<AssessedEfficiencyGetVo>> queryAssessedEfficiencyList(@RequestBody AssessedEfficiencyQueryVo queryVo) {
        //1、信息转换处理
        AssessedEfficiencyQueryDto queryDto = AssessedEfficiencyMapper.INSTANCE.queryVo2Dto(queryVo);
        //2、查询处理
        List<AssessedEfficiencyViewDto> viewDtoList = service.queryAssessedEfficiencyList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AssessedEfficiencyGetVo> getVoList = AssessedEfficiencyMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


}
