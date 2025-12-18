package com.cnatii.mom.crop.controller;

import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.crop.biz.InstructFormMarkerPropBiz;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.mapper.InstructFormBedMapper;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.InstructFormMarkerPropMapper;
import com.cnatii.mom.crop.service.InstructFormBedService;
import com.cnatii.mom.crop.service.InstructFormMarkerPropService;
import com.cnatii.mom.crop.vo.input.*;
import com.cnatii.mom.crop.vo.output.CropPlanTimesGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetNewVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormMarkerPropGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedQueryVo;
import com.cnatii.mom.crop.vo.query.InstructFormMarkerPropQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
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
 * 裁剪任务主表(布种) 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-marker-prop")
@Tag(name = "裁剪任务主表(布种)")
public class InstructFormMarkerPropController {

    private final InstructFormMarkerPropBiz biz;
    private final InstructFormMarkerPropService service;
    private final InstructFormBedService bedService;

    @Autowired(required = false)
    public InstructFormMarkerPropController(InstructFormMarkerPropBiz biz, InstructFormMarkerPropService service, InstructFormBedService bedService) {
        this.biz = biz;
        this.service = service;
        this.bedService = bedService;
    }

    @PostMapping("/queryDeptAllocatedPage")
    @Operation(summary = "查询任务分配列表(allocatedStatus:分配状态(0-待分配|1-已分配))")
    public RestResult<List<InstructFormMarkerPropGetVo>> queryDeptAllocatedPage(@RequestBody @Valid InstructFormMarkerPropQueryVo queryVo) {
        //1、信息转换处理
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        if (queryDto.getIsClassMete() == null){
            queryDto.setIsClassMete(Boolean.TRUE);
        }
        //2、查询处理
        PageInfo<InstructFormMarkerPropViewDto> pageInfo = service.queryDeptAllocatedPage(queryDto);
        return getListRestResult(pageInfo);
    }

    @PostMapping("/queryAllocatedPage")
    @Operation(summary = "查询任务分配列表(allocatedStatus:分配状态(0-待分配|1-已分配))")
    public RestResult<List<InstructFormMarkerPropGetVo>> queryAllocatedPage(@RequestBody @Valid InstructFormMarkerPropQueryVo queryVo) {
        //1、信息转换处理
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        if (queryDto.getIsClassMete() == null){
            queryDto.setIsClassMete(Boolean.TRUE);
        }
        //2、查询处理
        PageInfo<InstructFormMarkerPropViewDto> pageInfo = service.queryAllocatedPage(queryDto);
        return getListRestResult(pageInfo);
    }


    @PostMapping("/ticketPrintPage")
    @Operation(summary = "菲票列表(ticketPrintStatus:1-未打印 2-部分打印 3-全部打印)")
    public RestResult<List<InstructFormMarkerPropGetVo>> ticketPrintPage(@RequestBody @Valid InstructFormMarkerPropQueryVo queryVo) {
        //1、信息转换处理
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        //2、查询处理
        PageInfo<InstructFormMarkerPropViewDto> pageInfo = service.ticketPrintPage(queryDto);
        return getListRestResult(pageInfo);
    }


    @PostMapping("/allocation")
    @Operation(summary = "裁剪分配(兼容批量分配) ")
    @RepeatSubmit
    public RestResult<String> allocation(@RequestBody @Valid CropObject cropObject) {

        Boolean updateFlg = service.allocation(cropObject);

        return updateFlg ? RestResult.success("分配成功") : RestResult.fail("分配失败");
    }

    @PostMapping("/splitBedAllocation")
    @Operation(summary = "床次拆分任务分配")
    @RepeatSubmit
    public RestResult<String> splitBedAllocation(@RequestBody @Valid CropObject cropObject) {

        Boolean updateFlg = service.splitBedAllocation(cropObject);

        return updateFlg ? RestResult.success("拆分成功") : RestResult.fail("拆分失败");
    }

    @PostMapping("/deptAllocation")
    @Operation(summary = "班组分配(兼容批量分配) ")
    @RepeatSubmit
    public RestResult<String> deptAllocation(@RequestBody @Valid CropObject cropObject) {

        Boolean updateFlg = service.deptAllocation(cropObject);

        return updateFlg ? RestResult.success("分配成功") : RestResult.fail("分配失败");
    }

    @PostMapping("/confirmFormCrop")
    @Operation(summary = "确认裁剪")
    @RepeatSubmit
    public RestResult<String> confirmFormCrop(@RequestBody  InstructFormMarkerPropPutVo putVo) {
        InstructFormMarkerPropModifyDto modifyDto = InstructFormMarkerPropMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.confirmFormCrop(modifyDto);
        return updateFlg ? RestResult.success("确认裁剪成功") : RestResult.fail("确认裁剪失败");
    }

    @GetMapping("/queryWaitCropBed/{id}")
    @Operation(summary = "查询等待裁剪床次")
    public RestResult<List<InstructFormBedGetVo>> queryWaitCropBed(@PathVariable String id) {

        return RestResult.success(service.queryWaitCropBed(InstructFormMarkerPropQueryVo.builder().id(id).build()));
    }


    @PostMapping("/queryTaskTimes")
    @Operation(summary = "查询裁剪任务裁次")
    public RestResult<List<String>> queryTaskTimes(@RequestBody InstructFormMarkerPropQueryVo queryVo) {
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryTaskTimes(queryDto));
    }



    @PostMapping("/pad/queryListSpreader")
    @Operation(summary = "查询pad任务拉布数据")
    public RestResult<List<InstructFormMarkerPropGetVo>> queryListSpreader(@RequestBody @Valid InstructFormMarkerPropQueryVo queryVo) {
        //1、信息转换处理
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        if (queryDto.getIsClassMete() == null){
            queryDto.setIsClassMete(Boolean.TRUE);
        }
        //2、查询处理
        PageInfo<InstructFormMarkerPropViewDto> pageInfo = service.queryListSpreader(queryDto);
        return getListRestResult(pageInfo);
    }
    @PostMapping("/pad/queryListRecordSpreader")
    @Operation(summary = "查询pad已完成拉布数据")
    public RestResult<List<InstructFormMarkerPropGetVo>> queryListRecordSpreader(@RequestBody @Valid InstructFormMarkerPropQueryVo queryVo) {
        //1、信息转换处理
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);
        if (queryDto.getIsClassMete() == null){
            queryDto.setIsClassMete(Boolean.TRUE);
        }
        //2、查询处理
        PageInfo<InstructFormMarkerPropViewDto> pageInfo = service.queryListRecordSpreader(queryDto);
        return getListRestResult(pageInfo);
    }


    @PostMapping("/queryBedNumPrint")
    @Operation(summary = "获取菲票床次打印计划数据")
    public RestResult<InstructFormBedGetNewVo> queryBedNumPrint(@RequestBody @Valid  InstructFormMarkerPropQueryVo queryVo) {
        InstructFormBedQueryDto formBedQueryDto = InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(queryVo.getId()).markerBedNum(queryVo.getMarkerBedNum()).build();
        return RestResult.success(bedService.queryBedNumPrint(formBedQueryDto));
    }

    @PostMapping("/queryBedArtileNo")
    @Operation(summary = "获取菲票床次货号颜色下拉数据")
    public RestResult<List<CommonSelectDto>> queryBedArtileNo(@RequestBody @Valid  InstructFormMarkerPropQueryVo queryVo) {
        InstructFormBedQueryDto formBedQueryDto = InstructFormBedQueryDto.builder().cropInstructFormMarkerPropId(queryVo.getId()).markerBedNum(queryVo.getMarkerBedNum()).build();
        return RestResult.success(bedService.queryBedArtileNo(formBedQueryDto));
    }


    @PostMapping("/createBedPrint")
    @Operation(summary = "生成菲票接口(按照任务主键+床次生成)")
    @RepeatSubmit
    public RestResult<String> createBedPrint(@RequestBody  InstructFormMarkerPropPutVo putVo) {

        InstructFormBedModifyDto formBedModifyDto = InstructFormBedModifyDto.builder().cropInstructFormMarkerPropId(putVo.getId()).markerBedNum(putVo.getMarkerBedNum()).build();
        return RestResult.success(bedService.createBedPrint(formBedModifyDto) ? "生成成功" : "生成失败");
    }

    @PostMapping("/resetDeletePrint")
    @Operation(summary = "重置菲票(删除)")
    public RestResult<String> resetDeletePrint(@RequestBody  InstructFormMarkerPropPutVo putVo) {

        InstructFormBedModifyDto formBedModifyDto = InstructFormBedModifyDto.builder().cropInstructFormMarkerPropId(putVo.getId()).markerBedNum(putVo.getMarkerBedNum()).build();
        return RestResult.success(bedService.resetDeletePrint(formBedModifyDto) ? "重置成功" : "重置失败");
    }


    /**
     * 根据裁剪任务主键更新拉布开始时间
     * @param putVo 更新vo
     * @return 根据裁剪任务更新拉布开始时间
     */
    @PostMapping("/pad/updateStartTime")
    @Operation(summary = "根据裁剪单主键更新拉布开始时间")
    public RestResult<String> updateStartTime(@RequestBody InstructFormMarkerPropPutVo putVo) {

        boolean updateFlg = service.updateStartTime(putVo);

        return updateFlg ? RestResult.success("更新时间成功") : RestResult.fail("更新时间失败");
    }



    @PostMapping("/pad/queryPartSpreader")
    @Operation(summary = "拉布-> 完工查询拉布中的数据")
    public RestResult<List<JSONObject>> queryPartSpreader(@RequestBody InstructFormBedQueryVo queryVo) {
        InstructFormBedQueryDto formBedQueryDto = InstructFormBedMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(bedService.queryPartSpreader(formBedQueryDto));
    }

    @PostMapping("/pad/completeBedSpreader")
    @Operation(summary = "拉布-> 完工床次拉布状态")
    public RestResult<String> completeBedSpreader(@RequestBody InstructFormBedPutVo putVo) {
        InstructFormBedModifyDto bedModifyDto = InstructFormBedMapper.INSTANCE.putVo2Dto(putVo);
        return RestResult.success(bedService.completeBedSpreader(bedModifyDto) ? "保存成功" : "保存失败");
    }

    @PostMapping("/queryPushRevokeList")
    @Operation(summary = "裁剪指令单查询裁剪任务推送列表")
    public RestResult<List<InstructFormMarkerPropGetVo>> queryPushRevokeList(@RequestBody InstructFormMarkerPropQueryVo queryVo) {
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.queryPushRevokeList(queryDto));
    }

    @PostMapping("/pushRevoke")
    @Operation(summary = "推送撤销")
    public RestResult<String> pushRevoke(@RequestBody InstructFormMarkerPropQueryVo queryVo) {
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.pushRevoke(queryDto) ? "推送撤销成功" : "推送撤销失败");
    }


    @PostMapping("/allocateRevoke")
    @Operation(summary = "任务分配撤销")
    public RestResult<String> allocateRevoke(@RequestBody InstructFormMarkerPropQueryVo queryVo) {
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.allocateRevoke(queryDto) ? "撤销成功" : "撤销失败");
    }

    @PostMapping("/mergeFormMarkerProp")
    @Operation(summary = "多色合裁-裁剪任务合并裁剪")
    public RestResult<String> mergeFormMarkerProp(@RequestBody InstructFormMarkerPropQueryVo queryVo) {
        InstructFormMarkerPropQueryDto queryDto = InstructFormMarkerPropMapper.INSTANCE.queryVo2Dto(queryVo);

        return RestResult.success(service.mergeFormMarkerProp(queryDto) ? "合裁成功" : "合裁失败");
    }


    /**
     * 公共返回方法
     * @param pageInfo
     * @return
     */
    private static RestResult<List<InstructFormMarkerPropGetVo>> getListRestResult(PageInfo<InstructFormMarkerPropViewDto> pageInfo) {
        List<InstructFormMarkerPropGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormMarkerPropMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
