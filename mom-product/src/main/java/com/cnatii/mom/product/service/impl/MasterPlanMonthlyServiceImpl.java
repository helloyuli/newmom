package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.enums.product.MasterPlanStatusEnum;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dto.query.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.MasterPlanMonthlyService;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyAllocationCalculateVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyAllocationPostVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyAllocationSizeVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyAllocationVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 主计划-月度计划 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Slf4j
@Service
public class MasterPlanMonthlyServiceImpl implements MasterPlanMonthlyService {

    @Resource
    private MasterPlanMonthlyBiz masterPlanMonthlyBiz;
    @Resource
    private MasterPlanMonthlyItemBiz masterPlanMonthlyItemBiz;

    @Resource
    private MasterPlanMonthlyItemSizeBiz masterPlanMonthlyItemSizeBiz;

    @Resource
    private MasterPlanQuarterSizeBiz masterPlanQuarterSizeBiz;

    @Resource
    private MasterPlanQuarterSizeDetailBiz masterPlanQuarterSizeDetailBiz;

    @Resource
    private MasterPlanDailyBiz masterPlanDailyBiz;

    @Resource
    private DataCalendarSettingClient calendarSettingClient;


    @Override
    public Object queryAllocationList(String jsonParam) {
        // 参数校验和基础数据查询
        AllocationListData data = validateAndQueryBaseData(jsonParam);
        if (data == null) {
            return null;
        }

        // 构建表格列
        Map<String, Object> columnMap = buildColumnMap(data.masterPlanQuarterSizeDetailList);

        // 填充数据
        List<Map<String, Object>> dataList = buildDataList(data);

        return initTable(columnMap, dataList);
    }


    /**
     * 参数校验和基础数据查询
     *
     * @param jsonParam 查询参数
     * @return 封装的数据对象
     */
    private AllocationListData validateAndQueryBaseData(String jsonParam) {

        MasterPlanMonthlyAllocationQueryDto queryMasterPlanMonthlyAllocationDto = this.buildPlanMonthlyAllocationQueryDto(jsonParam);

        MasterPlanMonthly masterPlanMonthly = masterPlanMonthlyBiz.queryById(queryMasterPlanMonthlyAllocationDto.getMasterPlanMonthlyId());
        if (masterPlanMonthly == null) {
            throw new ServiceException("主计划-月度计划不存在");
        }

        // 获取所有月计划明细
        MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto = MasterPlanMonthlyItemQueryDto.builder()
                .masterPlanMonthlyId(queryMasterPlanMonthlyAllocationDto.getMasterPlanMonthlyId()).build();
        queryMasterPlanMonthlyItemDto.setSortColumn("+sort");
        List<MasterPlanMonthlyItem> allMasterPlanMonthlyItemList = masterPlanMonthlyItemBiz.queryList(queryMasterPlanMonthlyItemDto);
        if (CollUtil.isEmpty(allMasterPlanMonthlyItemList)) {
            throw new ServiceException("主计划-月度计划明细不存在");
        }

        List<MasterPlanMonthlyAllocationCalculateVo> calculateVoList = queryMasterPlanMonthlyAllocationDto.getCalculateVoList();
        if (CollUtil.isNotEmpty(calculateVoList)) {
            if (calculateVoList.size() != allMasterPlanMonthlyItemList.size()) {
                throw new ServiceException("计算理论下线时间：计划总数不一致");
            }

            // 重新排序 allMasterPlanMonthlyItemList 排序规则 根据calculateVoList的顺序；
            Map<String, MasterPlanMonthlyItem> itemMap = allMasterPlanMonthlyItemList.stream()
                    .collect(Collectors.toMap(MasterPlanMonthlyItem::getId, item -> item));
            allMasterPlanMonthlyItemList = calculateVoList.stream()
                    .map(vo -> itemMap.get(vo.getMasterPlanMonthlyItemId()))
                    .filter(Objects::nonNull)
                    .toList();

        }

        // 获取所有季度计划尺码明细
        List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList = masterPlanQuarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder()
                .masterPlanQuarterId(masterPlanMonthly.getMasterPlanQuarterId()).build());
        if (CollUtil.isEmpty(masterPlanQuarterSizeDetailList)) {
            return null;
        }

        // 数据分组
        Map<String, List<MasterPlanQuarterSizeDetail>> masterPlanQuarterSizeDetailMap = masterPlanQuarterSizeDetailList.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSizeDetail::getMasterPlanQuarterSizeId));

        List<MasterPlanMonthlyItemSize> masterPlanMonthlyItemSizeList = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                    .masterPlanMonthlyId(queryMasterPlanMonthlyAllocationDto.getMasterPlanMonthlyId()).build());
        Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap = Optional.ofNullable(masterPlanMonthlyItemSizeList).orElseGet(List::of).stream()
                .collect(Collectors.groupingBy(MasterPlanMonthlyItemSize::getMasterPlanMonthlyItemId));

        Map<String, MasterPlanMonthlyAllocationCalculateVo> calculateMap = Optional.ofNullable(calculateVoList).orElseGet(List::of)
                .stream().collect(Collectors.toMap(MasterPlanMonthlyAllocationCalculateVo::getMasterPlanMonthlyItemId, vo -> vo));

        return new AllocationListData(
                masterPlanMonthly,
                allMasterPlanMonthlyItemList,
                masterPlanQuarterSizeDetailList,
                masterPlanQuarterSizeDetailMap,
                masterPlanMonthlyItemSizeMap,
                calculateMap
        );
    }

    private MasterPlanMonthlyAllocationQueryDto buildPlanMonthlyAllocationQueryDto(String jsonParam) {

        JSONObject jsonObject = JSONUtil.parseObj(jsonParam);

        MasterPlanMonthlyAllocationQueryDto.MasterPlanMonthlyAllocationQueryDtoBuilder allocationQueryDtoBuilder = MasterPlanMonthlyAllocationQueryDto.builder()
                .masterPlanMonthlyId(jsonObject.getStr("masterPlanMonthlyId"));

        List<MasterPlanMonthlyAllocationCalculateVo> calculateVoList = new ArrayList<>();
        JSONArray calculateArray = jsonObject.getJSONArray("calculateVoList");
        if (CollUtil.isNotEmpty(calculateArray)) {
            for (int i = 0; i < calculateArray.size(); i++) {
                JSONObject calculateJb = calculateArray.getJSONObject(i);
                String measureStr = calculateJb.getStr("measureStr", "");

                List<MasterPlanMonthlyAllocationSizeVo> allocationSizeList = new ArrayList<>();
                List<String> measureList = StrUtil.split(measureStr, ",");
                for (String measure : measureList) {
                    allocationSizeList.add(MasterPlanMonthlyAllocationSizeVo.builder()
                            .measures(measure)
                            .quantity(calculateJb.getInt(measure))
                            .build());
                }

                MasterPlanMonthlyAllocationCalculateVo calculateVo = new MasterPlanMonthlyAllocationCalculateVo();
                calculateVo.setMasterPlanMonthlyItemId(calculateJb.getStr("masterPlanMonthlyItemId"));
                calculateVo.setPlanLaunchDate(calculateJb.getStr("planLaunchDate") != null ? LocalDate.parse(calculateJb.getStr("planLaunchDate")) : null);
                calculateVo.setAllocationSizeList(allocationSizeList);
                calculateVoList.add(calculateVo);
            }
        }

        allocationQueryDtoBuilder.calculateVoList(calculateVoList);
        return allocationQueryDtoBuilder.build();
    }


    /**
     * 构建表格列映射
     *
     * @param masterPlanQuarterSizeDetailList 季度计划尺码明细列表
     * @return 表格列映射
     */
    private Map<String, Object> buildColumnMap(List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList) {
        Map<String, Object> columnMap = new LinkedHashMap<>();
        columnMap.put("序号", "num");
        columnMap.put("货号", "articleNo");
        columnMap.put("颜色", "color");
        columnMap.put("国家", "country");
        columnMap.put("合同期", "delivery");
        // 获取所有实际存在的尺码
        Set<String> actualMeasures = masterPlanQuarterSizeDetailList.stream().map(MasterPlanQuarterSizeDetail::getMeasures).collect(Collectors.toSet());
        // 按照尺码顺序添加尺码列
        for (String measure : actualMeasures.stream().sorted().toList()) {
            columnMap.put(measure, measure);
        }
        columnMap.put("计划总数", "planTotalMeasure");
        columnMap.put("计划开始时间", "planLaunchDate");
        columnMap.put("理论下线时间", "planOfflineDate");
        return columnMap;
    }

    /**
     * 构建数据列表
     *
     * @param data 封装的数据对象
     * @return 数据列表
     */
    private List<Map<String, Object>> buildDataList(AllocationListData data) {
        int i = 1;
        List<Map<String, Object>> dataList = new ArrayList<>();
        // 按照分组结果排序并处理
        LocalDate previousPlanOfflineDate = null;
        for (MasterPlanMonthlyItem monthlyItem : data.allMasterPlanMonthlyItemList) {
            Map<String, Object> map = new HashMap<>();
            map.put("masterPlanMonthlyItemId", monthlyItem.getId());
            map.put("num", i++);
            map.put("articleNo", monthlyItem.getArticleNo());
            map.put("color", monthlyItem.getColour());
            map.put("country", monthlyItem.getCountryName());
            map.put("delivery", monthlyItem.getDeliveryTime());

            Set<String> measureSet = new HashSet<>();
            List<MasterPlanQuarterSizeDetail> quarterSizeDetails = data.masterPlanQuarterSizeDetailMap.getOrDefault(monthlyItem.getMasterPlanQuarterSizeId(), List.of());
            for (MasterPlanQuarterSizeDetail quarterSizeDetail : quarterSizeDetails) {
                String measure = quarterSizeDetail.getMeasures();
                Integer remainingNum = quarterSizeDetail.getRemainingNum();
                Integer measureNum = data.masterPlanMonthlyItemSizeMap.getOrDefault(monthlyItem.getId(), List.of()).stream()
                        .filter(item -> measure.equals(item.getMeasures()))
                        .map(MasterPlanMonthlyItemSize::getQuantity).findFirst().orElse(0);

                map.put(measure, measureNum);
                map.put(measure + "_standard", remainingNum);
                measureSet.add(measure);
            }

            map.put("planTotalMeasure", data.masterPlanMonthlyItemSizeMap.getOrDefault(monthlyItem.getId(), List.of()).stream()
                    .mapToInt(MasterPlanMonthlyItemSize::getQuantity).sum());

            map.put("planLaunchDate", monthlyItem.getPlanLaunchDate());
            map.put("planOfflineDate", monthlyItem.getPlanOfflineDate());
            map.put("measureStr", StrUtil.join(",", measureSet));

            // 计算理论下线场景：覆盖字段
            MasterPlanMonthlyAllocationCalculateVo calculateVo = data.calculateMap.get(monthlyItem.getId());
            if (ObjUtil.isNotNull(calculateVo) && CollUtil.isNotEmpty(calculateVo.getAllocationSizeList())) {

                Integer planTotalMeasure = 0;
                List<MasterPlanMonthlyAllocationSizeVo> allocationSizeList = calculateVo.getAllocationSizeList();
                for (MasterPlanMonthlyAllocationSizeVo allocationSizeVo : allocationSizeList) {
                    String measure = allocationSizeVo.getMeasures();
                    Integer measureNum = allocationSizeVo.getQuantity();
                    if (map.containsKey(measure)) {
                        // 覆盖尺码字段
                        map.put(measure, measureNum);
                        planTotalMeasure += measureNum;
                    }
                }

                map.put("planTotalMeasure", planTotalMeasure);

                if (previousPlanOfflineDate != null) {
                    calculateVo.setPlanLaunchDate(previousPlanOfflineDate);
                }

                map.put("planLaunchDate", calculateVo.getPlanLaunchDate());

                // 计划日产量
                int planLaunchDays = getPlanLaunchDays(data, planTotalMeasure);
                if (ObjUtil.isNotNull(calculateVo.getPlanLaunchDate())) {
                    LocalDate planOfflineDate = calculateVo.getPlanLaunchDate().plusDays(planLaunchDays);
                    map.put("planOfflineDate", planOfflineDate);
                    previousPlanOfflineDate = planOfflineDate;
                }
            }

            dataList.add(map);
        }
        return dataList;
    }

    /**
     * 获取需要执行的天数
     *
     * @param data
     * @param planTotalMeasure
     * @return
     */
    private static int getPlanLaunchDays(AllocationListData data, Integer planTotalMeasure) {
        int planDailyOutput = Optional.ofNullable(data.masterPlanMonthly.getPlanDailyOutput()).orElse(0);
        // 生产周期
        int productionCycle = planDailyOutput > 0 ?
                BigDecimal.valueOf(planTotalMeasure).divide(BigDecimal.valueOf(planDailyOutput), 0, RoundingMode.HALF_UP).intValue() : 0;
        // 计划执行天数
        return productionCycle + BigDecimal.valueOf(productionCycle).divide(BigDecimal.valueOf(7), 0, RoundingMode.HALF_UP).intValue();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void allocationSave(String jsonParam) {

        MasterPlanMonthlyAllocationPostVo monthlyAllocationPostVo = buildPlanMonthlyAllocationPostVo(jsonParam);

        // 1. 获取原始月度计划项和尺码数据，用于比较
        List<MasterPlanMonthlyItem> originalMonthlyItems = masterPlanMonthlyItemBiz.queryList(MasterPlanMonthlyItemQueryDto.builder()
                .masterPlanMonthlyId(monthlyAllocationPostVo.getMasterPlanMonthlyId()).build());
        List<MasterPlanMonthlyItemSize> originalMonthlyItemSizes = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                .masterPlanMonthlyId(monthlyAllocationPostVo.getMasterPlanMonthlyId()).build());

        // 2. 准备数据上下文
        MonthlyAllocationContext context = prepareMonthlyAllocationContext(monthlyAllocationPostVo);

        // 3. 判断是否需要清除下游日计划数据
        boolean shouldCleanDailyPlan = hasMonthlyAllocationChanged(originalMonthlyItems, originalMonthlyItemSizes, monthlyAllocationPostVo);

        // 更新尺码数量
        this.updateQuarterSize(context.allocationVoList(), context.masterPlanQuarterSizeDetailList(), context.masterPlanMonthlyItemIdAndQuarterSizeId());

        // 保存月度计划明细
        this.saveMasterPlanMonthlyItem(context.masterPlanQuarterSizeList(), context.allocationVoList(), context.masterPlanMonthly(),
                context.masterPlanMonthlyItemIdAndQuarterSizeId(), context.masterPlanMonthlyItemSizeMap);

        // 更新月度计划已排产数 状态
        this.updateMonthlyAllocationNumAndStatus(context.masterPlanMonthly());

        // 4. 如果需要，清除下游日计划数据
        if (shouldCleanDailyPlan) {
            this.cleanDailyPlanByMonthlyId(context.masterPlanMonthly().getId());
        }

        // 生成日计划数据
        this.completedMonthlyGenDailyPlanData(context.masterPlanMonthly());
    }

    @Override
    public void cleanMonthlyPlanByQuarterId(String masterPlanQuarterId) {
        List<MasterPlanMonthly> monthlyList = masterPlanMonthlyBiz.queryList(MasterPlanMonthlyQueryDto.builder()
                .masterPlanQuarterId(masterPlanQuarterId).build());
        if (CollUtil.isNotEmpty(monthlyList)) {
            masterPlanMonthlyBiz.removeBatchByIds(monthlyList);
        }

        List<MasterPlanMonthlyItem> monthlyItemList = masterPlanMonthlyItemBiz.queryList(MasterPlanMonthlyItemQueryDto.builder()
                .masterPlanQuarterId(masterPlanQuarterId).build());
        if (CollUtil.isNotEmpty(monthlyItemList)) {
            masterPlanMonthlyItemBiz.removeBatchByIds(monthlyItemList);
        }

        List<MasterPlanMonthlyItemSize> monthlyItemSizeList = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                .masterPlanQuarterId(masterPlanQuarterId).build());
        if (CollUtil.isNotEmpty(monthlyItemSizeList)) {
            masterPlanMonthlyItemSizeBiz.removeBatchByIds(monthlyItemSizeList);
        }

        List<MasterPlanDaily> dailyList = masterPlanDailyBiz.queryList(MasterPlanDailyQueryDto.builder().masterPlanQuarterId(masterPlanQuarterId).build());
        if (CollUtil.isNotEmpty(dailyList)) {
            masterPlanDailyBiz.removeBatchByIds(dailyList);
        }
    }

    @Override
    public void cleanDailyPlanByMonthlyId(String masterPlanMonthlyId) {
        List<MasterPlanDaily> dailyList = masterPlanDailyBiz.queryList(MasterPlanDailyQueryDto.builder().masterPlanMonthlyId(masterPlanMonthlyId).build());
        if (CollUtil.isNotEmpty(dailyList)) {
            masterPlanDailyBiz.removeBatchByIds(dailyList);
        }
    }

    private MasterPlanMonthlyAllocationPostVo buildPlanMonthlyAllocationPostVo(String jsonParam) {

        MasterPlanMonthlyAllocationPostVo.MasterPlanMonthlyAllocationPostVoBuilder builder = MasterPlanMonthlyAllocationPostVo.builder();

        JSONObject jsonObject = JSONUtil.parseObj(jsonParam);
        builder.masterPlanMonthlyId(jsonObject.getStr("masterPlanMonthlyId"));

        JSONArray allocationJsonArray = jsonObject.getJSONArray("allocationList");
        List<MasterPlanMonthlyAllocationVo> allocationList = new ArrayList<>();
        for (int i = 0; i < allocationJsonArray.size(); i++) {
            JSONObject allocationJson = allocationJsonArray.getJSONObject(i);
            String measureStr = allocationJson.getStr("measureStr");
            List<String> measureList = StrUtil.split(measureStr, ",");
            List<MasterPlanMonthlyAllocationSizeVo> allocationSizeList = new ArrayList<>();
            for (String measure : measureList) {
                allocationSizeList.add(MasterPlanMonthlyAllocationSizeVo.builder()
                        .measures(measure)
                        .quantity(allocationJson.getInt(measure))
                        .build());
            }

            MasterPlanMonthlyAllocationVo.MasterPlanMonthlyAllocationVoBuilder allocationBuilder = MasterPlanMonthlyAllocationVo.builder()
                    .masterPlanMonthlyItemId(allocationJson.getStr("masterPlanMonthlyItemId"))
                    .planLaunchDate(allocationJson.getStr("planLaunchDate") != null ? LocalDate.parse(allocationJson.getStr("planLaunchDate")) : null)
                    .planOfflineDate(allocationJson.getStr("planOfflineDate") != null ? LocalDate.parse(allocationJson.getStr("planOfflineDate")) : null)
                    .allocationSizeList(allocationSizeList);

            allocationList.add(allocationBuilder.build());
        }

        if (StrUtil.isBlank(jsonObject.getStr("masterPlanMonthlyId"))) {
            throw new ServiceException("主计划-月度计划ID不能为空");
        }
        if (CollUtil.isEmpty(allocationList)) {
            throw new ServiceException("排产记录集合不能为空");
        }

        for (MasterPlanMonthlyAllocationVo allocation : allocationList) {
            if (StrUtil.isBlank(allocation.getMasterPlanMonthlyItemId())) {
                throw new ServiceException("主计划-月度计划明细ID不能为空");
            }
            if (CollUtil.isEmpty(allocation.getAllocationSizeList())) {
                throw new ServiceException("排产记录尺码列表不能为空");
            }
            if (allocation.getPlanLaunchDate() == null) {
                throw new ServiceException("计划开始日期不能为空");
            }
            if (allocation.getPlanOfflineDate() == null) {
                throw new ServiceException("计划结束日期不能为空");
            }
        }

        builder.allocationList(allocationList);
        return builder.build();
    }

    /**
     * 生成日计划数据
     *
     * @param masterPlanMonthly
     */
    private void completedMonthlyGenDailyPlanData(MasterPlanMonthly masterPlanMonthly) {
        int allocationNum = this.getTotalAllocation(masterPlanMonthly);
        int planTotalOutput = masterPlanMonthly.getPlanTotalOutput();
        // 完结判断
        if (allocationNum < planTotalOutput) {
            log.info("主计划-月度计划未完成, 请等待完成");
            return;
        }

        // 过滤掉未设置计划开始时间和计划结束时间的数据
        MasterPlanMonthlyItemQueryDto monthlyItemQuery = MasterPlanMonthlyItemQueryDto.builder().masterPlanMonthlyId(masterPlanMonthly.getId()).build();
        List<MasterPlanMonthlyItem> masterPlanMonthlyItemList = Optional.ofNullable(masterPlanMonthlyItemBiz.queryList(monthlyItemQuery)).orElseGet(ArrayList::new)
                .stream().filter(item -> ObjUtil.isNotNull(item.getPlanLaunchDate()) && ObjUtil.isNotNull(item.getPlanOfflineDate()))
                .toList();
        if (CollUtil.isEmpty(masterPlanMonthlyItemList)) {
            log.info("主计划-月度计划未完成, 请等待完成");
            return;
        }

        List<MasterPlanMonthlyItemSize> masterPlanMonthlyItemSizeList = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                .masterPlanMonthlyId(masterPlanMonthly.getId()).build());
        if (CollUtil.isEmpty(masterPlanMonthlyItemSizeList)) {
            log.info("主计划-月度计划未完成, 请等待完成");
            return;
        }

        // 删除旧的日计划数据
        List<MasterPlanDaily> oldPlanDailyList = masterPlanDailyBiz.queryList(MasterPlanDailyQueryDto.builder()
                .masterPlanMonthlyId(masterPlanMonthly.getId()).build());
        if (CollUtil.isNotEmpty(oldPlanDailyList)) {
            masterPlanDailyBiz.removeBatchByIds(oldPlanDailyList.stream().map(MasterPlanDaily::getId).toList());
        }

        List<MasterPlanQuarterSize> masterPlanQuarterSizeList = masterPlanQuarterSizeBiz.queryList(MasterPlanQuarterSizeQueryDto.builder()
                .masterPlanQuarterId(masterPlanMonthly.getMasterPlanQuarterId()).build());

        Map<String, MasterPlanQuarterSize> masterPlanQuarterSizeMap = masterPlanQuarterSizeList.stream()
                .collect(Collectors.toMap(MasterPlanQuarterSize::getId, v -> v));
        Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap = masterPlanMonthlyItemSizeList.stream()
                .collect(Collectors.groupingBy(MasterPlanMonthlyItemSize::getMasterPlanMonthlyItemId));

        LocalDate now = LocalDate.now();
        List<MasterPlanDaily> planDailyList = new ArrayList<>();
        for (MasterPlanMonthlyItem planMonthlyItem : masterPlanMonthlyItemList) {
            LocalDate planLaunchDate = planMonthlyItem.getPlanLaunchDate();
            LocalDate planOfflineDate = planMonthlyItem.getPlanOfflineDate();
            if (planLaunchDate.isBefore(now)) {
                throw new ServiceException("计划开始日期不能早于当前日期");
            }
            if (planOfflineDate.isBefore(planLaunchDate)) {
                throw new ServiceException("计划上线日期不能早于计划开始日期");
            }

            // 过滤掉未设置尺码数量的 数据
            List<MasterPlanMonthlyItemSize> planMonthlyItemSizeList = masterPlanMonthlyItemSizeMap.getOrDefault(planMonthlyItem.getId(), new ArrayList<>());
            int totalMeasuresQuantity = planMonthlyItemSizeList.stream().mapToInt(MasterPlanMonthlyItemSize::getQuantity).sum();
            if (totalMeasuresQuantity <= 0) {
                continue;
            }

            List<String> measuresDetailList = planMonthlyItemSizeList.stream().map(m -> m.getMeasures() + "-" + m.getQuantity()).toList();
            List<CalendarSettingViewDto> calendarSettingViewDtoList = calendarSettingClient.queryList(CalendarSettingQueryDto.builder()
                    .startSolarCalendarTime(planLaunchDate)
                    .endSolarCalendarTime(planOfflineDate)
                    .workStatus(Boolean.FALSE).
                    build());

            MasterPlanQuarterSize masterPlanQuarterSize = masterPlanQuarterSizeMap.get(planMonthlyItem.getMasterPlanQuarterSizeId());
            for (CalendarSettingViewDto calendarSettingViewDto : calendarSettingViewDtoList) {
                planDailyList.add(MasterPlanDaily.builder()
                        .productionNumber(masterPlanMonthly.getProductionNumber())
                        .masterPlanQuarterId(masterPlanMonthly.getMasterPlanQuarterId())
                        .masterPlanMonthlyId(masterPlanMonthly.getId())
                        .masterPlanMonthlyItemId(planMonthlyItem.getId())
                        .modelId(masterPlanMonthly.getModelId())
                        .modelCode(masterPlanMonthly.getModelCode())
                        .styleClassifyId(masterPlanMonthly.getStyleClassifyId())
                        .styleClassifyName(masterPlanMonthly.getStyleClassifyName())
                        .brandId(masterPlanMonthly.getBrandId())
                        .brandName(masterPlanMonthly.getBrandName())
                        .quarterDictionaryDetailName(masterPlanMonthly.getQuarterDictionaryDetailName())
                        .quarterDictionaryDetailCode(masterPlanMonthly.getQuarterDictionaryDetailCode())
                        .stageDictionaryDetailName(masterPlanMonthly.getStageDictionaryDetailName())
                        .stageDictionaryDetailCode(masterPlanMonthly.getStageDictionaryDetailCode())
                        .teamId(masterPlanMonthly.getTeamId())
                        .teamName(masterPlanMonthly.getTeamName())
                        .planDate(calendarSettingViewDto.getSolarCalendarTime())
                        .articleNo(masterPlanQuarterSize.getArticleNo())
                        .colour(masterPlanQuarterSize.getColour())
                        .countryCode(masterPlanQuarterSize.getCountryCode())
                        .countryName(masterPlanQuarterSize.getCountryName())
                        .deliveryTime(masterPlanQuarterSize.getDeliveryTime())
                        .planLaunchDate(planLaunchDate)
                        .planOfflineDate(planOfflineDate)
                        .planDailyOutput(masterPlanMonthly.getPlanDailyOutput())
                        // 实际日产数量: 通过报工获取
                        .actualDailyOutput(0)
                        .measuresDetail(String.join(",", measuresDetailList))
                        .build()
                );
            }

        }

        if (!planDailyList.isEmpty()) {
            masterPlanDailyBiz.saveBatch(planDailyList);
        }

        masterPlanMonthlyBiz.updateById(MasterPlanMonthly.builder()
                .id(masterPlanMonthly.getId())
                .planStatus(MasterPlanStatusEnum.COMPLETED.getCode())
                .build());
    }

    private void updateMonthlyAllocationNumAndStatus(MasterPlanMonthly masterPlanMonthly) {
        int allocationNum = this.getTotalAllocation(masterPlanMonthly);
        Integer planTotalOutput = masterPlanMonthly.getPlanTotalOutput();

        masterPlanMonthly.setAllocationNum(allocationNum);
        masterPlanMonthly.setPlanStatus(allocationNum < planTotalOutput ? MasterPlanStatusEnum.DOING.getCode() : MasterPlanStatusEnum.COMPLETED.getCode());
        masterPlanMonthlyBiz.updateById(masterPlanMonthly);
    }

    private int getTotalAllocation(MasterPlanMonthly masterPlanMonthly) {

        List<MasterPlanMonthlyItem> masterPlanMonthlyItemList = masterPlanMonthlyItemBiz.queryList(MasterPlanMonthlyItemQueryDto.builder()
                .masterPlanMonthlyId(masterPlanMonthly.getId()).build());
        List<MasterPlanMonthlyItemSize> masterPlanMonthlyItemSizeList = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                .masterPlanMonthlyId(masterPlanMonthly.getId()).build());
        if (CollUtil.isEmpty(masterPlanMonthlyItemList) || CollUtil.isEmpty(masterPlanMonthlyItemSizeList)) {
            throw new ServiceException("未找到月度计划数据");
        }

        int allocationNUm = 0;
        Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap = masterPlanMonthlyItemSizeList.stream()
                .collect(Collectors.groupingBy(MasterPlanMonthlyItemSize::getMasterPlanMonthlyItemId));
        for (MasterPlanMonthlyItem masterPlanMonthlyItem : masterPlanMonthlyItemList) {
            List<MasterPlanMonthlyItemSize> monthlyItemSizeList = masterPlanMonthlyItemSizeMap.getOrDefault(masterPlanMonthlyItem.getId(), List.of());
            allocationNUm += monthlyItemSizeList.stream().mapToInt(MasterPlanMonthlyItemSize::getQuantity).sum();
        }

        return allocationNUm;
    }

    private void saveMasterPlanMonthlyItem(List<MasterPlanQuarterSize> masterPlanQuarterSizeList,
                                           List<MasterPlanMonthlyAllocationVo> allocationVoList,
                                           MasterPlanMonthly masterPlanMonthly,
                                           Map<String, String> masterPlanMonthlyItemIdAndQuarterSizeId,
                                           Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap
    ) {
        List<MasterPlanMonthlyItem> savePlanMonthlyItemList = new ArrayList<>();
        List<MasterPlanMonthlyItemSize> savePlanMonthlyItemSizeList = new ArrayList<>();
        Map<String, MasterPlanQuarterSize> masterPlanQuarterSizeMap = masterPlanQuarterSizeList.stream().collect(Collectors.toMap(MasterPlanQuarterSize::getId, v -> v));

        int sort = 1;
        LocalDate now = LocalDate.now();
        for (MasterPlanMonthlyAllocationVo allocationVo : allocationVoList) {
            LocalDate planLaunchDate = allocationVo.getPlanLaunchDate();
            LocalDate planOfflineDate = allocationVo.getPlanOfflineDate();
            String monthlyItemId = allocationVo.getMasterPlanMonthlyItemId();
            if (planLaunchDate.isBefore(now)) {
                throw new ServiceException("计划开始日期不能早于当前日期");
            }
            if (planOfflineDate.isBefore(planLaunchDate)) {
                throw new ServiceException("计划上线日期不能早于计划开始日期");
            }
            if (StrUtil.isBlank(monthlyItemId)) {
                throw new ServiceException("未找到该月度计划项ID");
            }

            List<MasterPlanMonthlyItemSize> monthlyItemSizeList = masterPlanMonthlyItemSizeMap.get(monthlyItemId);
            if (CollUtil.isEmpty(monthlyItemSizeList)) {
                throw new ServiceException("未找到该月度计划项的尺码明细");
            }

            String quarterSizeId = masterPlanMonthlyItemIdAndQuarterSizeId.get(allocationVo.getMasterPlanMonthlyItemId());
            if (StrUtil.isBlank(quarterSizeId)) {
                throw new ServiceException("未找到该月度尺码明细");
            }

            MasterPlanQuarterSize masterPlanQuarterSize = masterPlanQuarterSizeMap.get(quarterSizeId);
            savePlanMonthlyItemList.add(MasterPlanMonthlyItem.builder()
                    .id(monthlyItemId)
                    .productionNumber(masterPlanMonthly.getProductionNumber())
                    .masterPlanMonthlyId(masterPlanMonthly.getId())
                    .masterPlanQuarterSizeId(quarterSizeId)
                    .modelId(masterPlanMonthly.getModelId())
                    .modelCode(masterPlanMonthly.getModelCode())
                    .styleClassifyId(masterPlanMonthly.getStyleClassifyId())
                    .styleClassifyName(masterPlanMonthly.getStyleClassifyName())
                    .brandId(masterPlanMonthly.getBrandId())
                    .brandName(masterPlanMonthly.getBrandName())
                    .quarterDictionaryDetailName(masterPlanMonthly.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(masterPlanMonthly.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(masterPlanMonthly.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(masterPlanMonthly.getStageDictionaryDetailCode())
                    .teamId(masterPlanMonthly.getTeamId())
                    .teamName(masterPlanMonthly.getTeamName())
                    .articleNo(masterPlanQuarterSize.getArticleNo())
                    .colour(masterPlanQuarterSize.getColour())
                    .countryCode(masterPlanQuarterSize.getCountryCode())
                    .countryName(masterPlanQuarterSize.getCountryName())
                    .deliveryTime(masterPlanQuarterSize.getDeliveryTime())
                    .planLaunchDate(allocationVo.getPlanLaunchDate())
                    .planOfflineDate(allocationVo.getPlanOfflineDate())
                    .totalQuantity(allocationVo.getAllocationSizeList().stream().mapToInt(MasterPlanMonthlyAllocationSizeVo::getQuantity).sum())
                    .sort(sort++)
                    .build());

            Map<String, String> masterPlanMonthlyItemIdAndMonthlyItemSizeId = monthlyItemSizeList.stream().collect(Collectors.toMap(MasterPlanMonthlyItemSize::getMeasures, MasterPlanMonthlyItemSize::getId));
            for (MasterPlanMonthlyAllocationSizeVo allocationSizeVo : allocationVo.getAllocationSizeList()) {
                String monthlyItemSizeId = masterPlanMonthlyItemIdAndMonthlyItemSizeId.get(allocationSizeVo.getMeasures());
                if (StrUtil.isBlank(monthlyItemSizeId)) {
                    throw new ServiceException("未找到该月度计划项的尺码明细");
                }
                savePlanMonthlyItemSizeList.add(MasterPlanMonthlyItemSize.builder()
                        .id(monthlyItemSizeId)
                        .masterPlanMonthlyId(masterPlanMonthly.getId())
                        .masterPlanQuarterSizeId(quarterSizeId)
                        .masterPlanMonthlyItemId(monthlyItemId)
                        .productionNumber(masterPlanMonthly.getProductionNumber())
                        .measures(allocationSizeVo.getMeasures())
                        .quantity(allocationSizeVo.getQuantity())
                        .build());
            }
        }

        if (CollUtil.isNotEmpty(savePlanMonthlyItemList)) {
            masterPlanMonthlyItemBiz.updateBatchById(savePlanMonthlyItemList);
        }
        if (CollUtil.isNotEmpty(savePlanMonthlyItemSizeList)) {
            masterPlanMonthlyItemSizeBiz.updateBatchById(savePlanMonthlyItemSizeList);
        }
    }

    private void updateQuarterSize(List<MasterPlanMonthlyAllocationVo> allocationVoList,
                                   List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList,
                                   Map<String, String> masterPlanMonthlyItemIdAndQuarterSizeId
    ) {

        List<MasterPlanQuarterSizeDetail> updateList = new ArrayList<>();
        Map<String, List<MasterPlanQuarterSizeDetail>> masterPlanQuarterSizeDetailMap = masterPlanQuarterSizeDetailList.stream()
                .collect(Collectors.groupingBy(MasterPlanQuarterSizeDetail::getMasterPlanQuarterSizeId));
        for (MasterPlanMonthlyAllocationVo allocationVo : allocationVoList) {
            String quarterSizeId = masterPlanMonthlyItemIdAndQuarterSizeId.get(allocationVo.getMasterPlanMonthlyItemId());
            if (StrUtil.isBlank(quarterSizeId)) {
                throw new ServiceException("未找到该月度尺码明细");
            }

            List<MasterPlanMonthlyAllocationSizeVo> allocationSizeList = allocationVo.getAllocationSizeList();
            List<MasterPlanQuarterSizeDetail> detailList = masterPlanQuarterSizeDetailMap.getOrDefault(quarterSizeId, List.of());
            if (CollUtil.isEmpty(detailList)) {
                continue;
            }

            Map<String, Integer> allocationMap = allocationSizeList.stream()
                    .collect(Collectors.toMap(MasterPlanMonthlyAllocationSizeVo::getMeasures, MasterPlanMonthlyAllocationSizeVo::getQuantity));
            Map<String, MasterPlanQuarterSizeDetail> detailMap = detailList.stream()
                    .collect(Collectors.toMap(MasterPlanQuarterSizeDetail::getMeasures, v -> v));
            for (String measure : allocationMap.keySet()) {
                MasterPlanQuarterSizeDetail detail = detailMap.get(measure);
                if (detail == null) {
                    continue;
                }

                int remainingNum = detail.getTotalNum() - detail.getRemainingNum();
                if (remainingNum < 0) {
                    throw new ServiceException("分配数量不能大于剩余数量");
                }

                updateList.add(MasterPlanQuarterSizeDetail.builder()
                        .id(detail.getId())
                        .remainingNum(remainingNum)
                        .build());
            }

            if (!updateList.isEmpty()) {
                masterPlanQuarterSizeDetailBiz.updateBatchById(updateList);
            }

        }
    }

    private JSONObject initTable(Map<String, Object> columnMap, List<Map<String, Object>> dataList) {
        JSONObject tableConfig = new JSONObject();
        JSONObject table = new JSONObject();
        // 写入表头
        JSONArray column = new JSONArray();
        columnMap.forEach((name, index) -> column.add(initObj(name, index)));
        table.put("columns", column);

        JSONArray dataSource = new JSONArray();
        for (Map<String, Object> objectMap : dataList) {
            JSONObject data = new JSONObject();
            data.putAll(objectMap);
            dataSource.add(data);
        }
        table.put("dataSource", dataSource);
        table.put("isHideOperation", true);
        table.put("isHidePagination", true);
        tableConfig.put("tableConfig", table);
        return tableConfig;
    }

    /**
     * 判断月度计划排产的关键字段是否发生变化，用于决定是否需要清除下游日计划数据
     *
     * @param originalMonthlyItems     原始月度计划项列表
     * @param originalMonthlyItemSizes 原始月度计划项尺码列表
     * @param newAllocationPostVo      新的排产数据
     * @return 如果任一关键字段发生变化，则返回 true
     */
    private boolean hasMonthlyAllocationChanged(List<MasterPlanMonthlyItem> originalMonthlyItems,
                                                List<MasterPlanMonthlyItemSize> originalMonthlyItemSizes,
                                                MasterPlanMonthlyAllocationPostVo newAllocationPostVo) {

        // 将原始数据转换为Map，方便查找
        Map<String, MasterPlanMonthlyItem> originalItemMap = originalMonthlyItems.stream()
                .collect(Collectors.toMap(MasterPlanMonthlyItem::getId, Function.identity()));
        Map<String, List<MasterPlanMonthlyItemSize>> originalItemSizeMap = originalMonthlyItemSizes.stream()
                .collect(Collectors.groupingBy(MasterPlanMonthlyItemSize::getMasterPlanMonthlyItemId));

        for (MasterPlanMonthlyAllocationVo newAllocationVo : newAllocationPostVo.getAllocationList()) {
            String monthlyItemId = newAllocationVo.getMasterPlanMonthlyItemId();
            MasterPlanMonthlyItem originalItem = originalItemMap.get(monthlyItemId);

            // 如果找不到原始项，说明是新增的，也算作变更
            if (originalItem == null) {
                return true;
            }

            // 比较计划上线时间
            if (!ObjUtil.equals(originalItem.getPlanLaunchDate(), newAllocationVo.getPlanLaunchDate())) {
                return true;
            }
            // 比较计划下线时间
            if (!ObjUtil.equals(originalItem.getPlanOfflineDate(), newAllocationVo.getPlanOfflineDate())) {
                return true;
            }

            // 比较尺码数量
            List<MasterPlanMonthlyItemSize> originalSizes = originalItemSizeMap.getOrDefault(monthlyItemId, Collections.emptyList());
            Map<String, Integer> originalQuantityMap = originalSizes.stream()
                    .collect(Collectors.toMap(MasterPlanMonthlyItemSize::getMeasures, MasterPlanMonthlyItemSize::getQuantity));

            for (MasterPlanMonthlyAllocationSizeVo newSizeVo : newAllocationVo.getAllocationSizeList()) {
                String measure = newSizeVo.getMeasures();
                Integer newQuantity = newSizeVo.getQuantity();
                Integer originalQuantity = originalQuantityMap.getOrDefault(measure, 0); // 如果原始数据中没有该尺码，则视为0

                if (!ObjUtil.equals(originalQuantity, newQuantity)) {
                    return true;
                }
            }
            // 检查是否有尺码被删除 (即原始数据中有，但新数据中没有)
            if (originalQuantityMap.size() != newAllocationVo.getAllocationSizeList().size()) {
                return true;
            }
        }

        // 检查是否有月度计划项被删除 (即原始数据中有，但新数据中没有)
        if (originalMonthlyItems.size() != newAllocationPostVo.getAllocationList().size()) {
            return true;
        }

        return false;
    }

    private JSONObject initObj(String name, Object index) {
        List<String> noNumColumTitle = List.of("序号", "货号", "颜色", "国家", "合同期", "计划总数", "计划开始时间", "理论下线时间");

        JSONObject obj = new JSONObject();
        obj.put("title", name);
        obj.put("dataIndex", index);
        if (!noNumColumTitle.contains(name)) {
            obj.put("valueType", "number");
            obj.put("isCalculation", true);
        }
        if (ObjUtil.equals("计划总数", name)) {
            obj.put("isCalculationTotal", true);
        }
        if (ObjUtil.equals("计划开始时间", name)) {
            obj.put("valueType", "date");
            obj.put("updateOnEdit", true);
        }
        return obj;
    }

    /**
     * 用于封装查询分配列表所需的数据
     */
    private record AllocationListData(
            MasterPlanMonthly masterPlanMonthly,
            List<MasterPlanMonthlyItem> allMasterPlanMonthlyItemList,
            List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList,
            Map<String, List<MasterPlanQuarterSizeDetail>> masterPlanQuarterSizeDetailMap,
            Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap,
            Map<String, MasterPlanMonthlyAllocationCalculateVo> calculateMap
    ) {
    }

    /**
     * 用于封装月度计划排产保存所需的数据上下文
     */
    private record MonthlyAllocationContext(
            MasterPlanMonthly masterPlanMonthly,
            List<MasterPlanMonthlyAllocationVo> allocationVoList,
            List<MasterPlanMonthlyItem> masterPlanMonthlyItemList,
            Map<String, String> masterPlanMonthlyItemIdAndQuarterSizeId,
            List<MasterPlanQuarterSize> masterPlanQuarterSizeList,
            List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList,
            Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap
    ) {
    }

    /**
     * 准备月度计划排产保存所需的数据上下文
     *
     * @param monthlyAllocationPostVo 排产提交数据
     * @return MonthlyAllocationContext
     */
    private MonthlyAllocationContext prepareMonthlyAllocationContext(MasterPlanMonthlyAllocationPostVo monthlyAllocationPostVo) {
        MasterPlanMonthly masterPlanMonthly = masterPlanMonthlyBiz.queryById(monthlyAllocationPostVo.getMasterPlanMonthlyId());
        if (masterPlanMonthly == null) {
            throw new ServiceException("主计划-月度计划不存在");
        }

        List<MasterPlanMonthlyAllocationVo> allocationVoList = monthlyAllocationPostVo.getAllocationList();

        List<String> masterPlanMonthlyItemIdList = allocationVoList.stream().map(MasterPlanMonthlyAllocationVo::getMasterPlanMonthlyItemId).toList();
        List<MasterPlanMonthlyItem> masterPlanMonthlyItemList = masterPlanMonthlyItemBiz.queryList(MasterPlanMonthlyItemQueryDto.builder()
                .idList(masterPlanMonthlyItemIdList).build());
        List<MasterPlanMonthlyItemSize> masterPlanMonthlyItemSizeList = masterPlanMonthlyItemSizeBiz.queryList(MasterPlanMonthlyItemSizeQueryDto.builder()
                .masterPlanMonthlyItemIdList(masterPlanMonthlyItemIdList).build());
        if (CollUtil.isEmpty(masterPlanMonthlyItemList) || CollUtil.isEmpty(masterPlanMonthlyItemSizeList)) {
            throw new ServiceException("主计划-月度计划明细不存在");
        }

        List<String> masterPlanQuarterSizeIdList = masterPlanMonthlyItemList.stream().map(MasterPlanMonthlyItem::getMasterPlanQuarterSizeId).toList();
        Map<String, String> masterPlanMonthlyItemIdAndQuarterSizeId = masterPlanMonthlyItemList.stream()
                .collect(Collectors.toMap(MasterPlanMonthlyItem::getId, MasterPlanMonthlyItem::getMasterPlanQuarterSizeId));

        List<MasterPlanQuarterSize> masterPlanQuarterSizeList = masterPlanQuarterSizeBiz.queryList(MasterPlanQuarterSizeQueryDto.builder()
                .idList(masterPlanQuarterSizeIdList).build());
        List<MasterPlanQuarterSizeDetail> masterPlanQuarterSizeDetailList = masterPlanQuarterSizeDetailBiz.queryList(MasterPlanQuarterSizeDetailQueryDto.builder()
                .masterPlanQuarterSizeIdList(masterPlanQuarterSizeIdList).build());
        if (CollUtil.isEmpty(masterPlanQuarterSizeList) || CollUtil.isEmpty(masterPlanQuarterSizeDetailList)) {
            throw new ServiceException("主计划-季度计划尺码不存在");
        }

        Map<String, List<MasterPlanMonthlyItemSize>> masterPlanMonthlyItemSizeMap = masterPlanMonthlyItemSizeList.stream().collect(Collectors.groupingBy(MasterPlanMonthlyItemSize::getMasterPlanMonthlyItemId));

        return new MonthlyAllocationContext(
                masterPlanMonthly,
                allocationVoList,
                masterPlanMonthlyItemList,
                masterPlanMonthlyItemIdAndQuarterSizeId,
                masterPlanQuarterSizeList,
                masterPlanQuarterSizeDetailList,
                masterPlanMonthlyItemSizeMap
        );
    }
}
