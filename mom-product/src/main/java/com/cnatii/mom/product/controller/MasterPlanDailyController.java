package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.MasterPlanDailyBiz;
import com.cnatii.mom.product.dto.query.MasterPlanDailyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanDailyViewDto;
import com.cnatii.mom.product.mapper.MasterPlanDailyMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MasterPlanDailyService;
import com.cnatii.mom.product.vo.output.MasterPlanDailyGanttGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanDailyGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanDailyGanttQueryVo;
import com.cnatii.mom.product.vo.query.MasterPlanDailyQueryVo;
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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 主计划-日计划 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/master-plan-daily")
@Tag(name = "主计划-日计划")
public class MasterPlanDailyController {

    @Resource
    private MasterPlanDailyBiz biz;

    @Resource
    private MasterPlanDailyService service;

    /**
     * 分页查询主计划-日计划列表
     *
     * @param queryMasterPlanDailyVo 查询主计划-日计划vo
     * @return 主计划-日计划列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询主计划-日计划列表")
    public RestResult<List<MasterPlanDailyGetVo>> queryPage(@RequestBody @Valid MasterPlanDailyQueryVo queryMasterPlanDailyVo) {

        //1、信息转换处理
        MasterPlanDailyQueryDto queryMasterPlanDailyDto = MasterPlanDailyMapper.INSTANCE.queryVo2Dto(queryMasterPlanDailyVo);

        List<String> planDateList = queryMasterPlanDailyVo.getPlanDateList();
        if (CollectionUtil.isNotEmpty(planDateList) && planDateList.size() == 2) {
            queryMasterPlanDailyDto.setStartPlanDate(LocalDate.parse(planDateList.get(0)));
            queryMasterPlanDailyDto.setEndPlanDate(LocalDate.parse(planDateList.get(1)));
        }

        //2、查询处理
        PageInfo<MasterPlanDailyViewDto> pageInfo = biz.queryMasterPlanDailyPage(queryMasterPlanDailyDto);

        List<MasterPlanDailyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MasterPlanDailyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/gantt")
    @Operation(summary = "查询甘特图列表数据-日计划列表")
    public RestResult<List<MasterPlanDailyGanttGetVo>> queryGantt(@RequestBody @Valid MasterPlanDailyGanttQueryVo planDailyGanttQueryVo) {

        PageInfo<MasterPlanDailyGanttGetVo> pageInfo = service.queryMasterPlanGanttDailyPage(planDailyGanttQueryVo);

        List<MasterPlanDailyGanttGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null && pageInfo.getList() != null) {
            getVoList = pageInfo.getList();
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}
