package com.cnatii.mom.system.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyViewDto;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.UserUsedDailyMapper;
import com.cnatii.mom.system.service.UserUsedDailyService;
import com.cnatii.mom.system.vo.output.UserUsedDailyGetVo;
import com.cnatii.mom.system.vo.query.UserUsedDailyQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/user-used-daily")
@Tag(name = "用户功能使用报表")
public class UserUsedDailyController {
    @Resource
    private UserUsedDailyService service;


    /**
     * 分页查询汇总列表
     *
     * @param queryUserUsedDailyVo 查询vo
     * @return 列表
     */
    @PostMapping("/querySummaryPage")
    @Operation(summary = "根据条件分页查询汇总列表")
    public RestResult<List<UserUsedDailyGetVo>> querySummaryPage(@RequestBody @Valid UserUsedDailyQueryVo queryUserUsedDailyVo) {
        if ((queryUserUsedDailyVo.getUsedDates() == null && CollUtil.isEmpty(queryUserUsedDailyVo.getUsedDates()))) {
            throw new CheckedException("时间是必选");
        }
        //1、信息转换处理
        UserUsedDailyQueryDto queryUserUsedDailyDto = UserUsedDailyMapper.INSTANCE.queryVo2Dto(queryUserUsedDailyVo);

        //2、查询处理
        PageInfo<UserUsedDailyViewDto> pageInfo = service.queryUserUsedDailySummaryPage(queryUserUsedDailyDto);

        List<UserUsedDailyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = UserUsedDailyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 导出用户菜单功能报表
     *
     * @param param 查询vo
     * @return 列表
     */
    @PostMapping("/exportReport")
    @Operation(summary = "导出用户菜单功能报表")
    public void exportReport(@RequestBody @Valid UserUsedDailyQueryVo param, HttpServletResponse response) {
        service.exportReport(param, response);
    }

    /**
     * 导出用户菜单汇总报表
     *
     * @param param 查询产量上报数据vo
     */
    @PostMapping("/exportSummaryReport")
    @Operation(summary = "导出用户菜单汇总报表")
    public void exportSummaryReport(@RequestBody @Valid UserUsedDailyQueryVo param, HttpServletResponse response) {
        service.exportSummaryReport(param, response);
    }
    /**
     * 导出菜单使用情况报表
     *
     * @param param 查询产量上报数据vo
     */
    @PostMapping("/exportMenuReport")
    @Operation(summary = "导出菜单使用情况报表")
    public void exportMenuReport(@RequestBody @Valid UserUsedDailyQueryVo param, HttpServletResponse response) {
        service.exportMenuReport(param, response);
    }
}
