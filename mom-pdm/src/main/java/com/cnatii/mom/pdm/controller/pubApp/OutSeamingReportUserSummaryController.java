package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryBiz;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryMapper;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryService;
import com.cnatii.mom.pdm.vo.output.SeamingReportUserSummaryGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 缝制报工用户汇总表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/seaming-report-user-summary")
@Tag(name = "缝制报工用户汇总表")
public class OutSeamingReportUserSummaryController {

    private final SeamingReportUserSummaryBiz biz;
    private final SeamingReportUserSummaryService service;

    @Autowired(required = false)
    public OutSeamingReportUserSummaryController(SeamingReportUserSummaryBiz biz, SeamingReportUserSummaryService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 查询缝制报工用户汇总表详情
     *
     * @param id 缝制报工用户汇总表ID
     * @return 缝制报工用户汇总表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据缝制报工用户汇总表ID查询缝制报工用户汇总表详情")
    public RestResult<SeamingReportUserSummaryGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SeamingReportUserSummary viewSeamingReportUserSummaryDto = biz.queryById(id);
        if (viewSeamingReportUserSummaryDto == null) {
            return RestResult.success(null);
        }

        SeamingReportUserSummaryGetVo getSeamingReportUserSummaryVo = SeamingReportUserSummaryMapper.INSTANCE.entity2Vo(viewSeamingReportUserSummaryDto);
        return RestResult.success(getSeamingReportUserSummaryVo);
    }


}
