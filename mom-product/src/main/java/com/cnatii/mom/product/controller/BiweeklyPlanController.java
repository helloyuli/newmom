package com.cnatii.mom.product.controller;

import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanQueryDto;
import com.cnatii.mom.product.mapper.BiweeklyPlanMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.BiweeklyPlanService;
import com.cnatii.mom.product.vo.query.BiweeklyPlanQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 双周计划表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/biweekly-plan")
@Tag(name = "双周计划表")
public class BiweeklyPlanController {

    private final BiweeklyPlanService service;

    @Autowired(required = false)
    public BiweeklyPlanController(BiweeklyPlanService service) {
        this.service = service;
    }



    /**
     * 保存产线双周计划
     * @return
     */
    @RepeatSubmit
    @PostMapping("/saveLineBiweeklyPlan")
    @Operation(summary = "保存产线双周计划(新增和编辑一个接口)")
    public RestResult<String> saveLineBiweeklyPlan(@RequestBody ObjectNode objectNode){

        log.info("BiweeklyPlanController#queryBiweeklyPlanList,请求参数信息为objectNode:{}", JsonUtils.toJsonString(objectNode));

        return RestResult.success(service.saveBiweeklyPlan(objectNode));
    }


    /**
     * 查询双周计划列表(按照产线分组查询展示 最新的)
     * @return
     */
    @PostMapping("/queryBiweeklyPlanList")
    @Operation(summary = "查询双周计划列表(按照产线分组查询展示 最新的)")
    public RestResult<ArrayNode> queryBiweeklyPlanList(@RequestBody BiweeklyPlanQueryVo queryVo){


        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.queryBiweeklyPlanDeptList(queryDto));
    }

    /**
     * 双周计划 产线维度 调整为 部门维度 数据初始化接口
     * @return
     */
    @PostMapping("/initializationOfInterface")
    @Operation(summary = "双周计划数据初始化接口 产线-》部门")
    public RestResult<String> initializationOfInterface(){
        return RestResult.success(service.initializationOfInterface());
    }

    /**
     * 双周计划 产线维度 调整为 部门维度 数据初始化接口
     * @return
     */
    @PostMapping("/restore")
    @Operation(summary = "修复BiweeklyPlan表数据")
    public RestResult<String> restore(){
        return RestResult.success(service.restore());
    }

    /**
     * 双周计划 产线维度 调整为 部门维度 数据初始化接口
     * @return
     */
    @PostMapping("/getRestoreData")
    @Operation(summary = "获取需要修复BiweeklyPlan表数据")
    public RestResult<ObjectNode> getRestoreData(){
        return RestResult.success(service.getRestoreData());
    }




    /**
     * 按照产线查询双周计划列表
     * @return
     */
    @PostMapping("/queryLineAllBiweeklyPlanPage")
    @Operation(summary = "按照产线查询双周计划历史列表")
    public RestResult<List<ObjectNode>> queryLineAllBiweeklyPlanPage(@RequestBody BiweeklyPlanQueryDto queryVo){

        log.info("BiweeklyPlanController#queryBiweeklyPlanList,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

       // BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<ObjectNode> pageInfo =  service.queryLineAllBiweeklyPlanPage(queryVo);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(pageInfo.getList(),page);
    }


    /**
     * 按照产线查询双周计划列表
     * @return
     */
    @PostMapping("/queryLineBiweeklyPlan")
    @Operation(summary = "按照条件查询双周计划详情")
    public RestResult<ObjectNode> queryLineBiweeklyPlan(@RequestBody BiweeklyPlanQueryVo queryVo){

        log.info("BiweeklyPlanController#queryLineBiweeklyPlan,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.queryLineBiweeklyPlan(queryDto));
    }
    @PostMapping("/queryLineModelCode")
    @Operation(summary = "按照条件查询双周计划款信息")
    public RestResult<List<String>> queryLineModelCode(@RequestBody BiweeklyPlanQueryVo queryVo){

        log.info("BiweeklyPlanController#queryLineModelCode,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));

        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.queryLineModelCode(queryDto));
    }

    @GetMapping("/queryLineByLineId/{hangerLineId}")
    @Operation(summary = "根据产线id查询产线数据")
    public RestResult<ObjectNode> queryLineByLineId(@PathVariable String hangerLineId){

        log.info("BiweeklyPlanController#queryLineByLineId,请求参数信息为hangerLineId:{}",hangerLineId);


        return RestResult.success(service.queryLineByLineId(hangerLineId));
    }


    /**
     * 预排产 (将未排产的数据，预先排产到日期)
     * @return
     */
    @PostMapping("/beforehandScheduling")
    @Operation(summary = "预排产 (将未排产的数据，预先排产到日期)")
    public RestResult<String> beforehandScheduling(@RequestBody ObjectNode objectNode){

        log.info("BiweeklyPlanController#beforehandScheduling,请求参数信息为objectNode:{}", JsonUtils.toJsonString(objectNode));

        return RestResult.success(service.beforehandScheduling(objectNode));

    }


    @PostMapping("/homepagePreview")
    @Operation(summary = "双周计划主页预览")
    public RestResult<ObjectNode> homepagePreview(@RequestBody BiweeklyPlanQueryVo queryVo){

        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.homepagePreview(queryDto));
    }

    @PostMapping("/homepagePreviewSnapShot")
    @Operation(summary = "配套双周计划预览")
    public RestResult<ObjectNode> homepagePreviewSnapShot(@RequestBody BiweeklyPlanQueryVo queryVo){

        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.homepagePreviewSnapShot(queryDto));
    }

    @PostMapping("/exportPreviewSnapShot")
    @Operation(summary = "配套双周计划预览导出")
    public void exportPreviewSnapShot(@RequestBody BiweeklyPlanQueryVo queryVo, HttpServletResponse response){

        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        service.exportPreviewSnapShot(queryDto,response);
    }


    @PostMapping("/exportPreview")
    @Operation(summary = "导出主页预览")
    public void exportPreview(@RequestBody BiweeklyPlanQueryVo queryVo, HttpServletResponse response){

        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        service.exportPreview(queryDto,response);
    }

    @PostMapping("/queryPushMessage")
    @Operation(summary = "查询推送预警")
    public RestResult<String> queryPushMessage(@RequestBody BiweeklyPlanQueryVo queryVo){
        BiweeklyPlanQueryDto queryDto = BiweeklyPlanMapper.INSTANCE.queryVo2Dto(queryVo);

        Boolean pushMessage = service.queryPushMessage(queryDto);

        return pushMessage ? RestResult.success("推送成功") : RestResult.fail("推送失败");

    }

    @PostMapping("/queryLineDeptLsit")
    @Operation(summary = "按照产线查询班组")
    public RestResult<JSONArray> queryLineDeptLsit(@RequestBody BiweeklyPlanQueryVo queryVo){

        return RestResult.success(service.queryLineDeptLsit(queryVo.getHangerLineId()));
    }
}
