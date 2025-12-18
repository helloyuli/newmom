package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InstructBindAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailSerialAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.enums.crop.CropStatus;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.cnatii.mom.crop.mapper.InstructBindDetailMapper;
import com.cnatii.mom.crop.mapper.InstructBindDetailSerialMapper;
import com.cnatii.mom.crop.mapper.InstructBindMapper;
import com.cnatii.mom.crop.service.InstructBindService;
import com.cnatii.mom.crop.vo.input.*;
import com.cnatii.mom.crop.vo.output.BindMeasureQualityVo;
import com.cnatii.mom.crop.vo.query.InstructBindQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定记录 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-bind")
@Tag(name = "裁剪拉布菲票B布种绑定记录")
public class InstructBindController {

    private final InstructBindBiz biz;

    private final InstructBindService service;

    private final ReportRecordClient reportRecordClient;

    private final CropInstructFormBiz cropInstructFormBiz;

    private final BedDetailBiz bedDetailBiz;

    private final InstructFormPrintBiz instructFormPrintBiz;

    private final InstructFormAllocationBiz instructFormAllocationBiz;

    private final InstructSpreaderDetailBiz instructSpreaderDetailBiz;

    @Autowired(required = false)
    public InstructBindController(InstructBindBiz biz, InstructBindService service, ReportRecordClient reportRecordClient, CropInstructFormBiz cropInstructFormBiz, BedDetailBiz bedDetailBiz, InstructFormPrintBiz instructFormPrintBiz, InstructFormAllocationBiz instructFormAllocationBiz, InstructSpreaderDetailBiz instructSpreaderDetailBiz) {
        this.biz = biz;
        this.service = service;
        this.reportRecordClient = reportRecordClient;
        this.cropInstructFormBiz = cropInstructFormBiz;
        this.bedDetailBiz = bedDetailBiz;
        this.instructFormPrintBiz = instructFormPrintBiz;
        this.instructFormAllocationBiz = instructFormAllocationBiz;
        this.instructSpreaderDetailBiz = instructSpreaderDetailBiz;
    }




    @PostMapping("/createPrint")
//    @PostMapping("/createPrintV2")
    @Operation(summary = "生成菲票接口-新")
    @RepeatSubmit
    public RestResult<String> createPrintV2(@RequestBody @Valid InstructBindNewPostVo postInstructBindVo) {

        // 1、新增处理

        InstructBindAddDto addDto = InstructBindMapper.INSTANCE.postNewVo2Dto(postInstructBindVo);

        //数据转换
        List<InstructBindDetailPostVo> instructBindDetailPostVoList = postInstructBindVo.getInstructBindDetailPostVoList();
        if (CollUtil.isNotEmpty(instructBindDetailPostVoList)){

            List<InstructBindDetailAddDto> instructBindDetailAddDtoList = new ArrayList<>(instructBindDetailPostVoList.size());
            instructBindDetailPostVoList.forEach(f -> {
                InstructBindDetailAddDto bindDetailAddDto = InstructBindDetailMapper.INSTANCE.postVo2Dto(f);
                List<InstructBindDetailSerialAddDto> instructBindDetailSerialAddDtoList = InstructBindDetailSerialMapper.INSTANCE.postVo2Dto(f.getInstructBindDetailSerialPostVoList());
                bindDetailAddDto.setInstructBindDetailSerialAddDtoList(instructBindDetailSerialAddDtoList);
                instructBindDetailAddDtoList.add(bindDetailAddDto);
            });
            addDto.setInstructBindDetailAddDtoList(instructBindDetailAddDtoList);

        }

        //保存数据
        Boolean addFlg = service.createPrintV2(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     *  创建补裁菲票接口
     *
     * @param postInstructBindVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/createRestockPrint")
    @Operation(summary = "生成补裁菲票接口")
    @RepeatSubmit
    public RestResult<String> createRestockPrint(@RequestBody @Valid InstructBindNewPostVo postInstructBindVo) {
        log.info("InstructBindController#createRestockPrint,请求参数信息为postInstructBindVo:{}", postInstructBindVo);
        // 1、新增处理
        InstructBindAddDto addDto = InstructBindMapper.INSTANCE.postNewVo2Dto(postInstructBindVo);
        addDto.setInstructBindDetailAddDtoList(InstructBindDetailMapper.INSTANCE.postVo2Dto(postInstructBindVo.getInstructBindDetailPostVoList()));

        //保存数据
        Boolean addFlg = service.createRestockPrint(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 删除分包报工记录
     *
     * @param deleteInfoVo 删除分包报工记录
     * @return 删除结果
     */
    @DeleteMapping("/fenBaoReportDelete")
    @Operation(summary = "删除分包报工记录")
    public RestResult<String> fenBaoReportDelete(@Parameter(description = "裁剪任务单主键") @RequestBody DeleteInfoVo deleteInfoVo) {
        log.info("InstructBindController#delete,请求参数信息为deleteInfoVo:{}", deleteInfoVo);
        Boolean deleteFlg = false;

//        //跟老接口数据做兼容
//        //这里做兼容,从裁剪任务分配列表进来的数据直接查询任务分配，查询不到才查任务
//        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(deleteInfoVo.getInstructFormId());
//        if (ObjectUtil.isNotEmpty(formAllocation)){
//            deleteInfoVo.setInstructFormId(formAllocation.getInstructFormId());
//            deleteInfoVo.setCropInstructFormAllocationId(formAllocation.getId());
//        }

        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(deleteInfoVo.getCropInstructFormAllocationId());
//
//        //查询指令单下面全部数据
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build());
//        List<InstructFormAllocation> formAllocations = List.of(formAllocation);


        //这边删除还好是以菲票id为主
        List<InstructFormPrint>  instructFormPrintList = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().instructFormIdList(formAllocations.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList()).bedNumber(deleteInfoVo.getBedNum()).build());
        List<ReportRecordViewDto> reportRecordViewDtoList = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(instructFormPrintList)) {
            instructFormPrintList.stream().forEach(instructFormPrint -> {
                List<ReportRecordViewDto> rt =reportRecordClient.queryList(ReportRecordQueryDto.builder().reportType(InspectTypeEnum.FB.getCode()).articleNo(instructFormPrint.getArticleNo()).printId(instructFormPrint.getId()).measures(instructFormPrint.getMeasures())/*.processLibName("分包报工")*/.build());
                if (CollectionUtil.isNotEmpty(rt)){
                    reportRecordViewDtoList.addAll(rt);
                }
            });

            List<String> ids = reportRecordViewDtoList.stream().map(ReportRecordViewDto::getId).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(reportRecordViewDtoList)) {
                deleteFlg = reportRecordClient.batchDelete(ids);
            }
        }

        return deleteFlg ? RestResult.success("删除分包报工记录成功") : RestResult.fail("删除分包报工记录失败");

    }



    /**
     * 删除分包报工记录
     *
     * @param deleteInfoVo 删除分包报工记录
     * @return 删除结果
     */
    @DeleteMapping("/cropReportDelete")
    @Operation(summary = "删除裁剪报工记录")
    public RestResult<String> cropReportDelete(@Parameter(description = "裁剪任务单主键") @RequestBody DeleteInfoVo deleteInfoVo) {
        log.info("InstructBindController#delete,请求参数信息为deleteInfoVo:{}", deleteInfoVo);


        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(deleteInfoVo.getCropInstructFormAllocationId());

        //查询指令单下面全部数据
        List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto.builder().cropInstructFormAllId(formAllocation.getCropInstructFormAllId()).build());
//        List<InstructFormAllocation> formAllocations = List.of(formAllocation);

        List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder().cropInstructFormAllocationIdList(formAllocations.stream().map(InstructFormAllocation::getId).toList()).bedNum(deleteInfoVo.getBedNum()).build());
        if (CollUtil.isNotEmpty(instructSpreaderDetails)){
            throw new ServiceException("裁剪任务单下有未完成拉布任务，请先删除拉布");
        }


        UpdateWrapper<InstructFormAllocation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("crop_status", CropStatus.WAITCROP.getValue().byteValue());
        updateWrapper.set("crop_reality_start_time", null);
        updateWrapper.set("crop_reality_end_time", null);
        updateWrapper.in("id", formAllocations.stream().map(InstructFormAllocation::getId).toList());
//        updateWrapper.eq("id", formAllocations.stream().map(InstructFormAllocation::getId).toList());
        boolean upFlag = instructFormAllocationBiz.update(updateWrapper);

        return upFlag  ? RestResult.success("删除裁剪报工成功") : RestResult.fail("删除裁剪报工失败");


    }


        /**
     * 根据条件查询裁剪拉布菲票B布种绑定待绑定的顺序号列表（不分页）
     *
     * @param queryInstructBindVo 根据条件查询裁剪拉布菲票B布种绑定待绑定的顺序号列表
     * @return 根据条件查询裁剪拉布菲票B布种绑定待绑定的顺序号列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪拉布菲票B布种绑定待绑定的顺序号列表")
    public RestResult<BindMeasureQualityVo> queryList(@RequestBody @Valid InstructBindQueryVo queryInstructBindVo) {
        log.info("InstructBindController#queryList,请求参数信息为queryInstructBindVo:{}", JsonUtils.toJsonString(queryInstructBindVo));

        //1、信息转换处理
        InstructBindQueryDto queryInstructBindDto = InstructBindMapper.INSTANCE.queryVo2Dto(queryInstructBindVo);

        //2、查询处理
        BindMeasureQualityVo bindMeasureQualityVo = service.queryList(queryInstructBindDto);

        return RestResult.success(bindMeasureQualityVo);
    }



}
