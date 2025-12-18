package com.cnatii.mom.report.controller;

import com.alibaba.fastjson.JSONArray;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.report.biz.RuleFactoryDataKanbanBiz;
import com.cnatii.mom.common.report.dto.query.RuleFactoryDataKanbanQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleFactoryDataKanbanViewDto;
import com.cnatii.mom.report.entity.RuleFactoryDataKanban;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.RuleFactoryDataKanbanMapper;
import com.cnatii.mom.report.service.RuleFactoryDataKanbanService;
import com.cnatii.mom.report.vo.output.RuleFactoryDataKanbanGetVo;
import com.cnatii.mom.report.vo.query.RuleFactoryDataKanbanQueryVo;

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
 * 工厂数据看板规则 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rule-factory-data-kanban")
@Tag(name = "工厂数据看板规则")
public class RuleFactoryDataKanbanController {

    private final RuleFactoryDataKanbanBiz biz;
    private final RuleFactoryDataKanbanService service;

    @Autowired(required = false)
    public RuleFactoryDataKanbanController(RuleFactoryDataKanbanBiz biz, RuleFactoryDataKanbanService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成工厂数据看板规则
     * 更新保存
     */
    @PostMapping("/save")
    @Operation(summary = "新增工厂数据看板规则")
    public RestResult<String> save(@RequestBody String param) {


        Boolean saveFlag = service.save(param);

        return saveFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 查询工厂数据看板规则
     *
     */
    @PostMapping("/queryRuleFactoryDataKanban")
    @Operation(summary = "根据工厂数据看板规则ID查询工厂数据看板规则详情")
    public RestResult<JSONArray> queryRuleFactoryDataKanban(@RequestBody String param) {

        //1、查询处理

        return RestResult.success(service.queryRuleFactoryDataKanban());
    }

}
