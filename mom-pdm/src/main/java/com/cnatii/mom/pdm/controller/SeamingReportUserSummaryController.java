package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryModifyDto;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryBiz;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryMapper;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryService;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportUserSummaryGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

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
@RequestMapping("/seaming-report-user-summary")
@Tag(name = "缝制报工用户汇总表")
public class SeamingReportUserSummaryController {

    private final SeamingReportUserSummaryBiz biz;
    private final SeamingReportUserSummaryService service;

    @Autowired(required = false)
    public SeamingReportUserSummaryController(SeamingReportUserSummaryBiz biz, SeamingReportUserSummaryService service) {
        this.biz = biz;
        this.service = service;
    }



    /**
     * 分页查询缝制报工用户汇总表列表
     *
     * @param querySeamingReportUserSummaryVo 查询缝制报工用户汇总表vo
     * @return 缝制报工用户汇总表列表
     */
    @PostMapping("/queryPage")
    @Operation(summary = "根据条件分页查询缝制报工用户汇总表列表")
    public RestResult<List<SeamingReportUserSummaryGetVo>> queryPage(@RequestBody @Valid SeamingReportUserSummaryQueryVo querySeamingReportUserSummaryVo) {

        //1、信息转换处理
        SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto = SeamingReportUserSummaryMapper.INSTANCE.queryVo2Dto(querySeamingReportUserSummaryVo);

        //2、查询处理
        PageInfo<SeamingReportUserSummaryViewDto> pageInfo = service.queryPage(querySeamingReportUserSummaryDto);

        List<SeamingReportUserSummaryGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SeamingReportUserSummaryMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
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

    /**
     * 查询缝制报工用户汇总表详情
     *
     * @param queryVo 缝制报工用户汇总
     * @return 缝制报工用户汇总表信息
     */
    @PostMapping("/querySubById")
    @Operation(summary = "根据缝制报工用户汇总表ID查询缝制报工用户汇总表详情")
    public RestResult<List<SeamingReportUserSummaryGetVo>> querySubById(@RequestBody @Valid SeamingReportUserSummaryQueryVo queryVo) {

        //1、查询处理
        SeamingReportUserSummary seamingReportUserSummary = biz.queryById(queryVo.getId());
        List<SeamingReportUserSummaryViewDto> init = service.init(seamingReportUserSummary);
        if (init == null) {
            return RestResult.success(null);
        }

        List<SeamingReportUserSummaryGetVo> SummaryGetVos = SeamingReportUserSummaryMapper.INSTANCE.viewDtoList2Vo(init);
        return RestResult.success(SummaryGetVos);
    }


    /**
     * 更改样衣工
     *
     */
    @PostMapping("/updateReportPerson")
    @Operation(summary = "样衣报工更改样衣工")
    public RestResult<String> updateReportPerson(@RequestBody @Valid SeamingReportUserSummaryPutVo putVo) {

        //1、信息转换处理
        SeamingReportUserSummaryModifyDto summaryModifyDto = SeamingReportUserSummaryMapper.INSTANCE.putVo2Dto(putVo);

        return service.updateReportPerson(summaryModifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

}
