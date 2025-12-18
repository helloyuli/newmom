package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailSerialViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailViewDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.crop.SubPackageStatus;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.service.InstructBindService;
import com.cnatii.mom.crop.service.PrintCreateService;
import com.cnatii.mom.crop.vo.input.InstructFormPrintCreateVo;
import com.cnatii.mom.crop.vo.output.MeasureQualityVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * 打印创建服务
 *
 * @author WangY
 * @date 2024/10/08
 */
@Service
public class PrintCreateServiceImpl implements PrintCreateService {

    @Resource
    private CropInstructFormBiz cropInstructFormBiz;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Resource
    private ProductModelPartClient productModelPartClient;

    @Resource
    private ProductModelWorkshopCourseClient productModelWorkshopCourseClient;

    @Resource
    private InstructFormPrintBiz instructFormPrintBiz;

    @Resource
    private InstructFromAllBiz instructFromAllBiz;

    @Resource
    private InstructBindService instructBindService;

    @Resource
    private InstructSpreaderDetailBiz instructSpreaderDetailBiz;

    @Resource
    private InstructFormClothBindBiz instructFormClothBindBiz;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private DataMergingRuleCountryClient dataMergingRuleCountryClient;

    @Resource
    private InstructFormAllocationBiz instructFormAllocationBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;


    @Resource
    private ProductCropPlanClient productCropPlanClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    //是否分包
    private static final AtomicBoolean SUBPACKAGE = new AtomicBoolean(false);


    @Override
    public Boolean createPrintNew(InstructFormPrintCreateVo instructFormPrintCreateVo) {
        AtomicBoolean returnBoolean = new AtomicBoolean(true);
        try {


            InstructFormAllocation instructFormAllocation = instructFormAllocationBiz.queryById(instructFormPrintCreateVo.getCropInstructFormAllocationId());
            checkInstructFormAllocation(instructFormAllocation);
            //校验裁剪任务是否已经生成
//            if (checkInstructPrint(instructFormPrintCreateVo, instructFormAllocation)){
//                return returnBoolean.get();
//            }

            //校验
            CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(instructFormPrintCreateVo.getInstructFormId());
            if (ObjectUtil.isEmpty(cropInstructForm)) {
                throw new ServiceException("裁剪任务不存在");
            }


            //校验
            InstructFromAll instructFromAll = instructFromAllBiz.queryById(instructFormAllocation.getCropInstructFormAllId());
            if (ObjectUtil.isEmpty(instructFromAll)) {
                throw new ServiceException("裁剪指令单不存在");
            }
            //裁次
            instructFormPrintCreateVo.setCropTimes(instructFromAll.getCropTimes());


            //查询国家
            InstructSettingSortViewDto instructSettingSortViewDto = productCropPlanTimesClient.queryCountry(ProductCropPlanTimesQueryDto.builder().eqModelId(cropInstructForm.getModelId()).cropPlanId(cropInstructForm.getProductCropPlanId()).build());
            List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(instructSettingSortViewDto.getMergingRuleBrandId()).build());
            setCountryInfo(instructFormPrintCreateVo, ruleCountryViewDtos);


            //查询裁片、分包规则设置
            List<String> partCodeList = initPartCodeList(cropInstructForm, instructFormAllocation);
            List<ModelPartViewDto> modelPartViewDtoList = productModelPartClient.queryList(ModelPartQueryDto.builder().modelId(cropInstructForm.getModelId()).partCodeList(partCodeList).build());
            List<ModelPartViewDto> modelPartViewDtos = checkItemNumber(modelPartViewDtoList);


            //裁片流向主要是为了展示菲票上面的裁片流向 只查流向上勾选的裁片
            List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtoList = productModelWorkshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder().eqModelId(cropInstructForm.getModelId()).modelPartIdList(modelPartViewDtoList.stream().map(ModelPartViewDto::getId).collect(Collectors.toList())).showStatus(true).status(true).build());
            Map<String, List<ModelWorkshopCourseViewDto>> modelPartIdGroup = getModelPartIdGroupMap(modelWorkshopCourseViewDtoList);

            //查询菲票颜色赋值
            setItemColor(cropInstructForm);


            //查询主身布种
            Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropInstructForm.getModelId()).colourArticleNoList(List.of(instructFormAllocation.getArticleNo())).build());


            //查询裁剪计划信息
            ProductCropPlanTimesViewDto productCropPlanTimesViewDto;

            //非A布种过滤小于当前床次的所绑定的历史数据
            Map<String, List<InstructBindDetailViewDto>> measuresGroupMap = new HashMap<>();


            //校验获取 A布种或非A布种
            //查询裁剪计划信息
//            if (articleNoIndexPartCode.getOrDefault(cropInstructForm.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(cropInstructForm.getPartCode())) {
//                productCropPlanTimesViewDto = checkMainPartCodeInfo(cropInstructForm);
//            } else {
            //组装裁次裁剪详情数据
            productCropPlanTimesViewDto = instructBindService.queryPlanTimesByPrintCreateVo(instructFormPrintCreateVo, instructFormAllocation.getArticleNo());
            checkProductCropPlanTimes(productCropPlanTimesViewDto);

            //非A绑定数据
            //非A布种绑定数据（需要查询对应的布种、裁剪计划是同一个下），因为两个任务绑定同一个顺序号，编号是递增的
            List<InstructBindDetailViewDto> instructBindDetailList = instructBindService.queryListByInfo(InstructBindQueryDto.builder().cropPlanId(cropInstructForm.getProductCropPlanId()).partCode(instructFormAllocation.getPartCode()).build());
            checkInstructBindDetail(instructBindDetailList);
            //过滤小于当前床次的所绑定的历史数据
            measuresGroupMap = instructBindDetailList.stream().collect(Collectors.groupingBy(InstructBindDetailViewDto::getMeasures));

            //生成菲票是按照卷包的
            checkPrint(instructFormPrintCreateVo, productCropPlanTimesViewDto);
//            }

            //卷包菲票查询
            //生成菲票是按照卷包的
            Map<String, List<InstructFormClothBind>> measuresClothBindGroupMap = new HashMap<>();
            if (instructFormPrintCreateVo.getButtonPrintType() != null && instructFormPrintCreateVo.getButtonPrintType().equals(2)) {
                InstructFormClothBindQueryDto formClothBindQueryDto = InstructFormClothBindQueryDto
                        .builder()
                        .eqInstructSpreaderDetailId(instructFormPrintCreateVo.getSpreaderDetailId())
                        .bedNumber(instructFormPrintCreateVo.getBedNumber())
                        .build();
                List<InstructFormClothBind> instructFormClothBindList = instructFormClothBindBiz.queryList(formClothBindQueryDto);
                if (CollUtil.isEmpty(instructFormClothBindList)) {
                    throw new ServiceException("卷包菲票未正常绑定数据");
                }

                if (CollUtil.isNotEmpty(instructFormClothBindList)) {
                    measuresClothBindGroupMap = instructFormClothBindList.stream().collect(Collectors.groupingBy(InstructFormClothBind::getMeasures));
                }

                //直接先删除没事，后面用不到这个id
                List<String> instructFormClothBindIdList = instructFormClothBindList.stream().map(InstructFormClothBind::getId).toList();
                //卷包菲票绑定的中转表数据直接删除原有的数据
                instructFormClothBindBiz.removeBatchByIds(instructFormClothBindIdList);
            }


            //查询拉布详情数据
            List<InstructSpreaderDetail> instructSpreaderDetails = instructSpreaderDetailBiz.queryList(InstructSpreaderDetailQueryDto.builder()/*.cropInstructFormAllocationId(instructFormPrintCreateVo.getCropInstructFormAllocationId())*/.eqInstructFormId(instructFormPrintCreateVo.getInstructFormId()).build());
            //过滤的合并件数
            int filterStartMergeStorey = instructSpreaderDetails.stream().filter(f -> f.getBedNum() < instructFormPrintCreateVo.getBedNumber()).mapToInt(InstructSpreaderDetail::getSpreaderStorey).sum();

            //5----------------组装处理数据
            Map<String, List<ProductCropPlanTimesDetailViewDto>> measuresCropPlanTimesDetailGroup = productCropPlanTimesViewDto.getTimesDetailList().stream().collect(Collectors.groupingBy(ProductCropPlanTimesDetailViewDto::getMeasures));
            //保存新增的菲票数据
            List<InstructFormPrintAddDto> instructFormPrintSaveList = new ArrayList<>();
            //尺码、裁剪计划详情
            //加工方案临时变量
            Map<String, List<ModelWorkshopCourseViewDto>> finalModelPartIdGroup = modelPartIdGroup;
            //卷包菲票映射关系
            Map<String, List<InstructFormClothBind>> finalMeasuresClothBindGroupMap = measuresClothBindGroupMap;
            //非A布种过滤小于当前床次的所绑定的历史数据临时变量
            Map<String, List<InstructBindDetailViewDto>> finalMeasuresGroupMap = measuresGroupMap;

            //拉布菲票备注
            String printMemo = getPrintMemo(instructFormPrintCreateVo, instructSpreaderDetails);

            //遍历处理菲票数据
            measuresCropPlanTimesDetailGroup.forEach((measures, planTimesDetailViewDtoList) -> {

                planTimesDetailViewDtoList.forEach(planTimesDetailViewDto -> {
                    checkPrintInfo(instructFormPrintCreateVo, planTimesDetailViewDto);


                    modelPartViewDtos.forEach(modelPartViewDto -> {
                        //生成菲票状态 0-否  1-是  默认是
                        if (Boolean.TRUE.equals(modelPartViewDto.getGeneratePrintStatus())) {

                            //裁片流向获取  -->  取值加工方案历史已有的
                            String flowDirection = setFlowDirection(instructFormPrintCreateVo, modelPartViewDto, finalModelPartIdGroup);


                            //组装数据
                            InstructFormPrintAddDto formPrintAddDto = InstructFormPrintAddDto.builder().build();
                            formPrintAddDto
                                    .setParentId(IdUtil.getSnowflakeNextIdStr())
                                    .setCropInstructFormAllocationId(instructFormPrintCreateVo.getCropInstructFormAllocationId())
                                    .setInstructFormId(cropInstructForm.getId())
                                    .setCropCode(cropInstructForm.getCropCode())
                                    .setCropPlanTimesId(cropInstructForm.getCropPlanTimesId())
                                    .setBedNumber(instructFormPrintCreateVo.getBedNumber())
                                    .setArticleNo(instructFormAllocation.getArticleNo())
                                    .setPrintMemo(printMemo)
                                    .setMeasures(planTimesDetailViewDto.getMeasures())
                                    .setColor(cropInstructForm.getColourDetails())
                                    .setItemColour(cropInstructForm.getItemColour())
                                    .setModelPartId(modelPartViewDto.getId())
                                    .setModelPartCode(modelPartViewDto.getPartCode())
                                    .setModelPartName(modelPartViewDto.getPartName())
                                    .setModelId(cropInstructForm.getModelId())
                                    .setModelCode(cropInstructForm.getModelCode())
                                    .setCropTimes(instructFromAll.getCropTimes())
                                    .setPartCode(instructFormAllocation.getPartCode())
                                    .setCountry(instructFormPrintCreateVo.getCountryNameJoint())
                                    .setCountryIdJoint(instructFormPrintCreateVo.getCountryIdJoint())
                                    .setCountryCodeJoint(instructFormPrintCreateVo.getCountryCodeJoint())
                                    .setPrintNumber(0)
                                    .setFlowDirection(flowDirection)
                                    .setFlowingIdJoint(String.valueOf(cropInstructForm.getFlowingId()));
//                                    .setPiecesCopy(instructFormPrintCreateVo.getBedNumber() + "/" + instructFormPrintCreateVo.getBedNumber())


                            //非A布种菲票生成
                            notAPrintProcess(instructFormPrintCreateVo,
                                    instructFormPrintSaveList,
                                    finalMeasuresClothBindGroupMap,
                                    planTimesDetailViewDto,
                                    modelPartViewDto,
                                    formPrintAddDto,
                                    finalMeasuresGroupMap.get(planTimesDetailViewDto.getMeasures()));


//                            initPrint(instructFormPrintCreateVo, planTimesDetailViewDto, modelPartViewDto, articleNoIndexPartCode, cropInstructForm, formPrintAddDto, instructFormPrintSaveList, finalMeasuresClothBindGroupMap, filterStartMergeStorey, finalMeasuresGroupMap);
                        }
                    });

                });
            });

            batchAddPrint(instructFormPrintSaveList, cropInstructForm);

        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return returnBoolean.get();
    }

    private String getPrintMemo(InstructFormPrintCreateVo instructFormPrintCreateVo, List<InstructSpreaderDetail> instructSpreaderDetails) {
        String printMemo = "";
        List<String> printMemoList = instructSpreaderDetails.stream().filter(f -> f.getId().equals(instructFormPrintCreateVo.getSpreaderDetailId())).map(InstructSpreaderDetail::getPrintMemo).toList();
        if (CollUtil.isNotEmpty(printMemoList)) {
            printMemo = printMemoList.get(0);
        }
        return printMemo;
    }

    private static void checkProductCropPlanTimes(ProductCropPlanTimesViewDto productCropPlanTimesViewDto) {
        if (ObjectUtil.isEmpty(productCropPlanTimesViewDto)) {
            throw new ServiceException("非A布种绑定A布种裁剪计划信息不存在");
        }
    }

    private static void checkInstructBindDetail(List<InstructBindDetailViewDto> instructBindDetailList) {
        if (CollectionUtil.isEmpty(instructBindDetailList)) {
            throw new ServiceException("历史信息不存在");
        }
    }

    private ProductCropPlanTimesViewDto checkMainPartCodeInfo(CropInstructForm cropInstructForm) {
        ProductCropPlanTimesViewDto productCropPlanTimesViewDto;
        //拿裁剪任务单查裁次
        productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto.builder().id(cropInstructForm.getCropPlanTimesId()).partCode(cropInstructForm.getPartCode()).build());
        if (ObjectUtil.isEmpty(productCropPlanTimesViewDto)) {
            throw new ServiceException("A布种裁剪计划信息不存在");
        }
        //校验件数是否异常  171:20,172:30
        //仅仅校验关联顺序号格式是否正常
        String[] checkSqs = productCropPlanTimesViewDto.getTimesDetailList().get(0).getSortQuality().split(",");
        checkSqs(checkSqs);
        return productCropPlanTimesViewDto;
    }

//    private void initPrint(InstructFormPrintCreateVo instructFormPrintCreateVo, ProductCropPlanTimesDetailViewDto planTimesDetailViewDto, ModelPartViewDto modelPartViewDto, Map<String, String> articleNoIndexPartCode, CropInstructForm cropInstructForm, InstructFormPrintAddDto formPrintAddDto, List<InstructFormPrintAddDto> instructFormPrintSaveList, Map<String, List<InstructFormClothBind>> finalMeasuresClothBindGroupMap, int filterStartMergeStorey, Map<String, List<InstructBindDetailViewDto>> finalMeasuresGroupMap) {
//
//        //非A布种菲票生成
//        notAPrintProcess(instructFormPrintCreateVo,
//                instructFormPrintSaveList,
//                finalMeasuresClothBindGroupMap,
//                planTimesDetailViewDto,
//                modelPartViewDto,
//                formPrintAddDto,
//                finalMeasuresGroupMap.get(planTimesDetailViewDto.getMeasures()));
//
//    }

    private static String setFlowDirection(InstructFormPrintCreateVo instructFormPrintCreateVo, ModelPartViewDto modelPartViewDto, Map<String, List<ModelWorkshopCourseViewDto>> finalModelPartIdGroup) {
        String flowDirection = "";
        List<ModelWorkshopCourseViewDto> courseViewDtos = finalModelPartIdGroup.get(modelPartViewDto.getId());
        if (CollUtil.isNotEmpty(courseViewDtos)) {
            flowDirection = courseViewDtos.stream().sorted(Comparator.comparing(ModelWorkshopCourseViewDto::getDataWorkshopSort)).map(ModelWorkshopCourseViewDto::getDataWorkshopAbbreviation).collect(Collectors.joining(","));
        }
        instructFormPrintCreateVo.setFlowDirection(flowDirection);
        return flowDirection;
    }

    private static void checkPrintInfo(InstructFormPrintCreateVo instructFormPrintCreateVo, ProductCropPlanTimesDetailViewDto planTimesDetailViewDto) {
        if (!instructFormPrintCreateVo.getCropPlanTimesId().equals(planTimesDetailViewDto.getCropPlanTimesId())) {
            throw new ServiceException("裁剪任务主键，裁床，与拉布记录不一致;");
        }

        //校验数据
        if (planTimesDetailViewDto.getSortNumber() == null) {
            throw new ServiceException("顺序号不能为空");
        }
        if (planTimesDetailViewDto.getCurrentStorey() == 0 || planTimesDetailViewDto.getSizeMarker() == 0) {
            throw new ServiceException("层数或唛架配比不能为0");
        }
    }

    private void checkPrint(InstructFormPrintCreateVo instructFormPrintCreateVo, ProductCropPlanTimesViewDto productCropPlanTimesViewDto) {
        if (instructFormPrintCreateVo.getButtonPrintType() != null && instructFormPrintCreateVo.getButtonPrintType().equals(2)) {
            if (StrUtil.isBlank(productCropPlanTimesViewDto.getSpreaderDetailId())) {
                //id来源 组装裁次裁剪详情数据
                throw new ServiceException("没有拉布不能打印菲票");
            }
            //查询拉布详情数据
            InstructSpreaderDetail instructSpreaderDetail = instructSpreaderDetailBiz.queryById(productCropPlanTimesViewDto.getSpreaderDetailId());
            //一般不会出现这种拉布没有
            if (ObjectUtil.isEmpty(instructSpreaderDetail)) {
                throw new ServiceException("没有拉布不能打印菲票");
            }


            //校验件数是否异常  171:20,172:30
            //仅仅校验关联顺序号格式是否正常
            String[] checkSqs = productCropPlanTimesViewDto.getTimesDetailList().get(0).getSortQuality().split(",");
            checkSqs(checkSqs);
        }
    }

    private static void checkSqs(String[] checkSqs) {
        for (String checkSq : checkSqs) {
            if (checkSq.split(":").length != 2) {
                throw new ServiceException("顺序号对应的件数数据格式异常");
            }
        }
    }

    private void setItemColor(CropInstructForm cropInstructForm) {
//        if (StrUtil.isBlank(cropInstructForm.getItemColour())) {
        HashMap<String, List<String>> stringListMap = new HashMap<>();
        stringListMap.put(cropInstructForm.getModelId(), Collections.singletonList(cropInstructForm.getPartCode()));
        HashMap<String, HashMap<String, String>> bomColorMap = productModelBomClient.queryModelBomInstructMap(ModelBomQueryDto.builder().modelId(cropInstructForm.getModelId()).articleNoList(Collections.singletonList(cropInstructForm.getArticleNo())).modelBomInstructCondition(stringListMap).build());
        if (CollUtil.isNotEmpty(bomColorMap)) {
            HashMap<String, String> colorMap = bomColorMap.get(cropInstructForm.getModelId() + "-" + cropInstructForm.getPartCode() + "-" + cropInstructForm.getArticleNo());
            if (colorMap != null) {
                cropInstructForm.setItemColour(colorMap.get("itemColour"));
            }
        }
//        }
    }

    private Map<String, List<ModelWorkshopCourseViewDto>> getModelPartIdGroupMap(List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtoList) {
        Map<String, List<ModelWorkshopCourseViewDto>> modelPartIdGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(modelWorkshopCourseViewDtoList)) {
            //设置基础数据工段的排序(裁片流向需要按照工段设置的生成)
            List<String> dataWorkshopIdList = modelWorkshopCourseViewDtoList.stream().map(ModelWorkshopCourseViewDto::getDataWorkshopId).distinct().toList();
            List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(dataWorkshopIdList).build());
            if (CollUtil.isNotEmpty(workshopViewDtos)) {
                Map<String, Integer> integerMap = workshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, DataWorkshopViewDto::getSort));
                modelWorkshopCourseViewDtoList.forEach(modelWorkshopCourseViewDto -> {
                    Integer integer = integerMap.get(modelWorkshopCourseViewDto.getDataWorkshopId());
                    modelWorkshopCourseViewDto.setDataWorkshopSort(integer == null ? 0 : integer);
                });
            }
            //裁片处理
            modelPartIdGroup = modelWorkshopCourseViewDtoList.stream().collect(Collectors.groupingBy(ModelWorkshopCourseViewDto::getModelPartId));
        }
        return modelPartIdGroup;
    }

    private static List<ModelPartViewDto> checkItemNumber(List<ModelPartViewDto> modelPartViewDtoList) {
        //校验分包数量是否异常
        if (CollectionUtil.isEmpty(modelPartViewDtoList) || modelPartViewDtoList.stream().noneMatch(f -> f.getItemNumber() >= 0 || f.getMaxItemNumber() >= 0)) {
            throw new ServiceException("分包规则不存在 或 小包码分包规则设置为0");
        }
        List<ModelPartViewDto> modelPartViewDtos = modelPartViewDtoList.stream().filter(ModelPartViewDto::getGeneratePrintStatus).toList();
        if (CollUtil.isEmpty(modelPartViewDtos)) {
            throw new ServiceException("当前款所有裁片没有支持生成菲票的状态");
        }
        return modelPartViewDtos;
    }

    private List<String> initPartCodeList(CropInstructForm cropInstructForm, InstructFormAllocation instructFormAllocation) {

        List<String> partCodeList = new ArrayList<>();
        if (StrUtil.isNotBlank(instructFormAllocation.getMergeHostAllocationId())) {
            partCodeList.add(instructFormAllocation.getPartCode());
        } else {

            //如果是套装合裁的，对应的布种不需要生成菲票，这里加一个过滤
            InstructFormAllocation formAllocation = instructFormAllocationBiz.queryByModel(InstructFormAllocationQueryDto.builder().mergeHostAllocationId(instructFormAllocation.getId()).build());

            partCodeList.add(cropInstructForm.getPartCode());
            if (StrUtil.isNotBlank(cropInstructForm.getPartCodeMemo()) && Objects.isNull(formAllocation)) {
                //多个布种合裁,用字符拆开，不然就查询不到对应布种的裁片
                char[] partCodeMemoChars = cropInstructForm.getPartCodeMemo().toCharArray();
                for (char partCodeChar : partCodeMemoChars) {
                    partCodeList.add(String.valueOf(partCodeChar));
                }
            }
        }
        return partCodeList;
    }

    private static void setCountryInfo(InstructFormPrintCreateVo instructFormPrintCreateVo, List<DataMergingRuleCountryViewDto> ruleCountryViewDtos) {
        if (CollUtil.isNotEmpty(ruleCountryViewDtos)) {
            instructFormPrintCreateVo.setCountryNameJoint(ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryName).collect(Collectors.joining(",")));
            instructFormPrintCreateVo.setCountryCodeJoint(ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryCode).collect(Collectors.joining(",")));
            instructFormPrintCreateVo.setCountryIdJoint(ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).collect(Collectors.joining(",")));
        }
    }

//    private boolean checkInstructPrint(InstructFormPrintCreateVo instructFormPrintCreateVo, InstructFormAllocation instructFormAllocation) {
//        QueryWrapper<InstructFormPrint> queryWrapper = new QueryWrapper<InstructFormPrint>().select("count(1) as count").eq("bed_number", instructFormPrintCreateVo.getBedNumber()).eq("crop_instruct_form_allocation_id", instructFormAllocation.getId());
//        if (instructFormPrintBiz.count(queryWrapper) > 0) {
//
//            //如果是卷包生成,需要先删除卷包绑定数据
//            if (instructFormPrintCreateVo.getButtonPrintType() != null && instructFormPrintCreateVo.getButtonPrintType().equals(2)) {
//                List<InstructFormClothBind> formClothBinds = instructFormClothBindBiz.queryList(InstructFormClothBindQueryDto.builder().eqInstructSpreaderDetailId(instructFormPrintCreateVo.getSpreaderDetailId()).bedNumber(instructFormPrintCreateVo.getBedNumber()).build());
//                if (CollUtil.isEmpty(formClothBinds)) {
//                    //删除历史绑定的数据，让他们再次绑定
//                    instructFormClothBindBiz.removeBatchByIds(formClothBinds);
//                }
//            }
//
//            return true;
//        }
//        return false;
//    }

    private static void checkInstructFormAllocation(InstructFormAllocation instructFormAllocation) {
        //校验
        if (ObjectUtil.isEmpty(instructFormAllocation)) {
            throw new ServiceException("裁剪任务分配不存在");
        }
    }

    /**
     * 菲票合并
     *
     * @param bedNumber
     * @param articleNoAndMeasureAndSerialNumberMap
     * @param timesIdList
     */
    @Override
    public void printMerge(Integer bedNumber, HashMap<String, InstructFormCropSortViewDto> articleNoAndMeasureAndSerialNumberMap, HashSet<String> timesIdList) {


        //查询裁剪任务
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto.builder().cropPlanTimesIdList(new ArrayList<>(timesIdList)).build());

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(cropInstructForms.get(0).getModelId()).colourArticleNoList(articleNoAndMeasureAndSerialNumberMap.values().stream().map(InstructFormCropSortViewDto::getArticleNo).distinct().toList()).build());


        Map<String, Integer> formIdAndFlowingIdMap = cropInstructForms.stream().filter(f -> articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).collect(Collectors.toMap(CropInstructForm::getId, CropInstructForm::getFlowingId));

        //查询所有的需要合并的菲票(仅针对A布种)
        List<Integer> nextIdList = articleNoAndMeasureAndSerialNumberMap.values().stream().map(InstructFormCropSortViewDto::getSerialNumber).distinct().toList();
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder().bedNumber(bedNumber).nextIdList(nextIdList).cropPlanTimesIdList(new ArrayList<>(timesIdList)).build());
        //货号/颜色/尺码/顺序号、裁片 相同  ------------>   任务id不同，两条菲票信息自动合并成一条记录
        Map<String, Map<String, List<InstructFormPrint>>> mergeAndPartIdGroup = instructFormPrints.stream().filter(f -> articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).collect(Collectors.groupingBy(g -> g.getArticleNo() + "-" + g.getMeasures() + "-" + g.getNextId(), Collectors.groupingBy(InstructFormPrint::getModelPartId)));


        //新增数据
        List<InstructFormPrintAddDto> instructFormPrintSaveList = new ArrayList<>();
        //删除菲票
        List<String> delPrintIdList = new ArrayList<>();
        //遍历合并的顺序号 key = 货号+尺码+顺序号
        articleNoAndMeasureAndSerialNumberMap.forEach((key, sortViewDto) -> {

            //对应的需要合并的菲票
            Map<String, List<InstructFormPrint>> partIdNumberGroup = mergeAndPartIdGroup.get(key);
            if (partIdNumberGroup == null) {
                return;
            }

            //查询裁片信息
            List<ModelPartViewDto> modelPartViewDtos = productModelPartClient.queryList(ModelPartQueryDto.builder().modelId(sortViewDto.getModelId()).idList(partIdNumberGroup.keySet().stream().toList()).build());
            Map<String, ModelPartViewDto> modelPartViewDtoMap = modelPartViewDtos.stream().collect(Collectors.toMap(ModelPartViewDto::getId, Function.identity()));

            partIdNumberGroup.forEach((partId, instructFormPrintList) -> {

                ModelPartViewDto modelPartViewDto = modelPartViewDtoMap.get(partId);
                if (ObjectUtil.isEmpty(modelPartViewDto)) {
                    return;
                }

                //当前顺序号有对应的数量
                int number = instructFormPrintList.stream().mapToInt(InstructFormPrint::getNumber).sum();
                //任务id 拼接
                String folwingIdJoint = instructFormPrintList.stream().map(m -> String.valueOf(formIdAndFlowingIdMap.get(m.getInstructFormId()))).distinct().sorted().collect(Collectors.joining("/"));

                //不分包菲票直接相加
//                if (modelPartViewDto.getItemNumber() < number) {
//
//                }


                InstructFormPrint instructFormPrint = instructFormPrintList.get(0);
                //组装数据
                InstructFormPrintAddDto formPrintAddDto = InstructFormPrintAddDto.builder().build();
                formPrintAddDto
                        .setParentId(IdUtil.getSnowflakeNextIdStr())
                        .setCropInstructFormAllocationId(instructFormPrint.getCropInstructFormAllocationId())
                        .setInstructFormId(instructFormPrint.getInstructFormId())
                        .setCropCode(instructFormPrint.getCropCode())
                        .setCropPlanTimesId(instructFormPrint.getCropPlanTimesId())
                        .setBedNumber(instructFormPrint.getBedNumber())
                        .setArticleNo(instructFormPrint.getArticleNo())
                        .setMeasures(instructFormPrint.getMeasures())
                        .setColor(instructFormPrint.getColor())
                        .setItemColour(instructFormPrint.getItemColour())
                        .setModelPartId(instructFormPrint.getId())
                        .setModelPartCode(instructFormPrint.getPartCode())
                        .setModelPartName(instructFormPrint.getModelPartName())
                        .setModelId(instructFormPrint.getModelId())
                        .setModelCode(instructFormPrint.getModelCode())
                        .setCropTimes(instructFormPrint.getCropTimes())
                        .setPartCode(instructFormPrint.getPartCode())
                        .setCountry(instructFormPrint.getCountry())
                        .setCountryIdJoint(instructFormPrint.getCountryIdJoint())
                        .setCountryCodeJoint(instructFormPrint.getCountryCodeJoint())
                        .setPrintNumber(0)
                        .setFlowDirection(instructFormPrint.getFlowDirection())
                        .setFlowingIdJoint(folwingIdJoint);


                //虚拟数据，和下面的方法做兼容
                ProductCropPlanTimesDetailViewDto planTimesDetailViewDto = ProductCropPlanTimesDetailViewDto.builder().build();
                planTimesDetailViewDto.setSizeMarker(1);
                planTimesDetailViewDto.setSortQuality(sortViewDto.getSerialNumber() + ":" + number);
                planTimesDetailViewDto.setSortNumber(String.valueOf(sortViewDto.getSerialNumber()));
                InstructFormPrintCreateVo instructFormPrintCreateVo = InstructFormPrintCreateVo.builder().build();
                instructFormPrintCreateVo.setSpreaderStorey(number);

                //A布种菲票核心 生成计算方式
                generateCalculation(instructFormPrintCreateVo,
                        0,
                        instructFormPrintSaveList,
                        planTimesDetailViewDto,
                        modelPartViewDto,
                        formPrintAddDto);


                //合并之后，需要删除的顺序号
                delPrintIdList.addAll(instructFormPrintList.stream().map(InstructFormPrint::getId).toList());
            });
        });

        if (CollUtil.isNotEmpty(instructFormPrintSaveList)) {
            instructFormPrintBiz.batchAdd(instructFormPrintSaveList);
        }

        if (CollUtil.isNotEmpty(delPrintIdList)) {
            //删除phi票
            instructFormPrintBiz.removeByIds(delPrintIdList);
        }
    }

    private void generateCloth(List<InstructFormPrintAddDto> instructFormPrintSaveList, Map<String, List<InstructFormClothBind>> finalMeasuresClothBindGroupMap, ProductCropPlanTimesDetailViewDto planTimesDetailViewDto, InstructFormPrintAddDto formPrintAddDto) {
        //尺码对应的件数
        List<MeasureQualityVo> measureQualityVoList = Arrays.stream(planTimesDetailViewDto.getSortQuality().split(",")).map(m -> {
            if (m.split(":").length != 2) {
                throw new ServiceException("顺序号对应的件数数据格式异常");
            }
            return MeasureQualityVo.builder().serialNumber(Integer.valueOf(m.split(":")[0])).qualityPlan(Integer.valueOf(m.split(":")[1])).qualityBind(Integer.valueOf(m.split(":")[1])).build();
        }).toList();
        //顺序号对应尺码
        Map<Integer, MeasureQualityVo> measureQualitySerialNumberMap = measureQualityVoList.stream().collect(Collectors.toMap(MeasureQualityVo::getSerialNumber, Function.identity(), (k1, k2) -> k2));

        //工作指令单关联顺序号  字段格式: 100/102/103/105
        String[] nextIds = planTimesDetailViewDto.getSortNumber().split("/");

        //按照卷包生成菲票
        Map<Integer, List<InstructFormClothBind>> nextIdClothBindGroupMap = getIntegerListMap(CollUtil.isNotEmpty(finalMeasuresClothBindGroupMap), finalMeasuresClothBindGroupMap, planTimesDetailViewDto);

        for (String nextId : nextIds) {
            //设置卷包的菲票数据
            //生成卷包菲票数据
            generateClothFormPrint(instructFormPrintSaveList, formPrintAddDto, nextIdClothBindGroupMap, Integer.parseInt(nextId), measureQualitySerialNumberMap.get(Integer.valueOf(nextId)), formPrintAddDto.getPiecesCopy());
        }
    }


    /**
     * 非A布种菲票生成
     *
     * @param instructFormPrintCreateVo
     * @param instructFormPrintSaveList
     * @param finalMeasuresClothBindGroupMap
     * @param planTimesDetailViewDto
     * @param modelPartViewDto
     * @param formPrintAddDto
     * @param instructBindDetailViewDtos
     */
    private void notAPrintProcess(InstructFormPrintCreateVo instructFormPrintCreateVo,
                                  List<InstructFormPrintAddDto> instructFormPrintSaveList,
                                  Map<String, List<InstructFormClothBind>> finalMeasuresClothBindGroupMap,
                                  ProductCropPlanTimesDetailViewDto planTimesDetailViewDto,
                                  ModelPartViewDto modelPartViewDto,
                                  InstructFormPrintAddDto formPrintAddDto,
                                  List<InstructBindDetailViewDto> instructBindDetailViewDtos) {
        //1-3 解析绑定数据 (按照床次分组，按照顺序号分组)
        //所有绑定
        Map<Integer, List<InstructBindDetailSerialViewDto>> allSerialNumberGroupMap = new HashMap<>();
        //历史绑定
        Map<Integer, List<InstructBindDetailSerialViewDto>> historySerialNumberGroupMap = new HashMap<>();
        //解析绑定数据 (按照床次分组，按照顺序号分组)
        handleGetSerialNumber(instructFormPrintCreateVo, instructBindDetailViewDtos, allSerialNumberGroupMap, historySerialNumberGroupMap);

        //按照卷包生成菲票
        Map<Integer, List<InstructFormClothBind>> nextIdClothBindGroupMap = getIntegerListMap(instructFormPrintCreateVo.getButtonPrintType().equals(2) && CollUtil.isNotEmpty(finalMeasuresClothBindGroupMap), finalMeasuresClothBindGroupMap, planTimesDetailViewDto);

        //1、前置数据处理
        //1-1 小包码规则
        String[] nextIds = planTimesDetailViewDto.getSortNumber().split("/");

        //1-2 顺序号尺码对应的件数
        //尺码对应的件数 100:20@30
        Map<Integer, MeasureQualityVo> measureQualityVoMap = getIntegerMeasureQualityVoMap(planTimesDetailViewDto);

        //2、小包码数据组装处理
        for (String nextId : nextIds) {
            //顺序号
            int nextIdNum = Integer.parseInt(nextId);

            // 件/份计算
            MeasureQualityVo measureQualityVo = measureQualityVoMap.get(nextIdNum);

            //第一床(非A布种件份)
            String piecesCopy = "1";
            if (!instructFormPrintCreateVo.getBedNumber().equals(1)) {
                //所有存在的顺序信息           这样做可能会有点问题,但是我先这样做吧,沿用以前的(统计当前顺序号在所在床次的数量)
                HashSet<String> instructBindIdList = new HashSet<>();
                instructBindDetailViewDtos.forEach(instructBindDetailViewDto -> {
                    List<InstructBindDetailSerialViewDto> instructBindDetailSerialViewDtoList = instructBindDetailViewDto.getInstructBindDetailSerialViewDtoList();
                    if (CollectionUtil.isNotEmpty(instructBindDetailSerialViewDtoList)) {
                        List<InstructBindDetailSerialViewDto> instructBindDetailSerialViewDtoListLast = instructBindDetailSerialViewDtoList.stream().filter(instructBindDetailSerialViewDto -> instructBindDetailSerialViewDto.getSerialNumber().equals(nextIdNum)).collect(Collectors.toList());
                        if (CollUtil.isNotEmpty(instructBindDetailSerialViewDtoListLast)) {
                            //如果有匹配的顺序号，添加计算
                            instructBindIdList.add(instructBindDetailViewDto.getInstructBindId());
                        }
                    }
                });
                //和之前统计差不多意思(最后都是查询这个顺序号存在绑定的床次数据)
                //其他床次
                piecesCopy = instructBindIdList.size() + "";
            }
            formPrintAddDto.setPiecesCopy(piecesCopy);


            //历史绑定数量
            int historyNumberSum = 0;
            List<InstructBindDetailSerialViewDto> instructBindDetailSerialViewDtoLast = allSerialNumberGroupMap.get(nextIdNum);
            //当前顺序号在上一床不存在(相当于没绑定)
            if (ObjectUtil.isNotEmpty(instructBindDetailSerialViewDtoLast)) {
                List<InstructBindDetailSerialViewDto> instructBindDetailSerialViewDtoLastHis = historySerialNumberGroupMap.get(nextIdNum);
                if (CollUtil.isNotEmpty(instructBindDetailSerialViewDtoLastHis)) {
                    //历史数据
                    historyNumberSum = instructBindDetailSerialViewDtoLastHis.stream().mapToInt(InstructBindDetailSerialViewDto::getQualityBind).sum();
                }
            }

            //非主身规则计算
            if (instructFormPrintCreateVo.getButtonPrintType().equals(1)
                    || (instructFormPrintCreateVo.getButtonPrintType().equals(2)
                    && modelPartViewDto.getClothPrintRulesStatus() != null
                    && modelPartViewDto.getClothPrintRulesStatus())) {

                //顺序号绑定的计划总件数件数
                Integer qualityPlan = measureQualityVo.getQualityPlan();
                //顺序号当前 绑定的件数
                Integer qualityBind = measureQualityVo.getQualityBind();

                //小包菲票菲票核心 生成计算方式
                //生成菲票数据
                generatePrint(instructFormPrintSaveList,
                        modelPartViewDto,
                        formPrintAddDto,
                        historyNumberSum,
                        qualityBind,
                        qualityPlan,
                        Integer.valueOf(nextId),
                        instructFormPrintCreateVo);

            }else  {
                //生成卷包菲票数据  ---> 这里本来可以拆的，但是因为非A布种件份的问题，所以先这样
                generateClothFormPrint(instructFormPrintSaveList, formPrintAddDto, nextIdClothBindGroupMap, nextIdNum, measureQualityVo, piecesCopy);
            }
        }
    }

    /**
     * 解析绑定数据 (按照床次分组，按照顺序号分组)
     * @param instructFormPrintCreateVo
     * @param instructBindDetailViewDtos
     * @param allSerialNumberGroupMap
     * @param historySerialNumberGroupMap
     */
    private static void handleGetSerialNumber(InstructFormPrintCreateVo instructFormPrintCreateVo, List<InstructBindDetailViewDto> instructBindDetailViewDtos, Map<Integer, List<InstructBindDetailSerialViewDto>> allSerialNumberGroupMap, Map<Integer, List<InstructBindDetailSerialViewDto>> historySerialNumberGroupMap) {
        //查询绑定数据过滤
        if (CollUtil.isNotEmpty(instructBindDetailViewDtos)) {

            //查询全部的绑定数据(包括自身)
            List<InstructBindDetailSerialViewDto> serialViewDtos = new ArrayList<>();
            instructBindDetailViewDtos.forEach(f -> serialViewDtos.addAll(f.getInstructBindDetailSerialViewDtoList()));

            List<InstructBindDetailSerialViewDto> historySerialViewDtos = new ArrayList<>();
            //当前任务绑定的数据
            instructBindDetailViewDtos.forEach(f -> {
                //床次小于当前床次、 或者不是当前床次分配 (也不是当前裁剪任务分配(可以解决跨任务分配有关))
                if (f.getBedNum() < instructFormPrintCreateVo.getBedNumber() || !f.getCropInstructFormAllocationId().equals(instructFormPrintCreateVo.getCropInstructFormAllocationId())) {
                    historySerialViewDtos.addAll(f.getInstructBindDetailSerialViewDtoList());
                }
            });
            //所有绑定的顺序数据
            allSerialNumberGroupMap.putAll(serialViewDtos.stream().collect(Collectors.groupingBy(InstructBindDetailSerialViewDto::getSerialNumber)));
            //历史顺序号绑定的顺序数据
            historySerialNumberGroupMap.putAll(historySerialViewDtos.stream().collect(Collectors.groupingBy(InstructBindDetailSerialViewDto::getSerialNumber)));
        }
    }

    private static Map<Integer, MeasureQualityVo> getIntegerMeasureQualityVoMap(ProductCropPlanTimesDetailViewDto planTimesDetailViewDto) {
        List<MeasureQualityVo> measureQualityVoList = Arrays.stream(planTimesDetailViewDto.getSortQuality().split(",")).map(m -> {
            if (m.split(":").length != 2) {
                throw new ServiceException("顺序号对应的件数数据格式异常");
            }
            String[] sc = m.split(":")[1].split("@");
            if (sc.length != 2) {
                throw new ServiceException("顺序号对应的件数数据B布格式异常");
            }
            return MeasureQualityVo.builder().serialNumber(Integer.valueOf(m.split(":")[0])).qualityPlan(Integer.valueOf(sc[1])).qualityBind(Integer.valueOf(sc[0])).build();
        }).toList();
        Map<Integer, MeasureQualityVo> measureQualityVoMap = measureQualityVoList.stream().collect(Collectors.toMap(MeasureQualityVo::getSerialNumber, Function.identity(), (k1, k2) -> k1));
        return measureQualityVoMap;
    }

    private static Map<Integer, List<InstructFormClothBind>> getIntegerListMap(boolean instructFormPrintCreateVo, Map<String, List<InstructFormClothBind>> finalMeasuresClothBindGroupMap, ProductCropPlanTimesDetailViewDto planTimesDetailViewDto) {
        Map<Integer, List<InstructFormClothBind>> nextIdClothBindGroupMap = new HashMap<>();
        if (instructFormPrintCreateVo) {
            List<InstructFormClothBind> instructFormClothBinds = finalMeasuresClothBindGroupMap.get(planTimesDetailViewDto.getMeasures());

            //卷包菲票按照顺序号分组
            if (CollUtil.isEmpty(instructFormClothBinds)) {
                throw new ServiceException("尺码" + planTimesDetailViewDto.getMeasures() + "未绑定卷包顺序数据");
            }
            nextIdClothBindGroupMap = instructFormClothBinds.stream().collect(Collectors.groupingBy(InstructFormClothBind::getNextId));
        }
        return nextIdClothBindGroupMap;
    }


    /**
     * 生成卷包菲票数据
     *
     * @param instructFormPrintSaveList
     * @param formPrintAddDto
     * @param nextIdClothBindGroupMap
     * @param nextIdNum
     * @param measureQualityVo
     * @param piecesCopy
     */
    private void generateClothFormPrint(List<InstructFormPrintAddDto> instructFormPrintSaveList, InstructFormPrintAddDto formPrintAddDto, Map<Integer, List<InstructFormClothBind>> nextIdClothBindGroupMap, int nextIdNum, MeasureQualityVo measureQualityVo, String piecesCopy) {
        //卷包数据处理
        //卷包菲票数据生成
        if (CollUtil.isNotEmpty(nextIdClothBindGroupMap)) {
            List<InstructFormClothBind> instructFormClothBinds = nextIdClothBindGroupMap.get(nextIdNum);
            if (CollUtil.isEmpty(instructFormClothBinds)) {
                throw new ServiceException(nextIdNum + ":顺序号未绑定卷包顺序");
            }
            //排序一下
            List<InstructFormClothBind> sortFormClothBinds = instructFormClothBinds.stream().sorted(Comparator.comparing(InstructFormClothBind::getId)).toList();
            if (sortFormClothBinds.size() > 1) {
                //更改为分包
                SUBPACKAGE.set(true);
            }
            for (InstructFormClothBind instructFormClothBind : sortFormClothBinds) {

                //菲票编号后面的数据
                //卷包菲票剩余数量
                int clothBResidueNumber = measureQualityVo.getQualityPlan() - Integer.parseInt(instructFormClothBind.getCode().split("-")[1]);

                InstructFormPrintAddDto clothFormPrint = BeanUtil.copyProperties(formPrintAddDto, InstructFormPrintAddDto.class);
                clothFormPrint
                        .setNextId(instructFormClothBind.getNextId())
//                        .setPgNumber(sortFormClothBinds.size() + "/" + instructFormClothBind.getPgNumber())
                        .setPgNumber(instructFormClothBind.getPgNumberCode())
                        .setPackageNumber(instructFormClothBind.getPgNumber())
                        .setNumber(instructFormClothBind.getNumber())
                        .setResidueNumber(clothBResidueNumber)
                        .setCode(instructFormClothBind.getCode())
                        .setPrintType(CropPrintType.CLOTH_PRINT.getValue())
                        .setPiecesCopy(piecesCopy);

                instructFormPrintSaveList.add(clothFormPrint);
                //先注释掉，这个生成多个业务觉得不好，后面在讨论优化
/*
                if (modelPartViewDto.getSplitPrintStatus() && modelPartViewDto.getSplitQuantity() > 0){
                    //如果是 外发绣花、外发印花之类的，需要拆分多生成几份菲票
                    for (int integer = 0; integer < modelPartViewDto.getSplitQuantity(); integer++) {
                        InstructFormPrintAddDto clothFormPrintAdd = InstructFormPrintAddDto.builder().build();
                        BeanUtil.copyProperties(clothFormPrint,clothFormPrintAdd);
                        instructFormPrintSaveList.add(clothFormPrintAdd);
                    }
                }else {
                    instructFormPrintSaveList.add(clothFormPrint);
                }*/
            }
        }
    }


    /**
     * A布种菲票核心 生成计算方式
     *
     * @param instructFormPrintCreateVo
     * @param filterStartMergeStorey
     * @param instructFormPrintSaveList
     * @param planTimesDetailViewDto
     * @param modelPartViewDto
     * @param formPrintAddDto
     */
    private void generateCalculation(InstructFormPrintCreateVo instructFormPrintCreateVo,
                                     int filterStartMergeStorey,
                                     List<InstructFormPrintAddDto> instructFormPrintSaveList,
                                     ProductCropPlanTimesDetailViewDto planTimesDetailViewDto,
                                     ModelPartViewDto modelPartViewDto,
                                     InstructFormPrintAddDto formPrintAddDto) {

        //尺码对应的件数
        List<MeasureQualityVo> measureQualityVoList = Arrays.stream(planTimesDetailViewDto.getSortQuality().split(",")).map(m -> {
            if (m.split(":").length != 2) {
                throw new ServiceException("顺序号对应的件数数据格式异常");
            }
            return MeasureQualityVo.builder().serialNumber(Integer.valueOf(m.split(":")[0])).qualityBind(Integer.valueOf(m.split(":")[1])).build();
        }).toList();

        //工作指令单关联顺序号  字段格式: 100/102/103/105
        String[] nextIds = planTimesDetailViewDto.getSortNumber().split("/");
        //顺序号对应尺码
        Map<Integer, MeasureQualityVo> measureQualitySerialNumberMap = measureQualityVoList.stream().collect(Collectors.toMap(MeasureQualityVo::getSerialNumber, Function.identity(), (k1, k2) -> k2));


        //计划总件数 每个顺序号的计划总件数  (计划层数 * 计划件数)
        //每个顺序号 历史拉布过的件数  (历史层数 * 唛架数 / 顺序号数量)
        Integer historyNumberSum = filterStartMergeStorey * planTimesDetailViewDto.getSizeMarker() / nextIds.length;

        //循环顺序号
        for (int i = 1; i < nextIds.length + 1; i++) {

            //顺序号
            Integer nextId = Integer.valueOf(nextIds[i - 1]);
            //获取对应的顺序号的件数
            MeasureQualityVo measureQualityVo = measureQualitySerialNumberMap.get(nextId);
            if (ObjectUtil.isEmpty(measureQualityVo)) {
                throw new ServiceException("顺序号对应的件数不存在");
            }

            //每个顺序号的实际件数
//            Integer realityStoreNum =  measureQualityVo.getQualityBind();
            Integer realityStoreNum = measureQualityVo.getQualityBind();
            //当前绑定件数
            Integer qualityBind = measureQualityVo.getQualityBind();

            //生成菲票数据
            generatePrint(instructFormPrintSaveList,
                    modelPartViewDto, formPrintAddDto,
                    historyNumberSum,
                    realityStoreNum,
                    qualityBind,
                    nextId,
                    instructFormPrintCreateVo);
        }
    }


    /**
     * 菲票生成核心计算
     *
     * @param instructFormPrintSaveList
     * @param modelPartViewDto
     * @param formPrintAddDto
     * @param historyNumberSum
     * @param realityStoreNum
     * @param qualityBind
     * @param nextId
     */
    private void generatePrint(List<InstructFormPrintAddDto> instructFormPrintSaveList,
                               ModelPartViewDto modelPartViewDto,
                               InstructFormPrintAddDto formPrintAddDto,
                               Integer historyNumberSum,
                               int realityStoreNum,
                               int qualityBind,
                               Integer nextId,
                               InstructFormPrintCreateVo instructFormPrintCreateVo) {


        //小需要裁剪分包的数量 (实际拉布件数 / 分包规则件数)
        int packageNumber = BigDecimal.valueOf(realityStoreNum).divide(BigDecimal.valueOf(modelPartViewDto.getItemNumber()), 0, RoundingMode.UP).intValue();
        //实际拉布件数取余     实际拉布件数 % 小包码分包规则
        int remainder = realityStoreNum % modelPartViewDto.getItemNumber();

        //更改为分包
        if (packageNumber > 1) {
            SUBPACKAGE.set(true);
        }

        //每次开始和结束数量计算(编码计算) 默认先是历史已生成的数量  历史可以是0  也可以是 100
        int startNumber = historyNumberSum;
        int endNumber = historyNumberSum;

        for (int i1 = 1; i1 <= packageNumber; i1++) {

            InstructFormPrintAddDto instructFormPrintAddDto = BeanUtil.copyProperties(formPrintAddDto, InstructFormPrintAddDto.class);


            //包次
            String pgNumber = packageNumber + "/" + i1;

            //当前单个菲票所绑定的件数
            int singleSpreaderStoreyNum;

            //剩余件数 (剩余件数计算)
            //
            int residueNumber;
            if (packageNumber == 1) {
                //只有 一个包直接  总数 - 历史 - 当前 = 剩余数量
                residueNumber = qualityBind - historyNumberSum - realityStoreNum;
                //只有一个包 --> 直接取第一个即可
                singleSpreaderStoreyNum = realityStoreNum;
            } else if (i1 < packageNumber) {
                //可以标准计算完
                residueNumber = qualityBind - historyNumberSum - (i1 * modelPartViewDto.getItemNumber());
                //标准包 --> 取分包规则包数
                singleSpreaderStoreyNum = modelPartViewDto.getItemNumber();
            } else {
                residueNumber = qualityBind - historyNumberSum - realityStoreNum;

                //最后的数据取余数
                if (remainder > 0) {
                    singleSpreaderStoreyNum = remainder;
                } else {
                    singleSpreaderStoreyNum = modelPartViewDto.getItemNumber();
                }
            }

            //菲票编码计算  编码 1-300 ---> 编号
            //startNumber = 0 则是序号从1 开始
            startNumber = startNumber + 1;
            //结束序号 是 已经生成过菲票和下一步的数量相加 ，没有则从0开始
            endNumber = endNumber + singleSpreaderStoreyNum;
            //菲票编码计算
            String printCode = startNumber + "-" + endNumber;
            //将起始序号设置成 结束数量
            startNumber = endNumber;

            instructFormPrintAddDto
                    .setNextId(nextId)
                    .setPgNumber(pgNumber)
                    .setPackageNumber(pgNumber)
                    .setNumber(singleSpreaderStoreyNum)
                    .setResidueNumber(residueNumber)
//                    .setPrintType(CropPrintType.MIN.getValue())
                    .setCode(printCode);

            if (instructFormPrintCreateVo.getButtonPrintType().equals(1)){
                //小包码
                instructFormPrintAddDto.setPrintType(CropPrintType.MIN.getValue());
            }else {
                //大包码
                instructFormPrintAddDto.setPrintType(CropPrintType.CLOTH_PRINT.getValue());
            }

            instructFormPrintSaveList.add(instructFormPrintAddDto);

        }
    }


    /**
     * 保存菲票校验数据
     *
     * @param instructFormPrintAddDtoList
     * @param cropInstructForm
     */
    private void batchAddPrint(List<InstructFormPrintAddDto> instructFormPrintAddDtoList, CropInstructForm cropInstructForm) {
        //存储
        if (CollectionUtil.isNotEmpty(instructFormPrintAddDtoList)) {

            Map<Integer, List<InstructFormPrint>> savePrint = instructFormPrintBiz.batchAdd(instructFormPrintAddDtoList);
            for (Map.Entry<Integer, List<InstructFormPrint>> integerListEntry : savePrint.entrySet()) {
                if (!integerListEntry.getKey().equals(integerListEntry.getValue().size())) {
                    throw new ServiceException("保存包次信息失败");
                }
            }
        } else {
            throw new ServiceException("无匹配菲票数据");
        }

        //更新分包状态
        if (SUBPACKAGE.get()) {
            boolean sp = cropInstructFormBiz.update(CropInstructFormModifyDto.builder().id(cropInstructForm.getId()).subpackage(SubPackageStatus.ON.getValue()).subpackageTime(LocalDateTime.now()).build());
            if (!sp) {
                throw new ServiceException("更新分包状态失败");
            }
        }

    }


    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }


    /**
     * 生成补裁菲票接口
     *
     * @param formPrintCreateVo 创建vo
     * @return {@link Boolean }
     */
    @Override
    public Boolean createRestockPrint(InstructFormPrintCreateVo formPrintCreateVo) {
        // 校验菲票是否生成->只能查询菲票了
        checkData(formPrintCreateVo);

        // 获取裁剪任务单信息
        CropInstructForm cropInstructForm = cropInstructFormBiz.queryById(formPrintCreateVo.getInstructFormId());
        if (cropInstructForm == null) {
            throw new ServiceException("裁剪任务单不存在");
        }

        String modelId = cropInstructForm.getModelId();

        // 查询裁剪任务分配
        List<String> allocationIdList = new ArrayList<>();
        List<InstructFormAllocation> allocationList = getAllocationList(formPrintCreateVo, allocationIdList);

        // 裁剪任务单主键列表
        List<String> instructFormIdList = allocationList.stream().map(InstructFormAllocation::getInstructFormId).distinct().toList();

        // 在查一次裁剪任务单
        List<CropInstructForm> cropInstructForms = cropInstructFormBiz.queryList(CropInstructFormQueryDto
                .builder().idList(instructFormIdList).build());
        Map<String, CropInstructForm> cropInstructFormMap = new HashMap<>();
        cropInstructFormMap = CollUtil.isEmpty(cropInstructForms) ? new HashMap<>() :
                cropInstructForms.stream().collect(Collectors.toMap(CropInstructForm::getId, Function.identity()));
        // 通过分配主键列表查询对应的裁剪拉布详情
        InstructSpreaderDetailQueryDto spreaderDetailQueryDto = InstructSpreaderDetailQueryDto.builder().bedNum(formPrintCreateVo.getBedNumber()).
                instructFormIdList(instructFormIdList).cropInstructFormAllocationIdList(allocationIdList).build();
        List<InstructSpreaderDetail> instructSpreaderDetailList = instructSpreaderDetailBiz.queryList(spreaderDetailQueryDto);
        if (CollUtil.isEmpty(instructSpreaderDetailList)) {
            throw new ServiceException("裁剪拉布详情不存在,请检查！");
        }

        // 查找对应的裁剪计划裁次表
        List<String> cropPlanTimesIdList = instructSpreaderDetailList.stream().map(InstructSpreaderDetail::getCropPlanTimesId).toList();
        Map<String, InstructSpreaderDetail> spreaderDetailMap = instructSpreaderDetailList.stream().collect(Collectors
                .toMap(InstructSpreaderDetail::getCropPlanTimesId, Function.identity()));

        List<ProductCropPlanTimesViewDto> timesViewDtoList = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder()
                .idList(cropPlanTimesIdList).build());
        if (CollUtil.isEmpty(timesViewDtoList)) {
            throw new ServiceException("裁剪计划裁次表不存在,请检查！");
        }

        // 查询裁片信息表
        List<ModelPartViewDto> modelPartViewDtoList = checkItemNumber(productModelPartClient.queryList(ModelPartQueryDto
                .builder().modelId(modelId).build()));
        Map<String, List<ModelPartViewDto>> modelPartViewGruop = new HashMap<>();
        if (CollUtil.isNotEmpty(modelPartViewDtoList)) {
            modelPartViewGruop = modelPartViewDtoList.stream().collect(Collectors.groupingBy(ModelPartViewDto::getPartCode));
        }

        // 查询加工方案
        List<ModelWorkshopCourseViewDto> modelWorkshopCourseViewDtoList = productModelWorkshopCourseClient
                .queryList(ModelWorkshopCourseQueryDto.builder()
                        .eqModelId(modelId).modelPartIdList(modelPartViewDtoList.stream().map(ModelPartViewDto::getId)
                                .collect(Collectors.toList())).showStatus(true).status(true).build());
        Map<String, List<ModelWorkshopCourseViewDto>> modelPartIdGroup = getModelPartIdGroupMap(modelWorkshopCourseViewDtoList);

        // 国家信息 这个只能取原裁剪计划对应的国家信息了，不然没办法取
        getCountryInformation(formPrintCreateVo, cropInstructForm, modelId);

        // 提前计算并缓存表单参数，避免在循环中重复获取
        String countryNameJoint = formPrintCreateVo.getCountryNameJoint();
        String countryIdJoint = formPrintCreateVo.getCountryIdJoint();
        String countryCodeJoint = formPrintCreateVo.getCountryCodeJoint();
        Integer bedNumber = formPrintCreateVo.getBedNumber();


        // 生成补裁菲票数据
        List<InstructFormPrintAddDto> instructFormPrintList = getInstructFormPrintAddDtos(formPrintCreateVo, timesViewDtoList,
                spreaderDetailMap, cropInstructFormMap, modelPartViewGruop, modelPartIdGroup, bedNumber,
                countryNameJoint, countryIdJoint, countryCodeJoint);

        if (CollUtil.isEmpty(instructFormPrintList)) {
            throw new ServiceException("无菲票数据生成");
        }
        return addRestockPrint(instructFormPrintList, cropInstructForms);
    }

    /**
     * 生成补裁菲票数据
     * @param formPrintCreateVo
     * @param timesViewDtoList
     * @param spreaderDetailMap
     * @param cropInstructFormMap
     * @param modelPartViewGruop
     * @param modelPartIdGroup
     * @param bedNumber
     * @param countryNameJoint
     * @param countryIdJoint
     * @param countryCodeJoint
     * @return
     */
    private static List<InstructFormPrintAddDto> getInstructFormPrintAddDtos(InstructFormPrintCreateVo formPrintCreateVo,
                                                                             List<ProductCropPlanTimesViewDto> timesViewDtoList,
                                                                             Map<String, InstructSpreaderDetail> spreaderDetailMap,
                                                                             Map<String, CropInstructForm> cropInstructFormMap,
                                                                             Map<String, List<ModelPartViewDto>> modelPartViewGruop,
                                                                             Map<String, List<ModelWorkshopCourseViewDto>> modelPartIdGroup,
                                                                             Integer bedNumber, String countryNameJoint,
                                                                             String countryIdJoint, String countryCodeJoint) {
        // 新增裁剪菲票列表
        List<InstructFormPrintAddDto> instructFormPrintList = new ArrayList<>();
        for (ProductCropPlanTimesViewDto timesViewDto : timesViewDtoList) {
            // 计算拉布层数
            InstructSpreaderDetail spreaderDetail = spreaderDetailMap.get(timesViewDto.getId());

            // 获取这个裁次对应的尺码信息
            List<ProductCropPlanTimesDetailViewDto> timesDetailList = timesViewDto.getTimesDetailList();

            // 获取对应的裁剪任务单
            CropInstructForm instructForm = cropInstructFormMap.get(spreaderDetail.getInstructFormId());

            if (spreaderDetail == null || spreaderDetail.getSpreaderStorey() == null
                    || CollUtil.isEmpty(timesDetailList) || instructForm == null) {
                continue;
            }
            Integer spreaderStorey = spreaderDetail.getSpreaderStorey();
            String colourDetails = instructForm.getColourDetails();
            String itemColour = instructForm.getItemColour();

            // 预先计算避免在内层循环中重复转换
            String flowingId = String.valueOf(instructForm.getFlowingId());
            String modelCode = instructForm.getModelCode();
            for (ProductCropPlanTimesDetailViewDto timesDetailViewDto : timesDetailList) {
                // 顺序号拆分
                Integer nextId = getInteger(timesDetailViewDto);
                List<ModelPartViewDto> restocModelPartList = modelPartViewGruop.get(timesViewDto.getPartCode());

                if (nextId == null || CollUtil.isEmpty(restocModelPartList)) {
                    continue;
                }
                for (ModelPartViewDto partViewDto : restocModelPartList) {
                    if (Boolean.FALSE.equals(partViewDto.getGeneratePrintStatus())) {
                        continue;
                    }
                    //裁片流向获取  -->  取值加工方案历史已有的
                    String flowDirection = setFlowDirection(formPrintCreateVo, partViewDto, modelPartIdGroup);

                    //组装数据
                    InstructFormPrintAddDto formPrintAddDto = InstructFormPrintAddDto.builder().build();
                    formPrintAddDto
                            .setParentId(IdUtil.getSnowflakeNextIdStr())
                            .setCropInstructFormAllocationId(spreaderDetail.getCropInstructFormAllocationId())
                            .setInstructFormId(spreaderDetail.getInstructFormId())
                            .setCropCode(spreaderDetail.getCropCode())
                            .setCropPlanTimesId(timesDetailViewDto.getId())
                            .setBedNumber(bedNumber)
                            .setArticleNo(timesDetailViewDto.getArticleNo())
                            .setPrintMemo(spreaderDetail.getPrintMemo())
                            .setMeasures(timesDetailViewDto.getMeasures())
                            .setColor(colourDetails)
                            .setItemColour(itemColour)
                            .setModelPartId(partViewDto.getId())
                            .setModelPartCode(partViewDto.getPartCode())
                            .setModelPartName(partViewDto.getPartName())
                            .setModelId(timesDetailViewDto.getModelId())
                            .setModelCode(modelCode)
                            .setCropTimes(timesDetailViewDto.getCropTimes())
                            .setPartCode(timesViewDto.getPartCode())
                            .setCountry(countryNameJoint)
                            .setCountryIdJoint(countryIdJoint)
                            .setCountryCodeJoint(countryCodeJoint)
                            .setPrintNumber(0)
                            .setFlowDirection(flowDirection)
                            .setFlowingIdJoint(flowingId)
                            .setNextId(nextId)
                            .setPgNumber("1/1")
                            .setPackageNumber("1/1")
                            .setNumber(spreaderStorey)
                            .setResidueNumber(0).setPiecesCopy("1")
                            .setPrintType(CropPrintType.REPAIR_PRINT.getValue())
                            .setCode(timesDetailViewDto.getCode());
                    instructFormPrintList.add(formPrintAddDto);
                }
            }
        }
        return instructFormPrintList;
    }

    private void checkData(InstructFormPrintCreateVo formPrintCreateVo) {
        List<InstructFormPrint> instructFormPrints = instructFormPrintBiz.queryList(InstructFormPrintQueryDto.builder()
                .cropInstructFormAllocationId(formPrintCreateVo.getCropInstructFormAllocationId()).build());
        if (CollUtil.isNotEmpty(instructFormPrints)) {
            throw new ServiceException("菲票已生成,无需再次生成！");
        }
    }

    private static Integer getInteger(ProductCropPlanTimesDetailViewDto timesDetailViewDto) {
        String sortNumber = timesDetailViewDto.getSortNumber();
        if (StrUtil.isBlank(sortNumber)) {
            return null;
        }
        String[] sortNumberStr = sortNumber.split("/");
        // 取第一个
        String sortNumberFirst = sortNumberStr[0];
        // 预先转换避免在内层循环中重复转换
        return Integer.valueOf(sortNumberFirst);
    }

    /**
     * 获取款式布中BOM信息
     *
     * @param modelId 模型id
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getModelBomViewMap(String modelId) {
        List<ModelBomViewDto> modelBomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder()
                .modelId(modelId).partCodeFlag(true).build());


        Map<String, String> modelBomViewMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBomViewDtoList)) {
            modelBomViewMap = modelBomViewDtoList.stream().collect(Collectors.toMap(code -> code.getModelId() + "-" + code.getArticleNo()
                    + "-" + code.getPartCode(), ModelBomViewDto::getItemColour, (key, value) -> key));
        }
        return modelBomViewMap;
    }

    /**
     * 获取国家信息
     *
     * @param formPrintCreateVo 创建菲票参数
     * @param cropInstructForm  菲票
     * @param modelId           模型id
     */
    private void getCountryInformation(InstructFormPrintCreateVo formPrintCreateVo, CropInstructForm cropInstructForm, String modelId) {
        ProductCropPlanViewDto planViewDto = productCropPlanClient.queryOriginalPlan(ProductCropPlanQueryDto.builder()
                .id(cropInstructForm.getProductCropPlanId()).build());
        if (planViewDto == null) {
            throw new ServiceException("常规裁剪计划不存在");
        }
        InstructSettingSortViewDto instructSettingSortViewDto = productCropPlanTimesClient.queryCountry(ProductCropPlanTimesQueryDto
                .builder().eqModelId(modelId).cropPlanId(planViewDto.getId()).build());
        List<DataMergingRuleCountryViewDto> ruleCountryViewDtoList = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto
                .builder().eqMergingRuleBrandId(instructSettingSortViewDto.getMergingRuleBrandId()).build());
        setCountryInfo(formPrintCreateVo, ruleCountryViewDtoList);
    }

    /**
     * 添加裁剪菲票
     *
     * @param instructFormPrintList 菲票数据
     * @param cropInstructForms     裁剪任务单
     * @return boolean 添加成功
     */
    private boolean addRestockPrint(List<InstructFormPrintAddDto> instructFormPrintList, List<CropInstructForm> cropInstructForms) {
        AtomicBoolean returnBoolean = new AtomicBoolean(true);
        Map<Integer, List<InstructFormPrint>> batchAdd = instructFormPrintBiz.batchAdd(instructFormPrintList);
        if (CollUtil.isEmpty(batchAdd)) {
            returnBoolean.set(false);
        }
        for (Map.Entry<Integer, List<InstructFormPrint>> listEntry : batchAdd.entrySet()) {
            if (!listEntry.getKey().equals(listEntry.getValue().size())) {
                throw new ServiceException("保存菲票包次信息失败");
            }
        }

        if (SUBPACKAGE.get()) {
            //cropInstructForms
            List<CropInstructForm> formList = cropInstructForms.stream().map(form -> CropInstructForm.builder()
                    .id(form.getId())
                    .subpackage(SubPackageStatus.ON.getValue())
                    .build()).toList();
            boolean batchById = cropInstructFormBiz.updateBatchById(formList);
            if (!batchById) {
                throw new ServiceException("更新裁剪任务单失败");
            }

        }

        return returnBoolean.get();
    }

    /**
     * 获取裁剪任务分配
     *
     * @param formPrintCreateVo 创建vo
     * @return {@link List }<{@link InstructFormAllocation }>
     */
    private List<InstructFormAllocation> getAllocationList(InstructFormPrintCreateVo formPrintCreateVo, List<String> allocationIdList) {
        InstructFormAllocation formAllocation = instructFormAllocationBiz.queryById(formPrintCreateVo.getCropInstructFormAllocationId());
        if (formAllocation == null) {
            throw new ServiceException("裁剪任务分配不存在");
        }
        // 裁剪指令单主键
        String cropInstructFormAllId = formAllocation.getCropInstructFormAllId();
        if (StrUtil.isNotBlank(cropInstructFormAllId)) {
            List<InstructFormAllocation> formAllocations = instructFormAllocationBiz.queryList(InstructFormAllocationQueryDto
                    .builder().articleNo(formAllocation.getArticleNo()).cropInstructFormAllId(cropInstructFormAllId).build());
            if (CollUtil.isEmpty(formAllocations)) {
                throw new ServiceException("通过裁剪指令单查询裁剪任务分配,查询不到数据！");
            }
            allocationIdList.addAll(formAllocations.stream().map(InstructFormAllocation::getId).toList());
            return formAllocations;
        } else {
            allocationIdList.add(formAllocation.getId());
        }
        return Collections.singletonList(formAllocation);
    }

}
