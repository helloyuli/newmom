package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.product.biz.MasterPlanBiz;
import com.cnatii.mom.product.biz.TeamPositioningBiz;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.cnatii.mom.product.mapper.MasterPlanMapper;
import com.cnatii.mom.product.service.MasterPlanNewService;
import com.cnatii.mom.product.service.MasterPlanService;
import com.cnatii.mom.product.vo.input.MasterPlanItemPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanItemPutVo;
import com.cnatii.mom.product.vo.input.MasterPlanPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanIAllocationVo;
import com.cnatii.mom.product.vo.query.MasterPlanQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 主计划表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/master-plan")
@Tag(name = "主计划表")
public class MasterPlanController {

    @Resource
    private MasterPlanBiz biz;

    @Resource
    private MasterPlanService service;

    @Resource
    private MasterPlanNewService masterPlanNewService;

    @Resource
    private TeamPositioningBiz teamPositioningBiz;

    @Resource
    private HangerLineClient hangerLineClient;

    @PostMapping("/queryLineMasterPlan")
    @Operation(summary = "查询班组产线主计划数据")
    public RestResult<List<MasterPlanGetVo>> queryLineMasterPlan(@RequestBody MasterPlanQueryVo masterPlanQueryVo){

        MasterPlanQueryDto masterPlanQueryDto = MasterPlanMapper.INSTANCE.queryVo2Dto(masterPlanQueryVo);
        List<MasterPlanViewDto> masterPlanViewDtos = service.queryLineMasterPlan(masterPlanQueryDto);
        if (CollUtil.isEmpty(masterPlanViewDtos)){
            return RestResult.success(null);
        }
        List<MasterPlanGetVo> masterPlanGetVos = MasterPlanMapper.INSTANCE.viewDtoList2Vo(masterPlanViewDtos);

        return RestResult.success(masterPlanGetVos);
    }

    /**
     * 修改计划状态
     *
     * @param putMasterPlanVo 更新主计划表vo
     * @return 更新结果
     */
    @PutMapping("/updateStatus")
    @Operation(summary = "修改计划状态(锁定、解锁、标记完成)")
    public RestResult<String> updateMasterPlanStatus(@RequestBody @Valid MasterPlanPutVo putMasterPlanVo) {

        // 1、更新处理
        MasterPlanModifyDto modifyDto = MasterPlanMapper.INSTANCE.putVo2Dto(putMasterPlanVo);

        Boolean updateFlg = service.updateMasterPlanStatus(modifyDto);

        return updateFlg ? RestResult.success("更改计划状态") : RestResult.fail("更改计划状态");
    }


    /**
     * 更新主计划
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateMasterPlanNew")
    @Operation(summary = "更新主计划")
    public RestResult<String> updateMasterPlanNew(@RequestBody MasterPlanPostVo putVo){
        MasterPlanAddDto addDto = MasterPlanMapper.INSTANCE.postVo2Dto(putVo);
        masterPlanNewService.updateMasterPlanNew(addDto);
        return RestResult.success("更新成功");
    }

    /**
     * 更新主计划排序
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateMasterPlanSort")
    @Operation(summary = "更新主计划排序")
    public RestResult<String> updateMasterPlanSort(@RequestBody MasterPlanPutVo putVo){
        MasterPlanModifyDto modifyDto = MasterPlanMapper.INSTANCE.putVo2Dto(putVo);
        masterPlanNewService.updateMasterPlanSort(modifyDto);
        return RestResult.success("更新成功");
    }

    /**
     * 修改锁定状态
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateLockStatus")
    @Operation(summary = "更新锁定状态")
    public RestResult<String> updateLockStatus(@RequestBody MasterPlanPutVo putVo){
        MasterPlanModifyDto modifyDto = MasterPlanMapper.INSTANCE.putVo2Dto(putVo);
        masterPlanNewService.updateLockStatus(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 更新计划数据，自动更新其他数据
     *
     * @param putMasterPlanVo 更新主计划表vo
     * @return 更新结果
     */
    @PutMapping("/updateMasterPlan")
    @Operation(summary = "更新计划数据，自动更新其他数据")
    public RestResult<String> updateMasterPlan(@RequestBody @Valid MasterPlanPutVo putMasterPlanVo) {

        // 1、更新处理
        MasterPlanModifyDto modifyDto = MasterPlanMapper.INSTANCE.putVo2Dto(putMasterPlanVo);

        Boolean updateFlg = service.updateMasterPlan(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更改失败");
    }

    @PutMapping("/cancelMasterPlant")
    @Operation(summary = "取消主计划")
    public RestResult<String> cancelMasterPlant(@RequestBody @Valid MasterPlanPutVo putMasterPlanVo) {

        // 1、更新处理
        MasterPlanModifyDto modifyDto = MasterPlanMapper.INSTANCE.putVo2Dto(putMasterPlanVo);

        Boolean updateFlg = service.cancelMasterPlant(modifyDto);

        return updateFlg ? RestResult.success("取消成功") : RestResult.fail("取消失败");
    }


    @PutMapping("/executeMasterPlant")
    @RepeatSubmit
    @Operation(summary = "执行计划(流转到转款)")
    public RestResult<String> executeMasterPlant(@RequestBody @Valid MasterPlanPutVo putMasterPlanVo) {

        // 1、更新处理
        MasterPlanModifyDto modifyDto = MasterPlanMapper.INSTANCE.putVo2Dto(putMasterPlanVo);

        Boolean updateFlg = service.executeMasterPlant(modifyDto);

        return updateFlg ? RestResult.success("执行成功") : RestResult.fail("执行失败");
    }


    /**
     * 待排查订单-预排产主计划
     * @return
     */
    @PostMapping("/beforehandScheduling")
    @RepeatSubmit
    @Operation(summary = "待排查订单-预排产主计划")
    public RestResult<String> beforehandScheduling(@RequestBody MasterPlanPostVo masterPlanPostVo){

        log.info("MasterPlanController#beforehandScheduling,请求参数信息为masterPlanPostVo:{}", JsonUtils.toJsonString(masterPlanPostVo));

        MasterPlanAddDto masterPlanAddDto = MasterPlanMapper.INSTANCE.postVo2Dto(masterPlanPostVo);
        Boolean  beforehandSchedulingFlg = service.beforehandScheduling(masterPlanAddDto);
        return beforehandSchedulingFlg ? RestResult.success("排产成功") : RestResult.fail("排产失败");


    }



    /**
     * 查询甘特图
     *
     * @param queryMasterPlanVo 查询主计划vo
     * @return {@link RestResult }<{@link JSONObject }>
     * @author lifuhao
     * @date 2024/05/26 17:06:30
     */
    @PostMapping("/ganttChart")
    @Operation(summary = "主计划甘特图")
    public RestResult<JSONArray> queryGanttChart(@RequestBody @Valid MasterPlanQueryVo queryMasterPlanVo) {

        //1、信息转换处理
        MasterPlanQueryDto queryMasterPlanDto = MasterPlanMapper.INSTANCE.queryVo2Dto(queryMasterPlanVo);

        //2、查询处理
        JSONArray ganttChartJson = service.queryGanttChart(queryMasterPlanDto);

        return RestResult.success(ganttChartJson);
    }


    /**
     * 订单甘特图
     *
     * @param queryMasterPlanVo 查询主计划vo
     * @return {@link RestResult }<{@link JSONObject }>
     * @author lifuhao
     * @date 2024/05/29 10:08:02
     */
    @PostMapping("/orderGanttChart")
    @Operation(summary = "订单甘特图")
    public RestResult<JSONArray> orderGanttChart(@RequestBody @Valid MasterPlanQueryVo queryMasterPlanVo) {

        //1、信息转换处理
        MasterPlanQueryDto queryMasterPlanDto = MasterPlanMapper.INSTANCE.queryVo2Dto(queryMasterPlanVo);

        //2、查询处理
        JSONArray ganttChartJson = service.orderGanttChart(queryMasterPlanDto);

        return RestResult.success(ganttChartJson);
    }


    /**
     * 按条件查询订单计划分配明细数量
     * @param masterPlanQueryVo
     * @return
     */
    @PostMapping("/queryAllocationData")
    @Operation(summary = "按条件查询订单计划分配明细数量")
    public RestResult<List<MasterPlanIAllocationVo>> queryAllocationData(@RequestBody MasterPlanQueryVo masterPlanQueryVo){
        MasterPlanQueryDto masterPlanQueryDto = MasterPlanMapper.INSTANCE.queryVo2Dto(masterPlanQueryVo);

        return service.queryAllocationData(masterPlanQueryDto);

    }


    /**
     * 保存当前待排订单的分配数据
     * @param
     * @return
     */
    @PostMapping("/saveAllocationData")
    @RepeatSubmit
    @Operation(summary = "保存当前待排订单的分配数据")
    public RestResult<String> saveAllocationData(@RequestBody List<MasterPlanItemPostVo> postItemList){
        Boolean aBoolean = service.saveAllocationData(postItemList);
        return aBoolean ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }



    /**
     * 查询新产线分配数据
     * @param
     * @return
     */
    @PostMapping("/queryNewLineAllocation")
    @Operation(summary = "查询新产线分配数据")
    public RestResult<List<ObjectNode>> queryNewLineAllocation(@RequestBody MasterPlanQueryVo masterPlanQueryVo ){

        MasterPlanQueryDto masterPlanQueryDto = MasterPlanMapper.INSTANCE.queryVo2Dto(masterPlanQueryVo);


        return RestResult.success(service.queryNewLineAllocation(masterPlanQueryDto));

    }


    @PostMapping("/fixHistoryData")
    @Operation(summary = "修复历史数据")
    public RestResult<String> fixHistoryData(){
        List<TeamPositioning> teamPositioningList = teamPositioningBiz.queryList(TeamPositioningQueryDto.builder().build());
        List<TeamPositioning> updateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(teamPositioningList)) {
            List<TeamPositioning> fixDataList = teamPositioningList.stream().filter(i -> StrUtil.isBlank(i.getLineCode())).toList();
            if (CollUtil.isNotEmpty(fixDataList)) {
                List<String> lineIdList = fixDataList.stream().map(TeamPositioning::getLineId).distinct().toList();
                List<HangerLineViewDto> hangerList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
                Map<String, HangerLineViewDto> lineMap = null;
                if (CollUtil.isNotEmpty(hangerList)) {
                    lineMap = hangerList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
                }
                for (TeamPositioning teamPositioning : fixDataList) {
                    if (CollUtil.isNotEmpty(lineMap) && lineMap.containsKey(teamPositioning.getLineId())) {
                        HangerLineViewDto hangerLineViewDto = lineMap.get(teamPositioning.getLineId());
                        teamPositioning.setLineCode(hangerLineViewDto.getLineCode());
                        updateList.add(teamPositioning);
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(updateList)) {
            teamPositioningBiz.updateBatchById(updateList);
        }
        return RestResult.success("修复成功");
    }


    /**
     * 导入主计划
     */
    @PostMapping("/importMasterPlan")
    @Operation(summary = "导入主计划")
    @RepeatSubmit
    public RestResult<String> importMasterPlan(@Valid MultipartFile file) {

        service.importMasterPlan(file);

        return RestResult.success("导入成功");
    }


    /**
     * 导入主计划
     */
    @PostMapping("/updateLastData")
    @Operation(summary = "更新主计划最新的值数据")
    @RepeatSubmit
    public RestResult<String> updateLastData(@RequestBody MasterPlanPutVo masterPlanPutVo) {

        service.updateLastData(masterPlanPutVo.getIdList());

        return RestResult.success("更新成功");
    }

    /**
     *  班组分配数量调整
     */
//    @PostMapping("/updateItemTeamAllocation")
//    @Operation(summary = "班组分配数量调整")
//    public RestResult<String> updateItemTeamAllocation(@RequestBody @Valid MasterPlanItemPutVo masterPlanItemPutVo) {
//
//        Boolean aBoolean = service.updateItemTeamAllocation(masterPlanItemPutVo);
//
//        return aBoolean ? RestResult.success("调整成功") : RestResult.fail("调整失败");
//    }

    /**
     * 计划提醒
     */
    @PostMapping("/queryItemRemind")
    @Operation(summary = "查询主计划提醒设置")
    public RestResult<List<JSONObject>> queryItemRemind(@RequestBody @Valid  MasterPlanQueryVo masterPlanQueryVo) {
        return  RestResult.success(service.queryItemRemind(masterPlanQueryVo));
    }
}
