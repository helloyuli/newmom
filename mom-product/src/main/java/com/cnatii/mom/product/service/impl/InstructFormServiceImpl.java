package com.cnatii.mom.product.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.hanger.client.HumanBillClient;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropInfoModifyDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.InstructFormMapper;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.PartCodeVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 工作指令单表 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class InstructFormServiceImpl implements InstructFormService {

    @Resource
    private OrderBiz orderBiz;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private ModelSizeBiz modelSizeBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private InstructFormBiz instructFormBiz;

    @Resource
    private InstructFormCropInfoBiz instructFormCropInfoBiz;

    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private InstructSettingSortBiz instructSettingSortBiz;

    @Resource
    private InstructSettingOrderBiz instructSettingOrderBiz;

    @Resource
    private InstructFormCropInfoService instructFormCropInfoService;

    @Resource
    private MarkerPropBiz markerPropBiz;

    @Resource
    private MarkerPropBedNumBiz markerPropBedNumBiz;

    @Resource
    private CropPlanTimesDetailBiz cropPlanTimesDetailBiz;

    @Resource
    private CropPlanTimesBiz cropPlanTimesBiz;

    @Resource
    private CropPlanBiz cropPlanBiz;

    @Resource
    private DataMergingRuleCountryClient dataMergingRuleCountryClient;

    @Resource
    private MarkerPropBatchBiz markerPropBatchBiz;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private ModelColourGroupService modelColourGroupService;

    @Resource
    private CropPlanService service;

    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private MarkerPropService markerPropService;

    @Resource
    private CropPlanService cropPlanService;

    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Resource
    private HumanBillClient humanBillClient;

    @Resource
    private InstructSettingCropMergeBiz instructSettingCropMergeBiz;

    @Override
    public Long queryOrderModelByModelId(String modelId) {

        OrderQueryDto orderQueryDto = new OrderQueryDto();
        orderQueryDto.setStyleId(modelId);
        List<Order> orderList = orderBiz.queryList(orderQueryDto);

        List<OrderDetailsQueryDto> orderDetailsList = new ArrayList<>();

        if (orderList.size() > 0) {
            orderList.stream().forEach(order -> {
                OrderDetailsQueryDto orderDetailsQueryDto = new OrderDetailsQueryDto();
                orderDetailsQueryDto.setOrderId(order.getId());
                orderDetailsList.add(orderDetailsQueryDto);
            });
            List<OrderDetails> orderDeList = orderDetailsBiz.queryBatchList(orderDetailsList);
            if (orderList.size() > 0) {
                long sumNumber = orderDeList.stream().collect(Collectors.summingLong(OrderDetails::getNumber));
                return sumNumber;
            }
        }
        return Long.valueOf("0");

    }

    @Override
    public List<String> queryModelByModelId(String modelId) {
        ModelBomQueryDto modelBomQueryDto = new ModelBomQueryDto();
        modelBomQueryDto.setModelId(modelId);
        List<ModelBom> modelBomList = modelBomBiz.queryList(modelBomQueryDto);

        List<ModelBom> partCodeList = modelBomList.stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(ModelBom::getPartCode))), ArrayList::new));
        if (partCodeList.size() > 0) {
            List<String> partCode = partCodeList.stream().map(ModelBom::getPartCode).collect(Collectors.toList());
            return partCode;
        }
        return null;
    }

    /**
     * 保存当前裁剪指令单太数据
     *
     * @param objectNode 请求参数
     * @return 返回结果
     */
    @Override
    public Object saveInstructFormOrderInfo(ObjectNode objectNode) {

        String modelId = objectNode.get("modelId").asText();

        //新增工作指令单裁款式设置
        InstructSettingSort instructSettingSort = addInstructSettingSort(objectNode, modelId);

        //处理新增裁剪指令单-对应订单的数据
        List<InstructSettingOrderAddDto> settingOrderAddDtos = addInstructSettingOrder(objectNode, modelId, instructSettingSort);
        Boolean batchAddSettingOrder = instructSettingOrderBiz.batchAdd(settingOrderAddDtos);

        if (!batchAddSettingOrder) {
            throw new ServiceException("保存订单记录数据失败");
        }

        // 获取查询后裁剪信息数据
        List<InstructFormCropInfoVo> instructFormCropInfoVos = instructFormCropInfoService.instructFormCropQueryAuto(UpdateStatus.ADD, instructSettingSort.getId());
        List<InstructSettingCropMerge> instructSettingCropMerges = instructSettingCropMergeBiz.queryList(InstructSettingCropMergeQueryDto.builder().instructSettingSortId(instructSettingSort.getId()).build());
        if (CollUtil.isNotEmpty(instructSettingCropMerges)) {
            // 先删除原有数据
            LambdaUpdateWrapper<InstructSettingCropMerge> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(InstructSettingCropMerge::getInstructSettingSortId, instructSettingSort.getId());
            instructSettingCropMergeBiz.remove(updateWrapper);
        }
        // 数据入库
        List<InstructSettingCropMergeAddDto> addDtoArrayList = new ArrayList<>();
        for (InstructFormCropInfoVo instructFormCropInfoVo : instructFormCropInfoVos) {
            List<ArticleNoDataSource> articleNoDataSources = instructFormCropInfoVo.getArticleNoDataSources();
            for (ArticleNoDataSource articleNoDataSource : articleNoDataSources) {
//                InstructFormCropInfoGetReportMergerVo instructFormCropInfoGetReportMergerVo = v.get(0);

                // 分组后在新增到合并临时表
//                Map<String, List<InstructFormCropInfoGetReportMergerVo>> instructFormCropInfoGetReportMergerVoMap =
//                        articleNoDataSource.getDataSource()
//                                .stream()
//                                .collect(Collectors.groupingBy(s -> s.getArticleNo() + s.getMeasures() + s.getCropNum() +
//                                        s.getMarkerProp() + s.getMarkerLength() + s.getStorey()));
//                instructFormCropInfoGetReportMergerVoMap.forEach((k, v) -> {
//
//                });

                for (InstructFormCropInfoGetReportMergerVo instructFormCropInfoGetReportMergerVo : articleNoDataSource.getDataSource()) {
                    InstructSettingCropMergeAddDto addDto = new InstructSettingCropMergeAddDto();
                    BeanUtils.copyProperties(instructFormCropInfoGetReportMergerVo, addDto);
                    addDto.setNum(articleNoDataSource.getNum());
                    addDto.setModelId(articleNoDataSource.getStyleId());
                    addDto.setInstructSettingSortId(instructFormCropInfoVo.getInstructSettingSortId());
                    addDto.setInstructFormCropInfoId(instructFormCropInfoGetReportMergerVo.getInstructFormCropInfo());
                    addDtoArrayList.add(addDto);
                }
            }
        }
        if (CollUtil.isNotEmpty(addDtoArrayList)) {
            instructSettingCropMergeBiz.batchAdd(addDtoArrayList);
        }

        ObjectNode json = JsonUtils.createJson();
        json.put("instructSettingSortId", instructSettingSort.getId());
        json.put("mergingRuleBrandId", instructSettingSort.getMergingRuleBrandId());

        return json;
    }


    /**
     * 根据条件获取订单信息
     *
     * @param dataJson 请求条件
     * @return 返回列表数据
     */
    @Override
    public Object queryOrderInfoList(ObjectNode dataJson) {

        String modelId = "";
        String mergingRuleBrandId = "";
        String countryNameJoint = "";
        String markerPropBatchId = "";

        //判断新增或修改的依据
        boolean instructFormIdFlag = dataJson.has("instructFormId");

        //指令单进来,拿当前指令单那一刻对应的订单裁剪单数据
        List<OrderInfoVo> orderInfoVoList = new ArrayList<>();
        InstructSettingSort instructSettingSort = null;
        if (instructFormIdFlag) {
            //查询指令单对应的订单数据
            String instructFormId = dataJson.get("instructFormId").asText();
            instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructFormId).build());
            if (ObjectUtil.isEmpty(instructSettingSort)) {
                return null;
            }

            modelId = instructSettingSort.getModelId();
            orderInfoVoList = getInstructSettingOrder(instructSettingSort.getId());
        } else {

            if (!dataJson.has("modelId") || !dataJson.has("mergingRuleBrandId") || !dataJson.has("markerPropBatchId")) {
                throw new ServiceException("款式、地区选择、唛架批次都必选");
            }
            modelId = dataJson.get("modelId").asText();
            mergingRuleBrandId = dataJson.get("mergingRuleBrandId").asText();
            markerPropBatchId = dataJson.get("markerPropBatchId").asText();

            //筛出对应合并规则国家
            List<DataMergingRuleCountryViewDto> countryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(mergingRuleBrandId).build());
            List<String> countryIdList = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
            countryNameJoint = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryName).collect(Collectors.joining(","));

            //查询工作指令单裁剪顺序信息表(处理订单信息)
            orderInfoVoList = getInstructFormCropSortOrderInfo(modelId, countryIdList, mergingRuleBrandId, markerPropBatchId);
        }

        ObjectNode resultJson = JsonUtils.createJson();
        resultJson.put("modelId", modelId);
        getSettingSortJsonNode(resultJson, countryNameJoint, instructSettingSort, mergingRuleBrandId);
        resultJson.putPOJO("orderInfoList", orderInfoVoList);

        return resultJson;
    }


    @Override
    public List<List<Object>> queryViewExcipients(String instructFormId) {

        InstructForm instructForm = instructFormBiz.queryById(instructFormId);
        if (instructForm == null) {
            return null;
        }
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(instructForm.getStyleId()).build());

        if (CollectionUtil.isEmpty(modelBomList)) {
            return null;
        }

        //组装最终返回
        List<List<Object>> all = new ArrayList<>();

        List<Object> spanOne = new ArrayList<>();

        //组装品名数据
        spanOne.add(ExcipientsVO.builder().text(InstructAccessories.SERIALNUMBER.getValue()).rowspan(5).build());
        spanOne.add(ExcipientsVO.builder().text(InstructAccessories.COLOR.getValue()).rowspan(5).build());
        spanOne.add(ExcipientsVO.builder().text(InstructAccessories.MEASURES.getValue()).rowspan(5).build());
        spanOne.add(ExcipientsVO.builder().text(InstructAccessories.QUALITY.getValue()).rowspan(5).build());
        spanOne.add(ExcipientsInner.builder().text(InstructAccessories.MATERIALNAME.getValue()).build());

        //组装规格数据
        List<Object> spanTwo = new ArrayList<>();
        spanTwo.add(ExcipientsVO.builder().text(InstructAccessories.SPECS.getValue()).rowspan(2).build());

        //组装部位数据
        List<Object> spanFour = new ArrayList<>();
        //spanFour.add(ExcipientsInner.builder().text(InstructAccessories.PART.getValue()).build());

        //组装使用量据
        List<Object> spanFive = new ArrayList<>();
        spanFive.add(ExcipientsVO.builder().text(InstructAccessories.USED.getValue()).rowspan(2).build());

        //组装件数合计数据据
        List<Object> spanSix = new ArrayList<>();

        List<InstructFormCropSort> instructFormCropInfoList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().instructFormId(instructFormId).build());
        if (CollectionUtil.isEmpty(instructFormCropInfoList)) {
            return null;
        }

        List<InstructFormCropSort> instructFormCropInfoListLast = instructFormCropInfoList.stream().sorted(Comparator.comparing(InstructFormCropSort::getId)).collect(Collectors.toList());

        modelBomList.stream().forEach(modelBom -> {
            spanOne.add(ExcipientsInner.builder().text(modelBom.getMaterialName()).build());
            spanTwo.add(ExcipientsInner.builder().text(modelBom.getSpecsType()).build());
            spanFive.add(ExcipientsInner.builder().text(Optional.ofNullable(modelBom.getOneAmountUsed())
                    .map(BigDecimal::toString)
                    .orElse("")).build());
            spanFour.add(ExcipientsInner.builder().text(modelBom.getUsedPart()).build());
            spanSix.add(ExcipientsInner.builder().text(modelBom.getUnit()).build());
        });

        all.add(spanOne);
        all.add(spanTwo);
        all.add(spanFour);
        all.add(spanFive);
        all.add(spanSix);

        instructFormCropInfoListLast.stream().forEach(instructFormCropSort -> {
            List<Object> spanLast = new ArrayList<>();
            List<BigDecimal> countList = new ArrayList<>();
            modelBomList.stream().forEach(modelBom -> {
                BigDecimal quality = BigDecimal.valueOf(instructFormCropSort.getQuality());
                BigDecimal count = Optional.ofNullable(modelBom.getOneAmountUsed())
                        .map(amount -> amount.multiply(quality))
                        .orElse(BigDecimal.ZERO);
                countList.add(count);
            });
            spanLast.add((ExcipientsInner.builder().text(instructFormCropSort.getSerialNumber().toString()).build()));
            spanLast.add((ExcipientsInner.builder().text(instructFormCropSort.getColour()).build()));
            spanLast.add((ExcipientsInner.builder().text(instructFormCropSort.getMeasures()).build()));
            spanLast.add((ExcipientsInner.builder().text(instructFormCropSort.getQuality().toString()).build()));
            spanLast.add((ExcipientsInner.builder().text("").build()));
            countList.stream().forEach(bigDecimal -> {
                spanLast.add((ExcipientsInner.builder().text(bigDecimal.toString()).build()));
            });

            all.add(spanLast);
        });

        return all;
    }

    /**
     * 分页查询工作指令单表列表
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表列表
     */
    @Override
    public PageInfo<InstructFormGetVo> queryInstructFormPage(InstructFormQueryDto queryInstructFormDto) {

        //2、校验租户
        //前置查询数据
        List<Model> modelLs = new ArrayList<>();
        ModelQueryDto modelQuery = new ModelQueryDto();
        if (StrUtil.isNotBlank(queryInstructFormDto.getLikeModelCode()) ||
                StrUtil.isNotBlank(queryInstructFormDto.getStyleClassifyName()) ||
                StrUtil.isNotBlank(queryInstructFormDto.getStageCode()) ||
                StrUtil.isNotBlank(queryInstructFormDto.getQuarterCode())) {
            modelQuery.setLikeModelCode(queryInstructFormDto.getLikeModelCode());
            modelQuery.setEqStyleClassifyName(queryInstructFormDto.getStyleClassifyName());
            modelQuery.setEqQuarterDictionaryDetailCode(queryInstructFormDto.getQuarterCode());
            modelQuery.setEqStageDictionaryDetailCode(queryInstructFormDto.getStageCode());

            modelLs = modelBiz.queryList(modelQuery);

            if (CollectionUtil.isEmpty(modelLs)) {
                return null;
            }
            List<String> ids = modelLs.stream().map(Model::getId).collect(Collectors.toList());
            queryInstructFormDto.setStyleIdList(ids);
        }


        // 1、查询工作指令单表列表信息
        PageInfo<InstructFormViewDto> instructFormPage = instructFormBiz.queryInstructFormPage(queryInstructFormDto);
        if (ObjectUtil.isEmpty(instructFormPage)) {
            return null;
        }

        List<InstructFormViewDto> infoList = instructFormPage.getList();

        //款式数据处理
        List<Model> modelArrayList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelLs)) {
            modelArrayList = modelLs;
        } else {
            List<String> modelIdList = infoList.stream().map(InstructFormViewDto::getStyleId).toList();
            modelArrayList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        }

        Map<String, Model> stringModelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelArrayList)) {
            stringModelMap = modelArrayList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }


        Map<String, Model> finalStringModelMap = stringModelMap;
        infoList.stream().distinct().toList().forEach(instructForm -> {

            if (CollUtil.isNotEmpty(finalStringModelMap) && finalStringModelMap.containsKey(instructForm.getStyleId())) {
                Model modelEntity = finalStringModelMap.get(instructForm.getStyleId());
                instructForm.setModelCode(modelEntity.getModelCode());
                instructForm.setStyleClassifyName(modelEntity.getStyleClassifyName());
                instructForm.setQuarterName(modelEntity.getQuarterDictionaryDetailName());
                instructForm.setStageName(modelEntity.getStageDictionaryDetailName());
            }

            List<InstructFormCropInfo> instructFormCropInfos = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().instructFormId(instructForm.getId()).build());

            String colors = String.join("/", instructFormCropInfos.stream().map(InstructFormCropInfo::getColour).toList());

            String measures = String.join("/", instructFormCropInfos.stream().map(InstructFormCropInfo::getMeasures).toList());

            List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().instructFormId(instructForm.getId()).build());


            if (CollectionUtil.isNotEmpty(instructFormCropSortList)) {
                Integer ordesrs = instructFormCropSortList.stream().mapToInt(InstructFormCropSort::getQuality).sum();
                List<InstructFormCropSort> sorts = instructFormCropSortList.stream().sorted(Comparator.comparing(InstructFormCropSort::getSerialNumber)).collect(Collectors.toList());
                Integer first = sorts.get(0).getSerialNumber();

                Integer last = sorts.get(sorts.size() - 1).getSerialNumber();
                String cm = first + "-" + last;

                instructForm.setOrderNumber(ordesrs.toString());
                instructForm.setNextNumber(cm);
            }

            instructForm.setColors(colors);
            instructForm.setMeasures(measures);

        });

        List<InstructFormViewDto> instructFormGetVoListLast = infoList.stream().sorted(Comparator.comparing(InstructFormViewDto::getCreateTime).reversed()).collect(Collectors.toList());

        instructFormGetVoListLast.stream().forEach(instructFormGetVo -> {
            if (instructFormGetVo.getStatus().equals(0)) {
                instructFormGetVo.setBtnsStatus(0);
            } else {
                instructFormGetVo.setBtnsStatus(1);
            }
        });


        List<String> idInstructs = infoList.stream().map(InstructFormViewDto::getId).collect(Collectors.toList());

        List<InstructSettingSort> instructSettingSortList = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().instructFormIdList(idInstructs).build());
        handleInitBrandNameAndCountryName(instructSettingSortList, instructFormGetVoListLast);

        instructFormGetVoListLast.stream().forEach(instructFormGetVo -> {
            String color = Arrays.stream(instructFormGetVo.getColors().split("/")).distinct().collect(Collectors.toList()).stream().collect(Collectors.joining("/"));
            String measures = Arrays.stream(instructFormGetVo.getMeasures().split("/")).distinct().collect(Collectors.toList()).stream().collect(Collectors.joining("/"));
            instructFormGetVo.setMeasures(measures);
            instructFormGetVo.setColors(color);
        });


        PageInfo<InstructFormGetVo> instructFormGetVoList = InstructFormMapper.INSTANCE.viewPage2VoPage(instructFormPage);

        if (instructFormGetVoList == null) {
            return null;
        }
        handleSetBtnsStatus(instructFormGetVoList);


        return instructFormGetVoList;
    }

    private static void handleInitBrandNameAndCountryName(List<InstructSettingSort> instructSettingSortList, List<InstructFormViewDto> instructFormGetVoListLast) {
        if (CollectionUtil.isNotEmpty(instructSettingSortList)) {
            instructSettingSortList.stream().forEach(instructSettingSort -> {
                instructFormGetVoListLast.stream().forEach(instructFormGetVo -> {
                    if (instructSettingSort.getInstructFormId().equals(instructFormGetVo.getId())) {
                        instructFormGetVo.setBrandName(instructSettingSort.getBrandName());
                        instructFormGetVo.setCountryName(instructSettingSort.getCountryNameJoint());
                    }
                });
            });
        }
    }

    private static void handleSetBtnsStatus(PageInfo<InstructFormGetVo> instructFormGetVoList) {
        instructFormGetVoList.getList().forEach(f -> {

            f.setCropPlantStatusName(CropPlanStatus.getNameByCode(f.getCropPlantStatus()));
            if (CropPlanStatus.WAIT_DISTRIBUTE.getCode().equals(f.getCropPlantStatus()) ||
                    CropPlanStatus.BACK.getCode().equals(f.getCropPlantStatus())) {
                f.setBtnsStatus(CropPlanBtnsStatus.TWO.getCode());
            }
            if (CropPlanStatus.DISTRIBUTE.getCode().equals(f.getCropPlantStatus())) {
                f.setBtnsStatus(CropPlanBtnsStatus.FOUR.getCode());
            }
        });
    }

    @Override
    public InstructFormGetVo querymainFabricInfo(String instructFormId) {

        //1、查询处理
        InstructForm viewInstructFormDto = instructFormBiz.queryById(instructFormId);
        if (viewInstructFormDto == null) {
            return null;
        }
        InstructFormGetVo getInstructFormVo = InstructFormMapper.INSTANCE.entity2Vo(viewInstructFormDto);
        Model model = modelBiz.queryById(viewInstructFormDto.getStyleId());
        getInstructFormVo.setMainFabricId(model.getMainFabricId());
        getInstructFormVo.setMainFabricName(model.getMainFabricName());
        return getInstructFormVo;
    }

    @Override
    public String queryPartCodeByMaterialId(PartCodeVo partCodeVo) {

        Model model = modelBiz.queryByModel(ModelQueryDto.builder().id(partCodeVo.getStyleId()).build());

        if (model == null) {
            return null;
        }

        if (ObjectUtil.isEmpty(model.getMainFabricId())) {
            return null;
        }

        ModelBom bomList = modelBomBiz.queryByModel(ModelBomQueryDto.builder().modelId(model.getId()).eqMaterialId(model.getMainFabricId()).build());
        if (ObjectUtil.isEmpty(bomList)) {
            return null;
        }

        return bomList.getPartCode();
    }

    @Override
    public boolean updateStatusById(InstructFormDto instructFormDto) {
        boolean flag = instructFormBiz.updateStatus(InstructFormModifyDto.builder().id(instructFormDto.getId()).status(instructFormDto.getStatus()).build());
        if (!flag) {
            throw new ServiceException("修改指令单状态失败");
        }

        boolean cif = instructFormCropInfoBiz.updateStatus(InstructFormCropInfoModifyDto.builder().instructFormId(instructFormDto.getId()).status(instructFormDto.getStatus()).build());
        if (!cif) {
            throw new ServiceException("修改指令单设置失败");
        }

        boolean cis = instructFormCropSortBiz.updateStatus(InstructFormCropSortModifyDto.builder().instructFormId(instructFormDto.getId()).status(instructFormDto.getStatus()).build());
        if (!cis) {
            throw new ServiceException("修改指令单序号失败");
        }

        return true;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public boolean deleteById(String id) {

        InstructForm instructForm = instructFormBiz.queryById(id);
        if (ObjectUtil.isEmpty(instructForm)) {
            throw new ServiceException("工作指令单不存在");
        }
        if (UsedStatus.USED.getValue().equals(instructForm.getUsed())) {
            throw new ServiceException("工作指令单已被使用");
        }
        boolean flag = instructFormBiz.removeById(id);
        if (!flag) {
            throw new ServiceException("删除指令单状态失败");
        }

        //校验是否存在培训样顺序号，且没被同步和生成单件流
        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().instructFormId(id).trainNextStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(instructFormCropSorts)) {
            HumanBillQueryDto billQueryDto = HumanBillQueryDto.builder().modelCode(instructForm.getModelCode()).articleNoList(instructFormCropSorts.stream().map(InstructFormCropSort::getArticleNo).collect(Collectors.toList())).nextIdList(instructFormCropSorts.stream().map(InstructFormCropSort::getSerialNumber).collect(Collectors.toList())).build();
            List<HumanBillViewDto> humanBillViewDtoList = humanBillClient.queryList(billQueryDto);

            if (CollUtil.isNotEmpty(humanBillViewDtoList)) {
                List<HumanBillViewDto> humanBillViewDtos = humanBillViewDtoList.stream().filter(HumanBillViewDto::getMakeStatus).toList();
                if (CollUtil.isNotEmpty(humanBillViewDtos)) {
                    String nextIdJSON = JSON.toJSONString(humanBillViewDtos.stream().map(HumanBillViewDto::getNextId).toList());
                    throw new ServiceException(nextIdJSON + ",手工菲票顺序号已生成单件流,不可删除");
                }

                //批量删除手工菲票
                humanBillClient.deleteBatch(humanBillViewDtoList.stream().map(HumanBillViewDto::getId).toList());
            }

        }


        LambdaQueryWrapper<InstructFormCropInfo> lambdaQueryWrapperSetting = new LambdaQueryWrapper<>();
        lambdaQueryWrapperSetting.eq(InstructFormCropInfo::getInstructFormId, id);
        boolean cif = instructFormCropInfoBiz.remove(lambdaQueryWrapperSetting);
        if (!cif) {
            throw new ServiceException("删除指令单设置失败");
        }

        LambdaQueryWrapper<InstructFormCropSort> lambdaQueryWrapperSort = new LambdaQueryWrapper<>();
        lambdaQueryWrapperSort.eq(InstructFormCropSort::getInstructFormId, id);
        boolean cis = instructFormCropSortBiz.remove(lambdaQueryWrapperSort);
        if (!cis) {
            throw new ServiceException("删除指令单序号失败");
        }
/*
//工作指令单不能删除裁剪计划
        CropPlan cropPlan = cropPlanBiz.queryByModel(ProductCropPlanQueryDto.builder().eqInstructFormId(id).build());
        if (ObjectUtil.isNotEmpty(cropPlan)){
            Boolean cpDel = service.deleteCropPlan(cropPlan.getId());
            if (!cpDel){
                throw new ServiceException("删除裁剪计划失败");
            }
        }
*/


        List<InstructSettingSort> settingSortList = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().instructFormId(id).build());
        if (CollUtil.isNotEmpty(settingSortList) && settingSortList.size() > 0) {
            List<String> instructSettingSortIdList = settingSortList.stream().map(InstructSettingSort::getId).toList();
            boolean removeSettingSortBoolean = instructSettingSortBiz.removeByIds(instructSettingSortIdList);
            if (!removeSettingSortBoolean) {
                throw new ServiceException("删除工作指令单设置失败");
            }


            LambdaQueryWrapper<InstructSettingOrder> lambdaQueryWrapperSettingOrder = new LambdaQueryWrapper<>();
            lambdaQueryWrapperSettingOrder.in(InstructSettingOrder::getInstructSettingSortId, instructSettingSortIdList);
            boolean removeSettingOrderBoolean = instructSettingOrderBiz.remove(lambdaQueryWrapperSettingOrder);
            if (!removeSettingOrderBoolean) {
                throw new ServiceException("删除工作指令单订单失败");
            }

        }


        return true;
    }

    @Override
    public List<MarkerPropBedNum> queryMarkerPropByMarkerProp(MarkerPropBedNumExtDto markerPropBedNumExtDto) {

        MarkerProp markerProp = markerPropBiz.queryByModel(MarkerPropQueryDto.builder().batchId(markerPropBedNumExtDto.getBatchId()).build());

        if (markerProp == null) {
            return null;
        }
        List<MarkerPropBedNum> markerPropBedNumList = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propId(markerProp.getId()).build());
        return markerPropBedNumList;
    }

    /**
     * 工作指令单动态表格接口
     *
     * @param queryDto 查询dto
     * @return {@link Object}
     */
    @Override
    public Object queryDynamicInstructForm(InstructFormQueryDto queryDto) {
        CropPlanTimes cropPlanTimes = cropPlanTimesBiz.queryById(queryDto.getCropPlanTimesId());
        //1.获得两部分基底数据
        //1.1 获取工作指令单数据
        List<InstructFormCropInfo> instructFormList = instructFormCropInfoBiz.queryList(InstructFormCropInfoQueryDto.builder().eqInstructFormId(cropPlanTimes.getInstructFormId()).eqArticleNo(cropPlanTimes.getArticleNo()).status(Boolean.TRUE).build());

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropPlanTimes.getModelId()).colourArticleNoList(instructFormList.stream().map(InstructFormCropInfo::getArticleNo).distinct().toList()).build());


        List<CropPlanTimesDetail> cropPlanTimesDetailList = cropPlanTimesDetailBiz.queryList(ProductCropPlanTimesDetailQueryDto.builder().eqCropPlanId(cropPlanTimes.getCropPlanId()).eqArticleNo(cropPlanTimes.getArticleNo()).build());
        Map<Integer, List<CropPlanTimesDetail>> cropPlanDetailMap = new HashMap<>();
        if (CollUtil.isNotEmpty(cropPlanTimesDetailList)) {
            cropPlanDetailMap = cropPlanTimesDetailList.stream().filter(f -> articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).collect(Collectors.groupingBy(CropPlanTimesDetail::getInstructFormBedNum));
        }
        //获得所有尺码
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(cropPlanTimes.getModelId()).build());
        List<String> sizeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelSizes)) {
            sizeList = modelSizes.stream().map(ModelSize::getDataSizeName).toList();
        }
        return mixDynamicTable(instructFormList, cropPlanDetailMap, sizeList);
    }

    @Override
    public ModelGetVo queryById(String id) {

        Model model = modelBiz.queryById(id);

        if (model == null) {
            return null;
        }

        ModelGetVo modelGetVo = ModelMapper.INSTANCE.entity2Vo(model);

        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqStyleId(id).build());
        if (CollectionUtil.isNotEmpty(orderDetailsList)) {
            Long orders = orderDetailsList.stream().mapToLong(OrderDetails::getNumber).sum();
            modelGetVo.setOrderNum(orders.intValue());
            modelGetVo.setOrderSumQuality(orders);
        }

        List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().eqFileNode(ProductFileNode.MODEL.getValue()).eqFileType(FileType.IMAGE.getCode()).eqLinkId(model.getId()).build());
        if (CollUtil.isNotEmpty(workFiles)) {
            List<String> imgUrlList = workFiles.stream().map(WorkFile::getUrl).toList();
            modelGetVo.setImgUrlList(imgUrlList);
        }
        return modelGetVo;
    }

    @Override
    public ModelGetVo queryModeByInstructFormId(String id) {

        InstructForm instructForm = instructFormBiz.queryById(id);
        if (ObjectUtil.isEmpty(instructForm)) {
            return null;
        }


        Model model = modelBiz.queryById(instructForm.getStyleId());
        if (model == null) {
            return null;
        }

        ModelGetVo modelGetVo = ModelMapper.INSTANCE.entity2Vo(model);

        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().eqStyleId(id).build());
        if (CollectionUtil.isNotEmpty(orderDetailsList)) {
            Long orders = orderDetailsList.stream().mapToLong(OrderDetails::getNumber).sum();
            modelGetVo.setOrderNum(orders.intValue());
        }
        return modelGetVo;
    }

    /**
     * 生成裁剪计划单
     *
     * @param id
     * @return
     */
    @Override
    public Boolean createCropPlan(String id) {

        //根据id查询工工作指令单id
        InstructForm instructForm = instructFormBiz.queryById(id);
        CropPlan cropPlan = cropPlanBiz.queryByModel(ProductCropPlanQueryDto.builder().eqInstructFormId(instructForm.getId()).build());
        if (!Objects.isNull(cropPlan)) {
            throw new ServiceException("裁剪计划已生成");
        }

        //生成裁剪计划
        Boolean emptyCropPlan = cropPlanService.createEmptyCropPlan(ProductCropPlanAddDto.builder().modelId(instructForm.getStyleId()).instructFormId(instructForm.getId()).build());
        if (!emptyCropPlan) {
            throw new ServiceException("裁剪生成失败");
        }


        return instructFormBiz.update(new LambdaUpdateWrapper<InstructForm>().set(InstructForm::getUsed, UsedStatus.USED.getValue()).set(InstructForm::getCropPlantStatus, CropPlanStatus.DISTRIBUTE.getCode())
                .eq(InstructForm::getId, id));
    }

    /**
     * 撤销裁剪计划单
     *
     * @param id
     * @return
     */
    @Override
    public Boolean revokeCropPlan(String id) {

        //根据id查询工工作指令单id
        InstructForm instructForm = instructFormBiz.queryById(id);
        //判断
        if (Objects.isNull(instructForm)) {
            throw new ServiceException("指令单不存在");
        }
        CropPlan cropPlan = cropPlanBiz.queryByModel(ProductCropPlanQueryDto.builder().eqInstructFormId(instructForm.getId()).build());
        if (Objects.isNull(cropPlan)) {
            throw new ServiceException("裁剪计划不存在");
        }

        //如果裁剪任务有数据，则删除裁剪任务的数据
        CropInstructFormViewDto cropInstructFormViewDto = cropInstructFormClient.queryByModel(CropInstructFormQueryDto.builder().productCropPlanId(cropPlan.getId()).build());
        if (ObjectUtil.isNotEmpty(cropInstructFormViewDto)) {
            cropInstructFormClient.deleteByCropCode(cropPlan.getId());
        }


        //删除裁剪计划相关
        Boolean deleteCropPlanFlag = service.deleteCropPlan(cropPlan.getId());
        if (!deleteCropPlanFlag) {
            throw new ServiceException("裁剪计划撤回异常");
        }

        //修改工作指令单的状态
        return instructFormBiz.update(new LambdaUpdateWrapper<InstructForm>().set(InstructForm::getUsed, UsedStatus.NOTUSED.getValue()).set(InstructForm::getCropPlantStatus, CropPlanStatus.BACK.getCode())
                .eq(InstructForm::getId, id));
    }


    /**
     * 拼装工作指令单动态表格
     *
     * @param instructFormList  指令表单列表
     * @param cropPlanDetailMap 已排层的键值对
     * @param sizeList          所有尺码
     * @return {@link Object}
     */
    private Object mixDynamicTable(List<InstructFormCropInfo> instructFormList, Map<Integer, List<CropPlanTimesDetail>> cropPlanDetailMap, List<String> sizeList) {
        JSONObject rootObj = JSONUtil.createObj();
        JSONObject tableConfig = JSONUtil.createObj();
        //处理数据
        if (CollUtil.isEmpty(instructFormList)) {
            throw new ServiceException("工作指令单数据异常,裁剪信息设置中无数据");
        }
        Map<Integer, List<InstructFormCropInfo>> bedCodeMap = instructFormList.stream().collect(Collectors.groupingBy(InstructFormCropInfo::getBedCode));

        //拼接表头
        JSONArray columns = JSONUtil.createArray();
        columns.set(this.mixColumnObj("流水号", "bedCode"));
        if (CollUtil.isNotEmpty(sizeList)) {
            for (String size : sizeList) {
                columns.set(this.mixColumnObj(size, size));
            }
        }
        columns.set(this.mixColumnObj("件份", "markerProp"));
        columns.set(this.mixColumnObj("唛架长/M", "markerLength"));
        columns.set(this.mixColumnObj("最大件数", "maxNum"));
        columns.set(this.mixColumnObj("指令单层数", "storey"));
        columns.set(this.mixColumnObj("已排层数", "arrangedStorey"));
        columns.set(this.mixColumnObj("剩余层数", "residueStorey"));
        columns.set(this.mixColumnObjHasInput("本次层数", "currentStorey", "number"));
        tableConfig.set("columns", columns);
        //拼接列表数据
        JSONArray dataSource = JSONUtil.createArray();
        bedCodeMap.forEach((bedCode, infoList) -> {
            JSONObject tmpObj = JSONUtil.createObj();
            tmpObj.set("bedCode", bedCode);
            for (InstructFormCropInfo cropInfo : infoList) {
                if (sizeList.contains(cropInfo.getMeasures())) {
                    tmpObj.set(cropInfo.getMeasures(), cropInfo.getMarkerProp());
                }
            }
            //最大件数
            Integer maxNum = infoList.get(0).getMaxNum();
            //层数
            Integer storey = infoList.get(0).getStorey();
            tmpObj.set("markerLength", infoList.get(0).getMarkerLength());
            tmpObj.set("maxNum", maxNum);
            tmpObj.set("storey", storey);
            Integer arrangedStorey = 0;
            if (CollUtil.isNotEmpty(cropPlanDetailMap)) {
                List<CropPlanTimesDetail> detailList = cropPlanDetailMap.get(bedCode);
                if (CollUtil.isNotEmpty(detailList)) {
                    arrangedStorey = detailList.stream().mapToInt(i -> i.getCurrentStorey() * i.getImageNum()).sum();
                }
            }
            tmpObj.set("arrangedStorey", arrangedStorey);
            Integer residueStorey = storey - arrangedStorey;
            tmpObj.set("residueStorey", residueStorey);
            tmpObj.set("currentStorey", residueStorey > maxNum ? maxNum : residueStorey);
            dataSource.add(tmpObj);
        });


        tableConfig.set("dataSource", dataSource);
        tableConfig.set("isShowRowSelection", Boolean.TRUE);
        tableConfig.set("isHideOperation", Boolean.TRUE);
        tableConfig.set("rowKey", "bedCode");
        rootObj.set("tableConfig", tableConfig);
        return rootObj;
    }

    /**
     * 拼装表头对象
     *
     * @param title     标题
     * @param dataIndex 数据索引
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnObj(String title, String dataIndex) {
        return mixColumnObjHasInput(title, dataIndex, null);
    }

    /**
     * 拼装表头对象，存在输入框，并确认输入框类型
     *
     * @param title     标题
     * @param dataIndex 数据索引
     * @param valueType 值类型
     * @return {@link JSONObject}
     */
    private JSONObject mixColumnObjHasInput(String title, String dataIndex, String valueType) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("title", title);
        tmpObj.set("dataIndex", dataIndex);
        if (StrUtil.isNotBlank(valueType)) {
            tmpObj.set("valueType", valueType);
        }
        return tmpObj;
    }


    /**
     * 查当前指令单历史订单顺序
     *
     * @param instructSettingSortId 指令单排序设置id
     * @return 返回订单列表信息
     */
    private List<OrderInfoVo> getInstructSettingOrder(String instructSettingSortId) {
        List<OrderInfoVo> orderInfoVoArrayList = new ArrayList<>();


        //设置表
        InstructSettingSort instructSettingSort = instructSettingSortBiz.queryById(instructSettingSortId);

        //工作指令单裁款式国家订单
        InstructSettingOrderQueryDto orderQueryDto = InstructSettingOrderQueryDto.builder().instructSettingSortId(instructSettingSortId).build();
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(orderQueryDto);

        Map<String, HashMap<String, String>> hashMap = getMarkerMeasuresMap(instructSettingSort.getMarkerPropBatchId());


        if (CollUtil.isNotEmpty(instructSettingOrders)) {

            //货号对应颜色
            String modelId = instructSettingOrders.get(0).getModelId();
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());
            Map<String, String> articleNoAndColourMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));

            //查询款式尺码的第一个类型即可
            ModelSize modelSize = modelSizeBiz.queryByModel(ModelSizeQueryDto.builder().eqModelId(modelId).build());

            Map<String, List<InstructSettingOrder>> articleNoGroup = instructSettingOrders.stream().collect(Collectors.groupingBy(InstructSettingOrder::getArticleNo));
            List<String> articleNoSortList = articleNoGroup.keySet().stream().sorted().toList();
            for (String articleNo : articleNoSortList) {

                //表头
                List<Header> columns = new ArrayList<>();
                List<DataSource> dataSources = new ArrayList<>();

                List<InstructSettingOrder> instructSettingOrderList = articleNoGroup.get(articleNo);
                //标头
                List<String> measures = new ArrayList<>(instructSettingOrderList.stream().map(InstructSettingOrder::getMeasures).toList());

                //需要按照基础数据的尺码顺序排序
                DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
//                sizeQueryDto.setNameList(measures);
                sizeQueryDto.setSortColumn("+sort");
                sizeQueryDto.setSizeType(modelSize.getSizeDictionaryDetailCode());
                List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
//                if (CollUtil.isEmpty(dataSizeViewDtoList)){
//                    throw new ServiceException("款式选择的尺码类型,基础数据尺码不完善:"+JSON.toJSONString(measures));
//                }


                columns.add(Header.builder().title("尺码").dataIndex("size").build());

                dataSizeViewDtoList.forEach(f -> {
                    //尺码名称   (基础数据尺码名称)
                    String name = f.getName();
                    if (measures.contains(name)) {
                        Header header = Header.builder().title(name).dataIndex(name).build();
                        //排版信息
                        String key = name + "_" + articleNo;
                        HashMap<String, String> stringHashMap = hashMap.get(key);
                        if (CollUtil.isNotEmpty(stringHashMap)) {
                            header.setSetTypeInfo(stringHashMap);
                        }


                        columns.add(header);
                        measures.remove(name);
                    }
                });

                //这一步防止出现基础数据尺码和订单尺码不一致问题
                if (CollUtil.isNotEmpty(measures) && measures.size() != 0) {
                    measures.forEach(f -> {
                        Header header = Header.builder().title(f).dataIndex(f).build();
                        //排版信息
                        String key = f + "_" + articleNo;
                        HashMap<String, String> stringHashMap = hashMap.get(key);
                        if (CollUtil.isNotEmpty(stringHashMap)) {
                            header.setSetTypeInfo(stringHashMap);
                        }
                        columns.add(header);

                    });
                }
                columns.add(Header.builder().title("合计").dataIndex("total").build());


//                columns.add(Header.builder().title("尺码").dataIndex("size").build());
//                List<Header> headers = measures.stream().map(m -> Header.builder().title(m).dataIndex(m).build()).toList();
//                columns.addAll(headers);
//                columns.add(Header.builder().title("合计").dataIndex("total").build());


                List<Column> columnsList1 = new ArrayList<>(instructSettingOrderList.size());
                List<Column> columnsList2 = new ArrayList<>(instructSettingOrderList.size());
                List<Column> columnsList3 = new ArrayList<>(instructSettingOrderList.size());
                List<Column> columnsList4 = new ArrayList<>(instructSettingOrderList.size());
                List<Column> columnsList5 = new ArrayList<>(instructSettingOrderList.size());
                List<Column> columnsList6 = new ArrayList<>(instructSettingOrderList.size());
                //尺码数据
                instructSettingOrderList.forEach(m -> {
                    columnsList1.add(Column.builder().measures(m.getMeasures()).count(m.getOrderNum().longValue()).build());
                    columnsList2.add(Column.builder().measures(m.getMeasures()).count(m.getCutNum().longValue()).build());
                    columnsList3.add(Column.builder().measures(m.getMeasures()).count(m.getSumNum().longValue()).build());
                    columnsList4.add(Column.builder().measures(m.getMeasures()).count(m.getCropNum().longValue()).build());
                    columnsList5.add(Column.builder().measures(m.getMeasures()).count(m.getDiffNum().longValue()).build());
                    columnsList6.add(Column.builder().measures(m.getMeasures()).count(m.getTrainNum().longValue()).build());
                });

                DataSource dataSource = DataSource.builder().build();
                dataSource.setEditable(Boolean.FALSE);
                dataSource.setColumn(columnsList1);
                dataSource.setSize(DynamicList.ORDERNUMBER.getValue());
                dataSource.setTotal(columnsList1.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource);

                dataSource = DataSource.builder().build();
                dataSource.setEditable(Boolean.TRUE);
                dataSource.setColumn(columnsList2);
                dataSource.setSize(DynamicList.CUTNUM.getValue());
                dataSource.setTotal(columnsList2.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource);

                dataSource = DataSource.builder().build();
                dataSource.setEditable(Boolean.TRUE);
                dataSource.setColumn(columnsList6);
                dataSource.setSize(DynamicList.TRAINNUM.getValue());
                dataSource.setTotal(columnsList6.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource);

                dataSource = DataSource.builder().build();
                dataSource.setEditable(Boolean.FALSE);
                dataSource.setColumn(columnsList3);
                dataSource.setSize(DynamicList.SUMNUM.getValue());
                dataSource.setTotal(columnsList3.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource);

                dataSource = DataSource.builder().build();
                dataSource.setEditable(Boolean.FALSE);
                dataSource.setColumn(columnsList4);
                dataSource.setSize(DynamicList.EXITORDER.getValue());
                dataSource.setTotal(columnsList4.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource);

                dataSource = DataSource.builder().build();
                dataSource.setEditable(Boolean.FALSE);
                dataSource.setColumn(columnsList5);
                dataSource.setSize(DynamicList.DIFFORDER.getValue());
                dataSource.setTotal(columnsList5.stream().mapToLong(Column::getCount).sum());
                dataSources.add(dataSource);

                //获取订单信息
                OrderInfoVo orderInfoVo = new OrderInfoVo();
                orderInfoVo.setDataSource(dataSources);

                //货号展示(货号(颜色))
                String colour = articleNoAndColourMap.get(articleNo);
                String articleNoAndColour = articleNo + "/" + colour;
                orderInfoVo.setTitle(articleNoAndColour);
                orderInfoVo.setColumns(columns);
                orderInfoVo.setArticleNo(articleNo);

                orderInfoVoArrayList.add(orderInfoVo);
            }
        }

        return orderInfoVoArrayList;
    }

    private Map<String, HashMap<String, String>> getMarkerMeasuresMap(String markerPropBatchId) {
        //查询唛架数据
        Map<String, HashMap<String, String>> hashMap = new HashMap<>();
        List<MarkerPropViewDto> markerPropViewDtoList = markerPropService.queryList(MarkerPropQueryDto.builder().eqBatchId(markerPropBatchId).build());

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(markerPropViewDtoList.get(0).getStyleId()).colourArticleNoList(markerPropViewDtoList.stream().map(MarkerPropViewDto::getArticleNo).distinct().toList()).build());


        markerPropViewDtoList
                .stream()
                .filter(markerPropViewDto -> articleNoIndexPartCode.getOrDefault(markerPropViewDto.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(markerPropViewDto.getPartCode()))
                .forEach(markerPropViewDto -> {
                    if (CollUtil.isEmpty(markerPropViewDto.getBedList())) {
                        throw new ServiceException("货号" + markerPropViewDto.getArticleNo() + ",没有维护唛架数据");
                    }
                    //校验唛架是否有重复
                    markerPropViewDto.getBedList().forEach(f -> {
                        List<MarkerPropBedNumViewDto> bedNumList = f.getBedNumList();

                        String measuresAndSizeMaker = bedNumList.stream().map(m -> m.getMeasures() + "/" + m.getSizeMaker()).collect(Collectors.joining(","));

                        for (MarkerPropBedNumViewDto numViewDto : bedNumList) {

                            String mapKey = numViewDto.getMeasures() + "_" + markerPropViewDto.getArticleNo();
                            HashMap<String, String> stringHashMap = hashMap.get(mapKey);
                            if (CollUtil.isEmpty(stringHashMap)) {
                                stringHashMap = new HashMap<>();
                            }
                            if (bedNumList.size() > 1) {
                                //混排
                                String separateMarker = stringHashMap.get("separateMarker");
                                if (StrUtil.isNotBlank(separateMarker)) {
                                    separateMarker = separateMarker + ";" + measuresAndSizeMaker;
                                } else {
                                    separateMarker = measuresAndSizeMaker;
                                }
                                stringHashMap.put("separateMarker", separateMarker);

                            } else {
                                //单排
                                stringHashMap.put("mixMarker", measuresAndSizeMaker);
                            }
                            hashMap.put(mapKey, stringHashMap);
                        }
                    });
                });
        return hashMap;
    }


    /**
     * 查询工作指令单裁剪顺序信息表(处理订单信息) 根据款号
     *
     * @param modelId       款式id
     * @param countryIdList 国家id列表
     * @return
     */
    private List<OrderInfoVo> getInstructFormCropSortOrderInfo(String modelId, List<String> countryIdList, String mergingRuleBrandId, String markerPropBatchId) {

        List<OrderInfoVo> orderInfoVoList = new ArrayList<>();


        //订单列表 1-总订单信息  2-获取已排订单(所有已排指令单)
        //1 [{"货号":[{"尺码":"数量"}]},{"货号":[{"尺码":"数量"}]}]
        List<Map<String, Map<String, Long>>> mapOrderList = getMapOrderList(modelId, countryIdList, mergingRuleBrandId, markerPropBatchId);
        //2 [{"货号":[{"尺码":"数量"}]},{"货号":[{"尺码":"数量"}]}]
        List<Map<String, Map<String, Long>>> mapSxList = getMapSxList(modelId, mergingRuleBrandId, markerPropBatchId);


        //返回数据
        //3 订单 {"货号":{"size":"尺码","total":"总量","colmn":"尺码数量明细"}}
        Map<String, DataSource> dataSourceMap = new HashMap<>();
        // 4-已排订单
        Map<String, DataSource> dataSourceMapExit = new HashMap<>();
        //  5-差异订单
        Map<String, DataSource> dataSourceMapDiff = new HashMap<>();
        //6-尺码数量总计
        handleOrderTitleAndColumn(mapOrderList, mapSxList, dataSourceMap, dataSourceMapExit);
        // 7-组装数据 {"货号":[{尺码标题}]}
        HashMap<String, List<Header>> headerMap = new HashMap<>();

        //处理差异字段和标题 ( 订单: x l m   已排: x l s   最终标准: x l m s )
        handleDifference(dataSourceMap, dataSourceMapExit, headerMap);
        //组装订单数据
        assemblyOrderInfoData(modelId, orderInfoVoList, dataSourceMap, dataSourceMapExit, dataSourceMapDiff, headerMap, markerPropBatchId);

        return orderInfoVoList;
    }

    /**
     * @param modelId           款式id
     * @param orderInfoVoList   返回订单数据
     * @param dataSourceMap     排产订单 {"货号":{"size":"尺码","total":"总量","colmn":"尺码数量明细"}}
     * @param dataSourceMapExit 已排订单
     * @param dataSourceMapDiff 差异订单
     * @param headerMap         标题头
     * @param markerPropBatchId 唛架批次id
     */
    private void assemblyOrderInfoData(String modelId,
                                       List<OrderInfoVo> orderInfoVoList,
                                       Map<String, DataSource> dataSourceMap,
                                       Map<String, DataSource> dataSourceMapExit,
                                       Map<String, DataSource> dataSourceMapDiff,
                                       HashMap<String, List<Header>> headerMap,
                                       String markerPropBatchId) {

        //没有订单 -> 排产订单
        handleParseDiff(dataSourceMap, dataSourceMapExit, dataSourceMapDiff);


        //组装订单数量，已排数量，差异数量
        handleParseNumDiff(dataSourceMap, dataSourceMapExit, dataSourceMapDiff);
//        log.info(">>>>>>>>>>diff>>>>>>>>>:{}", JSONUtil.toJsonStr(dataSourceMapDiff));

        //没有订单数据(遍历处理已排订单) x l  , l s x  ---> 需要吧 s也带出来，一般不会出现这种的
        hanleOrderInfoVoList(orderInfoVoList, dataSourceMap, dataSourceMapExit, dataSourceMapDiff, headerMap);


        //查询唛架数据
        Map<String, HashMap<String, String>> markerMeasuresMap = getMarkerMeasuresMap(markerPropBatchId);


        //货号对应颜色
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());
        Map<String, String> articleNoAndColourMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getColourDetails));

        //查询款式尺码的类型
        ModelSize modelSize = modelSizeBiz.queryByModel(ModelSizeQueryDto.builder().eqModelId(modelId).build());


        //组装订单数量，已排数量，差异数量
//        List<String> articleNoSortList = dataSourceMap.keySet().stream().sorted().toList();
        List<String> articleNoSortList = modelColourGroups.stream().map(m -> m.setSuit(StrUtil.isBlank(m.getSuit()) ? "" : m.getSuit())).sorted(Comparator.comparing(ModelColourGroup::getSuit).thenComparing(ModelColourGroup::getColourArticleNo)).map(ModelColourGroup::getColourArticleNo).toList();
        for (String articleNo : articleNoSortList) {
            if (!dataSourceMap.containsKey(articleNo) || !headerMap.containsKey(articleNo)) {
                continue;
            }

            List<Header> headers = headerMap.get(articleNo);
            Map<String, Header> dataIndexMap = headers.stream().filter(f -> !"size".equals(f.getDataIndex()) && !"total".equals(f.getDataIndex())).collect(Collectors.toMap(Header::getDataIndex, Function.identity()));
            List<String> dataIndexList = new ArrayList<>(dataIndexMap.keySet().stream().toList());

            //需要按照基础数据的尺码顺序排序
            DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
//            sizeQueryDto.setNameList(dataIndexList);
            sizeQueryDto.setSortColumn("+sort");
            sizeQueryDto.setSizeType(modelSize.getSizeDictionaryDetailCode());
            List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
//            if (CollUtil.isEmpty(dataSizeViewDtoList) || dataSizeViewDtoList.size() != dataIndexList.size()){
//                throw new ServiceException("款式选择的尺码类型,基础数据尺码不完善:"+JSON.toJSONString(dataIndexList));
//            }

            List<Header> headerArrayList = new ArrayList<>();
            headerArrayList.add(Header.builder().title("尺码").dataIndex("size").build());

            dataSizeViewDtoList.forEach(f -> {
                if (dataIndexList.contains(f.getName())) {
                    String name = f.getName();

                    Header header = Header.builder().title(name).dataIndex(name).build();
                    //排版信息
                    String key = name + "_" + articleNo;

                    HashMap<String, String> stringHashMap = markerMeasuresMap.get(key);
                    if (CollUtil.isNotEmpty(stringHashMap)) {
                        header.setSetTypeInfo(stringHashMap);
                    }

                    headerArrayList.add(header);
                    dataIndexList.remove(f.getName());
                }
            });

            //这一步防止出现基础数据尺码和订单尺码不一致问题
            if (CollUtil.isNotEmpty(dataIndexList) && dataIndexList.size() != 0) {
                dataIndexList.forEach(f -> {
                    if (!f.equals("size") && !f.equals("total")) {
                        Header header = Header.builder().title(f).dataIndex(f).build();
                        //排版信息
                        String key = f + "_" + articleNo;

                        HashMap<String, String> stringHashMap = markerMeasuresMap.get(key);
                        if (CollUtil.isNotEmpty(stringHashMap)) {
                            header.setSetTypeInfo(stringHashMap);
                        }
                        headerArrayList.add(header);
                    }
                });
            }
            headerArrayList.add(Header.builder().title("合计").dataIndex("total").build());


            OrderInfoVo orderInfoVo = new OrderInfoVo();

            List<DataSource> dataSourceList = new ArrayList<>();
            //title 设置颜色(162438603B-1/红色)
            String colourDetails = articleNoAndColourMap.get(articleNo);

            String articleNoAndColour = articleNo + "/" + colourDetails;
            orderInfoVo.setTitle(articleNoAndColour);
            orderInfoVo.setArticleNo(articleNo);
            //标题表头
            orderInfoVo.setColumns(headerArrayList);
//            orderInfoVo.setColumns(headers);

            //按照尺码排序

            //压入数据 -->订单数量
            DataSource order = dataSourceMap.get(articleNo);
            order.setEditable(Boolean.FALSE);
            List<Column> orderList = order.getColumn().stream().sorted(Comparator.comparing(Column::getMeasures)).toList();
            order.setColumn(orderList);
            dataSourceList.add(order);


            //加裁、合计
            List<Column> columns = orderList.stream().map(m -> Column.builder().count(Long.valueOf("0")).measures(m.getMeasures()).build()).toList();
            //加裁默认全部为0
            dataSourceList.add(DataSource.builder().editable(Boolean.TRUE).size(DynamicList.CUTNUM.getValue()).column(columns).total(Long.valueOf("0")).build());
            //培训样数量
            dataSourceList.add(DataSource.builder().editable(Boolean.TRUE).size(DynamicList.TRAINNUM.getValue()).column(columns).total(Long.valueOf("0")).build());
            //合计默认先给订单数量
            dataSourceList.add(DataSource.builder().editable(Boolean.FALSE).size(DynamicList.SUMNUM.getValue()).column(order.getColumn()).total(order.getTotal()).build());


            //已排数量
            DataSource orderExit = dataSourceMapExit.get(articleNo);
            orderExit.setColumn(orderExit.getColumn().stream().sorted(Comparator.comparing(Column::getMeasures)).toList());
            orderExit.setEditable(Boolean.FALSE);
            dataSourceList.add(orderExit);

            //差异数量
            DataSource orderDiff = dataSourceMapDiff.get(articleNo);
            orderDiff.setEditable(Boolean.FALSE);
            orderDiff.setColumn(orderDiff.getColumn().stream().sorted(Comparator.comparing(Column::getMeasures)).toList());
            dataSourceList.add(orderDiff);

            orderInfoVo.setDataSource(dataSourceList);
            orderInfoVoList.add(orderInfoVo);
        }
    }

    private static void hanleOrderInfoVoList(List<OrderInfoVo> orderInfoVoList, Map<String, DataSource> dataSourceMap, Map<String, DataSource> dataSourceMapExit, Map<String, DataSource> dataSourceMapDiff, HashMap<String, List<Header>> headerMap) {
        if (CollectionUtil.isEmpty(dataSourceMap)) {
            //已排订单
            for (Map.Entry<String, DataSource> orderExit : dataSourceMapExit.entrySet()) {

                //货号
                String articleNo = orderExit.getKey();
                //标题
                List<Header> headers = headerMap.get(articleNo);

                //差异定点杆
                for (Map.Entry<String, DataSource> orderDiff : dataSourceMapDiff.entrySet()) {
                    OrderInfoVo orderInfoVo = new OrderInfoVo();

                    List<DataSource> dataSourceList = new ArrayList<>();
                    orderInfoVo.setTitle(orderExit.getKey());
                    orderInfoVo.setArticleNo(orderExit.getKey());
                    orderInfoVo.setColumns(headers);

                    //按照尺码排序
                    List<Column> cjList = orderExit.getValue().getColumn().stream().sorted(Comparator.comparing(Column::getMeasures)).toList();
                    List<Column> diffList = orderDiff.getValue().getColumn().stream().sorted(Comparator.comparing(Column::getMeasures)).toList();

                    //压入数据
                    dataSourceList.add(DataSource.builder().size(DynamicList.ORDERNUMBER.getValue()).total(Long.valueOf("0")).build());
                    dataSourceList.add(orderExit.getValue().setColumn(cjList));
                    dataSourceList.add(orderDiff.getValue().setColumn(diffList));
                    orderInfoVo.setDataSource(dataSourceList);

                    orderInfoVoList.add(orderInfoVo);
                }
            }
        }
    }

    private static void handleParseNumDiff(Map<String, DataSource> dataSourceMap, Map<String, DataSource> dataSourceMapExit, Map<String, DataSource> dataSourceMapDiff) {
        for (Map.Entry<String, DataSource> order : dataSourceMap.entrySet()) {

            List<Column> columnList = new ArrayList<>();
            DataSource dataSource = order.getValue();
            DataSource dataSourceExit = dataSourceMapExit.get(order.getKey());
            dataSource.getColumn().forEach(column -> {
                dataSourceExit.getColumn().forEach(column1 -> {
                    if (column.getMeasures().equals(column1.getMeasures())) {
                        columnList.add(Column.builder().measures(column.getMeasures()).count(column.getCount() - column1.getCount()).build());
                    }
                });
            });

            if (CollectionUtil.isNotEmpty(columnList)) {
                Long count = columnList.stream().mapToLong(Column::getCount).sum();
                dataSourceMapDiff.put(order.getKey(), DataSource.builder().size(DynamicList.DIFFORDER.getValue()).column(columnList).total(count).build());
            }

        }
    }

    private static void handleParseDiff(Map<String, DataSource> dataSourceMap, Map<String, DataSource> dataSourceMapExit, Map<String, DataSource> dataSourceMapDiff) {
        if (CollectionUtil.isEmpty(dataSourceMap)) {
            //遍历已排订单
            for (Map.Entry<String, DataSource> orderExit : dataSourceMapExit.entrySet()) {
                List<Column> columnList = new ArrayList<>();
                orderExit.getValue().getColumn().forEach(column -> {
                    columnList.add(Column.builder().measures(column.getMeasures()).count(column.getCount()).build());
                });

                if (CollectionUtil.isNotEmpty(columnList)) {
                    Long count = columnList.stream().mapToLong(Column::getCount).sum();
                    //设置差异数量
                    dataSourceMapDiff.put(orderExit.getKey(), DataSource.builder().size(DynamicList.DIFFORDER.getValue()).column(columnList).total(count).build());
                }
            }
        }
    }


    private void handleDifference(Map<String, DataSource> dataSourceMap, Map<String, DataSource> dataSourceMapExit, HashMap<String, List<Header>> headerMap) {
        //订单和已排列表 {"货号":["尺码","尺码"]}          (总订单和已排订单区分)  对比差异化  ( 订单: x l m   已排: x l s   最终标准: x l m s )
        //1-订单尺码集合
        Map<String, List<String>> listMapOrder = new HashMap<>();

        //2-已排尺码集合
        Map<String, List<String>> listMapCj = new HashMap<>();

        //尺码数量总计  订单 {"货号":{"size":"尺码","total":"总量","colmn":"尺码数量明细"}}
        dataSourceMap.forEach((key, value) -> {
            List<String> measure = value.getColumn().stream().map(Column::getMeasures).collect(Collectors.toList());
            listMapOrder.put(key, measure);
        });

        //已排订单  订单 {"货号":{"size":"尺码","total":"总量","colmn":"尺码数量明细"}}
        dataSourceMapExit.forEach((key, value) -> {
            List<String> measure = value.getColumn().stream().map(Column::getMeasures).collect(Collectors.toList());
            listMapCj.put(key, measure);
        });

        //遍历订单尺码集合
        listMapOrder.forEach((articleNo, measuresList) -> {
            //已排查 -> 尺码
            List<String> cjMeasuresList = listMapCj.get(articleNo);

            //没有已排产订单
            if (CollUtil.isEmpty(cjMeasuresList)) {

                List<Header> headerArrayList = new ArrayList<>();
                headerArrayList.add(Header.builder().title("尺码").dataIndex("size").build());
                List<Header> headers = measuresList.stream().map(m -> Header.builder().title(m).dataIndex(m).build()).toList();
                headerArrayList.addAll(headers);
                headerArrayList.add(Header.builder().title("合计").dataIndex("total").build());
                headerMap.put(articleNo, headerArrayList);

                List<Column> columns = measuresList.stream().map(m -> Column.builder().measures(m).count(Long.valueOf("0")).build()).toList();
                dataSourceMapExit.put(articleNo, DataSource.builder().size(DynamicList.EXITORDER.getValue()).column(columns).total(Long.valueOf("0")).build());
                return;
            }


            measuresList.addAll(cjMeasuresList);

            //标题 - 对比差异最终标题
            List<String> finalMeasuresList = measuresList.stream().filter(Objects::nonNull).distinct().toList();
            List<Header> headerArrayList = new ArrayList<>();
            headerArrayList.add(Header.builder().title("尺码").dataIndex("size").build());
            List<Header> headers = finalMeasuresList.stream().map(m -> Header.builder().title(m).dataIndex(m).build()).toList();
            headerArrayList.addAll(headers);
            headerArrayList.add(Header.builder().title("合计").dataIndex("total").build());
            headerMap.put(articleNo, headerArrayList);

            DataSource dataSource = dataSourceMap.get(articleNo);
            List<Column> sourceColumn = dataSource.getColumn();
            Set<String> sourceMeasuresSet = sourceColumn.stream().map(Column::getMeasures).collect(Collectors.toSet());

            DataSource dataSourceExit = dataSourceMapExit.get(articleNo);
            List<Column> sourceExitColumn = dataSourceExit.getColumn();
            Set<String> sourceExitMeasuresSet = sourceExitColumn.stream().map(Column::getMeasures).collect(Collectors.toSet());


            for (String measure : finalMeasuresList) {
                if (!sourceMeasuresSet.contains(measure)) {
                    sourceColumn.add(Column.builder().measures(measure).count(Long.valueOf("0")).build());
                }
                if (!sourceExitMeasuresSet.contains(measure)) {
                    sourceExitColumn.add(Column.builder().measures(measure).count(Long.valueOf("0")).build());
                }
            }

            dataSource.setColumn(sourceColumn);
            dataSourceExit.setColumn(sourceExitColumn);

        });
    }

    /**
     * 获取总订单数量
     *
     * @param modelId       款式id
     * @param countryIdList 国家id列表
     * @return 总订单数量
     */
    private List<Map<String, Map<String, Long>>> getMapOrderList(String modelId, List<String> countryIdList, String mergingRuleBrandId, String markerPropBatchId) {


        //补裁订单改为--> 唛架批次(编码、code) - 同订单批次
        //补裁订单改为--> 唛架批次(编码、code) - 同订单批次
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(markerPropBatchId);
        if (ObjectUtil.isEmpty(markerPropBatch)) {
            throw new ServiceException("选择唛架错误请排查");
        }
        if (!markerPropBatch.getMergingRuleBrandId().equals(mergingRuleBrandId)) {
            throw new ServiceException("当前订单批次和国家选择不匹配");
        }
        if (!markerPropBatch.getCheckPushStatus()) {
            throw new ServiceException("当前唛架批次的唛架为检查推送");
        }
        String batchNo = markerPropBatch.getBatchNo();
        String batchName = markerPropBatch.getBatchName();

        OrderQueryDto orderQueryDto = OrderQueryDto.builder().orderBatch(batchNo).orderBatchName(batchName).styleId(modelId).countryIdList(countryIdList).build();
        List<Order> orderList = orderBiz.queryList(orderQueryDto);

        if (CollUtil.isEmpty(orderList)) {
            throw new ServiceException("选择国家地区、唛架批次查询不到这个订单数据");
        }

        //当前符合条件的订单数据
        List<Map<String, Map<String, Long>>> mapOrderList = new ArrayList<>();

        //查询最新的订单数据
        List<OrderDetails> orderDeList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleId(modelId).orderIdList(orderList.stream().map(Order::getId).toList()).build());
        if (orderDeList.isEmpty()) {
            return null;
        }

        //尺码排序 -> 货号分组 -> 尺码下总订单统计 {"货号":[{"尺码":"数量"}]}
        Map<String, Map<String, LongSummaryStatistics>> articleNoAndMeasureMapEntryGroup = orderDeList
                .stream()
                .sorted(Comparator.comparing(OrderDetails::getMeasures))
                .flatMap(m -> {
                    String articleNoSuitJoint = m.getArticleNoSuitJoint();
                    if (articleNoSuitJoint == null) {
                        return Stream.empty();
                    }
                    return Arrays.stream(articleNoSuitJoint.split(","))
                            .distinct()
                            .map(articleNo -> {
                                OrderDetails copy = new OrderDetails();
                                BeanUtil.copyProperties(m, copy);
                                return copy.setArticleNo(articleNo).setArticleNoSuitJoint(articleNo);
                            });
                })
                .collect(Collectors.groupingBy(
                        OrderDetails::getArticleNo,
                        Collectors.groupingBy(
                                OrderDetails::getMeasures,
                                Collectors.summarizingLong(OrderDetails::getNumber)
                        )
                ));

        //获取订单信息
        for (Map.Entry<String, Map<String, LongSummaryStatistics>> articleNoMeasureMapEntry : articleNoAndMeasureMapEntryGroup.entrySet()) {

            //组装数据  --> {"尺码":"数量"}
            Map<String, Long> mapOrder = new HashMap<>();
            articleNoMeasureMapEntry.getValue().forEach((measure, summaryStatistics) -> {
                mapOrder.put(measure, summaryStatistics.getSum());
            });

            //组装数据 --> {"货号":[{"尺码":"数量"}]}
            Map<String, Map<String, Long>> mapCS = new HashMap<>();
            mapCS.put(articleNoMeasureMapEntry.getKey(), mapOrder);
            mapOrderList.add(mapCS);

        }
        log.info("订单---->{}:", JSON.toJSONString(mapOrderList));

        return mapOrderList;
    }

    /**
     * 获取已经排产(裁剪)订单
     *
     * @param modelId 款式id
     * @return 已排订单列表
     */
    private List<Map<String, Map<String, Long>>> getMapSxList(String modelId, String mergingRuleBrandId, String markerPropBatchId) {

        List<Map<String, Map<String, Long>>> mapSxList = new ArrayList<>();


        //查询符合条件的工作指令单
        InstructSettingSortQueryDto sortQueryDto = InstructSettingSortQueryDto.builder().markerPropBatchId(markerPropBatchId).notBlankInstructFormId(Boolean.TRUE).eqModelId(modelId).mergingRuleBrandId(mergingRuleBrandId).build();
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(sortQueryDto);
        if (CollUtil.isEmpty(instructSettingSorts)) {
            return mapSxList;
        }
        List<String> instructFormIdList = instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isEmpty(instructFormIdList) || instructFormIdList.size() == 0) {
            return mapSxList;
        }

        //裁剪顺序
        List<InstructFormCropSort> instructFormCropInfoList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().instructFormIdList(instructFormIdList).build());
        if (CollectionUtil.isNotEmpty(instructFormCropInfoList)) {
            //按照货号 、尺码分组   ----> 统计已排顺序号数量
            Map<String, Map<String, LongSummaryStatistics>> articleNoAndMeasureMapEntryGroup = instructFormCropInfoList
                    .stream()
                    .sorted(Comparator.comparing(InstructFormCropSort::getMeasures))
                    .collect(Collectors.groupingBy(InstructFormCropSort::getArticleNo, Collectors.groupingBy(InstructFormCropSort::getMeasures, Collectors.summarizingLong(InstructFormCropSort::getQuality))));

            //遍历货号
            for (Map.Entry<String, Map<String, LongSummaryStatistics>> articleNoMeasureMapEntry : articleNoAndMeasureMapEntryGroup.entrySet()) {

                //组装数据  --> {"尺码":"数量"}
                Map<String, Long> mapCj = new HashMap<>();
                articleNoMeasureMapEntry.getValue().forEach((measure, summaryStatistics) -> {
                    mapCj.put(measure, summaryStatistics.getSum());
                });

                //组装数据 --> {"货号":[{"尺码":"数量"}]}
                Map<String, Map<String, Long>> mapCS = new HashMap<>();
                mapCS.put(articleNoMeasureMapEntry.getKey(), mapCj);
                mapSxList.add(mapCS);
            }
            log.info("已裁剪订单---->{}:", JSON.toJSONString(mapSxList));
        }

        //返回处理已排的数据
        return mapSxList;
    }


    /**
     * 处理订单数据的 表头和字段
     *
     * @param mapOrderList
     * @param mapSxList
     * @param dataSourceMap
     * @param dataSourceMapExit
     */
    private void handleOrderTitleAndColumn(List<Map<String, Map<String, Long>>> mapOrderList, List<Map<String, Map<String, Long>>> mapSxList, Map<String, DataSource> dataSourceMap, Map<String, DataSource> dataSourceMapExit) {
        //获取表头  mapOrderList:[{"货号-1":{"尺码1":"数量1"}},{"货号-2":{"尺码2":"数量2"}}]

        if (CollUtil.isNotEmpty(mapOrderList) && mapOrderList.size() > 0) {
            for (Map<String, Map<String, Long>> stringMapMapOrderJg : mapOrderList) {

                for (String key : stringMapMapOrderJg.keySet()) {
                    List<Column> columnList = new ArrayList<>();
                    Map<String, Long> map = stringMapMapOrderJg.get(key);


                    for (String keyIn : map.keySet()) {

                        columnList.add(Column.builder().measures(keyIn).count(map.get(keyIn)).build());
                    }
                    Long total = columnList.stream().mapToLong(Column::getCount).sum();
                    dataSourceMap.put(key, DataSource.builder().size("订单数量").column(columnList).total(total).build());
                }
            }
        }

        log.info(">>>>>>>>>>order>>>>>>>>>:{}", JSONUtil.toJsonStr(dataSourceMap));

        if (CollUtil.isNotEmpty(mapSxList) && mapSxList.size() > 0) {
            for (Map<String, Map<String, Long>> stringMapMapCjJg : mapSxList) {

                for (String key : stringMapMapCjJg.keySet()) {
                    List<Column> columnList = new ArrayList<>();
                    Map<String, Long> map = stringMapMapCjJg.get(key);

                    for (String keyIn : map.keySet()) {
                        columnList.add(Column.builder().measures(keyIn).count(map.get(keyIn)).build());
                    }
                    Long total = columnList.stream().mapToLong(Column::getCount).sum();
                    dataSourceMapExit.put(key, DataSource.builder().size("已排数量").column(columnList).total(total).build());
                }
            }
            log.info(">>>>>>>>>>ycj>>>>>>>>>{}:", JSONUtil.toJsonStr(dataSourceMapExit));

        }
    }


    private void getSettingSortJsonNode(ObjectNode resultJson, String countryNameJoint, InstructSettingSort instructSettingSort, String mergingRuleBrandId) {
        //组合
        if (instructSettingSort != null) {
            //组合
            resultJson.put("countryNameJoint", instructSettingSort.getCountryNameJoint());
            resultJson.put("instructSettingSortId", instructSettingSort.getId());
            //顺序号设置类型 numberSettingType true =顺延历史顺序号  false=自定义顺序号

            HashMap<String, Object> orderNumSettingMap = new HashMap<>(2);

            if (instructSettingSort.getMaxNumber() != null) {
                orderNumSettingMap.put("numberSettingType", BooleanEnum.NO.getCode());
                orderNumSettingMap.put("maxNumber", instructSettingSort.getMaxNumber());
            } else {
                orderNumSettingMap.put("numberSettingType", BooleanEnum.YES.getCode());
                orderNumSettingMap.put("maxNumber", "");
            }
            resultJson.putPOJO("orderNumSetting", orderNumSettingMap);


            resultJson.put("markerPropBatchId", instructSettingSort.getMarkerPropBatchId());
            if (StrUtil.isNotBlank(instructSettingSort.getMarkerPropBatchId())) {
                MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(instructSettingSort.getMarkerPropBatchId());
                if (ObjectUtil.isNotEmpty(markerPropBatch)) {
                    resultJson.put("batchNo", markerPropBatch.getBatchNo());
                    resultJson.put("batchName", markerPropBatch.getBatchName());
                }
            } else {
                resultJson.put("batchNo", "");
                resultJson.put("batchName", "");
            }
            resultJson.put("maxNum", instructSettingSort.getMaxNum());
            resultJson.put("minNum", instructSettingSort.getMinNum());
            resultJson.put("mergingRuleBrandId", instructSettingSort.getMergingRuleBrandId());
        } else {
            //组合
            resultJson.put("countryNameJoint", countryNameJoint);
            //顺序号设置类型 numberSettingType true =顺延历史顺序号  false=自定义顺序号
            HashMap<String, Object> orderNumSettingMap = new HashMap<>(2);
            orderNumSettingMap.put("numberSettingType", BooleanEnum.YES.getCode());
            orderNumSettingMap.put("maxNumber", "");
            resultJson.putPOJO("orderNumSetting", orderNumSettingMap);
            resultJson.put("markerPropBatchId", "");
            resultJson.put("batchNo", "");
            resultJson.put("batchName", "");
            resultJson.put("maxNum", 300);
            resultJson.put("minNum", 150);
            resultJson.put("mergingRuleBrandId", mergingRuleBrandId);

        }
    }


    private InstructSettingSort addInstructSettingSort(ObjectNode objectNode, String modelId) {

        String mergingRuleBrandId = objectNode.get("mergingRuleBrandId").asText();

        List<DataMergingRuleCountryViewDto> countryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(mergingRuleBrandId).build());
        String countryIdJoint = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).collect(Collectors.joining(","));
        String countryNameJoint = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryName).collect(Collectors.joining(","));

        Model model = modelBiz.queryById(modelId);

        JsonNode orderNumSettingNode = objectNode.get("orderNumSetting");
        if (ObjectUtil.isEmpty(orderNumSettingNode)) {
            throw new ServiceException("顺序号设置必填");
        }

        Integer numberSettingType = Optional.of(orderNumSettingNode.get("numberSettingType").asInt()).get();
        Integer maxNumber = null;
        if (ObjectUtil.isNotEmpty(numberSettingType) && numberSettingType.equals(BooleanEnum.NO.getCode().intValue())) {
            maxNumber = orderNumSettingNode.get("maxNumber").asInt();
        }

        //唛架批次
        String markerPropBatchId = Optional.of(objectNode.get("markerPropBatchId").asText()).get();
        String batchNo = Optional.of(objectNode.get("batchNo").asText()).get();

        if (StrUtil.isNotBlank(markerPropBatchId)) {
            MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(markerPropBatchId);
            if (ObjectUtil.isNotEmpty(markerPropBatch)) {
                batchNo = markerPropBatch.getBatchNo();
            }
        }

        //分包最大层数设置
        Integer maxNum = Optional.of(objectNode.get("maxNum").asInt()).get();
        if (/*maxNum > 300 || */maxNum < 1) {
//            throw new ServiceException("最大件数区间为1-300");
            throw new ServiceException("分包最大层数设置必须大于0");
        }

        InstructSettingSort instructSettingSort = new InstructSettingSort();
        //编辑进来说明有工作指令单id
        if (objectNode.has("instructFormId")) {

            String instructFormId = objectNode.get("instructFormId").asText();

            instructSettingSort = instructSettingSortBiz.queryByModel(InstructSettingSortQueryDto.builder().instructFormId(instructFormId).build());

            instructSettingSort.setModelId(modelId);
            instructSettingSort.setBrandName(model.getBrandName());
            instructSettingSort.setMergingRuleBrandId(mergingRuleBrandId);
            instructSettingSort.setCountryIdJoint(countryIdJoint);
            instructSettingSort.setCountryNameJoint(countryNameJoint);
            instructSettingSort.setMaxNumber(maxNumber);
            instructSettingSort.setMarkerPropBatchId(markerPropBatchId);
            instructSettingSort.setBatchNo(batchNo);
            instructSettingSort.setMaxNum(maxNum);
            //最小层数默认固定为1
            instructSettingSort.setMinNum(1);
            instructSettingSortBiz.updateById(instructSettingSort);

            //删除之前的订单数据
            List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().eqInstructSettingSortId(instructSettingSort.getId()).build());
            if (CollUtil.isNotEmpty(instructSettingOrders)) {
                instructSettingOrderBiz.removeBatchByIds(instructSettingOrders);
            }

        } else {
            InstructSettingSortAddDto settingSortAddDto = InstructSettingSortAddDto.builder().build();
            settingSortAddDto.setModelId(modelId);
            settingSortAddDto.setBrandName(model.getBrandName());
            settingSortAddDto.setMergingRuleBrandId(mergingRuleBrandId);
            settingSortAddDto.setCountryIdJoint(countryIdJoint);
            settingSortAddDto.setCountryNameJoint(countryNameJoint);
            settingSortAddDto.setMaxNumber(maxNumber);
            settingSortAddDto.setMarkerPropBatchId(markerPropBatchId);
            settingSortAddDto.setBatchNo(batchNo);
            settingSortAddDto.setMaxNum(maxNum);
            //最小层数默认固定为1
            settingSortAddDto.setMinNum(1);

            instructSettingSort = instructSettingSortBiz.add(settingSortAddDto);
        }

        return instructSettingSort;
    }


    private List<InstructSettingOrderAddDto> addInstructSettingOrder(ObjectNode objectNode, String modelId, InstructSettingSort instructSettingSort) {

        //不同货号订单
        ArrayNode orderInfoList = objectNode.withArray("orderInfoList");
        if (CollUtil.isEmpty(orderInfoList)) {
            throw new ServiceException("没有订单数据!");
        }

        //因为业务需求,货号保存有不确定性，使用这个比较对应的较为稳妥
        List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(modelId).build());
        List<String> articleNoList = modelColourGroupList.stream().map(ModelColourGroup::getColourArticleNo).toList();

        //批量保存
        List<InstructSettingOrderAddDto> settingOrderAddDtos = new ArrayList<>();
        for (JsonNode orderInfoNode : orderInfoList) {
            //货号
            String articleNoAndColor = orderInfoNode.get("title").asText();

            // 获取 articleNo货号，之前存在两个货号 -3,-31 在筛选包含contains 会出问题 导致-31数据无法生成 所以现在用equals
            List<String> filterArticleNoList = new ArrayList<>();
            if (orderInfoNode.get("articleNo") != null) {
                String articleNo = orderInfoNode.get("articleNo").asText();
                filterArticleNoList = articleNoList.stream().filter(f -> articleNo.equals(f)).collect(Collectors.toList());
            }
            if (CollUtil.isEmpty(filterArticleNoList)) {
                filterArticleNoList = articleNoList.stream().filter(f -> articleNoAndColor.contains(f)).collect(Collectors.toList());
            }

            //比较货号，获取工作指令单货号
//            List<String> filterArticleNoList = articleNoList.stream().filter(f -> articleNoAndColor.contains(f)).collect(Collectors.toList());
            String articleNo = filterArticleNoList.get(0);

            //尺码拿出来--- >   当前的货号的订单尺码
//            List<String> measuresList = new ArrayList<>();
            HashMap<String, InstructSettingOrderAddDto> measuresAddOrderMap = new HashMap<>();
            handleColumns(modelId, instructSettingSort, orderInfoNode, articleNo, measuresAddOrderMap, settingOrderAddDtos);

            ArrayNode dataSourceArrayNode = orderInfoNode.withArray("dataSource");
            for (JsonNode dataSource : dataSourceArrayNode) {
                handleDataSource(dataSource, measuresAddOrderMap);
            }
        }

        //校验一下合计数据
        settingOrderAddDtos.forEach(f -> {
            int sum = f.getOrderNum() + f.getCutNum() - f.getTrainNum();
            if (f.getSumNum() != sum) {
                throw new ServiceException("合计数量为:" + f.getSumNum() + ",计算的合计数量为:" + sum + ",两者比较不一致");
            }
        });


        //如果是套装，且货号已被拆分，对应货号拆分出来的T1、T2数量是一致的
        Model model = modelBiz.queryById(modelId);
        if (Boolean.TRUE.equals(model.getSuitFlag())) {
            handleSuitData(modelId, settingOrderAddDtos);
        }


        return settingOrderAddDtos;
    }

    private void handleSuitData(String modelId, List<InstructSettingOrderAddDto> settingOrderAddDtos) {
        //将对应的套装货号分组
        Map<String, List<InstructSettingOrderAddDto>> articleNoMap = settingOrderAddDtos.stream().collect(Collectors.groupingBy(InstructSettingOrderAddDto::getArticleNo));
        //获取所有货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(modelId).build());
        Map<String, List<String>> oldArticleNoGroup = modelColourGroups.stream().collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo, Collectors.mapping(ModelColourGroup::getColourArticleNo, Collectors.toList())));
        //遍历套装分组货号
        oldArticleNoGroup.forEach((oldArticleNo, colourArticleNoList) -> {
            //加裁、培训样map
            HashMap<String, Integer> cutOldArticleNoAndMeasureMap = new HashMap<>();
            HashMap<String, Integer> trainOldArticleNoAndMeasureMap = new HashMap<>();

            //将对应货号下面的订单加裁、培训样数据拿出来(这里防止T1 修改了一部分尺码，T2又修改了另一部分尺码)
            colourArticleNoList.forEach(colourArticleNo -> {
                if (articleNoMap.containsKey(colourArticleNo)) {
                    List<InstructSettingOrderAddDto> instructSettingOrderAddDtos = articleNoMap.get(colourArticleNo);
                    if (CollUtil.isNotEmpty(instructSettingOrderAddDtos)) {
                        instructSettingOrderAddDtos.forEach(add -> {
                            if (add.getCutNum() != null && add.getCutNum() > 0) {
                                cutOldArticleNoAndMeasureMap.put(oldArticleNo + "-" + add.getMeasures(), add.getCutNum());
                            }
                            if (add.getTrainNum() != null && add.getTrainNum() > 0) {
                                trainOldArticleNoAndMeasureMap.put(oldArticleNo + "-" + add.getMeasures(), add.getTrainNum());
                            }
                        });
                    }
                }
            });

            //将拿出来的数据全部插入回去
            colourArticleNoList.forEach(colourArticleNo -> {
                if (articleNoMap.containsKey(colourArticleNo)) {
                    List<InstructSettingOrderAddDto> instructSettingOrderAddDtos = articleNoMap.get(colourArticleNo);
                    if (CollUtil.isNotEmpty(instructSettingOrderAddDtos)) {
                        instructSettingOrderAddDtos.forEach(add -> {
                            Integer cutIntger = cutOldArticleNoAndMeasureMap.getOrDefault(oldArticleNo + "-" + add.getMeasures(), 0);
                            Integer trainIntger = trainOldArticleNoAndMeasureMap.getOrDefault(oldArticleNo + "-" + add.getMeasures(), 0);
                            //加裁数量
                            add.setCutNum(cutIntger);
                            //培训样数量
                            add.setTrainNum(trainIntger);
                            //合计数量
                            add.setSumNum(add.getOrderNum() + add.getCutNum() - add.getTrainNum());
                        });
                    }
                }
            });

        });
    }

    private static void handleDataSource(JsonNode dataSource, HashMap<String, InstructSettingOrderAddDto> measuresAddOrderMap) {
        //对应的订单或者裁剪、差异等类型
        String size = dataSource.get("size").asText();

        //加裁数量统计校验 （业务要校验，其实没啥用）
        int cutNumTotal = 0;
        int cutNumSum = 0;

        int trainNumTotal = 0;
        int trainNumSum = 0;
        if (size.equals(DynamicList.CUTNUM.getValue())) {
            cutNumTotal = dataSource.get("total").asInt();
        } else if (size.equals(DynamicList.TRAINNUM.getValue())) {
            trainNumTotal = dataSource.get("total").asInt();
        }


        //尺码数量信息
        ArrayNode columnArrayNode = dataSource.withArray("column");
        for (JsonNode column : columnArrayNode) {

            String measures = column.get("measures").asText();
            //过滤 -- > 尺码 或 合计
            if ("size".equals(measures) || "total".equals(measures)) {
                continue;
            }
            int count = column.get("count").asInt();
            InstructSettingOrderAddDto settingOrderAddDto = measuresAddOrderMap.get(measures);
            settingOrderAddDto.setMeasures(measures);
            handleSize(size, settingOrderAddDto, count);

            if (size.equals(DynamicList.CUTNUM.getValue())) {
                cutNumSum = cutNumSum + count;
            } else if (size.equals(DynamicList.TRAINNUM.getValue())) {
                trainNumSum = trainNumSum + count;
            }
        }

        //校验加裁数量统计和前端计算的加裁数量合计是不是一致
        if (cutNumTotal != cutNumSum) {
            throw new ServiceException("加裁数量合计数量计算错误");
        }

        if (trainNumTotal != trainNumSum) {
            throw new ServiceException("培训样数量合计数量计算错误");
        }
    }

    private static void handleColumns(String modelId, InstructSettingSort instructSettingSort, JsonNode orderInfoNode, String articleNo, HashMap<String, InstructSettingOrderAddDto> measuresAddOrderMap, List<InstructSettingOrderAddDto> settingOrderAddDtos) {
        ArrayNode columns = orderInfoNode.withArray("columns");
        for (JsonNode column : columns) {
            String dataIndex = column.get("dataIndex").asText();
            //过滤 -- > 尺码 和 合计  拿出其余尺码出来如 : S L  X
            if ("size".equals(dataIndex) || "total".equals(dataIndex)) {
                continue;
            }
            //新建对象
            InstructSettingOrderAddDto orderAddDto = InstructSettingOrderAddDto.builder().build();
            orderAddDto.setArticleNo(articleNo);
            orderAddDto.setModelId(modelId);
            orderAddDto.setInstructSettingSortId(instructSettingSort.getId());

            measuresAddOrderMap.put(dataIndex, orderAddDto);
            settingOrderAddDtos.add(orderAddDto);
        }
    }


    private static void handleSize(String size, InstructSettingOrderAddDto settingOrderAddDto, int count) {
        if (size.equals(DynamicList.ORDERNUMBER.getValue())) {
            //订单数量
            settingOrderAddDto.setOrderNum(count);
        } else if (size.equals(DynamicList.EXITORDER.getValue())) {
            //已排数量(裁剪数量)
            settingOrderAddDto.setCropNum(count);
        } else if (size.equals(DynamicList.DIFFORDER.getValue())) {
            //差异数量
            settingOrderAddDto.setDiffNum(count);
        } else if (size.equals(DynamicList.CUTNUM.getValue())) {
            if (count < 0) {
                throw new ServiceException("加裁数量不能小于0");
            }
            //加裁数量
            settingOrderAddDto.setCutNum(count);
            //cutNumSum = cutNumSum + count;
        } else if (size.equals(DynamicList.SUMNUM.getValue())) {
            //合计数量
            settingOrderAddDto.setSumNum(count);
        } else if (size.equals(DynamicList.TRAINNUM.getValue())) {
            if (count < 0) {
                throw new ServiceException("培训样数量不能小于0");
            }
            //培训样数量
            settingOrderAddDto.setTrainNum(count);
            //trainNumSum = trainNumSum + count;
        }
    }


    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }

}
