package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SchedulingPlanBiz;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanViewDto;
import com.cnatii.mom.pdm.entity.SchedulingPlan;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SchedulingPlanMapper;
import com.cnatii.mom.pdm.service.SchedulingPlanService;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanPostVo;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanPutVo;
import com.cnatii.mom.pdm.vo.output.SchedulingPlanGetVo;
import com.cnatii.mom.pdm.vo.query.SchedulingPlanQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 排产计划主表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/scheduling-plan")
@Tag(name = "排产计划主表")
public class SchedulingPlanController {

    private final SchedulingPlanBiz biz;

    @Autowired(required = false)
    public SchedulingPlanController(SchedulingPlanBiz biz) {
        this.biz = biz;
    }

    @Resource
    private SchedulingPlanService service;


    /**
     * 生成排产计划主表
     *
     * @param postSchedulingPlanVo 生成排产计划主表vo
     * @return 新增结果
     */
    @PostMapping("/createSchedulePlan")
    @Operation(summary = "新增排产计划主表")
    public RestResult<String> add(@RequestBody @Valid SchedulingPlanPostVo postSchedulingPlanVo) {
        log.info("SchedulingPlanController#createSchedulePlan：请求参数信息为postSchedulingPlanVo{}", JsonUtils.toJsonString(postSchedulingPlanVo));

        // 1、新增处理
        SchedulingPlanAddDto addDto = SchedulingPlanMapper.INSTANCE.postVo2Dto(postSchedulingPlanVo);

        Boolean addFlg = service.createSchedulePlan(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新排产计划主表
     *
     * @param putSchedulingPlanVo 更新排产计划主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新排产计划主表")
    public RestResult<String> update(@RequestBody @Valid SchedulingPlanPutVo putSchedulingPlanVo) {

        // 1、更新处理
        SchedulingPlanModifyDto modifyDto = SchedulingPlanMapper.INSTANCE.putVo2Dto(putSchedulingPlanVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除排产计划主表
     *
     * @param id 排产计划主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除排产计划主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询排产计划主表列表
     *
     * @param querySchedulingPlanVo 查询排产计划主表vo
     * @return 排产计划主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询排产计划主表列表")
    public RestResult<List<SchedulingPlanGetVo>> queryPage(@RequestBody @Valid SchedulingPlanQueryVo querySchedulingPlanVo) {

        //1、信息转换处理
        SchedulingPlanQueryDto querySchedulingPlanDto = SchedulingPlanMapper.INSTANCE.queryVo2Dto(querySchedulingPlanVo);

        //2、查询处理
        PageInfo<SchedulingPlanViewDto> pageInfo = biz.querySchedulingPlanPage(querySchedulingPlanDto);

        List<SchedulingPlanGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SchedulingPlanMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询排产计划主表列表（不分页）
     *
     * @param querySchedulingPlanVo 查询排产计划主表vo
     * @return 排产计划主表列表
     */
    @PostMapping("/querySchedulePlanList")
    @Operation(summary = "根据条件查询排产计划主表列表")
    public RestResult<List<SchedulingPlanGetVo>> queryList(@RequestBody @Valid SchedulingPlanQueryVo querySchedulingPlanVo) {

        //1、信息转换处理
        SchedulingPlanQueryDto querySchedulingPlanDto = SchedulingPlanMapper.INSTANCE.queryVo2Dto(querySchedulingPlanVo);

        //2、查询处理
        List<SchedulingPlanViewDto> viewDtoList = service.querySchedulePlanList(querySchedulingPlanDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SchedulingPlanGetVo> getVoList = SchedulingPlanMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询排产计划主表详情
     *
     * @param id 排产计划主表ID
     * @return 排产计划主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据排产计划主表ID查询排产计划主表详情")
    public RestResult<SchedulingPlanGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SchedulingPlan viewSchedulingPlanDto = biz.queryById(id);
        if (viewSchedulingPlanDto == null) {
            return RestResult.success(null);
        }

        SchedulingPlanGetVo getSchedulingPlanVo = SchedulingPlanMapper.INSTANCE.entity2Vo(viewSchedulingPlanDto);
        return RestResult.success(getSchedulingPlanVo);
    }

    /**
     * @param putSchedulingPlanVo 更新dto
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchDeleteDateList")
    @Operation(summary = "批量删除排产计划明细")
    public RestResult<String> batchDeleteDateList(@RequestBody @Valid SchedulingPlanPutVo putSchedulingPlanVo) {
        log.info("SchedulingPlanController#batchDeleteDateList：请求参数信息为putSchedulingPlanVo{}", JsonUtils.toJsonString(putSchedulingPlanVo));

        Boolean deleteFlg = service.batchDeleteDateList(putSchedulingPlanVo);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");

    }


    @PostMapping("/exportSchedule")
    @Operation(summary = "根据条件导出pdm排产计划")
    public void exportSchedule(@RequestBody @Valid SchedulingPlanQueryVo querySchedulingPlanVo, HttpServletResponse response) {
        //1、信息转换处理
        SchedulingPlanQueryDto querySchedulingPlanDto = SchedulingPlanMapper.INSTANCE.queryVo2Dto(querySchedulingPlanVo);

        service.exportSchedule(querySchedulingPlanDto, response);
    }

}
