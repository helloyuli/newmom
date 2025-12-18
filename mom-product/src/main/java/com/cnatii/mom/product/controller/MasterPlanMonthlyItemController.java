package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.MasterPlanMonthlyItemBiz;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemListViewDto;
import com.cnatii.mom.product.mapper.MasterPlanMonthlyItemMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyItemListGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyItemListQueryVo;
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
 * 主计划-月度计划明细 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/master-plan-monthly-item")
@Tag(name = "主计划-月度计划明细")
public class MasterPlanMonthlyItemController {

    @Resource
    private MasterPlanMonthlyItemBiz biz;


    /**
     * 分页查询主计划-月度计划明细列表
     *
     * @param queryMasterPlanMonthlyItemVo 查询主计划-月度计划明细vo
     * @return 主计划-月度计划明细列表
     */
    @PostMapping("/page")
    @Operation(summary = "月计划明细分页查询-月度计划明细列表")
    public RestResult<List<MasterPlanMonthlyItemListGetVo>> queryPage(@RequestBody @Valid MasterPlanMonthlyItemListQueryVo queryMasterPlanMonthlyItemVo) {

        //1、信息转换处理
        MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto = MasterPlanMonthlyItemQueryDto.builder()
                .index(queryMasterPlanMonthlyItemVo.getIndex())
                .size(queryMasterPlanMonthlyItemVo.getSize())
                .likeModelCode(queryMasterPlanMonthlyItemVo.getLikeModelCode())
                .teamId(queryMasterPlanMonthlyItemVo.getTeamId())
                .build();

        List<String> planLaunchDateList = queryMasterPlanMonthlyItemVo.getPlanLaunchDateList();
        if (planLaunchDateList != null && planLaunchDateList.size() == 2) {
            queryMasterPlanMonthlyItemDto.setStartPlanLaunchDate(LocalDate.parse(planLaunchDateList.get(0)));
            queryMasterPlanMonthlyItemDto.setEndPlanLaunchDate(LocalDate.parse(planLaunchDateList.get(1)));
        }

        //2、查询处理
        PageInfo<MasterPlanMonthlyItemListViewDto> pageInfo = biz.queryMasterPlanMonthlyItemListPage(queryMasterPlanMonthlyItemDto);

        List<MasterPlanMonthlyItemListGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MasterPlanMonthlyItemMapper.INSTANCE.viewListDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
