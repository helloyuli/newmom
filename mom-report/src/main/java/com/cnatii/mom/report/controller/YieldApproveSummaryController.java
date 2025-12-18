package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.report.dto.query.YieldApproveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSummaryViewDto;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.YieldApproveSummaryMapper;
import com.cnatii.mom.report.service.YieldApproveSummaryService;
import com.cnatii.mom.report.service.YieldApproveUserSummaryService;
import com.cnatii.mom.report.vo.output.YieldApproveSummaryGetVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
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
@RequestMapping("/yield-approve-summary")
@Tag(name = "吊挂产量上报汇总表")
public class YieldApproveSummaryController {
    @Resource
    private YieldApproveSummaryService service;
    @Resource
    private YieldApproveUserSummaryService yieldApproveUserSummaryService;

    /**
     * 初始化吊挂产量上报汇总
     *
     * @param
     * @return
     */
    @PostMapping("/initSummary")
    @Operation(summary = "初始化吊挂产量上报汇总")
    public RestResult<List<YieldApproveSummaryGetVo>> initSummary(@RequestBody @Valid YieldApproveSummaryQueryVo queryYieldApproveSummaryVo) {
        service.initSummary(queryYieldApproveSummaryVo.getArticleNo());
        yieldApproveUserSummaryService.initSummary(queryYieldApproveSummaryVo.getArticleNo());
        return queryPage(queryYieldApproveSummaryVo);
    }

    /**
     * 分页查询吊挂产量上报汇总表列表
     *
     * @param queryYieldApproveSummaryVo 查询吊挂产量上报汇总表vo
     * @return 吊挂产量上报汇总表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询吊挂产量上报汇总表列表")
    public RestResult<List<YieldApproveSummaryGetVo>> queryPage(@RequestBody @Valid YieldApproveSummaryQueryVo queryYieldApproveSummaryVo) {
        if (CommonStringUtils.isEmpty(queryYieldApproveSummaryVo.getLineId())) {
            throw new CheckedException("产线不能为空");
        }
        if (CommonStringUtils.isEmpty(queryYieldApproveSummaryVo.getArticleNo())) {
            throw new CheckedException("货号不能为空");
        }
        //1、信息转换处理
        YieldApproveSummaryQueryDto queryYieldApproveSummaryDto = YieldApproveSummaryMapper.INSTANCE.queryVo2Dto(queryYieldApproveSummaryVo);
        queryYieldApproveSummaryDto.setEqArticleNo(queryYieldApproveSummaryVo.getArticleNo().trim());

        //2、查询处理
        PageInfo<YieldApproveSummaryViewDto> pageInfo = service.queryYieldApproveSummaryPage(queryYieldApproveSummaryDto);

        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            throw new CheckedException("该查询条件查找不到数据,请检查小组和货号是否正确完整");
        }
        List<YieldApproveSummaryGetVo> getVoList = YieldApproveSummaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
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

}
