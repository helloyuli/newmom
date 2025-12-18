package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.system.service.LogInfoService;
import com.cnatii.mom.system.vo.query.LogQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * 日志信息控制器
 *
 * @author WangY
 * @date 2024/10/09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/log-info")
@Tag(name = "日志信息控制器")
public class LogInfoController {

    @Resource
    private LogInfoService logInfoService;

    /**
     * 查询登录日志
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryLoginLog")
    @Operation(summary = "查询登录日志")
    public RestResult<Object> queryLoginLog(@RequestBody LogQueryVo queryVo) throws IOException {
        return logInfoService.queryLoginLog(queryVo);
    }

    /**
     * 查询操作日志
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link Object }>
     */
    @PostMapping("/queryOperateLog")
    @Operation(summary = "查询操作日志")
    public RestResult<Object> queryOperateLog(@RequestBody LogQueryVo queryVo) throws IOException {
        return logInfoService.queryOperateLog(queryVo);
    }

    /**
     * 导出操作日志
     */
    @PostMapping("/exportOperateLog")
    @Operation(summary = "导出操作日志")
    public void exportOperateLog(@RequestBody LogQueryVo queryVo, HttpServletResponse response) throws IOException {
        logInfoService.exportOperateLog(queryVo, response);
    }

}
