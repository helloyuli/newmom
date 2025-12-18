package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.AuditProcessConfigMapper;
import com.cnatii.mom.data.service.AuditProcessConfigService;
import com.cnatii.mom.data.vo.input.AuditProcessConfigPostVo;
import com.cnatii.mom.data.vo.input.AuditProcessConfigPutVo;
import com.cnatii.mom.data.vo.output.AuditProcessAppointGetVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetNewVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigQueryVo;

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
 * 审核流程配置表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/audit-process-config")
@Tag(name = "审核流程配置表")
public class AuditProcessConfigController {

    private final AuditProcessConfigBiz biz;
    private final AuditProcessConfigService service;

    @Autowired(required = false)
    public AuditProcessConfigController(AuditProcessConfigBiz biz, AuditProcessConfigService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 查询审核流程配置表列表（不分页）
     *
     * @param queryAuditProcessConfigVo 查询审核流程配置表vo
     * @return 审核流程配置表列表
     */
    @PostMapping("/queryAuditProcessByType")
    @Operation(summary = "根据流程类型去查对应流程下面的配置数据")
    public RestResult<AuditProcessConfigGetNewVo> queryAuditProcessByType(@RequestBody @Valid AuditProcessConfigQueryVo queryAuditProcessConfigVo) {

        //1、信息转换处理
        AuditProcessConfigQueryDto queryAuditProcessConfigDto = AuditProcessConfigMapper.INSTANCE.queryVo2Dto(queryAuditProcessConfigVo);

        //2、查询处理
        AuditProcessConfigGetNewVo returnVO = service.queryAuditProcessByType(queryAuditProcessConfigDto);

        return RestResult.success(returnVO);
    }



    /**
     * 保存或编辑流程配置(安装流程配置类型编辑)
     *
     * @param auditProcessConfig 生成、编辑审核流程配置表vo
     * @return 新增结果
     */
    @PostMapping("/saveOrUpdateByProcessType")
    @Operation(summary = "保存或编辑流程配置(安装流程配置类型编辑)")
    public RestResult<String> saveOrUpdateByProcessType(@RequestBody @Valid AuditProcessConfigGetNewVo auditProcessConfig) {


        Boolean saveFlg = service.saveOrUpdateByProcessType(auditProcessConfig);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }



    @PostMapping("/checkNotAppointProcess")
    @Operation(summary = "校验未指定人员角色")
    public RestResult<String> checkNotAppointProcess(@RequestBody @Valid AuditProcessConfigQueryVo queryVo) {
        String queryFlg = service.checkNotAppointProcess(queryVo);
        return RestResult.success(queryFlg);
    }

    @PostMapping("/queryNotAppointProcess")
    @Operation(summary = "查询未指定人员角色")
    public RestResult<List<AuditProcessAppointGetVo>> queryNotAppointProcess(@RequestBody @Valid AuditProcessConfigQueryVo queryVo) {

        List<AuditProcessAppointGetVo> processAppointGetVos = service.queryNotAppointProcess(queryVo);

        return RestResult.success(processAppointGetVos);
    }

}
