package com.cnatii.mom.crop.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.client.ProductBiweeklyPlanItemClient;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.InstructFormPrintService;
import com.cnatii.mom.crop.vo.output.InstructFormPrintGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormRelationGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormPrintQueryVo;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪指令单打印记录 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/instruct-form-print")
@Tag(name = "APP-裁剪指令单打印记录")
public class OutInstructFormPrintController {

    private final InstructFormPrintService instructFormPrintService;
    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;

    @Autowired(required = false)
    public OutInstructFormPrintController(InstructFormPrintService instructFormPrintService) {
        this.instructFormPrintService = instructFormPrintService;
    }

    /**
     * 根据id条件查询包次返回包含小包信息
     *
     * @param id 根据id条件查询包次返回包含小包信息
     * @return 询包次返回包含小包信息
     */
    @GetMapping({"/queryListMinCode/{id}"})
    @Operation(summary = "根据id条件查询包次返回包含小包信息")
    public RestResult<List<InstructFormPrintGetVo>> queryListMinCode(@PathVariable String id) {
        //1、查询处理
        List<InstructFormPrintViewDto> instructFormPrintViewDto = instructFormPrintService.queryListMinCodeNew(id);
//        List<InstructFormPrintViewDto> instructFormPrintViewDto = instructFormPrintService.queryListMinCode(id);
        if (instructFormPrintViewDto == null) {
            return RestResult.success(null);
        }

        List<InstructFormPrintGetVo> instructFormPrintGetVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(instructFormPrintViewDto);

        instructFormPrintGetVoList.stream().forEach(instructFormPrintGetVo -> {
            if (CropPrintType.MAX.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMaxCode(ScanCodeType.DB.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.MIN.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMinCode(ScanCodeType.FP.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setJbCode(ScanCodeType.JB.getCode() + instructFormPrintGetVo.getId());
            }
        });

        return RestResult.success(instructFormPrintGetVoList);
    }

    @PostMapping({"/queryPrintPartList"})
    @Operation(summary = "根据id条件查询包次返回包含小包信息")
    public RestResult<List<InstructFormPrintGetVo>> queryPrintPartList(@RequestBody @Valid InstructFormPrintQueryVo queryInstructFormPrintVo) {

        InstructFormPrintQueryDto printQueryDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintVo);


        //1、查询处理
        List<InstructFormPrintViewDto> instructFormPrintViewDto = instructFormPrintService.queryPrintPartList(printQueryDto);
//        List<InstructFormPrintViewDto> instructFormPrintViewDto = instructFormPrintService.queryListMinCode(id);
        if (instructFormPrintViewDto == null) {
            return RestResult.success(null);
        }

        List<InstructFormPrintGetVo> instructFormPrintGetVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(instructFormPrintViewDto);

        instructFormPrintGetVoList.stream().forEach(instructFormPrintGetVo -> {
            //大包后面可能不需要了，删除了
            if (CropPrintType.MAX.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMaxCode(ScanCodeType.DB.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.MIN.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMinCode(ScanCodeType.FP.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setJbCode(ScanCodeType.JB.getCode() + instructFormPrintGetVo.getId());
            }
        });

        return RestResult.success(instructFormPrintGetVoList);
    }

//    @PostMapping({"/queryDispatchPrintPartList"})
//    @Operation(summary = "查询外发包数据")
//    public RestResult<List<InstructFormPrintGetVo>> queryDispatchPrintPartList(@RequestBody @Valid InstructFormPrintQueryVo queryInstructFormPrintVo) {
//
//        InstructFormPrintQueryDto printQueryDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintVo);
//
//        //1、查询处理
//        List<InstructFormPrintViewDto> instructFormPrintViewDto = instructFormPrintService.queryPrintPartList(printQueryDto);
////        List<InstructFormPrintViewDto> instructFormPrintViewDto = instructFormPrintService.queryListMinCode(id);
//        if (instructFormPrintViewDto == null) {
//            return RestResult.success(null);
//        }
//
//        List<InstructFormPrintGetVo> instructFormPrintGetVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(instructFormPrintViewDto);
//
//        instructFormPrintGetVoList.stream().forEach(instructFormPrintGetVo -> {
//            //大包后面可能不需要了，删除了
//            if (CropPrintType.MAX.getValue().equals(instructFormPrintGetVo.getPrintType())) {
//                instructFormPrintGetVo.setMaxCode(ScanCodeType.DB.getCode() + instructFormPrintGetVo.getId());
//            }
//            if (CropPrintType.MIN.getValue().equals(instructFormPrintGetVo.getPrintType())) {
//                instructFormPrintGetVo.setMinCode(ScanCodeType.FP.getCode() + instructFormPrintGetVo.getId());
//            }
//            if (CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
//                instructFormPrintGetVo.setJbCode(ScanCodeType.JB.getCode() + instructFormPrintGetVo.getId());
//            }
//        });
//
//        return RestResult.success(instructFormPrintGetVoList);
//    }



    @PostMapping({"/queryList/fenbaoByParam"})
    @Operation(summary = "APP-分包报工-(新接口，根据查询条件查询)")
    public RestResult<List<InstructFormRelationGetVo>> queryListFenbaoByParam(@RequestBody InstructFormRelationQueryVo queryVo) {
        //1、查询处理
        InstructFormRelationQueryDto instructFormRelationQueryDto = InstructFormRelationMapper.INSTANCE.queryVo2Dto(queryVo);
//        List<InstructFormRelationViewDto> list = instructFormPrintService.queryListFenbao(instructFormRelationQueryDto);
        PageInfo<InstructFormRelationViewDto> pageInfo = instructFormPrintService.queryListFenbao(instructFormRelationQueryDto);
        List<InstructFormRelationGetVo> relationGetVoList = new ArrayList<>();
        if (pageInfo != null) {
            relationGetVoList = InstructFormRelationMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(relationGetVoList, page);
    }

    @PostMapping({"/queryList/queryCropPopUpPrompt"})
    @Operation(summary = "APP-分包报工-(新接口，根据查询条件查询) 弹出提示")
    public RestResult<ObjectNode> queryCropPopUpPrompt(@RequestBody InstructFormRelationQueryVo queryVo) {
        //1、查询处理
        InstructFormRelationQueryDto instructFormRelationQueryDto = InstructFormRelationMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(instructFormPrintService.queryCropPopUpPrompt(instructFormRelationQueryDto));
    }

    @PostMapping({"/queryList/fenbaoBySameParam"})
    @Operation(summary = "获取同款同裁次的分包报工")
    public RestResult<List<InstructFormRelationGetVo>> fenbaoBySameParam(@RequestBody InstructFormRelationQueryVo queryVo) {
        //1、查询处理
        InstructFormRelationQueryDto instructFormRelationQueryDto = InstructFormRelationMapper.INSTANCE.queryVo2Dto(queryVo);
        List<InstructFormRelationViewDto> instructFormRelationViewDtos = instructFormPrintService.fenbaoBySameParam(instructFormRelationQueryDto);
        List<InstructFormRelationGetVo> relationGetVoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormRelationViewDtos)) {
            relationGetVoList = InstructFormRelationMapper.INSTANCE.viewDtoList2Vo(instructFormRelationViewDtos);
        }

        return RestResult.success(relationGetVoList);
    }

    /**
     * 查询裁剪指令单打印记录详情
     *
     * @param id 裁剪指令单打印记录ID
     * @return 裁剪指令单打印记录信息
     */
    @GetMapping({"/queryById/{id}"})
    @Operation(summary = "根据裁剪指令单打印记录ID查询裁剪指令单打印记录详情")
    public RestResult<InstructFormPrintGetVo> queryById(@PathVariable String id) {
        //1、查询处理
        InstructFormPrintViewDto instructFormPrintViewDto = instructFormPrintService.queryById(id);
        if (instructFormPrintViewDto == null) {
            return RestResult.success(null);
        }

        InstructFormPrintGetVo getInstructFormPrintVo = InstructFormPrintMapper.INSTANCE.viewDto2Vo(instructFormPrintViewDto);
        if (CropPrintType.MAX.getValue().equals(getInstructFormPrintVo.getPrintType())) {
            getInstructFormPrintVo.setMaxCode(ScanCodeType.DB.getCode() + getInstructFormPrintVo.getId());
        }
        if (CropPrintType.MIN.getValue().equals(getInstructFormPrintVo.getPrintType())) {
            getInstructFormPrintVo.setMinCode(ScanCodeType.FP.getCode() + getInstructFormPrintVo.getId());
        }
        if (CropPrintType.CLOTH_PRINT.getValue().equals(getInstructFormPrintVo.getPrintType())) {
            getInstructFormPrintVo.setJbCode(ScanCodeType.JB.getCode() + getInstructFormPrintVo.getId());
        }
        //查询吊挂小组
        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder()
                .eqArticleNo(getInstructFormPrintVo.getArticleNo())
                .serialNumber(getInstructFormPrintVo.getNextId())
                .build());
        if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtos)) {
            BiweeklyPlanItemViewDto biweeklyPlanItemViewDto = biweeklyPlanItemViewDtos.get(0);
            getInstructFormPrintVo.setHangerLineCode(biweeklyPlanItemViewDto.getHangerLineCode());
            getInstructFormPrintVo.setHangerLineName(biweeklyPlanItemViewDto.getHangerLineName());
            getInstructFormPrintVo.setHangerLineId(biweeklyPlanItemViewDto.getHangerLineId());

            getInstructFormPrintVo.setDeptId(biweeklyPlanItemViewDto.getDeptId());
            getInstructFormPrintVo.setDeptName(biweeklyPlanItemViewDto.getDeptName());
        }
        return RestResult.success(getInstructFormPrintVo);
    }


    /**
     * APP-裁剪指令单打印记录-分页查询菲票
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link InstructFormPrintGetVo }>>
     * @author lifuhao
     * @date 2025/07/08 17:06:24
     */
    @PostMapping({"/page"})
    @Operation(summary = "APP-裁剪指令单打印记录-分页查询菲票")
    public RestResult<List<InstructFormPrintGetVo>> page(@RequestBody InstructFormPrintQueryVo queryVo) {
        //1、查询处理
        InstructFormPrintQueryDto queryDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<InstructFormPrintViewDto> pageInfo = instructFormPrintService.page(queryDto);
        List<InstructFormPrintGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}
