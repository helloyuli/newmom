package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.enums.crop.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.client.FabricPickingClient;
import com.cnatii.mom.common.wms.client.FabricPickingDetailItemClient;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.entity.InstructBind;
import com.cnatii.mom.crop.entity.InstructBindDetail;
import com.cnatii.mom.crop.entity.InstructBindDetailSerial;
import com.cnatii.mom.crop.mapper.FabricPickingDetailItemMapper;
import com.cnatii.mom.crop.mapper.InstructFormMapper;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.CropInstructFormService;
import com.cnatii.mom.crop.vo.input.*;
import com.cnatii.mom.crop.vo.output.*;
import com.cnatii.mom.crop.vo.query.CropInstructFormQueryVo;
import com.cnatii.mom.crop.vo.query.FabricPickingDetailItemQueryVo;
import com.cnatii.mom.crop.vo.query.InstructFormRelationQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 裁剪任务单 前端控制器 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 前端控制器 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/crop-crop-instruct-form")
@Tag(name = "裁剪任务单")
public class CropInstructFormController {

    @Resource
    private CropInstructFormBiz biz;

    @Resource
    private InstructFromAllBiz instructFromAllBiz;

    @Resource
    private CropInstructFormService cropInstructFormService;

    @Resource
    private FabricPickingClient fabricPickingClient;

    @Resource
    private FabricPickingDetailItemClient fabricPickingDetailItemClient;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private InstructBindBiz instructBindBiz;

    @Resource
    private InstructBindDetailBiz instructBindDetailBiz;

    @Resource
    private InstructBindDetailSerialBiz instructBindDetailSerialBiz;

    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;



    /**
     * 根据裁剪任务单主键查询详情信息
     *
     * @param id 启用禁用
     * @return 更新结果
     */
    @GetMapping("/queryId/{id}")
    @Operation(summary = "根据裁剪任务单主键查询详情信息")
    public RestResult<CropInstructFormGetVo> queryId(@PathVariable String id) {
        log.info("InstructFormController#queryId,请求参数信息为id:{}", id);

        CropInstructFormViewDto cropInstructForm = cropInstructFormService.queryById(id);

        if (cropInstructForm == null) {
            return RestResult.success(null);
        }
        CropInstructFormGetVo cropInstructFormGetVo = InstructFormMapper.INSTANCE.viewDto2Vo(cropInstructForm);

        return RestResult.success(cropInstructFormGetVo);
    }


    /**
     * 根据裁剪任务单主键查询详情信息
     *
     * @param id 根据裁剪任务单主键修改裁剪状态
     * @return 更新结果
     */
    @PostMapping("/update")
    @Operation(summary = "根据裁剪任务单主键修改裁剪状态")
    public RestResult<String> update(@RequestParam String id) {
        log.info("InstructFormController#queryId,请求参数信息为id:{}", id);

        Boolean updateFlg = biz.update(CropInstructFormModifyDto.builder().id(id).cropStatus(CropStatus.WAITCROP.getValue()).build());

        InstructBind instructBind = instructBindBiz.queryByModel(InstructBindQueryDto.builder().instructFormId(id).build());
        InstructBindDetail instructBindDetail = instructBindDetailBiz.queryByModel(InstructBindDetailQueryDto.builder().instructFormId(id).build());
        InstructBindDetailSerial instructBindDetailSerial = instructBindDetailSerialBiz.queryByModel(InstructBindDetailSerialQueryDto.builder().instructFormId(id).build());
        if (ObjectUtil.isNotEmpty(instructBind)) {
            Boolean del = instructBindBiz.removeById(instructBind.getId());
            if (!del) {
                throw new ServiceException("删除失败");
            }
        }
        if (ObjectUtil.isNotEmpty(instructBindDetail)) {
            Boolean del = instructBindDetailBiz.removeById(instructBindDetail.getId());
            if (!del) {
                throw new ServiceException("删除失败");
            }
        }
        if (ObjectUtil.isNotEmpty(instructBindDetailSerial)) {
            Boolean del = instructBindDetailSerialBiz.removeById(instructBindDetailSerial.getId());
            if (!del) {
                throw new ServiceException("删除失败");
            }
        }
        return updateFlg ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 根据裁剪任务单主键查询详情信息
     *
     * @param separationPaperVo 根据裁剪任务单主键修改裁剪状态
     * @return 更新结果
     */
    @PostMapping("/add")
    @Operation(summary = "添加割纸信息")
    public RestResult<String> addSeparationPaper(@RequestBody SeparationPaperVo separationPaperVo) {
/*
        //跟老接口数据做兼容
        //这里做兼容,从裁剪任务分配列表进来的数据直接查询任务分配，查询不到才查任务
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(separationPaperVo.getId());
        if (ObjectUtil.isNotEmpty(formAllocation)){
            separationPaperVo.setId(formAllocation.getInstructFormId());
        }*/

        CropInstructForm instructForm = biz.queryById(separationPaperVo.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)){
            throw new ServiceException("当前主键查询不到裁剪任务");
        }

        Boolean addFlag = biz.update(CropInstructFormModifyDto.builder().id(separationPaperVo.getInstructFormId()).separationPaper(separationPaperVo.getSeparationPaper()).build());
        return addFlag ? RestResult.success("添加成功") : RestResult.fail("添加失败");
    }


/*
    */
/**
     * 裁剪分配
     *
     * @param cropObject 裁剪分配
     * @return 裁剪分配
     *//*

    @Log(title = "裁剪分配")
    @PostMapping("/allocation")
    @Operation(summary = "裁剪分配")
    public RestResult<?> allocation(@RequestBody @Valid CropObject cropObject) {
        log.info("CropCropInstructFormController#update,请求参数信息为cropInstructFormPostPartCodeVoList:{}", JsonUtils.toJsonString(cropObject));

        List<CropInstructFormPostVo> cropInstructFormPostVoListNew = cropObject.getCropinstructformpost();
        List<CropInstructFormAddDto> cropInstructFormAddDtoListLast = InstructFormMapper.INSTANCE.postVo2Dto(cropInstructFormPostVoListNew);

        Boolean updateFlg = cropInstructFormService.allocation(cropInstructFormAddDtoListLast);

        return updateFlg ? RestResult.success("分配成功") : RestResult.fail("分配失败");
    }
*/


    /**
     * 查询裁剪指令单列表所有的绑定拉布机裁剪单列表信息
     *
     * @return 查询裁剪指令单列表所有的绑定拉布机裁剪单列表信息
     */
    @PostMapping("/queryListSpreader")
    @Operation(summary = "查询裁剪任务单列表---所有的绑定拉布机裁剪单列表信息")
    public RestResult<List<InstructSpreaderGetVo>> queryListSpreader(@RequestBody @Valid CropInstructFormQueryVo cropInstructFormQueryVo) {
        log.info("CropInstructFormController#queryListSpreader #cropInstructFormPostVo：{}", JSONUtil.toJsonStr(cropInstructFormQueryVo));

        CropInstructFormQueryDto cropInstructFormQueryDto = InstructFormMapper.INSTANCE.queryVo2Dto(cropInstructFormQueryVo);
        //3、查询处理
        List<InstructSpreaderGetVo> instructSpreaderGetVoList = cropInstructFormService.queryListSpreader(cropInstructFormQueryDto);

        return RestResult.success(instructSpreaderGetVoList);
    }

    @PostMapping("/queryListRecordSpreader")
    @Operation(summary = "查询裁剪任务单列表---> 部分完成、已完成(查询拉布记录)")
    public RestResult<List<InstructSpreaderGetVo>> queryListRecordSpreader(@RequestBody CropInstructFormQueryVo cropInstructFormQueryVo) {
        log.info("CropInstructFormController#queryListSpreader #cropInstructFormPostVo：{}", JSONUtil.toJsonStr(cropInstructFormQueryVo));

        CropInstructFormQueryDto cropInstructFormQueryDto = InstructFormMapper.INSTANCE.queryVo2Dto(cropInstructFormQueryVo);
        //3、查询处理
        PageInfo<InstructSpreaderGetVo> pageInfo = cropInstructFormService.queryListRecordSpreaderPage(cropInstructFormQueryDto);

        List<InstructSpreaderGetVo> infoList = new ArrayList<>();
        if (pageInfo != null) {
            infoList = pageInfo.getList();
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(infoList, page);
    }


    /**
     * 获取领料单明细
     *
     * @param id 获取领料单明细
     * @return 裁剪分配
     */
    @GetMapping("/queryFabricPickingDetail/{id}")
    @Operation(summary = "获取领料单明细")
    public RestResult<PickingDetailViewVo> queryFabricPickingDetail(@PathVariable String id) {
        log.info("CropCropInstructFormController#queryFabricPickingDetail,请求参数信息为id:{}", id);

        PickingDetailViewVo pickingDetailViewVo = cropInstructFormService.queryFabricPickingDetail(id);

        return RestResult.success(pickingDetailViewVo);
    }


    /**
     * 获取领料单信息
     *
     * @param cropTime 获取领料单信息
     * @return 裁剪分配
     */
    @PostMapping("/queryFabricPickingByInstructForm")
    @Operation(summary = "获取领料单信息")
    public RestResult<FabricPickingViewDto> queryFabricPickingByInstructForm(@RequestBody @Valid CropTime cropTime) {
        log.info("CropCropInstructFormController#queryFabricPickingByInstructForm,请求参数信息为id:{}", JSONUtil.toJsonStr(cropTime));

        //跟老接口数据做兼容
        //这里做兼容,从裁剪任务分配列表进来的数据直接查询任务分配，查询不到才查任务
//        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(cropTime.getInstructFormId());
//        if (ObjectUtil.isNotEmpty(formAllocation)){
//            cropTime.setInstructFormId(formAllocation.getInstructFormId());
//        }

        CropInstructForm instructForm = biz.queryById(cropTime.getInstructFormId());
        if (ObjectUtil.isEmpty(instructForm)){
            throw new ServiceException("当前主键查询不到裁剪任务");
        }

        FabricPickingViewDto fabricPickingViewDto = fabricPickingClient.queryFabricPickingByInstructForm(FabricPickingQueryDto.builder()
                .eqInstructFormId(cropTime.getInstructFormId()).build());
        CropInstructForm cropInstructForm = biz.queryById(cropTime.getInstructFormId());
        ModelViewDto modelViewDto = modelClient.queryById(cropInstructForm.getModelId());
        if (fabricPickingViewDto == null) {
            fabricPickingViewDto = new FabricPickingViewDto();
        } else {
            fabricPickingViewDto.setId(null);
        }
        fabricPickingViewDto.setModelCode(modelViewDto.getModelCode());
        fabricPickingViewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        return RestResult.success(fabricPickingViewDto);
    }


    /**
     * 获取领料单明细对应的发货信息
     *
     * @param fabricPickingDetailItemQueryVo 获取领料单明细对应的发货信息
     * @return 获取领料单明细对应的发货信息
     */
    @PostMapping("/queryFabricPickingDetailItem")
    @Operation(summary = "获取领料单明细对应的发货信息")
    public RestResult<List<FabricPickingDetailItemGetVo>> queryFabricPickingDetailItem(@RequestBody @Valid FabricPickingDetailItemQueryVo fabricPickingDetailItemQueryVo) {
        log.info("CropCropInstructFormController#update,请求参数信息为fabricPickingDetailItemQueryVo:{}", JSONUtil.toJsonStr(fabricPickingDetailItemQueryVo));

        List<FabricPickingDetailItemViewDto> pickingDetailItemViewDtoList = fabricPickingDetailItemClient.queryFabricPickingDetailItem(FabricPickingDetailItemQueryDto.builder().fabricPickingDetailId(fabricPickingDetailItemQueryVo.getFabricPickingDetailId()).build());

        List<FabricPickingDetailItemGetVo> fabricPickingDetailItemGetVoList = FabricPickingDetailItemMapper.INSTANCE.viewDtoList2Vo(pickingDetailItemViewDtoList);

        return RestResult.success(fabricPickingDetailItemGetVoList);
    }


    /**
     * 获取菲票打印裁剪计划数据
     *
     * @param cropInfoPostVo 获取菲票打印裁剪计划数据
     * @return 获取菲票打印裁剪计划数据
     */
    @PostMapping("/queryPrint")
    @Operation(summary = "获取菲票打印裁剪计划数据")
    public RestResult<CropPlanTimesGetVo> queryPrint(@RequestBody @Valid CropInfoPostVo cropInfoPostVo) {

//        CropPlanTimesGetVo cropPlanTimesGetVo = cropInstructFormService.queryPrint(cropInfoPostVo);
        CropPlanTimesGetVo cropPlanTimesGetVo = cropInstructFormService.queryAllCropFromPrint(cropInfoPostVo);

        return RestResult.success(cropPlanTimesGetVo);
    }


    /**
     * 获取菲票打印补裁裁剪计划数据
     *
     * @param cropInfoPostVo 获取菲票打印裁剪计划数据
     * @return 获取菲票打印裁剪计划数据
     */
    @PostMapping("/queryRestockPrint")
    @Operation(summary = "获取菲票打印补裁裁剪计划数据")
    public RestResult<CropPlanTimesGetVo> queryRestockPrint(@RequestBody @Valid CropInfoPostVo cropInfoPostVo) {

        CropPlanTimesGetVo cropPlanTimesGetVo = cropInstructFormService.queryRestockPrint(cropInfoPostVo);

        return RestResult.success(cropPlanTimesGetVo);
    }


    /**
     * 获取拉布机信息
     *
     * @return 获取拉布机信息
     * {} 查询条件空字符
     */
    @PostMapping("/queryPartCodeList")
    @Operation(summary = "获取拉布机信息")
    public RestResult<List<Column>> queryPartCodeList(@RequestBody String param) {

        List<Column> columnList = cropInstructFormService.queryDeviceList(param);

        return RestResult.success(columnList);

    }


    /**
     * 根据选择拉布机code 获取所在工厂
     *
     * @return 根据选择拉布机code 获取所在工厂
     */
    @GetMapping("/queryPartCodeList/{code}")
    @Operation(summary = "根据选择拉布机code 获取所在工厂")
    public RestResult<Column> queryPartCodeDevice(@PathVariable String code) {
        log.info("CropCropInstructFormController#queryPartCodeDevice");

        Column name = cropInstructFormService.queryPartCodeDevice(code);

        return RestResult.success(name);

    }


    /**
     * 季度
     *
     * @return 季度
     */
    @GetMapping("/optionsQuarter")
    @Operation(summary = "季度下拉")
    public RestResult<List<Column>> optionsQuarter() {
        log.info("CropCropInstructFormController#listOptions");

        ColumnList columnList = cropInstructFormService.listOptions();

        return RestResult.success(columnList.getJduList());
    }


    /**
     * 阶段
     *
     * @return 阶段
     */
    @GetMapping("/optionsStage")
    @Operation(summary = "阶段下拉")
    public RestResult<List<Column>> optionsStage() {
        log.info("CropCropInstructFormController#listOptions");

        ColumnList columnList = cropInstructFormService.listOptions();

        return RestResult.success(columnList.getJdList());
    }


    /**
     * 品名
     *
     * @return 品名
     */
    @GetMapping("/optionsClassifyName")
    @Operation(summary = "品名下拉")
    public RestResult<List<Column>> optionsClassifyName() {
        log.info("CropCropInstructFormController#listOptions");

        ColumnList columnList = cropInstructFormService.listOptions();

        return RestResult.success(columnList.getPmList());
    }

    /**
     * 布种
     *
     * @return 布种
     */
    @GetMapping("/optionsPartCode")
    @Operation(summary = "布种下拉")
    public RestResult<List<Column>> optionsPartCode() {
        log.info("CropCropInstructFormController#listOptions");

        ColumnList columnList = cropInstructFormService.listOptions();

        return RestResult.success(columnList.getPartList());
    }


    /**
     * 领料状态
     *
     * @return 领料状态
     */
    @GetMapping("/optionsPickingStatus")
    @Operation(summary = "领料状态下拉")
    public RestResult<List<Column>> optionsPickingStatus() {
        log.info("CropCropInstructFormController#listOptions");

        ColumnList columnList = cropInstructFormService.listOptions();

        return RestResult.success(columnList.getLlList());
    }


    /**
     * 领料状态
     *
     * @return 领料状态
     */
    @GetMapping("/optionsCropStatus")
    @Operation(summary = "裁剪状态下拉")
    public RestResult<List<Column>> optionsCropStatus() {
        log.info("CropCropInstructFormController#listOptions");

        ColumnList columnList = cropInstructFormService.listOptions();

        return RestResult.success(columnList.getCjList());
    }


    /**
     * 分页查询裁剪指令单列表
     *
     * @param queryCropCropInstructFormVo 查询裁剪指令单vo
     * @return 裁剪指令单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪任务单列表")
    public RestResult<List<CropInstructFormGetVo>> queryPage(@RequestBody @Valid CropInstructFormQueryVo queryCropCropInstructFormVo) {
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
        //2、查询处理
        PageInfo<CropInstructFormViewDto> pageInfo = cropInstructFormService.queryListPageList(queryCropCropInstructFormDto);

        List<CropInstructFormGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

            getVoList.forEach(cropInstructFormGetVo -> {
                String nameCrop = CropStatus.getNameByCode(cropInstructFormGetVo.getCropStatus());
                String namePicking = PickingStatus.getNameByCode(cropInstructFormGetVo.getPickingStatus());
                String nameSpreader = SpreaderStatus.getNameByCode(cropInstructFormGetVo.getSpreaderStatus());
                String subpackage = SubpackageType.getNameByCode(cropInstructFormGetVo.getSubpackage());
                String ticketPrintStatusName = TicketPrintStatus.getNameByCode(cropInstructFormGetVo.getTicketPrintStatus());
                cropInstructFormGetVo.setCropStatusName(nameCrop);
                cropInstructFormGetVo.setPickingStatusName(namePicking);
                cropInstructFormGetVo.setSpreaderStatusName(nameSpreader);
                cropInstructFormGetVo.setSubpackageName(subpackage);
                cropInstructFormGetVo.setTicketPrintStatusName(ticketPrintStatusName);
                cropInstructFormGetVo.setCropTypeName(cropInstructFormGetVo.getCropType() ? "补裁" : "正常" );
                if (cropInstructFormGetVo.getSpreaderStatus().equals(SpreaderStatus.PARTSPREADER.getValue())
                        || cropInstructFormGetVo.getSpreaderStatus().equals(SpreaderStatus.ONSPREADER.getValue())){
                    if (cropInstructFormGetVo.getTicketPrintStatus().equals(TicketPrintStatus.UNPRINTED.getValue())){
                        //前端固定位3，展示黄色
                        cropInstructFormGetVo.setRowColorType(3);
                    }
                }
                //主键新增一个字段
                cropInstructFormGetVo.setInstructFormId(cropInstructFormGetVo.getId());

            });
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 保存领料单
     *
     * @param fabricObject 保存领料单
     * @return 保存领料单
     */
    @PostMapping("/addFabricPicking")
    @Operation(summary = "保存领料单")
    public RestResult<String> addFabricPicking(@RequestBody @Valid FabricObject fabricObject) {
        log.info("CropCropInstructFormController#addFabricPicking,请求参数信息为fabricObject:{}", fabricObject);

        boolean flag = cropInstructFormService.addFabricPicking(fabricObject);
        return flag ? RestResult.success("新增成功") : RestResult.fail("新增失败");

    }


    /**
     * 修改裁剪时间(包含开始时间和结束时间)
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/modifyCropTimes")
    @Operation(summary = "修改裁剪时间(包含开始时间和结束时间)")
    public RestResult<String> modifyCropTimes(@RequestBody CropInstructFormPutVo putVo) {
        log.info("CropCropInstructFormController#modifyCropTimes,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));

        CropInstructFormModifyDto cropInstructFormModifyDto = InstructFormMapper.INSTANCE.putVo2Dto(putVo);
        Boolean modifyFlag = cropInstructFormService.modifyCropTimes(cropInstructFormModifyDto);

        return modifyFlag ? RestResult.success("更新成功") : RestResult.fail("更新失败");

    }


    /**
     * @describe 根据裁剪计划主键，导出裁剪任务
     * @author sxm
     * @date 2023/12/6 10:02
     **/
    @GetMapping("exportInstructForm/{productCropPlanId}")
    @Operation(summary = "裁剪任务导出")
    public void exportInstructForm(@PathVariable("productCropPlanId") String productCropPlanId, HttpServletResponse response) {
        cropInstructFormService.exportInstructForm(productCropPlanId, response);
    }

    @PostMapping("revokeAllocation")
    @Operation(summary = "裁剪任务分配撤销分配")
    public RestResult<String> revokeAllocation(@RequestBody @Valid CropObject cropObject) {
        log.info("CropInstructFormController#revokeAllocation,请求参数为cropObject:{}", JSON.toJSONString(cropObject));
        List<String> formAllocationIdList = cropObject.getIdList();

        Boolean revokeStatus = cropInstructFormService.revokeFormAllocation(formAllocationIdList);
        return revokeStatus ? RestResult.success("撤销成功") : RestResult.fail("撤销失败");

    }

    /**
     * 后面删除这个接口就好了，只做临时处理的
     * @param cropObject
     * @return
     */
//    @PostMapping("updatecropInstructFormItemColor")
//    @Operation(summary = "更新裁剪任务的颜色")
//    public RestResult<?> updatecropInstructFormItemColor(@RequestBody @Valid CropObject cropObject) {
//
//        Boolean updateStatus = cropInstructFormService.updatecropInstructFormItemColor();
//        return updateStatus ? RestResult.success("更新成功") : RestResult.fail("更新失败");
//
//    }

    /**
     * 报表管理--> 配套报表 --->拉布裁剪报表(查询)
     * 条件 款号、货号、刷序号
     * @param queryCropCropInstructFormVo
     * @return
     */
    @PostMapping("/queryInstructFormReport")
    @Operation(summary = "拉布裁剪报表")
    public RestResult<Object> queryInstructFormReport(@RequestBody @Valid CropInstructFormQueryVo queryCropCropInstructFormVo) {

        //支持款号货号，顺序号查询
        CropInstructFormQueryDto queryCropCropInstructFormDto = InstructFormMapper.INSTANCE.queryVo2Dto(queryCropCropInstructFormVo);

        ObjectNode mergeNode = JsonUtils.createJson();

        PageInfo<ObjectNode> pageInfo = cropInstructFormService.queryInstructFormReportNew(queryCropCropInstructFormDto,mergeNode, true);

        if (pageInfo == null){
            return RestResult.success(null);
        }
        List<ObjectNode> infoList = pageInfo.getList();

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data",infoList);
        returnNode.putPOJO("footerTotal",mergeNode);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(returnNode,page);
    }


    /**
     * 查询拉布裁剪报表详情数据
     * @param queryCropCropInstructFormVo
     * @return
     */
    @PostMapping("/queryInstructFormReportDetail")
    @Operation(summary = "拉布裁剪报表明细")
    public RestResult<List<JSONObject>> queryInstructFormReportDetail(@RequestBody @Valid CropInstructFormQueryVo queryCropCropInstructFormVo) {

        //支持款号货号，顺序号查询
        CropInstructFormQueryDto queryCropCropInstructFormDto = InstructFormMapper.INSTANCE.queryVo2Dto(queryCropCropInstructFormVo);

        List<JSONObject> objectNodeList= cropInstructFormService.queryInstructFormReportDetail(queryCropCropInstructFormDto);

        return RestResult.success(objectNodeList);

    }

    @PostMapping("/queryInstructFormReportTableTitle")
    @Operation(summary = "拉布裁剪报表->表头")
    public RestResult<DynamicTableTitleVo> queryInstructFormReportTableTitle(@RequestBody @Valid CropInstructFormQueryVo queryDispatchVo) {
        CropInstructFormQueryDto queryCropCropInstructFormDto = InstructFormMapper.INSTANCE.queryVo2Dto(queryDispatchVo);

        return RestResult.success(cropInstructFormService.queryInstructFormReportTableTitle(queryCropCropInstructFormDto));
    }

    @PostMapping("/exportInstructReportForm")
    @Operation(summary = "拉布裁剪报表导出")
    public void exportInstructForm(@RequestBody @Valid CropInstructFormQueryVo queryDispatchVo, HttpServletResponse response) {
        CropInstructFormQueryDto queryCropCropInstructFormDto = InstructFormMapper.INSTANCE.queryVo2Dto(queryDispatchVo);
        cropInstructFormService.exportInstructReportForm(queryCropCropInstructFormDto,response);
    }


    /**
     * 更新裁剪任务单终止状态
     *
     * @param stopVo 更改vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateCropInstructFormStop")
    @Operation(summary = "更新裁剪任务单终止状态")
    public RestResult<String> updateCropInstructFormStop(@RequestBody @Valid CropInstructFormPutVo stopVo) {
        log.info("CropInstructFormController#updateCropInstructFormStop,请求参数为stopVo:{}", JSON.toJSONString(stopVo));
        // 数据转换
        CropInstructFormModifyDto modifyDto = InstructFormMapper.INSTANCE.putVo2Dto(stopVo);

        Boolean modifyFlag = cropInstructFormService.updateCropInstructFormStop(modifyDto);

        return modifyFlag ? RestResult.success("终止成功") : RestResult.fail("终止失败");

    }


    /**
     *  恢复裁剪任务单
     *
     * @param resumeVo 恢复vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateCropInstructFormResume")
    @Operation(summary = "更新裁剪任务单恢复状态")
    public RestResult<String> updateCropInstructFormResume(@RequestBody @Valid CropInstructFormPutVo resumeVo) {
        log.info("CropInstructFormController#updateCropInstructFormResume,请求参数为resumeVo:{}", JSON.toJSONString(resumeVo));
        // 数据转换
        CropInstructFormModifyDto modifyDto = InstructFormMapper.INSTANCE.putVo2Dto(resumeVo);

        Boolean modifyFlag = cropInstructFormService.updateCropInstructFormResume(modifyDto);

        return modifyFlag ? RestResult.success("恢复成功") : RestResult.fail("恢复失败");
    }



}
