package com.cnatii.mom.report.controller.pubApp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.SalaryManagementQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SalaryManagementViewDto;
import com.cnatii.mom.report.vo.output.SalaryManagementGetVo;
import com.cnatii.mom.report.vo.query.SalaryManagementQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @program: mom
 * @description: 件资管理报表
 * @author: sxm
 * @create: 2024-04-07 16:53
 **/

@Slf4j
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/salaryManagement")
@Tag(name = "APP-件资管理报表")
@RestController
public class OutSalaryManagementController {
    @Resource
    YieldDayClient client;

    /**
     * @Description: 移动端件资管理报表查询条件
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @GetMapping({"/querySalarySearchTree"})
    @Operation(summary = "移动端件资管理报表查询条件")
    public RestResult<JSONArray> querySalarySearchTree() {
        JSONArray objects = JSON.parseArray(JSON.toJSONString(client.querySalarySearchTree()));

        return RestResult.success(objects);
    }


    /**
     * @Description: 移动端件资管理报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/querySalaryByDate"})
    @Operation(summary = "移动端件资管理报表")
    public RestResult<SalaryManagementGetVo> querySalaryByDate(@RequestBody @Valid SalaryManagementQueryVo queryVo) {
        if (CollUtil.isEmpty(queryVo.getClassRoomList())) {
            return RestResult.success(new SalaryManagementGetVo());
        }
        SalaryManagementQueryDto queryDto = BeanUtil.copyProperties(queryVo, SalaryManagementQueryDto.class);
        SalaryManagementViewDto salaryManagementViewDto = client.querySalaryByDate(queryDto);
        SalaryManagementGetVo salaryManagementGetVo = BeanUtil.copyProperties(salaryManagementViewDto, SalaryManagementGetVo.class);
        return RestResult.success(salaryManagementGetVo);
    }

    /**
     * @Description: 移动端件资管理报表明细
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @PostMapping({"/querySalaryInfoByDate"})
    @Operation(summary = "移动端件资管理报表明细")
    public RestResult<SalaryManagementGetVo> querySalaryInfoByDate(@RequestBody @Valid SalaryManagementQueryVo queryVo) {
        SalaryManagementQueryDto queryDto = BeanUtil.copyProperties(queryVo, SalaryManagementQueryDto.class);
        SalaryManagementViewDto salaryManagementViewDto = client.querySalaryInfoByDate(queryDto);
        SalaryManagementGetVo salaryManagementGetVo = BeanUtil.copyProperties(salaryManagementViewDto, SalaryManagementGetVo.class);
        return RestResult.success(salaryManagementGetVo);
    }

}
