package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.report.dto.query.YieldApproveUserSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveUserSummaryViewDto;
import com.cnatii.mom.report.biz.YieldApproveUserSummaryBiz;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.YieldApproveUserSummaryMapper;
import com.cnatii.mom.report.service.YieldApproveUserSummaryService;
import com.cnatii.mom.report.vo.output.YieldApproveUserSummaryGetVo;
import com.cnatii.mom.report.vo.query.YieldApproveUserSummaryQueryVo;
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

import java.util.List;

/**
 * <p>
 * 吊挂产量上报汇总表 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/yield-approve-user-summary")
@Tag(name = "吊挂产量上报汇总表")
public class YieldApproveUserSummaryController {
    @Resource
    private YieldApproveUserSummaryBiz biz;
    @Resource
    private YieldApproveUserSummaryService service;

    /**
     * 查询产量上报员工汇总
     *
     * @param queryYieldApproveUserSummaryVo 查询吊挂产量上报汇总表vo
     * @return 吊挂产量上报汇总表列表
     */
    @PostMapping("/page")
    @Operation(summary = "查询产量上报员工汇总")
    public RestResult<List<YieldApproveUserSummaryGetVo>> queryPage(@RequestBody @Valid YieldApproveUserSummaryQueryVo queryYieldApproveUserSummaryVo) {
        if (CommonStringUtils.isEmpty(queryYieldApproveUserSummaryVo.getLineId())) {
            throw new CheckedException("产线不能为空");
        }
        if (CommonStringUtils.isEmpty(queryYieldApproveUserSummaryVo.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
        //1、信息转换处理
        YieldApproveUserSummaryQueryDto queryYieldApproveUserSummaryDto = YieldApproveUserSummaryMapper.INSTANCE.queryVo2Dto(queryYieldApproveUserSummaryVo);

        //2、查询处理
        PageInfo<YieldApproveUserSummaryViewDto> pageInfo = biz.queryYieldApproveUserSummaryPage(queryYieldApproveUserSummaryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            throw new CheckedException("该查询条件查找不到数据");
        }
        List<YieldApproveUserSummaryGetVo> getVoList = YieldApproveUserSummaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

        if (CollUtil.isNotEmpty(getVoList)) {
            getVoList.forEach(item -> {
                if (item.getReportType() != null) {
                    item.setReportTypeName(YieldApproveReportType.getNameByCode(item.getReportType()));
                }
            });
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 导出产量上报员工汇总
     *
     * @param param 查询吊挂产量上报表vo
     * @return 吊挂产量上报表列表
     */
    @PostMapping("/export")
    @Operation(summary = "导出产量上报员工汇总")
    public void export(@RequestBody @Valid YieldApproveUserSummaryQueryVo param, HttpServletResponse response) {
        if (CommonStringUtils.isEmpty(param.getLineId())) {
            throw new CheckedException("产线不能为空");
        }
        if (CommonStringUtils.isEmpty(param.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
        service.export(YieldApproveUserSummaryMapper.INSTANCE.queryVo2Dto(param), response);
    }
}
