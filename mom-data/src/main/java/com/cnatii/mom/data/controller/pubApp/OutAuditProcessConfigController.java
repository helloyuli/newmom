package com.cnatii.mom.data.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.data.biz.AuditProcessConfigBiz;
import com.cnatii.mom.data.mapper.AuditProcessConfigMapper;
import com.cnatii.mom.data.service.AuditProcessConfigService;
import com.cnatii.mom.data.vo.output.AuditProcessAppointGetVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetNewVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/audit-process-config")
@Tag(name = "审核流程配置表")
public class OutAuditProcessConfigController {

    private final AuditProcessConfigBiz biz;
    private final AuditProcessConfigService service;

    @Autowired(required = false)
    public OutAuditProcessConfigController(AuditProcessConfigBiz biz, AuditProcessConfigService service) {
        this.biz = biz;
        this.service = service;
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
