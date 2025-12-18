package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.MasterPlanMonthlyBiz;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyViewDto;
import com.cnatii.mom.product.mapper.MasterPlanMonthlyMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.MasterPlanMonthlyService;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyQueryVo;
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

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 主计划-月度计划 前端控制器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/master-plan-monthly")
@Tag(name = "主计划-月度计划")
public class MasterPlanMonthlyController {

    @Resource
    private MasterPlanMonthlyBiz biz;
    @Resource
    private MasterPlanMonthlyService service;

    /**
     * 分页查询主计划-月度计划列表
     *
     * @param queryMasterPlanMonthlyVo 查询主计划-月度计划vo
     * @return 主计划-月度计划列表
     */
    @PostMapping("/page")
    @Operation(summary = "月计划汇总分页查询-月度计划列表")
    public RestResult<List<MasterPlanMonthlyGetVo>> queryPage(@RequestBody @Valid MasterPlanMonthlyQueryVo queryMasterPlanMonthlyVo) {

        //1、信息转换处理
        MasterPlanMonthlyQueryDto queryMasterPlanMonthlyDto = MasterPlanMonthlyMapper.INSTANCE.queryVo2Dto(queryMasterPlanMonthlyVo);

        //2、查询处理
        PageInfo<MasterPlanMonthlyViewDto> pageInfo = biz.queryMasterPlanMonthlyPage(queryMasterPlanMonthlyDto);

        List<MasterPlanMonthlyGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = MasterPlanMonthlyMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/allocation/list")
    @Operation(summary = "查询/计算排产列表-月度计划列表")
    public RestResult<Object> queryAllocation(@RequestBody String jsonParam) {
        
        Object object = service.queryAllocationList(jsonParam);

        return RestResult.success(object);
    }

    @PostMapping("/allocation/save")
    @Operation(summary = "月计划排产保存-月度计划列表")
    public RestResult<String> allocationSave(@RequestBody String jsonParam) {

        service.allocationSave(jsonParam);

        return RestResult.success("保存成功");
    }


}
