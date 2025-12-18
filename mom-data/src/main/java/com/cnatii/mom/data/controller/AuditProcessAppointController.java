package com.cnatii.mom.data.controller;

import cn.hutool.core.bean.BeanUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.AuditProcessAppointBiz;
import com.cnatii.mom.common.data.dto.add.AuditProcessAppointAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessAppointModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessAppointViewDto;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.AuditProcessAppointMapper;
import com.cnatii.mom.data.service.AuditProcessAppointService;
import com.cnatii.mom.data.vo.input.AuditProcessAppointPostVo;
import com.cnatii.mom.data.vo.input.AuditProcessAppointPutVo;
import com.cnatii.mom.data.vo.output.AuditProcessAppointGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessAppointQueryVo;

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
 * 审核流程配置指定表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/audit-process-appoint")
@Tag(name = "审核流程配置指定表")
public class AuditProcessAppointController {

    private final AuditProcessAppointBiz biz;

    @Resource
    private AuditProcessAppointService service;

    @Autowired(required = false)
    public AuditProcessAppointController(AuditProcessAppointBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成审核流程配置指定表
     *
     * @param processAppointList 生成审核流程配置指定表vo
     * @return 新增结果
     */
    @PostMapping("/batchCreate")
    @Operation(summary = "指定人员审核保存")
    public RestResult<String> batchCreate(@RequestBody @Valid List<AuditProcessAppointGetVo> processAppointList) {

        // 1、新增处理
        List<AuditProcessAppointAddDto> processAppointAddDtoList = BeanUtil.copyToList(processAppointList, AuditProcessAppointAddDto.class);

        Boolean addFlg = service.batchAdd(processAppointAddDtoList);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }



}
