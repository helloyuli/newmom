package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.ProduceMasterPlanStatus;
import com.cnatii.mom.common.enums.product.ProduceWaitOrderStatus;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.add.TransferPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.report.client.ReportYieldApproveClient;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.MasterPlanMapper;
import com.cnatii.mom.product.service.MasterPlanService;
import com.cnatii.mom.product.service.OrderService;
import com.cnatii.mom.product.vo.input.MasterPlanItemPostVo;
import com.cnatii.mom.product.vo.input.ModelColourGroupImportVo;
import com.cnatii.mom.product.vo.input.poi.ModelMasterPlanImportVo;
import com.cnatii.mom.product.vo.output.MasterPlanIAllocationVo;
import com.cnatii.mom.product.vo.query.MasterPlanQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 主计划表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Service
@Transactional(rollbackFor = Exception.class)
@Slf4j
public class MasterPlanServiceImpl implements MasterPlanService {

    @Resource
    private TransferPlanBiz transferPlanBiz;
    @Resource
    private MasterPlanBiz biz;
    @Resource
    private MasterPlanItemBiz masterPlanItemBiz;

    @Resource
    private WaitOrderPoolItemBiz waitOrderPoolItemBiz;
    @Resource
    private WaitOrderPoolBiz waitOrderPoolBiz;
    @Resource
    private WaitOrderPoolServiceImpl waitOrderPoolServiceImpl;

    @Resource
    private CalendarSettingDeptBiz calendarSettingDeptService;


    @Resource
    private DataCalendarSettingClient dataCalendarSettingClient;

    @Resource
    private OrderDetailsBiz orderDetailsBiz;

    @Resource
    private TeamPositioningBiz teamPositioningBiz;
    @Resource
    private OrderEfficiencyBiz orderEfficiencyBiz;

    @Resource
    private TransferTimeRuleBiz transferTimeRuleBiz;


    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private HangerLineClient hangerLineClient;
    @Autowired
    private OrderBiz orderBiz;

    @Autowired
    private MarkerPropBatchBiz markupPropBatchBiz;

    @Resource
    private DataMergingRuleCountryClient dataMergingRulesCountryClient;
    @Resource
    private InstructSettingSortBiz inspectSettingSortBiz;
    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;
    @Resource
    private BiweeklyPlanItemBiz biweeklyPlanItemBiz;
    @Autowired
    private ModelBiz modelBiz;

    @Resource
    ReportYieldApproveClient reportYieldApproveClient;
    @Autowired
    private OrderService orderService;

    /**
     * 查询班组产线主计划数据
     *
     * @param masterPlanQueryDto
     * @return
     */
    @Override
    public List<MasterPlanViewDto> queryLineMasterPlan(MasterPlanQueryDto masterPlanQueryDto) {


        if (masterPlanQueryDto.getPlanHaveStatus() == null) {
            throw new ServiceException("查询计划进行状态不可为空 进行中或已完成");
        }

        //查询进行中、已完成的计划区分
        if (masterPlanQueryDto.getPlanHaveStatus() == 1) {
            //进行中 (不等于已完成)
            masterPlanQueryDto.setNePlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode());

        } else if (masterPlanQueryDto.getPlanHaveStatus() == 2) {
            //已完成 (已完成)
            masterPlanQueryDto.setPlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode());
        }

        //没有暂停使用(预下单绑定之后可能会废弃主计划的状态，所以需要加上这么一个状态)
        masterPlanQueryDto.setUseState(BooleanEnum.NO.getCode().intValue());
        //按照产线正序排序(订单交期正序排序)
        masterPlanQueryDto.setSortColumn("+hangerLineCode,+lastOrderDeliveryTime");
        List<MasterPlan> masterPlans = biz.queryList(masterPlanQueryDto);
        if (CollUtil.isEmpty(masterPlans)) {
            return null;
        }
        List<MasterPlanViewDto> planViewDtos = MasterPlanMapper.INSTANCE.entityList2ViewDtoList(masterPlans);

        //计划明细数据查询（订单交期展示）
        List<String> masterPlanIds = masterPlans.stream().map(MasterPlan::getId).toList();
        MasterPlanItemQueryDto planItemQueryDto = MasterPlanItemQueryDto.builder().build();
        planItemQueryDto.setMasterPlanIdList(masterPlanIds);
        planItemQueryDto.setSortColumn("+orderDeliveryTime");
        List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(planItemQueryDto);
        LinkedHashMap<String, List<MasterPlanItem>> masterPlanIdGrpup;
        if (CollUtil.isNotEmpty(masterPlanItems)){
            masterPlanIdGrpup = masterPlanItems.stream().collect(Collectors.groupingBy(MasterPlanItem::getMasterPlanId, LinkedHashMap::new, Collectors.toList()));
        }else {
            masterPlanIdGrpup = new LinkedHashMap<>();
        }

        //查询款式交期数据
        Map<String, Map<LocalDate, Long>> orderDeliveryTimeMap;
//        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().styleIdList(masterPlans.stream().map(MasterPlan::getModelId).toList()).build());
        List<OrderViewDto> orders = orderService.queryList(OrderQueryDto.builder().styleIdList(masterPlans.stream().map(MasterPlan::getModelId).toList()).build());
        if (CollUtil.isNotEmpty(orders)){
            orderDeliveryTimeMap = orders.stream().filter( f -> f.getDeliveryTime() != null && f.getOrderQuality() != null).collect(Collectors.groupingBy(OrderViewDto::getStyleId, Collectors.groupingBy(OrderViewDto::getDeliveryTime,Collectors.summingLong( OrderViewDto::getOrderQuality))));
        }else {
            orderDeliveryTimeMap = new HashMap<>();
        }


        //按照产线名称进行合并数据
        List<MasterPlanViewDto> masterPlanViewDtos = new ArrayList<>(planViewDtos.size());
        Map<String, List<MasterPlanViewDto>> lineIdGroup = planViewDtos.stream().collect(Collectors.groupingBy(MasterPlanViewDto::getHangerLineId));
        for (Map.Entry<String, List<MasterPlanViewDto>> entry : lineIdGroup.entrySet()) {

            List<MasterPlanViewDto> viewDtos = entry.getValue();
            viewDtos.sort(Comparator.comparing(MasterPlanViewDto::getSortNum));
//            Map<String, List<YieldDayViewDto>> finalYieldMap = yieldMap;
            viewDtos.forEach(f -> {
                f.setHangerLineName_cellConfig(getCellConfig(0));
                f.setPeopleNumber_cellConfig(getCellConfig(0));
                f.setRowSelection_cellConfig(getCellConfig(0));
                //订单交期数据处理
                List<MasterPlanItem> planItemList = masterPlanIdGrpup.get(f.getId());
                if (CollUtil.isNotEmpty(planItemList)){
                    List<LocalDate> localDateList = planItemList.stream().map(MasterPlanItem::getOrderDeliveryTime).toList();
                    List<ObjectNode> objectNodeList = localDateList.stream().map(m -> {
                        ObjectNode node = JsonUtils.createJson();
                        node.put("lastOrderDeliveryTime", m.toString());
                        node.put("iconStatus", 1);
                        node.put("colorStatus", 1);
                        return node;
                    }).toList();
                    f.setOrderDeliveryTimeList(localDateList);
                    f.setLastOrderDeliveryTime_toolTipList(objectNodeList);
                }



                f.setPlanStatusName(ProduceMasterPlanStatus.getNameByCode(f.getPlanStatus()));
//                f.setRemainingOrderNum(f.getAllocationNum() == null?0:f.getAllocationNum() - f.getCompleteOrderNum());
//                f.setOrderDeliveryTime(localDateList.get(localDateList.size() -1));
                if (BooleanEnum.YES.getIntCode().equals(f.getLockState())) {
                    f.setRowColorType(3);
                }
                if (f.getPlanStatus().equals(ProduceMasterPlanStatus.PLANNED.getCode())) {

                    if (f.getLockState().equals(BooleanEnum.NO.getCode().intValue())) {
                        //计划中 未锁定 --->按钮状态: 取消计划、未锁定计划、执行计划
                        f.setBtnsStatus(1);
                    } else {
                        //计划中 未锁定 --->按钮状态: 解锁计划、执行计划
                        f.setBtnsStatus(2);
                    }
                } else {
                    //执行中的 --> 申请调整、标记完成
                    f.setBtnsStatus(3);
                }

                //设置延期数量
                handleSetRemindMap(f, orderDeliveryTimeMap);
            });

            //第一条合并多个
            MasterPlanViewDto planViewDto = viewDtos.iterator().next();
            planViewDto.setHangerLineName_cellConfig(getCellConfig(viewDtos.size()));
            planViewDto.setPeopleNumber_cellConfig(getCellConfig(viewDtos.size()));
            planViewDto.setRowSelection_cellConfig(getCellConfig(viewDtos.size()));



            masterPlanViewDtos.addAll(viewDtos);
        }

        return masterPlanViewDtos;
    }

    private static void handleSetRemindMap(MasterPlanViewDto f, Map<String, Map<LocalDate, Long>> orderDeliveryTimeMap) {

        //获取订单数量校验订单是否有延期
        if (orderDeliveryTimeMap.containsKey(f.getModelId()) && f.getTotalCompleteOrderNum() != null){

            //延期预警
            List<JSONObject> objectList = new ArrayList<>();
            AtomicInteger totalCompleteOrderNumAtomic = new AtomicInteger(f.getTotalCompleteOrderNum());

            //主计划返回提醒设置
            List<Boolean> booleans = new ArrayList<>();

            Map<LocalDate, Long> deliveryTimeNumMap = orderDeliveryTimeMap.get(f.getModelId());
            //遍历处理订单映射是否有延期数据
            //复制一份，下面校验过的日期需要删除，为了给后面的数据在用
            Map<LocalDate, Long> copyMap = new LinkedHashMap<>(deliveryTimeNumMap);
            Iterator<Map.Entry<LocalDate, Long>> summaryStatisticsMapIterator = copyMap.entrySet().iterator();
            while (summaryStatisticsMapIterator.hasNext()){
                Map.Entry<LocalDate, Long> integerEntry = summaryStatisticsMapIterator.next();
                LocalDate date = integerEntry.getKey();
                Integer summaryStatistics = integerEntry.getValue().intValue();

                JSONObject tmpObj = new JSONObject();
                objectList.add(tmpObj);
                tmpObj.set("orderNum",summaryStatistics);
                tmpObj.set("orderDeliveryTime",date);
                if (date.isBefore(LocalDate.now())) {
                    //订单交期在当前日期之前
                    if (totalCompleteOrderNumAtomic.get() >= summaryStatistics){
                        //完成总数量大于交期数量
                        tmpObj.set("remind","正常");
                        //逐个日期递减
                        totalCompleteOrderNumAtomic.set(totalCompleteOrderNumAtomic.get() - summaryStatistics);
                        booleans.add(true);
                    }else {
                        //延期数量
                        int delayInteger = summaryStatistics - totalCompleteOrderNumAtomic.get();
                        //延期时间
                        Period period = Period.between(date, LocalDate.now());
                        //完成总数量大于交期数量
                        tmpObj.set("remind",delayInteger+ "件延期"+ period.getDays() +"天");
                        //后续全部设置为0，因为没有订单满足递减了
                        totalCompleteOrderNumAtomic.set(0);
                    }
                }else {
                    //订单交期在当前日期之后
                    tmpObj.set("remind","正常");
                    booleans.add(true);
                }
            }

            f.setItemRemindMap(objectList);
            if (CollUtil.isNotEmpty( objectList) && booleans.size() == objectList.size()){
                f.setItemRemindName("正常");
                f.setItemRemindName_btn(false);
                f.setItemRemindName_color("#2db7f5");
            }else {
                f.setItemRemindName("延期提醒");
                f.setItemRemindName_btn(true);
                f.setItemRemindName_color("#f50");
            }
        }
    }

    /**
     * 取消主计划
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean cancelMasterPlant(MasterPlanModifyDto modifyDto) {

        String id = modifyDto.getId();
        MasterPlan masterPlan = biz.queryById(id);
        if (!masterPlan.getPlanStatus().equals(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode())) {
            throw new ServiceException("只有待排才可以取消计划");
        }

        List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().masterPlanId(id).build());
        if (CollUtil.isNotEmpty(masterPlanItems)){
            List<String> masterPlanItemIdList = masterPlanItems.stream().map(MasterPlanItem::getId).toList();

            //更改待排订单状态
            String waitOrderPoolId = masterPlan.getWaitOrderPoolId();
            WaitOrderPool waitOrderPool = WaitOrderPool.builder().id(waitOrderPoolId).produceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode()).build();
            waitOrderPoolBiz.updateById(waitOrderPool);
            List<WaitOrderPoolItem> waitOrderPoolItems = masterPlanItems.stream().map(m -> WaitOrderPoolItem.builder().id(m.getWaitOrderPoolItemId()).waitOrderPoolId(waitOrderPoolId).produceStatus(ProduceWaitOrderStatus.WAIT_SCHEDULING.getCode()).build()).toList();
            waitOrderPoolItemBiz.updateBatchById(waitOrderPoolItems);
            masterPlanItemBiz.removeByIds(masterPlanItemIdList);
        }


        //删除主计划
        boolean removeById = biz.removeById(masterPlan.getId());
        return removeById;
    }

    /**
     * 执行主计划流转转款计划 (如果当前计划之前也是待排计划或者是锁定计划，那么也需要一并将之前的计划执行)
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean executeMasterPlant(MasterPlanModifyDto modifyDto) {

        String id = modifyDto.getId();
        MasterPlan masterPlan = biz.queryById(id);
        if (ObjectUtil.isEmpty(masterPlan)) {
            throw new ServiceException("查询不到主计划数据,数据异常");
        }

        executePlanHandle(masterPlan);

        //按照产线修改班组排产日期设置
        String hangerLineId = masterPlan.getHangerLineId();
        updateSchedulingLineDate(hangerLineId);

        return true;

    }


    /**
     * 执行计划流转转款计划处理
     *
     * @param masterPlan
     */
    private void executePlanHandle(MasterPlan masterPlan) {
        //校验数据是否已经维护
        if (masterPlan.getAllocationNum() == null
                || masterPlan.getReserveRatio() == null
                || masterPlan.getAfterPlanTargetNum() == null
                || masterPlan.getEfficiency() == null
                || masterPlan.getPlanLaunchDate() == null) {
            throw new ServiceException("执行计划的计划数据未完善");
        }
        //执行种的 计划不需要执行
        if (masterPlan.getPlanStatus().equals(ProduceMasterPlanStatus.EXECUTE.getCode())) {
            return;
        }

        //查询当前产线下面计划中之前的的数据 (过滤当前的主计划,查询当前产线下历史的最近的主数据,并且前面的数据只查询执行中、已完成)
        MasterPlanQueryDto planQueryDto = MasterPlanQueryDto.builder().nePlanStatus(ProduceMasterPlanStatus.PLANNED.getCode()).neId(masterPlan.getId()).hangerLineId(masterPlan.getHangerLineId()).leLastOrderDeliveryTime(masterPlan.getLastOrderDeliveryTime()).build();
        MasterPlan beforeMasterPlan = biz.queryByModel(planQueryDto);

        TransferPlanAddDto planAddDto = TransferPlanAddDto.builder().build();
        BeanUtil.copyProperties(masterPlan, planAddDto);
        planAddDto.setMasterPlanId(masterPlan.getId());
        planAddDto.setStartLineStatus(Boolean.FALSE);
        planAddDto.setHandoverTime(masterPlan.getPlanLaunchDate());
        planAddDto.setOrderNum(masterPlan.getTotalOrderNum());
        planAddDto.setLineId(masterPlan.getHangerLineId());
        planAddDto.setLineName(masterPlan.getHangerLineName());

        if (ObjectUtil.isNotEmpty(beforeMasterPlan)) {
            planAddDto.setOldModelId(beforeMasterPlan.getModelId());
            planAddDto.setOldModelCode(beforeMasterPlan.getModelCode());
        }

        //todo 工艺后面取得是pdm的工艺字段
        TransferTimeRule transferTimeRule = null;
        if (StrUtil.isNotBlank(masterPlan.getSpecialCraftsmanship())) {
            TransferTimeRuleQueryDto timeRuleQueryDto = TransferTimeRuleQueryDto.builder().build();
            timeRuleQueryDto.setEqSpecialCraftsmanship(masterPlan.getSpecialCraftsmanship());
            transferTimeRule = transferTimeRuleBiz.queryByModel(timeRuleQueryDto);
            if (ObjectUtil.isEmpty(transferTimeRule)) {
                //todo  默认工艺,前期先查询默认工艺这个数据，后面再匹配对应数据
                timeRuleQueryDto.setEqSpecialCraftsmanship("默认工艺");
                transferTimeRule = transferTimeRuleBiz.queryByModel(timeRuleQueryDto);
            }
        } else {
            TransferTimeRuleQueryDto timeRuleQueryDto = TransferTimeRuleQueryDto.builder().build();
            timeRuleQueryDto.setEqSpecialCraftsmanship("默认工艺");
            transferTimeRule = transferTimeRuleBiz.queryByModel(timeRuleQueryDto);
        }


        if (ObjectUtil.isNotEmpty(transferTimeRule)) {
            handleTransferTimeRule(planAddDto, transferTimeRule);
        }


        planAddDto.setCreateName(null);
        planAddDto.setUpdateName(null);
        planAddDto.setUpdateTime(null);
        planAddDto.setCreator(null);
        planAddDto.setUpdater(null);
        transferPlanBiz.add(planAddDto);

        masterPlan.setPlanStatus(ProduceMasterPlanStatus.EXECUTE.getCode());
        biz.updateById(masterPlan);

        //更新计划详情执行记录
        List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().masterPlanId(masterPlan.getId()).build());
        if (CollUtil.isNotEmpty(masterPlanItems)){
            masterPlanItems.forEach(f -> f.setPlanStatus(ProduceMasterPlanStatus.EXECUTE.getCode()));
            masterPlanItemBiz.updateBatchById(masterPlanItems);
        }


        if (ObjectUtil.isNotEmpty(beforeMasterPlan)) {
            //执行订单交期排在前面的计划
            executePlanHandle(beforeMasterPlan);
        }
    }

    private static void handleTransferTimeRule(TransferPlanAddDto planAddDto, TransferTimeRule transferTimeRule) {
        LocalDate handoverTime = planAddDto.getHandoverTime();
        if (transferTimeRule.getTrainingTime() != null) {
            planAddDto.setTrainTime(handoverTime.minusDays(transferTimeRule.getTrainingTime()));
        }

        //配套日期按照培训时间来计算
        if (planAddDto.getTrainTime() != null) {
            planAddDto.setCropMatingTime(planAddDto.getTrainTime().minusDays(transferTimeRule.getCropMatchingDate()));
        }
        if (transferTimeRule.getTrimmingMatchingDate() != null) {
            planAddDto.setCropCompleteTime(handoverTime.minusDays(transferTimeRule.getTrimmingMatchingDate()));
        }
        if (transferTimeRule.getPrenatalSampleDate() != null) {
            planAddDto.setProduceBeforeSupplementTime(handoverTime.minusDays(transferTimeRule.getPrenatalSampleDate()));
        }
    }

    /**
     * 查询甘特图
     *
     * @param queryMasterPlanDto 查询主计划dto
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2024/05/26 13:55:29
     */
    @Override
    public JSONArray queryGanttChart(MasterPlanQueryDto queryMasterPlanDto) {
        List<MasterPlan> masterPlans = biz.queryList(queryMasterPlanDto);

        if (CollUtil.isEmpty(masterPlans)) {
            return new JSONArray();
        }
        List<String> lineIdList = masterPlans.stream().map(MasterPlan::getHangerLineId).distinct().collect(Collectors.toList());

        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        Map<String, String> lineIdMap = hangerLineViewDtos.stream().collect(Collectors.toMap(f -> f.getId(), f -> f.getDeptId()));

        //上线日期最小
        Optional<MasterPlan> minPlanLaunchDate = masterPlans.stream().filter(m -> m.getPlanLaunchDate() != null).min(Comparator.comparing(MasterPlan::getPlanLaunchDate));
        //下线日期最大
        Optional<MasterPlan> maxPlanOfflineDate = masterPlans.stream().filter(m -> m.getPlanOfflineDate() != null).max(Comparator.comparing(MasterPlan::getPlanOfflineDate));
        LocalDate planLaunchDate = null;
        LocalDate planOfflineDate = null;
        if (minPlanLaunchDate.isPresent() && maxPlanOfflineDate.isPresent()) {
            // 获取当前时间所在周的第一天的日期
            planLaunchDate = minPlanLaunchDate.get().getPlanLaunchDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            // 获取当前时间所在周的最后一天的日期
            planOfflineDate = maxPlanOfflineDate.get().getPlanOfflineDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        }
        if (ObjectUtil.isEmpty(planLaunchDate) || ObjectUtil.isEmpty(planOfflineDate)) {
            return new JSONArray();
        }
        LocalDate finalPlanLaunchDate = planLaunchDate;
        LocalDate finalPlanOfflineDate = planOfflineDate;


        // 查询部门排班组日历  非工作日
        List<CalendarSettingViewDto> calendarSettingViewDtos =
                dataCalendarSettingClient.queryList(CalendarSettingQueryDto.builder().startSolarCalendarTime(finalPlanLaunchDate).endSolarCalendarTime(finalPlanOfflineDate).workStatus(Boolean.TRUE).build());
        List<LocalDate> currencyDateList = calendarSettingViewDtos.stream().map(CalendarSettingViewDto::getSolarCalendarTime).collect(Collectors.toList());

        List<CalendarSettingDept> dataCalendarSettingGetVos = calendarSettingDeptService.queryList(CalendarSettingDeptQueryDto
                .builder().workStatus(Boolean.TRUE).build());
        Map<String, List<CalendarSettingDept>> gameCalendarSettingMap = new HashMap<>();
        if (CollUtil.isNotEmpty(dataCalendarSettingGetVos)) {
            gameCalendarSettingMap = dataCalendarSettingGetVos.stream().collect(Collectors.groupingBy(CalendarSettingDept::getAccountDeptId));
        }

        // 查询待排订单池
        List<String> waitOrderPoolIdList = masterPlans.stream().map(MasterPlan::getWaitOrderPoolId).distinct().collect(Collectors.toList());
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(waitOrderPoolIdList).build());
        // 按照待排订单池id进行分组
        Map<String, List<WaitOrderPoolItem>> waitOrderPoolItemMap = new HashMap<>();
        if (CollUtil.isNotEmpty(waitOrderPoolItems)) {
            waitOrderPoolItemMap = waitOrderPoolItems.stream().collect(Collectors.groupingBy(WaitOrderPoolItem::getWaitOrderPoolId));
        }
        // 按照产线名称进行合并数据
        Map<String, List<MasterPlan>> lineNameGroup = masterPlans.stream().filter(m -> m.getPlanLaunchDate() != null && m.getPlanOfflineDate() != null).collect(Collectors.groupingBy(MasterPlan::getHangerLineName));


        // 合并单元格配置
        Map<String, Integer> cellConfigZero = new HashMap<>();
        cellConfigZero.put("rowSpan", 0);

        JSONArray returnArray = JSONUtil.createArray();
        List<LocalDate> finalHolidayLocalDates = currencyDateList;
        Map<String, List<WaitOrderPoolItem>> finalWaitOrderPoolItemMap = waitOrderPoolItemMap;

        Map<String, List<CalendarSettingDept>> finalGameCalendarSettingMap = gameCalendarSettingMap;
        lineNameGroup.forEach((name, v) -> {
            JSONObject lineObj = JSONUtil.createObj();

            // 班组排班组日历  非工作日
            if (lineIdMap.containsKey(v.get(0).getHangerLineId())) {
                if (finalGameCalendarSettingMap.containsKey(lineIdMap.get(v.get(0).getHangerLineId()))) {
                    List<CalendarSettingDept> calendarSettingDepts = finalGameCalendarSettingMap.get(lineIdMap.get(v.get(0).getHangerLineId()));
                    List<LocalDate> solarCalendarTimeList = calendarSettingDepts.stream().map(CalendarSettingDept::getSolarCalendarTime).distinct().collect(Collectors.toList());
                    currencyDateList.addAll(solarCalendarTimeList);
                }
            }

            // 甘特图展示开始时间
            lineObj.set("start", finalPlanLaunchDate);
            // 甘特图展示结束时间
            lineObj.set("end", finalPlanOfflineDate);
            // 班组名称
            lineObj.set("lineName", name);
            // 合并单元格
            lineObj.set("rowSpan", v.size() + 1);
            // 班组id
            lineObj.set("id", v.get(0).getHangerLineId());
            lineObj.set("progress", 0);
            lineObj.set("type", "project");
            // 班组人数
            if (v.get(0).getPeopleNumber() != null) {
                lineObj.set("personNum", v.get(0).getPeopleNumber());
            } else {
                lineObj.set("personNum", 0);
            }

            lineObj.set("hideChildren", Boolean.FALSE);
            lineObj.set("displayOrder", 1);


            JSONArray tableRowDataList = JSONUtil.createArray();


            // 循环遍历日期
            if (finalPlanLaunchDate != null && finalPlanOfflineDate != null) {
                // 循环遍历日期->获取日期颜色
                orderGanttChartRowDataHandColor(v, finalPlanLaunchDate, finalPlanOfflineDate, finalHolidayLocalDates, tableRowDataList);
            }
            JSONObject tableRowData = JSONUtil.createObj();
            tableRowData.set("cellsData", tableRowDataList);
            lineObj.set("tableRowData", tableRowData);

            JSONArray lineList = JSONUtil.createArray();
            //查询设置甘特图具体的日期明细数据
            queryGanttChartDataDetail(v, finalWaitOrderPoolItemMap, cellConfigZero, lineList);
            lineObj.set("data", lineList);
            returnArray.add(lineObj);
        });

        return returnArray;
    }

    /**
     * 查询设置甘特图具体的日期明细数据
     * @param v
     * @param finalWaitOrderPoolItemMap
     * @param cellConfigZero
     * @param lineList
     */
    private static void queryGanttChartDataDetail(List<MasterPlan> v, Map<String, List<WaitOrderPoolItem>> finalWaitOrderPoolItemMap, Map<String, Integer> cellConfigZero, JSONArray lineList) {
        for (MasterPlan masterPlan : v) {
            JSONObject tableObj = JSONUtil.createObj();
            JSONObject tipsObj = JSONUtil.createObj();
            tableObj.set("id", masterPlan.getId());
            tableObj.set("name", "");
            tableObj.set("modelCode", masterPlan.getModelCode());
            tableObj.set("styleClassifyName", masterPlan.getStyleClassifyName());
            tableObj.set("confirmContractDate", "最晚合同交期:" + masterPlan.getLastOrderDeliveryTime());
            if (masterPlan.getPlanLaunchDate() == null || masterPlan.getPlanOfflineDate() == null) {
                continue;
            }
            tableObj.set("start", masterPlan.getPlanLaunchDate());
            tableObj.set("end", masterPlan.getPlanOfflineDate());
            JSONObject styleObj = JSONUtil.createObj();
            //计划中
            if (masterPlan.getPlanStatus().equals(1)) {
                styleObj.set("backgroundColor", "#99FFFF");
            }
            //执行中
            if (masterPlan.getPlanStatus().equals(2)) {
                styleObj.set("backgroundColor", "#CCBBFF");
            }
            //已完成
            if (masterPlan.getPlanStatus().equals(4)) {
                styleObj.set("backgroundColor", "#00FF00");
            }
            tableObj.set("styles", styleObj);


            //tableConfig
            JSONObject tableConfig = JSONUtil.createObj();
            //1. 表头
            JSONArray columns = JSONUtil.createArray();
            JSONObject columnObj = JSONUtil.createObj();
            columnObj.set("title", "订单交期");
            columnObj.set("dataIndex", "orderDeliveryTime");
            columns.add(columnObj);

            columnObj = JSONUtil.createObj();
            columnObj.set("title", "订单数量");
            columnObj.set("dataIndex", "orderNum");
            columns.add(columnObj);

            columnObj = JSONUtil.createObj();
            columnObj.set("title", "预排产数量");
            columnObj.set("dataIndex", "budgetOrderNum");
            columns.add(columnObj);

            columnObj = JSONUtil.createObj();
            columnObj.set("title", "分配数");
            columnObj.set("dataIndex", "allocationNum");
            columns.add(columnObj);

            columnObj = JSONUtil.createObj();
            columnObj.set("title", "计划上线日期");
            columnObj.set("dataIndex", "planLaunchDate");
            columns.add(columnObj);

            columnObj = JSONUtil.createObj();
            columnObj.set("title", "计划下线日期");
            columnObj.set("dataIndex", "planOfflineDate");
            columns.add(columnObj);

            tableConfig.set("columns", columns);

            //2. 数据
            JSONArray dataSource = JSONUtil.createArray();
            if (finalWaitOrderPoolItemMap.containsKey(masterPlan.getWaitOrderPoolId())) {
                List<WaitOrderPoolItem> waitOrderPoolItemList = finalWaitOrderPoolItemMap.get(masterPlan.getWaitOrderPoolId());
                if (CollUtil.isNotEmpty(waitOrderPoolItemList)) {
                    Map<String, Integer> cellConfigTwo = new HashMap<>();
                    cellConfigTwo.put("rowSpan", waitOrderPoolItemList.size());
                    for (int i = 0; i < waitOrderPoolItemList.size(); i++) {
                        WaitOrderPoolItem waitOrderPoolItem = waitOrderPoolItemList.get(i);
                        JSONObject tmpObj = JSONUtil.createObj();
                        tmpObj.set("orderDeliveryTime", waitOrderPoolItem.getOrderDeliveryTime());
                        tmpObj.set("orderNum", waitOrderPoolItem.getOrderNum());
                        tmpObj.set("budgetOrderNum", waitOrderPoolItem.getBudgetOrderNum());
                        tmpObj.set("allocationNum", masterPlan.getAllocationNum());
                        if (i == 0) {
                            tmpObj.set("allocationNum_cellConfig", cellConfigTwo);
                        } else {
                            tmpObj.set("allocationNum_cellConfig", cellConfigZero);
                        }
                        tmpObj.set("planLaunchDate", masterPlan.getPlanLaunchDate());
                        if (i == 0) {
                            tmpObj.set("planLaunchDate_cellConfig", cellConfigTwo);
                        } else {
                            tmpObj.set("planLaunchDate_cellConfig", cellConfigZero);
                        }
                        tmpObj.set("planOfflineDate", masterPlan.getPlanOfflineDate());
                        if (i == 0) {
                            tmpObj.set("planOfflineDate_cellConfig", cellConfigTwo);
                        } else {
                            tmpObj.set("planOfflineDate_cellConfig", cellConfigZero);
                        }
                        dataSource.add(tmpObj);
                    }
                }
            }
            tableConfig.set("dataSource", dataSource);
            tipsObj.set("tips", tableConfig);
            tableObj.set("tableRowData", tipsObj);
            lineList.add(tableObj);
        }
    }

    /**
     * 订单甘特图
     *
     * @param queryMasterPlanDto 查询主计划dto
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2024/05/29 10:08:56
     */
    @Override
    public JSONArray orderGanttChart(MasterPlanQueryDto queryMasterPlanDto) {
        List<MasterPlan> masterPlans = biz.queryList(queryMasterPlanDto);

        if (CollUtil.isEmpty(masterPlans)) {
            return new JSONArray();
        }
        // 主计划按照 型号+款式+品牌+季节进行分组
        Map<String, List<MasterPlan>> masterPlanMap = masterPlans
                .stream().filter(m -> m.getPlanLaunchDate() != null && m.getPlanOfflineDate() != null).collect(Collectors.groupingBy(m -> m.getModelId() + "_" + m.getStyleClassifyId() + "_" + m.getBrandId() + "_" + m.getQuarterDictionaryDetailCode()));

        if (CollUtil.isEmpty(masterPlans)) {
            return new JSONArray();
        }

        //上线日期最小
        Optional<MasterPlan> minPlanLaunchDate = masterPlans.stream().filter(m -> m.getPlanLaunchDate() != null).min(Comparator.comparing(MasterPlan::getPlanLaunchDate));
        //下线日期最大
        Optional<MasterPlan> maxPlanOfflineDate = masterPlans.stream().filter(m -> m.getPlanOfflineDate() != null).max(Comparator.comparing(MasterPlan::getPlanOfflineDate));
        LocalDate planLaunchDate;
        LocalDate planOfflineDate;
        if (minPlanLaunchDate.isPresent() && maxPlanOfflineDate.isPresent()) {
            // 获取当前时间所在周的第一天的日期
            planLaunchDate = minPlanLaunchDate.get().getPlanLaunchDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            // 获取当前时间所在周的最后一天的日期
            planOfflineDate = maxPlanOfflineDate.get().getPlanOfflineDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        } else {
            return new JSONArray();
        }
        LocalDate finalPlanLaunchDate = planLaunchDate;
        LocalDate finalPlanOfflineDate = planOfflineDate;

        // 查询部门排班组日历  非工作日
        List<CalendarSettingViewDto> calendarSettingViewDtos =
                dataCalendarSettingClient.queryList(CalendarSettingQueryDto.builder().startSolarCalendarTime(finalPlanLaunchDate).endSolarCalendarTime(finalPlanOfflineDate).workStatus(Boolean.TRUE).build());
        List<LocalDate> currencyDateList = calendarSettingViewDtos.stream().map(CalendarSettingViewDto::getSolarCalendarTime).collect(Collectors.toList());

        // 查询待排订单池
        Map<String, List<OrderDetails>> orderDetailsMap = new HashMap<>();
        Map<String, List<WaitOrderPoolItem>> waitOrderPoolItemMap = new HashMap<>();
        handleGetWaitOrderPool(masterPlans, waitOrderPoolItemMap, orderDetailsMap);

        JSONArray returnArray = JSONUtil.createArray();
        // 甘特图数据展示封装
        if (CollUtil.isNotEmpty(masterPlanMap)) {
            List<LocalDate> finalHolidayLocalDates = currencyDateList;
            Map<String, List<WaitOrderPoolItem>> finalWaitOrderPoolItemMap = waitOrderPoolItemMap;
            Map<String, List<OrderDetails>> finalOrderDetailsMap = orderDetailsMap;
            masterPlanMap.forEach((k, v) -> {
                JSONObject OrderObj = JSONUtil.createObj();
                if (CollUtil.isNotEmpty(v)) {
                    MasterPlan masterPlanGet = v.get(0);
                    OrderObj.set("start", finalPlanLaunchDate);
                    OrderObj.set("end", finalPlanOfflineDate);
//                    OrderObj.set("lineName","");
                    OrderObj.set("progress", 25);
                    OrderObj.set("rowSpan", v.size() + 1);
//                    OrderObj.set("personNum",0);
                    OrderObj.set("type", "project");
                    OrderObj.set("isDisabled", Boolean.TRUE);
                    OrderObj.set("displayOrder", 4);
                    OrderObj.set("id", masterPlanGet.getId());
                    OrderObj.set("modelCode", masterPlanGet.getModelCode());
                    OrderObj.set("styleClassifyName", masterPlanGet.getStyleClassifyName());
                    OrderObj.set("brandName", masterPlanGet.getBrandName());
                    OrderObj.set("quarterDictionaryDetailName", masterPlanGet.getQuarterDictionaryDetailCode());


                    JSONArray tableRowDataList = JSONUtil.createArray();
                    // 循环遍历日期->获取日期颜色
                    orderGanttChartRowDataHandColor(v, finalPlanLaunchDate, finalPlanOfflineDate, finalHolidayLocalDates, tableRowDataList);

                    JSONObject tableRowData = JSONUtil.createObj();
                    tableRowData.set("cellsData", tableRowDataList);
                    OrderObj.set("tableRowData", tableRowData);

                    JSONArray dataArray = JSONUtil.createArray();
                    for (MasterPlan masterPlan : v) {
                        JSONObject tableObj = JSONUtil.createObj();
                        JSONObject tipsObj = JSONUtil.createObj();
                        tableObj.set("id", masterPlan.getId());
                        tableObj.set("name", "");
                        tableObj.set("modelCode", masterPlan.getModelCode());
                        tableObj.set("styleClassifyName", masterPlan.getStyleClassifyName());
                        tableObj.set("confirmContractDate", "班组:" + masterPlan.getHangerLineName() + "," + "最晚合同交期:" + masterPlan.getLastOrderDeliveryTime());
                        if (masterPlan.getPlanLaunchDate() == null || masterPlan.getPlanOfflineDate() == null) {
                            continue;
                        }
                        tableObj.set("start", masterPlan.getPlanLaunchDate());
                        tableObj.set("end", masterPlan.getPlanOfflineDate());
                        // TODO 完成数比例 待定
                        tableObj.set("progress", 0);
                        tableObj.set("type", "task");
                        tableObj.set("project", "ProjectSampleB");
                        tableObj.set("isDisabled", Boolean.TRUE);
                        tableObj.set("displayOrder", 4);
                        JSONObject styleObj = JSONUtil.createObj();
                        styleObj.set("backgroundColor", "#99FFFF");
                        styleObj.set("progressColor", "#FFFFBB");//#FFDD55
                        tableObj.set("styles", styleObj);


                        //tableConfig
                        JSONObject tableConfig = JSONUtil.createObj();
                        //1. 表头
                        JSONArray columns = JSONUtil.createArray();
                        JSONObject columnObj = JSONUtil.createObj();
                        columnObj.set("title", "货号");
                        columnObj.set("dataIndex", "articleNo");
                        columns.add(columnObj);

                        columnObj = JSONUtil.createObj();
                        columnObj.set("title", "颜色");
                        columnObj.set("dataIndex", "color");
                        columns.add(columnObj);

                        columnObj = JSONUtil.createObj();
                        columnObj.set("title", "尺码");
                        columnObj.set("dataIndex", "measures");
                        columns.add(columnObj);

                        columnObj = JSONUtil.createObj();
                        columnObj.set("title", "订单数");
                        columnObj.set("dataIndex", "orderQuantity");
                        columns.add(columnObj);

                        columnObj = JSONUtil.createObj();
                        columnObj.set("title", "完成数");
                        columnObj.set("dataIndex", "completedQuantity");
                        columns.add(columnObj);

                        tableConfig.set("columns", columns);

                        //2. 数据
                        JSONArray dataSource = JSONUtil.createArray();
                        if (finalWaitOrderPoolItemMap.containsKey(masterPlan.getWaitOrderPoolId())) {
                            List<WaitOrderPoolItem> waitOrderPoolItemList = finalWaitOrderPoolItemMap.get(masterPlan.getWaitOrderPoolId());
                            for (WaitOrderPoolItem waitOrderPoolItem : waitOrderPoolItemList) {
                                if (finalOrderDetailsMap.containsKey(waitOrderPoolItem.getOrderId())) {
                                    List<OrderDetails> orderDetails = finalOrderDetailsMap.get(waitOrderPoolItem.getOrderId());
                                    for (OrderDetails orderDetail : orderDetails) {
                                        JSONObject tmpObj = JSONUtil.createObj();
                                        tmpObj.set("articleNo", orderDetail.getArticleNo());
                                        tmpObj.set("color", orderDetail.getColour());
                                        tmpObj.set("measures", orderDetail.getMeasures());
                                        tmpObj.set("orderQuantity", orderDetail.getNumber());
                                        //TODO 完成数 待定
                                        tmpObj.set("completedQuantity", 0);
                                        dataSource.add(tmpObj);
                                    }

                                }

                            }

                        }
                        tableConfig.set("dataSource", dataSource);
                        tipsObj.set("tips", tableConfig);
                        tableObj.set("tableRowData", tipsObj);
                        dataArray.add(tableObj);
                    }
                    OrderObj.set("data", dataArray);
                }
                returnArray.add(OrderObj);
            });

        }
        return returnArray;
    }

    /**
     * 查询待排订单池
     * @param masterPlans
     * @param waitOrderPoolItemMap
     * @param orderDetailsMap
     */
    private void handleGetWaitOrderPool(List<MasterPlan> masterPlans, Map<String, List<WaitOrderPoolItem>> waitOrderPoolItemMap, Map<String, List<OrderDetails>> orderDetailsMap) {
        List<String> waitOrderPoolIdList = masterPlans.stream().map(MasterPlan::getWaitOrderPoolId).distinct().collect(Collectors.toList());
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolIdList(waitOrderPoolIdList).build());
        if (CollUtil.isNotEmpty(waitOrderPoolItems)) {
            waitOrderPoolItemMap.putAll(waitOrderPoolItems.stream().collect(Collectors.groupingBy(WaitOrderPoolItem::getWaitOrderPoolId)));
            List<String> orderIdList = waitOrderPoolItems.stream().map(WaitOrderPoolItem::getOrderId).distinct().collect(Collectors.toList());
            // 查询订单详情
            List<OrderDetails> orderDetails = orderDetailsBiz.queryList(OrderDetailsQueryDto.builder().orderIdList(orderIdList).build());
            if (CollUtil.isNotEmpty(orderDetails)) {
                orderDetailsMap.putAll(orderDetails.stream().collect(Collectors.groupingBy(OrderDetails::getOrderId)));
            }
        }
    }

    /**
     * // 循环遍历日期->获取日期颜色
     * @param v
     * @param finalPlanLaunchDate
     * @param finalPlanOfflineDate
     * @param finalHolidayLocalDates
     * @param tableRowDataList
     */
    private static void orderGanttChartRowDataHandColor(List<MasterPlan> v, LocalDate finalPlanLaunchDate, LocalDate finalPlanOfflineDate, List<LocalDate> finalHolidayLocalDates, JSONArray tableRowDataList) {
        LocalDate currentDate = finalPlanLaunchDate;
        while (!currentDate.isAfter(finalPlanOfflineDate)) {
            JSONObject date = JSONUtil.createObj();
            date.set("date", currentDate);
            if (finalHolidayLocalDates.contains(currentDate)) {
                // 节假日
                date.set("color", "#fff");
            } else {
                // 判断当前循环日期是否在计划日期中
                for (MasterPlan masterPlan : v) {
                    if (ObjectUtil.isEmpty(masterPlan.getPlanLaunchDate()) || ObjectUtil.isEmpty(masterPlan.getPlanOfflineDate())) {
                        continue;
                    }
                    if ((currentDate.isAfter(masterPlan.getPlanLaunchDate()) || currentDate.isEqual(masterPlan.getPlanLaunchDate()))
                            && (currentDate.isBefore(masterPlan.getPlanOfflineDate()) || currentDate.isEqual(masterPlan.getPlanOfflineDate()))) {
                        date.set("color", "green");
                        break;
                    }
                }
                if (ObjectUtil.isEmpty(date.get("color"))) {
                    date.set("color", "#FFBB66");
                }
            }
            tableRowDataList.add(date);
            currentDate = currentDate.plusDays(1);
        }
    }

    /**
     * 主计划-重新预排生成
     *
     * @param masterPlanAddDto
     * @return
     */
    @Override
    public Boolean beforehandScheduling(MasterPlanAddDto masterPlanAddDto) {

        //查询符合计划中的  主计划数据（查询计划中、未锁定计划）
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().planStatus(ProduceMasterPlanStatus.PLANNED.getCode()).lockState(BooleanEnum.NO.getCode().intValue()).build());
        if (CollUtil.isEmpty(masterPlans)) {
            throw new ServiceException("没有计划中的主计划数据");
        }
        List<String> masterPlanIdList = masterPlans.stream().map(MasterPlan::getId).toList();
        List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().masterPlanIdList(masterPlanIdList).build());
        List<String> masterPlanItemIdList = masterPlanItems.stream().map(MasterPlanItem::getId).toList();
        //删除主计划数据,重新查询待排订单数据重新排产
        biz.removeByIds(masterPlanIdList);
        masterPlanItemBiz.removeByIds(masterPlanItemIdList);


        List<String> waitOrderPoolIdList = masterPlans.stream().map(MasterPlan::getWaitOrderPoolId).toList();

//        waitOrderPoolServiceImpl.saveMasterPlan(waitOrderPoolIdList);
        waitOrderPoolServiceImpl.saveMasterPlanNew(waitOrderPoolIdList);


        return true;
    }

    /**
     * 按条件查询订单计划分配明细数量
     *
     * @param planQueryDto
     * @return
     */
    @Override
    public RestResult<List<MasterPlanIAllocationVo>> queryAllocationData(MasterPlanQueryDto planQueryDto) {

        MasterPlan masterPlan = biz.queryById(planQueryDto.getId());
        if (ObjectUtil.isEmpty(masterPlan)){
            throw new ServiceException("主计划数据未找到");
        }
        //按照款式查询主计划
        List<MasterPlan> masterPlanList = biz.queryList(MasterPlanQueryDto.builder().nePlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode()).modelId(planQueryDto.getModelId()).build());

        List<MasterPlanIAllocationVo> planIAllocationVos = new ArrayList<>();
        masterPlanList.forEach(masterPlanEntity -> {
            planIAllocationVos.add(BeanUtil.copyProperties(masterPlanEntity, MasterPlanIAllocationVo.class));
        });

        //数量统计
        int allocationNum = masterPlanList.stream().mapToInt(m -> m.getAllocationNum() == null ? 0 : m.getAllocationNum()).sum();
        int totalBudgetOrderNum = masterPlanList.iterator().next().getTotalBudgetOrderNum();
        List<TotalVO> totalList = new ArrayList<>(2);
        totalList.add(TotalVO.builder().title("预排产总数").number(String.valueOf(totalBudgetOrderNum)).build());
        totalList.add(TotalVO.builder().title("已分配总数").number(String.valueOf(allocationNum)).build());

        return RestResult.success(planIAllocationVos, null, totalList);
    }


    /**
     * 查询新产线分配数据
     *
     * @param masterPlanQueryDto
     * @return
     */
    @Override
    public List<ObjectNode> queryNewLineAllocation(MasterPlanQueryDto masterPlanQueryDto) {

        //前端要求结构  产线 + 模板数据

        //校验必填数据
        if (StrUtil.isBlank(masterPlanQueryDto.getWaitOrderPoolId())) {
            throw new ServiceException("主计划待排订单池数据主键为传入");
        }

        WaitOrderPool waitOrderPool = waitOrderPoolBiz.queryById(masterPlanQueryDto.getWaitOrderPoolId());

        //过滤已关联过的产线
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().hangerLineId(masterPlanQueryDto.getHangerLineId()).waitOrderPoolId(masterPlanQueryDto.getWaitOrderPoolId()).build());
        List<String> lineIdList = masterPlans.stream().map(MasterPlan::getHangerLineId).toList();
        List<String> masterPlanIdList = masterPlans.stream().map(MasterPlan::getId).toList();


        //产线人数计算
        TeamPositioningQueryDto queryDto = TeamPositioningQueryDto.builder().lineIdList(lineIdList).build();
        queryDto.setSortColumn("+lineCode");

        List<TeamPositioning> teamPositionings = teamPositioningBiz.queryList(queryDto);
        if (CollUtil.isEmpty(teamPositionings)) {
            throw new ServiceException("班组定位未设置");
        }

        //查询关联主计划产线的一条标准模板数据
        MasterPlanQueryDto planQueryDto = MasterPlanQueryDto.builder().build();
//        planQueryDto.setHangerLineId(lineIdList.get(0));
        planQueryDto.setWaitOrderPoolId(masterPlanQueryDto.getWaitOrderPoolId());
        planQueryDto.setIdList(masterPlanIdList);
        List<MasterPlanIAllocationVo> masterPlanItemViewDtos = biz.queryAllocationData(planQueryDto);


        //返回产线数据
        List<ObjectNode> objectNodes = new ArrayList<>();

        for (TeamPositioning teamPositioning : teamPositionings) {
            //已关联返回不处理
            if (lineIdList.contains(teamPositioning.getLineId())) {
                continue;
            }

            ObjectNode lineNode = JsonUtils.createJson();
            objectNodes.add(lineNode);
            //前端特殊需要 key字段与列表ke对应
            lineNode.put("key", teamPositioning.getLineId());
            lineNode.put("hangerLineId", teamPositioning.getLineId());
            lineNode.put("hangerLineCode", teamPositioning.getLineCode());
            lineNode.put("hangerLineName", teamPositioning.getLineName());

            int peopleNumber = teamPositioning.getPeopleNumber();


            //返回数据
            List<MasterPlanIAllocationVo> masterPlanIAllocationVos = BeanUtil.copyToList(masterPlanItemViewDtos, MasterPlanIAllocationVo.class);
            //合并单元格统一标准模板数据处理  (每次都产线需要重新赋值)
            int size = masterPlanItemViewDtos.size();

            masterPlanIAllocationVos.forEach(m -> {
                m.setKey(teamPositioning.getLineId());
                m.setHangerLineId(teamPositioning.getLineId());
                m.setHangerLineCode(teamPositioning.getLineCode());
                m.setHangerLineName(teamPositioning.getLineName());

                //预留产量比例 默认100
                m.setReserveRatio(BigDecimal.valueOf(100));
                //产线人数
                m.setPeopleNumber(peopleNumber);
                //十小时计划效率
                //10小时计划效率计算
                //班组效率(符合班组定位主键、款式品类)
                OrderEfficiencyQueryDto efficiencyQueryDto = OrderEfficiencyQueryDto.builder().build();
//                efficiencyQueryDto.setLineId(m.getHangerLineId());
                efficiencyQueryDto.setTeamPositioningId(teamPositioning.getId());
                efficiencyQueryDto.setDataStyleClassifyId(waitOrderPool.getStyleClassifyId());
                efficiencyQueryDto.setLtOrderQuantity(m.getTotalOrderNum());
                efficiencyQueryDto.setSortColumn("-orderQuantity");
                List<OrderEfficiency> orderEfficiencies = orderEfficiencyBiz.queryList(efficiencyQueryDto);

                //没有默认效率0
                BigDecimal tenHoursEfficiency = BigDecimal.valueOf(0);
                if (CollUtil.isNotEmpty(orderEfficiencies)) {
                    OrderEfficiency orderEfficiency = orderEfficiencies.iterator().next();
                    tenHoursEfficiency = orderEfficiency.getTenHoursEfficiency();
                } else {
                    OrderEfficiency orderEfficiency = orderEfficiencyBiz.queryByModel(OrderEfficiencyQueryDto.builder().dataStyleClassifyId("ALL").teamPositioningId(teamPositioning.getId()).build());
                    if (ObjectUtil.isNotEmpty(orderEfficiency)) {
                        tenHoursEfficiency = orderEfficiency.getTenHoursEfficiency();
                    }
                }

                m.setEfficiency(tenHoursEfficiency);


                m.setBeforePlanTargetNum(0);
                m.setAfterPlanTargetNum(0);
                m.setProductDay(BigDecimal.ZERO);

                //计划上线时间计算
                LocalDate planLaunchDate = teamPositioning.getCustomizeTime();
                if (teamPositioning.getStartTime() != null) {
                    //如果最晚下线时间大于自定义时间，计划上线日期取值最晚时间，否则取自定义时间
                    if (teamPositioning.getStartTime().compareTo(teamPositioning.getCustomizeTime()) > 0) {
                        planLaunchDate = teamPositioning.getStartTime();
                    }
                }
                m.setPlanLaunchDate(planLaunchDate);

                m.setPlanOfflineDate(null);

                m.setAllocationNum(0);
                m.setMasterPlanItemId(null);
                m.setMasterPlanId(null);
                //合并规则
                m.setHangerLineName_cellConfig(getCellConfig(0));
                m.setSah_cellConfig(getCellConfig(0));
                m.setTotalOrderNum_cellConfig(getCellConfig(0));
                m.setAllocationNum_cellConfig(getCellConfig(0));
                m.setReserveRatio_cellConfig(getCellConfig(0));
                m.setBeforePlanTargetNum_cellConfig(getCellConfig(0));
                m.setAfterPlanTargetNum_cellConfig(getCellConfig(0));
                m.setEfficiency_cellConfig(getCellConfig(0));
                m.setProductDay_cellConfig(getCellConfig(0));
                m.setPlanLaunchDate_cellConfig(getCellConfig(0));
                m.setPlanOfflineDate_cellConfig(getCellConfig(0));
                m.setPeopleNumber_cellConfig(getCellConfig(0));
                m.setBtn_cellConfig(getCellConfig(0));
            });
            MasterPlanIAllocationVo planIAllocationVo = masterPlanIAllocationVos.iterator().next();
            planIAllocationVo.setHangerLineName_cellConfig(getCellConfig(size));
            planIAllocationVo.setSah_cellConfig(getCellConfig(size));
            planIAllocationVo.setTotalOrderNum_cellConfig(getCellConfig(size));
            planIAllocationVo.setAllocationNum_cellConfig(getCellConfig(size));
            planIAllocationVo.setReserveRatio_cellConfig(getCellConfig(size));
            planIAllocationVo.setBeforePlanTargetNum_cellConfig(getCellConfig(size));
            planIAllocationVo.setAfterPlanTargetNum_cellConfig(getCellConfig(size));
            planIAllocationVo.setEfficiency_cellConfig(getCellConfig(size));
            planIAllocationVo.setProductDay_cellConfig(getCellConfig(size));
            planIAllocationVo.setPlanLaunchDate_cellConfig(getCellConfig(size));
            planIAllocationVo.setPlanOfflineDate_cellConfig(getCellConfig(size));
            planIAllocationVo.setPeopleNumber_cellConfig(getCellConfig(size));
            planIAllocationVo.setBtn_cellConfig(getCellConfig(size));


            //产线分配数据
            lineNode.putPOJO("allocationData", masterPlanIAllocationVos);
        }

        return objectNodes;
    }

    /**
     * 保存当前待排订单的分配数据
     *
     * @param postItemList
     * @return
     */
    @Override
    public Boolean saveAllocationData(List<MasterPlanItemPostVo> postItemList) {
        //校验空数据
        List<MasterPlanItemPostVo> planItemPostVos = postItemList.stream().filter(f -> f.getAllocationNum() == null || f.getAllocationNum() <= 0).toList();
        if (CollUtil.isNotEmpty(planItemPostVos)) {
            throw new ServiceException("分配数量不允许为0");
        }

        //查询全部预排产的总数量以便校验分配
        String waitOrderPoolId = postItemList.iterator().next().getWaitOrderPoolId();
        List<WaitOrderPoolItem> waitOrderPoolItems = waitOrderPoolItemBiz.queryList(WaitOrderPoolItemQueryDto.builder().waitOrderPoolId(waitOrderPoolId).build());
        int totalBudgetOrderNum = waitOrderPoolItems.stream().mapToInt(WaitOrderPoolItem::getBudgetOrderNum).sum();

        //统计保存的分配数量
        Map<String, Integer> map = postItemList.stream().collect(Collectors.toMap(MasterPlanItemPostVo::getHangerLineId, MasterPlanItemPostVo::getAllocationNum, (k1, k2) -> k2));
        int budgetOrderNumCheck = map.values().stream().mapToInt(i -> i).sum();

        //分配数比对
        if (totalBudgetOrderNum > budgetOrderNumCheck) {
            throw new ServiceException("分配数必须大于预排产总数,分配总数:" + budgetOrderNumCheck + ",预排产总数:" + totalBudgetOrderNum);
        }

        //处理新增产线、删除产线、更新产线
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().waitOrderPoolId(waitOrderPoolId).build());
        //查询主计划明细数据
        List<String> masterIdList = masterPlans.stream().map(MasterPlan::getId).toList();
        Map<String, MasterPlan> masterPlanMap = masterPlans.stream().collect(Collectors.toMap(MasterPlan::getId, Function.identity()));

        List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().masterPlanIdList(masterIdList).build());


        //待删除的产线数据
        List<String> delMasterPlanIdList = masterPlans.stream().map(MasterPlan::getId).collect(Collectors.toList());


        Map<String, List<MasterPlanItemPostVo>> lineGroupMap = postItemList.stream().collect(Collectors.groupingBy(MasterPlanItemPostVo::getHangerLineId));

        for (Map.Entry<String, List<MasterPlanItemPostVo>> listEntry : lineGroupMap.entrySet()) {

            MasterPlanItemPostVo planItemPostVo = listEntry.getValue().iterator().next();

            //校验数据
            if (planItemPostVo.getSah() == null || planItemPostVo.getSah().compareTo(BigDecimal.ZERO) == 0) {
                throw new ServiceException("SAH为空或者为0");
            }
            if (planItemPostVo.getReserveRatio() == null || planItemPostVo.getReserveRatio().compareTo(BigDecimal.ZERO) == 0) {
                throw new ServiceException("预留产量比例不可设置为空或者0");
            }
            if (planItemPostVo.getEfficiency() == null || planItemPostVo.getEfficiency().compareTo(BigDecimal.ZERO) == 0) {
                throw new ServiceException("十小时计划效率不可为空或者0");
            }
            if (planItemPostVo.getPlanLaunchDate() == null) {
                throw new ServiceException("计划上线日期不可为空");
            }

            MasterPlan masterPlan = masterPlans.get(0);
            MasterPlan addOrUpdateMasterPlan = MasterPlan.builder().build();
            BeanUtil.copyProperties(masterPlan, addOrUpdateMasterPlan);
            BeanUtil.copyProperties(planItemPostVo, addOrUpdateMasterPlan);
            addOrUpdateMasterPlan.setId(null);


            //注*：已经保存的数据如果要更新，要判断一下是否更改对应的数据
            if (delMasterPlanIdList.contains(planItemPostVo.getMasterPlanId())) {
                updateData(delMasterPlanIdList, planItemPostVo, masterPlanMap, addOrUpdateMasterPlan, masterPlan);

            } else {
                batchAdd(addOrUpdateMasterPlan, planItemPostVo, masterPlanItems, masterPlan);
            }
        }


        //删除主计划产线数据
        if (CollUtil.isNotEmpty(delMasterPlanIdList) && delMasterPlanIdList.size() > 0) {
            //重新分配订单数据后，可能会删除老产线。新增新的 产线
            List<String> masterPlanItemIdList = masterPlanItems.stream().filter(f -> delMasterPlanIdList.contains(f.getMasterPlanId())).map(MasterPlanItem::getId).toList();
            biz.removeByIds(delMasterPlanIdList);
            masterPlanItemBiz.removeByIds(masterPlanItemIdList);
        }

        return true;
    }

    private void batchAdd(MasterPlan addOrUpdateMasterPlan, MasterPlanItemPostVo planItemPostVo, List<MasterPlanItem> masterPlanItems, MasterPlan masterPlan) {
        //调整后计划目标产量 ( 原计划目标产量 * 预留产量比例)
        if (addOrUpdateMasterPlan.getAfterPlanTargetNum() == null || addOrUpdateMasterPlan.getAfterPlanTargetNum() == 0) {
            int afterPlanTargetNum = BigDecimal.valueOf(addOrUpdateMasterPlan.getBeforePlanTargetNum()).multiply(addOrUpdateMasterPlan.getReserveRatio()).divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP).intValue();
            addOrUpdateMasterPlan.setAfterPlanTargetNum(afterPlanTargetNum);
        }
        //调整后的目标产量
        int beforePlanTargetNum = planItemPostVo.getEfficiency().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(planItemPostVo.getPeopleNumber()))
                .multiply(BigDecimal.valueOf(10))
                .divide(planItemPostVo.getSah(), 3, RoundingMode.HALF_UP)
                .multiply(planItemPostVo.getReserveRatio().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP)).intValue();
        if (beforePlanTargetNum == 0) {
            throw new ServiceException("原计划目标产量计算为0");
        }
        addOrUpdateMasterPlan.setBeforePlanTargetNum(beforePlanTargetNum);

        //调整后计划目标产量 ( 原计划目标产量 * 预留产量比例) （如果未设置则自动计算，已设置取已设置的数据）
        if (planItemPostVo.getAfterPlanTargetNum() == null || planItemPostVo.getAfterPlanTargetNum() == 0) {
            int afterPlanTargetNum = BigDecimal.valueOf(addOrUpdateMasterPlan.getBeforePlanTargetNum())
                    .multiply(addOrUpdateMasterPlan.getReserveRatio())
                    .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP)
                    .intValue();
            addOrUpdateMasterPlan.setAfterPlanTargetNum(afterPlanTargetNum);
        } else {
            addOrUpdateMasterPlan.setAfterPlanTargetNum(planItemPostVo.getAfterPlanTargetNum());
        }

        if (addOrUpdateMasterPlan.getAfterPlanTargetNum() == 0) {
            throw new ServiceException("调整后目标产量计算为0");
        }

        //计划生产天数 (分配数 / 调整后目标产量)
        if (addOrUpdateMasterPlan.getAfterPlanTargetNum() != 0) {
            BigDecimal productDay = BigDecimal.valueOf(addOrUpdateMasterPlan.getAllocationNum()).divide(BigDecimal.valueOf(addOrUpdateMasterPlan.getAfterPlanTargetNum()), 3, RoundingMode.HALF_UP);
            addOrUpdateMasterPlan.setProductDay(productDay);
        }

        //计划上线日期存在，重新计算计划下线日期
        int plusDays = addOrUpdateMasterPlan.getProductDay().setScale(0, RoundingMode.UP).intValue();
        LocalDate planOfflineDate = planItemPostVo.getPlanLaunchDate().plusDays(plusDays);

        addOrUpdateMasterPlan.setPlanLaunchDate(planItemPostVo.getPlanLaunchDate());
        addOrUpdateMasterPlan.setPlanOfflineDate(planOfflineDate);

        //新增数据
        addOrUpdateMasterPlan.setCreateName(null);
        addOrUpdateMasterPlan.setUpdateName(null);
        addOrUpdateMasterPlan.setCreateTime(null);
        addOrUpdateMasterPlan.setUpdateTime(null);
        addOrUpdateMasterPlan.setCreator(null);
        addOrUpdateMasterPlan.setUpdater(null);

        String masterPlanId = IdUtil.getSnowflakeNextIdStr();
        addOrUpdateMasterPlan.setId(masterPlanId);
        biz.save(addOrUpdateMasterPlan);

        //新增主计划明细数据
        List<MasterPlanItem> planItems = masterPlanItems.stream()
                .filter(f -> f.getMasterPlanId().equals(masterPlan.getId()))
                .map(m -> {
                    MasterPlanItem planItem = MasterPlanItem.builder().build();
                    BeanUtil.copyProperties(m, planItem);
                    planItem.setId(null);
                    planItem.setHangerLineId(addOrUpdateMasterPlan.getHangerLineId());
                    planItem.setHangerLineCode(addOrUpdateMasterPlan.getHangerLineCode());
                    planItem.setHangerLineName(addOrUpdateMasterPlan.getHangerLineName());
                    planItem.setMasterPlanId(addOrUpdateMasterPlan.getId());

                    planItem.setCreateName(null);
                    planItem.setUpdateName(null);
                    planItem.setCreateTime(null);
                    planItem.setUpdateTime(null);
                    planItem.setCreator(null);
                    planItem.setUpdater(null);
                    return planItem;
                }).toList();
        masterPlanItemBiz.saveBatch(planItems);
    }

    private void updateData(List<String> delMasterPlanIdList, MasterPlanItemPostVo planItemPostVo, Map<String, MasterPlan> masterPlanMap, MasterPlan addOrUpdateMasterPlan, MasterPlan masterPlan) {
        //更新数据
        //包含关系 更新处理
        delMasterPlanIdList.remove(planItemPostVo.getMasterPlanId());
        //比较分配数,计算计划目标产量、目标产量、调整后计划目标产量等等
        MasterPlan plan = masterPlanMap.get(planItemPostVo.getMasterPlanId());
        addOrUpdateMasterPlan.setId(plan.getId());

        //手动更改十小时效率 或者 手动更改预留产量比例 （重新计算原计划目标产量）
        //调整后的目标产量
        int beforePlanTargetNumNew = planItemPostVo.getEfficiency().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(planItemPostVo.getPeopleNumber()))
                .multiply(BigDecimal.valueOf(10))
                .divide(planItemPostVo.getSah(), 3, RoundingMode.HALF_UP)
                .multiply(planItemPostVo.getReserveRatio().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP)).intValue();
        addOrUpdateMasterPlan.setEfficiency(planItemPostVo.getEfficiency());
        addOrUpdateMasterPlan.setReserveRatio(planItemPostVo.getReserveRatio());
        addOrUpdateMasterPlan.setBeforePlanTargetNum(beforePlanTargetNumNew);

        //手动更改调整后计划目标产量
        //调整后计划目标产量 ( 原计划目标产量 * 预留产量比例) （如果未设置则自动计算，已设置取已设置的数据）
        if (!masterPlan.getAfterPlanTargetNum().equals(planItemPostVo.getAfterPlanTargetNum())) {
            //如果设置为0，则重新计算, 设置其他的按照手动设置的来
            if (planItemPostVo.getAfterPlanTargetNum() == 0) {
                int afterPlanTargetNum = BigDecimal.valueOf(addOrUpdateMasterPlan.getBeforePlanTargetNum())
                        .multiply(addOrUpdateMasterPlan.getReserveRatio())
                        .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP)
                        .intValue();
                addOrUpdateMasterPlan.setAfterPlanTargetNum(afterPlanTargetNum);

            } else {
                addOrUpdateMasterPlan.setAfterPlanTargetNum(planItemPostVo.getAfterPlanTargetNum());
            }
        } else {
            int afterPlanTargetNum = BigDecimal.valueOf(addOrUpdateMasterPlan.getBeforePlanTargetNum())
                    .multiply(addOrUpdateMasterPlan.getReserveRatio())
                    .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP)
                    .intValue();
            addOrUpdateMasterPlan.setAfterPlanTargetNum(afterPlanTargetNum);
        }
        if (addOrUpdateMasterPlan.getAfterPlanTargetNum() == 0) {
            throw new ServiceException("调整后目标产量计算为0");
        }


        //计划生产天数 (分配数 / 调整后目标产量)
        BigDecimal productDay = BigDecimal.valueOf(addOrUpdateMasterPlan.getAllocationNum()).divide(BigDecimal.valueOf(addOrUpdateMasterPlan.getAfterPlanTargetNum()), 3, RoundingMode.HALF_UP);
        addOrUpdateMasterPlan.setProductDay(productDay);

        //手动更改上线日期按照手动更改的日期为标准
        if (masterPlan.getPlanLaunchDate().compareTo(planItemPostVo.getPlanLaunchDate()) != 0) {
            addOrUpdateMasterPlan.setPlanLaunchDate(planItemPostVo.getPlanLaunchDate());
        } else {
            addOrUpdateMasterPlan.setPlanLaunchDate(masterPlan.getPlanLaunchDate());
        }

        //更新主计划的分配数量、日期等
        //计划上线日期存在，重新计算计划下线日期
        int plusDaysNew = addOrUpdateMasterPlan.getProductDay().setScale(0, RoundingMode.UP).intValue();
        LocalDate planOfflineDateNew = planItemPostVo.getPlanLaunchDate().plusDays(plusDaysNew);
        addOrUpdateMasterPlan.setPlanOfflineDate(planOfflineDateNew);

        biz.updateById(addOrUpdateMasterPlan);
    }

    /**
     * 更新计划数据，自动更新其他数据
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateMasterPlan(MasterPlanModifyDto modifyDto) {

        //先查询历史比对对应的数量
        MasterPlan masterPlan = biz.queryById(modifyDto.getId());

        //调整 后计划目标产量
        if (modifyDto.getAfterPlanTargetNum() != null){
            //计算调整后效率
            BigDecimal efficiency = getEfficiency(masterPlan.getSah(), masterPlan.getPeopleNumber(), modifyDto.getAfterPlanTargetNum());
            masterPlan.setAdjustEfficiency(efficiency);
        }else if (modifyDto.getReserveRatio() != null && masterPlan.getReserveRatio().compareTo(modifyDto.getReserveRatio()) != 0) {
            checkMasterPlan(modifyDto, masterPlan);
        }  else if (modifyDto.getPlanLaunchDate() != null && modifyDto.getPlanLaunchDate().compareTo(masterPlan.getPlanLaunchDate()) != 0) {
            LocalDate planOfflineDate = getPlanLaunchDate(modifyDto.getPlanLaunchDate(), LocalDate.now(), masterPlan.getRemainingDays());
            //3、更改上线日期
            masterPlan.setPlanLaunchDate(modifyDto.getPlanLaunchDate());
            masterPlan.setPlanOfflineDate(planOfflineDate);
        }

        boolean updateFlg = biz.updateById(masterPlan);
        if (!updateFlg) {
            throw new ServiceException("更新失败");
        }
        //按照产线修改班组排产日期设置
        updateSchedulingLineDate(masterPlan.getHangerLineId());

        return true;
    }

    private static void checkMasterPlan(MasterPlanModifyDto modifyDto, MasterPlan masterPlan) {
        //1、只更新了愉快产量比例(重新计算其他数据)
        //原计划目标产量 (10小时计划效率  * 人数 * 上班时长 / SAH * 预留产量比例（更新后的产线比例）)

        if (masterPlan.getSah() == null || masterPlan.getSah().compareTo(BigDecimal.ZERO) == 0) {
            throw new ServiceException("sah为空或者为0");
        }

        int beforePlanTargetNum = masterPlan.getEfficiency().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(masterPlan.getPeopleNumber()))
                .multiply(BigDecimal.valueOf(10))//上班时长默认标准10小时
                .divide(masterPlan.getSah(), 3, RoundingMode.HALF_UP)
                .multiply(modifyDto.getReserveRatio().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP)).intValue();


        masterPlan.setReserveRatio(modifyDto.getReserveRatio());
        if (beforePlanTargetNum == 0) {
            throw new ServiceException("原计划目标产量计算为0,（十小时计划效率 * 产线班组人数 * 上班时长（10小时）/ SAH * 预留产量比例）");
        }
        masterPlan.setBeforePlanTargetNum(beforePlanTargetNum);

        //调整后计划目标产量 ( 原计划目标产量 * 预留产量比例)
        int afterPlanTargetNum = BigDecimal.valueOf(masterPlan.getBeforePlanTargetNum()).multiply(masterPlan.getReserveRatio()).divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP).intValue();
        masterPlan.setAfterPlanTargetNum(afterPlanTargetNum);
        if (afterPlanTargetNum == 0) {
            throw new ServiceException("(原计划目标产量 * 预留产量比例) = 0");
        }


        //计划生产天数 (分配数 / 调整后目标产量)
        if (masterPlan.getAllocationNum() == null || masterPlan.getAllocationNum() == 0) {
            throw new ServiceException("分配数据未空或者为0");
        }


        BigDecimal productDay = BigDecimal.valueOf(masterPlan.getAllocationNum()).divide(BigDecimal.valueOf(afterPlanTargetNum), 3, RoundingMode.HALF_UP);
        masterPlan.setProductDay(productDay);

        //计划上线日期存在，重新计算计划下线日期
        if (masterPlan.getPlanLaunchDate() != null) {
            int plusDays = productDay.setScale(0, RoundingMode.UP).intValue();
            LocalDate planOfflineDate = masterPlan.getPlanLaunchDate().plusDays(plusDays);
            masterPlan.setPlanLaunchDate(masterPlan.getPlanLaunchDate());
            masterPlan.setPlanOfflineDate(planOfflineDate);
        }
    }

    /**
     * 修改计划状态(锁定、解锁、标记完成)
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean updateMasterPlanStatus(MasterPlanModifyDto modifyDto) {

        //查询修改前数据
        MasterPlan masterPlan = biz.queryById(modifyDto.getId());

        Boolean updateFlg = biz.update(modifyDto);
        if (modifyDto.getLockState() != null && !modifyDto.getLockState().equals(masterPlan.getLockState())) {
            //按照产线修改班组排产日期设置
            updateSchedulingLineDate(modifyDto.getHangerLineId());
        }

        return updateFlg;
    }

    /**
     * 导入计划数据
     * @param file
     */
    @Override
    public void importMasterPlan(MultipartFile file) {
        InputStream fileInputStream;
        try {
            fileInputStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<ModelMasterPlanImportVo> masterPlanImportVoList = null;
        try {
            masterPlanImportVoList = ExcelImportUtil.importExcel(fileInputStream, ModelMasterPlanImportVo.class, params);
        } catch (Exception e) {
            log.error("主计划导入失败:{}",e.getMessage());
            throw new ServiceException("主计划导入失败");
        }
        //导入数据验空
        if (CollUtil.isEmpty(masterPlanImportVoList)){
            throw new ServiceException("主计划导入数据为空");
        }

        //查询班组产线
        Map<String, HangerLineViewDto> lineViewDtoMap;
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            lineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getLineName, Function.identity(), (old, newValue) -> old));
        }else {
            lineViewDtoMap = new HashMap<>();
        }

        //查询款式
        Map<String, Model> modelMap;
        List<String> mdoelCodeList = masterPlanImportVoList.stream().map(ModelMasterPlanImportVo::getModelCode).distinct().toList();
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder()/*.stageDictionaryDetailCode()*/.modelCodeList(mdoelCodeList).build());
        if (CollUtil.isNotEmpty(modelList)){
            modelMap = modelList.stream().collect(Collectors.toMap(Model::getModelCode, Function.identity(), (old, newValue) -> old));
        }else {
            modelMap = new HashMap<>();
        }

        List<MasterPlanAddDto> masterPlanAddDtos = new ArrayList<>();
        //遍历新增主机哈
        traverseAddData(masterPlanImportVoList, lineViewDtoMap, modelMap, masterPlanAddDtos);

        //批量新增
        if (CollUtil.isNotEmpty(masterPlanAddDtos)){
            biz.batchAdd(masterPlanAddDtos);
        }
    }

    private static void traverseAddData(List<ModelMasterPlanImportVo> masterPlanImportVoList, Map<String, HangerLineViewDto> lineViewDtoMap,
                                        Map<String, Model> modelMap, List<MasterPlanAddDto> masterPlanAddDtos) {
        masterPlanImportVoList.forEach(importVo -> {
            if (importVo.getModelCode() == null || importVo.getModelCode().isEmpty()){
                return;
            }
            //新增
            MasterPlanAddDto planAddDto = MasterPlanAddDto.builder().build();
            //新增处理
            HangerLineViewDto lineViewDto = lineViewDtoMap.get(importVo.getLineCode());
            //产线
            if (Objects.nonNull(lineViewDto)){
                planAddDto.setHangerLineId(lineViewDto.getId());
                planAddDto.setHangerLineCode(lineViewDto.getLineCode());
                planAddDto.setHangerLineName(lineViewDto.getLineName());
            }
            planAddDto.setPeopleNumber(importVo.getPeopleNumber());
            planAddDto.setWaitOrderPoolId("");
            //款式
            Model model = modelMap.get(importVo.getModelCode());
            if (Objects.nonNull(model)){
                planAddDto.setModelId(model.getId());
                planAddDto.setModelCode(model.getModelCode());
                planAddDto.setStyleClassifyId(model.getStyleClassifyId());
                planAddDto.setStyleClassifyName(model.getStyleClassifyName());
                planAddDto.setBrandId(model.getBrandId());
                planAddDto.setBrandName(model.getBrandName());
                planAddDto.setQuarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode());
                planAddDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                planAddDto.setStageDictionaryDetailCode(model.getStageDictionaryDetailCode());
                planAddDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
            planAddDto.setSpecialCraftsmanship("");
            //sah
            planAddDto.setSah(importVo.getSingleSah());
            //生产状态
            planAddDto.setPlanStatus(1);
            //订单总数
            planAddDto.setTotalOrderNum(importVo.getTotalOrderNum() == null ? 0 : importVo.getTotalOrderNum());
            //完成总数
            planAddDto.setTotalCompleteOrderNum(importVo.getTotalCompleteOrderNum() == null ? 0 : importVo.getTotalCompleteOrderNum());
            //成总数
            planAddDto.setCompleteOrderNum(importVo.getTotalCompleteOrderNum() == null ? 0 : importVo.getTotalCompleteOrderNum());
            //剩余数量
            planAddDto.setRemainingNum(importVo.getRemainingNum() == null ? 0 : getRemainingNum(planAddDto.getTotalOrderNum(), planAddDto.getCompleteOrderNum()));
            //排产数量
            planAddDto.setStartOrderNum(null);
            planAddDto.setTotalBudgetOrderNum(null);
            //分配数量
            planAddDto.setAllocationNum(importVo.getAllocationNum());
            //预留产量比例100
            planAddDto.setReserveRatio(BigDecimal.valueOf(100));
            //导入设置时间
            importMasterPlanSetDate(importVo, planAddDto);

            if (planAddDto.getPlanOfflineDate() == null && planAddDto.getPlanLaunchDate() != null){
                //计划上线日期
                LocalDate planLaunchDate = planAddDto.getPlanLaunchDate();
                //当前日期
                LocalDate now = LocalDate.now();
                //剩余天数
                Integer remainingDays = planAddDto.getRemainingDays();
                //下线日期计算
                LocalDate planOfflineDate = getPlanLaunchDate(planLaunchDate, now, remainingDays);
                planAddDto.setPlanOfflineDate(planOfflineDate);
            }

            //使用锁定
            planAddDto.setUseState(BooleanEnum.NO.getIntCode());
            planAddDto.setLockState(BooleanEnum.YES.getIntCode());
            //查询是否重复导入，因为主计划不能删除
            masterPlanAddDtos.add(planAddDto);

        });
    }

    /**
     * 导入设置时间
     * @param importVo
     * @param planAddDto
     */
    private static void importMasterPlanSetDate(ModelMasterPlanImportVo importVo, MasterPlanAddDto planAddDto) {
        //计划目标产量
        planAddDto.setBeforePlanTargetNum(importVo.getBeforePlanTargetNum() == null ? 0 : importVo.getBeforePlanTargetNum());
        //调整后计划目标量
        planAddDto.setAfterPlanTargetNum(importVo.getAfterPlanTargetNum() == null ? 0 : importVo.getAfterPlanTargetNum());
        //实际日产量
        planAddDto.setActualTargetNum(importVo.getActualYieldDay() == null ? 0 : importVo.getActualYieldDay());
        //计划效率
        planAddDto.setPlaneEfficiency(importVo.getOldPlanEfficiency() == null ? getEfficiency(planAddDto.getSah(), planAddDto.getPeopleNumber(), planAddDto.getBeforePlanTargetNum())  : importVo.getOldPlanEfficiency().multiply(BigDecimal.valueOf(100)).setScale(0, RoundingMode.HALF_UP));
        //调整后效率
        planAddDto.setAdjustEfficiency(importVo.getAdjustPlanEfficiency() == null ? getEfficiency(planAddDto.getSah(), planAddDto.getPeopleNumber(), planAddDto.getAfterPlanTargetNum()) : importVo.getAdjustPlanEfficiency().multiply(BigDecimal.valueOf(100)).setScale(0, RoundingMode.HALF_UP));
        //实际效率
        planAddDto.setEfficiency(importVo.getActualEfficiency() == null ? getEfficiency(planAddDto.getSah(), planAddDto.getPeopleNumber(), planAddDto.getActualTargetNum()) : importVo.getActualEfficiency().multiply(BigDecimal.valueOf(100)).setScale(0, RoundingMode.HALF_UP));
        //计划生产天数(计划台产)
        planAddDto.setProductDay(importVo.getPlanTaiwanProduction() == null ? getDayNumber(planAddDto.getBeforePlanTargetNum(), planAddDto.getPeopleNumber()) : importVo.getPlanTaiwanProduction().setScale( 2, RoundingMode.HALF_UP));
        //实际生产天数(实际台产)
        planAddDto.setActualDay(importVo.getActualTaiwanProduction() == null ? getDayNumber(planAddDto.getActualTargetNum(), planAddDto.getPeopleNumber()) : importVo.getActualTaiwanProduction().setScale( 2, RoundingMode.HALF_UP));
        //剩余天数
        planAddDto.setRemainingDays(importVo.getRemainingDayNum() == null ? getRemainingDays(planAddDto.getRemainingNum(), planAddDto.getActualTargetNum()) : importVo.getRemainingDayNum());
        //上线下线时间
        planAddDto.setPlanLaunchDate(importVo.getGoOnlineDate());
        //下线日期
        planAddDto.setPlanOfflineDate(importVo.getOfflineDate());
    }

    /**
     * 获取剩余天数
     * @param remainingNum
     * @param actualTargetNum
     * @return
     */
    private static int getRemainingDays(Integer remainingNum, Integer actualTargetNum) {
        if (remainingNum != null && actualTargetNum != null && remainingNum <= 0 && actualTargetNum <= 0){
            return 0;
        }
        return BigDecimal.valueOf(remainingNum).divide(BigDecimal.valueOf(actualTargetNum), 0, RoundingMode.HALF_UP).intValue();
    }

    private static LocalDate getPlanLaunchDate(LocalDate planLaunchDate, LocalDate now, Integer remainingDays) {
        if (planLaunchDate == null || remainingDays == null){
            return planLaunchDate;
        }
        // 计算计划下线日期：计划上线日期 + 剩余生产天数 + 周末缓冲天数
        return planLaunchDate.plusDays(remainingDays).plusDays(getRemainingDays(remainingDays, 7));
    }

    /**
     * 获取台产
     * @param actualTargetNum
     * @param peopleNumber
     * @return
     */
    private static BigDecimal getDayNumber(Integer actualTargetNum, Integer peopleNumber) {
        if (actualTargetNum == null || peopleNumber == null || peopleNumber <= 0){
            return BigDecimal.ZERO;
        }
        return BigDecimal.valueOf(actualTargetNum).divide(BigDecimal.valueOf(peopleNumber), 0, RoundingMode.HALF_UP);
    }


    /**
     * 获取剩余数量
     * @param totalOrderNum
     * @param totalCompleteOrderNum
     * @return
     */
    private static int getRemainingNum(Integer totalOrderNum,Integer totalCompleteOrderNum) {
        if (totalOrderNum == null){
            totalOrderNum = 0;
        }
        if (totalCompleteOrderNum == null){
            totalCompleteOrderNum = 0;
        }
        return totalOrderNum - totalCompleteOrderNum;
    }


    /**
     * 效率计算
     * @param targetNum
     * @return
     */
    private static BigDecimal getEfficiency(BigDecimal sah,Integer peopleNumber,Integer targetNum) {
        if (sah == null || peopleNumber == null || targetNum == null || peopleNumber <= 0){
            return BigDecimal.ZERO;
        }

        return BigDecimal.valueOf(targetNum).multiply(sah).divide(BigDecimal.valueOf(peopleNumber), 2, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(10), 0, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100));
    }





    /**
     * 查询计划项提醒数据
     *
     * @param masterPlanQueryVo
     * @return
     */
    @Override
    public List<JSONObject> queryItemRemind(MasterPlanQueryVo masterPlanQueryVo) {
        if (StrUtil.isBlank(masterPlanQueryVo.getId())){
            throw new ServiceException("主计划主键为空");
        }
        //主计划id
        String masterPlanId = masterPlanQueryVo.getId();
        MasterPlan masterPlan = biz.queryById(masterPlanId);
        //查询计划明细数据
        List<MasterPlanItem> masterPlanItems = masterPlanItemBiz.queryList(MasterPlanItemQueryDto.builder().masterPlanId(masterPlanId).build());
        if (CollUtil.isEmpty(masterPlanItems)){

            JSONObject tmpObj = masterPlanGetRemind(masterPlan);

            return List.of(tmpObj);
        }

        //提醒列表
        List<JSONObject> remindList = new ArrayList<>();
        //判断生产计划是否已执行
        if (masterPlan.getPlanStatus().equals(ProduceMasterPlanStatus.PLANNED.getCode())){
            return getPlannedJsonObjects(masterPlan, masterPlanItems, remindList);
        }else {
            //查询订单
            List<String> orderId = masterPlanItems.stream().map(MasterPlanItem::getOrderId).distinct().toList();
            List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().idList(orderId).build());
            //按照订单批次查询唛架批次
            //国家
            List<String> countryIdList = orders.stream().map(Order::getCountryId).distinct().toList();
            List<DataMergingRuleCountryViewDto> countryViewDtos = dataMergingRulesCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().brandId(masterPlan.getBrandId()).countryIdList(countryIdList).build());
            List<String> mergingRuleBrandIdList;
            if (CollUtil.isNotEmpty(countryViewDtos)){
                mergingRuleBrandIdList = countryViewDtos.stream().map(DataMergingRuleCountryViewDto::getMergingRuleBrandId).distinct().toList();
            }else {
                mergingRuleBrandIdList = new ArrayList<>();
            }

            //订单批次分组
            Map<String, List<Order>> orderAndBatchGroup = orders.stream().collect(Collectors.groupingBy(Order::getOrderBatch));
            orderAndBatchGroup.forEach((orderBatch, ordersList) -> {
                List<MarkerPropBatch> markerPropBatches = markupPropBatchBiz.queryList(MarkerPropBatchQueryDto.builder().mergingRuleBrandIdList(mergingRuleBrandIdList).styleId(masterPlan.getModelId()).batchNo(orderBatch).build());
                if (CollUtil.isEmpty(markerPropBatches)){
                    return;
                }
                //按照唛架批次查询工作指令单顺序号双周排产
                List<String> markerPropBatchIdList = markerPropBatches.stream().map(MarkerPropBatch::getId).distinct().toList();
                List<InstructSettingSort> instructSettingSorts = inspectSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().modelId(masterPlan.getModelId()).mergingRuleBrandIdList(mergingRuleBrandIdList).markerPropBatchIdList(markerPropBatchIdList).build());
                if (CollUtil.isEmpty(instructSettingSorts)){
                    return;
                }
                //查询排产的双周顺序号数据
                List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productInstructFormIdList(instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).distinct().toList()).build());
                if (CollUtil.isEmpty(biweeklyPlanItems)){
                    return;
                }
                Map<LocalDate, Integer> summaryStatisticsMap = biweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getPlantTime,LinkedHashMap::new, Collectors.mapping(BiweeklyPlanItem::getNumber, Collectors.summingInt(Integer::intValue))));
//                Iterator<Map.Entry<LocalDate, Integer>> summaryStatisticsMapIterator = summaryStatisticsMap.entrySet().iterator();


                //遍历订单明细
                masterPlanItems.forEach(item -> {

                    JSONObject tmpObj = new JSONObject();
                    remindList.add(tmpObj);
                    tmpObj.set("totalOrderNum",item.getTotalOrderNum());
                    tmpObj.set("orderDeliveryTime",item.getOrderDeliveryTime());

                    //订单数量
                    AtomicInteger atomicInteger = new AtomicInteger(0);
                    //延期订单数
                    AtomicInteger delayInteger = new AtomicInteger(0);
                    //全部延期
                    AtomicInteger allDelayInteger = new AtomicInteger(0);
                    //判断类型
                    AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                    //延期订单日期
                    LocalDate accordLocalDate = item.getOrderDeliveryTime();

                    //复制一份，下面校验过的日期需要删除，为了给后面的数据在用
                    Map<LocalDate, Integer> copyMap = new LinkedHashMap<>(summaryStatisticsMap);
                    Iterator<Map.Entry<LocalDate, Integer>> summaryStatisticsMapIterator = copyMap.entrySet().iterator();
                    while (summaryStatisticsMapIterator.hasNext()){
                        Map.Entry<LocalDate, Integer> integerEntry = summaryStatisticsMapIterator.next();
                        LocalDate date = integerEntry.getKey();
                        Integer summaryStatistics = integerEntry.getValue();
                        //判断是否在订单日期之前
                        if (!date.isAfter(item.getOrderDeliveryTime())){
                            atomicInteger.set(atomicInteger.get() + summaryStatistics);
                            summaryStatisticsMap.remove(date);
                            if (atomicInteger.get() >= item.getTotalOrderNum()){
                                break;
                            }
                        }else if (atomicInteger.get() == 0) {
                            //全部延期
                            delayInteger.set(item.getTotalOrderNum());
                            summaryStatisticsMap.remove(date);
                            atomicBoolean.set(false);
                            accordLocalDate = date;
                            allDelayInteger.set(allDelayInteger.get() + summaryStatistics);
                            if (allDelayInteger.get() >= item.getTotalOrderNum()){
                                break;
                            }
                        }else {
                            delayInteger.set(delayInteger.get() + summaryStatistics);
                            atomicInteger.set(atomicInteger.get() + summaryStatistics);
                            summaryStatisticsMap.remove(date);
                            atomicBoolean.set(false);
                            accordLocalDate = date;
                            if (atomicInteger.get() >= item.getTotalOrderNum()){
                                break;
                            }
                        }
                    }
                    if (atomicBoolean.get()){
                        tmpObj.set("remind","正常");
                    }else {
                       Period period = Period.between(item.getOrderDeliveryTime(), accordLocalDate);
                       tmpObj.set("remind",delayInteger.get() + "件延期"+ period.getDays() +"天");
                    }
                });
            });
            return remindList;
        }
    }

    @Override
    public void updateLastData(List<String> idList) {

        //查询主计划数据
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().idList(idList).build());
        //过滤组别
        List<String> lineIdList = masterPlans.stream().map(MasterPlan::getHangerLineId).distinct().toList();
        //过滤款式数据
        List<String> modelIdList = masterPlans.stream().map(MasterPlan::getModelId).distinct().toList();

        YieldApproveQueryDto approveQueryDto = YieldApproveQueryDto.builder().processLibCode(DefaultProcess.GROUP_CHECK.getCode()).reportType(1).modelIdList(modelIdList).lineIdList(lineIdList).build();
        List<YieldApproveViewDto> yieldApproveViewDtos = reportYieldApproveClient.queryList(approveQueryDto);
        if (CollUtil.isEmpty(yieldApproveViewDtos)){
            throw new ServiceException("选择的产线,款式未生产数据");
        }
        //款式小组产量
        Map<String, Integer> modelTotalNumMap = yieldApproveViewDtos.stream().collect(Collectors.groupingBy(YieldApproveViewDto::getModelId, Collectors.summingInt(YieldApproveViewDto::getDayNum)));
        //款式小组产量
        Map<String, Integer> modelLineTotalNumMap = yieldApproveViewDtos.stream().collect(Collectors.groupingBy(g -> g.getModelId()+"_"+g.getLineId(), Collectors.summingInt(YieldApproveViewDto::getDayNum)));
        //小组最新产量日期数据
        Map<String, Optional<YieldApproveViewDto>> modelLineLastMap = yieldApproveViewDtos.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "_" + g.getLineId(), Collectors.minBy(Comparator.comparing(YieldApproveViewDto::getPresentDate))));

        masterPlans.forEach(masterPlan -> {

            //完成总数
            masterPlan.setTotalCompleteOrderNum(masterPlan.getTotalCompleteOrderNum() + modelTotalNumMap.getOrDefault(masterPlan.getModelId(), 0));
            //完成数 (原完成数+小组总完成数)
            masterPlan.setCompleteOrderNum(masterPlan.getCompleteOrderNum() + modelLineTotalNumMap.getOrDefault(masterPlan.getModelId() + "_" + masterPlan.getHangerLineId(), 0));
            //剩余数 (分配数 - 完成数)
            masterPlan.setRemainingNum(masterPlan.getAllocationNum() - masterPlan.getCompleteOrderNum());
            //实际日产量
            Optional<YieldApproveViewDto> yieldApproveViewDto = modelLineLastMap.get(masterPlan.getModelId() + "_" + masterPlan.getHangerLineId());
            if (yieldApproveViewDto != null && yieldApproveViewDto.isPresent()) {
                YieldApproveViewDto approveViewDto = yieldApproveViewDto.get();
                masterPlan.setActualTargetNum(approveViewDto.getDayNum());
            }
            //实际效率
            BigDecimal efficiency = getEfficiency(masterPlan.getSah(), masterPlan.getPeopleNumber(), masterPlan.getActualTargetNum());
            masterPlan.setEfficiency(efficiency);

            //剩余天数
            int remainingDays = getRemainingDays(masterPlan.getRemainingNum(), masterPlan.getActualTargetNum());
            masterPlan.setRemainingDays(remainingDays);
            //实际台产
            BigDecimal actualProduction = getDayNumber(masterPlan.getActualTargetNum(), masterPlan.getPeopleNumber());
            masterPlan.setActualDay(actualProduction);
        });
        //修改产量数据
        biz.updateBatchById(masterPlans);
    }

    private static JSONObject masterPlanGetRemind(MasterPlan masterPlan) {

        JSONObject tmpObj = new JSONObject();
        tmpObj.set("totalOrderNum", masterPlan.getTotalOrderNum());
        tmpObj.set("orderDeliveryTime", masterPlan.getLastOrderDeliveryTime());

        if (masterPlan.getPlanLaunchDate() == null || masterPlan.getPlanOfflineDate() == null){
            return tmpObj;
        }


        if (masterPlan.getPlanLaunchDate().isAfter(masterPlan.getPlanOfflineDate())){
            //异常延期
            // 计算两个日期之间的差异
            Period period = Period.between(masterPlan.getPlanLaunchDate(), masterPlan.getPlanOfflineDate());
            tmpObj.set("remind", masterPlan.getTotalOrderNum()+"件延期"+ period.getDays()+"天");
        }else {
            //正常
            tmpObj.set("remind","正常");
        }
        return tmpObj;
    }

    /**
     * 计划已执行提醒数据
     * @param masterPlan
     * @param masterPlanItems
     * @param remindList
     * @return
     */
    private static List<JSONObject> getPlannedJsonObjects(MasterPlan masterPlan, List<MasterPlanItem> masterPlanItems, List<JSONObject> remindList) {
        //计划日期
        LocalDate planLaunchDate = masterPlan.getPlanLaunchDate();
        //订单交期处理
        masterPlanItems.forEach(item -> {
            JSONObject tmpObj = new JSONObject();
            tmpObj.set("totalOrderNum",item.getTotalOrderNum());
            tmpObj.set("orderDeliveryTime",item.getOrderDeliveryTime());
            if (planLaunchDate.compareTo(item.getOrderDeliveryTime()) < 0){
                //正常
                tmpObj.set("remind","正常");
            }else {
                //异常延期
                // 计算两个日期之间的差异
                Period period = Period.between(item.getOrderDeliveryTime(), planLaunchDate);
                tmpObj.set("remind",item.getOrderNum()+"件延期"+ period.getDays()+"天");
            }
            remindList.add(tmpObj);
        });

        //返回处理
        return remindList;
    }

    private JSONObject getCellConfig(Integer rowSpan) {
        JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("rowSpan", rowSpan);
        return tmpObj;
    }

    /**
     * 按照产线修改班组排产日期设置
     *
     * @param hangerLineId
     */
    private void updateSchedulingLineDate(String hangerLineId) {
        //更新班组排产日期最晚已排查开始日期
        //查询当前产线未完成的数据(然后筛选最晚的日期数据)
        List<MasterPlan> masterPlans = biz.queryList(MasterPlanQueryDto.builder().hangerLineId(hangerLineId)
                .nePlanStatus(ProduceMasterPlanStatus.COMPLETE.getCode()).build());
        if (CollUtil.isNotEmpty(masterPlans)) {
            //过滤已锁定或者 已执行的计划数据 (最晚下线日期)
            List<MasterPlan> masterPlanList = masterPlans.stream()
                    .filter(f -> f.getPlanStatus().equals(ProduceMasterPlanStatus.EXECUTE.getCode()) ||
                            f.getLockState().equals(BooleanEnum.YES.getCode().intValue()))
                    .sorted(Comparator.comparing(MasterPlan::getPlanOfflineDate).reversed()).toList();

            TeamPositioning schedulingLineDate = teamPositioningBiz.queryByModel(TeamPositioningQueryDto.builder().lineId(hangerLineId).build());

            if (ObjectUtil.isNotEmpty( schedulingLineDate)){
                if (CollUtil.isNotEmpty(masterPlanList)) {
                    LocalDate planOfflineDate = masterPlanList.iterator().next().getPlanOfflineDate();
                    schedulingLineDate.setStartTime(planOfflineDate);
                } else {
                    schedulingLineDate.setStartTime(schedulingLineDate.getCustomizeTime());
                }
                teamPositioningBiz.updateById(schedulingLineDate);
            }

        }

    }
}
