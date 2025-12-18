package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.FlawType;
import com.cnatii.mom.common.enums.hanger.OverhaulType;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.hanger.client.*;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.product.client.OrderDetailsClient;
import com.cnatii.mom.common.product.client.ProductBiweeklyPlanItemClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.report.service.HomePageService;
import com.cnatii.mom.report.vo.output.QuarterDataGetVo;
import com.cnatii.mom.report.vo.query.HomePageQueryVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 主页服务实现类
 *
 * @author WangY
 * @date 2024/09/09
 */
@Service
public class HomePageServiceImpl implements HomePageService {

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private OrderDetailsClient orderDetailsClient;

    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;

    @Resource
    private OverhaulClient overhaulClient;

    @Resource
    private OverhaulFlawClient overhaulFlawClient;

    @Resource
    private HangerLineClient hangerLineClient;

    @Resource
    private KanbanMaintainDetailClient kanbanMaintainDetailClient;

    /**
     * 月度数据
     *
     * @return {@link JSONObject }
     */
    @Override
    public JSONObject monthData() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "HomePage:monthData";
        if (RedisUtils.isExistsObject(redisKey)) {
            return RedisUtils.getCacheObject(redisKey);
        }
        LocalDate startDate = YearMonth.from(LocalDate.now()).atDay(1);
        LocalDate endDate = LocalDate.now();
        List<String> lineIdList = ClassRoom.getAllLineId();
        JSONObject returnObj = new JSONObject();


        // 查询班组数据大屏维护目标数数据
        List<KanbanMaintainDetailViewDto> maintainDetailList = kanbanMaintainDetailClient.queryDayTargetNum(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(startDate).endMaintainDate(endDate).build());
        //产出和投入
        YieldDayViewDto yield = yieldDayClient.queryMonthPushAndProduct(YieldDayQueryDto.builder().lineIdList(lineIdList).startDayDate(startDate).endDayDate(endDate).build());

        int planNum = 0;
        long yieldNum = 0;
        long pushNum = 0;
        if (CollUtil.isNotEmpty(maintainDetailList)){
            planNum = maintainDetailList.stream().map(KanbanMaintainDetailViewDto::getDailyTargetQuantity).reduce(Integer::sum).orElse(0);
        }
        if (yield != null) {
            yieldNum = yield.getMonthProduct();
            pushNum = yield.getMonthPush();
        }
        //当月目标产量
        returnObj.put("planNum", planNum);
        //当月投入数
        returnObj.put("pushNum", pushNum);
        //当月产出数
        returnObj.put("yieldNum", yieldNum);
        //当月目标达成率
        returnObj.put("rate", getRate(yieldNum, planNum, 4));
        RedisUtils.setCacheObject(redisKey, returnObj, Duration.ofHours(1));
        return returnObj;
    }

    /**
     * 季度数据
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link QuarterDataGetVo }>
     */
    @Override
    public List<QuarterDataGetVo> quarterData(HomePageQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getQuarterCode())) {
            throw new CheckedException("季度数据不能为空");
        }
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "HomePage:quarterData-" + queryVo.getQuarterCode();
        if (RedisUtils.isExistsObject(redisKey)) {
            return RedisUtils.getCacheObject(redisKey);
        }
        List<ModelViewDto> modelList = modelClient.queryAllModelList(ModelQueryDto.builder().eqQuarterDictionaryDetailCode(queryVo.getQuarterCode()).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        List<String> modelIdList = modelList.stream().map(ModelViewDto::getId).toList();
        // 查订单
        List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("style_id","sum(number) as number")).groupByColumns(List.of("style_id")).styleIdList(modelIdList).build());
        // 查生产
        List<YieldDayViewDto> yieldDays = yieldDayClient.queryList(YieldDayQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("model_id", "model_code", "line_id", "process_lib_code", "sum(day_num) as day_num", "day_date"))
                .groupByColumns(List.of("model_id", "model_code", "line_id", "day_date", "process_lib_code")).isDateSearch(false).modelIdList(modelIdList).build());

        List<QuarterDataGetVo> returnList = new ArrayList<>();
        modelList.stream().collect(Collectors.groupingBy(ModelViewDto::getBrandId)).forEach((brandId, tmpList)->{
            QuarterDataGetVo tmpGetVo = new QuarterDataGetVo();
            List<String> tmpModelIdList = tmpList.stream().map(ModelViewDto::getId).toList();
            tmpGetVo.setBrandName(tmpList.get(0).getBrandName());
            // 订单数
            long orderNum = 0;
            // 接单款数
            if (CollUtil.isNotEmpty(orderDetailsViewDtoList)) {
                List<OrderDetailsViewDto> thisModelToOrderList = orderDetailsViewDtoList.stream().filter(item -> tmpModelIdList.contains(item.getStyleId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisModelToOrderList)) {
                    orderNum = thisModelToOrderList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum();
                }
            }
            tmpGetVo.setOrderNumber(orderNum);
            // 组检数
            int j01Num = 0;
            // 总检数
            int j02Num = 0;
            if (CollUtil.isNotEmpty(yieldDays)) {
                List<YieldDayViewDto> thisModelToYieldList = yieldDays.stream().filter(item -> tmpModelIdList.contains(item.getModelId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisModelToYieldList)) {
                    j01Num = thisModelToYieldList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
                    j02Num = thisModelToYieldList.stream().filter(item -> "J02".equals(item.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
                }
            }
            tmpGetVo.setGroupCheckNum(j01Num);
            tmpGetVo.setGroupCheckRate(getRate(j01Num, orderNum, 4));
            tmpGetVo.setFinishCheckNum(j02Num);
            tmpGetVo.setFinishCheckRate(getRate(j02Num, orderNum, 4));
            returnList.add(tmpGetVo);
        });
        //汇总数据
        if (CollUtil.isNotEmpty(returnList)) {
            QuarterDataGetVo sum = new QuarterDataGetVo();
            sum.setBrandName("合计:");
            sum.setOrderNumber(returnList.stream().mapToLong(QuarterDataGetVo::getOrderNumber).sum());
            sum.setGroupCheckNum(returnList.stream().mapToInt(QuarterDataGetVo::getGroupCheckNum).sum());
            BigDecimal groupCheckRateSum = returnList.stream().map(QuarterDataGetVo::getGroupCheckRate).reduce(BigDecimal.ZERO, BigDecimal::add);
            sum.setGroupCheckRate(groupCheckRateSum.divide(new BigDecimal(returnList.size()), 2, RoundingMode.HALF_UP));
            sum.setFinishCheckNum(returnList.stream().mapToInt(QuarterDataGetVo::getFinishCheckNum).sum());
            BigDecimal finishCheckNumRateSum = returnList.stream().map(QuarterDataGetVo::getFinishCheckRate).reduce(BigDecimal.ZERO, BigDecimal::add);
            sum.setFinishCheckRate(finishCheckNumRateSum.divide(new BigDecimal(returnList.size()), 2, RoundingMode.HALF_UP));
            returnList.add(sum);
        }
        RedisUtils.setCacheObject(redisKey, returnList, Duration.ofHours(1));
        return returnList;
    }

    /**
     * 班组日产量数据
     *
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray groupDayData() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "HomePage:groupDayData";
        if (RedisUtils.isExistsObject(redisKey)) {
            return RedisUtils.getCacheObject(redisKey);
        }
        //取所有产线id
        //计算前一天的班组日产量
//        LocalDate yesterday = LocalDate.now().minusDays(1);
        LocalDate yesterday = LocalDate.now();
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        //取所有产线
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        if (CollUtil.isEmpty(lineList)) {
            return null;
        }
        //取计划产量
        List<BiweeklyPlanItemViewDto> planItemList = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().plantTime(yesterday).hangerLineIdList(lineIdList).build());
        Map<String, List<BiweeklyPlanItemViewDto>> planMap = null;
        if (CollUtil.isNotEmpty(planItemList)) {
            planMap = planItemList.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getHangerLineId));
        }
        // 当日的产量信息
        List<YieldDayViewDto> allYieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().rankLineIdList(lineIdList).startDayDate(yesterday)
                .endDayDate(yesterday).build());
        Map<String, List<YieldDayViewDto>> yieldDayMap = null;
        if (CollUtil.isNotEmpty(allYieldDayList)) {
            yieldDayMap = allYieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getRankLineId));
        }
        JSONArray returnArray = new JSONArray();
        Map<String, List<BiweeklyPlanItemViewDto>> finalPlanMap = planMap;

        lineList.sort(Comparator.comparing(HangerLineViewDto::getSortNum));
        for (HangerLineViewDto hangerLineViewDto : lineList) {
            JSONObject tmpObj = new JSONObject();
            //当前组名
            String lineName = hangerLineViewDto.getLineName();
            //当组的实际产量
            tmpObj.put("lineName", lineName);
            int planNum = 0;
            int dayNum = 0;
            if (CollUtil.isNotEmpty(finalPlanMap) && finalPlanMap.containsKey(hangerLineViewDto.getId())) {
                List<BiweeklyPlanItemViewDto> details = finalPlanMap.get(hangerLineViewDto.getId());
                planNum = details.stream().filter(i -> i.getNumber() != null).mapToInt(BiweeklyPlanItemViewDto::getNumber).sum();
            }
            tmpObj.put("planNum", planNum);
            if (CollUtil.isNotEmpty(yieldDayMap) && yieldDayMap.containsKey(hangerLineViewDto.getId())) {
                List<YieldDayViewDto> tmpList = yieldDayMap.get(hangerLineViewDto.getId());
                dayNum = tmpList.stream().filter(i-> DefaultProcess.GROUP_CHECK.getCode().equals(i.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
            }
            tmpObj.put("dayNum", dayNum);

            returnArray.add(tmpObj);
        }
        RedisUtils.setCacheObject(redisKey, returnArray, Duration.ofHours(1));
        return returnArray;
    }

    /**
     * 产量汇总(七天)
     *
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray yieldSummaryBySevenDay() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "HomePage:yieldSummaryBySevenDay";
        if (RedisUtils.isExistsObject(redisKey)) {
            return RedisUtils.getCacheObject(redisKey);
        }
        LocalDate startDate = LocalDate.now().minusDays(6);
        LocalDate endDate = LocalDate.now();
        JSONArray returnArray = new JSONArray();

        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().startDayDate(startDate).endDayDate(endDate).eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        Map<LocalDate, List<YieldDayViewDto>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
        while (startDate.isBefore(endDate) || startDate.isEqual(endDate)) {
            JSONObject tmpObj = new JSONObject();
            tmpObj.put("day", startDate.format(DateTimeFormatter.ofPattern("MM/dd")));
            if (CollUtil.isNotEmpty(yieldMap) && yieldMap.containsKey(startDate)) {
                tmpObj.put("yieldNum", yieldMap.get(startDate).stream().mapToInt(YieldDayViewDto::getDayNum).sum());
            }else {
                tmpObj.put("yieldNum", 0);
            }
            returnArray.add(tmpObj);
            startDate = startDate.plusDays(1);
        }
        RedisUtils.setCacheObject(redisKey, returnArray, Duration.ofHours(1));
        return returnArray;
    }


    /**
     * 产量汇总(月度汇总)
     *
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray yieldSummaryByMonth() {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "HomePage:yieldSummaryByMonth";
        if (RedisUtils.isExistsObject(redisKey)) {
            return RedisUtils.getCacheObject(redisKey);
        }
        LocalDate startDate = Year.from(LocalDate.now()).atMonth(1).atDay(1);
        LocalDate endDate = LocalDate.now();
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        JSONArray returnArray = new JSONArray();

        List<YieldDayViewDto> yieldDayByDayList = yieldDayClient.queryDayNumByDay(YieldDayQueryDto.builder().lineIdList(lineIdList).startDayDate(startDate).endDayDate(endDate).build());
        if (CollUtil.isEmpty(yieldDayByDayList)) {
            return null;
        }
        Map<Month, List<YieldDayViewDto>> yieldDayMap = yieldDayByDayList.stream().collect(Collectors.groupingBy(i -> i.getDayDate().getMonth()));
        List<Month> monthList = yieldDayByDayList.stream().map(i -> i.getDayDate().getMonth()).distinct().sorted().toList();

        for (Month month : monthList) {
           JSONObject tmpObj = new JSONObject();
           tmpObj.put("month", month.getValue() + "月");
            if (CollUtil.isNotEmpty(yieldDayMap) && yieldDayMap.containsKey(month)) {
                tmpObj.put("yieldNum", yieldDayMap.get(month).stream().mapToInt(YieldDayViewDto::getDayNum).sum());
            }else {
                tmpObj.put("yieldNum", 0);
            }
           returnArray.add(tmpObj);
        }
        RedisUtils.setCacheObject(redisKey, returnArray, Duration.ofHours(1));
        return returnArray;
    }

    /**
     * 质量数据
     *
     * @param queryVo 查询vo
     * @return {@link JSONObject }
     */
    @Override
    public JSONObject qualityData(HomePageQueryVo queryVo) {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "HomePage:qualityData"+queryVo.getClassRoomCode();
        if (RedisUtils.isExistsObject(redisKey)) {
            return RedisUtils.getCacheObject(redisKey);
        }
        LocalDate date = LocalDate.now();
        List<String> lineIdList = ClassRoom.getAllLineId();
        if (queryVo.getClassRoomCode() != null) {
            lineIdList = ClassRoom.getLineIdListByCode(queryVo.getClassRoomCode());
        }
        if (CollUtil.isEmpty(lineIdList)) {
            throw new CheckedException("课室代码存在问题，请查验");
        }
        JSONObject returnObj = new JSONObject();
        int goodQuantity = 0;
        int finalCheckQuantity = 0;
        int flawNum = 0;
        //产量
        List<YieldDayViewDto> dayNumList = yieldDayClient.queryList(YieldDayQueryDto.builder().dayDate(date).build());
        //瑕疵的检修件数
        List<OverhaulViewDto> overhaulList = overhaulClient.queryList(OverhaulQueryDto.builder().lineIdList(lineIdList)
                .startCreateTime(date.atTime(0, 0, 0)).endCreateTime(date.atTime(23, 59, 59)).overhaulType(OverhaulType.GROP.getCode()).build());
        List<OverhaulFlawViewDto> flowList = overhaulFlawClient.queryList(OverhaulFlawQueryDto.builder().lineIdList(lineIdList).startCreateTime(date.atTime(0, 0, 0))
                .endCreateTime(date.atTime(23, 59, 59)).build());
        if (CollUtil.isNotEmpty(dayNumList)) {
            List<String> finalLineIdList = lineIdList;
            goodQuantity = dayNumList.stream().filter(i-> finalLineIdList.contains(i.getRankLineId())&&DefaultProcess.GROUP_CHECK.getCode().equals(i.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
            finalCheckQuantity = dayNumList.stream().filter(i -> DefaultProcess.FINAL_CHECK.getCode().equals(i.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
        }
        if (CollUtil.isNotEmpty(overhaulList)) {
            flawNum = overhaulList.stream().collect(Collectors.groupingBy(OverhaulViewDto::getSingleFlowId)).keySet().size();
        }
        int finishNum = flawNum + goodQuantity;
        //当日完成数
        returnObj.put("finishNum",finishNum);
        //当日总检数量
        returnObj.put("finalCheckQuantity", finalCheckQuantity);
        //当日良品总数
        returnObj.put("goodQuantity", goodQuantity);
        //当日合格率
        returnObj.put("yieldRate", finishNum == 0? 0 : NumberUtil.mul(NumberUtil.div(goodQuantity, finishNum, 2), 100));
        JSONArray checkImage = new JSONArray();
        for (FlawType value : FlawType.values()) {
            JSONObject tmpObj = new JSONObject();
            tmpObj.put("name", value.getName());
            if (CollUtil.isNotEmpty(flowList)) {
                List<OverhaulFlawViewDto> tmpFlawList = flowList.stream().filter(i -> value.getId().equals(i.getFlawId())).toList();
                tmpObj.put("num", tmpFlawList.size());
            }else {
                tmpObj.put("num", 0);
            }
            checkImage.add(tmpObj);
        }
        List<String> flawIdList = FlawType.getFlawIdList();
        //其他瑕疵
        JSONObject otherObj = new JSONObject();
        otherObj.put("name", "其他瑕疵");
        otherObj.put("num", flowList.stream().filter(i -> !flawIdList.contains(i.getFlawId())).count());
        checkImage.add(otherObj);
        returnObj.put("image", checkImage);
        RedisUtils.setCacheObject(redisKey, returnObj, Duration.ofHours(1));
        return returnObj;
    }

    @Override
    public Boolean fixDeleteRedisKeys(String key) {
        RedisUtils.deleteKeys(key);
        return Boolean.TRUE;
    }


    private BigDecimal getRate(Number v1, Number v2, Integer scale) {
        if (v2.intValue() == 0) {
            return BigDecimal.valueOf(100);
        }
        BigDecimal div = NumberUtil.div(v1, v2, scale);
        return NumberUtil.mul(div, 100).setScale(0, RoundingMode.HALF_UP);
    }
}
