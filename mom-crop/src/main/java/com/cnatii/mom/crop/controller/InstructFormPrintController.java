package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.client.ProductModelPartClient;
import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.InstructFormPrintMapper;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import com.cnatii.mom.crop.mapper.ModelPartMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.InstructFormPrintService;
import com.cnatii.mom.crop.vo.input.DeleteInfoVo;
import com.cnatii.mom.crop.vo.input.InstructFormPrintPutVo;
import com.cnatii.mom.crop.vo.output.*;
import com.cnatii.mom.crop.vo.query.InstructFormPrintQueryVo;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.cnatii.mom.crop.vo.query.ModelPartQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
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
 * 裁剪指令单打印记录 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-print")
@Tag(name = "裁剪指令单打印记录")
public class InstructFormPrintController {

    private final InstructFormPrintBiz biz;

    private final InstructFormPrintService instructFormPrintService;

    private final ProductModelPartClient productModelPartClient;

    private final InstructBindBiz instructBindBiz;

    private final InstructBindDetailBiz instructBindDetailBiz;

    private final InstructBindDetailSerialBiz instructBindDetailSerialBiz;

    private final ReportRecordClient reportRecordClient;

    private CropInstructFormBiz cropInstructFormBiz;

    private InstructFromAllBiz instructFromAllBiz;


    @Autowired(required = false)
    public InstructFormPrintController(CropInstructFormBiz cropInstructFormBiz,
                                       InstructBindBiz instructBindBiz,
                                       InstructBindDetailBiz instructBindDetailBiz,
                                       InstructBindDetailSerialBiz instructBindDetailSerialBiz,
                                       InstructFormPrintBiz biz,
                                       InstructFormPrintService instructFormPrintService,
                                       ProductModelPartClient productModelPartClient,
                                       ReportRecordClient reportRecordClient,
                                       InstructFromAllBiz instructFromAllBiz) {
        this.biz = biz;
        this.cropInstructFormBiz = cropInstructFormBiz;
        this.instructFormPrintService = instructFormPrintService;
        this.productModelPartClient = productModelPartClient;
        this.reportRecordClient = reportRecordClient;
        this.instructBindBiz = instructBindBiz;
        this.instructBindDetailBiz = instructBindDetailBiz;
        this.instructBindDetailSerialBiz = instructBindDetailSerialBiz;
        this.instructFromAllBiz = instructFromAllBiz;
    }


    /**
     * 删除菲票记录
     *
     * @param deleteInfoVo 删除菲票记录
     * @return 删除菲票记录
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除菲票记录")
    public RestResult<String> delete(@Parameter(description = "裁剪任务单主键") @RequestBody DeleteInfoVo deleteInfoVo) {
        log.info("OutInstructFormPrintController#add,deleteInfoVo:{}", deleteInfoVo);

        // 1、新增处理
        Boolean delBatch = instructFormPrintService.delete(deleteInfoVo);


        return delBatch ? RestResult.success("删除菲票记录成功") : RestResult.fail("删除菲票记录失败");
    }


    /**
     * 批量更新裁剪指令单打印次数
     *
     * @param instructFormPrintPutVoList 批量更新裁剪指令单打印次数
     * @return 更新结果
     */
    @PutMapping("/updatePrintNumberBatchByIds")
    @Operation(summary = "批量更新裁剪指令单打印次数")
    public RestResult<String> updatePrintNumberBatchByIds(@RequestBody @Valid List<InstructFormPrintPutVo> instructFormPrintPutVoList) {
        log.info("OutInstructFormPrintController#updatePrintNumberBatchByIds,请求参数信息为instructFormPrintPutVoList:{}", JsonUtils.toJsonString(instructFormPrintPutVoList));

        // 1、更新处理
        List<InstructFormPrintModifyDto> modifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVoList);


        Boolean updateFlg = instructFormPrintService.updatePrintNumberBatchByIds(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 裁片下拉
     *
     * @return 裁片下拉
     */
    @GetMapping("/optionsPart/{id}")
    @Operation(summary = "根据床次编码获取裁片下拉")
    public RestResult<List<ObjectNode>> optionsPart(@PathVariable String id) {
        log.info("CropCropInstructFormController#optionsPart：{}", id);

        List<ObjectNode> columnList = instructFormPrintService.listOptionsPartName(id);

        return RestResult.success(columnList);
    }


    /**
     * 裁顺序号下拉
     *
     * @return 裁顺序号下拉
     */
    @GetMapping("/optionsNextCode/{id}")
    @Operation(summary = "根据床次编码获取裁顺序号下拉")
    public RestResult<List<Column>> optionsNextCode(@PathVariable String id) {
        log.info("CropCropInstructFormController#optionsNextCode:{}", id);

        List<Column> columnList = instructFormPrintService.listOptionsNextCode(id);

        return RestResult.success(columnList);
    }

    @PostMapping("/optionsNextId")
    @Operation(summary = "裁顺序号下拉按床次id")
    public RestResult<List<Column>> optionsNextId(@RequestBody InstructFormPrintQueryVo instructFormPrintQueryVo) {
        log.info("CropCropInstructFormController#optionsNextCode:{}", instructFormPrintQueryVo);
        String instructFormId = instructFormPrintQueryVo.getInstructFormId();
        Integer bedNumber = instructFormPrintQueryVo.getBedNumber();
        List<Column> columnList = instructFormPrintService.optionsNextId(instructFormId,bedNumber);

        return RestResult.success(columnList);
    }


    /**
     * 尺码下拉
     *
     * @return 尺码下拉
     */
    @GetMapping("/optionsMeasure/{id}")
    @Operation(summary = "根据床次编码获取裁尺码下拉")
    public RestResult<List<Column>> optionsMeasure(@PathVariable String id) {
        log.info("CropCropInstructFormController#optionsMeasure:{}", id);

        List<Column> columnList = instructFormPrintService.listOptionsMeasure(id);

        return RestResult.success(columnList);
    }


    /**
     * 颜色下拉
     *
     * @return 颜色下拉
     */
    @GetMapping("/optionsColor/{id}")
    @Operation(summary = "根据床次编码获取颜色下拉")
    public RestResult<List<Column>> optionsColor(@PathVariable String id) {
        log.info("CropCropInstructFormController#optionsColor:{}", id);

        List<Column> columnList = instructFormPrintService.listOptionsColor(id);

        return RestResult.success(columnList);
    }

    /**
     * 包次下拉
     *
     * @return 包次下拉
     */
    @GetMapping("/optionsPackageTime/{id}")
    @Operation(summary = "根据床次编码获取包次下拉")
    public RestResult<List<Column>> optionsPackageTime(@PathVariable String id) {
        log.info("CropCropInstructFormController#optionsPackageTime:{}", id);

        List<Column> columnList = instructFormPrintService.listOptionsPackageTime(id);

        return RestResult.success(columnList);
    }


    /**
     * 分页查询裁剪指令单打印记录列表
     *
     * @param queryInstructFormPrintVo 查询裁剪指令单打印记录vo
     * @return 裁剪指令单打印记录列表
     */
    @PostMapping({"/page"})
    @Operation(summary = "根据条件分页查询裁剪指令单打印记录列表")
    public RestResult<List<InstructFormPrintGetVo>> queryPage(@RequestBody @Valid InstructFormPrintQueryVo queryInstructFormPrintVo) {
        log.info("OutInstructFormPrintController#queryPage,请求参数信息为queryInstructFormPrintVo:{}", JsonUtils.toJsonString(queryInstructFormPrintVo));

        //1、信息转换处理
        InstructFormPrintQueryDto queryInstructFormPrintDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintVo);

        if (StrUtil.isNotBlank(queryInstructFormPrintVo.getInstructFormId())) {
            queryInstructFormPrintDto.setModelId(null);
        }

        queryInstructFormPrintDto.setSortColumn("+modelPartId,+nextId,+id");


        //3、查询处理
        PageInfo<InstructFormPrintViewDto> pageInfo = instructFormPrintService.queryInstructFormPrintPage(queryInstructFormPrintDto);

        List<InstructFormPrintGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        handleCode(getVoList);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪指令单打印记录列表（不分页）
     *
     * @param queryInstructFormPrintVo 查询裁剪指令单打印记录vo
     * @return 裁剪指令单打印记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪指令单打印记录列表")
    public RestResult<List<InstructFormPrintGetVo>> queryList(@RequestBody @Valid InstructFormPrintQueryVo queryInstructFormPrintVo) {
        log.info("OutInstructFormPrintController#queryList,请求参数信息为queryInstructFormPrintVo:{}", JsonUtils.toJsonString(queryInstructFormPrintVo));

        //1、信息转换处理
        InstructFormPrintQueryDto queryInstructFormPrintDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintVo);

        queryInstructFormPrintDto.setSortColumn("+modelPartId,+nextId,+id");
//
//        //2、排序
//        if (queryInstructFormPrintVo.getPrintType() != null && queryInstructFormPrintDto.getPrintType().equals(CropPrintType.CLOTH_PRINT.getValue())){
//            queryInstructFormPrintDto.setSortColumn("+modelPartId,+nextId,-id");
//        }else {
//            queryInstructFormPrintDto.setSortColumn("+modelPartId,+nextId,+id");
//        }

        //这一段代码主要是，菲票批量打印页面，前端多传的参数过滤
        if (CollUtil.isNotEmpty(queryInstructFormPrintDto.getIdList())) {
            queryInstructFormPrintDto.setInstructFormId(null);
            queryInstructFormPrintDto.setModelId(null);
            queryInstructFormPrintDto.setModelPartIdList(null);
        }

        //3、查询处理
        List<InstructFormPrint> viewDtoList = biz.queryList(queryInstructFormPrintDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        List<InstructFormPrintGetVo> getVoList = InstructFormPrintMapper.INSTANCE.entityList2VoList(viewDtoList);

        if (CollectionUtil.isNotEmpty(getVoList)) {
            List<String> stringList = getVoList.stream().map(InstructFormPrintGetVo::getInstructFormId).collect(Collectors.toList());

            if (CollectionUtil.isNotEmpty(stringList)) {
                List<CropInstructForm> cropInstructFormList = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().idList(stringList).build());

                if (CollectionUtil.isNotEmpty(cropInstructFormList)) {
                    getVoList.stream().forEach(instructFormPrintViewDto -> {
                        cropInstructFormList.stream().forEach(cropInstructForm -> {
                            if (instructFormPrintViewDto.getInstructFormId().equals(cropInstructForm.getId())) {
                                instructFormPrintViewDto.setFlowingId(cropInstructForm.getFlowingId());
                                if (cropInstructForm.getCropType()) {
                                    instructFormPrintViewDto.setRestockNextId(instructFormPrintViewDto.getNextId() + "(补)");
                                }
                            }
                        });
                    });
                }
            }
        }

        getVoList.stream().forEach(instructFormPrintGetVo -> {
            if (CropPrintType.MAX.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMaxCode(ScanCodeType.DB.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.MIN.getValue().equals(instructFormPrintGetVo.getPrintType()) ||
                    CropPrintType.REPAIR_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMinCode(ScanCodeType.FP.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setJbCode(ScanCodeType.JB.getCode() + instructFormPrintGetVo.getId());
            }
        });

        return RestResult.success(getVoList);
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
        if (instructFormPrintViewDto == null || CropPrintType.REPAIR_PRINT.getValue().equals(instructFormPrintViewDto.getPrintType())) {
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
        return RestResult.success(getInstructFormPrintVo);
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
    @Operation(summary = "根据id条件查询包次返回打印部位列表")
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


    /**
     * 根据大包id查询包含小包码
     *
     * @param id 根据大包id查询包含小包码
     * @return 根据大包id查询包含小包码
     */
    @GetMapping("/queryMaxById/{id}")
    @Operation(summary = "根据大包id查询包含小包码")
    public RestResult<List<InstructFormPrintGetVo>> queryMaxById(@PathVariable String id) {

        //1、查询处理
        List<InstructFormPrintViewDto> instructFormPrintViewDtoList = instructFormPrintService.queryMaxById(id);
        if (CollectionUtil.isEmpty(instructFormPrintViewDtoList)) {
            return RestResult.success(null);
        }

        List<InstructFormPrintGetVo> instructFormPrintGetVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(instructFormPrintViewDtoList);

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


    /**
     * 根据小包id查询所属大包码
     *
     * @return 根据小包id查询所属大包码
     */
    @GetMapping("/queryMinById/{id}")
    @Operation(summary = "根据小包id查询所属大包码")
    public RestResult<List<InstructFormPrintGetVo>> queryMinById(@PathVariable String id) {

        //1、查询处理
        List<InstructFormPrintViewDto> instructFormPrintViewDtoList = instructFormPrintService.queryMinById(id);
        if (CollectionUtil.isEmpty(instructFormPrintViewDtoList)) {
            return RestResult.success(null);
        }

        List<InstructFormPrintGetVo> instructFormPrintGetVoList = InstructFormPrintMapper.INSTANCE.viewDtoList2Vo(instructFormPrintViewDtoList);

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

//    @Log(title = "APP-分包报工(弃用，现在需要查询条件去查询数据)")
//    @GetMapping("/queryList/fenbao")
//    @Operation(summary = "APP-分包报工(弃用，现在需要查询条件去查询数据)")
//    public RestResult<List<InstructFormRelationGetVo>> queryListFenbao() {
//
//        //1、查询处理
//        List<InstructFormRelationViewDto> list = instructFormPrintService.queryListFenbao(null);
//        if (list == null) {
//            return RestResult.success(null);
//        }
//
//        List<InstructFormRelationGetVo> relationGetVoList = InstructFormRelationMapper.INSTANCE.viewDtoList2Vo(list);
//        return RestResult.success(relationGetVoList);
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


    /**
     * 查询款式基础信息-部位表列表（不分页）
     *
     * @param queryModelPartVo 查询款式基础信息-部位表vo
     * @return 款式基础信息-部位表列表
     */
    @PostMapping("/queryModelPartList")
    @Operation(summary = "根据条件查询款式基础信息-部位表列表")
    public RestResult<List<ModelPartGetVo>> queryModelPartList(@RequestBody @Valid ModelPartQueryVo queryModelPartVo) {
        log.info("ModelPartController#queryList,请求参数信息为queryModelPartVo:{}", JsonUtils.toJsonString(queryModelPartVo));

        //1、信息转换处理
        ModelPartQueryDto queryModelPartDto = ModelPartMapper.INSTANCE.queryVo2Dto(queryModelPartVo);

        //2、校验租户

        //3、查询处理
        List<ModelPartViewDto> viewDtoList = productModelPartClient.queryList(queryModelPartDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelPartGetVo> getVoList = ModelPartMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    @GetMapping("/queryHttpById/{id}")
    public RestResult<List<InstructFormPrintViewDto>> queryHttpById(@PathVariable("id") String id) {
        // 1.根据菲票ID查询菲票对应信息
//        List<InstructFormPrintViewDto> viewList = instructFormPrintService.queryListMinCode(id);
        List<InstructFormPrintViewDto> viewList = instructFormPrintService.queryListMinCodeNew(id);

        if (CollUtil.isEmpty(viewList)) {
            return RestResult.success(null);
        }

        // 2.返回对应的信息
        return RestResult.success(viewList);
    }


    /**
     * 查询裁剪任务床次菲票列表
     * @param queryInstructFormPrintVo
     * @return
     */
    @PostMapping({"/queryBedPage"})
    @Operation(summary = "查询裁剪任务床次菲票列表")
    public RestResult<List<InstructFormPrintNewGetVo>> queryBedPage(@RequestBody @Valid InstructFormPrintQueryVo queryInstructFormPrintVo) {
        //1、信息转换处理
        InstructFormPrintQueryDto queryInstructFormPrintDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintVo);
        //3、查询处理
        PageInfo<InstructFormPrintNewGetVo> pageInfo = instructFormPrintService.queryBedPage(queryInstructFormPrintDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(pageInfo.getList(), page);
    }


    @PostMapping({"/queryBedPrintList"})
    @Operation(summary = "查询任务床次打印菲票列表")
    public RestResult<List<InstructFormPrintNewGetVo>> queryBedPrintList(@RequestBody @Valid InstructFormPrintQueryVo queryInstructFormPrintVo) {
        //1、信息转换处理
        InstructFormPrintQueryDto queryInstructFormPrintDto = InstructFormPrintMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintVo);
        //3、查询处理
        List<InstructFormPrintNewGetVo> printList = instructFormPrintService.queryBedPrintList(queryInstructFormPrintDto);

        return RestResult.success(printList);
    }

    @PutMapping("/taUpdatePrintNumberBatch")
    @Operation(summary = "(同安)更新裁剪指令单打印次数")
    public RestResult<String> taUpdatePrintNumberBatch(@RequestBody @Valid List<InstructFormPrintPutVo> instructFormPrintPutVoList) {
        // 1、更新处理
        List<InstructFormPrintModifyDto> modifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVoList);

        Boolean updateFlg = instructFormPrintService.taUpdatePrintNumberBatch(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/taUpdatePrint")
    @Operation(summary = "(同安)菲票更新数量/外发厂")
    public RestResult<String> taUpdatePrint(@RequestBody @Valid InstructFormPrintPutVo instructFormPrintPutVo) {
        // 1、更新处理
        InstructFormPrintModifyDto printModifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVo);

        Boolean updateFlg = instructFormPrintService.taUpdatePrint(printModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/batchUpdatePrintMemo")
    @Operation(summary = "批量修改菲票备注")
    public RestResult<String> batchUpdatePrintMemo(@RequestBody @Valid InstructFormPrintPutVo instructFormPrintPutVo) {
        // 1、更新处理
        InstructFormPrintModifyDto printModifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVo);

        Boolean updateFlg = instructFormPrintService.batchUpdatePrintMemo(printModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/batchUpdatePrintItemColourMemo")
    @Operation(summary = "批量修改菲票颜色")
    public RestResult<String> batchUpdatePrintItemColourMemo(@RequestBody @Valid InstructFormPrintPutVo instructFormPrintPutVo) {
        // 1、更新处理
        InstructFormPrintModifyDto printModifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVo);

        Boolean updateFlg = instructFormPrintService.batchUpdatePrintItemColourMemo(printModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/batchUpdatePrintArticleNo")
    @Operation(summary = "批量修改打印展示款式")
    public RestResult<String> batchUpdatePrintArticleNo(@RequestBody @Valid InstructFormPrintPutVo instructFormPrintPutVo) {
        // 1、更新处理
        InstructFormPrintModifyDto printModifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVo);

        Boolean updateFlg = instructFormPrintService.batchUpdatePrintArticleNo(printModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/batchUpdatePrintNextId")
    @Operation(summary = "批量修改菲票顺序号")
    public RestResult<String> batchUpdatePrintNextId(@RequestBody @Valid InstructFormPrintPutVo instructFormPrintPutVo) {
        // 1、更新处理
        InstructFormPrintModifyDto printModifyDto = InstructFormPrintMapper.INSTANCE.putVo2Dto(instructFormPrintPutVo);

        Boolean updateFlg = instructFormPrintService.batchUpdatePrintNextId(printModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    private static void handleCode(List<InstructFormPrintGetVo> getVoList) {
        getVoList.forEach(instructFormPrintGetVo -> {
            if (CropPrintType.MAX.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMaxCode(ScanCodeType.DB.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.MIN.getValue().equals(instructFormPrintGetVo.getPrintType()) ||
                    CropPrintType.REPAIR_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setMinCode(ScanCodeType.FP.getCode() + instructFormPrintGetVo.getId());
            }
            if (CropPrintType.CLOTH_PRINT.getValue().equals(instructFormPrintGetVo.getPrintType())) {
                instructFormPrintGetVo.setJbCode(ScanCodeType.JB.getCode() + instructFormPrintGetVo.getId());
            }
        });
    }
}
