package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.crop.biz.InstructFormAllocationBiz;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.InstructFormAllocationService;
import com.cnatii.mom.crop.vo.input.CropInstructFormPostVo;
import com.cnatii.mom.crop.vo.input.CropObject;
import com.cnatii.mom.crop.vo.output.InstructFormAllocationGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormRelationGetVo;
import com.cnatii.mom.crop.vo.output.InstructSpreaderGetVo;
import com.cnatii.mom.crop.vo.query.CropInstructFormQueryVo;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪任务单分配表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-allocation")
@Tag(name = "裁剪任务单分配表")
public class InstructFormAllocationController {

    private final InstructFormAllocationBiz biz;
    private final InstructFormAllocationService service;

    @Autowired(required = false)
    public InstructFormAllocationController(InstructFormAllocationBiz biz, InstructFormAllocationService service) {
        this.biz = biz;
        this.service = service;
    }


    @PostMapping("/allocation")
    @Operation(summary = "裁剪分配")
    @RepeatSubmit
    public RestResult<String> allocation(@RequestBody @Valid CropObject cropObject) {
        log.info("CropCropInstructFormController#update,请求参数信息为cropInstructFormPostPartCodeVoList:{}", JsonUtils.toJsonString(cropObject));

        List<CropInstructFormPostVo> cropInstructFormPostVoListNew = cropObject.getCropinstructformpost();
        List<CropInstructFormAddDto> cropInstructFormAddDtoListLast = InstructFormMapper.INSTANCE.postVo2Dto(cropInstructFormPostVoListNew);

        if (StringUtils.isNotBlank(cropObject.getSpreaderId())) {
            List<String> cropTimeList = new ArrayList<>();
            if (CollUtil.isNotEmpty(cropObject.getCropTimeList())){
                cropTimeList = cropObject.getCropTimeList();
            }
            List<String> spreaderTimeList = new ArrayList<>();
            if (CollUtil.isNotEmpty(cropObject.getSpreaderTimeList())){
                spreaderTimeList = cropObject.getSpreaderTimeList();
            }
            List<String> finalCropTimeList = cropTimeList;
            List<String> finalSpreaderTimeList = spreaderTimeList;
            cropInstructFormAddDtoListLast.forEach(f -> {
                f.setSpreaderId(cropObject.getSpreaderId());
                f.setCropTimeList(finalCropTimeList);
                f.setSpreaderTimeList(finalSpreaderTimeList);
            });
        }


        Boolean updateFlg = service.allocation(cropInstructFormAddDtoListLast,cropObject.getMergeInstructformAllStatus());

        return updateFlg ? RestResult.success("分配成功") : RestResult.fail("分配失败");
    }


    /**
     * 查询裁剪指令单列表所有的绑定拉布机裁剪单列表信息
     *
     * @return 查询裁剪指令单列表所有的绑定拉布机裁剪单列表信息
     */
    @PostMapping("/pad/queryListSpreader")
    @Operation(summary = "查询裁剪任务单列表---所有的绑定拉布机裁剪单列表信息")
    public RestResult<List<InstructSpreaderGetVo>> queryListSpreader(@RequestBody @Valid CropInstructFormQueryVo cropInstructFormQueryVo) {
        log.info("CropInstructFormController#queryListSpreader #cropInstructFormPostVo：{}", JSONUtil.toJsonStr(cropInstructFormQueryVo));

        CropInstructFormQueryDto cropInstructFormQueryDto = InstructFormMapper.INSTANCE.queryVo2Dto(cropInstructFormQueryVo);
        //3、查询处理
        List<InstructSpreaderGetVo> instructSpreaderGetVoList = service.queryListSpreader(cropInstructFormQueryDto);

        return RestResult.success(instructSpreaderGetVoList);
    }


    @PostMapping("/pad/queryListRecordSpreader")
    @Operation(summary = "查询裁剪任务记录表---> 部分完成、已完成(查询拉布记录)")
    public RestResult<List<InstructSpreaderGetVo>> queryListRecordSpreader(@RequestBody CropInstructFormQueryVo cropInstructFormQueryVo) {
        log.info("CropInstructFormController#queryListSpreader #cropInstructFormPostVo：{}", JSONUtil.toJsonStr(cropInstructFormQueryVo));

        CropInstructFormQueryDto cropInstructFormQueryDto = InstructFormMapper.INSTANCE.queryVo2Dto(cropInstructFormQueryVo);
        //3、查询处理
        PageInfo<InstructSpreaderGetVo> pageInfo = service.queryListRecordSpreaderPage(cropInstructFormQueryDto);

        List<InstructSpreaderGetVo> infoList = new ArrayList<>();
        if (pageInfo != null) {
            infoList = pageInfo.getList();
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(infoList, page);
    }


    /**
     * 分页查询裁剪指令单列表
     *
     * @param queryCropCropInstructFormVo 查询裁剪指令单vo
     * @return 裁剪指令单列表
     */
    @PostMapping("/page")
    @Operation(summary = "裁剪任务已分配、菲票打印页面")
    public RestResult<List<InstructFormAllocationGetVo>> queryPage(@RequestBody @Valid CropInstructFormQueryVo queryCropCropInstructFormVo) {
        //处理时间
        if (queryCropCropInstructFormVo.getCropRealityStartDate() != null) {
            queryCropCropInstructFormVo.setCropRealityStartTime(queryCropCropInstructFormVo.getCropRealityStartDate().atTime(0, 0));
        }
        if (queryCropCropInstructFormVo.getCropRealityEndDate() != null) {
            queryCropCropInstructFormVo.setCropRealityEndTime(queryCropCropInstructFormVo.getCropRealityEndDate().plusDays(1).atTime(0, 0));
        }
        if (queryCropCropInstructFormVo.getSpreaderRealityStartDate() != null) {
            queryCropCropInstructFormVo.setSpreaderRealityStartTime(queryCropCropInstructFormVo.getSpreaderRealityStartDate().atTime(0, 0));
        }
        if (queryCropCropInstructFormVo.getSpreaderRealityEndDate() != null) {
            queryCropCropInstructFormVo.setSpreaderRealityEndTime(queryCropCropInstructFormVo.getSpreaderRealityEndDate().plusDays(1).atTime(0, 0));
        }

        //1、信息转换处理
        CropInstructFormQueryDto queryCropCropInstructFormDto = InstructFormMapper.INSTANCE.queryVo2Dto(queryCropCropInstructFormVo);
        // PC获取的是已分配班组的裁剪任务
        queryCropCropInstructFormDto.setIsClassMete(Boolean.TRUE);

        return service.queryListPageList(queryCropCropInstructFormDto);


    }


    /**
     * 查询拉布机裁剪报表
     * @return
     */
    @PostMapping("/querySpreaderReport")
    @Operation(summary = "查询拉布机裁剪报表")
    public RestResult<List<JSONObject>> querySpreaderReport(@RequestBody String param){
        return RestResult.success(service.querySpreaderReport());
    }


    /**
     * 查询拉布机裁剪报表
     * @return
     * {
     *     "spreaderCode":"拉布机编号"
     *     "waitSpreadeStatus":"等待状态 0:等待拉布 1-进行中"
     * }
     */
    @PostMapping("/querySpreaderReportDetail")
    @Operation(summary = "查询拉布机裁剪报表")
    public RestResult<List<JSONObject>> querySpreaderReportDetail(@RequestBody String param){
        return RestResult.success(service.querySpreaderReportDetail(param));
    }





    @PostMapping({"/queryList/fenbaoBySameParam"})
    @Operation(summary = "获取同款同裁次的分包报工")
    public RestResult<List<InstructFormRelationGetVo>> fenbaoBySameParam(@RequestBody InstructFormRelationQueryVo queryVo) {
        //1、查询处理
        InstructFormRelationQueryDto instructFormRelationQueryDto = InstructFormRelationMapper.INSTANCE.queryVo2Dto(queryVo);
        List<InstructFormRelationViewDto> instructFormRelationViewDtos = service.fenbaoBySameParam(instructFormRelationQueryDto);
        List<InstructFormRelationGetVo> relationGetVoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormRelationViewDtos)) {
            relationGetVoList = InstructFormRelationMapper.INSTANCE.viewDtoList2Vo(instructFormRelationViewDtos);
        }

        return RestResult.success(relationGetVoList);
    }
}
