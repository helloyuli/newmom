package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.BiweeklyPlanStatus;
import com.cnatii.mom.common.enums.product.WeekEnum;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.HangerLineDeptClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerSingleFlowViewDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanAddDto;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemAddDto;
import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.output.InstructFormSortBiweeklyExportVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 双周计划表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class BiweeklyPlanServiceImpl implements BiweeklyPlanService {


    private final BiweeklyPlanBiz biweeklyPlanBiz;
    private final BiweeklyPlanItemBiz biweeklyPlanItemBiz;
    private final BiweeklyPlanItemSnapshotBiz biweeklyPlanItemSnapshotBiz;

    private final BiweeklyPlanDateBiz biweeklyPlanDateBiz;
    private final BiweeklyPlanDateSnapshotBiz biweeklyPlanDateSnapshotBiz;
    private final InstructFormCropSortBiz instructFormCropSortBiz;
    private final ModelBiz modelBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelWorkSchemeBiz modelWorkSchemeBiz;
    private final ModelWorkshopAllocationService service;
    private final OrderDetailsBiz orderDetailsBiz;
    private final ModelPartBiz modelPartBiz;
    private final ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    CalendarSettingDeptService calendarSettingDeptService;

    @Resource
    private HangerLineClient hangerLineClient;

    @Resource
    private HangerLineDeptClient hangerLineDeptClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private MessagePushServce messagePushServce;

    @Resource
    private ModelWorkSchemeService modelWorkSchemeService;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;


    public BiweeklyPlanServiceImpl(BiweeklyPlanBiz biweeklyPlanBiz, BiweeklyPlanItemBiz biweeklyPlanItemBiz, BiweeklyPlanItemSnapshotBiz biweeklyPlanItemSnapshotBiz, BiweeklyPlanDateBiz biweeklyPlanDateBiz, BiweeklyPlanDateSnapshotBiz biweeklyPlanDateSnapshotBiz, InstructFormCropSortBiz instructFormCropSortBiz, ModelBiz modelBiz, ModelColourGroupBiz modelColourGroupBiz, ModelWorkSchemeBiz modelWorkSchemeBiz, ModelWorkshopAllocationService service, OrderDetailsBiz orderDetailsBiz, ModelPartBiz modelPartBiz, ModelWorkshopAllocationBiz modelWorkshopAllocationBiz) {
        this.biweeklyPlanBiz = biweeklyPlanBiz;
        this.biweeklyPlanItemBiz = biweeklyPlanItemBiz;
        this.biweeklyPlanItemSnapshotBiz = biweeklyPlanItemSnapshotBiz;
        this.biweeklyPlanDateBiz = biweeklyPlanDateBiz;
        this.biweeklyPlanDateSnapshotBiz = biweeklyPlanDateSnapshotBiz;
        this.instructFormCropSortBiz = instructFormCropSortBiz;
        this.modelBiz = modelBiz;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelWorkSchemeBiz = modelWorkSchemeBiz;
        this.service = service;
        this.orderDetailsBiz = orderDetailsBiz;
        this.modelPartBiz = modelPartBiz;
        this.modelWorkshopAllocationBiz = modelWorkshopAllocationBiz;
    }


    /**
     * 保存产线双周计划
     *
     * @param objectNode
     * @return
     */
    @Override
    public String saveBiweeklyPlan(ObjectNode objectNode) {
        return saveBiweeklyPlanDept(objectNode);

        //1、校验参数是否正常
//        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
//        //校验产线
//        boolean hangerLineCodeBoolean = objectNode.has("hangerLineCode");
//        boolean hangerLineIdBoolean = objectNode.has("hangerLineId");
////        boolean hangerLineNameBoolean = objectNode.has("hangerLineName");
//        boolean deptCalendarListBoolean = objectNode.has("deptCalendarList");
//        boolean plantTimeNodeBoolean = objectNode.has("plantTimeNode");
//
//        boolean deptId = objectNode.has("deptId");
//        if (!deptId){
//            throw new ServiceException("班组不能为空");
//        }
//
//        //校验
//        checkParam(hangerLineIdBoolean, hangerLineCodeBoolean, deptCalendarListBoolean, plantTimeNodeBoolean);
//        //时间格式化
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        //双周计划整体id
//        String biweeklyPlanId = IdUtil.getSnowflakeNextIdStr();
//        if (productBiweeklyPlanIdBoolean) {
//            biweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();
//        }
//
//
//        String hangerLineId = objectNode.get("hangerLineId").asText();
//        String hangerLineCode = objectNode.get("hangerLineCode").asText();
//        String hangerLineName = initHangerLineName(hangerLineId);
//
//
//        //2、处理时间
//        //处理时间区间
//        savePlanData(objectNode, productBiweeklyPlanIdBoolean, formatter, biweeklyPlanId);
//
//        //3、处理时间对象
//        //保存时间对象
//        JsonNode plantTimeNode = objectNode.get("plantTimeNode");
//        //排产日期
//        boolean plantTimeBoolean = !plantTimeNode.has("plantTime");
//        if (plantTimeBoolean) {
//            throw new ServiceException("排产日期时间为空");
//        }
////
////        int targetNumber = 0;
////        boolean targetNumberHas = plantTimeNode.has("targetNumber");
////        if (targetNumberHas){
////            targetNumber = plantTimeNode.get("targetNumber").asInt();
////        }
//
//        String plantTimeStr = plantTimeNode.get("plantTime").asText();
//        int targetNumber = getTargetNumber(plantTimeNode);
//        LocalDate plantTime = LocalDate.parse(plantTimeStr, formatter);
//
//        List<String> modelIdList = handleData(objectNode, plantTime, plantTimeNode, productBiweeklyPlanIdBoolean, biweeklyPlanId, targetNumber, hangerLineId, hangerLineCode, hangerLineName);
//
//
//        //4、处理双周计划主表信息
////        BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().build();
////        planDateQueryDto.setProductBiweeklyPlanId(biweeklyPlanId);
////        planDateQueryDto.setSortColumn("+plantTime");
////        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
////        if (CollUtil.isEmpty(biweeklyPlanDates) || biweeklyPlanDates.size() == 0){
////            throw new ServiceException("没有双周计划日期");
////        }
//
//        //只查询第一条对应的正序倒序第一条数据即可
//        //查询最开始
//        BiweeklyPlanDateQueryDto planDateQueryDtoStart = BiweeklyPlanDateQueryDto.builder().build();
//        planDateQueryDtoStart.setProductBiweeklyPlanId(biweeklyPlanId);
//        planDateQueryDtoStart.setSortColumn("+plantTime");
//        BiweeklyPlanDate planDateStart = biweeklyPlanDateBiz.queryByModel(planDateQueryDtoStart);
//        LocalDate plantStartTime = planDateStart.getPlantTime();
//
//        //查询结束的数据
//        BiweeklyPlanDateQueryDto planDateQueryDtoEnd = BiweeklyPlanDateQueryDto.builder().build();
//        planDateQueryDtoEnd.setProductBiweeklyPlanId(biweeklyPlanId);
//        planDateQueryDtoEnd.setSortColumn("-plantTime");
//        BiweeklyPlanDate planDateEnd = biweeklyPlanDateBiz.queryByModel(planDateQueryDtoEnd);
//        LocalDate plantEndTime = planDateEnd.getPlantTime();
//
//
//        //拿到最后一个日期就是结束日期
//        //双周计划总数
//        QueryWrapper<BiweeklyPlanDate> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("product_biweekly_plan_id", biweeklyPlanId);
//        queryWrapper.select("SUM(date_plant_number) as date_plant_number");
//        BiweeklyPlanDate planDateBizOne = biweeklyPlanDateBiz.getOne(queryWrapper);
//        Integer totalNumber = planDateBizOne.getDatePlantNumber();
//
////        int totalNumber = biweeklyPlanDates.stream().mapToInt(BiweeklyPlanDate::getDatePlantNumber).sum();
//
//
//        //更新一下历史的状态 -->需要拿到一个最新的数据
////        List<BiweeklyPlan> biweeklyPlanList = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().hangerLineId(hangerLineId).build());
////        if (CollUtil.isNotEmpty(biweeklyPlanList)) {
////            biweeklyPlanList.forEach(f -> {
////                f.setLastStatus(Boolean.FALSE);
////            });
////            biweeklyPlanBiz.updateBatchById(biweeklyPlanList);
////        }
//
////        saveBiweeklyPlan(productBiweeklyPlanIdBoolean, hangerLineId, biweeklyPlanId, hangerLineCode, hangerLineName, plantEndTime, plantStartTime);
//
//        // 外单自动推送消息自动生成加工方案
//        if (CollUtil.isNotEmpty(modelIdList)){
//            addPushMessageAndProcessScheme(modelIdList,plantTime);
//        }
//
//
//        return biweeklyPlanId;

    }

    /**
     * 保存产线双周计划 (按部门)
     *
     * @param objectNode
     * @return
     */
    public String saveBiweeklyPlanDept(ObjectNode objectNode) {

        // 获取吊挂产线信息
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtos();


        //1、校验参数是否正常
        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
        //校验产线
        boolean deptNameBoolean = objectNode.has("deptName");
        boolean deptIdBoolean = objectNode.has("deptId");
        boolean deptCalendarListBoolean = objectNode.has("deptCalendarList");
        boolean plantTimeNodeBoolean = objectNode.has("plantTimeNode");

        //校验
        checkParam(deptIdBoolean, deptNameBoolean,deptCalendarListBoolean, plantTimeNodeBoolean);
        //时间格式化
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        //双周计划整体id
        String biweeklyPlanId = IdUtil.getSnowflakeNextIdStr();
        if (productBiweeklyPlanIdBoolean) {
            biweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();
        }

        String deptId = objectNode.get("deptId").asText();
        String deptName = objectNode.get("deptName").asText();

        AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(deptId).build());
        deptName = accountDeptViewDto.getName();


        //2、处理时间
        //处理时间区间
        savePlanData(objectNode, productBiweeklyPlanIdBoolean, formatter, biweeklyPlanId);

        //3、处理时间对象
        //保存时间对象
        JsonNode plantTimeNode = objectNode.get("plantTimeNode");
        //排产日期
        boolean plantTimeBoolean = !plantTimeNode.has("plantTime");
        if (plantTimeBoolean) {
            throw new ServiceException("排产日期时间为空");
        }
//
//        int targetNumber = 0;
//        boolean targetNumberHas = plantTimeNode.has("targetNumber");
//        if (targetNumberHas){
//            targetNumber = plantTimeNode.get("targetNumber").asInt();
//        }

        String plantTimeStr = plantTimeNode.get("plantTime").asText();
        int targetNumber = getTargetNumber(plantTimeNode);
        LocalDate plantTime = LocalDate.parse(plantTimeStr, formatter);

        HangerLineViewDto hangerLineViewDto = new HangerLineViewDto();
        if (hangerLineViewDtoMap.containsKey(deptId)){
            hangerLineViewDto = hangerLineViewDtoMap.get(deptId);
        }

        List<String> modelIdList = handleData(objectNode, plantTime, plantTimeNode, productBiweeklyPlanIdBoolean, biweeklyPlanId, targetNumber,deptId,deptName,hangerLineViewDto);


        //4、处理双周计划主表信息
//        BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().build();
//        planDateQueryDto.setProductBiweeklyPlanId(biweeklyPlanId);
//        planDateQueryDto.setSortColumn("+plantTime");
//        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
//        if (CollUtil.isEmpty(biweeklyPlanDates) || biweeklyPlanDates.size() == 0){
//            throw new ServiceException("没有双周计划日期");
//        }

        //只查询第一条对应的正序倒序第一条数据即可
        //查询最开始
        BiweeklyPlanDateQueryDto planDateQueryDtoStart = BiweeklyPlanDateQueryDto.builder().build();
        planDateQueryDtoStart.setProductBiweeklyPlanId(biweeklyPlanId);
        planDateQueryDtoStart.setSortColumn("+plantTime");
        BiweeklyPlanDate planDateStart = biweeklyPlanDateBiz.queryByModel(planDateQueryDtoStart);
        LocalDate plantStartTime = planDateStart.getPlantTime();

        //查询结束的数据
        BiweeklyPlanDateQueryDto planDateQueryDtoEnd = BiweeklyPlanDateQueryDto.builder().build();
        planDateQueryDtoEnd.setProductBiweeklyPlanId(biweeklyPlanId);
        planDateQueryDtoEnd.setSortColumn("-plantTime");
        BiweeklyPlanDate planDateEnd = biweeklyPlanDateBiz.queryByModel(planDateQueryDtoEnd);
        LocalDate plantEndTime = planDateEnd.getPlantTime();


        //拿到最后一个日期就是结束日期
        //双周计划总数
        QueryWrapper<BiweeklyPlanDate> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("product_biweekly_plan_id", biweeklyPlanId);
        queryWrapper.select("SUM(date_plant_number) as date_plant_number");
        BiweeklyPlanDate planDateBizOne = biweeklyPlanDateBiz.getOne(queryWrapper);
        Integer totalNumber = planDateBizOne.getDatePlantNumber();

//        int totalNumber = biweeklyPlanDates.stream().mapToInt(BiweeklyPlanDate::getDatePlantNumber).sum();


        //更新一下历史的状态 -->需要拿到一个最新的数据
//        List<BiweeklyPlan> biweeklyPlanList = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().hangerLineId(hangerLineId).build());
//        if (CollUtil.isNotEmpty(biweeklyPlanList)) {
//            biweeklyPlanList.forEach(f -> {
//                f.setLastStatus(Boolean.FALSE);
//            });
//            biweeklyPlanBiz.updateBatchById(biweeklyPlanList);
//        }

        saveBiweeklyPlan(productBiweeklyPlanIdBoolean,biweeklyPlanId,plantEndTime, plantStartTime,hangerLineViewDto,deptId,deptName);

        // 外单自动推送消息自动生成加工方案
        if (CollUtil.isNotEmpty(modelIdList)){
            addPushMessageAndProcessScheme(modelIdList,plantTime);
        }


        return biweeklyPlanId;

    }

    private List<String> handleData(ObjectNode objectNode, LocalDate plantTime, JsonNode plantTimeNode, boolean productBiweeklyPlanIdBoolean, String biweeklyPlanId, int targetNumber, String deptId, String deptName,HangerLineViewDto hangerLineViewDto) {
        DayOfWeek dayOfWeek = plantTime.getDayOfWeek();
        //周几
        int week = dayOfWeek.getValue();

        String productBiweeklyPlanDateId = IdUtil.getSnowflakeNextIdStr();
        BiweeklyPlanDate biweeklyPlanDate = null;


        //班组
//        String deptId = objectNode.has("deptId") ? objectNode.get("deptId").asText("") : "";
//        String deptName = getDeptName(deptId);

        //日期id
        boolean productBiweeklyPlanDateIdBoolean = plantTimeNode.has("productBiweeklyPlanDateId");
        Result result = getResult(productBiweeklyPlanDateIdBoolean, plantTimeNode, productBiweeklyPlanDateId, biweeklyPlanDate, productBiweeklyPlanIdBoolean, plantTime, biweeklyPlanId, targetNumber,deptId);

        checkTargetNum(result.biweeklyPlanDate());


        // 获取所有款式id
        List<String> modelIdList = new ArrayList<>();

        //新结构数据
        //款式列表
        if (plantTimeNode.has("biweeklyPlanModelArticleNoList")) {
            ArrayNode biweeklyPlanModelArticleNoList = plantTimeNode.withArray("biweeklyPlanModelArticleNoList");


            for (JsonNode biweeklyPlanModelArticleNoNode : biweeklyPlanModelArticleNoList) {

                boolean modelCodeHas = biweeklyPlanModelArticleNoNode.has("modelCode");
                boolean modelIdHas = biweeklyPlanModelArticleNoNode.has("modelId");
                boolean biweeklyPlanModelArticleNoItemListHas = biweeklyPlanModelArticleNoNode.has("biweeklyPlanModelArticleNoItemList");
                if (!modelIdHas || !modelCodeHas || !biweeklyPlanModelArticleNoItemListHas) {
                    throw new ServiceException("款式未传入或者没有款式明细数据");
                }

                String modelCode = biweeklyPlanModelArticleNoNode.get("modelCode").asText();
                String modelId = biweeklyPlanModelArticleNoNode.get("modelId").asText();
                modelIdList.add(modelId);
                ArrayNode biweeklyPlanModelArticleNoItemList = biweeklyPlanModelArticleNoNode.withArray("biweeklyPlanModelArticleNoItemList");
                //款式里面对应的明细数据
                for (JsonNode biweeklyPlanModelArticleNoItemNode : biweeklyPlanModelArticleNoItemList) {
                    //有详情id不做新增处理
                    if (biweeklyPlanModelArticleNoItemNode.has("biweeklyPlanItemId")) {
                        continue;
                    }

                    boolean serialNumberHas = biweeklyPlanModelArticleNoItemNode.has("serialNumber");
                    boolean measuresHas = biweeklyPlanModelArticleNoItemNode.has("measures");
                    boolean numberHas = biweeklyPlanModelArticleNoItemNode.has("number");
                    boolean articleNoHas = biweeklyPlanModelArticleNoItemNode.has("articleNo");
                    boolean colourHas = biweeklyPlanModelArticleNoItemNode.has("colour");

                    checkSaveParam(serialNumberHas, measuresHas, numberHas, articleNoHas, colourHas);

                    //没有
                    int serialNumber = biweeklyPlanModelArticleNoItemNode.get("serialNumber").asInt();
                    String measures = biweeklyPlanModelArticleNoItemNode.get("measures").asText();
                    int number = biweeklyPlanModelArticleNoItemNode.get("number").asInt();
                    String articleNo = biweeklyPlanModelArticleNoItemNode.get("articleNo").asText();
                    String colour = biweeklyPlanModelArticleNoItemNode.get("colour").asText();


                    //新增数据
                    BiweeklyPlanItemAddDto planItemAddDto = BiweeklyPlanItemAddDto.builder().build();
                    planItemAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
                    planItemAddDto.setProductBiweeklyPlanDateId(result.productBiweeklyPlanDateId());
                    planItemAddDto.setHangerLineId(hangerLineViewDto.getId());
                    planItemAddDto.setHangerLineCode(hangerLineViewDto.getLineCode());
                    planItemAddDto.setHangerLineName(hangerLineViewDto.getLineName());
                    planItemAddDto.setModelId(modelId);
                    planItemAddDto.setModelCode(modelCode);
                    planItemAddDto.setArticleNo(articleNo);
                    planItemAddDto.setColour(colour);
                    planItemAddDto.setSerialNumber(serialNumber);
                    planItemAddDto.setMeasures(measures);
                    planItemAddDto.setNumber(number);
                    planItemAddDto.setPlantTime(plantTime);
                    planItemAddDto.setWeek(week);
                    planItemAddDto.setDeptId(deptId);
                    planItemAddDto.setDeptName(deptName);
                    planItemAddDto.setCompleteStatus(Boolean.FALSE);

                    boolean instructFormCropSortIdBoolean = biweeklyPlanModelArticleNoItemNode.has("instructFormCropSortId");
                    if (!instructFormCropSortIdBoolean) {
                        throw new ServiceException("顺序号主键为空");
                    }
                    String instructFormCropSortId = biweeklyPlanModelArticleNoItemNode.get("instructFormCropSortId").asText();
                    InstructFormCropSort instructFormCropSort = instructFormCropSortBiz.queryById(instructFormCropSortId);
                    checkInstructFormSort(instructFormCropSort);
                    planItemAddDto.setInstructFormCropSortId(instructFormCropSortId);

                    boolean productInstructFormIdBoolean = biweeklyPlanModelArticleNoItemNode.has("productInstructFormId");
                    if (!productInstructFormIdBoolean) {
                        throw new ServiceException("工作指令单主键为空");
                    }
                    String productInstructFormId = biweeklyPlanModelArticleNoItemNode.get("productInstructFormId").asText();
                    planItemAddDto.setProductInstructFormId(productInstructFormId);

                    InstructFormCropSort formCropSort = instructFormCropSortBiz.queryById(instructFormCropSortId);
                    if (formCropSort.getPlanStatus().equals(BiweeklyPlanStatus.ALREADY_PRODUCE.getCode())) {
                        throw new ServiceException("已做顺序号不可添加计划");
                    }

                    //校验顺序号是否已经保存过
                    BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto
                            .builder()
                            .eqProductBiweeklyPlanId(biweeklyPlanId)
                            .instructFormCropSortId(instructFormCropSortId)
                            .build();
                    BiweeklyPlanItem biweeklyPlanItem = biweeklyPlanItemBiz.queryByModel(itemQueryDto);
                    if (ObjectUtil.isNotEmpty(biweeklyPlanItem)) {
                        throw new ServiceException("顺序号已被保存过,保存时间:" + biweeklyPlanItem.getPlantTime());
                    }

                    //新增数据
                    Boolean addBiweeklyPlanItem = biweeklyPlanItemBiz.add(planItemAddDto);
                    udpateInstructForm(addBiweeklyPlanItem, formCropSort, instructFormCropSortId);


                    //更新日期时间
                    Integer datePlantNumber = result.biweeklyPlanDate().getDatePlantNumber() + planItemAddDto.getNumber();
                    result.biweeklyPlanDate().setDatePlantNumber(datePlantNumber);
//                    biweeklyPlanDate.setTargetNumber(targetNumber);
                    biweeklyPlanDateBiz.updateById(result.biweeklyPlanDate());
                }
            }
        }
        return modelIdList;
    }

    private void addPushMessageAndProcessScheme(List<String> modelIds,LocalDate plantTime) {
        // 只要外单
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIds.stream().distinct().toList()).likeBusinessPieceName("海外").build());
        if (CollUtil.isEmpty(modelList)){
            return;
        }
        List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();

        // 查询是否存在裁片
        List<String> modelPartModelIdList = new ArrayList<>();
        Map<String, List<ModelPart>> modelPartModelMap = new HashMap<>();
        List<ModelPart> modelPartList = modelPartBiz.queryList(new ModelPartQueryDto().setModelIdList(modelIdList));
        if (CollUtil.isNotEmpty(modelPartList)){
            modelPartModelIdList = modelPartList.stream().map(ModelPart::getModelId).distinct().toList();
            modelPartModelMap = modelPartList.stream().collect(Collectors.groupingBy(ModelPart::getModelId));
        }

        // 筛选出可以生成加工方案的款
        modelIdList = getAvailableModelIdList(modelIdList, modelPartModelIdList);

        if (CollUtil.isEmpty(modelIdList)) {
            return;
        }

        List<String> modelCodeList = new ArrayList<>();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).likeBusinessPieceName("海外").build());
        if (CollUtil.isNotEmpty(models)){
            modelCodeList = models.stream().map(Model::getModelCode).distinct().toList();
        }
        String content = JSON.toJSONString(modelCodeList) + "款双周计划已生成，加工方案已经生成，请及时查看。";
        try {
            encapsulateRequestData(models, modelIdList, modelPartModelMap,plantTime);
        }catch (Exception e){
            content = JSON.toJSONString(modelCodeList) + "款已排双周计划，自动生成加工方案异常，请及时前往手动生成加工方案。";
        }

        // 海外业务自动推送消息
        JSON.toJSONString(modelCodeList);
        messagePushServce.pushMessage(content, List.of(RoleEnum.CIZY.getName(), RoleEnum.CIJLRY.getName()), "外单加工方案预警", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
    }

    /**
     * 封装请求数据
     *
     * @param models            模型
     * @param modelIdList       型号id列表
     * @param modelPartModelMap 模型零件模型图
     * @author lifuhao
     * @date 2024/11/25 16:42:02
     */
    private void encapsulateRequestData(List<Model> models, List<String> modelIdList, Map<String, List<ModelPart>> modelPartModelMap, LocalDate plantTime) {
        // 获取对应款的大货订单
        Map<String, List<Model>> bigModelGroupMap = getBigModelGroupMap(models);

        // 获取裁片流向任务分配
        Object workshopCourseAllocationObject = service.allocationTemplate();

        // 获取双周计划上线的第一天
        Map<String, List<BiweeklyPlanItem>> biweeklyPlanItemMap = new HashMap<>();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().modelCodeList(modelIdList).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItems)) {
            biweeklyPlanItemMap = biweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getModelId));
        }

        // 获取订单数据
        Map<String, List<OrderDetails>> orderDetailMap = new HashMap<>();
        List<OrderDetails> orderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(orderDetailsList)) {
            orderDetailMap = orderDetailsList.stream().collect(Collectors.groupingBy(OrderDetails::getStyleId));
        }

        // 获取外单对应大货订单的加工方案分配表
        Map<String, List<ModelWorkshopAllocation>> modelWorkshopAllocationMap = new HashMap<>();
        List<String> bigModelIdList = new ArrayList<>();
        bigModelGroupMap.forEach((key, value) -> {
            bigModelIdList.addAll(value.stream().map(Model::getId).distinct().toList());
        });
        List<ModelWorkshopAllocation> modelWorkshopAllocations = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().modelIdList(bigModelIdList).build());
        if (CollUtil.isNotEmpty(modelWorkshopAllocations)) {
            modelWorkshopAllocationMap = modelWorkshopAllocations.stream().collect(Collectors.groupingBy(ModelWorkshopAllocation::getModelId));
        }

        for (Model model : models) {
            String key = model.getStyleClassifyName() + model.getBrandName() + model.getQuarterDictionaryDetailCode() + model.getStageDictionaryDetailCode() +
                    model.getSexDictionaryDetailCode() + model.getUdClothingDictionaryDetailCode() + model.getKnitWovenDictionaryDetailCode() + model.getSeriesName() + model.getTopicName();

            // 如果是套装
            if (model.getSuitFlag()) {
                // 先判断当前款是否维护了套装对应的 部位信息 将维护的套装标识筛选出来
                List<String> suitList = new ArrayList<>();
                if (modelPartModelMap.containsKey(model.getId())) {
                    List<ModelPart> modelParts = modelPartModelMap.get(model.getId());
                    suitList = modelParts.stream().map(ModelPart::getSuit).distinct().toList();
                }
                // 遍历维护的套装标识
                for (String suit : suitList) {
                    getWorkAllocation(plantTime, model, suit, orderDetailMap, biweeklyPlanItemMap, bigModelGroupMap, key, workshopCourseAllocationObject, modelWorkshopAllocationMap);
                }
            } else {
                getWorkAllocation(plantTime, model, null, orderDetailMap, biweeklyPlanItemMap, bigModelGroupMap, key, workshopCourseAllocationObject, modelWorkshopAllocationMap);
            }
        }
    }

    private void getWorkAllocation(LocalDate plantTime, Model model, String suit, Map<String, List<OrderDetails>> orderDetailMap, Map<String, List<BiweeklyPlanItem>> biweeklyPlanItemMap, Map<String, List<Model>> bigModelGroupMap, String key, Object workshopCourseAllocationObject, Map<String, List<ModelWorkshopAllocation>> modelWorkshopAllocationMap) {
        // 加工方案基础请求信息封装
        ModelWorkSchemeAddDto schemeAddDto = getModelWorkSchemeAddDto(model, suit, orderDetailMap, biweeklyPlanItemMap, plantTime);
        // 加工方案责任人分配
        getPeopleWorkAllocation(bigModelGroupMap, key, workshopCourseAllocationObject, modelWorkshopAllocationMap, schemeAddDto);

        modelWorkSchemeService.saveWorkSchemeAllocation(schemeAddDto);
    }

    private static void getPeopleWorkAllocation(Map<String, List<Model>> bigModelGroupMap, String key, Object workshopCourseAllocationObject, Map<String, List<ModelWorkshopAllocation>> modelWorkshopAllocationMap, ModelWorkSchemeAddDto schemeAddDto) {
        // 外单对应的大货订单如有生成加工方案 则需借用责任人信息
        if (bigModelGroupMap.containsKey(key)) {
            List<Model> bigModels = bigModelGroupMap.get(key);
            String jsonString = JsonUtils.toJsonString(workshopCourseAllocationObject);
            List<JSONObject> jsonObjects = JsonUtils.parseArray(jsonString, JSONObject.class);

            if (modelWorkshopAllocationMap.containsKey(bigModels.get(0).getId())) {

                // 加工方案任务键值对
                Map<String, List<ModelWorkshopAllocation>> modelWorkShopAllocationMap = new HashMap<>();
                List<ModelWorkshopAllocation> modelWorkshopAllocationList = modelWorkshopAllocationMap.get(bigModels.get(0).getId());
                if (CollUtil.isNotEmpty(modelWorkshopAllocationList)) {
                    modelWorkShopAllocationMap = modelWorkshopAllocationList.stream().collect(Collectors.groupingBy(ModelWorkshopAllocation::getDataWorkshopId));
                }

                for (JSONObject jsonObject : jsonObjects) {
                    String dataWorkshopId = jsonObject.get("dataWorkshopId").toString();
                    if (modelWorkShopAllocationMap.containsKey(dataWorkshopId)) {
                        List<ModelWorkshopAllocation> modelWorkshopAllocations = modelWorkShopAllocationMap.get(dataWorkshopId);
                        String accountUserId = modelWorkshopAllocations.get(0).getAccountUserId();
                        jsonObject.put("accountUserId", accountUserId);
                    }
                }
            }
            HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
            if (CollUtil.isNotEmpty(jsonObjects)) {
                objectObjectHashMap.put("taskAllocation", jsonObjects);
            } else {
                objectObjectHashMap.put("taskAllocation", workshopCourseAllocationObject);
            }
            schemeAddDto.setWorkshopCourseAllocationObject(JsonUtils.toJsonString(objectObjectHashMap));
        } else {
            // 无责任人
            HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
            objectObjectHashMap.put("taskAllocation", workshopCourseAllocationObject);
            schemeAddDto.setWorkshopCourseAllocationObject(JsonUtils.toJsonString(objectObjectHashMap));
        }
    }

    private List<String> getAvailableModelIdList(List<String> modelIdList, List<String> modelPartModelIdList) {
        // 先查询是否已经生成过加工方案
        List<ModelWorkScheme> modelWorkSchemeList = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder()
                .modelIdList(modelIdList.stream().toList()).build());
        // 已经生成的就不再推送信息 不再生成加工方案
        List<String> workSchemeModelIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelWorkSchemeList)) {
             workSchemeModelIdList = modelWorkSchemeList.stream().map(ModelWorkScheme::getModelId).distinct().toList();
        }
        // 过滤出未生成加工方案 和 款式已维护裁片的
        List<String> finalWorkSchemeModelIdList = workSchemeModelIdList;
        List<String> finalModelPartModelIdList = modelPartModelIdList;
        modelIdList = modelIdList.stream().filter(f -> !finalWorkSchemeModelIdList.contains(f) && finalModelPartModelIdList.contains(f)).toList();
        return modelIdList;
    }

    private static ModelWorkSchemeAddDto getModelWorkSchemeAddDto(Model model, String suit, Map<String, List<OrderDetails>> orderDetailMap, Map<String, List<BiweeklyPlanItem>> biweeklyPlanItemMap,LocalDate plantTime) {
        // 自动生成加工方案
        ModelWorkSchemeAddDto schemeAddDto = new ModelWorkSchemeAddDto();
        schemeAddDto.setTenantId(TenantEnum.CHANGTING.getCode());

        // 订单数量
        if(orderDetailMap.containsKey(model.getId())){
            List<OrderDetails> orderDetails = orderDetailMap.get(model.getId());
            Long orderNum = orderDetails.stream().map(OrderDetails::getNumber).reduce(Long::sum).orElse(0L);
            schemeAddDto.setOrderNum(Math.toIntExact(orderNum));
        }else {
            schemeAddDto.setOrderNum(0);
        }

        // 上线时间
        if (biweeklyPlanItemMap.containsKey(model.getId())){
            List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItemMap.get(model.getId());
            biweeklyPlanItemList.sort(Comparator.comparing(BiweeklyPlanItem::getPlantTime).reversed());
            LocalDate plantTime1 = biweeklyPlanItemList.get(0).getPlantTime();
            schemeAddDto.setReleaseTime(plantTime1);
        }else {
            schemeAddDto.setReleaseTime(plantTime);
        }

        // 款式id
        schemeAddDto.setStyleId(model.getId());
        // 套装标识单个
        schemeAddDto.setSuit(suit);
        return schemeAddDto;
    }

    private Map<String, List<Model>> getBigModelGroupMap(List<Model> models) {
        // 获取款哈后四位的code
        List<String> codeList = new ArrayList<>();
        for (Model model : models) {
            String code = model.getModelCode().substring(model.getModelCode().length() - 4);
            codeList.add(code);
        }
        // 查询当前款式对应的大货
        Map<String, List<Model>> bigModelGroupMap = new HashMap<>();
        List<Model> bigModels = modelBiz.queryList(ModelQueryDto.builder().likeLeftModelCodeList(codeList).businessPieceName("成人业务").build());
        if (CollUtil.isNotEmpty(bigModels)){
            // 按照品名,品牌,季度,阶段,性别,上下装,针梭织,系列,主题进行分组
             bigModelGroupMap = bigModels.stream().collect(Collectors.groupingBy(s -> s.getStyleClassifyName() + s.getBrandName() + s.getQuarterDictionaryDetailCode() + s.getStageDictionaryDetailCode() +
                    s.getSexDictionaryDetailCode() + s.getUdClothingDictionaryDetailCode() + s.getKnitWovenDictionaryDetailCode() + s.getSeriesName() + s.getTopicName()));
        }
        return bigModelGroupMap;
    }

    private static void checkInstructFormSort(InstructFormCropSort instructFormCropSort) {
        if (instructFormCropSort == null) {
            throw new ServiceException("顺序号数据不存在");
        }
        if (instructFormCropSort.getPlanStatus().equals(BiweeklyPlanStatus.ALREADY_SCHEDULING.getCode())) {
            throw new ServiceException("已排不能排产");
        }
    }

    /**
     * 得到结果
     *
     * @param productBiweeklyPlanDateIdBoolean 产品双周计划日期id布尔值
     * @param plantTimeNode                    工厂时间节点
     * @param productBiweeklyPlanDateId        产品双周计划日期id
     * @param biweeklyPlanDate                 双周计划日期
     * @param productBiweeklyPlanIdBoolean     产品双周计划id布尔值
     * @param plantTime                        植物时间
     * @param biweeklyPlanId                   双周计划id
     * @param targetNumber                     目标编号
     * @return {@link Result }
     */
    private Result getResult(boolean productBiweeklyPlanDateIdBoolean, JsonNode plantTimeNode,
                             String productBiweeklyPlanDateId, BiweeklyPlanDate biweeklyPlanDate, boolean productBiweeklyPlanIdBoolean,
                             LocalDate plantTime, String biweeklyPlanId, int targetNumber,String deptId) {
        if (productBiweeklyPlanDateIdBoolean && !"null".equals(plantTimeNode.get("productBiweeklyPlanDateId").asText())) {
            productBiweeklyPlanDateId = plantTimeNode.get("productBiweeklyPlanDateId").asText();
            biweeklyPlanDate = biweeklyPlanDateBiz.queryById(productBiweeklyPlanDateId);
        } else {
//            biweeklyPlanDate = biweeklyPlanDateBiz.queryByModel(BiweeklyPlanDateQueryDto.builder().eqProductBiweeklyPlanId(biweeklyPlanId).plantTime(plantTime).build());
            //重新查询是因为,前端有个不刷新，然后就没id,需要双周+日期
//            if (productBiweeklyPlanIdBoolean) {
//                biweeklyPlanDate = biweeklyPlanDateBiz.queryByModel(BiweeklyPlanDateQueryDto.builder().plantTime(plantTime).productBiweeklyPlanId(biweeklyPlanId).build());
//                if (ObjectUtil.isNotEmpty(biweeklyPlanDate)) {
//                    productBiweeklyPlanDateId = biweeklyPlanDate.getId();
//                }
//            }

            if (ObjectUtil.isEmpty(biweeklyPlanDate)) {
                //编辑进来没有对应的日期，可直接作为新增处理
                //新增日期
                BiweeklyPlanDate planDateAddDto = BiweeklyPlanDate.builder().build();
                planDateAddDto.setId(productBiweeklyPlanDateId);
                DayOfWeek addDayOfWeek = plantTime.getDayOfWeek();
                planDateAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
                planDateAddDto.setPlantTime(plantTime);
                planDateAddDto.setWeek(addDayOfWeek.getValue());
                //默认0
                planDateAddDto.setDatePlantNumber(0);
                planDateAddDto.setTargetNumber(targetNumber);
                planDateAddDto.setDeptId(deptId);
                biweeklyPlanDateBiz.save(planDateAddDto);
                biweeklyPlanDate = planDateAddDto;

                productBiweeklyPlanDateId = biweeklyPlanDate.getId();
            }
        }
        return new Result(productBiweeklyPlanDateId, biweeklyPlanDate);
    }

    private record Result(String productBiweeklyPlanDateId, BiweeklyPlanDate biweeklyPlanDate) {
    }

    private String getDeptName(String deptId) {
        String deptName = "";
        if (StrUtil.isNotBlank(deptId)) {
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(deptId).build());
            if (ObjectUtil.isNotEmpty(accountDept)) {
                deptName = accountDept.getName();
            }
        }
        return deptName;
    }

    private void udpateInstructForm(Boolean addBiweeklyPlanItem, InstructFormCropSort formCropSort, String instructFormCropSortId) {
        if (addBiweeklyPlanItem) {
            formCropSort.setId(instructFormCropSortId);
            formCropSort.setPlanStatus(BiweeklyPlanStatus.ALREADY_SCHEDULING.getCode());
            instructFormCropSortBiz.updateById(formCropSort);
        }
    }

    private static void checkSaveParam(boolean serialNumberHas, boolean measuresHas, boolean numberHas, boolean articleNoHas, boolean colourHas) {
        if (!serialNumberHas || !measuresHas || !numberHas || !articleNoHas || !colourHas) {
            throw new ServiceException("顺序号、尺码、件数、颜色未传入");
        }
    }

    private static int getTargetNumber(JsonNode plantTimeNode) {
        int targetNumber = 0;
        if (plantTimeNode.has("targetNumber")) {
            targetNumber = plantTimeNode.get("targetNumber").asInt();
        }
        return targetNumber;
    }

    private void saveBiweeklyPlan(boolean productBiweeklyPlanIdBoolean, String biweeklyPlanId, LocalDate plantEndTime, LocalDate plantStartTime,HangerLineViewDto hangerLineViewDto,String deptId,String deptName) {
        Boolean saveFlag = true;
        if (!productBiweeklyPlanIdBoolean) {

            //校验是否已存计划数据
            List<BiweeklyPlan> biweeklyPlanList = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().deptId(deptId).build());
            if (CollUtil.isNotEmpty(biweeklyPlanList)) {
                throw new ServiceException("已有计划数据，需刷新");
            }

            //新建双周计划数据
            BiweeklyPlanAddDto planAddDto = BiweeklyPlanAddDto.builder().build();
            planAddDto.setId(biweeklyPlanId);
            planAddDto.setHangerLineId(hangerLineViewDto.getId());
            planAddDto.setHangerLineCode(hangerLineViewDto.getLineCode());
            planAddDto.setHangerLineName(hangerLineViewDto.getLineName());
            planAddDto.setDeptId(deptId);
            planAddDto.setDeptName("");
            planAddDto.setPlantType(1);
            planAddDto.setPlantRefreshTime(LocalDate.now());
            planAddDto.setLastStatus(Boolean.TRUE);
            //字段废弃,数据库一直默认0
            planAddDto.setPlantNumber(0);
            planAddDto.setPlantEndTime(plantEndTime);
            planAddDto.setPlantStartTime(plantStartTime);
            //保存数据
            saveFlag = biweeklyPlanBiz.add(planAddDto);


        } else {
            //修改双周计划
            BiweeklyPlanModifyDto planModifyDto = BiweeklyPlanModifyDto.builder().build();
            planModifyDto.setId(biweeklyPlanId);
            planModifyDto.setHangerLineId(hangerLineViewDto.getId());
            planModifyDto.setHangerLineCode(hangerLineViewDto.getLineCode());
            planModifyDto.setHangerLineName(hangerLineViewDto.getLineName());
            planModifyDto.setDeptId(deptId);
            planModifyDto.setDeptName(deptName);
            planModifyDto.setPlantType(1);
            planModifyDto.setPlantRefreshTime(LocalDate.now());
            planModifyDto.setLastStatus(Boolean.TRUE);
            //字段废弃,数据库一直默认0
            planModifyDto.setPlantNumber(0);
            planModifyDto.setPlantEndTime(plantEndTime);
            planModifyDto.setPlantStartTime(plantStartTime);
            saveFlag = biweeklyPlanBiz.update(planModifyDto);
        }
    }

    private static void checkTargetNum(BiweeklyPlanDate biweeklyPlanDate) {
        if (Optional.ofNullable(biweeklyPlanDate).isEmpty() || biweeklyPlanDate.getTargetNumber() == null
                || biweeklyPlanDate.getTargetNumber() <= 0) {
            throw new ServiceException("目标产量必须大于0才可以操作双周计划");
        }
    }

    private void savePlanData(ObjectNode objectNode, boolean productBiweeklyPlanIdBoolean, DateTimeFormatter formatter, String biweeklyPlanId) {
        if (!productBiweeklyPlanIdBoolean) {
            ArrayNode deptCalendarList = objectNode.withArray("deptCalendarList");
            if (deptCalendarList.size() == 0) {
                throw new ServiceException("日期区间不能为空");
            }
            List<BiweeklyPlanDateAddDto> planDateAddDtos = new ArrayList<>();
            for (JsonNode deptCalendar : deptCalendarList) {
                LocalDate plantTime = LocalDate.parse(deptCalendar.asText(), formatter);
                DayOfWeek dayOfWeek = plantTime.getDayOfWeek();
                BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

                planDateAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
                planDateAddDto.setPlantTime(plantTime);
                planDateAddDto.setWeek(dayOfWeek.getValue());
                //默认0
                planDateAddDto.setDatePlantNumber(0);
                planDateAddDtos.add(planDateAddDto);
            }
            biweeklyPlanDateBiz.batchAdd(planDateAddDtos);
        }
    }

    private String initHangerLineName(String hangerLineId) {
        String hangerLineName = "";
        if (StrUtil.isNotBlank(hangerLineId)) {

            List<HangerLineViewDto> lineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().id(hangerLineId).build());
            if (CollUtil.isNotEmpty(lineViewDtos)) {
                hangerLineName = lineViewDtos.get(0).getLineName();
            }
        }
        return hangerLineName;
    }

    private static void checkParam(boolean hangerLineIdBoolean, boolean hangerLineCodeBoolean, boolean deptCalendarListBoolean, boolean plantTimeNodeBoolean) {
        if (!hangerLineIdBoolean || !hangerLineCodeBoolean || !deptCalendarListBoolean || !plantTimeNodeBoolean) {
            throw new ServiceException("传入部门数据、时间区间数据、保存时间对象为空");
        }
    }


    /**
     * 按条件差询双周几乎列表
     *
     * @param queryDto
     */
    @Override
    public ArrayNode queryBiweeklyPlanList(BiweeklyPlanQueryDto queryDto) {
        HangerLineQueryDto lineQueryDto = HangerLineQueryDto.builder().build();
        lineQueryDto.setLineStatus(Boolean.TRUE);
        lineQueryDto.setDisplayFlag(Boolean.TRUE);
        lineQueryDto.setSortColumn("+lineCode");


        //组别查询条件
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient
                .queryList(HangerLineQueryDto.builder().idList(queryDto.getHangerLineIdList()).departmentCodeList(queryDto.getDepartmentCodeList()).build());

        if (CollUtil.isEmpty(hangerLineViewDtos)) {
            //没有产线数据
            throw new ServiceException("没有产线班组数据");
        }
        //默认展示最新的数据
        List<String> lineIdList = hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList();

        //如果款号和顺序号 那就找计划明细表数据
        lineIdList = getLineIdList(queryDto, lineIdList);
        if (lineIdList == null) {
            return null;
        }

        BiweeklyPlanQueryDto planQueryDto = BiweeklyPlanQueryDto.builder().build();
        planQueryDto.setHangerLineIdList(lineIdList);
        //查询最新状态
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(planQueryDto);

        Map<String, Set<String>> lineIdGroupDeptIdSet = new HashMap<>();
        Map<String, BiweeklyPlan> lineIdAndBiweeklyPlanMap = new HashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
        //查询双周计划明细
        if (CollUtil.isNotEmpty(biweeklyPlans)) {
            lineIdAndBiweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getHangerLineId, Function.identity(), (k1, k2) -> k2));
            List<String> biweeklyPlanIdList = biweeklyPlans.stream().map(BiweeklyPlan::getId).toList();


            //双周计划日期查询
            BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            //先按照时间、顺序号排序
            planDateQueryDto.setSortColumn("+plantTime");
            initPlantTimeListParam(queryDto, planDateQueryDto);
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
            if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
                biweeklyPlanIdGroupDate = biweeklyPlanDates.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
            }


            //双周计划明细查询
            BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            initItemQueryDto(queryDto, itemQueryDto, biweeklyPlanDates);
            //先按照时间、顺序号排序
            itemQueryDto.setSortColumn("+plantTime,+serialNumber");

            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
            biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItem(biweeklyPlanItems, biweeklyPlanDateIdGroupItem);

            getDeptSet(lineIdGroupDeptIdSet, biweeklyPlanItems);

//            BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
//            //先按照时间、顺序号排序
//            planDateQueryDto.setSortColumn("+plantTime");
//            if (CollUtil.isNotEmpty(queryDto.getPlantEndTimeList())) {
//                if (queryDto.getPlantEndTimeList().size() != 2) {
//                    throw new ServiceException("查询时间异常,需要有个时间区间");
//                }
//                planDateQueryDto.setStartPlantTime(queryDto.getPlantEndTimeList().get(0));
//                planDateQueryDto.setEndPlantTime(queryDto.getPlantEndTimeList().get(1));
//            }else {
//                //默认当前和最近14天
//                planDateQueryDto.setStartPlantTime(LocalDate.now());
//                planDateQueryDto.setEndPlantTime(LocalDate.now().plusDays(14));
//            }
//            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
//            if (CollUtil.isNotEmpty(biweeklyPlanDates)){
//                biweeklyPlanIdGroupDate = biweeklyPlanDates.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
//            }

        }


        ArrayNode lineNodeList = JsonUtils.createArrayJson();
        //处理产线数据
        for (HangerLineViewDto hangerLineViewDto : hangerLineViewDtos.stream().sorted(Comparator.comparing(HangerLineViewDto::getSortNum)).toList()) {
            //查询对应的没有，不做返回
            if (!lineIdList.contains(hangerLineViewDto.getId())) {
                continue;
            }
            //产线对应的数据
            ObjectNode lineNode = JsonUtils.createJson();
            lineNode.put("hangerLineCode", hangerLineViewDto.getLineCode());
            lineNode.put("hangerLineId", hangerLineViewDto.getId());
            lineNode.put("hangerLineName", hangerLineViewDto.getLineName());


            String hangerLineId = hangerLineViewDto.getId();
            //获取产线下双周计划
            BiweeklyPlan biweeklyPlan = lineIdAndBiweeklyPlanMap.get(hangerLineId);

            if (ObjectUtil.isEmpty(biweeklyPlan)) {
                lineNodeList.add(lineNode);
                //只有产线为分配数据
                continue;
            }

            lineNode.put("updateName", biweeklyPlan.getUpdateName());
            lineNode.put("lastStatus", biweeklyPlan.getLastStatus());

            //按照产线列表处理下面每日信息
            handleBiweeklyPlanList(Boolean.TRUE, Boolean.TRUE, biweeklyPlanDateIdGroupItem, biweeklyPlanIdGroupDate, biweeklyPlan, lineNode);

            lineNodeList.add(lineNode);
        }

        //返回数据
        return lineNodeList;
    }


    @Override
    public ArrayNode queryBiweeklyPlanDeptList(BiweeklyPlanQueryDto queryDto) {
        // 科室
        if (CollUtil.isNotEmpty(queryDto.getDepartmentCodeList())){
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().departmentCodeList(queryDto.getDepartmentCodeList()).build());
            if (CollUtil.isNotEmpty(hangerLineViewDtos)){
                List<String> deptIdList = new ArrayList<>();
                for (HangerLineViewDto hangerLineViewDto : hangerLineViewDtos) {
                    if (hangerLineViewDto.getDeptId().contains(",")){
                        String[] deptAll = hangerLineViewDto.getDeptId().split(",");
                        for (int i = 0; i < deptAll.length; i++) {
                            deptIdList.add(deptAll[i]);
                        }
                    }else {
                        deptIdList.add(hangerLineViewDto.getDeptId());
                    }
                    queryDto.setDeptIdList(deptIdList);
                }
            }
        }

        List<AccountDeptViewDto> accountDeptViewDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(queryDto.getDeptIdList())){
            accountDeptViewDtoList = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
            if (CollUtil.isEmpty(accountDeptViewDtoList)){
                throw new ServiceException("没有部门数据");
            }
            accountDeptViewDtoList = accountDeptViewDtoList.stream().filter(m -> queryDto.getDeptIdList().contains(m.getId())).toList();
        }else {
            accountDeptViewDtoList = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        }


        //查询最新状态
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().deptIdList(queryDto.getDeptIdList()).build());

        Map<String, BiweeklyPlan> deptIdAndBiweeklyPlanMap = new HashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();

        //查询双周计划明细
        if (CollUtil.isNotEmpty(biweeklyPlans)) {
            deptIdAndBiweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));
            List<String> biweeklyPlanIdList = biweeklyPlans.stream().map(BiweeklyPlan::getId).toList();

            //双周计划日期查询
            BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            //先按照时间、顺序号排序
            planDateQueryDto.setSortColumn("+plantTime");
            initPlantTimeListParam(queryDto, planDateQueryDto);
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
            if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
                biweeklyPlanIdGroupDate = biweeklyPlanDates.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
            }

            //双周计划明细查询
            BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            initItemQueryDto(queryDto, itemQueryDto, biweeklyPlanDates);
            //先按照时间、顺序号排序
            itemQueryDto.setSortColumn("+plantTime,+serialNumber");

            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
            biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItem(biweeklyPlanItems, biweeklyPlanDateIdGroupItem);

        }

        ArrayNode lineNodeList = JsonUtils.createArrayJson();
        //处理部门数据
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtoList.stream().sorted(Comparator.comparing(AccountDeptViewDto::getSortNum)).toList()) {
            //部门对应的数据
            ObjectNode lineNode = JsonUtils.createJson();
            lineNode.put("deptCode", accountDeptViewDto.getDeptCode());
            lineNode.put("deptId", accountDeptViewDto.getId());
            lineNode.put("deptName", accountDeptViewDto.getName());

            //获取部门班组下双周计划
            BiweeklyPlan biweeklyPlan = deptIdAndBiweeklyPlanMap.get(accountDeptViewDto.getId());

            if (ObjectUtil.isEmpty(biweeklyPlan)) {
                lineNodeList.add(lineNode);
                continue;
            }

            lineNode.put("updateName", biweeklyPlan.getUpdateName());
            lineNode.put("lastStatus", biweeklyPlan.getLastStatus());

            //按照部门列表处理下面每日信息
            handleBiweeklyPlanList(Boolean.TRUE, Boolean.TRUE, biweeklyPlanDateIdGroupItem, biweeklyPlanIdGroupDate, biweeklyPlan, lineNode);

            lineNodeList.add(lineNode);
        }

        //返回数据
        return lineNodeList;
    }

    @Override
    public String restore() {
        // 修复 双周计划排产明细和排产日期和排产计划主表id 对不上的问题
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(BiweeklyPlanDateQueryDto.builder().build());

        Map<String, BiweeklyPlan> biweeklyPlanMap = new HashMap<>();
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().build());
        if (CollUtil.isNotEmpty(biweeklyPlans)){
            biweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));
        }

        // 过滤出 dept相同的 且 双周计划排产id不相同的
        List<String> biweeklyPlanDateIdList = new ArrayList<>();
        List<BiweeklyPlanDate> updateBiweeklyPlanDateList = new ArrayList<>();
        if (CollUtil.isNotEmpty(biweeklyPlanDates)){
            for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {
                if (biweeklyPlanMap.containsKey(biweeklyPlanDate.getDeptId())){
                    BiweeklyPlan biweeklyPlan = biweeklyPlanMap.get(biweeklyPlanDate.getDeptId());
                    if (!biweeklyPlan.getId().equals(biweeklyPlanDate.getProductBiweeklyPlanId())) {
                        biweeklyPlanDateIdList.add(biweeklyPlanDate.getId());
                        biweeklyPlanDate.setProductBiweeklyPlanId(biweeklyPlan.getId());
                        updateBiweeklyPlanDateList.add(biweeklyPlanDate);
                    }
                }
            }
            if(CollUtil.isNotEmpty(updateBiweeklyPlanDateList)){
                biweeklyPlanDateBiz.updateBatchById(updateBiweeklyPlanDateList);
            }
        }


        List<String> biweeklyPlanItemIdList = new ArrayList<>();
        List<BiweeklyPlanItem> updateBiweeklyPlanItemList = new ArrayList<>();
        if (CollUtil.isNotEmpty(biweeklyPlanDateIdList)){
            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanDateIdList(biweeklyPlanDateIdList).build());
            if (CollUtil.isNotEmpty(biweeklyPlanItems)){
                for (BiweeklyPlanItem biweeklyPlanItem : biweeklyPlanItems) {
                    if (biweeklyPlanMap.containsKey(biweeklyPlanItem.getDeptId())){
                        BiweeklyPlan biweeklyPlan = biweeklyPlanMap.get(biweeklyPlanItem.getDeptId());
                        if (!biweeklyPlan.getId().equals(biweeklyPlanItem.getProductBiweeklyPlanId())) {
                            biweeklyPlanItemIdList.add(biweeklyPlanItem.getId());
                            biweeklyPlanItem.setProductBiweeklyPlanId(biweeklyPlan.getId());
                            updateBiweeklyPlanItemList.add(biweeklyPlanItem);
                        }
                    }
                }

                if(CollUtil.isNotEmpty(updateBiweeklyPlanItemList)){
                    biweeklyPlanItemBiz.updateBatchById(updateBiweeklyPlanItemList);
                }

            }

        }



        return "修复成功";
    }

    @Override
    public ObjectNode getRestoreData() {

        // 修复 双周计划排产明细和排产日期和排产计划主表id 对不上的问题
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(BiweeklyPlanDateQueryDto.builder().build());

        Map<String, BiweeklyPlan> biweeklyPlanMap = new HashMap<>();
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().build());
        if (CollUtil.isNotEmpty(biweeklyPlans)){
            biweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));
        }

        // 过滤出 dept相同的 且 双周计划排产id不相同的
        List<String> biweeklyPlanDateIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(biweeklyPlanDates)){
            for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {
                if (biweeklyPlanMap.containsKey(biweeklyPlanDate.getDeptId())){
                    BiweeklyPlan biweeklyPlan = biweeklyPlanMap.get(biweeklyPlanDate.getDeptId());
                    if (!biweeklyPlan.getId().equals(biweeklyPlanDate.getProductBiweeklyPlanId())) {
                        biweeklyPlanDateIdList.add(biweeklyPlanDate.getId());
                    }
                }
            }
        }


        List<String> biweeklyPlanItemIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(biweeklyPlanDateIdList)){
            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanDateIdList(biweeklyPlanDateIdList).build());
            if (CollUtil.isNotEmpty(biweeklyPlanItems)){
                for (BiweeklyPlanItem biweeklyPlanItem : biweeklyPlanItems) {
                    if (biweeklyPlanMap.containsKey(biweeklyPlanItem.getDeptId())){
                        BiweeklyPlan biweeklyPlan = biweeklyPlanMap.get(biweeklyPlanItem.getDeptId());
                        if (!biweeklyPlan.getId().equals(biweeklyPlanItem.getProductBiweeklyPlanId())) {
                            biweeklyPlanItemIdList.add(biweeklyPlanItem.getId());
                        }
                    }
                }
            }

        }

        ObjectNode result = JsonUtils.createJson();
        result.putPOJO("biweeklyPlanDateIdList", biweeklyPlanDateIdList);
        result.putPOJO("biweeklyPlanItemIdList", biweeklyPlanItemIdList);
        return result;
    }

    /**
     * 主页预览快照
     *
     * @param queryDto 查询dto
     * @return {@link ObjectNode }
     * @author lifuhao
     * @date 2025/03/16 15:26:24
     */
    @Override
    public ObjectNode homepagePreviewSnapShot(BiweeklyPlanQueryDto queryDto) {
        // 获取符合条件所有部门数据 （方法中写死)
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        if (CollUtil.isEmpty(accountDeptViewDtos)){
            throw new ServiceException("获取部门信息失败");
        }
        // 获取吊挂产线信息
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtos();

        BiweeklyPlanItemSnapshotQueryDto itemQueryDto = BiweeklyPlanItemSnapshotQueryDto.builder().build();
        itemQueryDto.setSortColumn("+plantTime,+serialNumber");
        List<BiweeklyPlanItemSnapshot> biweeklyPlanItemSnapshots = biweeklyPlanItemSnapshotBiz.queryList(itemQueryDto);

        BiweeklyPlanDateSnapshotQueryDto dateQueryDto = BiweeklyPlanDateSnapshotQueryDto.builder().build();
        dateQueryDto.setSortColumn("+plantTime");
        List<BiweeklyPlanDateSnapshot> biweeklyPlanDateSnapshots = biweeklyPlanDateSnapshotBiz.queryList(dateQueryDto);

        if (CollUtil.isEmpty(biweeklyPlanItemSnapshots) || CollUtil.isEmpty(biweeklyPlanDateSnapshots)){
            throw new ServiceException("获取推送双周计划快照数据失败！请点击推送后查看");
        }

        List<LocalDate> localDateList = biweeklyPlanDateSnapshots.stream().map(BiweeklyPlanDateSnapshot::getPlantTime).distinct().toList();

        //日期格式化
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern(CommonDateUtils.MM_DD);

        //组装表头数据
        List<ObjectNode> columnsArray = new ArrayList<>(3 + biweeklyPlanDateSnapshots.size());
        ObjectNode columns = JsonUtils.createJson();
        columns.put("dataIndex", "department");
        columns.put("title", "科室");
        columns.put("width", 80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "deptName");
        columns.put("title", "班组");
        columns.put("width", 80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "date");
        columns.put("title", "日期");
        columns.put("width", 80);
        columnsArray.add(columns);
        //日期
        for (LocalDate b : localDateList) {
            columns = JsonUtils.createJson();
            String dateTimeKey = b.format(dtf);
            columns.put("dataIndex", dateTimeKey);
            columns.put("title", dateTimeKey);
            columnsArray.add(columns);
        }
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder()
                .idList(biweeklyPlanDateSnapshots.stream().map(BiweeklyPlanDateSnapshot::getProductBiweeklyPlanId).distinct().toList())
                .build());
        if (CollUtil.isEmpty(biweeklyPlans)) {
            return null;
        }

        Map<String, BiweeklyPlan> lineIdAndBiweeklyPlanMap = new HashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanItemSnapshot>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanDateSnapshot>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
        //查询双周计划明细

        lineIdAndBiweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));

        // 双周计划排产展现的顺序需按导入顺序进行展现
        biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItemSnapshots(biweeklyPlanItemSnapshots, biweeklyPlanDateIdGroupItem);

        if (CollUtil.isNotEmpty(biweeklyPlanDateSnapshots)) {
            biweeklyPlanIdGroupDate = biweeklyPlanDateSnapshots.stream().collect(Collectors.groupingBy(BiweeklyPlanDateSnapshot::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
        }

        ArrayNode lineNodeList = JsonUtils.createArrayJson();
        //处理产线数据
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtos) {
            String department = hangerLineViewDtoMap.containsKey(accountDeptViewDto.getId()) ? hangerLineViewDtoMap.get(accountDeptViewDto.getId()).getDepartmentCodeName() : "无";
            //产线对应的日期数据
            ObjectNode weekNode = JsonUtils.createJson();
            weekNode.put("department", department);
            weekNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 4));
            weekNode.put("deptName", "");
            weekNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 1));
            weekNode.put("date", "");
            lineNodeList.add(weekNode);

            //款号-颜色比对
            ObjectNode articleNoNode = JsonUtils.createJson();
            articleNoNode.put("department", department);
            articleNoNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            articleNoNode.put("date", "款号-颜色");
            articleNoNode.put("deptName", accountDeptViewDto.getName());
            articleNoNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 3));
            lineNodeList.add(articleNoNode);

            //尺码-顺序
            ObjectNode measureNode = JsonUtils.createJson();
            measureNode.put("department", department);
            measureNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            measureNode.put("date", "尺码-顺序");
            measureNode.put("deptName", accountDeptViewDto.getName());
            measureNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            lineNodeList.add(measureNode);


            //目标产量
            ObjectNode targetNoNode = JsonUtils.createJson();
            targetNoNode.put("department", department);
            targetNoNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            targetNoNode.put("date", "目标产量");
            targetNoNode.put("deptName", accountDeptViewDto.getName());
            targetNoNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            lineNodeList.add(targetNoNode);

            ObjectNode blankNoNode = JsonUtils.createJson();
            blankNoNode.put("department", "");
            blankNoNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            blankNoNode.put("date", "");
            blankNoNode.put("deptName","");
            blankNoNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            lineNodeList.add(blankNoNode);


            //查询双周数据
            BiweeklyPlan biweeklyPlan = lineIdAndBiweeklyPlanMap.get(accountDeptViewDto.getId());
            if (checkBiweeklyPlan(biweeklyPlan)) {
                continue;
            }
            //查询日期数据
            List<BiweeklyPlanDateSnapshot> biweeklyPlanDates = biweeklyPlanIdGroupDate.get(biweeklyPlan.getId());
            if (CollUtil.isEmpty(biweeklyPlanDates)) {
                continue;
            }

            Map<String, List<BiweeklyPlanDateSnapshot>> planDateMap = biweeklyPlanDates.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getPlantTime()));
            //遍历处理当前日期下面的数据
            doCurrentDateSnapshotsInfo(accountDeptViewDto.getId(), localDateList, weekNode, dtf, planDateMap, targetNoNode, biweeklyPlanDateIdGroupItem, articleNoNode, measureNode);
        }

        //返回数据
        return JsonUtils.createJson().putPOJO("columns", columnsArray).putPOJO("dataSource", lineNodeList);
    }

    @Override
    public void exportPreviewSnapShot(BiweeklyPlanQueryDto queryDto, HttpServletResponse response) {
        // 获取符合条件所有部门数据 （方法中写死)
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        if (CollUtil.isEmpty(accountDeptViewDtos)){
            throw new ServiceException("获取部门信息失败");
        }
        // 获取吊挂产线信息
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtos();

        BiweeklyPlanItemSnapshotQueryDto itemQueryDto = BiweeklyPlanItemSnapshotQueryDto.builder().build();
        itemQueryDto.setSortColumn("+plantTime,+serialNumber");
        List<BiweeklyPlanItemSnapshot> biweeklyPlanItemSnapshots = biweeklyPlanItemSnapshotBiz.queryList(itemQueryDto);

        BiweeklyPlanDateSnapshotQueryDto dateQueryDto = BiweeklyPlanDateSnapshotQueryDto.builder().build();
        dateQueryDto.setSortColumn("+plantTime");
        List<BiweeklyPlanDateSnapshot> biweeklyPlanDateSnapshots = biweeklyPlanDateSnapshotBiz.queryList(dateQueryDto);

        if (CollUtil.isEmpty(biweeklyPlanItemSnapshots) || CollUtil.isEmpty(biweeklyPlanDateSnapshots)){
            throw new ServiceException("获取推送双周计划快照数据失败！请点击推送后查看");
        }

        List<LocalDate> localDateList = biweeklyPlanDateSnapshots.stream().map(BiweeklyPlanDateSnapshot::getPlantTime).distinct().toList();

        //日期格式化
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern(CommonDateUtils.MM_DD);
        //导出获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        ExcelExportEntity exportEntity = new ExcelExportEntity("科室", "department");
        exportEntity.setMergeVertical(true);
        headList.add(exportEntity);
        exportEntity = new ExcelExportEntity("部门", "workTeam");
        exportEntity.setMergeVertical(true);
        headList.add(exportEntity);
        exportEntity = new ExcelExportEntity("日期", "date");
        exportEntity.setWidth(14);
        headList.add(exportEntity);
        for (LocalDate localDate : localDateList) {
            String date = localDate.format(dtf);
            exportEntity = new ExcelExportEntity(date, date);
            exportEntity.setWidth(14);
            headList.add(exportEntity);
        }

        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder()
                .idList(biweeklyPlanDateSnapshots.stream().map(BiweeklyPlanDateSnapshot::getProductBiweeklyPlanId).distinct().toList())
                .build());
        if (CollUtil.isEmpty(biweeklyPlans)) {
            return;
        }

        Map<String, BiweeklyPlan> lineIdAndBiweeklyPlanMap = new HashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanItemSnapshot>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanDateSnapshot>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
        //查询双周计划明细

        lineIdAndBiweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));

        // 双周计划排产展现的顺序需按导入顺序进行展现
        biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItemSnapshots(biweeklyPlanItemSnapshots, biweeklyPlanDateIdGroupItem);

        if (CollUtil.isNotEmpty(biweeklyPlanDateSnapshots)) {
            biweeklyPlanIdGroupDate = biweeklyPlanDateSnapshots.stream().collect(Collectors.groupingBy(BiweeklyPlanDateSnapshot::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
        }

        List<Map<String, Object>> datas = new ArrayList<>();
        // 处理部门数据
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtos) {
            HangerLineViewDto hangerLineViewDto = new HangerLineViewDto();
            if (hangerLineViewDtoMap.containsKey(accountDeptViewDto.getId())) {
                hangerLineViewDto = hangerLineViewDtoMap.get(accountDeptViewDto.getId());
            }

            //先填充对应的尺码类型
            List<Map<String, Object>> datasLine = new LinkedList<>();
            List<Map<String, Object>> datasItem = new LinkedList<>();

            //产线对应的日期数据
            Map<String, Object> weekNode = new HashMap<>();
            weekNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            weekNode.put("date", "");
            datasItem.add(weekNode);


            //款号-颜色比对
            Map<String, Object> articleNoNode = new HashMap<>();
            articleNoNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            articleNoNode.put("workTeam", accountDeptViewDto.getName());
            articleNoNode.put("date", "款号-颜色");
            datasItem.add(articleNoNode);


            //尺码-顺序
            Map<String, Object> measureNode = new HashMap<>();
            measureNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            measureNode.put("workTeam", accountDeptViewDto.getName());
            measureNode.put("date", "尺码-顺序");
            datasItem.add(measureNode);

            //目标产量
            Map<String, Object> targetNode = new HashMap<>();
            targetNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            targetNode.put("workTeam", accountDeptViewDto.getName());
            targetNode.put("date", "目标产量");
            datasItem.add(targetNode);

            Map<String, Object> blankNode = new HashMap<>();
            blankNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            blankNode.put("date", "");
            datasItem.add(blankNode);
            datas.addAll(datasItem);


            //查询双周数据
            BiweeklyPlan biweeklyPlan = lineIdAndBiweeklyPlanMap.get(accountDeptViewDto.getId());
            if (checkBiweeklyPlan(biweeklyPlan)) {
                continue;
            }
            //查询日期数据
            List<BiweeklyPlanDateSnapshot> biweeklyPlanDates = biweeklyPlanIdGroupDate.get(biweeklyPlan.getId());
            if (CollUtil.isEmpty(biweeklyPlanDates)) {
                continue;
            }

            Map<String, List<BiweeklyPlanDateSnapshot>> planDateMap = biweeklyPlanDates.stream().filter(s -> StrUtil.isNotBlank(s.getDeptId())).collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getPlantTime()));
            //遍历处理当前日期下面的数据
            initCurrentDateInfoSnapshot(localDateList, weekNode, dtf, planDateMap, targetNode, biweeklyPlanDateIdGroupItem, articleNoNode, measureNode, accountDeptViewDto.getId());

        }
        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            Sheet sheet = workbook.sheetIterator().next();
            //所有行设置自适应行高
            Iterator<Row> it = sheet.rowIterator();
            while (it.hasNext()) {
                Row row = it.next();
                row.setHeight((short) -1);
                CellStyle cellStyle = workbook.createCellStyle();
                cellStyle.setWrapText(true);
                row.setRowStyle(cellStyle);
            }

            // 设置响应头
            String fileName = "双周生产计划表" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            throw new ServiceException("导出文件异常");
        }
    }

    private void getDeptSet(Map<String, Set<String>> lineIdGroupDeptIdSet, List<BiweeklyPlanItem> biweeklyPlanItems) {
        if (CollUtil.isNotEmpty(biweeklyPlanItems)) {
            lineIdGroupDeptIdSet.putAll(biweeklyPlanItems.stream().filter(m -> StrUtil.isNotBlank(m.getDeptId())).collect(Collectors.groupingBy(BiweeklyPlanItem::getHangerLineId, Collectors.mapping(BiweeklyPlanItem::getDeptId, Collectors.toSet()))));
        }
    }

    private LinkedHashMap<String, List<BiweeklyPlanItem>> sortBiweeklyPlanItem(List<BiweeklyPlanItem> biweeklyPlanItems, LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem) {
        if (CollUtil.isNotEmpty(biweeklyPlanItems)) {

            //双周计划排产展现的顺序需按导入顺序进行展现
            List<String> instructFormCropSortIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getInstructFormCropSortId).toList();
            List<InstructFormCropSort> sortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(instructFormCropSortIdList).build());
            Map<String, Integer> biweeklyPlanSortNumMap = sortList.stream().collect(Collectors.toMap(InstructFormCropSort::getId, InstructFormCropSort::getBiweeklyPlanSortNum));

            //按照顺序号导入的排序进行展示
            //按照主数据进行分组
            biweeklyPlanDateIdGroupItem = biweeklyPlanItems.stream().peek(m -> {
                Integer biweeklyPlanSortNum = biweeklyPlanSortNumMap.get(m.getInstructFormCropSortId());
                //如果顺序号没排的,赋值一个最大的
                if (biweeklyPlanSortNum == null || biweeklyPlanSortNum == 0) {
                    m.setBiweeklyPlanSortNum(9999);
                } else {
                    m.setBiweeklyPlanSortNum(biweeklyPlanSortNum);
                }
            }).sorted(Comparator.comparing(BiweeklyPlanItem::getBiweeklyPlanSortNum)).collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId, LinkedHashMap::new, Collectors.toList()));

            //按照主数据进行分组
//                biweeklyPlanDateIdGroupItem = biweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId, LinkedHashMap::new, Collectors.toList()));
        }
        return biweeklyPlanDateIdGroupItem;
    }


    private LinkedHashMap<String, List<BiweeklyPlanItemSnapshot>> sortBiweeklyPlanItemSnapshots(List<BiweeklyPlanItemSnapshot> biweeklyPlanItemSnapshots, LinkedHashMap<String, List<BiweeklyPlanItemSnapshot>> biweeklyPlanDateIdGroupItem) {
        if (CollUtil.isNotEmpty(biweeklyPlanItemSnapshots)) {
            //双周计划排产展现的顺序需按导入顺序进行展现
            List<String> instructFormCropSortIdList = biweeklyPlanItemSnapshots.stream().map(BiweeklyPlanItemSnapshot::getInstructFormCropSortId).toList();
            List<InstructFormCropSort> sortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(instructFormCropSortIdList).build());
            Map<String, Integer> biweeklyPlanSortNumMap = sortList.stream().collect(Collectors.toMap(InstructFormCropSort::getId, InstructFormCropSort::getBiweeklyPlanSortNum));

            //按照顺序号导入的排序进行展示
            //按照主数据进行分组
            biweeklyPlanDateIdGroupItem = biweeklyPlanItemSnapshots.stream().peek(m -> {
                Integer biweeklyPlanSortNum = biweeklyPlanSortNumMap.get(m.getInstructFormCropSortId());
                //如果顺序号没排的,赋值一个最大的
                if (biweeklyPlanSortNum == null || biweeklyPlanSortNum == 0) {
                    m.setBiweeklyPlanSortNum(9999);
                } else {
                    m.setBiweeklyPlanSortNum(biweeklyPlanSortNum);
                }
            }).sorted(Comparator.comparing(BiweeklyPlanItemSnapshot::getBiweeklyPlanSortNum)).collect(Collectors.groupingBy(BiweeklyPlanItemSnapshot::getProductBiweeklyPlanDateId, LinkedHashMap::new, Collectors.toList()));

            //按照主数据进行分组
//                biweeklyPlanDateIdGroupItem = biweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId, LinkedHashMap::new, Collectors.toList()));
        }
        return biweeklyPlanDateIdGroupItem;
    }

    private static void initItemQueryDto(BiweeklyPlanQueryDto queryDto, BiweeklyPlanItemQueryDto itemQueryDto, List<BiweeklyPlanDate> biweeklyPlanDates) {
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            itemQueryDto.setModelCode(queryDto.getModelCode());
        }
        if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
            itemQueryDto.setProductBiweeklyPlanDateIdList(biweeklyPlanDates.stream().map(BiweeklyPlanDate::getId).toList());
        }
        if (queryDto.getSerialNumber() != null) {
            itemQueryDto.setSerialNumber(queryDto.getSerialNumber());
        }
    }

    private static void initPlantTimeListParam(BiweeklyPlanQueryDto queryDto, BiweeklyPlanDateQueryDto planDateQueryDto) {
        if (CollUtil.isNotEmpty(queryDto.getPlantEndTimeList())) {
            if (queryDto.getPlantEndTimeList().size() != 2) {
                throw new ServiceException("查询时间异常,需要有个时间区间");
            }
            planDateQueryDto.setStartPlantTime(queryDto.getPlantEndTimeList().get(0));
            planDateQueryDto.setEndPlantTime(queryDto.getPlantEndTimeList().get(1));
        } else {
            //默认当前和最近14天
            planDateQueryDto.setStartPlantTime(LocalDate.now());
            planDateQueryDto.setEndPlantTime(LocalDate.now().plusDays(14));
        }
    }

    private List<String> getLineIdList(BiweeklyPlanQueryDto queryDto, List<String> lineIdList) {
        if (StrUtil.isNotBlank(queryDto.getModelCode()) || queryDto.getSerialNumber() != null) {
            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().serialNumber(queryDto.getSerialNumber()).eqModelCode(queryDto.getModelCode()).hangerLineIdList(lineIdList).build());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                return null;
            }
            lineIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getHangerLineId).distinct().toList();
        }
        return lineIdList;
    }

    /**
     * 按照产线查询最新列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<ObjectNode> queryLineAllBiweeklyPlanPage(BiweeklyPlanQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getHangerLineId())) {
            throw new ServiceException("请传正确的产线班组");
        }

        BiweeklyPlanQueryDto planQueryDto = BiweeklyPlanQueryDto.builder().build();
        planQueryDto.setHangerLineId(queryDto.getHangerLineId());
        planQueryDto.setIndex(queryDto.getIndex());
        planQueryDto.setSize(queryDto.getSize());
        if (CollUtil.isNotEmpty(queryDto.getPlantEndTimeList())) {
            if (queryDto.getPlantEndTimeList().size() != 2) {
                throw new ServiceException("查询时间异常");
            }
            planQueryDto.setStartPlantEndTime(queryDto.getPlantEndTimeList().get(0));
            planQueryDto.setEndPlantEndTime(queryDto.getPlantEndTimeList().get(1));
        }

        //查询最新状态
        PageInfo<BiweeklyPlan> pageInfo = biweeklyPlanBiz.queryBiweeklyPlanEntityPage(planQueryDto);
        PageInfo<ObjectNode> objectPageInfo = new PageInfo<>();
        if (pageInfo == null) {
            return objectPageInfo;
        }


        //转换一遍，防止影响其他方法
        List<BiweeklyPlan> biweeklyPlans = pageInfo.getList();

        //查询双周计划明细
        List<String> biweeklyPlanIdList = biweeklyPlans.stream().map(BiweeklyPlan::getId).toList();


        BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
        //先按照时间、顺序号排序
        itemQueryDto.setSortColumn("+plantTime,+serialNumber");
        //按照主数据进行分组
        LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
        biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItem(biweeklyPlanItems, biweeklyPlanDateIdGroupItem);


        BiweeklyPlanDateQueryDto dateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
        //先按照时间、顺序号排序
        dateQueryDto.setSortColumn("+plantTime");
        //按照主数据进行分组
        LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(dateQueryDto);
        if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
            biweeklyPlanIdGroupDate = biweeklyPlanDates.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
        }


        List<ObjectNode> lineNodeList = new ArrayList<>();
        for (BiweeklyPlan biweeklyPlan : biweeklyPlans) {
            //产线对应的数据
            ObjectNode lineNode = JsonUtils.createJson();
            lineNode.put("hangerLineCode", biweeklyPlan.getHangerLineCode());
            lineNode.put("hangerLineId", biweeklyPlan.getHangerLineId());
            lineNode.put("hangerLineName", biweeklyPlan.getHangerLineName());
            lineNode.put("updateName", biweeklyPlan.getUpdateName());
            lineNode.put("lastStatus", biweeklyPlan.getLastStatus());

            //处理双周计划数据
            handleBiweeklyPlanList(Boolean.TRUE, Boolean.TRUE, biweeklyPlanDateIdGroupItem, biweeklyPlanIdGroupDate, biweeklyPlan, lineNode);

            lineNodeList.add(lineNode);
        }


        BeanUtil.copyProperties(pageInfo, objectPageInfo);
        objectPageInfo.setList(lineNodeList);

        return objectPageInfo;
    }

    /**
     * 按照产线查询双周计划详情
     *
     * @param queryDto
     * @return
     */
    @Override
    public ObjectNode queryLineBiweeklyPlan(BiweeklyPlanQueryDto queryDto) {


        if (queryDto.getPlantEndTimeList() == null || queryDto.getPlantEndTimeList().size() != 2) {
            //默认当前时间和往后延伸14天
            LocalDate startDate = LocalDate.now();
            LocalDate endDate = startDate.plusDays(14);
            List<LocalDate> plantEndTimeList = Arrays.asList(startDate, endDate);
            queryDto.setPlantEndTimeList(plantEndTimeList);
        }

        //产线对应的数据
        ObjectNode lineNode = JsonUtils.createJson();

        //前端不好处理，后端反查一下
        if (StrUtil.isBlank(queryDto.getProductBiweeklyPlanId())) {
            BiweeklyPlan biweeklyPlan = biweeklyPlanBiz.queryByModel(BiweeklyPlanQueryDto.builder().deptId(queryDto.getDeptId()).build());
            if (ObjectUtil.isNotEmpty(biweeklyPlan)) {
                queryDto.setProductBiweeklyPlanId(biweeklyPlan.getId());
            }

        }

        if (StrUtil.isNotBlank(queryDto.getProductBiweeklyPlanId())) {
            //编辑查询日期的
            //产线对应的数据
            BiweeklyPlan biweeklyPlan = biweeklyPlanBiz.queryById(queryDto.getProductBiweeklyPlanId());
            AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(biweeklyPlan.getDeptId()).build());
            String deptName = "";
            if (!ObjectUtil.isNull(accountDeptViewDto)){
                deptName = accountDeptViewDto.getName();
            }
//            lineNode.put("hangerLineCode", biweeklyPlan.getHangerLineCode());
//            lineNode.put("hangerLineId", biweeklyPlan.getHangerLineId());
//            lineNode.put("hangerLineName", biweeklyPlan.getHangerLineName());
            lineNode.put("deptName", StrUtil.isBlank(biweeklyPlan.getDeptName()) ? deptName : biweeklyPlan.getDeptName());
            lineNode.put("deptId", biweeklyPlan.getDeptId());
            lineNode.put("updateName", biweeklyPlan.getUpdateName());
            lineNode.put("lastStatus", biweeklyPlan.getLastStatus());


            BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().eqProductBiweeklyPlanId(biweeklyPlan.getId())
                    .modelCode(queryDto.getModelCode()).serialNumber(queryDto.getSerialNumber()).build();
            //先按照时间、顺序号排序
            itemQueryDto.setSortColumn("+plantTime,+serialNumber");
            //按照主数据进行分组
            LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
            biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItem(biweeklyPlanItems, biweeklyPlanDateIdGroupItem);


            //按照日期区间查询对应的时间日期
            BiweeklyPlanDateQueryDto dateQueryDto = BiweeklyPlanDateQueryDto.builder().eqProductBiweeklyPlanId(biweeklyPlan.getId()).deptId(queryDto.getDeptId()).build();
            List<LocalDate> plantEndTimeList = queryDto.getPlantEndTimeList();
            dateQueryDto.setStartPlantTime(plantEndTimeList.get(0));
            dateQueryDto.setEndPlantTime(plantEndTimeList.get(1));
//            //先按照时间、顺序号排序
//            dateQueryDto.setSortColumn("+plantTime");
            //按照主数据进行分组
            LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(dateQueryDto);

            //按照日期区间查询对应的时间数据
            CalendarSettingDeptQueryDto deptQueryDto = CalendarSettingDeptQueryDto.builder().build();
            deptQueryDto.setAccountDeptId(queryDto.getDeptId());
            deptQueryDto.setDeptWorkDateInterval(queryDto.getPlantEndTimeList());
            List<LocalDate> localDateList = calendarSettingDeptService.filterDeptCalendar(deptQueryDto);

            //查询多余的日期数据 查询的是历史没有保存的日期数据，所以需要进行一个填充
            List<LocalDate> localDates = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getPlantTime).toList();
            List<LocalDate> newDateList = localDateList.stream().filter(f -> !localDates.contains(f)).toList();

            List<BiweeklyPlanDate> planDateList = newDateList.stream().map(m -> {
                BiweeklyPlanDate biweeklyPlanDate = BiweeklyPlanDate.builder().build();
                biweeklyPlanDate.setPlantTime(m);
                biweeklyPlanDate.setWeek(m.getDayOfWeek().getValue());
                biweeklyPlanDate.setProductBiweeklyPlanId(biweeklyPlan.getId());
                biweeklyPlanDate.setTargetNumber(0);
                return biweeklyPlanDate;
            }).toList();


            //进行分组，主要是为了后面公用方法处理
            if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
                //将未写的日期数据添加进来
                biweeklyPlanDates.addAll(planDateList);
                //时间可能会错乱，排序一下
                List<BiweeklyPlanDate> biweeklyPlanDateList = biweeklyPlanDates.stream().sorted(Comparator.comparing(BiweeklyPlanDate::getPlantTime)).toList();

                biweeklyPlanIdGroupDate = biweeklyPlanDateList.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
            } else {

                //时间可能会错乱排序一下
                List<BiweeklyPlanDate> biweeklyPlanDateList = planDateList.stream().sorted(Comparator.comparing(BiweeklyPlanDate::getPlantTime)).toList();
                biweeklyPlanIdGroupDate = biweeklyPlanDateList.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
            }

            //不需要补充
            handleBiweeklyPlanList(Boolean.FALSE, Boolean.FALSE, biweeklyPlanDateIdGroupItem, biweeklyPlanIdGroupDate, biweeklyPlan, lineNode);

        } else {
            //新增查询日期的
//            if (StrUtil.isBlank(queryDto.getHangerLineId())) {
//                throw new ServiceException("产线必填");
//            }
            if (StrUtil.isBlank(queryDto.getDeptId())) {
                throw new ServiceException("部门必填");
            }
            AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(queryDto.getDeptId()).build());
            if (ObjectUtil.isNotEmpty(accountDeptViewDto)) {
                lineNode.put("deptId", accountDeptViewDto.getId());
                lineNode.put("deptName", accountDeptViewDto.getName());
            }
//            List<HangerLineViewDto> lineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().id(queryDto.getHangerLineId()).build());
//            if (CollUtil.isNotEmpty(lineViewDtos)) {
//                HangerLineViewDto lineViewDto = lineViewDtos.get(0);
//                lineNode.put("hangerLineCode", lineViewDto.getLineCode());
//                lineNode.put("hangerLineId", lineViewDto.getId());
//                lineNode.put("hangerLineName", lineViewDto.getLineName());
//            }

            if (CollUtil.isNotEmpty(queryDto.getPlantEndTimeList())) {

                CalendarSettingDeptQueryDto deptQueryDto = CalendarSettingDeptQueryDto.builder().build();
                deptQueryDto.setAccountDeptId(queryDto.getDeptId());
                deptQueryDto.setDeptWorkDateInterval(queryDto.getPlantEndTimeList());
                List<LocalDate> localDateList = calendarSettingDeptService.filterDeptCalendar(deptQueryDto);

                lineNode.put("plantNumber", 0);
                lineNode.put("plantRefreshTime", LocalDate.now().toString());
                lineNode.put("plantStartTime", queryDto.getPlantEndTimeList().get(0).toString());
                lineNode.put("plantEndTime", queryDto.getPlantEndTimeList().get(1).toString());

                //
                ArrayNode plantTimeList = JsonUtils.createArrayJson();
                if (CollUtil.isNotEmpty(localDateList)) {
                    for (LocalDate localDate : localDateList) {
                        ObjectNode objectNode = JsonUtils.createJson();
                        objectNode.put("plantTime", localDate.toString());
                        objectNode.put("targetNumber", 0);
                        objectNode.put("numberSum", 0);
                        plantTimeList.add(objectNode);
                    }
                    lineNode.putPOJO("plantTimeList", plantTimeList);
                } else {
                    lineNode.putPOJO("plantTimeList", plantTimeList);
                }
            }
        }


        return lineNode;

    }

    @Override
    public ObjectNode queryLineByLineId(String hangerLineId) {

        List<HangerLineViewDto> lineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().id(hangerLineId).build());
        if (CollUtil.isEmpty(lineViewDtos)) {
            throw new ServiceException("查询不到产线数据");
        }

        HangerLineViewDto hangerLineViewDto = lineViewDtos.get(0);
        ObjectNode jsonNodes = JsonUtils.createJson();
        jsonNodes.put("hangerLineId", hangerLineViewDto.getId());
        jsonNodes.put("hangerLineCode", hangerLineViewDto.getLineCode());
        jsonNodes.put("hangerLineName", hangerLineViewDto.getLineName());

        return jsonNodes;
    }

    /**
     * 预排产 (将未排产的数据，预先排产到日期)
     *
     * @param objectNode
     * @return
     */
    @Override
    public String beforehandScheduling(ObjectNode objectNode) {

        //1、校验参数是否正常
        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
        //校验部门
        boolean deptIdBoolean = objectNode.has("deptId");
        //顺序号数据
        boolean biweeklyInstructFormSortListBoolean = objectNode.has("biweeklyInstructFormSortList");
        //工作指令单id
        boolean productInstructFormIdBoolean = objectNode.has("productInstructFormId");
        boolean plantDateListBoolean = objectNode.has("plantDateList");

        //校验
        checkBeforeHandSchedulingParam(productBiweeklyPlanIdBoolean, deptIdBoolean, biweeklyInstructFormSortListBoolean, productInstructFormIdBoolean, plantDateListBoolean);

        //双周计划整体id
        String biweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();

        //班组
        String deptId = objectNode.has("deptId") ? objectNode.get("deptId").asText("") : "";
        String deptName = getDeptName(deptId);

        ArrayNode plantDateListSelect = objectNode.withArray("plantDateList");
        if (plantDateListSelect.isEmpty()) {
            throw new ServiceException("日期选择不能为空");
        }

        BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanId(biweeklyPlanId).build();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<LocalDate> planDateList = new ArrayList<>();
        plantDateListSelect.forEach(f -> planDateList.add(LocalDate.parse(f.asText(), formatter)));
        planDateQueryDto.setPlantTimeList(planDateList);
        //预排产正序排产
        planDateQueryDto.setSortColumn("+plantTime");
        planDateQueryDto.setDeptId(deptId);

        //时间区间查询
        List<BiweeklyPlanDate> biweeklyPlanDateList = biweeklyPlanDateBiz.queryList(planDateQueryDto);
        List<BiweeklyPlanDate> planDates = biweeklyPlanDateList.stream().filter(f -> f.getTargetNumber() != null && f.getTargetNumber() > 0).toList();
        checkPlanDates(planDates, biweeklyPlanDateList);

        //工作指令单顺序号数据
        String productInstructFormId = objectNode.get("productInstructFormId").asText();
        InstructFormCropSortQueryDto sortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(productInstructFormId).build();
        sortQueryDto.setSortColumn("+serialNumber");
        sortQueryDto.setPlanStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode());
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(sortQueryDto);
        checkInstructFormCropSortList(instructFormCropSortList);
        Map<Integer, List<String>> serialNumberAndCropSortIdMap = instructFormCropSortList.stream().collect(Collectors.groupingBy(InstructFormCropSort::getSerialNumber, Collectors.mapping(InstructFormCropSort::getId, Collectors.toList())));
        //款式数据
        String modelId = instructFormCropSortList.get(0).getModelId();
        Model model = modelBiz.queryById(modelId);
        String modelCode = model.getModelCode();

        //产线数据
//        String hangerLineId = objectNode.get("hangerLineId").asText();
//        String hangerLineCode = "";
//        String hangerLineName = "";
//        if (StrUtil.isNotBlank(hangerLineId)) {
//            List<HangerLineViewDto> lineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().id(hangerLineId).build());
//            if (CollUtil.isNotEmpty(lineViewDtos)) {
//                hangerLineName = lineViewDtos.get(0).getLineName();
//                hangerLineCode = lineViewDtos.get(0).getLineCode();
//            }
//        }
        // 获取吊挂产线信息
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtos();
        HangerLineViewDto hangerLineViewDto = new HangerLineViewDto();
        if (hangerLineViewDtoMap.containsKey(deptId)){
            hangerLineViewDto = hangerLineViewDtoMap.get(deptId);
        }

        //转换数据
        ArrayNode biweeklyInstructFormSortList = objectNode.withArray("biweeklyInstructFormSortList");
        List<InstructFormSortBiweeklyExportVo> sortBiweeklyExportVos = JSONArray.parseArray(JSON.toJSONString(biweeklyInstructFormSortList), InstructFormSortBiweeklyExportVo.class);

        //顺序号id列表
        List<String> instructFormCropSortIdList = new ArrayList<>();
//        int countPlantNumber = 0;
        ArrayList<BiweeklyPlanItemAddDto> biweeklyPlanItemAddDtos = new ArrayList<>();
        ArrayList<InstructFormCropSort> formCropSortList = new ArrayList<>();

        //预排产逻辑可以设置为第一天按大于等于目标产量设置，第二天按累计预排大于等于两天目标产量……这样的逻辑。契合后面的日计划排定及WIP的管控
        int targetNumberTotal = 0;
        int datePlantNumberTotal = 0;

        // 将 JsonNode 转换为 ArrayNode
        for (BiweeklyPlanDate planDate : planDates) {
            //校验计划数据是否比目标数据大
            if (planDate.getDatePlantNumber() > planDate.getTargetNumber()) {
                continue;
            }

            //每预排一次，目标产量不断累加
            targetNumberTotal = targetNumberTotal + planDate.getTargetNumber();
            //历史已经保存过的计划产量
            datePlantNumberTotal = datePlantNumberTotal + planDate.getDatePlantNumber();

            LocalDate plantTime = planDate.getPlantTime();
            int week = plantTime.getDayOfWeek().getValue();
            //日期内绑定的目标数量
//            Integer targetNumber = planDate.getTargetNumber();

            //日期计划产量
            int countTargetNumber = planDate.getDatePlantNumber();


            //遍历处理传入过来的顺序号
            int removeIndex = 0;
            for (InstructFormSortBiweeklyExportVo sortBiweeklyExportVo : sortBiweeklyExportVos) {

                //达到满足条件的数据不需要再进行遍历
                if (targetNumberTotal <= datePlantNumberTotal) {
                    break;
                }

                removeIndex++;

                Integer quality = sortBiweeklyExportVo.getQuality();
                countTargetNumber = countTargetNumber + quality;
                datePlantNumberTotal = datePlantNumberTotal + quality;

                //新增数据
                BiweeklyPlanItemAddDto planItemAddDto = BiweeklyPlanItemAddDto.builder().build();
                planItemAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
                planItemAddDto.setProductBiweeklyPlanDateId(planDate.getId());
                planItemAddDto.setHangerLineId(hangerLineViewDto.getId());
                planItemAddDto.setHangerLineCode(hangerLineViewDto.getLineCode());
                planItemAddDto.setHangerLineName(hangerLineViewDto.getLineName());
                planItemAddDto.setDeptId(deptId);
                planItemAddDto.setDeptName(deptName);
                planItemAddDto.setModelId(modelId);
                planItemAddDto.setModelCode(modelCode);
                planItemAddDto.setArticleNo(sortBiweeklyExportVo.getArticleNo());
                planItemAddDto.setProductInstructFormId(productInstructFormId);
                //查不到对应的数据，进行下一个顺序号数据比对
                List<String> sortIdList = serialNumberAndCropSortIdMap.get(sortBiweeklyExportVo.getSerialNumber());
                if (CollUtil.isEmpty(sortIdList)) {
                    throw new ServiceException("顺序号id获取异常");
                }
                //将相同顺序号的id任意的拿出来，然后再将这个任意的id放到新增数据中，再将这拿出来的id在list中删除，确保相同顺序号的对应id只预排一次
                String instructFormCropSortId = sortIdList.get(0);
                instructFormCropSortIdList.add(instructFormCropSortId);
                planItemAddDto.setInstructFormCropSortId(instructFormCropSortId);

                if (sortIdList.size() > 1) {
                    sortIdList.remove(instructFormCropSortId);
                    serialNumberAndCropSortIdMap.put(sortBiweeklyExportVo.getSerialNumber(), sortIdList);
                }

                planItemAddDto.setColour(sortBiweeklyExportVo.getColour());
                planItemAddDto.setSerialNumber(sortBiweeklyExportVo.getSerialNumber());
                planItemAddDto.setMeasures(sortBiweeklyExportVo.getMeasures());
                planItemAddDto.setNumber(sortBiweeklyExportVo.getQuality());
                planItemAddDto.setPlantTime(plantTime);
                planItemAddDto.setWeek(week);
                planItemAddDto.setCompleteStatus(Boolean.FALSE);
                biweeklyPlanItemAddDtos.add(planItemAddDto);

                formCropSortList.add(InstructFormCropSort.builder().id(instructFormCropSortId).planStatus(BiweeklyPlanStatus.ALREADY_SCHEDULING.getCode()).build());


//                //达到满足条件的数据不需要再进行遍历
//                if (targetNumber <= countTargetNumber){
//                    //因为有很多数据，所以达到条件的删除不处理即可（不要移除）
//                    break;
//                }
            }
            //计划产量
            planDate.setDatePlantNumber(countTargetNumber);
//            countPlantNumber = countPlantNumber + planDate.getDatePlantNumber();
            sortBiweeklyExportVos = sortBiweeklyExportVos.subList(removeIndex, sortBiweeklyExportVos.size());
        }


        //如果日期已经过滤掉数据了，说明不需要进行排查了-->见for循环中计划用量计算
        checkInstructFormCropSort(instructFormCropSortIdList);

        //批量新增计划目标产量详情
        boolean flg1 = saveFlag1(biweeklyPlanItemAddDtos);
        boolean flg2 = biweeklyPlanDateBiz.updateBatchById(planDates);
//        boolean flg3 = biweeklyPlanBiz.updateById(BiweeklyPlan.builder().id(biweeklyPlanId).plantNumber(countPlantNumber).build());
        boolean flg4 = saveFlag4(formCropSortList);
        checkSave(flg1, flg2, flg4);


        return biweeklyPlanId;

    }

    /**
     * 检查保存
     *
     * @param flg1 flg1
     * @param flg2 flg2
     * @param flg4 flg4
     */
    private void checkSave(boolean flg1, boolean flg2, boolean flg4) {
        if (!flg1 || !flg2 || !flg4) {
            throw new ServiceException("预排产失败");
        }
    }

    /**
     * 保存标志4
     *
     * @param formCropSortList 形成作物排序列表
     * @return boolean
     */
    private boolean saveFlag4(ArrayList<InstructFormCropSort> formCropSortList) {
        boolean flg4 = true;
        if (CollUtil.isNotEmpty(formCropSortList)) {
            flg4 = instructFormCropSortBiz.updateBatchById(formCropSortList);
        }
        return flg4;
    }

    /**
     * 保存标志1
     *
     * @param biweeklyPlanItemAddDtos 双周计划项目添加数据
     * @return boolean
     */
    private boolean saveFlag1(ArrayList<BiweeklyPlanItemAddDto> biweeklyPlanItemAddDtos) {
        boolean flg1 = true;
        if (CollUtil.isNotEmpty(biweeklyPlanItemAddDtos)) {
            flg1 = biweeklyPlanItemBiz.batchAdd(biweeklyPlanItemAddDtos);
        }
        return flg1;
    }

    /**
     * 检查作物分类表
     *
     * @param instructFormCropSortList 指示表单作物排序列表
     */
    private void checkInstructFormCropSortList(List<InstructFormCropSort> instructFormCropSortList) {
        if (CollUtil.isEmpty(instructFormCropSortList)) {
            throw new ServiceException("没有顺序号导入，请刷新");
        }
    }

    /**
     * 检查计划日期
     *
     * @param planDates            计划日期
     * @param biweeklyPlanDateList 双周计划日期列表
     */
    private void checkPlanDates(List<BiweeklyPlanDate> planDates, List<BiweeklyPlanDate> biweeklyPlanDateList) {
        if (CollUtil.isEmpty(planDates) || planDates.size() != biweeklyPlanDateList.size()) {
            throw new ServiceException("所选日期没有目标产量不能预排产");
        }
    }

    /**
     * 检查作物分类表
     *
     * @param instructFormCropSortIdList 指示表单作物排序id列表
     */
    private void checkInstructFormCropSort(List<String> instructFormCropSortIdList) {
        if (CollUtil.isEmpty(instructFormCropSortIdList)) {
            throw new ServiceException("当前日期目标计划数量已排满不可再排");
        }

        List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().planStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode()).idList(instructFormCropSortIdList).build());
        if (CollUtil.isEmpty(instructFormCropSorts) || instructFormCropSorts.size() != instructFormCropSortIdList.size()) {
            throw new ServiceException("预排产对应的顺序号待排数据和传入的数据不一致");
        }
    }

    /**
     * 手动调度参数前检查
     *
     * @param productBiweeklyPlanIdBoolean        产品双周计划id布尔值
     * @param hangerLineIdBoolean                 吊架线id布尔值
     * @param biweeklyInstructFormSortListBoolean 双周指令表单排序列表布尔值
     * @param productInstructFormIdBoolean        产品指令表id布尔值
     * @param plantDateListBoolean                工厂日期列表布尔值
     */
    private void checkBeforeHandSchedulingParam(boolean productBiweeklyPlanIdBoolean, boolean hangerLineIdBoolean, boolean biweeklyInstructFormSortListBoolean, boolean productInstructFormIdBoolean, boolean plantDateListBoolean) {
        if (!productBiweeklyPlanIdBoolean
                || !hangerLineIdBoolean
                || !biweeklyInstructFormSortListBoolean
                || !productInstructFormIdBoolean
                || !plantDateListBoolean) {
            throw new ServiceException("传入时间区间、部门数据、保存时间、顺序号数据、工作指令单都不能为空");
        }
    }

    /**
     * 双周计划主页预览
     *
     * @param queryDto
     * @return
     */
    @Override
    public ObjectNode homepagePreview(BiweeklyPlanQueryDto queryDto) {

        //查询预览
        return queryPreview(queryDto);
    }


    /**
     * 导出主页预览
     *
     * @param queryDto
     * @param response
     */
    @Override
    public void exportPreview(BiweeklyPlanQueryDto queryDto, HttpServletResponse response) {
        //导出主页预览
        export(queryDto, response);
    }

    /**
     * 查询行模型代码
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    @Override
    public List<String> queryLineModelCode(BiweeklyPlanQueryDto queryDto) {


        if (queryDto.getPlantEndTimeList() == null || queryDto.getPlantEndTimeList().size() != 2) {
            //默认当前时间和往后延伸14天
            LocalDate startDate = LocalDate.now();
            LocalDate endDate = startDate.plusDays(14);
            List<LocalDate> plantEndTimeList = Arrays.asList(startDate, endDate);
            queryDto.setPlantEndTimeList(plantEndTimeList);
        }
        //前端不好处理，后端反查一下
        if (StrUtil.isBlank(queryDto.getProductBiweeklyPlanId())) {
            BiweeklyPlan biweeklyPlan = biweeklyPlanBiz.queryByModel(BiweeklyPlanQueryDto.builder().deptId(queryDto.getDeptId()).build());
            if (ObjectUtil.isNotEmpty(biweeklyPlan)) {
                queryDto.setProductBiweeklyPlanId(biweeklyPlan.getId());
            }
        }


        BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder()
                .eqProductBiweeklyPlanId(queryDto.getProductBiweeklyPlanId())
                .modelCode(queryDto.getModelCode())
                .serialNumber(queryDto.getSerialNumber())
                .startPlantTime(queryDto.getPlantEndTimeList().get(0))
                .endPlantTime(queryDto.getPlantEndTimeList().get(1))
                .build();
        //先按照时间、顺序号排序
        itemQueryDto.setSortColumn("+plantTime,+serialNumber");

        //按照主数据进行分组
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return null;
        }


        return biweeklyPlanItems.stream().map(BiweeklyPlanItem::getModelCode).distinct().toList();
    }


    /**
     * 查询推送预警
     *
     * @return
     */
    @Override
    public Boolean queryPushMessage(BiweeklyPlanQueryDto queryDto) {
        List<LocalDate> plantEndTimeList = queryDto.getPlantEndTimeList();
        if (CollUtil.isEmpty(plantEndTimeList)) {
            throw new ServiceException("时间区间未选择");
        }


        LocalDate startPlantTime = plantEndTimeList.get(0);
        LocalDate endPlantTime = plantEndTimeList.get(1);
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(BiweeklyPlanDateQueryDto.builder().startPlantTime(startPlantTime).endPlantTime(endPlantTime).build());
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().startPlantTime(startPlantTime).endPlantTime(endPlantTime).build());
        if (CollUtil.isEmpty(biweeklyPlanItems) || CollUtil.isEmpty(biweeklyPlanDates)) {
            throw new ServiceException("当前时间段内无双周计划");
        }

        messagePushServce.pushMessage(startPlantTime + "至" + endPlantTime + ",双周计划已生成，请查阅", List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName()), "双周计划预警", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));

        // 推送成功后 保存当前双周计划预排数据快照 用于在pc端展示
        pushSnapshotData(biweeklyPlanItems, biweeklyPlanDates);

        //双周计划在点击确认并推送后，检查双周计划的对应款的业务板块是否包含海外业务并且加工方案未生成，系统自动推送邮件+智行安踏信息给到角色为CI专员/CI经理人员进行消息提示。
        List<String> modelIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getModelId).distinct().toList();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).businessPieceName("海外业务").build());
        if (CollUtil.isNotEmpty(models)) {

            List<String> modelCodeList = models.stream().map(Model::getModelCode).distinct().toList();
            JSON.toJSONString(modelCodeList);
            messagePushServce.pushMessage(JSON.toJSONString(modelCodeList) + "款双周计划已生成，请及时安排加工方案", List.of(RoleEnum.CIZY.getName(), RoleEnum.CIJLRY.getName()), "外单加工方案预警", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
        }


        return true;
    }

    /**
     * 推送快照数据
     *
     * @param biweeklyPlanItems 双周计划项目
     * @param biweeklyPlanDates 双周计划日期
     * @author lifuhao
     * @date 2025/03/16 15:17:13
     */
    private void pushSnapshotData(List<BiweeklyPlanItem> biweeklyPlanItems, List<BiweeklyPlanDate> biweeklyPlanDates) {
        List<BiweeklyPlanItemSnapshot> biweeklyPlanItemSnapshotList = new ArrayList<>();
        for (BiweeklyPlanItem biweeklyPlanItem : biweeklyPlanItems) {
            BiweeklyPlanItemSnapshot biweeklyPlanItemSnapshot = new BiweeklyPlanItemSnapshot();
            biweeklyPlanItemSnapshot.setId(IdUtil.getSnowflakeNextIdStr());
            BeanUtils.copyProperties(biweeklyPlanItem, biweeklyPlanItemSnapshot);
            biweeklyPlanItemSnapshotList.add(biweeklyPlanItemSnapshot);
        }

        List<BiweeklyPlanDateSnapshot> biweeklyPlanDateSnapshotList = new ArrayList<>();
        for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {
            BiweeklyPlanDateSnapshot biweeklyPlanDateSnapshot = new BiweeklyPlanDateSnapshot();
            biweeklyPlanDateSnapshot.setId(IdUtil.getSnowflakeNextIdStr());
            BeanUtils.copyProperties(biweeklyPlanDate, biweeklyPlanDateSnapshot);
            biweeklyPlanDateSnapshotList.add(biweeklyPlanDateSnapshot);
        }

        // 先删除之前的快照数据
        List<BiweeklyPlanItemSnapshot> biweeklyPlanItemSnapshots = biweeklyPlanItemSnapshotBiz.queryList(BiweeklyPlanItemSnapshotQueryDto.builder().build());
        List<BiweeklyPlanDateSnapshot> biweeklyPlanDateSnapshots = biweeklyPlanDateSnapshotBiz.queryList(BiweeklyPlanDateSnapshotQueryDto.builder().build());
        if (CollUtil.isNotEmpty(biweeklyPlanItemSnapshots)){
            biweeklyPlanItemSnapshotBiz.batchDelete(biweeklyPlanItemSnapshots.stream().map(BiweeklyPlanItemSnapshot::getId).toList());
        }
        if (CollUtil.isNotEmpty(biweeklyPlanDateSnapshots)){
            biweeklyPlanDateSnapshotBiz.batchDelete(biweeklyPlanDateSnapshots.stream().map(BiweeklyPlanDateSnapshot::getId).toList());
        }

        // 保存快照数据
        if (CollUtil.isNotEmpty(biweeklyPlanItemSnapshotList)){
            biweeklyPlanItemSnapshotBiz.saveBatch(biweeklyPlanItemSnapshotList);
        }
        if (CollUtil.isNotEmpty(biweeklyPlanDateSnapshotList)){
            biweeklyPlanDateSnapshotBiz.saveBatch(biweeklyPlanDateSnapshotList);
        }
    }

    /**
     * 更具产线查询绑定班组
     *
     * @param hangerLineId
     * @return
     */
    @Override
    public JSONArray queryLineDeptLsit(String hangerLineId) {

        List<LineDeptViewDto> lineDeptViewDtos = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineId(hangerLineId).build());

        JSONArray jsonArray = new JSONArray();
        if (CollUtil.isNotEmpty(lineDeptViewDtos)) {
            lineDeptViewDtos.forEach(f -> {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("deptId", f.getDeptId());
                jsonObject.put("deptName", f.getDeptName());
                jsonArray.add(jsonObject);
            });
        }
        return jsonArray;
    }

    @Override
    public String initializationOfInterface() {

        // 获取所有班组信息
//        Map<String, AccountDeptViewDto> accountDeptViewDtoMap = new HashMap<>();
//        List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().parentIdList(Arrays.asList("1717896239581278209", "1717896239413506049", "1728669802779607042")).build());
//        if (CollUtil.isNotEmpty(accountDeptViewDtoList)) {
//            accountDeptViewDtoMap = accountDeptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity(), (k1, k2) -> k2));
//        }

        Map<String, HangerLineViewDto> hangerLineViewDtoMap = new HashMap<>();
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            hangerLineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
        }

        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().build());
        for (BiweeklyPlan biweeklyPlan : biweeklyPlans) {
            if (hangerLineViewDtoMap.containsKey(biweeklyPlan.getHangerLineId())){
                HangerLineViewDto hangerLineViewDto = hangerLineViewDtoMap.get(biweeklyPlan.getHangerLineId());
                if (hangerLineViewDto.getDeptId().contains(",")){
                    String deptId = hangerLineViewDto.getDeptId().split(",")[0];
                    String deptName = hangerLineViewDto.getDeptName().split(",")[0];
                    biweeklyPlan.setDeptId(deptId);
                    biweeklyPlan.setDeptName(deptName);
                }else {
                    biweeklyPlan.setDeptId(hangerLineViewDto.getDeptId());
                    biweeklyPlan.setDeptName(hangerLineViewDto.getDeptName());
                }
            }
        }
        biweeklyPlanBiz.updateBatchById(biweeklyPlans);


        return "操作成功";
    }

    /**
     * 导出预览
     *
     * @param queryDto
     * @param response
     */
    private void export(BiweeklyPlanQueryDto queryDto, HttpServletResponse response) {

        List<AccountDeptViewDto> accountDeptViewDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(queryDto.getDeptIdList())) {
            accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(queryDto.getDeptIdList()).build());
        } else {
            accountDeptViewDtoList = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        }
        List<String> deptIdList = accountDeptViewDtoList.stream().map(AccountDeptViewDto::getId).toList();

        // 获取吊挂产线信息
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtos();

        //查询上班班组上班日期
        CalendarSettingDeptQueryDto deptQueryDto = CalendarSettingDeptQueryDto.builder().build();
        deptQueryDto.setAccountDeptIdList(deptIdList);
        deptQueryDto.setDeptWorkDateInterval(queryDto.getPlantEndTimeList());
        List<LocalDate> localDateList = calendarSettingDeptService.filterDeptCalendar(deptQueryDto);
        //过滤日历日期
        if (CollUtil.isEmpty(localDateList)) {
            throw new ServiceException("所选区间在日历设置中未设置");
        }

        //日期格式化
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern(CommonDateUtils.MM_DD);
        //导出获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        ExcelExportEntity exportEntity = new ExcelExportEntity("科室", "department");
        exportEntity.setMergeVertical(true);
        headList.add(exportEntity);
        exportEntity = new ExcelExportEntity("部门", "workTeam");
        exportEntity.setMergeVertical(true);
        headList.add(exportEntity);
        exportEntity = new ExcelExportEntity("日期", "date");
        exportEntity.setWidth(14);
        headList.add(exportEntity);
        for (LocalDate localDate : localDateList) {
            String date = localDate.format(dtf);
            exportEntity = new ExcelExportEntity(date, date);
            exportEntity.setWidth(14);
            headList.add(exportEntity);
        }

        BiweeklyPlanQueryDto planQueryDto = BiweeklyPlanQueryDto.builder().build();
        planQueryDto.setDeptIdList(deptIdList);
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(planQueryDto);
        if (CollUtil.isEmpty(biweeklyPlans)) {
            return;
        }
        //查询班组信息
        Map<String, BiweeklyPlan> lineIdAndBiweeklyPlanMap = new HashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
        //查询双周计划明细
        if (CollUtil.isNotEmpty(biweeklyPlans)) {
            lineIdAndBiweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));
            List<String> biweeklyPlanIdList = biweeklyPlans.stream().map(BiweeklyPlan::getId).toList();
            BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            if (StrUtil.isNotBlank(queryDto.getModelCode())) {
                itemQueryDto.setModelCode(queryDto.getModelCode());
            }
            //先按照时间、顺序号排序
            itemQueryDto.setSortColumn("+plantTime,+serialNumber");

            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
            biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItem(biweeklyPlanItems, biweeklyPlanDateIdGroupItem);

            BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            //先按照时间、顺序号排序
            planDateQueryDto.setSortColumn("+plantTime");
            initPlantTimeListParam(queryDto, planDateQueryDto);
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
            if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
                biweeklyPlanIdGroupDate = biweeklyPlanDates.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
            }

        }

        List<Map<String, Object>> datas = new ArrayList<>();
        // 处理部门数据
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtoList) {
            HangerLineViewDto hangerLineViewDto = new HangerLineViewDto();
            if (hangerLineViewDtoMap.containsKey(accountDeptViewDto.getId())) {
                hangerLineViewDto = hangerLineViewDtoMap.get(accountDeptViewDto.getId());
            }


            //先填充对应的尺码类型
            List<Map<String, Object>> datasLine = new LinkedList<>();
            List<Map<String, Object>> datasItem = new LinkedList<>();

            //产线对应的日期数据
            Map<String, Object> weekNode = new HashMap<>();
            weekNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            weekNode.put("date", "");
            datasItem.add(weekNode);


            //款号-颜色比对
            Map<String, Object> articleNoNode = new HashMap<>();
            articleNoNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            articleNoNode.put("workTeam", accountDeptViewDto.getName());
            articleNoNode.put("date", "款号-颜色");
            datasItem.add(articleNoNode);


            //尺码-顺序
            Map<String, Object> measureNode = new HashMap<>();
            measureNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            measureNode.put("workTeam", accountDeptViewDto.getName());
            measureNode.put("date", "尺码-顺序");
            datasItem.add(measureNode);

            //目标产量
            Map<String, Object> targetNode = new HashMap<>();
            targetNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            targetNode.put("workTeam", accountDeptViewDto.getName());
            targetNode.put("date", "目标产量");
            datasItem.add(targetNode);

            Map<String, Object> blankNode = new HashMap<>();
            blankNode.put("department", hangerLineViewDto.getDepartmentCodeName());
            blankNode.put("date", "");
            datasItem.add(blankNode);
            datas.addAll(datasItem);


            //查询双周数据
            BiweeklyPlan biweeklyPlan = lineIdAndBiweeklyPlanMap.get(accountDeptViewDto.getId());
            if (checkBiweeklyPlan(biweeklyPlan)) {
                continue;
            }
            //查询日期数据
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanIdGroupDate.get(biweeklyPlan.getId());
            if (checkBiweeklyPlanDates(biweeklyPlanDates)) {
                continue;
            }

            Map<String, List<BiweeklyPlanDate>> planDateMap = biweeklyPlanDates.stream().filter(s -> StrUtil.isNotBlank(s.getDeptId())).collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getPlantTime()));
            //遍历处理当前日期下面的数据
            initCurrentDateInfo(localDateList, weekNode, dtf, planDateMap, targetNode, biweeklyPlanDateIdGroupItem, articleNoNode, measureNode, accountDeptViewDto.getId());

        }
        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            Sheet sheet = workbook.sheetIterator().next();
            //所有行设置自适应行高
            Iterator<Row> it = sheet.rowIterator();
            while (it.hasNext()) {
                Row row = it.next();
                row.setHeight((short) -1);
                CellStyle cellStyle = workbook.createCellStyle();
                cellStyle.setWrapText(true);
                row.setRowStyle(cellStyle);
            }


            // 设置响应头
            String fileName = "双周生产计划表" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            throw new ServiceException("导出文件异常");
        }
    }

    /**
     * 初始化当前日期信息
     *
     * @param localDateList               本地日期列表
     * @param weekNode                    周节点
     * @param dtf                         dtf
     * @param planDateMap                 计划日期图
     * @param targetNode                  目标节点
     * @param biweeklyPlanDateIdGroupItem 周计划日期id组项目
     * @param articleNoNode               文章无节点
     * @param measureNode                 测量节点
     */
    private void initCurrentDateInfo(List<LocalDate> localDateList, Map<String, Object> weekNode, DateTimeFormatter dtf, Map<String, List<BiweeklyPlanDate>> planDateMap, Map<String, Object> targetNode, LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem, Map<String, Object> articleNoNode, Map<String, Object> measureNode,String deptId) {
        for (LocalDate localDate : localDateList) {
            //日期
            weekNode.put(localDate.format(dtf), WeekEnum.getCodeNameByCode(localDate.getDayOfWeek().getValue()));

            //日期数据
            BiweeklyPlanDate biweeklyPlanDate = new BiweeklyPlanDate();
            if (planDateMap.containsKey(deptId+"-"+localDate)){
                biweeklyPlanDate = planDateMap.get(deptId+"-"+localDate).get(0);
            }
            if (ObjectUtil.isEmpty(biweeklyPlanDate)) {
                continue;
            }

            //目标产量
            targetNode.put(localDate.format(dtf), biweeklyPlanDate.getTargetNumber());
            // 空格分开
//            targetNode.put(localDate.format(dtf), "");

            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanDateIdGroupItem.get(biweeklyPlanDate.getId());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                continue;
            }
            //款号颜色并换行处理
            articleNoNode.put(localDate.format(dtf), biweeklyPlanItems.stream().map(m -> m.getModelCode() + m.getColour()).distinct().collect(Collectors.joining(System.lineSeparator())));
            //尺码-顺序
            measureNode.put(localDate.format(dtf), biweeklyPlanItems.stream().map(m -> m.getSerialNumber() + "/" + m.getMeasures() + "-" + m.getNumber()).collect(Collectors.joining(System.lineSeparator())));
        }
    }


    private void initCurrentDateInfoSnapshot(List<LocalDate> localDateList, Map<String, Object> weekNode, DateTimeFormatter dtf, Map<String, List<BiweeklyPlanDateSnapshot>> planDateMap, Map<String, Object> targetNode, LinkedHashMap<String, List<BiweeklyPlanItemSnapshot>> biweeklyPlanDateIdGroupItem, Map<String, Object> articleNoNode, Map<String, Object> measureNode,String deptId) {
        for (LocalDate localDate : localDateList) {
            //日期
            weekNode.put(localDate.format(dtf), WeekEnum.getCodeNameByCode(localDate.getDayOfWeek().getValue()));

            //日期数据
            BiweeklyPlanDateSnapshot biweeklyPlanDate = new BiweeklyPlanDateSnapshot();
            if (planDateMap.containsKey(deptId+"-"+localDate)){
                biweeklyPlanDate = planDateMap.get(deptId+"-"+localDate).get(0);
            }
            if (ObjectUtil.isEmpty(biweeklyPlanDate)) {
                continue;
            }

            //目标产量
            targetNode.put(localDate.format(dtf), biweeklyPlanDate.getTargetNumber());

            List<BiweeklyPlanItemSnapshot> biweeklyPlanItems = biweeklyPlanDateIdGroupItem.get(biweeklyPlanDate.getId());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                continue;
            }
            //款号颜色并换行处理
            articleNoNode.put(localDate.format(dtf), biweeklyPlanItems.stream().map(m -> m.getModelCode() + m.getColour()).distinct().collect(Collectors.joining(System.lineSeparator())));
            //尺码-顺序
            measureNode.put(localDate.format(dtf), biweeklyPlanItems.stream().map(m -> m.getSerialNumber() + "/" + m.getMeasures() + "-" + m.getNumber()).collect(Collectors.joining(System.lineSeparator())));
        }
    }

    /**
     * 检查双周计划日期
     *
     * @param biweeklyPlanDates 双周计划日期
     * @return boolean
     */
    private boolean checkBiweeklyPlanDates(List<BiweeklyPlanDate> biweeklyPlanDates) {
        if (CollUtil.isEmpty(biweeklyPlanDates)) {
            return true;
        }
        return false;
    }

    /**
     * 检查双周计划
     *
     * @param biweeklyPlan 双周计划
     * @return boolean
     */
    private boolean checkBiweeklyPlan(BiweeklyPlan biweeklyPlan) {
        if (ObjectUtil.isEmpty(biweeklyPlan)) {
            return true;
        }
        return false;
    }

    /**
     * 获取导出行id列表
     *
     * @param queryDto   查询dto
     * @param lineIdList 行id列表
     * @return {@link List }<{@link String }>
     */
    private List<String> getExportLIneIdList(BiweeklyPlanQueryDto queryDto, List<String> lineIdList) {
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().eqModelCode(queryDto.getModelCode()).hangerLineIdList(lineIdList).build());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                return null;
            }
            lineIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getHangerLineId).distinct().toList();
        }
        return lineIdList;
    }

    /**
     * init导出查询参数
     *
     * @param queryDto     查询dto
     * @param lineQueryDto 行查询dto
     */
    private void initExportQueryParam(BiweeklyPlanQueryDto queryDto, HangerLineQueryDto lineQueryDto) {
        if (StrUtil.isNotBlank(queryDto.getHangerLineId())) {
            lineQueryDto.setId(queryDto.getHangerLineId());
        }
        if (CollUtil.isNotEmpty(queryDto.getHangerLineIdList())) {
            lineQueryDto.setIdList(queryDto.getHangerLineIdList());
        }
    }


    /**
     * 双周计划主页预览
     *
     * @param queryDto
     * @return
     */
    private ObjectNode queryPreview(BiweeklyPlanQueryDto queryDto) {
//        List<HangerLineViewDto> hangerLineViewDtos = getHangerLineViewDtos(queryDto);

        // 获取符合条件所有部门数据 （方法中写死)
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        if (CollUtil.isEmpty(accountDeptViewDtos)) {
            throw new ServiceException("获取部门信息失败");
        }
        // 获取吊挂产线信息
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = getHangerLineViewDtos();


        if (CollUtil.isEmpty(queryDto.getDeptIdList())) {
            queryDto.setDeptIdList(accountDeptViewDtos.stream().map(AccountDeptViewDto::getId).distinct().toList());
        }

        // 获取班组数据
        Map<String, AccountDeptViewDto> accountDeptViewDtoMap = new HashMap<>();
        List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountDeptViewDtoList)) {
            accountDeptViewDtoMap = accountDeptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity(), (k1, k2) -> k2));
        }

        //查询上班班组上班日期
        CalendarSettingDeptQueryDto deptQueryDto = CalendarSettingDeptQueryDto.builder().build();
//        deptQueryDto.setAccountDeptIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList());
        deptQueryDto.setAccountDeptIdList(queryDto.getDeptIdList());
        deptQueryDto.setDeptWorkDateInterval(queryDto.getPlantEndTimeList());
        List<LocalDate> localDateList = calendarSettingDeptService.filterDeptCalendar(deptQueryDto);
        //过滤日历日期
        if (CollUtil.isEmpty(localDateList)) {
            throw new ServiceException("所选区间在日历设置中未设置");
        }

        //日期格式化
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern(CommonDateUtils.MM_DD);

        //组装表头数据
        List<ObjectNode> columnsArray = new ArrayList<>(3 + localDateList.size());
        ObjectNode columns = JsonUtils.createJson();
        columns.put("dataIndex", "department");
        columns.put("title", "科室");
        columns.put("width", 80);
        columnsArray.add(columns);
//        columns = JsonUtils.createJson();
//        columns.put("dataIndex", "workTeam");
//        columns.put("title", "产线");
//        columns.put("width", 80);
//        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "deptName");
        columns.put("title", "班组");
        columns.put("width", 80);
        columnsArray.add(columns);
        columns = JsonUtils.createJson();
        columns.put("dataIndex", "date");
        columns.put("title", "日期");
        columns.put("width", 80);
        columnsArray.add(columns);
        //日期
        for (LocalDate localDate : localDateList) {
            columns = JsonUtils.createJson();
            String dateTimeKey = localDate.format(dtf);
            columns.put("dataIndex", dateTimeKey);
            columns.put("title", dateTimeKey);
            columnsArray.add(columns);
        }

        //数据源填充

        //查询班组、计划、按照计划查询日期对应的数据

        //查询计划数

        //默认展示最新的产线数据
//        List<String> lineIdList = initIdList(queryDto, hangerLineViewDtos);
//        if (lineIdList == null) {
//            return null;
//        }
        BiweeklyPlanQueryDto planQueryDto = BiweeklyPlanQueryDto.builder().build();
        planQueryDto.setDeptIdList(accountDeptViewDtos.stream().map(AccountDeptViewDto::getId).distinct().toList());
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(planQueryDto);
        if (CollUtil.isEmpty(biweeklyPlans)) {
            return null;
        }
        //查询班组信息


        Map<String, BiweeklyPlan> lineIdAndBiweeklyPlanMap = new HashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem = new LinkedHashMap<>();
//        LinkedHashMap<String, Set<String>> lineIdGroupDeptList = new LinkedHashMap<>();
        LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate = new LinkedHashMap<>();
        //查询双周计划明细
        if (CollUtil.isNotEmpty(biweeklyPlans)) {
            lineIdAndBiweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getDeptId, Function.identity(), (k1, k2) -> k2));
            List<String> biweeklyPlanIdList = biweeklyPlans.stream().map(BiweeklyPlan::getId).toList();
            BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            if (StrUtil.isNotBlank(queryDto.getModelCode())) {
                itemQueryDto.setModelCode(queryDto.getModelCode());
            }
            //先按照时间、顺序号排序
            itemQueryDto.setSortColumn("+plantTime,+serialNumber");

            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
            biweeklyPlanDateIdGroupItem = sortBiweeklyPlanItem(biweeklyPlanItems, biweeklyPlanDateIdGroupItem);
//            getDeptSet(lineIdGroupDeptList, biweeklyPlanItems);

            BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanIdList(biweeklyPlanIdList).build();
            //先按照时间、顺序号排序
            planDateQueryDto.setSortColumn("+plantTime");
            initPlantTimeListParam(queryDto, planDateQueryDto);
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(planDateQueryDto);
            if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
                biweeklyPlanIdGroupDate = biweeklyPlanDates.stream().collect(Collectors.groupingBy(BiweeklyPlanDate::getProductBiweeklyPlanId, LinkedHashMap::new, Collectors.toList()));
            }

        }


        ArrayNode lineNodeList = JsonUtils.createArrayJson();
        //处理产线数据
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtos) {
            //查询对应的没有，不做返回
//            if (!lineIdList.contains(hangerLineViewDto.getId())) {
//                continue;
//            }

//            Set<String> deptIdList = lineIdGroupDeptList.get(hangerLineViewDto.getId());
//            if (CollUtil.isEmpty(deptIdList)) {
//                continue;
//            }


            String department = hangerLineViewDtoMap.containsKey(accountDeptViewDto.getId()) ? hangerLineViewDtoMap.get(accountDeptViewDto.getId()).getDepartmentCodeName() : "无";
            //产线对应的日期数据
            ObjectNode weekNode = JsonUtils.createJson();
            weekNode.put("department", department);
//            单元格不可控，根据班组有几个来判断
            weekNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 4));
            weekNode.put("deptName", "");
            weekNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 1));
//            weekNode.put("workTeam", hangerLineViewDto.getLineName());
//            //单元格不可控，根据班组有几个来判断
//            weekNode.putPOJO("workTeam_cellconfig", JsonUtils.createJson().put("rowSpan", 1 + (deptIdList.size() * 3)));
            weekNode.put("date", "");
            lineNodeList.add(weekNode);


            //目标产量
//            ObjectNode targetNode = JsonUtils.createJson();
//            targetNode.put("department", hangerLineViewDto.getDepartmentCodeName());
//            targetNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
//            targetNode.put("workTeam", hangerLineViewDto.getLineName());
//            targetNode.putPOJO("workTeam_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
//            targetNode.put("date", "");
//            targetNode.put("deptName", "");
//            targetNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 1));
//            lineNodeList.add(targetNode);


//            for (String detpId : deptIdList) {
//                if (!accountDeptViewDtoMap.containsKey(detpId)){
//                    continue;
//                }
//                String deptName = accountDeptViewDtoMap.get(detpId).getName();

            //款号-颜色比对
            ObjectNode articleNoNode = JsonUtils.createJson();
            articleNoNode.put("department", department);
            articleNoNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
//                articleNoNode.put("workTeam", hangerLineViewDto.getLineName());
//                articleNoNode.putPOJO("workTeam_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            articleNoNode.put("date", "款号-颜色");
            articleNoNode.put("deptName", accountDeptViewDto.getName());
            articleNoNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 3));
            lineNodeList.add(articleNoNode);

            //尺码-顺序
            ObjectNode measureNode = JsonUtils.createJson();
            measureNode.put("department", department);
            measureNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
//                measureNode.put("workTeam", hangerLineViewDto.getLineName());
//                measureNode.putPOJO("workTeam_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            measureNode.put("date", "尺码-顺序");
            measureNode.put("deptName", accountDeptViewDto.getName());
            measureNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            lineNodeList.add(measureNode);


            //目标产量
            ObjectNode targetNoNode = JsonUtils.createJson();
            targetNoNode.put("department", department);
            targetNoNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
//                targetNoNode.put("workTeam", hangerLineViewDto.getLineName());
//                targetNoNode.putPOJO("workTeam_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            targetNoNode.put("date", "目标产量");
            targetNoNode.put("deptName", accountDeptViewDto.getName());
            targetNoNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            lineNodeList.add(targetNoNode);

            //目标产量
            ObjectNode blankNoNode = JsonUtils.createJson();
            blankNoNode.put("department", "");
            blankNoNode.putPOJO("department_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            blankNoNode.put("date", "");
            blankNoNode.put("deptName","");
            blankNoNode.putPOJO("deptName_cellconfig", JsonUtils.createJson().put("rowSpan", 0));
            lineNodeList.add(blankNoNode);


            //查询双周数据
            BiweeklyPlan biweeklyPlan = lineIdAndBiweeklyPlanMap.get(accountDeptViewDto.getId());
            if (checkBiweeklyPlan(biweeklyPlan)) {
                continue;
            }
            //查询日期数据
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanIdGroupDate.get(biweeklyPlan.getId());
            if (CollUtil.isEmpty(biweeklyPlanDates)) {
                continue;
            }

            Map<String, List<BiweeklyPlanDate>> planDateMap = biweeklyPlanDates.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getPlantTime()));

//                Map<LocalDate, BiweeklyPlanDate> planDateMap = biweeklyPlanDates.stream().collect(Collectors.toMap(BiweeklyPlanDate::getPlantTime, Function.identity(), (v1, v2) -> v1));

            //遍历处理当前日期下面的数据
            doCurrentDateInfo(accountDeptViewDto.getId(), localDateList, weekNode, dtf, planDateMap, targetNoNode, biweeklyPlanDateIdGroupItem, articleNoNode, measureNode,blankNoNode);

//            }
//            lineNodeList.add(JsonUtils.createJson().putPOJO("", JsonUtils.createJson().put("colSpan", 16)));
        }


        //返回数据
        return JsonUtils.createJson().putPOJO("columns", columnsArray).putPOJO("dataSource", lineNodeList);
    }

    /**
     * 获取吊挂产线 key:deptId value:HangerLineViewDto
     *
     * @return {@link List }<{@link HangerLineViewDto }>
     * @author lifuhao
     * @date 2025/02/17 20:38:35
     */
    private Map<String, HangerLineViewDto> getHangerLineViewDtos() {
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = new HashMap<>();
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            for (HangerLineViewDto hangerLineViewDto : hangerLineViewDtos) {
                if (hangerLineViewDto.getDeptId().contains(",")){
                    String[] deptIds = hangerLineViewDto.getDeptId().split(",");
                    for (String deptId : deptIds) {
                        if (!hangerLineViewDtoMap.containsKey(hangerLineViewDto.getDeptId())){
                            hangerLineViewDtoMap.put(deptId, hangerLineViewDto);
                        }
                    }
                }else {
                    if (!hangerLineViewDtoMap.containsKey(hangerLineViewDto.getDeptId())){
                        hangerLineViewDtoMap.put(hangerLineViewDto.getDeptId(), hangerLineViewDto);
                    }
                }
            }
        }
        return hangerLineViewDtoMap;
    }

    private List<HangerLineViewDto> getHangerLineViewDtos(BiweeklyPlanQueryDto queryDto) {
        if (CollUtil.isEmpty(queryDto.getPlantEndTimeList()) || queryDto.getPlantEndTimeList().size() != 2) {
            throw new ServiceException("时间查询异常");
        }

        //查询计划数
        HangerLineQueryDto lineQueryDto = HangerLineQueryDto.builder().build();
        lineQueryDto.setLineStatus(Boolean.TRUE);
        lineQueryDto.setDisplayFlag(Boolean.TRUE);
        lineQueryDto.setSortColumn("+lineCode");
        //组别查询条件
        if (StrUtil.isNotBlank(queryDto.getHangerLineId())) {
            lineQueryDto.setId(queryDto.getHangerLineId());
        }
        //组别查询条件
        initExportQueryParam(queryDto, lineQueryDto);
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(lineQueryDto);

        if (CollUtil.isEmpty(hangerLineViewDtos)) {
            //没有产线数据
            throw new ServiceException("没有产线班组数据");
        }
        return hangerLineViewDtos;
    }

    private List<String> initIdList(BiweeklyPlanQueryDto queryDto, List<HangerLineViewDto> hangerLineViewDtos) {
        List<String> lineIdList = hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList();
        //如果款号 那就找计划明细表数据
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().eqModelCode(queryDto.getModelCode()).hangerLineIdList(lineIdList).build());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                return null;
            }
            lineIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getHangerLineId).distinct().toList();
        }
        return lineIdList;
    }

    /**
     * 获取当前日期信息 推送快照数据
     *
     * @param deptId                    部门名称
     * @param localDateList               本地日期列表
     * @param weekNode                    周节点
     * @param dtf                         dtf
     * @param planDateMap                 计划日期图
     * @param targetNode                  目标节点
     * @param biweeklyPlanDateIdGroupItem 周计划日期id组项目
     * @param articleNoNode               文章无节点
     * @param measureNode                 测量节点
     */
    private void doCurrentDateSnapshotsInfo(String deptId, List<LocalDate> localDateList, ObjectNode weekNode, DateTimeFormatter dtf, Map<String, List<BiweeklyPlanDateSnapshot>> planDateMap, ObjectNode targetNode, LinkedHashMap<String, List<BiweeklyPlanItemSnapshot>> biweeklyPlanDateIdGroupItem, ObjectNode articleNoNode, ObjectNode measureNode) {
        for (LocalDate localDate : localDateList) {
            //日期
            weekNode.put(localDate.format(dtf), WeekEnum.getCodeNameByCode(localDate.getDayOfWeek().getValue()));

            //日期数据
            List<BiweeklyPlanDateSnapshot> biweeklyPlanDates = planDateMap.get(deptId + "-" + localDate);
            if (ObjectUtil.isEmpty(biweeklyPlanDates)) {
                continue;
            }
            BiweeklyPlanDateSnapshot biweeklyPlanDateSnapshot = biweeklyPlanDates.get(0);
            //目标产量
            targetNode.put(localDate.format(dtf), biweeklyPlanDateSnapshot.getTargetNumber());

            List<BiweeklyPlanItemSnapshot> biweeklyPlanItems = biweeklyPlanDateIdGroupItem.get(biweeklyPlanDateSnapshot.getId());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                continue;
            }

            //款号颜色
            articleNoNode.putPOJO(localDate.format(dtf), biweeklyPlanItems.stream().filter(f -> f.getDeptId().equals(deptId)).map(m -> m.getModelCode() + m.getColour()).distinct().toList());
            //尺码-顺序
            measureNode.putPOJO(localDate.format(dtf), biweeklyPlanItems.stream().filter(f -> f.getDeptId().equals(deptId)).map(m -> m.getSerialNumber() + "/" + m.getMeasures() + "-" + m.getNumber()).toList());
        }
    }


    /**
     * 获取当前日期信息
     *
     * @param deptId                    部门名称
     * @param localDateList               本地日期列表
     * @param weekNode                    周节点
     * @param dtf                         dtf
     * @param planDateMap                 计划日期图
     * @param targetNode                  目标节点
     * @param biweeklyPlanDateIdGroupItem 周计划日期id组项目
     * @param articleNoNode               文章无节点
     * @param measureNode                 测量节点
     */
    private void doCurrentDateInfo(String deptId, List<LocalDate> localDateList, ObjectNode weekNode, DateTimeFormatter dtf, Map<String, List<BiweeklyPlanDate>> planDateMap, ObjectNode targetNode, LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem, ObjectNode articleNoNode, ObjectNode measureNode,ObjectNode blankNoNode) {
        for (LocalDate localDate : localDateList) {
            //日期
            weekNode.put(localDate.format(dtf), WeekEnum.getCodeNameByCode(localDate.getDayOfWeek().getValue()));

            //日期数据
            List<BiweeklyPlanDate> biweeklyPlanDates = planDateMap.get(deptId + "-" + localDate);
            if (ObjectUtil.isEmpty(biweeklyPlanDates)) {
                continue;
            }
            BiweeklyPlanDate biweeklyPlanDate = biweeklyPlanDates.get(0);
            //目标产量
            targetNode.put(localDate.format(dtf), biweeklyPlanDate.getTargetNumber());

//            // 空行
            blankNoNode.put(localDate.format(dtf),"");

            List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanDateIdGroupItem.get(biweeklyPlanDate.getId());
            if (CollUtil.isEmpty(biweeklyPlanItems)) {
                continue;
            }

            //款号颜色
            articleNoNode.putPOJO(localDate.format(dtf), biweeklyPlanItems.stream().filter(f -> f.getDeptId().equals(deptId)).map(m -> m.getModelCode() + m.getColour()).distinct().toList());
            //尺码-顺序
            measureNode.putPOJO(localDate.format(dtf), biweeklyPlanItems.stream().filter(f -> f.getDeptId().equals(deptId)).map(m -> m.getSerialNumber() + "/" + m.getMeasures() + "-" + m.getNumber()).toList());
        }
    }


    /**
     * 双周计划处理产数据
     * @param biweeklyPlanDateIdGroupItem
     * @param biweeklyPlanIdGroupDate
     * @param biweeklyPlan
     * @param lineNode
     */
    /**
     * 双周计划处理产数据
     *
     * @param detailStatus                查询入口状态、明细或者列表
     * @param completionStatus            完成状态
     * @param biweeklyPlanDateIdGroupItem 日期计划
     * @param biweeklyPlanIdGroupDate     日期
     * @param biweeklyPlan                主计划
     * @param lineNode
     */
    private void handleBiweeklyPlanList(boolean detailStatus, boolean completionStatus, LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem, LinkedHashMap<String, List<BiweeklyPlanDate>> biweeklyPlanIdGroupDate, BiweeklyPlan biweeklyPlan, ObjectNode lineNode) {
//        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanIdGroup.get(biweeklyPlan.getId());

        //校验双周计划日期数据数据
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanIdGroupDate.get(biweeklyPlan.getId());

        if (CollUtil.isEmpty(biweeklyPlanDates)) {
            lineNode.put("productBiweeklyPlanId", biweeklyPlan.getId());

            return;
//            throw new ServiceException("找不到对应的双周计划日期");
        }

        List<BiweeklyPlanItem> biweeklyPlanItemList = new ArrayList<>();
//        biweeklyPlanDateIdGroupItem.forEach((k,v) -> {
//            biweeklyPlanItemList.addAll(v);
//        });

        /*
        // 查询时间区间下 吊挂裁片上架单件流表数据
        LocalDateTime startDayDate = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getPlantTime).min(LocalDate::compareTo).get().atStartOfDay();
        LocalDateTime endDayDate = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getPlantTime).max(LocalDate::compareTo).get().atTime(LocalTime.MAX);
        List<HangerSingleFlowViewDto> hangerSingleFlowViewDtos = hangerSingleFlowClient.queryList(HangerSingleFlowQueryDto.builder()
                .lineId(biweeklyPlan.getHangerLineId()).startCreateTime(startDayDate).endCreateTime(endDayDate).build());
*/
        //详情过来的查询使用单件流数据（查询详情，需要判断对应的已做未排、已排未做的顺序号进行判断计算）
        Map<LocalDate, List<HangerSingleFlowViewDto>> singleFlowMap = new HashMap<>();
        //这边先注释了，等吊挂那边的其他表加起来之后，然后再查那张表，这张表先不能查
//        if (!detailStatus) {
//            LocalDateTime startDayDate = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getPlantTime).min(LocalDate::compareTo).get().atStartOfDay();
//            LocalDateTime endDayDate = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getPlantTime).max(LocalDate::compareTo).get().atTime(LocalTime.MAX);
//            List<HangerSingleFlowViewDto> hangerSingleFlowViewDtos = hangerSingleFlowClient.queryList(HangerSingleFlowQueryDto.builder()
//                    .lineId(biweeklyPlan.getHangerLineId()).startCreateTime(startDayDate).endCreateTime(endDayDate).build());
//            if (CollUtil.isNotEmpty(hangerSingleFlowViewDtos)){
//                singleFlowMap = hangerSingleFlowViewDtos.stream().collect(Collectors.groupingBy(h -> h.getCreateTime().toLocalDate(), Collectors.toList()));
//            }
//       }

        List<String> modelIdList = biweeklyPlanDateIdGroupItem.values().stream().flatMap(Collection::stream).map(BiweeklyPlanItem::getModelId).distinct().toList();
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, String> aricleNoAndSuitMap = getAricleNoAndSuitMap(modelColourGroups);


        // 根据时间进行分组

        //每个日期下面最大长度
        //所有日期最大数量
        int articleNoMaxNum = 0;
        int totalPlantNumber = 0;
        //双周日期数据处理
        ArrayNode plantTimeList = JsonUtils.createArrayJson();
        for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {

            //时间里面的数据
            ObjectNode plantTimeNode = JsonUtils.createJson();
            plantTimeNode.putPOJO("plantTime", biweeklyPlanDate.getPlantTime().toString());
            plantTimeNode.putPOJO("week", WeekEnum.getNameByCode(biweeklyPlanDate.getWeek()));
            plantTimeNode.put("productBiweeklyPlanDateId", biweeklyPlanDate.getId());
            plantTimeNode.put("targetNumber", biweeklyPlanDate.getTargetNumber());

            List<BiweeklyPlanItem> biweeklyPlanItems = getBiweeklyPlanItems(detailStatus, biweeklyPlanDateIdGroupItem, biweeklyPlanDate, plantTimeList, plantTimeNode);
            if (biweeklyPlanItems == null) {
                continue;
            }

            //如果是详情进来的数据，需要查询单件流进行比较已做、未排之类的数据，然后比对双周计划那些数据已做了
            //已完成数量
            int completeSum = 0;
            //单件流完成数据，按照款+货号形成的key组装
            Map<String, List<HangerSingleFlowViewDto>> hangerSingleFlowViewDtoMap = new HashMap<>();
            //单件流分组，按照款、货号不同分组
            LinkedHashMap<String, LinkedHashMap<String, List<HangerSingleFlowViewDto>>> modelSingleFlowMap = new LinkedHashMap<>();

            if (!detailStatus && CollUtil.isNotEmpty(singleFlowMap)) {
                // 当日所有下线完成数量
                List<HangerSingleFlowViewDto> hangerSingleFlowViewDtoList = singleFlowMap.get(biweeklyPlanDate.getPlantTime());
                if (CollUtil.isNotEmpty(hangerSingleFlowViewDtoList)) {

                    // 根据顺序号去重
                    ArrayList<HangerSingleFlowViewDto> hangerSingleFlowViewDtoArrayList = hangerSingleFlowViewDtoList.stream().collect(Collectors.collectingAndThen(
                            Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(h -> h.getModelId() + "_" +
                                    h.getArticleNo() + "_" + h.getMeasures() + "_" + h.getNextId()))), ArrayList::new
                    ));
                    completeSum = hangerSingleFlowViewDtoArrayList.stream().mapToInt(HangerSingleFlowViewDto::getNumber).sum();

                    hangerSingleFlowViewDtoMap = hangerSingleFlowViewDtoArrayList.stream().collect(Collectors.groupingBy(h -> h.getModelId() + "_" +
                            h.getArticleNo(), Collectors.toList()));

                    modelSingleFlowMap = hangerSingleFlowViewDtoArrayList.stream().collect(Collectors.groupingBy(HangerSingleFlowViewDto::getModelId,
                            LinkedHashMap::new, Collectors.groupingBy(HangerSingleFlowViewDto::getArticleNo, LinkedHashMap::new, Collectors.toList())));
                }
            }


            int dataNumberSum = biweeklyPlanItems.stream().mapToInt(BiweeklyPlanItem::getNumber).sum();
            totalPlantNumber = totalPlantNumber + dataNumberSum;
            //当日日期合计数量
            int numberSum = biweeklyPlanItems.stream().mapToInt(BiweeklyPlanItem::getNumber).sum();
            plantTimeNode.put("numberSum", numberSum);
            plantTimeNode.put("completeSum", completeSum);
            plantTimeNode.put("completeSumColor", completeSum < biweeklyPlanDate.getTargetNumber() ? "orange" : "blue");

            //每一天下面的款式数据计划  {"款式":{"货号":"列表数据"}}
            LinkedHashMap<String, LinkedHashMap<String, List<BiweeklyPlanItem>>> modelCodeGroupMap = biweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getModelId, LinkedHashMap::new, Collectors.groupingBy(BiweeklyPlanItem::getArticleNo, LinkedHashMap::new, Collectors.toList())));
            //按照款号遍历
            ArrayNode biweeklyPlanModelArticleNoList = JsonUtils.createArrayJson();
            List<String> keyList = new ArrayList<>();
            for (Map.Entry<String, LinkedHashMap<String, List<BiweeklyPlanItem>>> modelCodeEntry : modelCodeGroupMap.entrySet()) {
                //按照货号遍历
                for (Map.Entry<String, List<BiweeklyPlanItem>> articleNoEntry : modelCodeEntry.getValue().entrySet()) {
                    articleNoMaxNum = getArticleNoMaxNum(detailStatus, articleNoEntry, keyList, hangerSingleFlowViewDtoMap, aricleNoAndSuitMap, biweeklyPlanItemList, biweeklyPlanModelArticleNoList, articleNoMaxNum,biweeklyPlanDate.getPlantTime().toString());

                }
            }

            articleNoMaxNum = initDoingInfo(detailStatus, modelSingleFlowMap, keyList, biweeklyPlanModelArticleNoList, articleNoMaxNum,biweeklyPlanDate.getPlantTime().toString());


            //插入每天的货号数据
            plantTimeNode.putPOJO("biweeklyPlanModelArticleNoList", biweeklyPlanModelArticleNoList);


            plantTimeList.add(plantTimeNode);

        }


        //注: 主要给前端返回展示(会有多余的空数据) 因为前端需要填充多余的数据  ------>   最多10条,
        ArrayNode plantTimeListReturn = JsonUtils.createArrayJson();
        //编辑查询的时候不需要补齐给前端展示
        if (!completionStatus) {
            plantTimeListReturn = plantTimeList;
        } else {
            for (JsonNode jsonNode : plantTimeList) {

                handleData(jsonNode, plantTimeListReturn, articleNoMaxNum);
            }
        }

        BiweeklyPlanItem planItem = null;
        if (CollUtil.isNotEmpty(biweeklyPlanItemList)) {
            planItem = biweeklyPlanItemList.stream().max(Comparator.comparing(BiweeklyPlanItem::getPlantTime)).get();
        }


        lineNode.put("plantNumber", totalPlantNumber);
        lineNode.put("plantRefreshTime", biweeklyPlan.getPlantRefreshTime().toString());
        lineNode.put("plantStartTime", biweeklyPlan.getPlantStartTime().toString());
        lineNode.put("plantEndTime", planItem != null ? planItem.getPlantTime().toString() : "");
        lineNode.put("productBiweeklyPlanId", biweeklyPlan.getId());

        BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder().build();
        itemQueryDto.setProductBiweeklyPlanId(biweeklyPlan.getId());
        itemQueryDto.setSortColumn("-updateTime");

        BiweeklyPlanItem biweeklyPlanItem = biweeklyPlanItemBiz.queryByModel(itemQueryDto);
        if (ObjectUtil.isNotEmpty(biweeklyPlanItem)) {
            //当前时间区间,该班组最后操作排产的款式数据
            lineNode.put("instructFormId", biweeklyPlanItem.getProductInstructFormId());
            lineNode.put("styleId", biweeklyPlanItem.getModelId());
            lineNode.put("modelCode", biweeklyPlanItem.getModelCode());
        }


        lineNode.putPOJO("plantTimeList", plantTimeListReturn);

    }

    private static void handleData(JsonNode jsonNode, ArrayNode plantTimeListReturn, int articleNoMaxNum) {
        //没有数据不做处理直接空白
        boolean biweeklyPlanModelArticleNoListBoolean = jsonNode.has("biweeklyPlanModelArticleNoList");
        if (!biweeklyPlanModelArticleNoListBoolean) {
            plantTimeListReturn.add(jsonNode);
            return;
        }


        JsonNode biweeklyPlanModelArticleNoListNode = jsonNode.get("biweeklyPlanModelArticleNoList");
        // 将 JsonNode 转换为 ArrayNode
        ObjectMapper objectArticleNoMapper = new ObjectMapper();
        ArrayNode biweeklyPlanModelArticleNoList = objectArticleNoMapper.convertValue(biweeklyPlanModelArticleNoListNode, ArrayNode.class);

        ArrayNode returnArticleNoArrayJson = getJsonNodes(biweeklyPlanModelArticleNoList, articleNoMaxNum);
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode objectNode = objectMapper.convertValue(jsonNode, ObjectNode.class);
        //todo 双周计划优化  新结构
        objectNode.putPOJO("biweeklyPlanModelArticleNoList", returnArticleNoArrayJson);
        plantTimeListReturn.add(objectNode);
    }

    private static ArrayNode getJsonNodes(ArrayNode biweeklyPlanModelArticleNoList, int articleNoMaxNum) {
        ArrayNode returnArticleNoArrayJson = JsonUtils.createArrayJson();
        for (JsonNode node : biweeklyPlanModelArticleNoList) {

            JsonNode biweeklyPlanModelArticleNoItemListNode = node.get("biweeklyPlanModelArticleNoItemList");
            // 将 JsonNode 转换为 ArrayNode
            ObjectMapper objectArticleNoItemMapper = new ObjectMapper();
            ArrayNode jsonNodes = objectArticleNoItemMapper.convertValue(biweeklyPlanModelArticleNoItemListNode, ArrayNode.class);
            if (jsonNodes.size() > 10) {
                continue;
            }
            if (jsonNodes.size() < articleNoMaxNum) {
                int i = articleNoMaxNum - jsonNodes.size();
                for (int i1 = 0; i1 < i; i1++) {
                    jsonNodes.add(JsonUtils.createJson());
                }
            }

            ObjectNode objectNode = objectArticleNoItemMapper.convertValue(node, ObjectNode.class);
            objectNode.putPOJO("biweeklyPlanModelArticleNoItemList", jsonNodes);

            returnArticleNoArrayJson.add(objectNode);
        }
        return returnArticleNoArrayJson;
    }

    private int getArticleNoMaxNum(boolean detailStatus, Map.Entry<String, List<BiweeklyPlanItem>> articleNoEntry, List<String> keyList, Map<String, List<HangerSingleFlowViewDto>> hangerSingleFlowViewDtoMap, Map<String, String> aricleNoAndSuitMap, List<BiweeklyPlanItem> biweeklyPlanItemList, ArrayNode biweeklyPlanModelArticleNoList, int articleNoMaxNum,String plantTime) {
        Map<String, List<HangerSingleFlowViewDto>> nextIdMap = getNextIdMap(articleNoEntry, keyList, hangerSingleFlowViewDtoMap);

        //插入对应的颜色
        ArrayNode articleNoNodeList = JsonUtils.createArrayJson();
        //循环处理遍历数据
        AtomicInteger num = new AtomicInteger(0);

        List<String> serialNumberKeyList = new ArrayList<>();
        if (CollUtil.isNotEmpty(articleNoEntry.getValue())){
        articleNoEntry.getValue().stream().sorted(Comparator.comparing(BiweeklyPlanItem::getCreateTime)).forEach(f -> {
            String serialNumberKey = f.getMeasures() + "_" + f.getSerialNumber();
            serialNumberKeyList.add(serialNumberKey);
            ObjectNode modelItemNode = JsonUtils.createJson();
            modelItemNode.put("biweeklyPlanItemId", f.getId());

            //套装标识
            String suit = aricleNoAndSuitMap.getOrDefault(f.getArticleNo(), "");
            if (StrUtil.isNotBlank(suit)) {
                suit = "/" + suit;
            }
            String deptName = "";
            if (StrUtil.isNotBlank(f.getDeptName())) {
                deptName = "/" + f.getDeptName();
            }
            modelItemNode.put("serialNumber", f.getSerialNumber() + suit + deptName);
            modelItemNode.put("measures", f.getMeasures());
            int complete = 0;
            if (nextIdMap.containsKey(serialNumberKey)) {
                List<HangerSingleFlowViewDto> singleFlowViewDtoList = nextIdMap.get(serialNumberKey);
                if (CollUtil.isNotEmpty(singleFlowViewDtoList)) {
                    complete = singleFlowViewDtoList.get(0).getNumber();
                }
            }
            modelItemNode.put("complete", complete);
            modelItemNode.put("number", f.getNumber());
            modelItemNode.put("numberColor", "");
            modelItemNode.put("articleNo", f.getArticleNo());
            modelItemNode.put("colour", f.getColour());
            modelItemNode.put("modelCode", f.getModelCode());
            modelItemNode.put("instructFormCropSortId", f.getInstructFormCropSortId());
            modelItemNode.put("productInstructFormId", f.getProductInstructFormId());
            //状态
            modelItemNode.put("completeStatus", f.getCompleteStatus());
            putCompleteStatusInfo(f, modelItemNode);
            modelItemNode.put("deptId", f.getDeptId());
            modelItemNode.put("deptName", f.getDeptName());
            modelItemNode.put("plantTime", plantTime);
            //自增
            num.getAndIncrement();
            articleNoNodeList.add(modelItemNode);
            biweeklyPlanItemList.add(f);
        });}

        //列表数据进来不需要查询那么多数据才有
        //主要处理的是吊挂已做但是没有排产的数据
        initHangerInfo(detailStatus, nextIdMap, serialNumberKeyList, aricleNoAndSuitMap, num, articleNoNodeList);


        //款式里面的数据
        ObjectNode modelNode = JsonUtils.createJson();
        modelNode.putPOJO("biweeklyPlanModelArticleNoItemList", articleNoNodeList);
        modelNode.put("modelCode", articleNoEntry.getValue().get(0).getModelCode());
        modelNode.put("modelId", articleNoEntry.getValue().get(0).getModelId());
        modelNode.put("articleNo", articleNoEntry.getValue().get(0).getArticleNo());
        modelNode.put("colour", articleNoEntry.getValue().get(0).getColour());
        //自增

        biweeklyPlanModelArticleNoList.add(modelNode);

        //每个日期最大数量   (时间+货号)
//                    articleNoNumHashMap.put(biweeklyPlanDate.getPlantTime() + articleNoEntry.getKey(), num.get());

        //计算填充值 --> 获取当前最大的数字
        if (num.get() > articleNoMaxNum) {
            articleNoMaxNum = num.get();
        }
        return articleNoMaxNum;
    }

    private List<BiweeklyPlanItem> getBiweeklyPlanItems(boolean detailStatus, LinkedHashMap<String, List<BiweeklyPlanItem>> biweeklyPlanDateIdGroupItem, BiweeklyPlanDate biweeklyPlanDate, ArrayNode plantTimeList, ObjectNode plantTimeNode) {
        //如果编辑进来，选择后面的日期，如果历史没有维护的话，直接返回
        if (checkAfterDate(detailStatus, biweeklyPlanDate, plantTimeList, plantTimeNode)) {
            return null;
        }

        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanDateIdGroupItem.get(biweeklyPlanDate.getId());
        if (checkBiweeklyPlanItems(detailStatus, biweeklyPlanDate, biweeklyPlanItems, plantTimeNode, plantTimeList)) {
            return null;
        }
        return biweeklyPlanItems;
    }

    /**
     * init执行信息
     *
     * @param detailStatus                   详细状态
     * @param modelSingleFlowMap             模型单流图
     * @param keyList                        密钥列表
     * @param biweeklyPlanModelArticleNoList 双周计划模型文章无列表
     * @param articleNoMaxNum                文章编号最大数量
     * @return int
     */
    private int initDoingInfo(boolean detailStatus, LinkedHashMap<String, LinkedHashMap<String, List<HangerSingleFlowViewDto>>> modelSingleFlowMap, List<String> keyList, ArrayNode biweeklyPlanModelArticleNoList, int articleNoMaxNum,String plantTime) {
        if (!detailStatus && CollUtil.isNotEmpty(modelSingleFlowMap)) {
            // 获取已做未排的款数据  {"款式":{"货号":"列表数据"}}
            for (Map.Entry<String, LinkedHashMap<String, List<HangerSingleFlowViewDto>>> modelCodeEntry : modelSingleFlowMap.entrySet()) {
                for (Map.Entry<String, List<HangerSingleFlowViewDto>> articleNoEntry : modelCodeEntry.getValue().entrySet()) {
                    if (!keyList.contains(modelCodeEntry.getKey() + "_" + articleNoEntry.getKey())) {
                        //插入对应的颜色
                        ArrayNode articleNoNodeList = JsonUtils.createArrayJson();
                        //循环处理遍历数据
                        AtomicInteger num = new AtomicInteger(0);
                        if (CollUtil.isNotEmpty(articleNoEntry.getValue())) {
                        articleNoEntry.getValue().stream().sorted(Comparator.comparing(HangerSingleFlowViewDto::getCreateTime)).forEach(f -> {
                            ObjectNode modelItemNode = JsonUtils.createJson();
                            modelItemNode.put("biweeklyPlanItemId", f.getId());
                            modelItemNode.put("serialNumber", f.getNextId());
                            modelItemNode.put("measures", f.getMeasures());
                            modelItemNode.put("complete", f.getNumber());
                            modelItemNode.put("number", 0);
                            modelItemNode.put("numberColor", "red");
                            modelItemNode.put("articleNo", f.getArticleNo());
                            modelItemNode.put("colour", f.getColor());
                            modelItemNode.put("modelCode", f.getModelCode());
                            modelItemNode.put("completeStatus", Boolean.TRUE);
                            modelItemNode.put("plantTime", plantTime);
                            modelItemNode.put("completeStatusName", BiweeklyPlanStatus.ALREADY_PRODUCE_NOT_SCHEDULING.getName());
                            modelItemNode.put("completeNotScheduledStatus", BiweeklyPlanStatus.ALREADY_PRODUCE_NOT_SCHEDULING.getCode());
                            //自增
                            num.getAndIncrement();
                            articleNoNodeList.add(modelItemNode);
                        });
                    }

                        //款式里面的数据
                        ObjectNode modelNode = JsonUtils.createJson();
                        modelNode.putPOJO("biweeklyPlanModelArticleNoItemList", articleNoNodeList);
                        modelNode.put("modelCode", articleNoEntry.getValue().get(0).getModelCode());
                        modelNode.put("modelId", articleNoEntry.getValue().get(0).getModelId());
                        modelNode.put("articleNo", articleNoEntry.getValue().get(0).getArticleNo());
                        modelNode.put("colour", articleNoEntry.getValue().get(0).getColor());
                        biweeklyPlanModelArticleNoList.add(modelNode);
                        //计算填充值 --> 获取当前最大的数字
                        if (num.get() > articleNoMaxNum) {
                            articleNoMaxNum = num.get();
                        }
                    }
                }
            }
        }
        return articleNoMaxNum;
    }

    /**
     * init吊架信息
     *
     * @param detailStatus        详细状态
     * @param nextIdMap           下一个id映射
     * @param serialNumberKeyList 序列号密钥列表
     * @param aricleNoAndSuitMap  aricle no和西装地图
     * @param num                 数字
     * @param articleNoNodeList   文章无节点列表
     */
    private void initHangerInfo(boolean detailStatus, Map<String, List<HangerSingleFlowViewDto>> nextIdMap, List<String> serialNumberKeyList, Map<String, String> aricleNoAndSuitMap, AtomicInteger num, ArrayNode articleNoNodeList) {
        if (!detailStatus && CollUtil.isNotEmpty(nextIdMap)) {
            nextIdMap.forEach((k, v) -> {
                // 已做未排
                if (!serialNumberKeyList.contains(k)) {
                    HangerSingleFlowViewDto h = v.get(0);
                    ObjectNode modelItemNode = JsonUtils.createJson();
                    modelItemNode.put("biweeklyPlanItemId", h.getId());
                    //套装标识
                    String suit = aricleNoAndSuitMap.get(h.getArticleNo());
                    if (StrUtil.isNotBlank(suit)) {
                        suit = "(" + suit + ")";
                    }
                    modelItemNode.put("serialNumber", h.getNextId() + suit);
                    modelItemNode.put("measures", h.getMeasures());
                    modelItemNode.put("complete", h.getNumber());
                    modelItemNode.put("number", 0);
                    modelItemNode.put("numberColor", "red");
                    modelItemNode.put("articleNo", h.getArticleNo());
                    modelItemNode.put("colour", h.getColor());
                    modelItemNode.put("modelCode", h.getModelCode());
                    modelItemNode.put("completeStatus", Boolean.TRUE);
                    modelItemNode.put("completeStatusName", BiweeklyPlanStatus.ALREADY_PRODUCE_NOT_SCHEDULING.getName());
                    modelItemNode.put("completeNotScheduledStatus", BiweeklyPlanStatus.ALREADY_PRODUCE_NOT_SCHEDULING.getCode());

                    //自增
                    num.getAndIncrement();
                    articleNoNodeList.add(modelItemNode);
                }
            });
        }
    }

    /**
     * 输入完整状态信息
     *
     * @param f             f
     * @param modelItemNode 模型项节点
     */
    private void putCompleteStatusInfo(BiweeklyPlanItem f, ObjectNode modelItemNode) {
        if (f.getCompleteStatus()) {
            modelItemNode.put("completeStatusName", BiweeklyPlanStatus.ALREADY_PRODUCE.getName());
            modelItemNode.put("completeNotScheduledStatus", BiweeklyPlanStatus.ALREADY_PRODUCE.getCode());
        } else {
            modelItemNode.put("completeStatusName", BiweeklyPlanStatus.ALREADY_SCHEDULING.getName());
            modelItemNode.put("completeNotScheduledStatus", BiweeklyPlanStatus.ALREADY_SCHEDULING.getCode());
        }
    }

    /**
     * 获取下一个id映射
     *
     * @param articleNoEntry             文章无条目
     * @param keyList                    密钥列表
     * @param hangerSingleFlowViewDtoMap 吊架单流视图dto映射
     * @return {@link Map }<{@link String }, {@link List }<{@link HangerSingleFlowViewDto }>>
     */
    private Map<String, List<HangerSingleFlowViewDto>> getNextIdMap(Map.Entry<String, List<BiweeklyPlanItem>> articleNoEntry, List<String> keyList, Map<String, List<HangerSingleFlowViewDto>> hangerSingleFlowViewDtoMap) {
        Map<String, List<HangerSingleFlowViewDto>> nextIdMap;
        String key = articleNoEntry.getValue().get(0).getModelId() + "_" + articleNoEntry.getValue().get(0).getArticleNo();
        keyList.add(key);
        if (hangerSingleFlowViewDtoMap.containsKey(key)) {
            List<HangerSingleFlowViewDto> singleFlowViewDtos = hangerSingleFlowViewDtoMap.get(key);
            nextIdMap = singleFlowViewDtos.stream().collect(Collectors.groupingBy(h -> h.getMeasures() + "_" + h.getNextId(), Collectors.toList()));
        } else {
            nextIdMap = new HashMap<>();
        }
        return nextIdMap;
    }

    /**
     * 检查双周计划项目
     *
     * @param detailStatus      详细状态
     * @param biweeklyPlanDate  双周计划日期
     * @param biweeklyPlanItems 双周计划项目
     * @param plantTimeNode     工厂时间节点
     * @param plantTimeList     工厂时间表
     * @return boolean
     */
    private boolean checkBiweeklyPlanItems(boolean detailStatus, BiweeklyPlanDate biweeklyPlanDate, List<BiweeklyPlanItem> biweeklyPlanItems, ObjectNode plantTimeNode, ArrayNode plantTimeList) {
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            //对应日期没有数据不需要处理
            if (!detailStatus) {
                plantTimeNode.put("numberSum", biweeklyPlanDate.getDatePlantNumber());
                plantTimeList.add(plantTimeNode);
            }
            return true;
        }
        return false;
    }

    /**
     * 日期后检查
     *
     * @param detailStatus     详细状态
     * @param biweeklyPlanDate 双周计划日期
     * @param plantTimeList    工厂时间表
     * @param plantTimeNode    工厂时间节点
     * @return boolean
     */
    private boolean checkAfterDate(boolean detailStatus, BiweeklyPlanDate biweeklyPlanDate, ArrayNode plantTimeList, ObjectNode plantTimeNode) {
        if (StrUtil.isBlank(biweeklyPlanDate.getId())) {
            //对应日期没有数据不需要处理
            if (!detailStatus) {
                plantTimeList.add(plantTimeNode);
            }
            return true;
        }
        return false;
    }

    /**
     * 获取aricle no和套装地图
     *
     * @param modelColourGroups 模型颜色组
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getAricleNoAndSuitMap(List<ModelColourGroup> modelColourGroups) {
        Map<String, String> aricleNoAndSuitMap = modelColourGroups.stream().map(m -> {
            if (m.getSuit() == null) {
                m.setSuit("");
            }
            return m;
        }).collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getSuit, (o1, o2) -> o1));
        return aricleNoAndSuitMap;
    }
}
