package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.client.CropDispatchClient;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.client.CropSupermarketClient;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.crop.CraftDictionaryDetailCodeStatus;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.report.client.ReportReceiveLogClient;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.BiweeklyPlanItemReportService;
import com.cnatii.mom.product.service.InstructFormCropSortService;
import com.cnatii.mom.product.vo.output.InstructFormCropSortGetExportVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * <p>
 * 双周计划明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class BiweeklyPlanItemReportServiceImpl implements BiweeklyPlanItemReportService {

    @Resource
    private BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    @Resource
    private CropPlanTimesBiz cropPlanTimesBiz;

    @Resource
    private CropDispatchClient cropDispatchClient;

    @Resource
    private ReportRecordCropBiz reportRecordCropBiz;

    @Resource
    private ModelAnalysisBiz modelAnalysisBiz;

    @Resource
    private ModelAnalysisProcessBiz modelAnalysisProcessBiz;

    @Resource
    private HangerLineClient hangerLineClient;

    @Resource
    private DataWorkshopClient dataWorkshopClient;

    @Resource
    private InstructFormPrintClient instructFormPrintClient;

    @Resource
    private ModelWorkshopCourseBiz modelWorkshopCourseBiz;
    @Resource
    private ModelPartBiz modelPartBiz;

    @Resource
    private ReportReceiveLogClient reportReceiveLogClient;

    @Resource
    private CropSupermarketClient supermarketClient;

    @Resource
    private InstructFormCropSortService instructFormCropSortService;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private ReportRecordBiz recordBiz;

    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    /**
     * 配送表查询
     *
     * @param isPage 是否分页
     */
    @Override
    public RestResult<ObjectNode> deliveryStatistic(BiweeklyPlanItemQueryDto queryDto, Boolean isPage) {
        // 初始化查询条件
        if (initSelectPlantDto(queryDto)) {
            return RestResult.success(null);
        }
        
        //配送表前置查询条件初始化
        DeliveryStatisticQueryListResult queryListResult = getDeliveryStatisticQueryListResult(queryDto, isPage);

        if (CollUtil.isEmpty(queryListResult.biweeklyPlanItems()) && CollUtil.isEmpty(queryListResult.instructFormCropSortViewDtos()) && queryListResult.pageInfo() == null){
            return RestResult.success(null);
        }

        //配送表查询数据初始化映射数据
        DeliveryStatisticInitListResult initListResult = getDeliveryStatisticInitListResult(isPage, queryListResult);
        if (initListResult == null || CollUtil.isEmpty(initListResult.pageInfoList())) {
            return RestResult.success(null);
        }
        initListResult.pageInfoList().forEach(f -> {

            if (initListResult.modelMap().containsKey(f.getModelId())){
                List<Model> models = initListResult.modelMap().get(f.getModelId());
                f.setModelCode(models.get(0).getModelCode());
            }

            ObjectNode node = JsonUtils.createJson();
            initListResult.list().add(node);
            //主键id
            node.put("id", f.getId());
            node.put("key", f.getId());

            // 编号报工数量设置
            setBhQuality(f, initListResult, node);
            //验片报工设置
            setYpQuality(f, initListResult, node);
            //计划日期
            setPlantTime(f, initListResult, node);
            //款号
            node.put("modelId", f.getModelId());
            node.put("modelCode", f.getModelCode());
            //货号
            node.put("articleNo", f.getArticleNo());
            // 套装标识
            node.put("suit", initListResult.articleNoAndSuitMap.getOrDefault(f.getModelId() + "-" + f.getArticleNo(), ""));
            //顺序号
            node.put("serialNumber", f.getSerialNumber());
            node.putPOJO("nextIdList", List.of(f.getSerialNumber()));
            //尺码
            node.put("measures", f.getMeasures());

            //配送情况明细特殊处理
            deliveryStatisticNodeInitLogic(f, initListResult, node);
        });

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("data", initListResult.list());
        returnNode.putPOJO("footerTotal", initListResult.footerTotal());
        if (isPage) {
            //合计汇总
            Page page = PageMapper.INSTANCE.mapping(queryListResult.pageInfo());
            return RestResult.success(returnNode, page);
        } else {
            return RestResult.success(returnNode);
        }
    }

    /**
     * 配送情况明细特殊处理
     * @param f
     * @param initListResult
     * @param node
     */
    private static void deliveryStatisticNodeInitLogic(InstructFormCropSortViewDto f, DeliveryStatisticInitListResult initListResult, ObjectNode node) {
        //配送情况(配送时间取值领裁那边的数据)
        Integer dispatchedVehicles = 0;
        if (CollUtil.isNotEmpty(initListResult.articleNoAndSerialNumberAndDateGroup())&& initListResult.articleNoAndSerialNumberAndDateGroup().containsKey(f.getArticleNo() + "-" + f.getSerialNumber())) {
            LocalDate realityDeliveryTime = initListResult.articleNoAndSerialNumberAndDateGroup().get(f.getArticleNo() + "-" + f.getSerialNumber()).get(0).getReceiveDate();
            dispatchedVehicles = initListResult.articleNoAndSerialNumberAndDateGroup().get(f.getArticleNo() + "-" + f.getSerialNumber()).get(0).getNum();
            node.put("realityDeliveryTime", realityDeliveryTime != null ? realityDeliveryTime.toString() : "--");
            node.put("receiveDate", realityDeliveryTime != null ? realityDeliveryTime.toString() : null);
            //发车间数
            node.put("dispatchedVehicles", dispatchedVehicles);
        }else {
            node.put("realityDeliveryTime", "--");
            node.put("receiveDate", "--");
            //发车间数
            node.put("dispatchedVehicles", dispatchedVehicles);
        }
        //发车间数合计
        Object totalDispatchedVehicles = initListResult.footerTotal().get("dispatchedVehicles");
        if (totalDispatchedVehicles != null) {
            initListResult.footerTotal().put("dispatchedVehicles", Integer.parseInt(totalDispatchedVehicles.toString()) + dispatchedVehicles);
        }
        //裁片入库数
        List<Integer> storedCutPieces = new ArrayList<>();
        if (CollUtil.isNotEmpty(initListResult.supermarketMap()) && initListResult.supermarketMap().containsKey(f.getModelId() + f.getArticleNo() + f.getSerialNumber())) {
            List<CropSupermarketViewDto> supermarketList = initListResult.supermarketMap().get(f.getModelId() + f.getArticleNo() + f.getSerialNumber());
            if (CollUtil.isNotEmpty(supermarketList)) {
                if (initListResult.modelIdAndNextIdAndPartCodeGroup().containsKey(f.getModelId())){
                    Map<Integer, Set<String>> nextIdMap = initListResult.modelIdAndNextIdAndPartCodeGroup().get(f.getModelId());
                    Set<String> tmpPartCodeSet = nextIdMap.get(f.getSerialNumber());
                    Set<String> supermarketSet = supermarketList.stream().map(CropSupermarketViewDto::getModelPartCode).collect(Collectors.toSet());
                    if (CollUtil.isNotEmpty(tmpPartCodeSet) && supermarketSet.containsAll(tmpPartCodeSet)) {
                        storedCutPieces.add(supermarketList.get(0).getNumber());
                    }
                }
            }
        }
        Integer intStoredCutPieces = storedCutPieces.stream().mapToInt(Integer::intValue).sum();
        node.put("storedCutPieces", intStoredCutPieces);
        //裁片入库数合计获取
        Object totalStoredCutPieces = initListResult.footerTotal().get("storedCutPieces");
        if (totalStoredCutPieces != null) {
            initListResult.footerTotal().put("storedCutPieces", Integer.parseInt(totalStoredCutPieces.toString()) + intStoredCutPieces);
        }
    }

    private void setPlantTime(InstructFormCropSortViewDto f, DeliveryStatisticInitListResult initListResult, ObjectNode node) {
        // 配套汇总
        AtomicInteger ptNumber = new AtomicInteger();
        if (initListResult.finalBiweeklyPlanItemMap().containsKey(f.getId())){
            BiweeklyPlanItem biweeklyPlanItem = initListResult.finalBiweeklyPlanItemMap().get(f.getId()).get(0);
            node.put("plantTime", biweeklyPlanItem.getPlantTime().toString());
            if (initListResult.hangerLineViewDtoMap().containsKey(biweeklyPlanItem.getHangerLineId())){
                HangerLineViewDto hangerLineViewDto = initListResult.hangerLineViewDtoMap().get(biweeklyPlanItem.getHangerLineId());
                //科室
                node.put("department", hangerLineViewDto != null ? hangerLineViewDto.getDepartmentCodeName() : "");
            }
            //组别
            node.put("hangerLineName", biweeklyPlanItem.getHangerLineName());
            node.put("productLineId", biweeklyPlanItem.getHangerLineId());
            //模板配送时间
            node.put("templateDeliveryTime", biweeklyPlanItem.getTemplateDeliveryTime() == null ? "" : biweeklyPlanItem.getTemplateDeliveryTime().toString());
            //未配送原因
            node.put("memo", biweeklyPlanItem.getMemo());
            //印绣花回复
            node.put("yxhReply", biweeklyPlanItem.getYxhReply());

            List<String> partCodeList = new ArrayList<>();
            if (initListResult.instructFromMap().containsKey(f.getModelId()+"-"+ f.getArticleNo())){
                //款式布种
                partCodeList.addAll(initListResult.instructFromMap.get(f.getModelId() + "-" + f.getArticleNo()));
            }
            //裁剪数据
            setCropNumber(initListResult.modelIdAndNextIdAndPartCodeGroup(), initListResult.footerTotal(), biweeklyPlanItem, node, partCodeList);
            //印绣花数据
            setYxhThNumber(initListResult.yxhModelIdAndNextIdDispatchGroup(), biweeklyPlanItem, node, "yxhNumber", initListResult.footerTotal(),
                    List.of(CraftDictionaryDetailCodeStatus.XH.getValue().toString(), CraftDictionaryDetailCodeStatus.YH.getValue().toString()), initListResult.mdoelIShopCodeAndPartIdGroup(), ptNumber);
            //烫画数据
            setYxhThNumber(initListResult.thModelIdAndNextIdDispatchGroup(), biweeklyPlanItem, node, "thNumber", initListResult.footerTotal(),
                    List.of(CraftDictionaryDetailCodeStatus.TH.getValue().toString()), initListResult.mdoelIShopCodeAndPartIdGroup(), ptNumber);
            // 主身布种裁剪数
            setMainPartCodeNumber(f, initListResult, node);
        }else {
            //计划日期
            node.put("plantTime", "");
            //科室
            node.put("department", "");
            //组别
            node.put("hangerLineName", "");
            node.put("productLineId", "");
            //模板配送时间
            node.put("templateDeliveryTime", "");
            //未配送原因
            node.put("memo", "");
            //印绣花回复
            node.put("yxhReply", "");
            // 裁剪数据
            node.put("cropNumber", 0);
            // 主身布种裁剪数
            node.put("cropMainNumber", 0);
            // 配套汇总
//            node.put(initListResult.cropSummary(), "");
        }

        //配套线外报工相关数量
        setWorkShopNumber(initListResult.workshopCodeList(), initListResult.modelIdAndWorkshopIdAndProcessCodeGroup(), initListResult.modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup(),
                initListResult.footerTotal(), f, node, initListResult.workshopCodeAndIdMap(), ptNumber);
        // 配套汇总
        cropMinNumSummary(node, initListResult.cropSummary(), ptNumber, initListResult.footerTotal());
    }

    private static void setMainPartCodeNumber(InstructFormCropSortViewDto f, DeliveryStatisticInitListResult initListResult, ObjectNode node) {
        String mainPartCode = initListResult.articleNoAndPartCodeMap.getOrDefault(f.getModelId() + "-" + f.getArticleNo(), "");
        String mainPartCodeKey = f.getModelId() + "-" + f.getArticleNo() + "-" + mainPartCode + "-" + f.getSerialNumber();
        Integer cropMainNumber = initListResult.instructFormPrintPartCodeNumberMap.getOrDefault(mainPartCodeKey, 0);
        node.put("cropMainNumber", cropMainNumber);
        //合计获取
        Object cropNumberObj = initListResult.footerTotal.get("cropMainNumber");
        if (cropNumberObj != null) {
            initListResult.footerTotal.put("cropMainNumber", Integer.parseInt(cropNumberObj.toString()) + cropMainNumber);
        }
    }

    private static void setYpQuality(InstructFormCropSortViewDto f, DeliveryStatisticInitListResult initListResult, ObjectNode node) {
        Map<String, List<ReportRecord>> partNameGroup = initListResult.nextIdYpGroup().get(f.getModelId()+"-"+ f.getSerialNumber());
        // 车间验片报工
        Integer ypQuality = f.getQuality();
        if (partNameGroup != null && initListResult.modelPartMap().containsKey(f.getModelId())) {
            List<ModelPart> modelPartList = initListResult.modelPartMap().get(f.getModelId());
            for (ModelPart modelPart : modelPartList) {
                //对应裁片的报工数据
                List<ReportRecord> reportRecords = partNameGroup.get(modelPart.getPartName());
                if (reportRecords == null) {
                    ypQuality = 0;
                }
            }
        }else {
            ypQuality = 0;
        }
        node.put("ypReport",ypQuality);
    }

    private static void setBhQuality(InstructFormCropSortViewDto f, DeliveryStatisticInitListResult initListResult, ObjectNode node) {
        Integer bhQuality = f.getQuality();
        Map<String, List<ReportRecord>> partNameGroup = initListResult.finalNextIdGroup().get(f.getModelId()+"-"+ f.getSerialNumber());
        if (partNameGroup != null && initListResult.modelPartMap().containsKey(f.getModelId())) {
            List<ModelPart> modelPartList =  initListResult.modelPartMap().get(f.getModelId());
            for (ModelPart modelPart : modelPartList) {
                //对应裁片的报工数据
                List<ReportRecord> reportRecords = partNameGroup.get(modelPart.getPartName());
                if (reportRecords == null) {
                    bhQuality = 0;
                }
            }
        }else {
            bhQuality = 0;
        }
        node.put("bhReport",bhQuality);
    }

    /**
     * 配送表查询数据初始化映射数据
     * @param isPage
     * @param queryListResult
     * @return
     */
    private DeliveryStatisticInitListResult getDeliveryStatisticInitListResult(Boolean isPage, DeliveryStatisticQueryListResult queryListResult) {
        Map<String, List<BiweeklyPlanItem>> biweeklyPlanItemMap = new HashMap<>();
        if (CollUtil.isNotEmpty(queryListResult.biweeklyPlanItems())){
            biweeklyPlanItemMap = queryListResult.biweeklyPlanItems().stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getInstructFormCropSortId));
        }

        //查询数据
        List<InstructFormCropSortViewDto> pageInfoList = getInstructFormCropSortViewDtos(isPage, queryListResult);
        if (CollUtil.isEmpty(pageInfoList)) {
            return null;
        }

        //款id
        List<String> modelIdList = pageInfoList.stream().map(InstructFormCropSortViewDto::getModelId).distinct().toList();
        //序号
        List<Integer> serialNumberList = pageInfoList.stream().map(InstructFormCropSortViewDto::getSerialNumber).distinct().toList();

        //配套线外工段
        List<String> workshopCodeList = Arrays.asList(WorkshopCodeEnum.PTZXW.getCode(), WorkshopCodeEnum.CKXWZ.getCode(), WorkshopCodeEnum.MB.getCode(), WorkshopCodeEnum.CR.getCode(), WorkshopCodeEnum.TH.getCode());
        //印绣花、模板工段
        List<String> workshipCodeList = List.of(WorkshopCodeEnum.WFYXH.getCode(), WorkshopCodeEnum.WFXH.getCode(), WorkshopCodeEnum.TH.getCode());

        // 查询裁剪任务
        Map<String, Set<String>> instructFromMap = getInstructFromMap(modelIdList);

        //查询工段基础数据
        List<String> allCodeList = new ArrayList<>();
        allCodeList.addAll(workshopCodeList);
        allCodeList.addAll(workshipCodeList);
        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().codeList(allCodeList).build());
        Map<String, String> workshopCodeAndIdMap = workshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getCode, DataWorkshopViewDto::getId));


        Map<String, List<ModelPart>> modelPartMap = getModelPartMap(modelIdList);

        //查询编号报工对应顺序号的数据
        Map<String, Map<String, List<ReportRecord>>> nextIdGroup = new HashMap<>();
        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.BH.getCode())
                .modelIdList(modelIdList)
                .printNextIdList(serialNumberList)
                .build();
        List<ReportRecord> reportRecordList = recordBiz.queryList(recordQueryDto);
        if (CollUtil.isNotEmpty(reportRecordList)) {
            nextIdGroup = reportRecordList.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"-"+s.getPrintNextId(), Collectors.groupingBy(s -> s.getModelPartName())));
        }

        //查询车间验片报工对应顺序号的数据
        Map<String, Map<String, List<ReportRecord>>> nextIdYpGroup = getNextIdYpGroup(recordQueryDto);
        //组别
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtoMap(queryListResult.biweeklyPlanItems());

        //裁剪计划裁次 ----> (这里为什么不查唛架，因为唛架可能新增布种，然后裁剪计划没更新就会有布种的差异)
//        ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto.builder()
//                .selectColumns(List.of("model_id","article_no","part_code"))
//                .groupByColumns(List.of("model_id","article_no","part_code"))
//                .modelIdList(modelIdList).build();
//        planTimesQueryDto.setSortStatus(Boolean.FALSE);
//        List<CropPlanTimes> cropPlanTimes = cropPlanTimesBiz.queryList(planTimesQueryDto);
////        按照款号和布种分组
//        Map<String, List<String>> modelIdAndPartCodeListGroup = cropPlanTimes.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"-"+s.getArticleNo(),
//                Collectors.mapping(CropPlanTimes::getPartCode, Collectors.toList())));


        // 查询培训样的裁剪顺序号信息
        Map<String, List<InstructFormCropSortViewDto>> pxyCropSortMap = getPxyCropSortMap(modelIdList);

        FormPrintQueryDtoListResult formPrintQueryDtoListResult = getFormPrintQueryDtoListResult(modelIdList);
        //裁剪,取值:对应顺序号，拉布裁剪记录表中对应顺序号()，全部布种分包完成，则将对应分包数体现在裁剪中，点击裁剪直接跳转到拉布裁剪记录表中，对应款拉布信息
        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = formPrintQueryDtoListResult.modelIdAndNextIdAndPartCodeGroup;

        // 获取裁剪数量
        Map<String, Integer> instructFormPrintPartCodeNumberMap = formPrintQueryDtoListResult.InstructFormPrintPartCodeNumberMap;

        //印绣花印,取值:绣花明细表，工段:印花+绣花，对应顺序号裁片全部外发/收回后则顺序号配套对应数值体现在主表。点击印绣花直接跳转到印绣花明细表中，对应款印花+绣花信息
        //crop_dispatch 裁片收发
        //烫画,取值:印绣花明细表，工段:烫画，对应顺席号越片全部外发/收回后则顺席号配套对应数值体现在主表，点击印绣花直接跳转到印绣花明细表中，对应烫画信息
        //crop_dispatch 裁片收发
        CropDispatchQueryDto dispatchQueryDto = CropDispatchQueryDto.builder()
                .modelIdList(modelIdList)
                .craftDictionaryDetailCodeList(Arrays.asList(CraftDictionaryDetailCodeStatus.YH.getValue().toString(), CraftDictionaryDetailCodeStatus.TH.getValue().toString(), CraftDictionaryDetailCodeStatus.XH.getValue().toString()))
                .nextIdList(serialNumberList).build();
        List<CropDispatchViewDto> dispatchViewDtos = cropDispatchClient.queryList(dispatchQueryDto);
        Map<String, Map<Integer, List<CropDispatchViewDto>>> yxhModelIdAndNextIdDispatchGroup = getYxhModelIdAndNextIdDispatchGroup(dispatchViewDtos);
        Map<String, Map<Integer, List<CropDispatchViewDto>>> thModelIdAndNextIdDispatchGroup = getThModelIdAndNextIdDispatchGroup(dispatchViewDtos);
        //只查询加工方案勾选的裁片
        Map<String, Set<String>> mdoelIShopCodeAndPartIdGroup = getMdoelIShopCodeAndPartIdGroup(modelIdList, workshipCodeList);


        //线外工序/模板/充绒取值,取值:车缝/配套线外报工，对应工段全部工序报工完成后对应顺序号配套数体现在主表，点击工段数值直接跳转到明细报工表中(车缝/配套报工明细)
        //product_report_record_crop 配套线外报工
        Map<String, Map<Integer, Map<String, List<ReportRecordCrop>>>> modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup = getModelIdAndNextIdAndWorkshopCodereportRecordCropsGroup(modelIdList, workshopCodeList, serialNumberList);

        //款式工序查询（按照对应的工段来）
        Map<String, Map<String, Set<String>>> modelIdAndWorkshopIdAndProcessCodeGroup = getModelIdAndWorkshopIdAndProcessCodeGroup(modelIdList, workshopViewDtos, workshopCodeList);


        //吊挂领裁日志
        Map<String, List<ReceiveLogViewDto>> articleNoAndSerialNumberAndDateGroup = getArticleNoAndSerialNumberAndDateGroup(queryListResult.biweeklyPlanItems(), serialNumberList);

        //裁片入库键值对(最终获取  款+ 货号 + 顺序号的布种裁片布种数据)
        Map<String, List<CropSupermarketViewDto>> supermarketMap = getSupermarketMap(modelIdList);
        //变量转换
        //合计返回页数据
        Map<String, Object> footerTotal = new HashMap<>();
        //合计前置条件合计
        setFooterTotal(footerTotal);
        Map<String, List<Model>> modelMap = getModelMap(modelIdList);

        // 查询货号对应的主身布种
        Map<String, String> articleNoAndPartCodeMap = new HashMap<>();
        Map<String, String> articleNoAndSuitMap = new HashMap<>();
        // 查询套装标识键值对
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelColourGroups)){
            //设置货号+布种
            articleNoAndPartCodeMap.putAll(modelColourGroups.stream().collect(Collectors.toMap(s -> s.getModelId()+"-"+s.getColourArticleNo(), ModelColourGroup::getIndexPartCode, (k1, k2) -> k1)));
            // 设置套装标识
            articleNoAndSuitMap.putAll(modelColourGroups.stream().filter(s -> StrUtil.isNotBlank(s.getSuit())).collect(Collectors.toMap(s -> s.getModelId()+"-"+s.getColourArticleNo(), ModelColourGroup::getSuit, (k1, k2) -> k1)));
        }

        List<ObjectNode> list = new ArrayList<>(pageInfoList.size());
        Map<String, List<BiweeklyPlanItem>> finalBiweeklyPlanItemMap = biweeklyPlanItemMap;
        Map<String, Map<String, List<ReportRecord>>> finalNextIdGroup = nextIdGroup;
        String cropSummary = "cropSummary";
        DeliveryStatisticInitListResult initListResult = new DeliveryStatisticInitListResult(pageInfoList, workshopCodeList,
                workshopCodeAndIdMap, modelPartMap, nextIdYpGroup, hangerLineViewDtoMap,
                /*modelIdAndPartCodeListGroup,*/ pxyCropSortMap, modelIdAndNextIdAndPartCodeGroup,
                yxhModelIdAndNextIdDispatchGroup, thModelIdAndNextIdDispatchGroup, mdoelIShopCodeAndPartIdGroup,
                modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup, modelIdAndWorkshopIdAndProcessCodeGroup,
                articleNoAndSerialNumberAndDateGroup, supermarketMap, footerTotal, modelMap, list,
                finalBiweeklyPlanItemMap, finalNextIdGroup, cropSummary, instructFromMap,articleNoAndPartCodeMap,
                articleNoAndSuitMap, instructFormPrintPartCodeNumberMap);
        return initListResult;
    }

    /**
     *  获取裁剪信息
     *
     * @param modelIdList 款号列表
     * @return {@link Map }<{@link String }, {@link Set }<{@link String }>>
     */
    private Map<String, Set<String>> getInstructFromMap(List<String> modelIdList) {
        List<CropInstructFormViewDto> cropInstructFormViewDtoList = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder()
                .modelIdList(modelIdList).neSpreaderStatus(SpreaderStatus.TERMINATE.getValue()).build());
        if (CollUtil.isEmpty(cropInstructFormViewDtoList)) {
            return new HashMap<>();
        }

        return cropInstructFormViewDtoList.stream().collect(Collectors.groupingBy(crop -> crop.getModelId() + "-" + crop.getArticleNo(), Collectors.mapping(CropInstructFormViewDto::getPartCode, Collectors.toSet())));

    }

    private static List<InstructFormCropSortViewDto> getInstructFormCropSortViewDtos(Boolean isPage, DeliveryStatisticQueryListResult queryListResult) {
        List<InstructFormCropSortViewDto> pageInfoList = null;
        if (isPage){
            if (queryListResult.pageInfo() != null) {
                pageInfoList = queryListResult.pageInfo().getList();
            }
        } else {
            pageInfoList = queryListResult.instructFormCropSortViewDtos();
        }
        return pageInfoList;
    }

    private record DeliveryStatisticInitListResult(
            List<InstructFormCropSortViewDto> pageInfoList,
            List<String> workshopCodeList,
            Map<String, String> workshopCodeAndIdMap,
            Map<String, List<ModelPart>> modelPartMap,
            Map<String, Map<String, List<ReportRecord>>> nextIdYpGroup,
            Map<String, HangerLineViewDto> hangerLineViewDtoMap,
            /*, Map<String, List<String>> modelIdAndPartCodeListGroup,*/
            Map<String, List<InstructFormCropSortViewDto>> pxyCropSortMap,
            Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup,
            Map<String, Map<Integer, List<CropDispatchViewDto>>> yxhModelIdAndNextIdDispatchGroup,
            Map<String, Map<Integer, List<CropDispatchViewDto>>> thModelIdAndNextIdDispatchGroup,
            Map<String, Set<String>> mdoelIShopCodeAndPartIdGroup,
            Map<String, Map<Integer, Map<String, List<ReportRecordCrop>>>> modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup,
            Map<String, Map<String, Set<String>>> modelIdAndWorkshopIdAndProcessCodeGroup,
            Map<String, List<ReceiveLogViewDto>> articleNoAndSerialNumberAndDateGroup,
            Map<String, List<CropSupermarketViewDto>> supermarketMap,
            Map<String, Object> footerTotal,
            Map<String, List<Model>> modelMap,
            List<ObjectNode> list,
            Map<String, List<BiweeklyPlanItem>> finalBiweeklyPlanItemMap,
            Map<String, Map<String, List<ReportRecord>>> finalNextIdGroup,
            String cropSummary,
            Map<String, Set<String>> instructFromMap,
            Map<String, String> articleNoAndPartCodeMap,
            Map<String, String> articleNoAndSuitMap,
            Map<String, Integer> instructFormPrintPartCodeNumberMap) {
    }

    /**
     * 配送表前置查询条件初始化
     * @param queryDto
     * @param isPage
     * @return
     */
    private DeliveryStatisticQueryListResult getDeliveryStatisticQueryListResult(BiweeklyPlanItemQueryDto queryDto, Boolean isPage) {
//        List<String> queryModelIdList = getModelIdList(queryDto);

        List<BiweeklyPlanItem> biweeklyPlanItems = new ArrayList<>();
        PageInfo<InstructFormCropSortViewDto> pageInfo = new PageInfo<>();
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = new ArrayList<>();
        if (CollUtil.isEmpty(queryDto.getPlantTimeList()) &&
                CollUtil.isEmpty(queryDto.getDepartmentCodeList()) &&
                CollUtil.isEmpty(queryDto.getHangerLineIdList()) &&
                CollUtil.isEmpty(queryDto.getRealityDeliveryTimeList())) {
            List<String> sortIdList = new ArrayList<>();
            if (isPage){
                // trainNextStatus 需要过滤掉培训样的顺序号信息 培训样裁剪不在裁床裁
                pageInfo = instructFormCropSortService
                        .queryInstructFormCropSortPage(InstructFormCropSortQueryDto.builder()
                                .index(queryDto.getIndex())
                                .size(queryDto.getSize())
                                .serialNumber(queryDto.getSerialNumber())
                                .trainNextStatus(Boolean.FALSE)
                                .serialNumberList(queryDto.getSerialNumberList())
                                .modelId(queryDto.getModelId())
                                .articleNoList(queryDto.getArticleNoList()).build());
                if (pageInfo != null) {
                    sortIdList = pageInfo.getList().stream().map(InstructFormCropSortViewDto::getId).distinct().toList();
                }
            }else {
                instructFormCropSortViewDtos = instructFormCropSortService.queryList(InstructFormCropSortQueryDto.builder()
                        .index(queryDto.getIndex())
                        .size(queryDto.getSize())
                        .serialNumber(queryDto.getSerialNumber())
                        .serialNumberList(queryDto.getSerialNumberList())
                        .modelId(queryDto.getModelId())
                        .articleNoList(queryDto.getArticleNoList()).build());
                sortIdList = instructFormCropSortViewDtos.stream().map(InstructFormCropSortViewDto::getId).distinct().toList();
            }
            if (CollUtil.isNotEmpty(sortIdList)){
                biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder()
                        .instructFormCropSortIdList(sortIdList)
                        .deliveryStatus(queryDto.getDeliveryStatus())
                        .articleNoList(queryDto.getArticleNoList()).build());
            }
        } else {
            //分页查询配送表信息
            PageInfo<BiweeklyPlanItem> biweeklyPlanItemPageInfo = biweeklyPlanItemBiz.deliveryStatisticPage(queryDto);
            if (biweeklyPlanItemPageInfo != null) {
                biweeklyPlanItems = biweeklyPlanItemPageInfo.getList();
                List<String> sortIdList = biweeklyPlanItemPageInfo.getList().stream().map(BiweeklyPlanItem::getInstructFormCropSortId).distinct().toList();
                if (isPage){
                    pageInfo = instructFormCropSortService.queryInstructFormCropSortPage(InstructFormCropSortQueryDto.builder()
                            .index(queryDto.getIndex()).modelId(queryDto.getModelId())
                            .size(queryDto.getSize()).idList(sortIdList).trainNextStatus(Boolean.FALSE)
                            .articleNoList(queryDto.getArticleNoList()).build());
                }else {
                    instructFormCropSortViewDtos = instructFormCropSortService.queryList(InstructFormCropSortQueryDto.builder()
                            .index(queryDto.getIndex()).modelId(queryDto.getModelId())
                            .size(queryDto.getSize()).idList(sortIdList).trainNextStatus(Boolean.FALSE)
                            .articleNoList(queryDto.getArticleNoList()).build());
                }
            }
        }
        DeliveryStatisticQueryListResult queryListResult = new DeliveryStatisticQueryListResult(biweeklyPlanItems, pageInfo, instructFormCropSortViewDtos);
        return queryListResult;
    }

    private record DeliveryStatisticQueryListResult(List<BiweeklyPlanItem> biweeklyPlanItems, PageInfo<InstructFormCropSortViewDto> pageInfo, List<InstructFormCropSortViewDto> instructFormCropSortViewDtos) {
    }

    /**
     *  配套汇总
     *
     * @param node 节点
     * @param cropSummary 配套汇总
     * @param ptNumber 配套数
     * @param footerTotal 尾部合计
     */
    private void cropMinNumSummary(ObjectNode node, String cropSummary, AtomicInteger ptNumber, Map<String, Object> footerTotal) {
        int number = ptNumber.get();
        node.put(cropSummary, number);
        Object cropSummaryObj = footerTotal.get(cropSummary);
        int numberTotal = 0;
        if (cropSummaryObj != null) {
            numberTotal = Integer.parseInt(cropSummaryObj.toString());
        }
        footerTotal.put(cropSummary, number + numberTotal);
    }

    private Map<String, List<Model>> getModelMap(List<String> modelIdList) {
        Map<String, List<Model>> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIdList)){
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)){
                modelMap = models.stream().collect(Collectors.groupingBy(Model::getId));
            }
        }
        return modelMap;
    }

    private Map<String, List<CropSupermarketViewDto>> getSupermarketMap(List<String> modelIdList) {
        List<String> selectColumns = List.of("model_id","article_no","next_id","model_part_code","part_code","number");
        CropSupermarketQueryDto supermarketQueryDto = CropSupermarketQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(selectColumns).groupByColumns(selectColumns).modelIdList(modelIdList).build();
        List<CropSupermarketViewDto> cropSupermarketViewDtoList = supermarketClient.queryList(supermarketQueryDto);
        Map<String, List<CropSupermarketViewDto>> supermarketMap = null;
        if (CollUtil.isNotEmpty(cropSupermarketViewDtoList)) {
            supermarketMap = cropSupermarketViewDtoList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + i.getArticleNo() + i.getNextId()));
        }
        return supermarketMap;
    }

    private FormPrintQueryDtoListResult getFormPrintQueryDtoListResult(List<String> modelIdList) {
        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = new HashMap<>();
        Map<String, Integer> InstructFormPrintPartCodeNumberMap = new HashMap<>();
        //查询菲票,菲票只要生成就默认分包
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                .modelIdList(modelIdList)
                .build();
        formPrintQueryDto.setSelectColumns(List.of("model_id", "article_no", "crop_plan_times_id", "next_id", "part_code", "SUM(number) AS number"));
        formPrintQueryDto.setGroupByColumns(List.of("model_id", "article_no", "crop_plan_times_id", "next_id", "part_code"));
        formPrintQueryDto.setSortStatus(Boolean.FALSE);
        List<InstructFormPrintViewDto> formPrintViewDtos = instructFormPrintClient.queryList(formPrintQueryDto);
        if (CollUtil.isNotEmpty(formPrintViewDtos)) {
            //按款+布种分组 --> 再按照顺序号分组
            modelIdAndNextIdAndPartCodeGroup = formPrintViewDtos.stream().collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelId, Collectors.groupingBy(InstructFormPrintViewDto::getNextId, Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet()))));
            InstructFormPrintPartCodeNumberMap = formPrintViewDtos.stream().collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getArticleNo() + "-" + m.getPartCode() + "-" + m.getNextId(), InstructFormPrintViewDto::getNumber, (v1, v2) -> v1));
        }
        return new FormPrintQueryDtoListResult(modelIdAndNextIdAndPartCodeGroup, InstructFormPrintPartCodeNumberMap);
    }


    private record FormPrintQueryDtoListResult(
            Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup,
            Map<String, Integer> InstructFormPrintPartCodeNumberMap) {
    }

    private Map<String, List<InstructFormCropSortViewDto>> getPxyCropSortMap(List<String> modelIdList) {
        Map<String, List<InstructFormCropSortViewDto>> pxyCropSortMap = new HashMap<>();
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtoList =
                instructFormCropSortService.queryList(InstructFormCropSortQueryDto.builder().modelIdList(modelIdList).trainNextStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtoList)){
            pxyCropSortMap = instructFormCropSortViewDtoList.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getModelId));
        }
        return pxyCropSortMap;
    }

    private Map<String, HangerLineViewDto> getHangerLineViewDtoMap(List<BiweeklyPlanItem> biweeklyPlanItems) {
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(biweeklyPlanItems)){
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(biweeklyPlanItems.stream().map(BiweeklyPlanItem::getHangerLineId).distinct().toList()).build());
            if (CollUtil.isNotEmpty(hangerLineViewDtos)) {
                hangerLineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getId, hangerLineViewDto -> hangerLineViewDto));
            }
        }
        return hangerLineViewDtoMap;
    }

    private Map<String, Map<String, List<ReportRecord>>> getNextIdYpGroup(ReportRecordQueryDto recordQueryDto) {
        Map<String, Map<String, List<ReportRecord>>> nextIdYpGroup = new HashMap<>();
        recordQueryDto.setReportType(InspectTypeEnum.CROP_PIECE.getCode());
        List<ReportRecord> reportYpRecordList = recordBiz.queryList(recordQueryDto);
        if (CollUtil.isNotEmpty(reportYpRecordList)) {
            nextIdYpGroup = reportYpRecordList.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"-"+s.getPrintNextId(), Collectors.groupingBy(s -> s.getModelPartName())));
        }
        return nextIdYpGroup;
    }

    private Map<String, List<ModelPart>> getModelPartMap(List<String> modelIdList) {
        Map<String, List<ModelPart>> modelPartMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIdList)){
            //查询加工方案勾选的裁片信息
            ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelIdList(modelIdList).status(Boolean.TRUE).build();
            List<ModelWorkshopCourse> workshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
            if (CollUtil.isNotEmpty(workshopCourses)){
                List<String> modelPartIdList = workshopCourses.stream().map(ModelWorkshopCourse::getModelPartId).distinct().toList();
                List<ModelPart> modelPartViewDtos = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(modelPartIdList).build());
                if (CollUtil.isNotEmpty(modelPartViewDtos)){
                    modelPartMap = modelPartViewDtos.stream().collect(Collectors.groupingBy(ModelPart::getModelId));
                }
            }
        }
        return modelPartMap;
    }

    private List<String> getModelIdList(BiweeklyPlanItemQueryDto queryDto) {
        List<String> queryModelIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(queryDto.getModelCode())){
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().modelCode(queryDto.getModelCode()).build());
            if (CollUtil.isEmpty(models)){
                throw new ServiceException("款式查询不到该款号");
            }
            queryModelIdList = models.stream().map(Model::getId).distinct().toList();
        }
        return queryModelIdList;
    }

    private Map<String, List<ReceiveLogViewDto>> getArticleNoAndSerialNumberAndDateGroup(List<BiweeklyPlanItem> pageInfoList, List<Integer> serialNumberList) {
        Map<String, List<ReceiveLogViewDto>> articleNoAndSerialNumberAndDateGroup = new HashMap<>();
        ReceiveLogQueryDto receiveLogQueryDto = ReceiveLogQueryDto.builder().articleNoList(pageInfoList.stream().map(BiweeklyPlanItem::getArticleNo).distinct().toList()).serialNumberList(serialNumberList).build();
        List<ReceiveLogViewDto> receiveLogViewDtos = reportReceiveLogClient.queryList(receiveLogQueryDto);
        if (CollUtil.isNotEmpty(receiveLogViewDtos)) {
            articleNoAndSerialNumberAndDateGroup = receiveLogViewDtos.stream().collect(Collectors.groupingBy(m -> m.getArticleNo() + "-" + m.getSerialNumber()));
        }
        return articleNoAndSerialNumberAndDateGroup;
    }

    private Map<String, Map<String, Set<String>>> getModelIdAndWorkshopIdAndProcessCodeGroup(List<String> modelIdList, List<DataWorkshopViewDto> workshopViewDtos, List<String> workshopCodeList) {
        Map<String, Map<String, Set<String>>> modelIdAndWorkshopIdAndProcessCodeGroup = new HashMap<>();
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder().modelIdList(modelIdList).stage(1).build();
        List<ModelAnalysis> modelAnalyses = modelAnalysisBiz.queryList(analysisQueryDto);
        if (CollUtil.isNotEmpty(modelAnalyses)) {
            List<ModelAnalysisProcess> analysisProcessList = modelAnalysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder()
                    .analysisIdList(modelAnalyses.stream().map(ModelAnalysis::getId).distinct().toList())
                    .workShopIdList(workshopViewDtos.stream().filter(f -> workshopCodeList.contains(f.getCode())).map(DataWorkshopViewDto::getId).distinct().toList())
                    .disableFlag(BooleanEnum.NO.getCode().intValue()).build());
            if (CollUtil.isNotEmpty(analysisProcessList)) {
                modelIdAndWorkshopIdAndProcessCodeGroup = analysisProcessList.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"_"+s.getArticleNo(), Collectors.groupingBy(ModelAnalysisProcess::getWorkshop, Collectors.mapping(ModelAnalysisProcess::getProcessCode, Collectors.toSet()))));
            }
        }
        return modelIdAndWorkshopIdAndProcessCodeGroup;
    }

    private Map<String, Map<Integer, Map<String, List<ReportRecordCrop>>>> getModelIdAndNextIdAndWorkshopCodereportRecordCropsGroup(List<String> modelIdList, List<String> workshopCodeList, List<Integer> serialNumberList) {
        Map<String, Map<Integer, Map<String, List<ReportRecordCrop>>>> modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup = new HashMap<>();
        ReportRecordCropQueryDto recordCropQueryDto = ReportRecordCropQueryDto.builder().modelIdList(modelIdList).workshopCodeList(workshopCodeList).printNextIdList(serialNumberList).build();
        List<ReportRecordCrop> reportRecordCrops = reportRecordCropBiz.queryList(recordCropQueryDto);
        if (CollUtil.isNotEmpty(reportRecordCrops)) {
            modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup = reportRecordCrops.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"_"+s.getArticleNo(), Collectors.groupingBy(ReportRecordCrop::getPrintNextId, Collectors.groupingBy(ReportRecordCrop::getWorkshopCode))));
        }
        return modelIdAndNextIdAndWorkshopCodereportRecordCropsGroup;
    }

    private Map<String, Set<String>> getMdoelIShopCodeAndPartIdGroup(List<String> modelIdList, List<String> workshipCodeList) {
        Map<String, Set<String>> mdoelIShopCodeAndPartIdGroup = new HashMap<>();
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelIdList(modelIdList).dataWorkshopCodeList(workshipCodeList).status(Boolean.TRUE).build();
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            mdoelIShopCodeAndPartIdGroup = modelWorkshopCourses.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "-" + g.getDataWorkshopCode(), Collectors.mapping(ModelWorkshopCourse::getModelPartId, Collectors.toSet())));
        }
        return mdoelIShopCodeAndPartIdGroup;
    }

    private static Map<String, Map<Integer, List<CropDispatchViewDto>>> getThModelIdAndNextIdDispatchGroup(List<CropDispatchViewDto> dispatchViewDtos) {
        Map<String, Map<Integer, List<CropDispatchViewDto>>> thModelIdAndNextIdDispatchGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(dispatchViewDtos)) {
            //过滤烫画
            List<CropDispatchViewDto> thCropDispatchViewDtos = dispatchViewDtos.stream().filter(cropDispatchViewDto -> cropDispatchViewDto.getCraftDictionaryDetailCode().equals(CraftDictionaryDetailCodeStatus.TH.getValue().toString())).toList();
            if (CollUtil.isNotEmpty(thCropDispatchViewDtos)) {
                thModelIdAndNextIdDispatchGroup = thCropDispatchViewDtos.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId, Collectors.groupingBy(CropDispatchViewDto::getNextId)));
            }
        }
        return thModelIdAndNextIdDispatchGroup;
    }

    private static Map<String, Map<Integer, List<CropDispatchViewDto>>> getYxhModelIdAndNextIdDispatchGroup(List<CropDispatchViewDto> dispatchViewDtos) {
        Map<String, Map<Integer, List<CropDispatchViewDto>>> yxhModelIdAndNextIdDispatchGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(dispatchViewDtos)) {
            //过滤印绣花数据
            List<CropDispatchViewDto> yxhCropDispatchViewDtos = dispatchViewDtos.stream().filter(cropDispatchViewDto -> cropDispatchViewDto.getCraftDictionaryDetailCode().equals(CraftDictionaryDetailCodeStatus.YH.getValue().toString()) || cropDispatchViewDto.getCraftDictionaryDetailCode().equals(CraftDictionaryDetailCodeStatus.XH.getValue().toString())).toList();
            if (CollUtil.isNotEmpty(yxhCropDispatchViewDtos)) {
                yxhModelIdAndNextIdDispatchGroup = yxhCropDispatchViewDtos.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId, Collectors.groupingBy(CropDispatchViewDto::getNextId)));
            }
        }
        return yxhModelIdAndNextIdDispatchGroup;
    }

    private boolean initHangerListParam(BiweeklyPlanItemQueryDto queryDto) {
        if (CollUtil.isNotEmpty(queryDto.getDepartmentCodeList()) || CollUtil.isNotEmpty(queryDto.getHangerLineIdList())) {
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient
                    .queryList(HangerLineQueryDto.builder().idList(queryDto.getHangerLineIdList()).departmentCodeList(queryDto.getDepartmentCodeList()).build());
            if (CollUtil.isEmpty(hangerLineViewDtos)) {
                return true;
            }
            queryDto.setHangerLineIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList());
        }
        return false;
    }

    private boolean initSelectPlantDto(BiweeklyPlanItemQueryDto queryDto) {
        // 初始化时间区间查询
        List<LocalDate> plantTimeList = queryDto.getPlantTimeList();
        List<LocalDate> realityDeliveryTimeList = queryDto.getRealityDeliveryTimeList();
        if (StrUtil.isBlank(queryDto.getModelId()) && CollUtil.isEmpty(realityDeliveryTimeList)){
            throw new CheckedException("实际配送时间和款号必须选填一个");
        }
        if (CollUtil.isNotEmpty(plantTimeList)) {
            queryDto.setStartPlantTime(plantTimeList.get(0));
            queryDto.setEndPlantTime(plantTimeList.get(queryDto.getPlantTimeList().size() - 1));
        } else if (StrUtil.isBlank(queryDto.getModelCode()) &&
                CollUtil.isEmpty(queryDto.getDepartmentCodeList()) &&
                CollUtil.isEmpty(queryDto.getHangerLineIdList()) && CollUtil.isEmpty(realityDeliveryTimeList)) {
            //全部条件为空的情况下（默认时间）
            //配送表默认体现数据为计划配送日期为今日及之后的数据。
            //并:今日之前，但是车间配送时间为空的数据
            queryDto.setStartPlantTime(LocalDate.now());
        }
        queryDto.setDefaultPlantTimeStatus(Boolean.TRUE);

        //组别科室查询条件
        if (CollUtil.isNotEmpty(queryDto.getDepartmentCodeList()) || CollUtil.isNotEmpty(queryDto.getHangerLineIdList())) {
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient
                    .queryList(HangerLineQueryDto.builder().idList(queryDto.getHangerLineIdList()).departmentCodeList(queryDto.getDepartmentCodeList()).build());
            if (CollUtil.isEmpty(hangerLineViewDtos)) {
                return true;
            }
            queryDto.setHangerLineIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList());
        }

        // 套装标识
        if (StrUtil.isNotBlank(queryDto.getSuit())){
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(queryDto.getModelId()).suit(queryDto.getSuit()).build());
            if (CollUtil.isNotEmpty(modelColourGroups)){
                List<String> colourArticleNoList = modelColourGroups.stream().map(ModelColourGroup::getColourArticleNo).distinct().toList();
                queryDto.setArticleNoList(colourArticleNoList);
            }
        }
        return false;
    }

    /**
     * 配送表变态
     *
     * @param queryVo2Dto
     * @return
     */
    @Override
    public RestResult<ObjectNode> deliveryStatisticTableTitle(BiweeklyPlanItemQueryDto queryVo2Dto) {


        List<ObjectNode> columnsList = new ArrayList<>();
        ObjectNode vo = JsonUtils.createJson();
        vo.put("isHideOperation", true);
        vo.put("isHidePagination", false);
        vo.put("wrapperClassName", "zf-common-footerTotal-children");
        vo.put("rowKey", IdUtil.getSnowflakeNextIdStr());
        vo.putPOJO("columns", columnsList);


        columnsList.add(JsonUtils.createJson().put("title", "计划配送日期").put("dataIndex", "plantTime").put("filter", Boolean.TRUE).put("width", 150));
        columnsList.add(JsonUtils.createJson().put("title", "科室").put("dataIndex", "department").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "组别").put("dataIndex", "hangerLineName").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "款号").put("dataIndex", "modelCode").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "套装标识").put("dataIndex", "suit").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "货号").put("dataIndex", "articleNo").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "顺序号").put("dataIndex", "serialNumber").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "尺码").put("dataIndex", "measures").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "配套汇总").put("dataIndex", "cropSummary").put("filter", Boolean.TRUE));
        columnsList.add(JsonUtils.createJson().put("title", "裁剪主身数").put("dataIndex", "cropMainNumber").put("filter", Boolean.TRUE));

        //获取裁剪
        columnsList.add(getCropColumns());
        //获取印绣花
        columnsList.add(getYxhThColumns("印绣花", "yxhNumber", "yxhNumbers"));

        // 编号报工数
        columnsList.add(getNumberColumns("编号报工数", "bhReport"));

        columnsList.add(JsonUtils.createJson().put("title", "裁剪车间验片")
                .put("dataIndex", "ypReport").put("width", 150));

        //获取烫画
        columnsList.add(getYxhThColumns("外发烫画", "thNumber", "thNumbers"));

        columnsList.add(getReportWorkCodeColumns("配套线外", WorkshopCodeEnum.PTZXW.getCode()));
        // 仓库线外
        columnsList.add(getWorkshopCodeColumns("仓库线外", WorkshopCodeEnum.CKXWZ.getCode()));
        // 烫画
        columnsList.add(getWorkshopCodeColumns("烫画", WorkshopCodeEnum.TH.getCode()));
        columnsList.add(getReportWorkCodeColumns("模板", WorkshopCodeEnum.MB.getCode()));
        columnsList.add(getReportWorkCodeColumns("充绒", WorkshopCodeEnum.CR.getCode()));
        //获取入库数
        columnsList.add(getPsAndRkColumns("入库数", "storedCutPieces"));
        //获取发车间数
        columnsList.add(getPsAndRkColumns("车间数", "dispatchedVehicles"));

        columnsList.add(JsonUtils.createJson().put("title", "模板配送时间").put("dataIndex", "templateDeliveryTime").put("width", 140).put("filter", Boolean.TRUE));
        //获取配送情况数据
        columnsList.add(getRealityDeliveryTimeColumns());
        columnsList.add(JsonUtils.createJson().put("title", "未配送原因").put("dataIndex", "memo"));

        //印绣花回复可编辑
        ObjectNode fieldProps = JsonUtils.createJson().put("edit", Boolean.TRUE).putPOJO("modalConfig", JsonUtils.createJson().put("title", "印绣花回复").put("targetId", "distribution-schedule-table-yxhReply-edit"));
        columnsList.add(JsonUtils.createJson().put("title", "印绣花回复").put("dataIndex", "yxhReply").put("valueType", "page_modal").putPOJO("fieldProps", fieldProps));


        return RestResult.success(JsonUtils.createJson().putPOJO("tableConfig", vo));
    }

    /**
     * 配送表-导出
     *
     * @param queryVo  查询vo
     * @param response 响应
     * @author lifuhao
     * @date 2025/06/20 19:53:41
     */
    @Override
    public void deliveryStatisticExport(BiweeklyPlanItemQueryDto queryVo, HttpServletResponse response) {
        if (StrUtil.isBlank(queryVo.getModelId())){
            throw new CheckedException("请选择款号");
        }
        RestResult<ObjectNode> result = this.deliveryStatistic(queryVo,Boolean.FALSE);
        List<InstructFormCropSortGetExportVo> exportVoList = JsonUtils.parseArray(JsonUtils.toJsonString(result.getBody().get("data")), InstructFormCropSortGetExportVo.class);
        ExcelUtil.exportExcel(exportVoList,"配送统计表", InstructFormCropSortGetExportVo.class, response);
    }

    /**
     * 获取工段数据
     *
     * @param title
     * @param dataIndex
     * @return
     */
    private ObjectNode getWorkshopCodeColumns(String title, String dataIndex) {

        ObjectNode workshopCodeColumns = JsonUtils.createJson().put("title", title).put("dataIndex", dataIndex + "Number").put("filterSearch", false).put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        workshopCodeColumns.putPOJO("fieldProps", fieldProps);
        ObjectNode modalConfig = JsonUtils.createJson();
        fieldProps.putPOJO("modalConfig", modalConfig);

        modalConfig.putPOJO("parameterConfiguration", List.of("modelId", "productLineId", "workshopId-" + dataIndex, "nextIdList"));

        ObjectNode addRouter = JsonUtils.createJson();
        modalConfig.putPOJO("addRouter", addRouter);
        addRouter.put("id", "1793207405662597120");
        addRouter.put("parentId", "1740286219647905792");
        addRouter.put("title", "配套/车缝线外报工");
        addRouter.put("component", "ReportTable");
        addRouter.put("targetId", "outside-sewing-thread-production-manager");

        ObjectNode sonPageListOne = JsonUtils.createJson();
        addRouter.putPOJO("sonPageList", List.of(sonPageListOne));
        sonPageListOne.put("id", "1793207405662597120");
        sonPageListOne.put("parentId", "1740286219647905792");
        sonPageListOne.put("title", "配套/车缝线外报工");
        sonPageListOne.put("sort", "4");
        sonPageListOne.put("component", "ReportTable");
        sonPageListOne.put("targetId", "outside-sewing-thread-production-manager");
        return workshopCodeColumns;
    }



    /**
     * 获取工段数据
     *
     * @param title
     * @param dataIndex
     * @return
     */
    private ObjectNode getReportWorkCodeColumns(String title, String dataIndex) {

        ObjectNode workshopCodeColumns = JsonUtils.createJson().put("title", title).put("dataIndex", dataIndex + "Number").put("filterSearch", false).put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        workshopCodeColumns.putPOJO("fieldProps", fieldProps);
        ObjectNode modalConfig = JsonUtils.createJson();
        fieldProps.putPOJO("modalConfig", modalConfig);

        modalConfig.putPOJO("parameterConfiguration", List.of("modelId", "workshopCode-" + dataIndex, "serialNumber", "articleNo", "modelId"));

        ObjectNode addRouter = JsonUtils.createJson();
        modalConfig.putPOJO("addRouter", addRouter);
        addRouter.put("id", "1926970184424222720");
        addRouter.put("parentId", "1787766356060303360");
        addRouter.put("title", "线外报工明细");
        addRouter.put("component", "ReportTable");
        addRouter.put("targetId", "sewing-outside-approval-detail");

        ObjectNode sonPageListOne = JsonUtils.createJson();
        addRouter.putPOJO("sonPageList", List.of(sonPageListOne));
        sonPageListOne.put("id", "1926970184424222720");
        sonPageListOne.put("parentId", "1787766356060303360");
        sonPageListOne.put("title", "线外报工明细");
        sonPageListOne.put("sort", "4");
        sonPageListOne.put("component", "ReportTable");
        sonPageListOne.put("targetId", "sewing-outside-approval-detail");
        return workshopCodeColumns;
    }


    /**
     * 获取配送情况数据
     *
     * @return
     */
    private ObjectNode getRealityDeliveryTimeColumns() {
        ObjectNode realityDeliveryTimeColumns = JsonUtils.createJson().put("title", "车间配送时间").put("dataIndex", "realityDeliveryTime").put("filterSearch", false).put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        realityDeliveryTimeColumns.putPOJO("fieldProps", fieldProps);
        ObjectNode modalConfig = JsonUtils.createJson();
        fieldProps.putPOJO("modalConfig", modalConfig);

        modalConfig.putPOJO("parameterConfiguration", List.of("serialNumber", "articleNo"));

        ObjectNode addRouter = JsonUtils.createJson();
        modalConfig.putPOJO("addRouter", addRouter);
        addRouter.put("id", "1785211348068495360");
        addRouter.put("parentId", "1720000652315303990");
        addRouter.put("title", "吊挂领裁日志");
        addRouter.put("component", "ZFCommonTable");
        addRouter.put("targetId", "collar-cutting-logs-hang-manager-production-manager-table");

        ObjectNode sonPageListOne = JsonUtils.createJson();
        addRouter.putPOJO("sonPageList", List.of(sonPageListOne));
        sonPageListOne.put("id", "1785211348068495360");
        sonPageListOne.put("parentId", "1720000652315303990");
        sonPageListOne.put("title", "吊挂领裁日志");
        sonPageListOne.put("sort", "9");
        sonPageListOne.put("component", "ZFCommonTable");
        sonPageListOne.put("targetId", "collar-cutting-logs-hang-manager-production-manager-table");
        return realityDeliveryTimeColumns;
    }


    /**
     * 获取印绣花烫画数据
     *
     * @return
     */
    private ObjectNode getYxhThColumns(String title, String dataIndex, String selectColumn) {

        ObjectNode thColumns = JsonUtils.createJson()
                .put("title", title)
                .put("dataIndex", dataIndex)
                .put("filterSearch", false)
                .put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        thColumns.putPOJO("fieldProps", fieldProps);
        ObjectNode modalConfig = JsonUtils.createJson();
        fieldProps.putPOJO("modalConfig", modalConfig);
        modalConfig.put("mode", "multiple");
        modalConfig.putPOJO("parameterConfiguration", List.of("modelId", "craftDictionaryDetailCodeList-" + selectColumn, "nextIdList"));

        ObjectNode addRouter = JsonUtils.createJson();
        modalConfig.putPOJO("addRouter", addRouter);
        addRouter.put("id", "1742837242899918848");
        addRouter.put("parentId", "1740285472931770368");
        addRouter.put("title", "印绣花明细");
        addRouter.put("component", "ReportTable");
        addRouter.put("targetId", "needlepoint-children");

        ObjectNode sonPageListOne = JsonUtils.createJson();
        addRouter.putPOJO("sonPageList", List.of(sonPageListOne));
        sonPageListOne.put("id", "1742837242899918848");
        sonPageListOne.put("parentId", "1740285472931770368");
        sonPageListOne.put("title", "印绣花明细");
        sonPageListOne.put("sort", "4");
        sonPageListOne.put("component", "ReportTable");
        sonPageListOne.put("targetId", "needlepoint-children");
        return thColumns;

    }

    private ObjectNode getNumberColumns(String title, String dataIndex) {
        ObjectNode thColumns = JsonUtils.createJson()
                .put("title", title)
                .put("dataIndex", dataIndex)
                .put("width", 150)
                .put("filterSearch", false)
                .put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        thColumns.putPOJO("fieldProps", fieldProps);

        ObjectNode modalConfig = JsonUtils.createJson();


        modalConfig.putPOJO("parameterConfiguration", CollUtil.toList("modelId","nextIdList"));

        ObjectNode addRouter = JsonUtils.createJson();
        addRouter.putPOJO("id", "1750426576058478592");
        addRouter.putPOJO("parentId", "1740285472931770368");
        addRouter.putPOJO("title", "编号配套表");
        addRouter.putPOJO("component", "ReportTable");
        addRouter.putPOJO("targetId", "number-film");

        ArrayNode sonPageList = JsonUtils.createArrayJson();
        ObjectNode sonPageNode = JsonUtils.createJson();
        sonPageNode.putPOJO("id", "1750426576058478592");
        sonPageNode.putPOJO("parentId", "1740285472931770368");
        sonPageNode.putPOJO("title", "编号配套表");
        sonPageNode.putPOJO("sort", "4");
        sonPageNode.putPOJO("component", "ReportTable");
        sonPageNode.putPOJO("targetId", "number-film");
        sonPageList.add(sonPageNode);

        addRouter.putPOJO("sonPageList", sonPageList);
        modalConfig.putPOJO("addRouter", addRouter);
        fieldProps.putPOJO("modalConfig", modalConfig);

        return thColumns;
    }


    private ObjectNode getPsAndRkColumns(String title, String dataIndex) {
        ObjectNode thColumns = JsonUtils.createJson()
                .put("title", title)
                .put("dataIndex", dataIndex)
                .put("width", 150)
                .put("filter", true)
                .put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        thColumns.putPOJO("fieldProps", fieldProps);

        ObjectNode modalConfig = JsonUtils.createJson();


        modalConfig.putPOJO("parameterConfiguration", CollUtil.toList("modelId","articleNo","serialNumber"));

        ObjectNode addRouter = JsonUtils.createJson();
        addRouter.putPOJO("id", "1852321992349261824");
        addRouter.putPOJO("parentId", "1814123172801216512");
        addRouter.putPOJO("title", "顺序号明细表");
        addRouter.putPOJO("component", "ZFCommonTable");
        addRouter.putPOJO("targetId", "sequence-number-detail-mating-statistics-mating-report-manager-table");

        ArrayNode sonPageList = JsonUtils.createArrayJson();
        ObjectNode sonPageNode = JsonUtils.createJson();
        sonPageNode.putPOJO("id", "1852321992349261824");
        sonPageNode.putPOJO("parentId", "1814123172801216512");
        sonPageNode.putPOJO("title", "顺序号明细表");
        sonPageNode.putPOJO("sort", "1");
        sonPageNode.putPOJO("component", "ZFCommonTable");
        sonPageNode.putPOJO("targetId", "sequence-number-detail-mating-statistics-mating-report-manager-table");
        sonPageList.add(sonPageNode);

        addRouter.putPOJO("sonPageList", sonPageList);
        modalConfig.putPOJO("addRouter", addRouter);
        fieldProps.putPOJO("modalConfig", modalConfig);

        return thColumns;
    }

    /**
     * 获取裁剪调整数据
     *
     * @return
     */
    private ObjectNode getCropColumns() {
        ObjectNode cropColumns = JsonUtils.createJson().put("title", "裁剪配套数")
                .put("dataIndex", "cropNumber").put("filterSearch", false)
                .put("valueType", "page_drilldown_menu");
        ObjectNode fieldProps = JsonUtils.createJson();
        cropColumns.putPOJO("fieldProps", fieldProps);
        ObjectNode modalConfig = JsonUtils.createJson();
        fieldProps.putPOJO("modalConfig", modalConfig);

        modalConfig.putPOJO("parameterConfiguration", List.of("modelId", "nextIdList"));

        ObjectNode addRouter = JsonUtils.createJson();
        modalConfig.putPOJO("addRouter", addRouter);
        addRouter.put("id", "1745332009873371136");
        addRouter.put("parentId", "1740285472931770368");
        addRouter.put("title", "拉布裁剪记录表");
        addRouter.put("component", "ReportTable");
        addRouter.put("targetId", "clipping-record");

        ObjectNode sonPageListOne = JsonUtils.createJson();
        addRouter.putPOJO("sonPageList", List.of(sonPageListOne));
        sonPageListOne.put("id", "1745332009873371136");
        sonPageListOne.put("parentId", "1740285472931770368");
        sonPageListOne.put("title", "拉布裁剪记录表");
        sonPageListOne.put("sort", "5");
        sonPageListOne.put("component", "ReportTable");
        sonPageListOne.put("targetId", "clipping-record");
        return cropColumns;
    }

    /**
     * 设置配套报工数量
     *
     * @param workshopCodeList                                           工段code
     * @param finalModelIdAndWorkshopIdAndProcessCodeGroup               工序对应的数据
     * @param finalModelIdAndNextIdAndWorkshopCodereportRecordCropsGroup
     * @param footerTotal                                                汇总
     * @param f
     * @param node
     */
    private void setWorkShopNumber(List<String> workshopCodeList,
                                   Map<String, Map<String, Set<String>>> finalModelIdAndWorkshopIdAndProcessCodeGroup,
                                   Map<String, Map<Integer, Map<String, List<ReportRecordCrop>>>> finalModelIdAndNextIdAndWorkshopCodereportRecordCropsGroup,
                                   Map<String, Object> footerTotal,
                                   InstructFormCropSortViewDto f,
                                   ObjectNode node,
                                   Map<String, String> finalWorkshopCodeAndIdMap,
                                   AtomicInteger ptNumber) {
        //没有对应的工段，不做处理
        if (finalWorkshopCodeAndIdMap == null) {
            return;
        }

        node.put(WorkshopCodeEnum.PTZXW.getCode(), WorkshopCodeEnum.PTZXW.getCode());
        node.put(WorkshopCodeEnum.MB.getCode(), WorkshopCodeEnum.MB.getCode());
        node.put(WorkshopCodeEnum.CR.getCode(), WorkshopCodeEnum.CR.getCode());
        node.put(WorkshopCodeEnum.CKXWZ.getCode(), finalWorkshopCodeAndIdMap.get(WorkshopCodeEnum.CKXWZ.getCode()));
        node.put(WorkshopCodeEnum.TH.getCode(), finalWorkshopCodeAndIdMap.get(WorkshopCodeEnum.TH.getCode()));

        //款式工序、配套线外报工
        Map<String, Set<String>> workshopIdAndProcessCodeGroup = finalModelIdAndWorkshopIdAndProcessCodeGroup.get(f.getModelId()+"_"+f.getArticleNo());
        Map<Integer, Map<String, List<ReportRecordCrop>>> nextIdAndWorkshopCodereportRecordCropsGroup = finalModelIdAndNextIdAndWorkshopCodereportRecordCropsGroup.computeIfAbsent(f.getModelId()+"_"+f.getArticleNo(), k -> new HashMap<>());
        if (workshopIdAndProcessCodeGroup != null) {
            Map<String, List<ReportRecordCrop>> workshopCodereportRecordCropsGroup = nextIdAndWorkshopCodereportRecordCropsGroup
                    .computeIfAbsent(f.getSerialNumber(), k -> new HashMap<>());
            //工段校验
            for (String workshopCode : workshopCodeList) {
                //对应工段报工的数据
                List<ReportRecordCrop> reportRecordCropList = workshopCodereportRecordCropsGroup.get(workshopCode);
                //工序编码
                //查询工段id（这里反查一下是因为工序编排那边的数据，工段可能是空的，为了保险起见，还是用id）
                String workshopId = finalWorkshopCodeAndIdMap.get(workshopCode);
                if (workshopId == null) {
                    return;
                }
                Set<String> processCodeList = workshopIdAndProcessCodeGroup.get(workshopId);
                if (CollUtil.isNotEmpty(processCodeList)) {
                    if (node.get(workshopCode + "Number") == null) {
                        node.put(workshopCode + "Number", 0);
                    }

                    if (reportRecordCropList != null) {
                        //配套报工工序编码
                        Set<String> cropProcessCodeList = reportRecordCropList.stream()
                                .map(ReportRecordCrop::getProcessLibCode).collect(Collectors.toSet());
                        //如果报工的工序编码  包含所有的款式工序编码，则说明对应的工段报工全部完成了
                        if (cropProcessCodeList.containsAll(processCodeList)) {
                            node.put(workshopCode + "Number", f.getQuality());
                            ptNumber.accumulateAndGet(f.getQuality(), Math::min);
                            //合计获取
                            Object workshopCodeObj = footerTotal.get(workshopCode + "Number");
                            int footerTotalNumber = 0;
                            if (workshopCodeObj != null) {
                                footerTotalNumber = Integer.parseInt(workshopCodeObj.toString());
                            }
                            footerTotal.put(workshopCode + "Number", footerTotalNumber + f.getQuality());

                        }
                    }
                }

            }
        }
    }

    /**
     * @param finalModelIdAndNextIdDispatchGroup 印绣花烫画数据
     * @param f                                  双周计划详情
     * @param node                               返回数据
     * @param keyStr                             key值
     * @param footerTotal                        合计数据
     * @param craftDictionaryDetailCodeList      工艺查询条件
     */
    private void setYxhThNumber(Map<String, Map<Integer, List<CropDispatchViewDto>>> finalModelIdAndNextIdDispatchGroup,
                                BiweeklyPlanItem f,
                                ObjectNode node,
                                String keyStr,
                                Map<String, Object> footerTotal, List<String> craftDictionaryDetailCodeList,
                                Map<String, Set<String>> mdoelIShopCodeAndPartIdGroup, AtomicInteger ptNumber) {

        //过滤出加工方案勾选的裁片id
        Set<String> partIdSet = new HashSet<>();
        if (craftDictionaryDetailCodeList.size() == 1) {
            //说明是烫画
            Set<String> partIdSet1 = mdoelIShopCodeAndPartIdGroup.get(f.getModelId() + "-" + WorkshopCodeEnum.TH.getCode());
            if (partIdSet1 != null) {
                partIdSet.addAll(partIdSet1);
            }
        } else {
            //说明是印绣花
            Set<String> partIdSet1 = mdoelIShopCodeAndPartIdGroup.get(f.getModelId() + "-" + WorkshopCodeEnum.WFYXH.getCode());
            Set<String> partIdSet2 = mdoelIShopCodeAndPartIdGroup.get(f.getModelId() + "-" + WorkshopCodeEnum.WFXH.getCode());
            if (partIdSet1 != null) {
                partIdSet.addAll(partIdSet1);
            }
            if (partIdSet2 != null) {
                partIdSet.addAll(partIdSet2);
            }
        }

        Map<Integer, List<CropDispatchViewDto>> nextIdAndDispatchGroup = finalModelIdAndNextIdDispatchGroup.get(f.getModelId());
        int number = 0;
        if (nextIdAndDispatchGroup != null) {
            //当前顺序号分包过的布种
            List<CropDispatchViewDto> dispatchViewDtoList = nextIdAndDispatchGroup.get(f.getSerialNumber());
            if (dispatchViewDtoList != null) {
                //过滤需是否符合印绣花或者烫画的数据
                List<CropDispatchViewDto> cropDispatchViewDtos = dispatchViewDtoList.stream().filter(dispatchViewDto -> partIdSet.contains(dispatchViewDto.getModelPartId()) && dispatchViewDto.getDeliveryStatus() && dispatchViewDto.getReceiveStatus()).toList();
                if (CollUtil.isNotEmpty(cropDispatchViewDtos) && cropDispatchViewDtos.size() == dispatchViewDtoList.size()) {
                    //如果印绣花工艺全部已经外发回收回来了，则说明印绣花完成了
                    number = f.getNumber();
                }
            }
        }
        //款号对应工段如烫画/线外报工无工序或外发（不要体现0）
        if (number > 0) {
            node.put(keyStr, number);
        }
        node.putPOJO(keyStr + "s", craftDictionaryDetailCodeList);
        //合计获取
        Object numberObj = footerTotal.get(keyStr);
        if (numberObj != null) {
            footerTotal.put(keyStr, Integer.parseInt(numberObj.toString()) + number);
        }

        // 最小合计
        ptNumber.accumulateAndGet(number, Math::min);
    }

    /**
     * 设置裁剪数量
     *
     * @param finalModelIdAndNextIdAndPartCodeGroup 菲票打印数据
     * @param footerTotal
     * @param f
     * @param node
     * @param partCodeList 裁剪计划对应的布种
     */
    private void setCropNumber(Map<String, Map<Integer, Set<String>>> finalModelIdAndNextIdAndPartCodeGroup, Map<String, Object> footerTotal, BiweeklyPlanItem f, ObjectNode node, List<String> partCodeList) {
        Map<Integer, Set<String>> nextIdAndPartCodeGroup = finalModelIdAndNextIdAndPartCodeGroup.get(f.getModelId());
        //裁剪分包数据
        int cropNumber = 0;
        if (nextIdAndPartCodeGroup != null) {
            //当前顺序号分包过的布种
            Set<String> partCodeListFb = nextIdAndPartCodeGroup.get(f.getSerialNumber());
            if (partCodeListFb != null) {
                if (partCodeList != null && partCodeListFb.size() >= partCodeList.size()) {
                    //如果报工布种大于裁剪计划裁次布种，则全部完成
                    cropNumber = f.getNumber();
                }
            }
        }
        node.put("cropNumber", cropNumber);

        //合计获取
        Object cropNumberObj = footerTotal.get("cropNumber");
        if (cropNumberObj != null) {
            footerTotal.put("cropNumber", Integer.parseInt(cropNumberObj.toString()) + cropNumber);
        }
    }

    /**
     * 设置合计
     *
     * @param footerTotal
     */
    private void setFooterTotal(Map<String, Object> footerTotal) {
        footerTotal.put("plantTime", "合计");
        footerTotal.put("plantTime_cellConfig", JsonUtils.createJson().put("colSpan", 8));
        footerTotal.put("department", "department");
        footerTotal.put("department_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("hangerLineName", "hangerLineName");
        footerTotal.put("hangerLineName_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("modelCode", "modelCode");
        footerTotal.put("modelCode_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("suit", "suit");
        footerTotal.put("suit_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("articleNo", "articleNo");
        footerTotal.put("articleNo_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("serialNumber", "serialNumber");
        footerTotal.put("serialNumber_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("measures", "measures");
        footerTotal.put("measures_cellConfig", JsonUtils.createJson().put("colSpan", 0));
        footerTotal.put("cropNumber", 0);
        footerTotal.put("yxhNumber", 0);
        footerTotal.put("thNumber", 0);
        footerTotal.put(WorkshopCodeEnum.PTZXW.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.CKXWZ.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.MB.getCode() + "Number", 0);
        footerTotal.put(WorkshopCodeEnum.CR.getCode() + "Number", 0);
        footerTotal.put("storedCutPieces", 0);
        footerTotal.put("dispatchedVehicles", 0);
        footerTotal.put("cropSummary", 0);
        footerTotal.put("cropMainNumber", 0);

    }


}
