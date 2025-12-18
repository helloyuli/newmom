package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.product.MasterPlanStatusEnum;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterItemQueryDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterQueryDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeDetailQueryDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterDeliveryViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterItemViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterViewDto;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.MasterPlanQuarterMapper;
import com.cnatii.mom.product.mapper.OrderDetailsMapper;
import com.cnatii.mom.product.service.MasterPlanMonthlyService;
import com.cnatii.mom.product.service.MasterPlanQuarterService;
import com.cnatii.mom.product.service.ProductionCapacityService;
import com.cnatii.mom.product.service.TeamPositioningService;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSplitPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSplitVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.tuple.Pair;
import org.assertj.core.util.Lists;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * <p>
 * 主计划-季度计划 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@Service
public class MasterPlanQuarterServiceImpl implements MasterPlanQuarterService {

    @Resource
    private MasterPlanQuarterBiz quarterBiz;
    @Resource
    private MasterPlanQuarterItemBiz quarterItemBiz;
    @Resource
    private MasterPlanQuarterSizeBiz quarterSizeBiz;
    @Resource
    private MasterPlanQuarterSizeDetailBiz quarterSizeDetailBiz;

    @Resource
    private TeamPositioningBiz teamPositioningBiz;

    @Resource
    private TeamPositioningService teamPositioningService;
    @Resource
    private ProductionCapacityService productionCapacityService;
    @Resource
    private MasterPlanMonthlyBiz monthlyBiz;
    @Resource
    private MasterPlanMonthlyItemBiz monthlyItemBiz;
    @Resource
    private MasterPlanMonthlyItemSizeBiz monthlyItemSizeBiz;
    @Resource
    private MasterPlanQuarterSizeBiz masterPlanQuarterSizeBiz;
    @Resource
    private MasterPlanQuarterSizeDetailBiz masterPlanQuarterSizeDetailBiz;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private OrderBiz orderBiz;
    @Resource
    private OrderDetailsBiz orderDetailsBiz;
    @Resource
    private ProductionOrderBiz productionOrderBiz;
    @Resource
    private OrderAddQuantityBiz orderAddQuantityBiz;
    @Resource
    private OrderProductionLinkBiz orderProductionLinkBiz;
    @Resource
    private MasterPlanMonthlyService masterPlanMonthlyService;


    @Override
    public Boolean copy(String id) {
        MasterPlanQuarterItem quarterItem = quarterItemBiz.getById(id);
        if (quarterItem == null) {
            throw new RuntimeException("未找到该记录");
        }

        return quarterItemBiz.add(MasterPlanQuarterItemAddDto.builder()
                .productionNumber(quarterItem.getProductionNumber())
                .masterPlanQuarterId(quarterItem.getMasterPlanQuarterId())
                .modelId(quarterItem.getModelId())
                .modelCode(quarterItem.getModelCode())
                .styleClassifyId(quarterItem.getStyleClassifyId())
                .styleClassifyName(quarterItem.getStyleClassifyName())
                .brandId(quarterItem.getBrandId())
                .brandName(quarterItem.getBrandName())
                .quarterDictionaryDetailName(quarterItem.getQuarterDictionaryDetailName())
                .quarterDictionaryDetailCode(quarterItem.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailName(quarterItem.getStageDictionaryDetailName())
                .stageDictionaryDetailCode(quarterItem.getStageDictionaryDetailCode())
                .teamPeopleNum(0)
                .teamAllocationNum(0)
                .dailyTargetOutput(0)
                .productionCycle(0)
                .build());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean split(MasterPlanQuarterSplitPostVo splitPostVo) {
        MasterPlanQuarterItem originalQuarterItem = quarterItemBiz.getById(splitPostVo.getId());
        if (originalQuarterItem == null) {
            throw new ServiceException("未找到要拆分的记录");
        }
        MasterPlanQuarter quarter = quarterBiz.getById(originalQuarterItem.getMasterPlanQuarterId());
        if (quarter == null) {
            throw new ServiceException("未找到主计划-季度计划");
        }

        List<MasterPlanQuarterSplitVo> splitVoList = splitPostVo.getSplitVoList();
        Integer totalSplitAllocationNum = splitVoList.stream()
                .map(MasterPlanQuarterSplitVo::getTeamAllocationNum)
                .reduce(Integer::sum)
                .orElse(0);

        if (totalSplitAllocationNum > originalQuarterItem.getTeamAllocationNum()) {
            throw new ServiceException("拆分分配数量不能大于当前分配数量");
        }

        // 1. 更新原记录的分配数量并重新计算
        originalQuarterItem.setTeamAllocationNum(originalQuarterItem.getTeamAllocationNum() - totalSplitAllocationNum);
        this.recalculateDependentFields(originalQuarterItem, quarter);
        quarterItemBiz.updateById(originalQuarterItem);

        // 2. 创建新的季度计划项
        List<MasterPlanQuarterItem> newQuarterItems = new ArrayList<>();
        for (MasterPlanQuarterSplitVo splitVo : splitVoList) {
            MasterPlanQuarterItem newQuarterItem = MasterPlanQuarterItem.builder()
                    .id(IdUtil.getSnowflakeNextIdStr()) // 生成新的ID
                    .productionNumber(originalQuarterItem.getProductionNumber())
                    .masterPlanQuarterId(originalQuarterItem.getMasterPlanQuarterId())
                    .modelId(originalQuarterItem.getModelId())
                    .modelCode(originalQuarterItem.getModelCode())
                    .styleClassifyId(originalQuarterItem.getStyleClassifyId())
                    .styleClassifyName(originalQuarterItem.getStyleClassifyName())
                    .brandId(originalQuarterItem.getBrandId())
                    .brandName(originalQuarterItem.getBrandName())
                    .quarterDictionaryDetailName(originalQuarterItem.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(originalQuarterItem.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(originalQuarterItem.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(originalQuarterItem.getStageDictionaryDetailCode())
                    .teamId(splitVo.getTeamId())
                    .teamName(splitVo.getTeamName()) // teamName会在recalculateDependentFields中更新，但这里先设置
                    .teamAllocationNum(splitVo.getTeamAllocationNum())
                    .planLaunchDate(originalQuarterItem.getPlanLaunchDate()) // 沿用原计划项的启动日期
                    .actualLaunchDate(originalQuarterItem.getActualLaunchDate()) // 沿用原计划项的实际启动日期
                    .build();

            // 为新创建的项重新计算依赖字段，包括班组信息校验
            this.recalculateDependentFields(newQuarterItem, quarter);
            newQuarterItems.add(newQuarterItem);
        }
        quarterItemBiz.saveBatch(newQuarterItems);

        // 3. 统一校验总分配数量并更新主计划状态，同时触发后续流程
        this.updateQuarterStatusAndTriggerNextStep(quarter, originalQuarterItem); // 传入originalQuarterItem以确保其最新状态被考虑

        // 4. 拆分操作会改变计划项的分配情况，因此需要清除下游月度计划数据
        masterPlanMonthlyService.cleanMonthlyPlanByQuarterId(quarter.getId());

        return true;
    }

    @Override
    public PageInfo<MasterPlanQuarterViewDto> queryMasterPlanQuarterPage(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto) {
        MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto = getMasterPlanQuarterItemQueryDto(queryMasterPlanQuarterDto);
        PageInfo<MasterPlanQuarterItemViewDto> page = quarterItemBiz.queryMasterPlanQuarterItemPage(queryMasterPlanQuarterItemDto);
        if (page == null || CollUtil.isEmpty(page.getList())) {
            return null;
        }
        List<MasterPlanQuarterItemViewDto> quarterItemList = page.getList();
        List<String> quarterIds = quarterItemList.stream()
                .map(MasterPlanQuarterItemViewDto::getMasterPlanQuarterId)
                .distinct()
                .toList();
        List<MasterPlanQuarter> quarterList = quarterBiz.listByIds(quarterIds);
        Map<String, MasterPlanQuarter> quarterMap = Optional.ofNullable(quarterList).orElseGet(List::of).stream()
                .collect(Collectors.toMap(MasterPlanQuarter::getId, v -> v));

        List<MasterPlanQuarterViewDto> quarterViewDtoList = MasterPlanQuarterMapper.INSTANCE.itemViewDtoList2ViewDtoList(quarterItemList);

        this.masterPlanQuarterResultHandle(quarterMap, quarterViewDtoList);

        PageInfo<MasterPlanQuarterViewDto> resPage = MasterPlanQuarterMapper.INSTANCE.viewPage2ViewPage(page);
        resPage.setList(quarterViewDtoList);
        return resPage;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateItem(String itemId, String teamId, Integer teamAllocationNum, LocalDate planLaunchDate) {
        MasterPlanQuarterModifyDto modifyDto = MasterPlanQuarterModifyDto.builder()
                .id(itemId)
                .teamId(teamId)
                .teamAllocationNum(teamAllocationNum)
                .planLaunchDate(planLaunchDate)
                .build();

        if (ObjUtil.isNotNull(planLaunchDate) && planLaunchDate.isBefore(LocalDate.now())) {
            throw new ServiceException("计划启动时间不能小于当前时间");
        }

        // 1. 数据准备: 获取实体
        MasterPlanQuarterItem quarterItem = quarterItemBiz.getById(modifyDto.getId());
        if (quarterItem == null) {
            throw new ServiceException("未找到该记录");
        }
        MasterPlanQuarter quarter = quarterBiz.getById(quarterItem.getMasterPlanQuarterId());
        if (quarter == null) {
            throw new ServiceException("主计划-季度计划不存在");
        }

        // 记录原始值，用于判断是否需要清除下游数据
        MasterPlanQuarterItem originalQuarterItemSnapshot = quarterItemBiz.getById(modifyDto.getId()); // 获取原始对象快照
        MasterPlanQuarter originalQuarterSnapshot = quarterBiz.getById(originalQuarterItemSnapshot.getMasterPlanQuarterId()); // 获取原始对象快照

        // 2. 刷新并校验款式产能
        refreshAndValidateProductionCapacity(quarter);

        // 3. 应用变更: 将 DTO 的变更应用到 item 实体
        applyChangesFromDto(modifyDto, quarterItem);

        // 4. 统一计算: 一次性完成所有相关字段的计算
        recalculateDependentFields(quarterItem, quarter);

        // 5. 判断是否需要清除下游数据
        boolean shouldCleanDownstream = hasRelevantFieldsChanged(originalQuarterItemSnapshot, quarterItem, originalQuarterSnapshot, quarter);

        // 6. 数据持久化
        quarterItemBiz.updateById(quarterItem);
        this.updateQuarterStatusAndTriggerNextStep(quarter, quarterItem);

        // 7. 如果需要，清除下游数据
        if (shouldCleanDownstream) {
            masterPlanMonthlyService.cleanMonthlyPlanByQuarterId(quarter.getId());
        }

        return true;
    }

    @Override
    public void refreshMasterPlan(List<String> productionNumberList) {
        if (CollUtil.isEmpty(productionNumberList)) {
            return;
        }

        // 生成 生产产能
        Map<String, BigDecimal> productionCapacityMap = productionCapacityService.genProductionCapacityAndGet(productionNumberList);

        List<ProductionOrder> productionOrderList = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().productionNumberList(productionNumberList).build());

        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(productionCapacityMap.keySet().stream().toList()).build());
        Map<String, Model> modelMap = modelList.stream()
                .collect(Collectors.toMap(Model::getId, v -> v));

        List<MasterPlanQuarter> quarterList = quarterBiz.queryList(MasterPlanQuarterQueryDto.builder().productionNumberList(productionNumberList).build());
        Map<String, MasterPlanQuarter> quarterMap = Optional.ofNullable(quarterList).orElseGet(List::of).stream()
                .collect(Collectors.toMap(MasterPlanQuarter::getProductionNumber, v -> v));

        Map<String, List<OrderDetailsViewDto>> productionSalesOrderDetailMap = this.getProductionSalesOrderDetailList(productionOrderList);

        List<MasterPlanQuarter> addQuarterList = new ArrayList<>();
        List<MasterPlanQuarterItem> addQuarterItemList = new ArrayList<>();
        List<MasterPlanQuarterSize> addQuarterSizeList = new ArrayList<>();
        List<MasterPlanQuarterSizeDetail> addQuarterSizeDetailList = new ArrayList<>();
        for (ProductionOrder productionOrder : productionOrderList) {
            BigDecimal productionCapacity = productionCapacityMap.getOrDefault(productionOrder.getModelId(), BigDecimal.ZERO);
            List<OrderDetailsViewDto> orderDetailsList = productionSalesOrderDetailMap.getOrDefault(productionOrder.getProductionNumber(), new ArrayList<>());
            if (CollUtil.isEmpty(orderDetailsList)) {
                continue;
            }

            String masterPlanQuarterId = IdUtil.getSnowflakeNextIdStr();
            MasterPlanQuarter quarter = quarterMap.get(productionOrder.getProductionNumber());
            if (quarter == null) {
                Model model = modelMap.get(productionOrder.getModelId());
                Integer totalOrderNum = orderDetailsList.stream().mapToInt(mti -> Math.toIntExact(mti.getNumber())).sum();
                addQuarterList.add(MasterPlanQuarter.builder()
                        .id(masterPlanQuarterId)
                        .productionNumber(productionOrder.getProductionNumber())
                        .modelId(productionOrder.getModelId())
                        .modelCode(productionOrder.getModelCode())
                        .styleClassifyId(model.getStyleClassifyId())
                        .styleClassifyName(model.getStyleClassifyName())
                        .brandId(model.getBrandId())
                        .brandName(model.getBrandName())
                        .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                        .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                        .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                        .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                        .planStatus(MasterPlanStatusEnum.WAIT.getCode())
                        .totalOrderNum(totalOrderNum)
                        .remainingNum(totalOrderNum)
                        .kittingStatus(false)
                        .productionCapacity(productionCapacity)
                        .build());

                addQuarterItemList.add(
                        MasterPlanQuarterItem.builder()
                                .productionNumber(productionOrder.getProductionNumber())
                                .masterPlanQuarterId(masterPlanQuarterId)
                                .modelId(productionOrder.getModelId())
                                .modelCode(productionOrder.getModelCode())
                                .styleClassifyId(model.getStyleClassifyId())
                                .styleClassifyName(model.getStyleClassifyName())
                                .brandId(model.getBrandId())
                                .brandName(model.getBrandName())
                                .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                                .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                                .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                                .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                                .teamId(null)
                                .teamName(null)
                                .teamAllocationNum(0)
                                .planLaunchDate(null)
                                .actualLaunchDate(null)
                                .dailyTargetOutput(0)
                                .productionCycle(0)
                                .planOfflineDate(null)
                                .build()
                );


                Map<String, List<OrderDetailsViewDto>> orderDetailsMap = orderDetailsList.stream()
                        .collect(Collectors.groupingBy(j -> j.getArticleNo() + "-" + j.getCountryCode() + "-" + j.getDeliveryDate()));

                for (Map.Entry<String, List<OrderDetailsViewDto>> entry : orderDetailsMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
                    String masterQuarterSizeId = IdUtil.getSnowflakeNextIdStr();
                    OrderDetailsViewDto tmpView = entry.getValue().get(0);
                    addQuarterSizeList.add(MasterPlanQuarterSize.builder()
                            .id(masterQuarterSizeId)
                            .productionNumber(productionOrder.getProductionNumber())
                            .masterPlanQuarterId(masterPlanQuarterId)
                            .countryCode(tmpView.getCountryCode())
                            .countryName(tmpView.getCountryName())
                            .deliveryTime(tmpView.getDeliveryDate())
                            .articleNo(tmpView.getArticleNo())
                            .articleNoSuitJoint(tmpView.getArticleNoSuitJoint())
                            .colour(tmpView.getColour())
                            .build());

                    Map<String, List<OrderDetailsViewDto>> measureMaps = entry.getValue().stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures));
                    for (Map.Entry<String, List<OrderDetailsViewDto>> measureEntry : measureMaps.entrySet()) {
                        Integer totalNum = measureEntry.getValue().stream().mapToInt(mti -> Math.toIntExact(mti.getNumber())).sum();
                        addQuarterSizeDetailList.add(MasterPlanQuarterSizeDetail.builder()
                                .id(IdUtil.getSnowflakeNextIdStr())
                                .productionNumber(productionOrder.getProductionNumber())
                                .masterPlanQuarterId(masterPlanQuarterId)
                                .masterPlanQuarterSizeId(masterQuarterSizeId)
                                .measures(measureEntry.getKey())
                                .totalNum(totalNum)
                                .remainingNum(totalNum)
                                .build());
                    }
                }
            }
        }

        if (!CollUtil.isEmpty(addQuarterList)) {
            quarterBiz.saveBatch(addQuarterList);
        }
        if (!CollUtil.isEmpty(addQuarterItemList)) {
            quarterItemBiz.saveBatch(addQuarterItemList);
        }
        if (!CollUtil.isEmpty(addQuarterSizeList)) {
            quarterSizeBiz.saveBatch(addQuarterSizeList);
        }
        if (!CollUtil.isEmpty(addQuarterSizeDetailList)) {
            quarterSizeDetailBiz.saveBatch(addQuarterSizeDetailList);
        }
    }

    @Override
    public Boolean refreshMasterPlanByIds(List<String> idList) {
        List<MasterPlanQuarterItem> quarterItemList = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(quarterItemList)) {
            throw new ServiceException("季度计划数据不存在");
        }

        List<String> productionNumberList = quarterItemList.stream().map(MasterPlanQuarterItem::getProductionNumber).distinct().toList();
        if (CollUtil.isEmpty(productionNumberList)) {
            throw new ServiceException("生产订单数据不存在");
        }

        List<ProductionOrder> productionOrderList = productionOrderBiz.queryList(ProductionOrderQueryDto.builder().productionNumberList(productionNumberList).build());
        if (CollUtil.isEmpty(productionOrderList)) {
            throw new ServiceException("计划对应生产订单数据不存在");
        }

        // 1. 获取所有相关的季度计划主表ID
        List<String> masterPlanQuarterIds = quarterItemList.stream()
                .map(MasterPlanQuarterItem::getMasterPlanQuarterId)
                .distinct()
                .toList();

        // 2. 获取现有的季度计划主表数据
        List<MasterPlanQuarter> existingQuarterList = quarterBiz.listByIds(masterPlanQuarterIds);
        Map<String, MasterPlanQuarter> existingQuarterMap = existingQuarterList.stream()
                .collect(Collectors.toMap(MasterPlanQuarter::getId, Function.identity()));
        Map<String, MasterPlanQuarter> existingQuarterByProductionNumberMap = existingQuarterList.stream()
                .collect(Collectors.toMap(MasterPlanQuarter::getProductionNumber, Function.identity()));

        // 3. 获取现有的季度计划尺寸和尺寸明细数据
        List<MasterPlanQuarterSize> existingQuarterSizeList = quarterSizeBiz.queryList(MasterPlanQuarterSizeQueryDto.builder().masterPlanQuarterIdList(masterPlanQuarterIds).build());
        Map<String, List<MasterPlanQuarterSize>> existingQuarterSizeMap = existingQuarterSizeList.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSize::getMasterPlanQuarterId));

        List<MasterPlanQuarterSizeDetail> existingQuarterSizeDetailList = quarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder().masterPlanQuarterIdList(masterPlanQuarterIds).build());
        Map<String, List<MasterPlanQuarterSizeDetail>> existingQuarterSizeDetailMap = existingQuarterSizeDetailList.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSizeDetail::getMasterPlanQuarterId));

        // 4. 获取最新的生产订单销售明细数据
        Map<String, List<OrderDetailsViewDto>> latestProductionSalesOrderDetailMap = this.getProductionSalesOrderDetailList(productionOrderList);

        List<String> productionNumbersToRefresh = new ArrayList<>();

        // 5. 遍历生产订单，对比数据
        for (ProductionOrder productionOrder : productionOrderList) {
            String productionNumber = productionOrder.getProductionNumber();
            MasterPlanQuarter existingQuarter = existingQuarterByProductionNumberMap.get(productionNumber);
            if (existingQuarter == null) {
                // 如果主计划季度不存在，说明是新数据，需要刷新
                productionNumbersToRefresh.add(productionNumber);
                continue;
            }

            List<OrderDetailsViewDto> latestOrderDetails = latestProductionSalesOrderDetailMap.getOrDefault(productionNumber, Collections.emptyList());

            // 构造最新的季度计划尺寸和尺寸明细的临时表示
            List<MasterPlanQuarterSize> newQuarterSizeList = new ArrayList<>();
            List<MasterPlanQuarterSizeDetail> newQuarterSizeDetailList = new ArrayList<>();
            this.buildTemporaryQuarterSizeData(productionOrder, existingQuarter.getId(), latestOrderDetails, newQuarterSizeList, newQuarterSizeDetailList);

            // 对比现有数据和最新数据
            boolean isChanged = compareQuarterSizeData(
                    existingQuarterSizeMap.getOrDefault(existingQuarter.getId(), Collections.emptyList()),
                    existingQuarterSizeDetailMap.getOrDefault(existingQuarter.getId(), Collections.emptyList()),
                    newQuarterSizeList,
                    newQuarterSizeDetailList
            );

            if (isChanged) {
                productionNumbersToRefresh.add(productionNumber);
            }
        }

        if (CollUtil.isEmpty(productionNumbersToRefresh)) {
            return true; // 没有需要刷新的数据
        }

        // 6. 清理并重新生成数据
        for (String productionNumber : productionNumbersToRefresh) {
            MasterPlanQuarter quarterToClean = existingQuarterByProductionNumberMap.get(productionNumber);

            if (quarterToClean != null) {
                // 清除下游月度计划数据
                masterPlanMonthlyService.cleanMonthlyPlanByQuarterId(quarterToClean.getId());

                // 删除现有的季度计划相关数据
                this.cleanQuarterPlan(quarterToClean.getId());
            }
            // 重新生成季度计划基础数据
            this.refreshMasterPlan(List.of(productionNumber));
        }
        return true;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean scheduleMasterPlanByIds(List<String> idList) {
        List<MasterPlanQuarterItem> quarterItemList = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(quarterItemList)) {
            throw new ServiceException("季度计划数据不存在");
        }

        List<String> quarterIds = quarterItemList.stream()
                .map(MasterPlanQuarterItem::getMasterPlanQuarterId)
                .distinct()
                .toList();

        List<Integer> allowStatus = List.of(MasterPlanStatusEnum.WAIT.getCode(), MasterPlanStatusEnum.DOING.getCode());
        List<MasterPlanQuarter> quarterList = Optional.ofNullable(quarterBiz.listByIds(quarterIds)).orElseGet(List::of)
                .stream().filter(quarter -> allowStatus.contains(quarter.getPlanStatus())).toList();
        if (CollUtil.isEmpty(quarterList)) {
            throw new ServiceException("季度计划数据不存在");
        }

        Map<String, List<MasterPlanQuarterItem>> quarterItemMap = quarterItemList.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterItem::getMasterPlanQuarterId));

        boolean allScheduled = true;
        for (MasterPlanQuarter quarter : quarterList) {
            boolean scheduled = scheduleQuarter(quarter, quarterItemMap.getOrDefault(quarter.getId(), new ArrayList<>()));
            if (!scheduled) {
                allScheduled = false;
            }
        }
        return allScheduled;
    }

    private boolean scheduleQuarter(MasterPlanQuarter quarter, List<MasterPlanQuarterItem> quarterItems) {
        Optional<List<MasterPlanQuarterItem>> scheduledItems = trySingleTeamScheduling(quarter, quarterItems);
        if (scheduledItems.isPresent()) {
            persistSchedule(quarter, quarterItems, scheduledItems.get());
            return true;
        }

        scheduledItems = tryMultiTeamScheduling(quarter);
        if (scheduledItems.isPresent()) {
            persistSchedule(quarter, quarterItems, scheduledItems.get());
            return true;
        }

        return false;
    }

    private void persistSchedule(MasterPlanQuarter quarter, List<MasterPlanQuarterItem> originalItems, List<MasterPlanQuarterItem> scheduledItems) {
        // 1. 清理旧的item
        if (CollUtil.isNotEmpty(originalItems)) {
            quarterItemBiz.removeBatchByIds(originalItems.stream().map(MasterPlanQuarterItem::getId).toList());
        }

        // 2. 准备并计算新 item
        List<MasterPlanQuarterItem> newItemsToSave = new ArrayList<>();
        for (MasterPlanQuarterItem tempItem : scheduledItems) {
            MasterPlanQuarterItem newItem = MasterPlanQuarterItem.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .masterPlanQuarterId(quarter.getId())
                    .productionNumber(quarter.getProductionNumber())
                    .modelId(quarter.getModelId())
                    .modelCode(quarter.getModelCode())
                    .styleClassifyId(quarter.getStyleClassifyId())
                    .styleClassifyName(quarter.getStyleClassifyName())
                    .brandId(quarter.getBrandId())
                    .brandName(quarter.getBrandName())
                    .quarterDictionaryDetailName(quarter.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(quarter.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(quarter.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(quarter.getStageDictionaryDetailCode())
                    .teamId(tempItem.getTeamId())
                    .teamAllocationNum(tempItem.getTeamAllocationNum())
                    .planLaunchDate(tempItem.getPlanLaunchDate())
                    .build();
            // 统一计算衍生字段
            recalculateDependentFields(newItem, quarter);
            newItemsToSave.add(newItem);
        }

        if (CollUtil.isNotEmpty(newItemsToSave)) {
            // 3. 批量持久化
            quarterItemBiz.saveBatch(newItemsToSave);

            // 4. 触发主计划状态更新和后续流程
            // The last item is sufficient to trigger the update logic which re-fetches all items.
            updateQuarterStatusAndTriggerNextStep(quarter, newItemsToSave.get(newItemsToSave.size() - 1));

            log.info("排产成功：quarterId={}, items={}", quarter.getId(), JSONUtil.toJsonStr(newItemsToSave));
        }
    }

    private Optional<List<MasterPlanQuarterItem>> tryMultiTeamScheduling(MasterPlanQuarter quarter) {
        // 刷新并验证生产能力
        refreshAndValidateProductionCapacity(quarter);

        // 获取季度计划尺寸和尺寸明细
        Pair<List<MasterPlanQuarterSize>, List<MasterPlanQuarterSizeDetail>> sizePair = this.getQuarterSizeAndDetails(quarter.getId());
        List<MasterPlanQuarterSize> quarterSizeList = sizePair.getLeft();
        List<MasterPlanQuarterSizeDetail> quarterSizeDetailList = sizePair.getRight();
        if (CollUtil.isEmpty(quarterSizeList) || CollUtil.isEmpty(quarterSizeDetailList)) {
            return Optional.empty();
        }

        BigDecimal productionCapacity = quarter.getProductionCapacity();
        if (productionCapacity.compareTo(BigDecimal.ZERO) <= 0 || StrUtil.isBlank(quarter.getStyleClassifyId()) || StrUtil.isBlank(quarter.getQuarterDictionaryDetailCode())) {
            return Optional.empty();
        }

        // 根据产能、品类和季度查询所有匹配的班组
        List<TeamPositioning> teamPositioningList = teamPositioningService.queryOptionList(productionCapacity, Set.of(quarter.getStyleClassifyId()), Set.of(quarter.getQuarterDictionaryDetailCode()));
        if (CollUtil.isEmpty(teamPositioningList)) {
            return Optional.empty();
        }

        // 获取最优班组的有序列表
        Map<LocalDate, Map<Integer, List<TeamPositioning>>> teamPositioningMap = this.teamPositioningMapHandle(teamPositioningList);
        List<TeamPositioning> sortedTeams = teamPositioningMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey()) // Sort by date
                .flatMap(m -> m.getValue().entrySet().stream().sorted(Map.Entry.<Integer, List<TeamPositioning>>comparingByKey().reversed())) // Sort by people count
                .flatMap(e -> e.getValue().stream())
                .collect(Collectors.toList());

        if (CollUtil.isEmpty(sortedTeams)) {
            return Optional.empty();
        }

        // 贪心策略：逐个添加班组，直到满足交期
        List<MasterPlanQuarterItem> selectedItems = new ArrayList<>();
        for (TeamPositioning team : sortedTeams) {
            // 创建一个新的 quarterItem 来代表这个班组的分配
            MasterPlanQuarterItem newItem = new MasterPlanQuarterItem();
            newItem.setTeamId(team.getId());
            newItem.setTeamName(team.getLineName());
            newItem.setTeamPeopleNum(team.getPeopleNumber());
            newItem.setPlanLaunchDate(teamPositioningMap.entrySet().stream()
                    .filter(entry -> entry.getValue().values().stream().anyMatch(list -> list.contains(team)))
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElse(LocalDate.now())); // 理论上总能找到

            selectedItems.add(newItem);

            // 临时按人数比例分配数量用于计算
            int totalPeople = selectedItems.stream().mapToInt(MasterPlanQuarterItem::getTeamPeopleNum).sum();
            if (totalPeople <= 0) {
                continue;
            }

            for (MasterPlanQuarterItem item : selectedItems) {
                double ratio = (double) item.getTeamPeopleNum() / totalPeople;
                int allocatedNum = (int) Math.round(quarter.getRemainingNum() * ratio);
                item.setTeamAllocationNum(allocatedNum);
            }
            // 确保总数正确
            int totalAllocated = selectedItems.stream().mapToInt(MasterPlanQuarterItem::getTeamAllocationNum).sum();
            int diff = quarter.getRemainingNum() - totalAllocated;
            if (diff != 0) {
                selectedItems.get(0).setTeamAllocationNum(selectedItems.get(0).getTeamAllocationNum() + diff);
            }

            // 计算组合排产情况
            List<MasterPlanQuarterDeliveryViewDto> deliveryList = this.calculateAndAssembleDeliveryList(selectedItems, quarter, quarterSizeList, quarterSizeDetailList);
            if (CollUtil.isEmpty(deliveryList)) {
                continue;
            }

            // 检查是否满足所有交期
            if (this.isAllSatisfiedDeliveryTime(deliveryList)) {
                return Optional.of(selectedItems);
            }
        }

        return Optional.empty();
    }

    private Optional<List<MasterPlanQuarterItem>> trySingleTeamScheduling(MasterPlanQuarter quarter, List<MasterPlanQuarterItem> quarterItems) {
        // 刷新并验证生产能力
        refreshAndValidateProductionCapacity(quarter);

        // 获取季度计划尺寸和尺寸明细（后面班组排产校验）
        Pair<List<MasterPlanQuarterSize>, List<MasterPlanQuarterSizeDetail>> sizePair = this.getQuarterSizeAndDetails(quarter.getId());
        List<MasterPlanQuarterSize> quarterSizeList = sizePair.getLeft();
        List<MasterPlanQuarterSizeDetail> quarterSizeDetailList = sizePair.getRight();
        if (CollUtil.isEmpty(quarterSizeList) || CollUtil.isEmpty(quarterSizeDetailList)) {
            return Optional.empty();
        }

        String styleClassifyId = quarter.getStyleClassifyId();
        String quarterCode = quarter.getQuarterDictionaryDetailCode();
        BigDecimal productionCapacity = quarter.getProductionCapacity();
        if (productionCapacity.compareTo(BigDecimal.ZERO) <= 0 || StrUtil.isBlank(styleClassifyId) || StrUtil.isBlank(quarterCode)) {
            return Optional.empty();
        }

        // 根据产能 品类和季度查询匹配班组
        List<TeamPositioning> teamPositioningList = teamPositioningService.queryOptionList(productionCapacity, Set.of(styleClassifyId), Set.of(quarterCode));
        if (CollUtil.isEmpty(teamPositioningList)) {
            return Optional.empty();
        }

        // 获取最优班组ID 以及下线时间集合 ：接下来 先为当前季度计划匹配单个班组
        Map<LocalDate, Map<Integer, List<TeamPositioning>>> teamPositioningMap = this.teamPositioningMapHandle(teamPositioningList);
        for (Map.Entry<LocalDate, Map<Integer, List<TeamPositioning>>> entry : teamPositioningMap.entrySet()) {
            LocalDate planLaunchDate = entry.getKey();
            Map<Integer, List<TeamPositioning>> teamMap = entry.getValue();
            if (CollUtil.isEmpty(teamMap)) {
                continue;
            }
            for (Map.Entry<Integer, List<TeamPositioning>> teamEntry : teamMap.entrySet()) {
                List<TeamPositioning> teamList = teamEntry.getValue();
                if (CollUtil.isEmpty(teamList)) {
                    continue;
                }

                TeamPositioning team = teamList.get(0);
                MasterPlanQuarterItem quarterItem = quarterItems.get(0);
                quarterItem.setTeamId(team.getId());
                quarterItem.setTeamName(team.getLineName());
                quarterItem.setTeamPeopleNum(team.getPeopleNumber());
                // 获取当前班组的分配数量: 全部排产
                quarterItem.setTeamAllocationNum(quarter.getRemainingNum());
                quarterItem.setPlanLaunchDate(planLaunchDate);

                // 计算单个班组排产情况
                List<MasterPlanQuarterDeliveryViewDto> deliveryList = this.calculateAndAssembleDeliveryList(Lists.list(quarterItem), quarter, quarterSizeList, quarterSizeDetailList);
                if (CollUtil.isEmpty(deliveryList)) {
                    // 正常是会有数据的
                    continue;
                }

                // 2. 实现判断逻辑
                boolean allSatisfied = this.isAllSatisfiedDeliveryTime(deliveryList);
                if (allSatisfied) {
                    return Optional.of(Lists.list(quarterItem));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<MasterPlanQuarterDeliveryViewDto> queryDeliveryList(String id) {
        return this.queryDeliveryListBatch(List.of(id)).getOrDefault(id, List.of());
    }





    /**
     * 获取季度计划尺寸和尺寸明细列表
     *
     * @param masterPlanQuarterId 季度计划主表ID
     * @return Pair<List < MasterPlanQuarterSize>, List<MasterPlanQuarterSizeDetail>>
     */
    private Pair<List<MasterPlanQuarterSize>, List<MasterPlanQuarterSizeDetail>> getQuarterSizeAndDetails(String masterPlanQuarterId) {
        MasterPlanQuarterSizeQueryDto queryDto = MasterPlanQuarterSizeQueryDto.builder()
                .masterPlanQuarterId(masterPlanQuarterId)
                .build();

        queryDto.setSortColumn("+deliveryTime");
        List<MasterPlanQuarterSize> quarterSizeList = quarterSizeBiz.queryList(queryDto);

        List<MasterPlanQuarterSizeDetail> quarterSizeDetailList = quarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder()
                .masterPlanQuarterId(masterPlanQuarterId).build());

        return Pair.of(quarterSizeList, quarterSizeDetailList);
    }

    /**
     * 计算并组装交付列表
     *
     * @param finalQuarterItemList  已分配的季度计划项列表
     * @param masterPlanQuarter     季度计划主表
     * @param quarterSizeList       季度计划尺寸列表
     * @param quarterSizeDetailList 季度计划尺寸明细列表
     * @return 交付列表
     */
    private List<MasterPlanQuarterDeliveryViewDto> calculateAndAssembleDeliveryList(List<MasterPlanQuarterItem> finalQuarterItemList,
                                                                                    MasterPlanQuarter masterPlanQuarter,
                                                                                    List<MasterPlanQuarterSize> quarterSizeList,
                                                                                    List<MasterPlanQuarterSizeDetail> quarterSizeDetailList) {
        List<MasterPlanQuarterDeliveryViewDto> deliveryViewDtoList = new ArrayList<>();
        Map<LocalDate, List<MasterPlanQuarterSize>> deliveryTimeMap = quarterSizeList.stream().collect(Collectors.groupingBy(MasterPlanQuarterSize::getDeliveryTime));
        for (LocalDate deliveryTime : deliveryTimeMap.keySet()) {
            List<MasterPlanQuarterSize> deliveryTimeQuarterSizeList = deliveryTimeMap.get(deliveryTime);
            if (CollUtil.isEmpty(deliveryTimeQuarterSizeList)) {
                continue;
            }

            int totalMeasuresNum = 0;
            for (MasterPlanQuarterSize quarterSize : deliveryTimeQuarterSizeList) {
                totalMeasuresNum += quarterSizeDetailList.stream()
                        .filter(quarterSizeDetail -> quarterSizeDetail.getMasterPlanQuarterSizeId().equals(quarterSize.getId()))
                        .mapToInt(MasterPlanQuarterSizeDetail::getTotalNum)
                        .sum();
            }

            // 计算理论下线日期和生产周期
            Pair<LocalDate, Integer> result = this.calculatePlanOfflineDateAndCycle(finalQuarterItemList, masterPlanQuarter, totalMeasuresNum);
            LocalDate planOfflineDate = result.getLeft();
            Integer productionCycle = result.getRight();

            deliveryViewDtoList.add(MasterPlanQuarterDeliveryViewDto.builder()
                    .deliveryTime(deliveryTime)
                    .totalNum(totalMeasuresNum)
                    .planOfflineDate(planOfflineDate) // 添加理论下线日期
                    .productionCycle(productionCycle) // 添加生产周期
                    .build());
        }

        return deliveryViewDtoList;
    }

    /**
     * 根据班组分配情况计算理论下线日期和生产周期
     *
     * @param quarterItemList   已分配的季度计划项列表
     * @param masterPlanQuarter 季度计划主表
     * @param totalNum          交付总数
     * @return 包含理论下线日期和生产周期的Pair
     */
    private Pair<LocalDate, Integer> calculatePlanOfflineDateAndCycle(List<MasterPlanQuarterItem> quarterItemList, MasterPlanQuarter masterPlanQuarter, int totalNum) {
        if (CollUtil.isEmpty(quarterItemList)) {
            return Pair.of(null, 0);
        }

        Map<String, Integer> dailyTargetOutputMap = getStringIntegerMap(quarterItemList, masterPlanQuarter);

        if (quarterItemList.size() == 1) {
            // 单个班组生产
            MasterPlanQuarterItem item = quarterItemList.get(0);
            LocalDate planLaunchDate = item.getPlanLaunchDate();
            if (planLaunchDate == null) {
                planLaunchDate = LocalDate.now();
            }

            // 分配数量 = 订单数量 (这里直接使用totalNum)

            // 生产周期 = (分配数 / 班组日产能)
            Integer dailyTargetOutput = dailyTargetOutputMap.get(item.getTeamId());
            int productionCycle = 0;
            if (dailyTargetOutput != null && dailyTargetOutput > 0) {
                productionCycle = BigDecimal.valueOf(totalNum).divide(BigDecimal.valueOf(dailyTargetOutput), 0, RoundingMode.HALF_UP).intValue();
            }

            // 理论下线日期 = 计划上线日期 + 生产周期 * (1 + 1/7)
            int planLaunchDays = productionCycle + productionCycle / 7; // (1 + 1/7) = 8/7
            LocalDate planOfflineDate = planLaunchDate.plusDays(planLaunchDays);

            return Pair.of(planOfflineDate, productionCycle);
        } else {
            // 多个班组一起生产
            // 找出最大的“计划上线日期”作为 D上An
            LocalDate maxLaunchDate = quarterItemList.stream()
                    .map(MasterPlanQuarterItem::getPlanLaunchDate) // <-- 使用 getPlanLaunchDate
                    .max(LocalDate::compareTo).orElse(LocalDate.now());

            // 计算总日产能
            int totalDailyTargetOutput = dailyTargetOutputMap.values().stream().mapToInt(Integer::intValue).sum();

            // 计算每个班组的“计划上线日期”
            Map<String, LocalDate> teamPlanLaunchDateMap = new HashMap<>();
            for (MasterPlanQuarterItem item : quarterItemList) {
                teamPlanLaunchDateMap.put(item.getTeamId(), item.getPlanLaunchDate()); // <-- 使用 getPlanLaunchDate
            }

            // 计算合作生产订单数
            BigDecimal cooperationProductionOrderCount = BigDecimal.valueOf(totalNum); // S
            for (MasterPlanQuarterItem item : quarterItemList) {
                Integer dailyOutput = dailyTargetOutputMap.get(item.getTeamId());
                LocalDate planLaunchDate = teamPlanLaunchDateMap.get(item.getTeamId());

                // 计算 (D上An - D上Ai)
                long daysDiff = java.time.temporal.ChronoUnit.DAYS.between(planLaunchDate, maxLaunchDate); // <-- 使用 maxLaunchDate
                if (daysDiff > 0 && dailyOutput != null && dailyOutput > 0) {
                    cooperationProductionOrderCount = cooperationProductionOrderCount.subtract(BigDecimal.valueOf(daysDiff).multiply(BigDecimal.valueOf(dailyOutput)));
                }
            }

            if (cooperationProductionOrderCount.compareTo(BigDecimal.ZERO) <= 0) {
                // 合作生产订单数 <= 0, 返回null和0表示无法满足产能
                return Pair.of(null, 0);
            }

            // 计算合作生产周期
            int cooperationProductionCycle = 0;
            if (totalDailyTargetOutput > 0) {
                cooperationProductionCycle = cooperationProductionOrderCount.divide(BigDecimal.valueOf(totalDailyTargetOutput), 0, RoundingMode.HALF_UP).intValue();
            }

            // 理论下线日期 = D上An + 合作生产周期 * (1 + 1/7)
            int planLaunchDays = cooperationProductionCycle + cooperationProductionCycle / 7; // (1 + 1/7) = 8/7
            LocalDate planOfflineDate = maxLaunchDate.plusDays(planLaunchDays); // <-- 使用 maxLaunchDate

            return Pair.of(planOfflineDate, cooperationProductionCycle);
        }
    }

    private static Map<String, Integer> getStringIntegerMap(List<MasterPlanQuarterItem> quarterItemList, MasterPlanQuarter masterPlanQuarter) {
        BigDecimal productionCapacity = masterPlanQuarter.getProductionCapacity();
        Map<String, Integer> dailyTargetOutputMap = new HashMap<>();
        for (MasterPlanQuarterItem item : quarterItemList) {
            if (item.getTeamPeopleNum() != null && productionCapacity != null) {
                int dailyOutput = productionCapacity.multiply(BigDecimal.valueOf(item.getTeamPeopleNum())).multiply(BigDecimal.valueOf(10)).intValue();
                dailyTargetOutputMap.put(item.getTeamId(), dailyOutput);
            } else {
                dailyTargetOutputMap.put(item.getTeamId(), 0);
            }
        }
        return dailyTargetOutputMap;
    }


    private Map<LocalDate, Map<Integer, List<TeamPositioning>>> teamPositioningMapHandle(List<TeamPositioning> teamPositioningList) {
        // 1. 获取所有班组的ID
        List<String> teamIdList = teamPositioningList.stream().map(TeamPositioning::getId).toList();

        // 2. 查询每个班组最新的计划下线日期
        List<MasterPlanQuarterItem> latestOfflineItems = Optional.ofNullable(quarterItemBiz.queryLatestPlanOfflineDateByTeamIds(teamIdList))
                .orElseGet(List::of).stream()
                .filter(item -> item.getPlanOfflineDate() != null && StrUtil.isNotBlank(item.getTeamId()))
                .toList();

        // 将最新下线日期映射到班组ID，如果同一班组有多条记录，取第一条（因为是按最新日期查询的，所以默认是最新）。
        Map<String, LocalDate> teamIdToLatestOfflineDateMap = latestOfflineItems.stream()
                .collect(Collectors.toMap(MasterPlanQuarterItem::getTeamId, MasterPlanQuarterItem::getPlanOfflineDate, (existing, replacement) -> existing));

        // 3. 构建结果Map，并进行排序
        // 为了解决编译器泛型推断问题，将内部的groupingBy提取出来
        Collector<TeamPositioning, ?, Map<Integer, List<TeamPositioning>>> downstream =
                Collectors.groupingBy(TeamPositioning::getPeopleNumber,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.toList());

        return teamPositioningList.stream()
                .collect(Collectors.groupingBy(
                        team -> teamIdToLatestOfflineDateMap.getOrDefault(team.getId(), LocalDate.now()),
                        TreeMap::new,
                        downstream
                ));
    }

    private Map<String, List<OrderDetailsViewDto>> getProductionSalesOrderDetailList(List<ProductionOrder> productionOrderList) {
        List<String> productionOrderIds = productionOrderList.stream()
                .map(ProductionOrder::getId)
                .distinct()
                .toList();

        //获取生产订单加数
        List<OrderAddQuantity> allArderAddQuantityList = orderAddQuantityBiz.queryList(OrderAddQuantityQueryDto.builder()
                .productionOrderIdList(productionOrderIds).build());
        Map<String, List<OrderAddQuantity>> productionOrderIdOrderAddQuantityMap = Optional.ofNullable(allArderAddQuantityList).orElseGet(List::of)
                .stream().collect(Collectors.groupingBy(OrderAddQuantity::getProductionOrderId));

        // 查询销售订单和生产订单中间表
        List<OrderProductionLink> orderProductionLinks = orderProductionLinkBiz.queryList(OrderProductionLinkQueryDto.builder()
                .productionOrderIdList(productionOrderIds).build());

        List<String> allOrderIdList = Optional.ofNullable(orderProductionLinks).orElseGet(List::of).stream()
                .map(OrderProductionLink::getOrderId).distinct().toList();

        List<Order> allOrderList = orderBiz.queryList(OrderQueryDto.builder().idList(allOrderIdList).build());
        Map<String, Order> orderIdOrderMap = allOrderList.stream().collect(Collectors.toMap(Order::getId, v -> v));

        List<OrderDetails> allOrderDetailsList = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(allOrderIdList).build());
        Map<String, List<OrderDetails>> orderIdOrderDetailMap = allOrderDetailsList.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId));


        Map<String, List<String>> productionOrderIdOrderIdMap = Optional.ofNullable(orderProductionLinks).orElseGet(List::of).stream()
                .collect(Collectors.groupingBy(OrderProductionLink::getProductionOrderId, Collectors.mapping(OrderProductionLink::getOrderId, Collectors.toList())));

        Map<String, List<OrderDetails>> productionNumberOrderDetailMap = new HashMap<>();
        for (ProductionOrder productionOrder : productionOrderList) {
            List<String> orderIdList = productionOrderIdOrderIdMap.get(productionOrder.getId());
            if (CollUtil.isEmpty(orderIdList)) {
                continue;
            }

            List<String> finalOrderList = allOrderList.stream()
                    .filter(i -> orderIdList.contains(i.getId()) && ObjUtil.equals(i.getOrderBatch(), productionOrder.getLastOrderBatch()))
                    .map(Order::getId)
                    .distinct()
                    .toList();
            if (CollUtil.isEmpty(finalOrderList)) {
                continue;
            }

            List<OrderAddQuantity> orderAddQuantityList = productionOrderIdOrderAddQuantityMap.get(productionOrder.getId());
            for (String orderId : finalOrderList) {
                List<OrderDetails> orderDetailsList = orderIdOrderDetailMap.get(orderId);

                if (CollUtil.isNotEmpty(orderAddQuantityList)) {
                    orderDetailsList.addAll(orderAddQuantityList.stream().map(addQuantity -> OrderDetails.builder()
                            .id(null)
                            .orderId(orderId)
                            .styleId(addQuantity.getStyleId())
                            .articleNo(addQuantity.getArticleNo())
                            .articleNoSuitJoint(addQuantity.getArticleNoSuitJoint())
                            .colour(addQuantity.getColour())
                            .measures(addQuantity.getMeasures())
                            .number(addQuantity.getNumber())
                            .build()).toList());
                }

                productionNumberOrderDetailMap.put(productionOrder.getProductionNumber(), orderDetailsList);
            }
        }

        Map<String, List<OrderDetailsViewDto>> productionNumberOrderDetailViewMap = new HashMap<>();
        for (String productionNumber : productionNumberOrderDetailMap.keySet()) {
            List<OrderDetails> orderDetailsList = productionNumberOrderDetailMap.get(productionNumber);
            List<OrderDetailsViewDto> orderDetailsViewList = OrderDetailsMapper.INSTANCE.entityList2ViewDtoList(orderDetailsList);
            for (OrderDetailsViewDto orderDetailsViewDto : orderDetailsViewList) {
                Order order = orderIdOrderMap.get(orderDetailsViewDto.getOrderId());
                if (order != null) {
                    orderDetailsViewDto.setCountryCode(order.getCountryCode());
                    orderDetailsViewDto.setCountryName(order.getCountryName());
                    orderDetailsViewDto.setDeliveryDate(order.getDeliveryTime());
                }
            }
            productionNumberOrderDetailViewMap.put(productionNumber, orderDetailsViewList);
        }

        return productionNumberOrderDetailViewMap;
    }

    // The completedQuarterGenMonthlyPlanData method was here. Its logic has been refactored and moved into the updateItem method.

    /**
     * 生成月度计划 汇总 明细数据
     *
     * @param quarter
     * @param quarterItemList
     */
    private void genMonthlyPlanData(MasterPlanQuarter quarter, List<MasterPlanQuarterItem> quarterItemList) {
        List<MasterPlanQuarterSize> masterPlanQuarterSizeList = masterPlanQuarterSizeBiz.queryList(MasterPlanQuarterSizeQueryDto.builder()
                .masterPlanQuarterId(quarter.getId()).build());
        Map<String, List<MasterPlanQuarterSize>> quarterSizeMap = Optional.ofNullable(masterPlanQuarterSizeList).orElseGet(List::of).stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSize::getMasterPlanQuarterId));

        List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList = masterPlanQuarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder()
                .masterPlanQuarterId(quarter.getId()).build());
        Map<String, List<MasterPlanQuarterSizeDetail>> quarterSizeDetailMap = Optional.ofNullable(masterPlanQuarterSizeDetailList).orElseGet(List::of).stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSizeDetail::getMasterPlanQuarterSizeId));

        List<MasterPlanMonthly> monthlyList = new ArrayList<>();
        List<MasterPlanMonthlyItem> monthlyItemList = new ArrayList<>();
        List<MasterPlanMonthlyItemSize> monthlyItemSizeList = new ArrayList<>();
        for (MasterPlanQuarterItem quarterItem : quarterItemList) {
            String monthlyId = IdUtil.getSnowflakeNextIdStr();
            monthlyList.add(MasterPlanMonthly.builder()
                    .id(monthlyId)
                    .productionNumber(quarterItem.getProductionNumber())
                    .masterPlanQuarterId(quarter.getId())
                    .masterPlanQuarterItemId(quarterItem.getId())
                    .modelId(quarterItem.getModelId())
                    .modelCode(quarterItem.getModelCode())
                    .styleClassifyId(quarterItem.getStyleClassifyId())
                    .styleClassifyName(quarterItem.getStyleClassifyName())
                    .brandId(quarterItem.getBrandId())
                    .brandName(quarterItem.getBrandName())
                    .quarterDictionaryDetailName(quarter.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(quarter.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(quarter.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(quarter.getStageDictionaryDetailCode())
                    .teamId(quarterItem.getTeamId())
                    .teamName(quarterItem.getTeamName())
                    .planStatus(MasterPlanStatusEnum.WAIT.getCode())
                    .productionCapacity(quarter.getProductionCapacity())
                    .planDailyOutput(quarterItem.getDailyTargetOutput())
                    .planTotalOutput(quarterItem.getTeamAllocationNum())
                    .allocationNum(0)
                    .build()
            );

            List<MasterPlanQuarterSize> quarterSizeList = quarterSizeMap.get(quarterItem.getMasterPlanQuarterId());
            if (CollUtil.isEmpty(quarterSizeList)) {
                continue;
            }

            int monthlyItemSort = 1;
            for (MasterPlanQuarterSize quarterSize : quarterSizeList) {
                List<MasterPlanQuarterSizeDetail> quarterSizeDetailList = quarterSizeDetailMap.get(quarterSize.getId());
                if (CollUtil.isEmpty(quarterSizeDetailList)) {
                    continue;
                }

                String monthlyItemId = IdUtil.getSnowflakeNextIdStr();
                monthlyItemList.add(MasterPlanMonthlyItem.builder()
                        .id(monthlyItemId)
                        .productionNumber(quarterItem.getProductionNumber())
                        .masterPlanQuarterId(quarterSize.getId())
                        .masterPlanMonthlyId(monthlyId)
                        .masterPlanQuarterSizeId(quarterSize.getId())
                        .modelId(quarterItem.getModelId())
                        .modelCode(quarterItem.getModelCode())
                        .styleClassifyId(quarterItem.getStyleClassifyId())
                        .styleClassifyName(quarterItem.getStyleClassifyName())
                        .brandId(quarterItem.getBrandId())
                        .brandName(quarterItem.getBrandName())
                        .quarterDictionaryDetailName(quarter.getQuarterDictionaryDetailName())
                        .quarterDictionaryDetailCode(quarter.getQuarterDictionaryDetailCode())
                        .stageDictionaryDetailName(quarter.getStageDictionaryDetailName())
                        .stageDictionaryDetailCode(quarter.getStageDictionaryDetailCode())
                        .teamId(quarterItem.getTeamId())
                        .teamName(quarterItem.getTeamName())
                        .articleNo(quarterSize.getArticleNo())
                        .colour(quarterSize.getColour())
                        .countryCode(quarterSize.getCountryCode())
                        .countryName(quarterSize.getCountryName())
                        .deliveryTime(quarterSize.getDeliveryTime())
                        .planLaunchDate(null)
                        .planOfflineDate(null)
                        .totalQuantity(0)
                        .sort(monthlyItemSort++)
                        .build());

                for (MasterPlanQuarterSizeDetail quarterSizeDetail : quarterSizeDetailList) {

                    monthlyItemSizeList.add(MasterPlanMonthlyItemSize.builder()
                            .productionNumber(quarterItem.getProductionNumber())
                            .masterPlanQuarterId(quarter.getId())
                            .masterPlanMonthlyId(monthlyId)
                            .masterPlanQuarterSizeId(quarterSize.getId())
                            .masterPlanMonthlyItemId(monthlyItemId)
                            .measures(quarterSizeDetail.getMeasures())
                            .quantity(0)
                            .build());
                }

            }
        }

        if (CollUtil.isNotEmpty(monthlyList)) {
            monthlyBiz.saveBatch(monthlyList);
        }
        if (CollUtil.isNotEmpty(monthlyItemList)) {
            monthlyItemBiz.saveBatch(monthlyItemList);
        }
        if (CollUtil.isNotEmpty(monthlyItemSizeList)) {
            monthlyItemSizeBiz.saveBatch(monthlyItemSizeList);
        }

        // 更新主计划状态
        quarterBiz.updateById(MasterPlanQuarter.builder()
                .id(quarter.getId())
                .planStatus(MasterPlanStatusEnum.COMPLETED.getCode())
                .build());
    }

    /**
     * 刷新并校验主计划的款式产能
     *
     * @param quarter 主计划
     */
    private void refreshAndValidateProductionCapacity(MasterPlanQuarter quarter) {
        List<String> productionNumberList = List.of(quarter.getProductionNumber());
        Map<String, BigDecimal> productionCapacityMap = productionCapacityService.genProductionCapacityAndGet(productionNumberList);
        BigDecimal productionCapacity = Optional.ofNullable(productionCapacityMap).orElseGet(Map::of).getOrDefault(quarter.getModelId(), BigDecimal.ZERO);

        if (productionCapacity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ServiceException("当前款式【" + quarter.getModelCode() + "】未维护产能");
        }

        if (!ObjUtil.equals(quarter.getProductionCapacity(), productionCapacity)) {
            quarter.setProductionCapacity(productionCapacity);
            quarterBiz.updateById(quarter);
        }
    }

    /**
     * 将DTO中的变更应用到实体上
     *
     * @param modifyDto   变更DTO
     * @param quarterItem 季度计划项实体
     */
    private void applyChangesFromDto(MasterPlanQuarterModifyDto modifyDto, MasterPlanQuarterItem quarterItem) {
        if (modifyDto.getTeamId() != null) {
            quarterItem.setTeamId(modifyDto.getTeamId());
        }
        if (modifyDto.getTeamAllocationNum() != null) {
            quarterItem.setTeamAllocationNum(modifyDto.getTeamAllocationNum());
        }
        if (modifyDto.getPlanLaunchDate() != null) {
            quarterItem.setPlanLaunchDate(modifyDto.getPlanLaunchDate());
        }
    }

    /**
     * 核心计算逻辑：根据实体当前状态，重新计算所有衍生字段
     *
     * @param item    季度计划项
     * @param quarter 主计划
     */
    private void recalculateDependentFields(MasterPlanQuarterItem item, MasterPlanQuarter quarter) {
        if (StrUtil.isBlank(item.getTeamId())) {
            // 当班组被移除时，仅清空班组名称，并保留所有计算出的数值字段（如日产能、生产周期）不变。
            item.setTeamName(null);
            item.setTeamPeopleNum(0);
            item.setDailyTargetOutput(0);
            item.setProductionCycle(0);
            item.setPlanOfflineDate(null);
            return;
        }

        // 获取班组信息
        TeamPositioning team = teamPositioningBiz.queryById(item.getTeamId());
        if (team == null) {
            throw new ServiceException("未找到该班组: " + item.getTeamId());
        }
        if (team.getPeopleNumber() == null || team.getPeopleNumber() <= 0) {
            throw new ServiceException("班组人数必须大于0");
        }

        List<MasterPlanQuarterItem> itemList = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder()
                .masterPlanQuarterId(quarter.getId())
                .build());
        if (CollectionUtil.isNotEmpty(itemList)) {
            List<String> teamIds = itemList.stream()
                    .filter(f -> !ObjUtil.equals(f.getId(), item.getId()))
                    .map(MasterPlanQuarterItem::getTeamId)
                    .filter(StrUtil::isNotBlank)
                    .toList();
            if (teamIds.contains(item.getTeamId())) {
                throw new ServiceException("当前生产订单已分配该班组，请选择其他班组");
            }
        }

        item.setTeamName(team.getLineName());
        item.setTeamPeopleNum(team.getPeopleNumber());

        // 准备计算所需的输入值
        BigDecimal capacity = quarter.getProductionCapacity();
        int peopleNumber = team.getPeopleNumber();
        int allocationNum = Optional.ofNullable(item.getTeamAllocationNum()).orElse(0);

        // 如果输入值不足以计算，则重置
        if (capacity == null || capacity.compareTo(BigDecimal.ZERO) <= 0 || allocationNum <= 0) {
            item.setDailyTargetOutput(0);
            item.setProductionCycle(0);
            item.setPlanOfflineDate(null);
            return;
        }

        // 1. 计算日产能
        int dailyTargetOutput = capacity.multiply(BigDecimal.valueOf(peopleNumber)).multiply(BigDecimal.valueOf(10)).intValue();
        item.setDailyTargetOutput(dailyTargetOutput);

        // 2. 计算生产周期
        int productionCycle = BigDecimal.valueOf(allocationNum).divide(BigDecimal.valueOf(dailyTargetOutput), 0, RoundingMode.HALF_UP).intValue();
        item.setProductionCycle(productionCycle);

        // 3. 计算计划下线日期
        if (item.getPlanLaunchDate() != null) {
            int planLaunchDays = productionCycle + (productionCycle / 7);
            item.setPlanOfflineDate(item.getPlanLaunchDate().plusDays(planLaunchDays));
        } else {
            item.setPlanOfflineDate(null);
        }
    }


    /**
     * 校验总分配数量并更新主计划状态，同时触发后续流程
     *
     * @param quarter     主计划
     * @param currentItem 当前正在操作的季度计划项 (用于确保最新的状态被考虑)
     */
    private void updateQuarterStatusAndTriggerNextStep(MasterPlanQuarter quarter, MasterPlanQuarterItem currentItem) {
        // 1. 获取所有相关的季度计划项
        List<MasterPlanQuarterItem> dbItems = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder().masterPlanQuarterId(quarter.getId()).build());
        Map<String, MasterPlanQuarterItem> itemMap = dbItems.stream()
                .collect(Collectors.toMap(MasterPlanQuarterItem::getId, item -> item, (a, b) -> b));
        itemMap.put(currentItem.getId(), currentItem); // 确保当前操作的item是最新状态

        // 2. 筛选出已分配的有效项
        List<MasterPlanQuarterItem> validItems = itemMap.values().stream()
                .filter(i -> ObjUtil.isNotNull(i.getTeamId()) && ObjUtil.isNotNull(i.getPlanLaunchDate()))
                .toList();

        // 3. 计算新的总分配数量
        int newTotalAllocationNum = validItems.stream()
                .mapToInt(MasterPlanQuarterItem::getTeamAllocationNum)
                .sum();

        // 4. 更新主计划状态
        boolean isCompleted = false;
        if (newTotalAllocationNum > quarter.getTotalOrderNum()) {
            throw new ServiceException("分配数量超过订单总数了, 超过剩余可分配数" + (newTotalAllocationNum - quarter.getTotalOrderNum()));
        } else if (newTotalAllocationNum == quarter.getTotalOrderNum()) {
            quarter.setRemainingNum(0);
            quarter.setPlanStatus(MasterPlanStatusEnum.COMPLETED.getCode());
            isCompleted = true;
        } else { // newTotalAllocationNum < quarter.getTotalOrderNum()
            quarter.setPlanStatus(MasterPlanStatusEnum.DOING.getCode());
            quarter.setRemainingNum(quarter.getTotalOrderNum() - newTotalAllocationNum);
        }

        // 5. 持久化主计划状态
        quarterBiz.updateById(quarter);

        // 6. 触发后续流程
        if (isCompleted) {
            this.genMonthlyPlanData(quarter, validItems);
        }
    }


    private static MasterPlanQuarterItemQueryDto getMasterPlanQuarterItemQueryDto(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto) {
        MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto = new MasterPlanQuarterItemQueryDto();
        queryMasterPlanQuarterItemDto.setLikeModelCode(queryMasterPlanQuarterDto.getLikeModelCode());
        queryMasterPlanQuarterItemDto.setQuarterDictionaryDetailCode(queryMasterPlanQuarterDto.getQuarterDictionaryDetailCode());
        queryMasterPlanQuarterItemDto.setBrandId(queryMasterPlanQuarterDto.getBrandId());
        queryMasterPlanQuarterItemDto.setTeamId(queryMasterPlanQuarterDto.getTeamId());
        queryMasterPlanQuarterItemDto.setStyleClassifyId(queryMasterPlanQuarterDto.getStyleClassifyId());
        queryMasterPlanQuarterItemDto.setPlanStatus(queryMasterPlanQuarterDto.getPlanStatus());

        return queryMasterPlanQuarterItemDto;
    }

    /**
     * 判断关键字段是否发生变化，用于决定是否需要清除下游数据
     *
     * @param originalQuarterItem 原始季度计划项
     * @param currentQuarterItem  当前季度计划项
     * @param originalQuarter     原始季度计划
     * @param currentQuarter      当前季度计划
     * @return 如果任一关键字段发生变化，则返回 true
     */
    private boolean hasRelevantFieldsChanged(MasterPlanQuarterItem originalQuarterItem, MasterPlanQuarterItem currentQuarterItem,
                                             MasterPlanQuarter originalQuarter, MasterPlanQuarter currentQuarter) {
        // 检查 MasterPlanQuarterItem 的字段
        if (!ObjUtil.equals(originalQuarterItem.getTeamId(), currentQuarterItem.getTeamId()) ||
                !ObjUtil.equals(originalQuarterItem.getTeamPeopleNum(), currentQuarterItem.getTeamPeopleNum()) ||
                !ObjUtil.equals(originalQuarterItem.getTeamAllocationNum(), currentQuarterItem.getTeamAllocationNum()) ||
                !ObjUtil.equals(originalQuarterItem.getPlanLaunchDate(), currentQuarterItem.getPlanLaunchDate()) ||
                !ObjUtil.equals(originalQuarterItem.getDailyTargetOutput(), currentQuarterItem.getDailyTargetOutput()) ||
                !ObjUtil.equals(originalQuarterItem.getProductionCycle(), currentQuarterItem.getProductionCycle()) ||
                !ObjUtil.equals(originalQuarterItem.getPlanOfflineDate(), currentQuarterItem.getPlanOfflineDate())) {
            return true;
        }

        // 检查 MasterPlanQuarter 的 productionCapacity 字段
        if (!ObjUtil.equals(originalQuarter.getProductionCapacity(), currentQuarter.getProductionCapacity())) {
            return true;
        }

        return false;
    }

    private void masterPlanQuarterResultHandle(Map<String, MasterPlanQuarter> quarterMap, List<MasterPlanQuarterViewDto> quarterViewList) {
        if (CollUtil.isEmpty(quarterViewList)) {
            return;
        }

        // 收集所有需要查询的 itemId
        Set<String> itemIdsToFetch = quarterViewList.stream().map(MasterPlanQuarterViewDto::getId).collect(Collectors.toSet());
        // 批量查询交付数据
        Map<String, List<MasterPlanQuarterDeliveryViewDto>> batchedDeliveryData = this.queryDeliveryListBatch(new ArrayList<>(itemIdsToFetch));

        quarterViewList.forEach(quarterViewDto -> {
            MasterPlanQuarter quarter = quarterMap.get(quarterViewDto.getMasterPlanQuarterId());
            quarterViewDto.setPlanStatus(quarter.getPlanStatus());
            quarterViewDto.setTotalOrderNum(quarter.getTotalOrderNum());
            quarterViewDto.setRemainingNum(quarter.getRemainingNum());
            quarterViewDto.setKittingStatus(quarter.getKittingStatus());
            quarterViewDto.setProductionCapacity(quarter.getProductionCapacity());
            quarterViewDto.setPlanStatusName(MasterPlanStatusEnum.getNameByCode(quarter.getPlanStatus()));
            quarterViewDto.setDeliveryWarning(this.buildDeliveryWarning(quarterViewDto.getId(), batchedDeliveryData));

        });

        // 按生产订单号分组
        Map<String, List<MasterPlanQuarterViewDto>> groupMap = quarterViewList.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterViewDto::getProductionNumber));

        for (Map.Entry<String, List<MasterPlanQuarterViewDto>> entry : groupMap.entrySet()) {
            List<MasterPlanQuarterViewDto> groupList = entry.getValue();
            int size = groupList.size();
            // 为每组的第一条记录设置合并单元格配置
            if (!groupList.isEmpty()) {
                MasterPlanQuarterViewDto first = groupList.get(0);
                first.setProductionNumber_cellConfig(getCellConfig(size));
                first.setModelCode_cellConfig(getCellConfig(size));
                first.setStyleClassifyName_cellConfig(getCellConfig(size));
                first.setBrandName_cellConfig(getCellConfig(size));
                first.setQuarterDictionaryDetailName_cellConfig(getCellConfig(size));
                first.setTotalOrderNum_cellConfig(getCellConfig(size));
                first.setKittingStatus_cellConfig(getCellConfig(size));
                first.setRemainingNum_cellConfig(getCellConfig(size));
                first.setProductionCapacity_cellConfig(getCellConfig(size));
                first.setDeliveryWarning_cellConfig(getCellConfig(size));
                first.setPlanStatus_cellConfig(getCellConfig(size));
            }

            // 为组内其他记录设置rowSpan为0
            for (int i = 1; i < groupList.size(); i++) {
                MasterPlanQuarterViewDto current = groupList.get(i);
                current.setProductionNumber_cellConfig(getCellConfig(0));
                current.setModelCode_cellConfig(getCellConfig(0));
                current.setStyleClassifyName_cellConfig(getCellConfig(0));
                current.setBrandName_cellConfig(getCellConfig(0));
                current.setQuarterDictionaryDetailName_cellConfig(getCellConfig(0));
                current.setTotalOrderNum_cellConfig(getCellConfig(0));
                current.setKittingStatus_cellConfig(getCellConfig(0));
                current.setRemainingNum_cellConfig(getCellConfig(0));
                current.setProductionCapacity_cellConfig(getCellConfig(0));
                current.setDeliveryWarning_cellConfig(getCellConfig(0));
                current.setPlanStatus_cellConfig(getCellConfig(0));
            }
        }
    }

    private Object getCellConfig(int rowSpan) {
        Map<String, Integer> config = new HashMap<>();
        config.put("rowSpan", rowSpan);
        return config;
    }

    /**
     * 批量获取交付列表
     *
     * @param itemIds MasterPlanQuarterItem ID 列表
     * @return Map<MasterPlanQuarterItem ID, List < MasterPlanQuarterDeliveryViewDto>>
     */
    private Map<String, List<MasterPlanQuarterDeliveryViewDto>> queryDeliveryListBatch(List<String> itemIds) {
        if (CollUtil.isEmpty(itemIds)) {
            return Collections.emptyMap();
        }

        // 1. 批量获取 MasterPlanQuarterItem
        List<MasterPlanQuarterItem> masterPlanQuarterItems = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder().idList(itemIds).build());
        Map<String, MasterPlanQuarterItem> masterPlanQuarterItemMap = masterPlanQuarterItems.stream()
                .collect(Collectors.toMap(MasterPlanQuarterItem::getId, Function.identity()));

        // 提取所有唯一的 masterPlanQuarterId
        Set<String> masterPlanQuarterIds = masterPlanQuarterItems.stream()
                .map(MasterPlanQuarterItem::getMasterPlanQuarterId)
                .collect(Collectors.toSet());

        if (CollUtil.isEmpty(masterPlanQuarterIds)) {
            return Collections.emptyMap();
        }

        // 2. 批量获取 MasterPlanQuarter
        List<MasterPlanQuarter> masterPlanQuarters = quarterBiz.listByIds(new ArrayList<>(masterPlanQuarterIds));
        Map<String, MasterPlanQuarter> masterPlanQuarterMap = masterPlanQuarters.stream()
                .collect(Collectors.toMap(MasterPlanQuarter::getId, Function.identity()));

        // 3. 批量获取所有已分配的 MasterPlanQuarterItem (按 masterPlanQuarterId 分组)
        List<MasterPlanQuarterItem> allAllocatedQuarterItems = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder().masterPlanQuarterIdList(new ArrayList<>(masterPlanQuarterIds)).build());
        Map<String, List<MasterPlanQuarterItem>> allocatedQuarterItemsMap = allAllocatedQuarterItems.stream()
                .filter(mti -> ObjUtil.isNotNull(mti.getTeamId()) && ObjUtil.isNotNull(mti.getPlanLaunchDate()))
                .collect(Collectors.groupingBy(MasterPlanQuarterItem::getMasterPlanQuarterId));

        // 4. 批量获取 MasterPlanQuarterSize (按 masterPlanQuarterId 分组)
        List<MasterPlanQuarterSize> allQuarterSizes = quarterSizeBiz.queryList(MasterPlanQuarterSizeQueryDto.builder().masterPlanQuarterIdList(new ArrayList<>(masterPlanQuarterIds)).build());
        Map<String, List<MasterPlanQuarterSize>> quarterSizesMap = allQuarterSizes.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSize::getMasterPlanQuarterId));

        // 5. 批量获取 MasterPlanQuarterSizeDetail (按 masterPlanQuarterId 分组)
        List<MasterPlanQuarterSizeDetail> allQuarterSizeDetails = quarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder().masterPlanQuarterIdList(new ArrayList<>(masterPlanQuarterIds)).build());
        Map<String, List<MasterPlanQuarterSizeDetail>> quarterSizeDetailsMap = allQuarterSizeDetails.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSizeDetail::getMasterPlanQuarterId));

        Map<String, List<MasterPlanQuarterDeliveryViewDto>> result = new HashMap<>();

        // 6. 遍历原始 itemIds，组装数据并计算
        for (String itemId : itemIds) {
            MasterPlanQuarterItem masterPlanQuarterItem = masterPlanQuarterItemMap.get(itemId);
            if (masterPlanQuarterItem == null) {
                result.put(itemId, Collections.emptyList());
                continue;
            }

            String masterPlanQuarterId = masterPlanQuarterItem.getMasterPlanQuarterId();
            MasterPlanQuarter masterPlanQuarter = masterPlanQuarterMap.get(masterPlanQuarterId);
            if (masterPlanQuarter == null) {
                result.put(itemId, Collections.emptyList());
                continue;
            }

            List<MasterPlanQuarterItem> finalQuarterItemList = allocatedQuarterItemsMap.getOrDefault(masterPlanQuarterId, Collections.emptyList());
            List<MasterPlanQuarterSize> quarterSizeList = quarterSizesMap.getOrDefault(masterPlanQuarterId, Collections.emptyList());
            List<MasterPlanQuarterSizeDetail> quarterSizeDetailList = quarterSizeDetailsMap.getOrDefault(masterPlanQuarterId, Collections.emptyList());

            if (CollUtil.isEmpty(finalQuarterItemList) || CollUtil.isEmpty(quarterSizeList) || CollUtil.isEmpty(quarterSizeDetailList)) {
                result.put(itemId, Collections.emptyList());
                continue;
            }

            // 调用 calculateAndAssembleDeliveryList 进行计算
            List<MasterPlanQuarterDeliveryViewDto> deliveryViewDtoList = this.calculateAndAssembleDeliveryList(
                    finalQuarterItemList,
                    masterPlanQuarter,
                    quarterSizeList,
                    quarterSizeDetailList
            );
            result.put(itemId, deliveryViewDtoList);
        }
        return result;
    }


    /**
     * 根据生产订单和销售订单明细构建临时的季度计划尺寸和尺寸明细数据
     *
     * @param productionOrder          生产订单
     * @param masterPlanQuarterId      主计划季度ID
     * @param orderDetailsList         销售订单明细列表
     * @param newQuarterSizeList       用于填充的季度计划尺寸列表
     * @param newQuarterSizeDetailList 用于填充的季度计划尺寸明细列表
     */
    private void buildTemporaryQuarterSizeData(ProductionOrder productionOrder, String masterPlanQuarterId,
                                               List<OrderDetailsViewDto> orderDetailsList,
                                               List<MasterPlanQuarterSize> newQuarterSizeList,
                                               List<MasterPlanQuarterSizeDetail> newQuarterSizeDetailList) {
        if (CollUtil.isEmpty(orderDetailsList)) {
            return;
        }

        Map<String, List<OrderDetailsViewDto>> orderDetailsMap = orderDetailsList.stream()
                .collect(Collectors.groupingBy(j -> j.getArticleNo() + "-" + j.getCountryCode() + "-" + j.getDeliveryDate()));

        for (Map.Entry<String, List<OrderDetailsViewDto>> entry : orderDetailsMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
            String masterQuarterSizeId = IdUtil.getSnowflakeNextIdStr(); // 生成临时ID，不持久化
            OrderDetailsViewDto tmpView = entry.getValue().get(0);
            newQuarterSizeList.add(MasterPlanQuarterSize.builder()
                    .id(masterQuarterSizeId)
                    .productionNumber(productionOrder.getProductionNumber())
                    .masterPlanQuarterId(masterPlanQuarterId)
                    .countryCode(tmpView.getCountryCode())
                    .countryName(tmpView.getCountryName())
                    .deliveryTime(tmpView.getDeliveryDate())
                    .articleNo(tmpView.getArticleNo())
                    .articleNoSuitJoint(tmpView.getArticleNoSuitJoint())
                    .colour(tmpView.getColour())
                    .build());

            Map<String, List<OrderDetailsViewDto>> measureMaps = entry.getValue().stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures));
            for (Map.Entry<String, List<OrderDetailsViewDto>> measureEntry : measureMaps.entrySet()) {
                Integer totalNum = measureEntry.getValue().stream().mapToInt(mti -> Math.toIntExact(mti.getNumber())).sum();
                newQuarterSizeDetailList.add(MasterPlanQuarterSizeDetail.builder()
                        .id(IdUtil.getSnowflakeNextIdStr()) // 生成临时ID，不持久化
                        .productionNumber(productionOrder.getProductionNumber())
                        .masterPlanQuarterId(masterPlanQuarterId)
                        .masterPlanQuarterSizeId(masterQuarterSizeId)
                        .measures(measureEntry.getKey())
                        .totalNum(totalNum)
                        .remainingNum(totalNum) // 临时数据，remainingNum与totalNum一致
                        .build());
            }
        }
    }

    /**
     * 比较两组季度计划尺寸和尺寸明细数据是否一致
     *
     * @param existingQuarterSizeList       现有季度计划尺寸列表
     * @param existingQuarterSizeDetailList 现有季度计划尺寸明细列表
     * @param newQuarterSizeList            最新季度计划尺寸列表
     * @param newQuarterSizeDetailList      最新季度计划尺寸明细列表
     * @return 如果不一致则返回 true，否则返回 false
     */
    private boolean compareQuarterSizeData(
            List<MasterPlanQuarterSize> existingQuarterSizeList,
            List<MasterPlanQuarterSizeDetail> existingQuarterSizeDetailList,
            List<MasterPlanQuarterSize> newQuarterSizeList,
            List<MasterPlanQuarterSizeDetail> newQuarterSizeDetailList) {

        // 1. 比较 MasterPlanQuarterSize 列表的大小
        if (existingQuarterSizeList.size() != newQuarterSizeList.size()) {
            return true;
        }

        // 2. 比较 MasterPlanQuarterSizeDetail 列表的大小
        if (existingQuarterSizeDetailList.size() != newQuarterSizeDetailList.size()) {
            return true;
        }

        // 3. 将列表转换为可比较的Map或Set，忽略ID等不相关字段
        // 对于 MasterPlanQuarterSize，我们关注 productionNumber, countryCode, deliveryTime, articleNo, colour
        Map<String, MasterPlanQuarterSize> existingSizeMap = existingQuarterSizeList.stream()
                .collect(Collectors.toMap(
                        s -> s.getProductionNumber() + "-" + s.getCountryCode() + "-" + s.getDeliveryTime() + "-" + s.getArticleNo() + "-" + s.getColour(),
                        Function.identity()
                ));

        Map<String, MasterPlanQuarterSize> newSizeMap = newQuarterSizeList.stream()
                .collect(Collectors.toMap(
                        s -> s.getProductionNumber() + "-" + s.getCountryCode() + "-" + s.getDeliveryTime() + "-" + s.getArticleNo() + "-" + s.getColour(),
                        Function.identity()
                ));

        if (!existingSizeMap.keySet().equals(newSizeMap.keySet())) {
            return true; // 键集不同，说明有增删改
        }

        // 进一步比较每个MasterPlanQuarterSize对象的关键属性
        for (Map.Entry<String, MasterPlanQuarterSize> entry : existingSizeMap.entrySet()) {
            MasterPlanQuarterSize existingSize = entry.getValue();
            MasterPlanQuarterSize newSize = newSizeMap.get(entry.getKey());
            if (!ObjUtil.equals(existingSize.getCountryName(), newSize.getCountryName()) ||
                    !ObjUtil.equals(existingSize.getArticleNoSuitJoint(), newSize.getArticleNoSuitJoint())) {
                return true;
            }
        }

        // 对于 MasterPlanQuarterSizeDetail，我们关注 productionNumber, measures, totalNum
        // 需要关联到 MasterPlanQuarterSize，所以这里比较会复杂一些
        // 简单起见，我们可以构建一个包含所有关键信息的字符串进行比较
        List<String> existingDetailStrings = existingQuarterSizeDetailList.stream()
                .map(d -> d.getProductionNumber() + "-" + d.getMeasures() + "-" + d.getTotalNum())
                .sorted()
                .toList();

        List<String> newDetailStrings = newQuarterSizeDetailList.stream()
                .map(d -> d.getProductionNumber() + "-" + d.getMeasures() + "-" + d.getTotalNum())
                .sorted()
                .toList();

        return !existingDetailStrings.equals(newDetailStrings);
    }

    private String buildDeliveryWarning(String itemId, Map<String, List<MasterPlanQuarterDeliveryViewDto>> batchedDeliveryData) {
        // 1. 获取ID并调用queryDeliveryList
        List<MasterPlanQuarterDeliveryViewDto> deliveryList = batchedDeliveryData.getOrDefault(itemId, Collections.emptyList());
        // 2. 实现判断逻辑
        boolean allSatisfied = this.isAllSatisfiedDeliveryTime(deliveryList);
        return allSatisfied ? "满足" : "不满足";
    }

    private boolean isAllSatisfiedDeliveryTime(List<MasterPlanQuarterDeliveryViewDto> deliveryList) {
        // 2. 实现判断逻辑
        boolean allSatisfied = true;
        if (CollUtil.isNotEmpty(deliveryList)) {
            for (MasterPlanQuarterDeliveryViewDto deliveryDto : deliveryList) {
                LocalDate planOfflineDate = deliveryDto.getPlanOfflineDate();
                LocalDate deliveryTime = deliveryDto.getDeliveryTime();
                if (planOfflineDate != null && deliveryTime != null && planOfflineDate.isAfter(deliveryTime)) {
                    allSatisfied = false;
                    break;
                }
            }
        }
        return allSatisfied;
    }

    private void cleanQuarterPlan(String quarterPlanId) {
        List<MasterPlanQuarterItem> quarterItemList = quarterItemBiz.queryList(MasterPlanQuarterItemQueryDto.builder().masterPlanQuarterId(quarterPlanId).build());
        if (CollUtil.isNotEmpty(quarterItemList)) {
            quarterItemBiz.removeBatchByIds(quarterItemList);
        }

        List<MasterPlanQuarterSize> quarterSizeList = quarterSizeBiz.queryList(MasterPlanQuarterSizeQueryDto.builder().masterPlanQuarterId(quarterPlanId).build());
        if (CollUtil.isNotEmpty(quarterSizeList)) {
            quarterSizeBiz.removeBatchByIds(quarterSizeList);
        }

        List<MasterPlanQuarterSizeDetail> quarterSizeDetailList = quarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder().masterPlanQuarterId(quarterPlanId).build());
        if (CollUtil.isNotEmpty(quarterSizeDetailList)) {
            quarterSizeDetailBiz.removeBatchByIds(quarterSizeDetailList);
        }

        quarterBiz.removeById(quarterPlanId);
    }
}
