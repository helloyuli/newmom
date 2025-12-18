package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.client.CropSupermarketClient;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.BiweeklyDeliveryStatusStatus;
import com.cnatii.mom.common.enums.product.BiweeklyPlanStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.common.report.client.ReportReceiveLogClient;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.BiweeklyPlanItemService;
import com.cnatii.mom.product.vo.output.BiweeklyPlanItemGetVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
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
public class BiweeklyPlanItemServiceImpl implements BiweeklyPlanItemService {

    private final BiweeklyPlanItemBiz biweeklyPlanItemBiz;
    private final BiweeklyPlanDateBiz biweeklyPlanDateBiz;
    private final BiweeklyPlanBiz biweeklyPlanBiz;
    private final InstructFormCropSortBiz instructFormCropSortBiz;
    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private ReportReceiveLogClient reportReceiveLogClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private InstructFormPrintClient introspectFormPrintClient;

    @Resource
    private ReportRecordCropWorkshopAuditBiz reportRecordCropWorkshopAuditBiz;

    @Resource
    private CropSupermarketClient supermarketClient;

    @Autowired
    public BiweeklyPlanItemServiceImpl(BiweeklyPlanItemBiz biweeklyPlanItemBiz, BiweeklyPlanDateBiz biweeklyPlanDateBiz, BiweeklyPlanBiz biweeklyPlanBiz, InstructFormCropSortBiz instructFormCropSortBiz) {
        this.biweeklyPlanItemBiz = biweeklyPlanItemBiz;
        this.biweeklyPlanDateBiz = biweeklyPlanDateBiz;
        this.biweeklyPlanBiz = biweeklyPlanBiz;
        this.instructFormCropSortBiz = instructFormCropSortBiz;
    }

    @Override
    public Boolean deleteOne(String id) {
        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().id(id).build());
        if (CollUtil.isEmpty(biweeklyPlanItemList)) {
            return true;
        }

        checkDeliveryStatus(biweeklyPlanItemList);

        Boolean deleteFlg = biweeklyPlanItemBiz.delete(id);

        BiweeklyPlanItem biweeklyPlanItem = biweeklyPlanItemList.get(0);

        if (deleteFlg) {
            //修改日期计划数、双周计划数 --->  查询双周计划下面的数据
            List<BiweeklyPlanItem> calculateBiweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().eqProductBiweeklyPlanDateId(biweeklyPlanItem.getProductBiweeklyPlanDateId()).productBiweeklyPlanId(biweeklyPlanItemList.get(0).getProductBiweeklyPlanId()).build());

            //重新修改计划数量
            updatePlantNumber(biweeklyPlanItemList, calculateBiweeklyPlanItems);

            return true;
        } else {
            return false;
        }
    }

    /**
     *  校验配送状态
     *
     * @param biweeklyPlanItemList 删除的项
     */
    private void checkDeliveryStatus(List<BiweeklyPlanItem> biweeklyPlanItemList) {
        Set<Integer> deliveredSerialNumbers = biweeklyPlanItemList.stream().filter(this::isItemDelivered)
                .map(BiweeklyPlanItem::getSerialNumber).collect(Collectors.toSet());
        if (CollUtil.isNotEmpty(deliveredSerialNumbers)) {
            String serialNumbers = deliveredSerialNumbers.stream().map(String::valueOf).collect(Collectors.joining(", "));
            throw new ServiceException("顺序号 : " + serialNumbers + " 已经车间配送，请勿删除");
        }
    }

    private boolean isItemDelivered(BiweeklyPlanItem item) {
        Integer status = item.getDeliveryStatus();
        return BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getCode().equals(status) ||
                BiweeklyDeliveryStatusStatus.DELIVERY.getCode().equals(status);
    }

    /**
     * 重新修改计划数量
     *
     * @param biweeklyPlanItemList
     * @param calculateBiweeklyPlanItems
     */
    private void updatePlantNumber(List<BiweeklyPlanItem> biweeklyPlanItemList, List<BiweeklyPlanItem> calculateBiweeklyPlanItems) {
        //修改对应的日期的计划合计数据，修改双周计划产线的计划件数
//        List<BiweeklyPlan> biweeklyPlans = new ArrayList<>();
        List<BiweeklyPlanDate> biweeklyPlanDates = new ArrayList<>();


        if (CollUtil.isNotEmpty(calculateBiweeklyPlanItems)) {
            //部分清空
            //按照计划分组
            Map<String, List<BiweeklyPlanItem>> listPlanMap = calculateBiweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanId));
            for (Map.Entry<String, List<BiweeklyPlanItem>> entry : listPlanMap.entrySet()) {

                List<BiweeklyPlanItem> planItems = entry.getValue();

                //修改双周计划主计划数据
//                int planSum = planItems.stream().mapToInt(BiweeklyPlanItem::getNumber).sum();
//                biweeklyPlans.add(BiweeklyPlan.builder().id(entry.getKey()).plantNumber(planSum).build());

                Map<String, List<BiweeklyPlanItem>> listDateMap = planItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId));
                for (Map.Entry<String, List<BiweeklyPlanItem>> listEntry : listDateMap.entrySet()) {
                    //日期修改数据计划数据
                    int datePlanSum = listEntry.getValue().stream().mapToInt(BiweeklyPlanItem::getNumber).sum();
                    biweeklyPlanDates.add(BiweeklyPlanDate.builder().id(listEntry.getKey()).datePlantNumber(datePlanSum).build());

                }
            }
        } else {
            //全部清空全部设置为0
            Map<String, List<BiweeklyPlanItem>> listPlanMap = biweeklyPlanItemList.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanId));
            for (Map.Entry<String, List<BiweeklyPlanItem>> entry : listPlanMap.entrySet()) {

                List<BiweeklyPlanItem> planItems = entry.getValue();
                //修改双周计划主计划数据
//                biweeklyPlans.add(BiweeklyPlan.builder().id(entry.getKey()).plantNumber(0).build());
                Map<String, List<BiweeklyPlanItem>> listDateMap = planItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId));
                for (Map.Entry<String, List<BiweeklyPlanItem>> listEntry : listDateMap.entrySet()) {
                    //日期修改数据计划数据
                    biweeklyPlanDates.add(BiweeklyPlanDate.builder().id(listEntry.getKey()).datePlantNumber(0).build());
                }
            }
        }


        //修改顺序号的已排、未排
        List<InstructFormCropSort> formCropSorts = biweeklyPlanItemList.stream().map(m -> {
            return InstructFormCropSort.builder().id(m.getInstructFormCropSortId()).planStatus(BiweeklyPlanStatus.WAIT_SCHEDULING.getCode()).build();
        }).toList();
        //修改计划件数
//        boolean updateFlg1 = biweeklyPlanBiz.updateBatchById(biweeklyPlans);
        boolean updateFlg2 = biweeklyPlanDateBiz.updateBatchById(biweeklyPlanDates);
        boolean updateFlg3 = instructFormCropSortBiz.updateBatchById(formCropSorts);
        if (!updateFlg2 || !updateFlg3) {
            throw new ServiceException("删除失败");
        }
    }

    /**
     * 删除多个双周计划顺序号
     *
     * @param objectNode
     * @return
     */
    @Override
    public Boolean deleteList(ObjectNode objectNode) {
        //校验数据
        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
        boolean modelIdBoolean = objectNode.has("modelId");

        boolean productBiweeklyPlanDateIdBoolean = objectNode.has("productBiweeklyPlanDateId");

        if (!productBiweeklyPlanIdBoolean || !productBiweeklyPlanDateIdBoolean || !modelIdBoolean) {
            throw new ServiceException("双周计划主键和日期主键数据和款式传入为空");
        }

        //查询数据
        String productBiweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();
        String productBiweeklyPlanDateId = objectNode.get("productBiweeklyPlanDateId").asText();
        String modelId = objectNode.get("modelId").asText();

        BiweeklyPlanItemQueryDto planItemQueryDto = BiweeklyPlanItemQueryDto.builder().build();
        planItemQueryDto.setEqProductBiweeklyPlanId(productBiweeklyPlanId);
        planItemQueryDto.setEqProductBiweeklyPlanDateId(productBiweeklyPlanDateId);
        planItemQueryDto.setEqModelId(modelId);

        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(planItemQueryDto);
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return true;
        }
        // 查询是否已经模板配送和车间配送
        checkDeliveryStatus(biweeklyPlanItems);


        List<String> biweeklyPlanItemIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getId).toList();

        Boolean deleteFlg = biweeklyPlanItemBiz.removeBatchByIds(biweeklyPlanItemIdList);

        if (deleteFlg) {

            //修改日期计划数、双周计划数 --->  查询双周计划下面的数据
            List<BiweeklyPlanItem> calculateBiweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().eqProductBiweeklyPlanDateId(productBiweeklyPlanDateId).productBiweeklyPlanId(biweeklyPlanItems.get(0).getProductBiweeklyPlanId()).build());


            //重新修改计划数量
            updatePlantNumber(biweeklyPlanItems, calculateBiweeklyPlanItems);
        }

        return deleteFlg;
    }

    /**
     * 清空双周计划数据
     *
     * @param objectNode
     * @return
     */
    @Override
    public Boolean deleteAlreadySchedulingList(ObjectNode objectNode) {

        //双周计划主键数据
//        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
        boolean productInstructFormIdBoolean = objectNode.has("productInstructFormId");
        //款id
        boolean modelIdBoolean = objectNode.has("modelId");
        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
        //时间
        boolean dateListBoolean = objectNode.has("dateList");
        if (!productBiweeklyPlanIdBoolean || !modelIdBoolean || !dateListBoolean || !productInstructFormIdBoolean) {
            throw new ServiceException("计划为空、日期为空、款式为空、工作指令单主键为空");
        }


//        String productBiweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();
        String productInstructFormId = objectNode.get("productInstructFormId").asText();
        String modelId = objectNode.get("modelId").asText();
        String productBiweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();


//        List<LocalDate> plantTimeList = new ArrayList<>();
        ArrayNode arrayNodeDate = objectNode.withArray("dateList");
        if (arrayNodeDate.size() != 2) {
            throw new ServiceException("清空时间需要传区间数据");
        }

        JsonNode startDate = arrayNodeDate.get(0);
        LocalDate startLocalDate = LocalDate.parse(startDate.asText());

        JsonNode endDate = arrayNodeDate.get(1);
        LocalDate endLocalDate = LocalDate.parse(endDate.asText());

//        for (JsonNode jsonNode : arrayNodeDate) {
//            //需要清空的时间
//            LocalDate clearLocalDate = LocalDate.parse(jsonNode.asText());
//            plantTimeList.add(clearLocalDate);
//        }

        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().startPlantTime(startLocalDate).endPlantTime(endLocalDate).productBiweeklyPlanId(productBiweeklyPlanId).modelId(modelId).productInstructFormId(productInstructFormId).build());
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            throw new ServiceException("数据未关联,不需要清理");
        }

        List<String> biweeklyPlanItemIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getId).toList();
        boolean remove = biweeklyPlanItemBiz.removeBatchByIds(biweeklyPlanItemIdList);
        if (!remove) {
            throw new ServiceException("清空失败");
        }

        List<String> productBiweeklyPlanDateIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getProductBiweeklyPlanDateId).toList();
        List<String> productBiweeklyPlanIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getProductBiweeklyPlanId).distinct().toList();
        List<BiweeklyPlanItem> calculateBiweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanDateIdList(productBiweeklyPlanDateIdList).productBiweeklyPlanIdList(productBiweeklyPlanIdList).build());


        updatePlantNumber(biweeklyPlanItems, calculateBiweeklyPlanItems);


        return true;
    }

    /**
     * 分页查询日计划数据
     *
     * @param planItemQueryDto
     * @return
     */
    @Override
    public RestResult<List<BiweeklyPlanItemGetVo>> pagePlanItemByDay(BiweeklyPlanItemQueryDto planItemQueryDto) {

        // 校验是否需要补录 -> 这个说明是菲票扫码的动作
//        RestResult<List<BiweeklyPlanItemGetVo>> printIdResult = handlePrintIdAndSerialNumber(planItemQueryDto);
//        if (printIdResult != null) {
//            return printIdResult;
//        }
        //校验是否需要补录
        if (StrUtil.isNotBlank(planItemQueryDto.getPrintId()) && planItemQueryDto.getSerialNumber() != null) {
            //校验是否已存在数据
            List<BiweeklyPlanItem> planItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().modelCode(planItemQueryDto.getModelCode()).serialNumber(1).deptIdList(planItemQueryDto.getDeptIdList()).build());
            if (CollUtil.isEmpty(planItems)) {
                return RestResult.fail("0523", "查询不到对应的双周计划，是否补录");
            }
        }

        //默认排序
        planItemQueryDto.setSortColumn("+hangerLineId,+modelId,+articleNo");

        //时间转换一下，没有日期，查询当日的以及之前的，有对应的日期用对应的日期为准
        if (planItemQueryDto.getPlantTime() != null) {
            planItemQueryDto.setStartPlantTime(planItemQueryDto.getPlantTime());
            planItemQueryDto.setEndPlantTime(planItemQueryDto.getPlantTime());
        }

//        Map<String, AccountDeptViewDto> accountDeptViewDtoMap = new HashMap<>();
//        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
//        if (CollUtil.isNotEmpty(accountDeptViewDtos)) {
//            accountDeptViewDtoMap = accountDeptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
//        }

        //借用配送表的相关方法，几乎是一模一样的数据
        PageInfo<BiweeklyPlanItem> pageInfo = biweeklyPlanItemBiz.deliveryStatisticPage(planItemQueryDto);
        if (pageInfo == null) {
            return RestResult.fail("查询不到对应的双周计划，请核查");
        }


        // 获取班组信息
        Map<String, String> deptMap = new HashMap<>();
        List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountDeptViewDtoList)) {
            deptMap = accountDeptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
        }

        //转换数据
        PageInfo<BiweeklyPlanItemViewDto> dtoPageInfo = BiweeklyPlanItemMapper.INSTANCE.entityPage2ViewPage(pageInfo);
        List<BiweeklyPlanItemViewDto> itemViewDtos = dtoPageInfo.getList();
        //备注转换
        List<DataDictionaryDetailViewDto> dictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.METTING_DAY_PLAN_REMARK.getCode()).build());
        //更新日计划备注选择名称
        Map<String, String> finalDeptMap = deptMap;
        itemViewDtos.forEach(m -> {
            if (StrUtil.isNotBlank(m.getMemoSelect())) {
                List<String> nameList = new ArrayList<>();

                Arrays.stream(m.getMemoSelect().split(",")).forEach(code -> {
                    Optional<String> stringOptional = dictionaryDetailViewDtos.stream().filter(n -> n.getDictCode().equals(code)).map(DataDictionaryDetailViewDto::getDictName).findFirst();
                    stringOptional.ifPresent(nameList::add);
                });
                m.setMemoSelectName(String.join(",", nameList));
            }

            if (finalDeptMap.containsKey(m.getDeptId())) {
                m.setDeptName(finalDeptMap.get(m.getDeptId()));
            }

            //配送状态
            m.setDeliveryStatusName(BiweeklyDeliveryStatusStatus.getNameByCode(m.getDeliveryStatus()));

        });

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(BiweeklyPlanItemMapper.INSTANCE.viewDtoList2Vo(dtoPageInfo.getList()), page);
    }


    /**
     * 处理基于打印ID和序列号的双周计划项创建逻辑
     *
     * @param planItemQueryDto 查询参数
     * @return RestResult 如果需要返回错误信息则返回，否则返回null继续执行
     */
    private RestResult<List<BiweeklyPlanItemGetVo>> handlePrintIdAndSerialNumber(BiweeklyPlanItemQueryDto planItemQueryDto) {
        String printId = planItemQueryDto.getPrintId();
        Integer serialNumber = planItemQueryDto.getSerialNumber();

        // 只有当printId和serialNumber都存在时才处理
        if (StrUtil.isBlank(printId) || serialNumber == null) {
            return null;
        }

        // 查询对应的菲票信息
        InstructFormPrintViewDto formPrintViewDto = introspectFormPrintClient.queryByPrintId(printId);
        if (formPrintViewDto == null) {
            return RestResult.fail("0523", "菲票信息不存在");
        }

        // 查询对应款的双周计划明细是否存在
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(
                BiweeklyPlanItemQueryDto.builder().modelId(formPrintViewDto.getModelId()).build());
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return RestResult.fail("0523", "该款未录入双周计划，请通知组长联系生管员！");
        }

        // 过滤款是否有对应的顺序号
        BiweeklyPlanItem biweeklyPlanItem = biweeklyPlanItems.stream().filter(planItem -> Objects.equals(planItem.getSerialNumber(), serialNumber) &&
                Objects.equals(planItem.getArticleNo(), formPrintViewDto.getArticleNo())).findFirst().orElse(null);

        // 如果找到了对应的计划项，则不需要新增，继续执行后续逻辑
        if (biweeklyPlanItem != null) {
            return null;
        }

        //  走新增逻辑
        return createNewBiweeklyPlanItem(formPrintViewDto, biweeklyPlanItems, serialNumber);
    }

    /**
     * 创建新的双周计划项
     *
     * @param formPrintViewDto 菲票信息
     * @param biweeklyPlanItems 现有的双周计划项列表
     * @param serialNumber 序列号
     * @return RestResult 创建成功返回null，失败返回错误信息
     */
    private RestResult<List<BiweeklyPlanItemGetVo>> createNewBiweeklyPlanItem(
            InstructFormPrintViewDto formPrintViewDto,
            List<BiweeklyPlanItem> biweeklyPlanItems,
            Integer serialNumber) {

        // 取创建时间最晚的双周计划明细作为参考
        BiweeklyPlanItem biweeklyPlanItemLast = biweeklyPlanItems.stream().max(Comparator.comparing(BiweeklyPlanItem::getCreateTime)).orElse(null);
        if (biweeklyPlanItemLast == null) {
            return RestResult.fail("0523", "该款未录入双周计划，请通知组长联系生管员！");
        }

        // 查询工作指令单
        InstructFormCropSort formCropSort = instructFormCropSortBiz.queryByModel(InstructFormCropSortQueryDto.builder().modelId(formPrintViewDto.getModelId()).serialNumber(serialNumber).build());
        if (formCropSort == null) {
            return RestResult.fail("0523", "该款未录入工作指令单，请通知组长联系生管员！");
        }

        // 双周计划日期关联表因为需要找到
        LocalDate now = LocalDate.now();
        int week = now.getDayOfWeek().getValue();
        BiweeklyPlanDate biweeklyPlanDate = biweeklyPlanDateBiz.queryByModel(BiweeklyPlanDateQueryDto.builder().deptId(biweeklyPlanItemLast.getDeptId()).plantTime(now).build());
        Integer number = formPrintViewDto.getNumber();
        String productBiweeklyPlanDateId;

        if (biweeklyPlanDate == null) {
            // 新增一个
            BiweeklyPlanDateAddDto biweeklyPlanDateAddDto = BiweeklyPlanDateAddDto.builder()
                    .productBiweeklyPlanId(biweeklyPlanItemLast.getProductBiweeklyPlanId())
                    .datePlantNumber(0)
                    .targetNumber(number)
                    .deptId(biweeklyPlanItemLast.getDeptId())
                    .plantTime(now)
                    .week(week)
                    .build();
            productBiweeklyPlanDateId = biweeklyPlanDateBiz.add(biweeklyPlanDateAddDto);
        } else {
            // 更新
            Integer targetNumber = biweeklyPlanDate.getTargetNumber();
            biweeklyPlanDate.setTargetNumber(targetNumber + number);
            biweeklyPlanDateBiz.updateById(biweeklyPlanDate);
            productBiweeklyPlanDateId = biweeklyPlanDate.getId();
        }

        // 构建并添加新的双周计划项
        BiweeklyPlanItemAddDto biweeklyPlanItemAddDto = BiweeklyPlanItemAddDto.builder()
                .productBiweeklyPlanId(biweeklyPlanItemLast.getProductBiweeklyPlanId())
                .productBiweeklyPlanDateId(productBiweeklyPlanDateId)
                .instructFormCropSortId(formCropSort.getId())
                .productInstructFormId(formCropSort.getInstructFormId())
                .hangerLineId(biweeklyPlanItemLast.getHangerLineId())
                .hangerLineCode(biweeklyPlanItemLast.getHangerLineCode())
                .hangerLineName(biweeklyPlanItemLast.getHangerLineName())
                .deptId(biweeklyPlanItemLast.getDeptId())
                .deptName(biweeklyPlanItemLast.getDeptName())
                .modelId(formPrintViewDto.getModelId())
                .modelCode(formPrintViewDto.getModelCode())
                .colour(formPrintViewDto.getColor())
                .serialNumber(serialNumber)
                .measures(formPrintViewDto.getMeasures())
                .number(number)
                .plantTime(now)
                .week(week)
                .articleNo(formPrintViewDto.getArticleNo())
                .build();

        biweeklyPlanItemBiz.add(biweeklyPlanItemAddDto);
        return null;
    }

    /**
     * 查询日计划同步数据
     *
     * @param planItemQueryDto
     * @return
     */
    @Override
    public List<BiweeklyPlanItemViewDto> queryKanBanSyncList(BiweeklyPlanItemQueryDto planItemQueryDto) {
        //查询不到日计划数据
        boolean checkInit = queryInit(planItemQueryDto);
        if (checkInit) {
            return null;
        }
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(planItemQueryDto);

        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return null;
        }
        return BiweeklyPlanItemMapper.INSTANCE.entityList2ViewDtoList(biweeklyPlanItems);
    }

    /**
     * 撤回配送模板状态
     *
     * @param idList
     * @return
     */
    @Override
    public Boolean revokeDeliveryStatus(List<String> idList) {
        //查询对应的状态，如果是已配送的就过滤掉
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().idList(idList).build());

        //过滤
        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItems.stream().filter(biweeklyPlanItem -> !biweeklyPlanItem.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.MB_DELIVERY.getCode())).toList();
        if (CollUtil.isEmpty(biweeklyPlanItemList)) {
            throw new ServiceException("模板配送不可撤回,刷新重试");
        }
        UpdateWrapper<BiweeklyPlanItem> updateWrapper = new UpdateWrapper<>();

        //模板配送撤回
        List<BiweeklyPlanItem> list1 = biweeklyPlanItems.stream().filter(biweeklyPlanItem -> biweeklyPlanItem.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getCode())).toList();
        if (CollUtil.isNotEmpty(list1)) {
            updateWrapper.in("id", biweeklyPlanItemList.stream().map(BiweeklyPlanItem::getId).toList())
                    .set("delivery_status", BiweeklyDeliveryStatusStatus.MB_DELIVERY.getCode())
                    .set("template_delivery_time", null);
        }
        //车间配送撤回
        List<BiweeklyPlanItem> list2 = biweeklyPlanItems.stream().filter(biweeklyPlanItem -> biweeklyPlanItem.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.DELIVERY.getCode())).toList();
        if (CollUtil.isNotEmpty(list2)) {
            updateWrapper.in("id", biweeklyPlanItemList.stream().map(BiweeklyPlanItem::getId).toList())
                    .set("delivery_status", BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getCode())
                    .set("reality_delivery_time", null);
        }

        //修改撤回
        return biweeklyPlanItemBiz.update(updateWrapper);

    }

    /**
     * 补充添加
     *
     * @param param
     * @return
     */
    @Override
    public Boolean supplementAddItem(String param) {

        //解析json
        com.alibaba.fastjson.JSONObject parseObject = JSON.parseObject(param);
        //校验参数
        if (!parseObject.containsKey("printId")) {
            throw new ServiceException("扫码菲票未传");
        }
        //日期校验
        if (!parseObject.containsKey("plantTime")) {
            parseObject.put("plantTime", LocalDate.now());
        }
        if (!parseObject.containsKey("deptIdList")) {
            throw new ServiceException("补录组别未填");
        }

        LocalDate localDate = LocalDate.parse(parseObject.getString("plantTime"));

        String printId = parseObject.getString("printId");
        InstructFormPrintViewDto formPrintViewDto = introspectFormPrintClient.queryByPrintId(printId);
        if (formPrintViewDto == null) {
            throw new ServiceException("菲票不存在");
        }
        //查询班组
        JSONArray deptIdList = parseObject.getJSONArray("deptIdList");
        if (deptIdList == null || deptIdList.size() > 1) {
            throw new ServiceException("补录组别只能填写一个");
        }
        String deptId = deptIdList.getString(0);
        //查询产线日期
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().deptId(deptId).build());
        if (CollUtil.isEmpty(biweeklyPlans)) {
            throw new ServiceException("产线未维护");
        }
        BiweeklyPlan biweeklyPlan = biweeklyPlans.get(0);
        //查询日期
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(BiweeklyPlanDateQueryDto.builder().eqProductBiweeklyPlanId(biweeklyPlan.getId()).plantTime(localDate).build());
        BiweeklyPlanDate biweeklyPlanDate;
        if (CollUtil.isEmpty(biweeklyPlanDates)) {
            //新增
            biweeklyPlanDate = BiweeklyPlanDate.builder()
                    .id(IdUtil.getSnowflake().nextIdStr())
                    .productBiweeklyPlanId(biweeklyPlan.getId())
                    .datePlantNumber(formPrintViewDto.getNumber())
                    .targetNumber(formPrintViewDto.getNumber())
                    .plantTime(localDate)
                    .week(localDate.getDayOfWeek().getValue())
                    .deptId(deptId)
                    .build();
            biweeklyPlanDateBiz.save(biweeklyPlanDate);
        } else {
            //修改
            biweeklyPlanDate = biweeklyPlanDates.get(0);
            biweeklyPlanDate.setTargetNumber(biweeklyPlanDate.getTargetNumber() + formPrintViewDto.getNumber());
            biweeklyPlanDate.setDatePlantNumber(biweeklyPlanDate.getDatePlantNumber() + formPrintViewDto.getNumber());
            biweeklyPlanDateBiz.updateById(biweeklyPlanDate);
        }

        //查询双周顺序号
        List<InstructFormCropSort> formCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().modelId(formPrintViewDto.getModelId()).serialNumber(formPrintViewDto.getNextId()).build());
        if (CollUtil.isEmpty(formCropSorts)) {
            throw new ServiceException("双周顺序号不存在");
        }

        InstructFormCropSort instructFormCropSort = formCropSorts.get(0);
        //新增明细
        BiweeklyPlanItem biweeklyPlanItem = BiweeklyPlanItem.builder()
                .id(IdUtil.getSnowflake().nextIdStr())
                .productBiweeklyPlanId(biweeklyPlan.getId())
                .productBiweeklyPlanDateId(biweeklyPlanDate.getId())
                .instructFormCropSortId(instructFormCropSort.getId())
                .productInstructFormId(instructFormCropSort.getInstructFormId())
                .hangerLineId(biweeklyPlan.getHangerLineId())
                .hangerLineCode(biweeklyPlan.getHangerLineCode())
                .hangerLineName(biweeklyPlan.getHangerLineName())
                .deptId(biweeklyPlan.getDeptId())
                .deptName(biweeklyPlan.getDeptName())
                .modelId(formPrintViewDto.getModelId())
                .modelCode(formPrintViewDto.getModelCode())
                .articleNo(formPrintViewDto.getArticleNo())
                .colour(formPrintViewDto.getColor())
                .serialNumber(formPrintViewDto.getNextId())
                .measures(formPrintViewDto.getMeasures())
                .number(formPrintViewDto.getNumber())
                .plantTime(localDate)
//                .realityDeliveryTime()
//                .templateDeliveryTime()
                .week(localDate.getDayOfWeek().getValue())
//                .completeStatus()
                .deliveryStatus(0)
                .build();


        //查询是否已生成过同样数据
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto
                .builder()
                .instructFormCropSortId(instructFormCropSort.getId())
                .modelId(biweeklyPlanItem.getModelId())
                .build());
        if (CollUtil.isNotEmpty(biweeklyPlanItems)) {
            throw new ServiceException("该数据已补录");
        }


        return biweeklyPlanItemBiz.save(biweeklyPlanItem);
    }

    /**
     * 修复历史数据
     *
     * @return
     */
    @Override
    public Boolean fixHistoryData() {
        List<BiweeklyPlanItem> updateItemList = new ArrayList<>();
        List<ReportRecordCropWorkshopAudit> reportRecordCropWorkshopAudits = reportRecordCropWorkshopAuditBiz.queryList(ReportRecordCropWorkshopAuditQueryDto.builder().build());
        for (ReportRecordCropWorkshopAudit reportRecordCropWorkshopAudit : reportRecordCropWorkshopAudits) {
            updateItemList.add(BiweeklyPlanItem.builder()
                    .id(reportRecordCropWorkshopAudit.getProductBiweeklyPlanItemId())
                    .reportExamineStatus(Boolean.TRUE).build());
        }
        if (CollUtil.isNotEmpty(updateItemList)) {
            biweeklyPlanItemBiz.updateBatchById(updateItemList);
        }
        return Boolean.TRUE;
    }

    /**
     * 日计划查询
     *
     * @param planItemQueryDto
     * @return
     */
    @Override
    public List<BiweeklyPlanItemViewDto> queryPlanItemByDay(BiweeklyPlanItemQueryDto planItemQueryDto) {


        //查询不到日计划数据
        boolean checkInit = queryInit(planItemQueryDto);
        if (checkInit) {
            return null;
        }
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(planItemQueryDto);

        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return null;
        }

        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = BiweeklyPlanItemMapper.INSTANCE.entityList2ViewDtoList(biweeklyPlanItems);

        //返回处理数据
        return returnHandle(biweeklyPlanItemViewDtos);
    }


    /**
     * 按照条件查询当前指令单款关联了哪一些的顺序号
     *
     * @param planItemQueryDto
     * @return
     */
    @Override
    public List<ObjectNode> queryDateTimeByInstructFrom(BiweeklyPlanItemQueryDto planItemQueryDto) {

        String modelId = planItemQueryDto.getModelId();
        String productInstructFormId = planItemQueryDto.getProductInstructFormId();
        if (StrUtil.isBlank(modelId) || StrUtil.isBlank(productInstructFormId) || StrUtil.isBlank(planItemQueryDto.getProductBiweeklyPlanId())) {
            throw new ServiceException("款主键或者工作指令单主键、主计划为空");
        }

        //只查询历史已做的数据
        planItemQueryDto.setCompleteStatus(BooleanEnum.NO.getCode().intValue());

        BiweeklyPlanItemQueryDto itemQueryDto = BiweeklyPlanItemQueryDto.builder()
                .modelId(modelId)
                .productInstructFormId(productInstructFormId)
                .productBiweeklyPlanId(planItemQueryDto.getProductBiweeklyPlanId())
                .completeStatus(BooleanEnum.NO.getCode().intValue())
                .build();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(itemQueryDto);
        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return null;
        }

        List<ObjectNode> dateTimeList = new ArrayList<>();
        List<LocalDate> localDateList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getPlantTime).distinct().sorted().toList();
        if (localDateList.size() > 1) {

            LocalDate startDate = localDateList.iterator().next();
            ObjectNode startDateNode = JsonUtils.createJson();
            startDateNode.put("dateTime", startDate.toString());
            dateTimeList.add(startDateNode);

            LocalDate endDate = localDateList.get(localDateList.size() - 1);
            ObjectNode endDateNode = JsonUtils.createJson();
            endDateNode.put("dateTime", endDate.toString());
            dateTimeList.add(endDateNode);

        } else {
            LocalDate next = localDateList.iterator().next();
            ObjectNode timeNode = JsonUtils.createJson();
            timeNode.put("dateTime", next.toString());
            dateTimeList.add(timeNode);
            dateTimeList.add(timeNode);
        }

        return dateTimeList;
    }

    @Override
    public Boolean updateBiweeklyPlanItem(List<BiweeklyPlanItemModifyDto> biweeklyPlanItemList) {


        List<BiweeklyPlanItem> planItems = biweeklyPlanItemList.stream().map(m -> BiweeklyPlanItem.builder().id(m.getId()).realityDeliveryTime(m.getRealityDeliveryTime()).templateDeliveryTime(m.getTemplateDeliveryTime()).build()).toList();

        //更新
        return biweeklyPlanItemBiz.updateBatchById(planItems);
    }

    /**
     * 按双周计划日期批量清空双周计划明细数据
     *
     * @param objectNode 对象节点
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/07/16 15:49:12
     */
    @Override
    public Boolean batchDeleteDateList(ObjectNode objectNode) {
        //校验数据
        boolean productBiweeklyPlanIdBoolean = objectNode.has("productBiweeklyPlanId");
//        boolean modelIdBoolean = objectNode.has("styleId");
        boolean plantDateBoolean = objectNode.has("plantDateList");

        if (!productBiweeklyPlanIdBoolean || /*!modelIdBoolean ||*/ !plantDateBoolean) {
            throw new ServiceException("双周计划主键和日期主键数据和款式和计划日期传入为空");
        }

        //查询数据
        String productBiweeklyPlanId = objectNode.get("productBiweeklyPlanId").asText();
        String deptId = objectNode.get("deptId").asText();
//        String modelId = objectNode.get("styleId").asText();
        ArrayNode plantDateListSelect = objectNode.withArray("plantDateList");
        if (plantDateListSelect.size() == 0) {
            throw new ServiceException("日期区间不能为空");
        }
        // 1.查询双周计划主表
        BiweeklyPlan biweeklyPlan = biweeklyPlanBiz.queryById(productBiweeklyPlanId);
        if (Objects.isNull(biweeklyPlan)) {
            throw new ServiceException("双周计划不存在");
        }

        // 2.关联所选择双周计划日期
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        List<LocalDate> planDateInterval = new ArrayList<>();
        for (JsonNode deptCalendar : plantDateListSelect) {
            LocalDate plantTime = LocalDate.parse(deptCalendar.asText(), formatter);
            planDateInterval.add(plantTime);
        }
        List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(BiweeklyPlanDateQueryDto.builder()
                .eqProductBiweeklyPlanId(productBiweeklyPlanId).plantTimeList(planDateInterval).deptId(deptId).build());
        if (CollUtil.isEmpty(biweeklyPlanDates)) {
            throw new ServiceException("双周计划日期不存在");
        }
        List<String> productBiweeklyPlanDateIdList = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getId).distinct().collect(Collectors.toList());

        // 3.查询对应的双周计划明细表
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().eqProductBiweeklyPlanId(productBiweeklyPlanId)
                .productBiweeklyPlanDateIdList(productBiweeklyPlanDateIdList).deptId(deptId).build());

        if (CollUtil.isEmpty(biweeklyPlanItems)) {
            return true;
        }
        checkDeliveryStatus(biweeklyPlanItems);

        List<String> biweeklyPlanItemIdList = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getId).toList();

        Boolean deleteFlg = biweeklyPlanItemBiz.removeBatchByIds(biweeklyPlanItemIdList);

        if (deleteFlg) {

            //修改日期计划数、双周计划数 --->  查询双周计划下面的数据
            List<BiweeklyPlanItem> calculateBiweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanDateIdList(productBiweeklyPlanDateIdList).deptId(deptId).productBiweeklyPlanId(biweeklyPlanItems.get(0).getProductBiweeklyPlanId()).build());


            //重新修改计划数量
            updatePlantNumber(biweeklyPlanItems, calculateBiweeklyPlanItems);
        }

        return deleteFlg;

    }

    /**
     * 查询日计划统计
     *
     * @param planItemQueryDto
     * @return
     */
    @Override
    public RestResult<List<ObjectNode>> pageCount(BiweeklyPlanItemQueryDto planItemQueryDto) {


        //时间转换一下，没有日期，查询当日的以及之前的，有对应的日期用对应的日期为准
        if (planItemQueryDto.getPlantTime() == null) {
            planItemQueryDto.setPlantTime(LocalDate.now());
            planItemQueryDto.setStartPlantTime(LocalDate.now());
            planItemQueryDto.setEndPlantTime(LocalDate.now());
        } else {
            planItemQueryDto.setStartPlantTime(planItemQueryDto.getPlantTime());
            planItemQueryDto.setEndPlantTime(planItemQueryDto.getPlantTime());
        }

        List<ObjectNode> totalList = new ArrayList<>(3);
        //待模板配送
        planItemQueryDto.setDeliveryStatus(BiweeklyDeliveryStatusStatus.MB_DELIVERY.getCode());
        int count1 = biweeklyPlanItemBiz.count(planItemQueryDto);

        //待车间配送
        planItemQueryDto.setDeliveryStatus(BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getCode());
//        planItemQueryDto.setPlantTime(null);
        int count2 = biweeklyPlanItemBiz.count(planItemQueryDto);

        //已配送
        planItemQueryDto.setDeliveryStatus(BiweeklyDeliveryStatusStatus.DELIVERY.getCode());
        planItemQueryDto.setPlantTime(null);
        int count3 = biweeklyPlanItemBiz.count(planItemQueryDto);

        //全部
//        int totalCount = count1 + count2 + count3;

//        ObjectNode node = JsonUtils.createJson();
//        node.put("title","全部");
//        node.put("number",totalCount);
//        node.put("deliveryStatus","");
//        totalList.add(node);


        //待模板配送
        ObjectNode node = JsonUtils.createJson();
        node.put("title", BiweeklyDeliveryStatusStatus.MB_DELIVERY.getName());
        node.put("number", count1);
        node.put("deliveryStatus", BiweeklyDeliveryStatusStatus.MB_DELIVERY.getCode());
        totalList.add(node);

        //待车间配送
        node = JsonUtils.createJson();
        node.put("title", BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getName());
        node.put("number", count2);
        node.put("deliveryStatus", BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getCode());
        totalList.add(node);

        //已配送
        node = JsonUtils.createJson();
        node.put("title", BiweeklyDeliveryStatusStatus.DELIVERY.getName());
        node.put("number", count3);
        node.put("deliveryStatus", BiweeklyDeliveryStatusStatus.DELIVERY.getCode());
        totalList.add(node);

        return RestResult.success(totalList);
    }


    /**
     * 批量撤销配送状态
     *
     * @param idList
     * @return
     */
    @Override
    public Boolean batchRevokeDelivery(List<String> idList) {

        //根据id集合查询列表，过滤等于0的数据
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().idList(idList).build());
        //过滤不是模板的状态
        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItems.stream().filter(biweeklyPlanItem -> !biweeklyPlanItem.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.MB_DELIVERY.getCode())).toList();
        if (CollUtil.isEmpty(biweeklyPlanItemList)) {
            throw new ServiceException("已是待模板配送不可撤销");
        }

        //将状态回退到上一节点
        List<BiweeklyPlanItem> planItemList = biweeklyPlanItemList.stream().map(biweeklyPlanItem -> biweeklyPlanItem.setDeliveryStatus(biweeklyPlanItem.getDeliveryStatus() - 1)).toList();
        return biweeklyPlanItemBiz.updateBatchById(planItemList);
    }

    /**
     * 修改配送状态
     *
     * @param idList
     * @return
     */
    @Override
    public Boolean updateDeliveryStatus(List<String> idList) {

        //查询对应的状态，如果是已配送的就过滤掉
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().idList(idList).build());

        //过滤
        List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItems.stream().filter(biweeklyPlanItem -> !biweeklyPlanItem.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.DELIVERY.getCode())).toList();
        if (CollUtil.isEmpty(biweeklyPlanItemList)) {
            throw new ServiceException("全部是已配送不可确认");
        }
        List<ReceiveLogViewDto> receiveLogViewDtoList = new ArrayList<>();
        List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder()
                .idList(biweeklyPlanItemList.stream().map(BiweeklyPlanItem::getDeptId).distinct().toList())
                .build());
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder()
                .idList((biweeklyPlanItemList.stream().map(BiweeklyPlanItem::getModelId).distinct().toList())).build());
        List<CropSupermarketModifyDto> supermarketModifyDtoList = new ArrayList<>();
        List<CropSupermarketViewDto> supermarketViewDtoList = new ArrayList<>();
        //对其他状态变更
        biweeklyPlanItemList.forEach(f -> {

            //确认时间默认
            if (f.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.MB_DELIVERY.getCode())) {
                f.setTemplateDeliveryTime(LocalDate.now());
                supermarketViewDtoList.add(CropSupermarketViewDto.builder().modelId(f.getModelId()).modelCode(f.getModelCode())
                        .articleNo(f.getArticleNo()).nextId(f.getSerialNumber()).measures(f.getMeasures()).build());
            }
            if (f.getDeliveryStatus().equals(BiweeklyDeliveryStatusStatus.WORKSHOP_DELIVERY.getCode())) {
                AccountDeptViewDto dept = deptList.stream().filter(s -> s.getId().equals(f.getDeptId())).findFirst().orElse(null);
                if (Objects.isNull(dept)) {
                    throw new ServiceException("部门不存在:id" + f.getDeptId());
                }

                Model model = modelList.stream().filter(s -> s.getId().equals(f.getModelId())).findFirst().orElse(null);
                if (Objects.isNull(model)) {
                    throw new ServiceException("款式不存在:id" + f.getModelId());
                }
                supermarketModifyDtoList.add(CropSupermarketModifyDto.builder().modelId(model.getId())
                        .articleNo(f.getArticleNo()).nextId(f.getSerialNumber()).measures(f.getMeasures()).build());

                f.setRealityDeliveryTime(LocalDate.now());
                //这里更新领裁数据到领裁日志
                receiveLogViewDtoList.add(ReceiveLogViewDto.builder()
                        .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                        .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                        .modelId(f.getModelId())
                        .articleNo(f.getArticleNo())
                        .receiveDate(f.getRealityDeliveryTime())
                        .lineId(f.getHangerLineId())
                        .lineCode(f.getHangerLineCode())
                        .lineName(f.getHangerLineName())
                        .deptId(f.getDeptId())
                        .deptCode(dept.getDeptCode())
                        .deptName(dept.getName())
                        .color(f.getColour())
                        .size(f.getMeasures())
                        .serialNumber(f.getSerialNumber())
                        .num(f.getNumber())
                        .tenantId(f.getTenantId())
                        .color(f.getColour())
                        .build());
            }
            //状态往上递增
            f.setDeliveryStatus(f.getDeliveryStatus() + 1);
        });
        if (CollUtil.isNotEmpty(supermarketViewDtoList)) {
            String checked = supermarketClient.checkWarehouse(supermarketViewDtoList);
            if (StrUtil.isNotBlank(checked)) {
                throw new ServiceException(checked);
            }
        }
        boolean success = biweeklyPlanItemBiz.updateBatchById(biweeklyPlanItemList);
        if (success) {
            reportReceiveLogClient.addList(receiveLogViewDtoList);
            supermarketClient.batchOutStock(supermarketModifyDtoList);
        }

        return success;
    }


    private boolean queryInit(BiweeklyPlanItemQueryDto planItemQueryDto) {
        //查询产线数据
//        HangerLineQueryDto lineQueryDto = HangerLineQueryDto.builder().build();
//        lineQueryDto.setLineStatus(Boolean.TRUE);
//        lineQueryDto.setSortColumn("+lineCode");
//        //组别查询条件
//        if (StrUtil.isNotBlank(planItemQueryDto.getHangerLineId())) {
//            lineQueryDto.setId(planItemQueryDto.getHangerLineId());
//        }
//        if (CollUtil.isNotEmpty(planItemQueryDto.getHangerLineIdList())) {
//            lineQueryDto.setIdList(planItemQueryDto.getHangerLineIdList());
//        }
//        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(lineQueryDto);

//        if (CollUtil.isEmpty(hangerLineViewDtos)) {
//            //没有产线数据
//            throw new ServiceException("没有产线班组数据");
//        }
        //默认展示最新的数据
//        List<String> lineIdList = hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList();


        //校验是否是最新的双周计划
        if (StrUtil.isBlank(planItemQueryDto.getProductBiweeklyPlanId())) {
            BiweeklyPlanQueryDto planQueryDto = BiweeklyPlanQueryDto.builder().build();
//            planQueryDto.setHangerLineIdList(lineIdList);
            //查询最新状态
            planQueryDto.setLastStatus(Boolean.TRUE);

            List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(planQueryDto);
            if (CollUtil.isEmpty(biweeklyPlans)) {
                return true;
            }

            List<String> biweekLyPlanIdList = biweeklyPlans.stream().map(BiweeklyPlan::getId).toList();
            planItemQueryDto.setProductBiweeklyPlanIdList(biweekLyPlanIdList);

        }


        //没有传时间默认当前时间

        if (planItemQueryDto.getPlantTime() == null
                && planItemQueryDto.getRealityDeliveryTime() == null
                && planItemQueryDto.getTemplateDeliveryTime() == null
                && (StrUtil.isBlank(planItemQueryDto.getModelCode())
                || planItemQueryDto.getSerialNumber() == null)) {
            //全部空条件默认当前日期 (款号+顺序号得是同时满足)
            planItemQueryDto.setPlantTime(LocalDate.now());
        }


//        planItemQueryDto.setSortColumn("+hangerLineId,+modelId,+articleNo");
//        planItemQueryDto.setHangerLineId(null);
//        planItemQueryDto.setHangerLineIdList(lineIdList);

        if (planItemQueryDto.getPlantTime() != null) {
            //反查对应产线的日计划时间(注:因为有些日期删除可能删除的有问题，导致脏数据查出来了)
            List<BiweeklyPlanDate> biweeklyPlanDates = biweeklyPlanDateBiz.queryList(BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanId(planItemQueryDto.getProductBiweeklyPlanId()).productBiweeklyPlanIdList(planItemQueryDto.getProductBiweeklyPlanIdList()).plantTime(planItemQueryDto.getPlantTime()).build());
            //对应产线的日期id
            if (CollUtil.isNotEmpty(biweeklyPlanDates)) {
                planItemQueryDto.setProductBiweeklyPlanDateIdList(biweeklyPlanDates.stream().map(BiweeklyPlanDate::getId).toList());
            }
        }

        return false;
    }

    /**
     * 返回处理数据
     *
     * @param biweeklyPlanItemViewDtos
     * @return
     */
    private List<BiweeklyPlanItemViewDto> returnHandle(List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos) {

        Map<String, String> deptNameMap = new HashMap<>();
        List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountDeptViewDtoList)) {
            deptNameMap = accountDeptViewDtoList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
        }

        List<DataDictionaryDetailViewDto> dictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.METTING_DAY_PLAN_REMARK.getCode()).build());

        //更新日计划备注选择名称
        Map<String, String> finalDeptNameMap = deptNameMap;
        biweeklyPlanItemViewDtos.forEach(m -> {
            if (StrUtil.isNotBlank(m.getMemoSelect())) {
                List<String> nameList = new ArrayList<>();

                Arrays.stream(m.getMemoSelect().split(",")).forEach(code -> {
                    Optional<String> stringOptional = dictionaryDetailViewDtos.stream().filter(n -> n.getDictCode().equals(code)).map(DataDictionaryDetailViewDto::getDictName).findFirst();
                    stringOptional.ifPresent(nameList::add);
                });
                m.setMemoSelectName(String.join(",", nameList));
            }
            if (StrUtil.isBlank(m.getDeptName())) {
                if (finalDeptNameMap.containsKey(m.getDeptId())) {
                    m.setDeptName(finalDeptNameMap.get(m.getDeptId()));
                }
            }
        });


        List<String> instructFormCropSortIdList = biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getInstructFormCropSortId).toList();
        List<InstructFormCropSort> sortList = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(instructFormCropSortIdList).build());
        Map<String, Integer> biweeklyPlanSortNumMap = sortList.stream().collect(Collectors.toMap(InstructFormCropSort::getId, InstructFormCropSort::getBiweeklyPlanSortNum));

        //按照排序号排序之后
        biweeklyPlanItemViewDtos.forEach(m -> {
            m.setBiweeklyPlanSortNum(biweeklyPlanSortNumMap.get(m.getInstructFormCropSortId()) == null ? 9999 : biweeklyPlanSortNumMap.get(m.getInstructFormCropSortId()));
            m.setDeliveryStatusName(BiweeklyDeliveryStatusStatus.getNameByCode(m.getDeliveryStatus()));
        });
        List<BiweeklyPlanItemViewDto> planItemViewDtos = biweeklyPlanItemViewDtos.stream().sorted(Comparator.comparing(BiweeklyPlanItemViewDto::getArticleNo).thenComparing(BiweeklyPlanItemViewDto::getBiweeklyPlanSortNum)).toList();

        //分组  {"产线":{“款式”:{"货号“:}}}


        List<BiweeklyPlanItemViewDto> returnPlanItemViewDtos = new ArrayList<>(planItemViewDtos.size());
        //按照产线分组的
        Map<String, List<BiweeklyPlanItemViewDto>> hangerLineIdGroup = planItemViewDtos.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getHangerLineId, LinkedHashMap::new, Collectors.toList()));

        for (Map.Entry<String, List<BiweeklyPlanItemViewDto>> listEntry : hangerLineIdGroup.entrySet()) {
            //按照产线分组数据
            List<BiweeklyPlanItemViewDto> biweeklyPlanItemList = listEntry.getValue();
            //合计数据(产线的维度)
            //合计数据
            biweeklyPlanItemList.forEach(f -> f.setTotalNumber(biweeklyPlanItemList.stream().mapToInt(BiweeklyPlanItemViewDto::getNumber).sum()));
            biweeklyPlanItemList.get(0).setHangerLineName_cellConfig(getCellConfig(biweeklyPlanItemList.size())).setTotalNumber_cellConfig(getCellConfig(biweeklyPlanItemList.size()));
            biweeklyPlanItemList.stream().skip(1).forEach(m -> m.setHangerLineName_cellConfig(getCellConfig(0)).setTotalNumber_cellConfig(getCellConfig(0)));


            //重新保存按照产分组排序)
//            returnPlanItemViewDtos.addAll(biweeklyPlanItemList);

            LinkedHashMap<String, List<BiweeklyPlanItemViewDto>> deptIdGroup = biweeklyPlanItemList.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getDeptId, LinkedHashMap::new, Collectors.toList()));

            deptIdGroup.forEach((deptId, itemList) -> {
                //按照款号分组的
                LinkedHashMap<String, List<BiweeklyPlanItemViewDto>> modelIdGroupMap = itemList.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getModelId, LinkedHashMap::new, Collectors.toList()));

                for (Map.Entry<String, List<BiweeklyPlanItemViewDto>> modelIdMapEntry : modelIdGroupMap.entrySet()) {

                    //合并单元格设置
                    modelIdMapEntry.getValue().get(0).setModelCode_cellConfig(getCellConfig(modelIdMapEntry.getValue().size()));
                    modelIdMapEntry.getValue().stream().skip(1).forEach(m -> m.setModelCode_cellConfig(getCellConfig(0)));
                    LinkedHashMap<String, List<BiweeklyPlanItemViewDto>> articleNoGroupMap = modelIdMapEntry.getValue().stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getArticleNo, LinkedHashMap::new, Collectors.toList()));
                    for (Map.Entry<String, List<BiweeklyPlanItemViewDto>> articleNoMapEntry : articleNoGroupMap.entrySet()) {
                        List<BiweeklyPlanItemViewDto> itemViewDtos = articleNoMapEntry.getValue();
                        //按照顺序号进行排序
                        itemViewDtos.get(0).setArticleNo_cellConfig(getCellConfig(itemViewDtos.size()));
                        itemViewDtos.stream().skip(1).forEach(m -> m.setArticleNo_cellConfig(getCellConfig(0)));
                        //将里面日计划重新赋值,如果不这样日计划会出现乱序排序
                        returnPlanItemViewDtos.addAll(itemViewDtos);
                    }
                }
            });


        }
        return returnPlanItemViewDtos;
    }


    /**
     * 获取合并单元格配置对象
     *
     * @param rowSpan 行跨度
     * @return {@link JSONObject}
     */
    private JSONObject getCellConfig(Integer rowSpan) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("rowSpan", rowSpan);
        return tmpObj;
    }


}
