package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.FabricType;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainDetailClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.service.YieldSummaryAnalysisService;
import com.cnatii.mom.report.vo.output.YieldDepartmentAnalysisGetVo;
import com.cnatii.mom.report.vo.output.YieldProduceSummaryReportGetVo;
import com.cnatii.mom.report.vo.output.YieldSummaryAnalysisGetVo;
import com.cnatii.mom.report.vo.output.YieldSummaryMonthRankingGetVo;
import com.cnatii.mom.report.vo.query.YieldSummaryAnalysisQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 产量汇总分析
 */
@Service
public class YieldSummaryAnalysisServiceImpl implements YieldSummaryAnalysisService {
    @Resource
    YieldDayClient yieldDayClient;
    @Resource
    HangerLineClient hangerLineClient;
    @Resource
    ProductCalendarSettingDeptClient calendarSettingDeptClient;
    @Resource
    KanbanMaintainClient maintainClient;
    @Resource
    KanbanMaintainDetailClient maintainDetailClient;
    @Resource
    private ModelAnalysisClient modelAnalysisClient;
    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private OrderDetailsClient orderDetailsClient;
    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;
    @Resource
    private ReceiveLogBiz receiveLogBiz;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    /**
     * 日总结-科室汇总
     */
    @Override
    public List<YieldSummaryAnalysisGetVo> daySummaryDepartment(YieldSummaryAnalysisQueryVo queryVo) {
        //按照日期查询
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = getYieldSummaryAnalysisGetVos(queryVo);
        if (lineSummaryAnalysisGetVos == null) {
            return null;
        }
        Map<String, List<YieldSummaryAnalysisGetVo>> departmentCodeGroup = lineSummaryAnalysisGetVos.stream()
                .sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getDepartmentCodeName))
                .collect(Collectors.groupingBy(YieldSummaryAnalysisGetVo::getDepartmentCodeName, Collectors.toList()));

        //日总计科室返回数据处理科室汇总返回
        List<YieldSummaryAnalysisGetVo> summaryAnalysisGetVos = new ArrayList<>();
        //遍历汇总科室数据
        departmentCodeGroup.forEach((departmentCodeName, yieldSummaryAnalysisGetVoList) -> {
            //投入工时（上班时间*计效率人数）
            int totalInputWorkHours = yieldSummaryAnalysisGetVoList.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            //产出工时 （产量*SAH）
            BigDecimal totalOutputWorkHours = yieldSummaryAnalysisGetVoList.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            //生产效率 （产出工时/投入工时）
            String productivity = totalInputWorkHours > 0 ? NumberUtil.div(totalOutputWorkHours.multiply(BigDecimal.valueOf(100)), new BigDecimal(totalInputWorkHours), 2).toString() : "0";

            YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
            summaryAnalysisGetVos.add(summaryAnalysisGetVo);
            summaryAnalysisGetVo.setInputWorkHours(String.valueOf(totalInputWorkHours));
            summaryAnalysisGetVo.setOutputWorkHours(totalOutputWorkHours.toString());
            summaryAnalysisGetVo.setProductivity(productivity);
            summaryAnalysisGetVo.setDepartmentCodeName(departmentCodeName);
            summaryAnalysisGetVo.setDepartmentCode(yieldSummaryAnalysisGetVoList.get(0).getDepartmentCode());
        });

        //合计返回
        YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
        summaryAnalysisGetVo.setDepartmentCodeName("合计");
        if (!summaryAnalysisGetVos.isEmpty()) {
            //投入工时
            summaryAnalysisGetVo.setInputWorkHours(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getInputWorkHours())).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
            //产出工时
            summaryAnalysisGetVo.setOutputWorkHours(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getOutputWorkHours())).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
            //效率
            summaryAnalysisGetVo.setProductivity(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getProductivity())).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(summaryAnalysisGetVos.size()), 3, RoundingMode.HALF_UP).toString());
        }
        summaryAnalysisGetVos.add(summaryAnalysisGetVo);

        return summaryAnalysisGetVos;

    }

    private List<YieldSummaryAnalysisGetVo> getYieldSummaryAnalysisGetVos(YieldSummaryAnalysisQueryVo queryVo) {
        if (queryVo.getDayDate() == null) {
            //时间默认
            queryVo.setDayDate(LocalDate.now());
        }
        queryVo.setDayDateList(List.of(queryVo.getDayDate(), queryVo.getDayDate()));

        //产线汇总返回
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();
        //汇总查询校验
        if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
            return null;
        }
        return lineSummaryAnalysisGetVos;
    }


    /**
     * 日总结-产线汇总
     */
    @Override
    public List<YieldSummaryAnalysisGetVo> daySummaryLine(YieldSummaryAnalysisQueryVo queryVo) {
        //按照日期查询
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = getYieldSummaryAnalysisGetVos(queryVo);
        if (lineSummaryAnalysisGetVos == null) {
            return null;
        }
        //返回数据处理
        lineSummaryAnalysisGetVos.forEach(analysisGetVo -> {
            //投入工时
            analysisGetVo.setInputWorkHours(String.valueOf(analysisGetVo.getTotalInputWorkHours().get()));
            //产出工时
            analysisGetVo.setOutputWorkHours(String.valueOf(analysisGetVo.getTotalOutputWorkHours()));
            //生产效率
            analysisGetVo.setProductivity("0");
            if (analysisGetVo.getTotalInputWorkHours().get() > 0) {
                analysisGetVo.setProductivity(NumberUtil.div(analysisGetVo.getTotalOutputWorkHours().get().multiply(BigDecimal.valueOf(100)), analysisGetVo.getTotalInputWorkHours().get(), 2).toString());
            }
        });

        return lineSummaryAnalysisGetVos;
    }

    /**
     * 周总结-科室汇总
     */
    @Override
    public List<YieldSummaryAnalysisGetVo> weekSummaryDepartment(YieldSummaryAnalysisQueryVo queryVo) {
        //按照日期查询(校验)
        initQueryVo(queryVo);
        //缓存key
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:weekSummaryDepartment" + ":" + queryVo.getDayDateList().get(0) + queryVo.getDayDateList().get(1);
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }

        //产线汇总返回
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();
        //汇总查询校验
        if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
            return null;
        }

        //按科室维度汇总（名称）
        Map<String, List<YieldSummaryAnalysisGetVo>> departmentCodeGroup = lineSummaryAnalysisGetVos.stream()
                .sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getDepartmentCodeName))
                .collect(Collectors.groupingBy(YieldSummaryAnalysisGetVo::getDepartmentCodeName, Collectors.toList()));

        //日总计科室返回数据处理科室汇总返回
        List<YieldSummaryAnalysisGetVo> summaryAnalysisGetVos = new ArrayList<>();
        //遍历汇总科室数据
        departmentCodeGroup.forEach((departmentCodeName, yieldSummaryAnalysisGetVoList) -> {
            //投入工时（上班时间*计效率人数）
            int totalInputWorkHours = yieldSummaryAnalysisGetVoList.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            //产出工时 （产量*SAH）
            BigDecimal totalOutputWorkHours = yieldSummaryAnalysisGetVoList.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            //转款次数
            long changeModelNum = yieldSummaryAnalysisGetVoList.stream().map(YieldSummaryAnalysisGetVo::getModelIdSet).flatMap(Collection::stream).distinct().count();
            //差异（产出工时-投入工时）
            BigDecimal inputAndOututDiff = totalOutputWorkHours.subtract(new BigDecimal(totalInputWorkHours));
            //返回数据处理
            YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
            summaryAnalysisGetVos.add(summaryAnalysisGetVo);
            summaryAnalysisGetVo.setInputWorkHours(String.valueOf(totalInputWorkHours));
            summaryAnalysisGetVo.setOutputWorkHours(totalOutputWorkHours.toString());
            summaryAnalysisGetVo.setChangeModelNum((int) changeModelNum);
            summaryAnalysisGetVo.setDepartmentCodeName(departmentCodeName);
            summaryAnalysisGetVo.setDepartmentCode(yieldSummaryAnalysisGetVoList.get(0).getDepartmentCode());
            summaryAnalysisGetVo.setInputAndOututDiff(inputAndOututDiff.toString());
        });
        //合计新增
        YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
        summaryAnalysisGetVo.setDepartmentCodeName("合计");
        //投入工时
        summaryAnalysisGetVo.setInputWorkHours(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getInputWorkHours())).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
        //产出工时
        summaryAnalysisGetVo.setOutputWorkHours(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getOutputWorkHours())).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
        //工时差异
        if (!summaryAnalysisGetVos.isEmpty()) {
            summaryAnalysisGetVo.setInputAndOututDiff(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getInputAndOututDiff())).reduce(BigDecimal.ZERO, BigDecimal::add).toString());
        }
        //转款次数
        summaryAnalysisGetVo.setChangeModelNum(summaryAnalysisGetVos.stream().mapToInt(YieldSummaryAnalysisGetVo::getChangeModelNum).sum());
        summaryAnalysisGetVos.add(summaryAnalysisGetVo);
        //缓存设置
        RedisUtils.setCacheList(redisKey, summaryAnalysisGetVos);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);
        return summaryAnalysisGetVos;
    }

    private void initQueryVo(YieldSummaryAnalysisQueryVo queryVo) {
        if (queryVo.getWeek() == null || queryVo.getYear() == null) {

            LocalDate startDate = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            LocalDate endDate = LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
            queryVo.setDayDateList(List.of(startDate, endDate));
        } else {
            //默认初始时间(当年的一月一号)  根据第几周查询对应的时间区间
            LocalDate startYartDate = LocalDate.of(queryVo.getYear(), 1, 1);
            //开始结束时间
            LocalDate startDate = startYartDate.plusDays((queryVo.getWeek() - 1) * 7L);
            LocalDate endDate = startYartDate.plusDays(queryVo.getWeek() * 7L - 1);
            queryVo.setDayDateList(List.of(startDate, endDate));
        }
    }

    /**
     * 周总结-产线汇总
     */
    @Override
    public List<YieldSummaryAnalysisGetVo> weekSummaryLine(YieldSummaryAnalysisQueryVo queryVo) {
        //按照日期查询(校验)
        initQueryVo(queryVo);
        //缓存key
        String lineIdJoin = "";
        if (CollUtil.isNotEmpty(queryVo.getLineIdList())) {
            lineIdJoin = String.join("", queryVo.getLineIdList());
        }
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:weekSummaryLine" + ":" + queryVo.getDayDateList().get(0) + "-" + queryVo.getDayDateList().get(1) + "-" + queryVo.getDepartmentCode() + "-" + lineIdJoin;
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }
        //产线汇总返回
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();
        //汇总查询校验
        if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
            return null;
        }
        //返回数据处理，按照日期汇总
        List<YieldSummaryAnalysisGetVo> resultSummaryAnalysisGetVos = new ArrayList<>();
        Map<LocalDate, List<YieldSummaryAnalysisGetVo>> countDateGroup = lineSummaryAnalysisGetVos.stream()
                .collect(Collectors.groupingBy(YieldSummaryAnalysisGetVo::getCountDate, LinkedHashMap::new, Collectors.toList()));
        //时间分组汇总
        countDateGroup.forEach((date, list) -> {

            //生产效率  （产量*SAH）总和/（出勤人数*出勤时间）/ 产线
            BigDecimal totalOutputWorkHour = list.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            int totalInputWorkHours = list.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            BigDecimal productivity = totalInputWorkHours > 0 ? totalOutputWorkHour.multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(totalInputWorkHours), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //人数
            int totalRealityPeopleNumber = list.stream().mapToInt(m -> m.getTotalRealityPeopleNumber().get()).sum();
            BigDecimal totalDayNumSum = list.stream().map(m -> BigDecimal.valueOf(m.getTotalDayNumSum().get())).reduce(BigDecimal.ZERO, BigDecimal::add);
            //人均台产   产能/计效率人数 /  产线
            BigDecimal averageYield = totalRealityPeopleNumber > 0 ? totalDayNumSum.divide(BigDecimal.valueOf(totalRealityPeopleNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //人均日资  （吊挂工段单价*产量）总和/出勤人数
            BigDecimal totalWages = list.stream().map(m -> m.getTotalWages().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal averagewages = totalRealityPeopleNumber > 0 ? totalWages.divide(BigDecimal.valueOf(totalRealityPeopleNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
            resultSummaryAnalysisGetVos.add(summaryAnalysisGetVo);
            summaryAnalysisGetVo.setCountDate(date);
            summaryAnalysisGetVo.setProductivity(productivity.toString());
            summaryAnalysisGetVo.setAverageYield(averageYield.toString());
            summaryAnalysisGetVo.setAveragewages(averagewages.toString());
        });
        RedisUtils.setCacheList(redisKey, resultSummaryAnalysisGetVos);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);
        return resultSummaryAnalysisGetVos;

    }

    /**
     * 月总结-科室汇总
     */
    @Override
    public List<YieldSummaryAnalysisGetVo> monthSummaryDepartment(YieldSummaryAnalysisQueryVo queryVo) {

        //按照日期查询(校验)
        if (queryVo.getMonth() == null || queryVo.getYear() == null) {
            LocalDate startDate = LocalDate.now().withDayOfMonth(1);
            LocalDate endDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
            queryVo.setDayDateList(List.of(startDate, endDate));

            throw new ServiceException("月、年时间必填");
        } else {
            //时间转换
            //开始结束时间（当月第一天\最后一天）
            LocalDate startDate = LocalDate.of(queryVo.getYear(), queryVo.getMonth(), 1);
            LocalDate endDate = YearMonth.of(queryVo.getYear(), queryVo.getMonth()).atEndOfMonth();
            queryVo.setDayDateList(List.of(startDate, endDate));
        }

        //缓存
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:monthSummaryDepartment" + ":" + queryVo.getDayDateList().get(0) + "-" + queryVo.getDayDateList().get(1);
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }

        //产线汇总返回
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();

        //汇总查询校验
        if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
            return null;
        }
        Map<String, List<YieldSummaryAnalysisGetVo>> departmentCodeGroup = lineSummaryAnalysisGetVos.stream()
                .sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getDepartmentCodeName))
                .collect(Collectors.groupingBy(YieldSummaryAnalysisGetVo::getDepartmentCodeName, Collectors.toList()));


        //日总计科室返回数据处理科室汇总返回
        List<YieldSummaryAnalysisGetVo> summaryAnalysisGetVos = new ArrayList<>();
        //遍历汇总科室数据
        departmentCodeGroup.forEach((departmentCodeName, yieldSummaryAnalysisGetVoList) -> {
            //天数（每个产线汇总，上班时间去重）
            long count = yieldSummaryAnalysisGetVoList.stream().map(YieldSummaryAnalysisGetVo::getCountDate).distinct().count();


            //生产效率  （产量*SAH）总和/（出勤人数*出勤时间）/ 产线
            BigDecimal totalOutputWorkHour = yieldSummaryAnalysisGetVoList.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            int totalInputWorkHours = yieldSummaryAnalysisGetVoList.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            BigDecimal productivity = totalInputWorkHours > 0 ? totalOutputWorkHour.multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(totalInputWorkHours), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //人数
            int totalRealityPeopleNumber = yieldSummaryAnalysisGetVoList.stream().mapToInt(m -> m.getTotalRealityPeopleNumber().get()).sum();
            //人均日资  （吊挂工段单价*产量）总和/（计效率人数*出勤天数）
            BigDecimal totalWages = yieldSummaryAnalysisGetVoList.stream().map(m -> m.getTotalWages().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal averagewages = totalRealityPeopleNumber > 0 ? totalWages.divide(BigDecimal.valueOf(totalRealityPeopleNumber), 2, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //转款次数
            long changeModelNum = yieldSummaryAnalysisGetVoList.stream().map(YieldSummaryAnalysisGetVo::getModelIdSet).flatMap(Collection::stream).distinct().count();
            //返回数据处理
            YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
            summaryAnalysisGetVos.add(summaryAnalysisGetVo);
            summaryAnalysisGetVo.setChangeModelNum((int) changeModelNum);
            summaryAnalysisGetVo.setDepartmentCodeName(departmentCodeName);
            summaryAnalysisGetVo.setDepartmentCode(yieldSummaryAnalysisGetVoList.get(0).getDepartmentCode());
            summaryAnalysisGetVo.setChangeModelNum((int) changeModelNum);
            summaryAnalysisGetVo.setProductivity(productivity.toString());
            summaryAnalysisGetVo.setAveragewages(averagewages.toString());
        });
        YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
        summaryAnalysisGetVo.setDepartmentCodeName("合计");
        //生产效率
        if (!summaryAnalysisGetVos.isEmpty()) {
            summaryAnalysisGetVo.setProductivity(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getProductivity())).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(summaryAnalysisGetVos.size()), 3, RoundingMode.HALF_UP).toString());
            summaryAnalysisGetVo.setAveragewages(summaryAnalysisGetVos.stream().map(m -> new BigDecimal(m.getAveragewages())).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(summaryAnalysisGetVos.size()), 3, RoundingMode.HALF_UP).toString());
        }
        summaryAnalysisGetVo.setChangeModelNum(summaryAnalysisGetVos.stream().mapToInt(YieldSummaryAnalysisGetVo::getChangeModelNum).sum());
        summaryAnalysisGetVos.add(summaryAnalysisGetVo);

        RedisUtils.setCacheList(redisKey, summaryAnalysisGetVos);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);
        return summaryAnalysisGetVos;

    }

    /**
     * 月总结-效率、工时汇总排名
     */
    @Override
    public YieldSummaryMonthRankingGetVo monthSummaryEfficiencyAndWorkHours(YieldSummaryAnalysisQueryVo queryVo) {
        //按照日期查询(校验)
        if (queryVo.getMonth() == null || queryVo.getYear() == null) {
            LocalDate startDate = LocalDate.now().withDayOfMonth(1);
            LocalDate endDate = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
            queryVo.setDayDateList(List.of(startDate, endDate));
        } else {
            //开始结束时间（当月第一天\最后一天）
            LocalDate startDate = LocalDate.of(queryVo.getYear(), queryVo.getMonth(), 1);
            LocalDate endDate = YearMonth.of(queryVo.getYear(), queryVo.getMonth()).atEndOfMonth();
            queryVo.setDayDateList(List.of(startDate, endDate));
        }

        //缓存
        String lineIdJoin = "";
        if (CollUtil.isNotEmpty(queryVo.getLineIdList())) {
            lineIdJoin = String.join("", queryVo.getLineIdList());
        }
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:monthSummaryEfficiencyAndWorkHours" + ":" + queryVo.getDayDateList().get(0) + "-" + queryVo.getDayDateList().get(1) + "-" + queryVo.getDepartmentCode() + "-" + lineIdJoin;
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheObject(redisKey);
        }
        //产线汇总返回
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();

        //汇总查询校验
        if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
            return null;
        }
        LinkedHashMap<String, List<YieldSummaryAnalysisGetVo>> lineIdYieldGroup = lineSummaryAnalysisGetVos.stream()
                .collect(Collectors.groupingBy(YieldSummaryAnalysisGetVo::getLineId, LinkedHashMap::new, Collectors.toList()));

        //排序
        List<YieldSummaryAnalysisGetVo> rankingSummaryAnalysisGetVos = new ArrayList<>();
        lineIdYieldGroup.forEach((lineId, yieldSummaryAnalysisGetVos) -> {
            //生产效率  （产量*SAH）总和/（出勤人数*出勤时间）
            BigDecimal totalOutputWorkHour = yieldSummaryAnalysisGetVos.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            int totalInputWorkHours = yieldSummaryAnalysisGetVos.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            BigDecimal productivity = totalInputWorkHours > 0 ? totalOutputWorkHour.multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(totalInputWorkHours), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;


            //产出工时
            BigDecimal totalOutputWorkHours = yieldSummaryAnalysisGetVos.stream().map(analysisGetVo -> analysisGetVo.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            //转款次数（款式id汇总(当月对应产线下每天做的款式汇总去重)）
            long changeModelNum = yieldSummaryAnalysisGetVos.stream().flatMap(m -> m.getModelIdSet().stream()).distinct().count();

            //组装数据
            YieldSummaryAnalysisGetVo summaryAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
            rankingSummaryAnalysisGetVos.add(summaryAnalysisGetVo);

            YieldSummaryAnalysisGetVo yieldSummaryAnalysisGetVo = yieldSummaryAnalysisGetVos.get(0);
            summaryAnalysisGetVo.setLineId(lineId);
            summaryAnalysisGetVo.setLineName(yieldSummaryAnalysisGetVo.getLineName());
            summaryAnalysisGetVo.setLineCode(yieldSummaryAnalysisGetVo.getLineCode());
            summaryAnalysisGetVo.setDepartmentCode(yieldSummaryAnalysisGetVo.getDepartmentCode());
            summaryAnalysisGetVo.setDepartmentCodeName(yieldSummaryAnalysisGetVo.getDepartmentCodeName());
            summaryAnalysisGetVo.setProductivity(productivity.toString());
            summaryAnalysisGetVo.setOutputWorkHours(totalOutputWorkHours.toString());
            summaryAnalysisGetVo.setChangeModelNum((int) changeModelNum);

        });

        //返回数据处理(按照生产效率排序)
        AtomicInteger efficiencyAtomicInteger = new AtomicInteger(1);
        List<YieldSummaryAnalysisGetVo> efficiencyGetVos = rankingSummaryAnalysisGetVos.stream().sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getProductivity).reversed()).map(m -> m.setRanking(efficiencyAtomicInteger.getAndIncrement())).toList();

        //返回数据处理(按照工时排序)
        AtomicInteger workHoursAtomicInteger = new AtomicInteger(1);
        List<YieldSummaryAnalysisGetVo> workHoursGetVos = rankingSummaryAnalysisGetVos.stream().sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getOutputWorkHours).reversed()).map(m -> m.setRanking(workHoursAtomicInteger.getAndIncrement())).toList();
        YieldSummaryMonthRankingGetVo monthRankingGetVo = YieldSummaryMonthRankingGetVo.builder().efficiencyRanking(efficiencyGetVos).workHoursRanking(workHoursGetVos).build();

        //做缓存
        RedisUtils.setCacheObject(redisKey, monthRankingGetVo);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);

        return monthRankingGetVo;
    }


    /**
     * 周分析-科室分析
     */
    @Override
    public List<YieldDepartmentAnalysisGetVo> weekAndMonthDepartmentAnalysis(YieldSummaryAnalysisQueryVo queryVo) {

        //按照日期查询(校验)
        initQueryVo(queryVo);

        //缓存
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:weekAndMonthDepartmentAnalysis" + ":" + queryVo.getDayDateList().get(0) + "-" + queryVo.getDayDateList().get(1) + "-" + queryVo.getDepartmentCode();
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }

        List<YieldDepartmentAnalysisGetVo> analysisGetVos = new ArrayList<>();
        analysisGetVos.add(YieldDepartmentAnalysisGetVo.builder().typeName("产能").build());
        analysisGetVos.add(YieldDepartmentAnalysisGetVo.builder().typeName("平均工资").build());
        analysisGetVos.add(YieldDepartmentAnalysisGetVo.builder().typeName("产出工时(单位:小时)").build());
        analysisGetVos.add(YieldDepartmentAnalysisGetVo.builder().typeName("出勤工时(单位:小时)").build());
        analysisGetVos.add(YieldDepartmentAnalysisGetVo.builder().typeName("效率(%)").build());
        analysisGetVos.add(YieldDepartmentAnalysisGetVo.builder().typeName("出勤率(%)").build());

        //处理科室分析
        handleDepartmentAnalysis(queryVo, analysisGetVos);

        //计算差异
        analysisGetVos.forEach(analysisGetVo -> {
            //计算差异
            BigDecimal currentWeek = new BigDecimal(analysisGetVo.getCurrentWeek());
            BigDecimal lastWeek = new BigDecimal(analysisGetVo.getLastWeek());

            BigDecimal weekSubtract = currentWeek.subtract(lastWeek);
            analysisGetVo.setWeekDiff(weekSubtract.toString());
            analysisGetVo.setWeekDiffStatus(weekSubtract.compareTo(BigDecimal.ZERO) > 0);


            BigDecimal currentMonth = new BigDecimal(analysisGetVo.getCurrentMonth());
            BigDecimal lastMonth = new BigDecimal(analysisGetVo.getLastMonth());
            BigDecimal monthSubtract = currentMonth.subtract(lastMonth);
            analysisGetVo.setMonthDiff(monthSubtract.toString());
            analysisGetVo.setMonthDiffStatus(monthSubtract.compareTo(BigDecimal.ZERO) > 0);

        });
        //做缓存
        RedisUtils.setCacheList(redisKey, analysisGetVos);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);
        return analysisGetVos;
    }


    /**
     * 生产周报-季度
     */
    @Override
    public List<YieldProduceSummaryReportGetVo> produceQuarterReport(YieldSummaryAnalysisQueryVo queryVo) {

        //季度
        int quarter = LocalDate.now().get(IsoFields.QUARTER_OF_YEAR);
        //年
        int year = LocalDate.now().getYear();
        String quarterCode = String.valueOf(year).substring(2) + "Q" + quarter;

        if (StrUtil.isNotBlank(queryVo.getQuarterCode())) {
            quarterCode = queryVo.getQuarterCode();
            String[] split = quarterCode.split("Q");
            if (split.length == 2) {
                //年
                year = Integer.parseInt("20" + split[0]);
                //季度
                quarter = Integer.parseInt(split[1]);
            }
        }
        //缓存
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:produceQuarterReport" + ":" + quarterCode;
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }

        //查询当前季度的所有款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(quarterCode).build());
        if (CollUtil.isEmpty(modelViewDtos)) {
            return null;
        }

        //查询款式所有的订单数
        Map<String, Long> modelIdAndOrderNumMap = new HashMap<>();
        List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().selectColumns(List.of("style_id", "sum(number) as number")).groupByColumns(List.of("style_id")).sortStatus(Boolean.FALSE).styleIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
            modelIdAndOrderNumMap.putAll(orderDetailsViewDtos.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId, Collectors.summingLong(OrderDetailsViewDto::getNumber))));
        }        //车缝数(上吊挂的产量)
        Map<String, Long> modelIdAndSewNumMap = new HashMap<>();
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().isDateSearch(false).modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("model_id", "sum(day_num) as day_num")).groupByColumns(List.of("model_id")).build());
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            modelIdAndSewNumMap.putAll(yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getModelId, Collectors.summingLong(YieldDayViewDto::getDayNum))));
        }
        //吊挂领裁日志（裁剪配套数据）
        //货号
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        Map<String, List<String>> modelIdAndArticleNoGroup = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId, Collectors.mapping(ModelColourGroupViewDto::getColourArticleNo, Collectors.toList())));

        Map<String, Integer> articleNoAndNumGroup = new HashMap<>();
        ReceiveLogQueryDto receiveLogQueryDto = ReceiveLogQueryDto.builder().articleNoList(modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList()).build();
        List<ReceiveLog> receiveLogList = receiveLogBiz.queryList(receiveLogQueryDto);
        if (CollUtil.isNotEmpty(receiveLogList)) {
            articleNoAndNumGroup = receiveLogList.stream().collect(Collectors.groupingBy(ReceiveLog::getArticleNo, Collectors.summingInt(ReceiveLog::getNum)));
        }
        List<YieldProduceSummaryReportGetVo> result = new ArrayList<>();
        //品类款号集合
        //单独过滤出非针织梭织的
        Map<String, List<ModelViewDto>> styleClassifyAndModelIdZSZGroup = modelViewDtos.stream().filter(f -> f.getStyleClassifyName().contains(FabricType.ZZ01.getName()) || f.getStyleClassifyName().contains(FabricType.SZ02.getName())).collect(Collectors.groupingBy(ModelViewDto::getStyleClassifyId));
        Map<String, List<ModelViewDto>> notStyleClassifyAndModelIdZSZGroup = modelViewDtos.stream().filter(f -> !f.getStyleClassifyName().contains(FabricType.ZZ01.getName()) && !f.getStyleClassifyName().contains(FabricType.SZ02.getName())).collect(Collectors.groupingBy(ModelViewDto::getStyleClassifyId));
        //处理针织梭织品类
        if (CollUtil.isNotEmpty(styleClassifyAndModelIdZSZGroup)) {
            //处理季度汇总
            //遍历不同品类获取数据
            handleQuarteSum(modelIdAndOrderNumMap, modelIdAndSewNumMap, articleNoAndNumGroup, modelIdAndArticleNoGroup, result, styleClassifyAndModelIdZSZGroup);
        }
        //处理非针织梭织品类
        if (CollUtil.isNotEmpty(notStyleClassifyAndModelIdZSZGroup)) {
            //处理其他品类季度汇总
            List<YieldProduceSummaryReportGetVo> otherSummaryReportGetVos = new ArrayList<>();
            //遍历不同品类获取数据
            handleQuarteSum(modelIdAndOrderNumMap, modelIdAndSewNumMap, articleNoAndNumGroup, modelIdAndArticleNoGroup, otherSummaryReportGetVos, styleClassifyAndModelIdZSZGroup);

            int orderNumTotal = otherSummaryReportGetVos.stream().mapToInt(f -> Integer.parseInt(f.getOrderNumTotal())).sum();
            int cropNumTotal = otherSummaryReportGetVos.stream().mapToInt(f -> Integer.parseInt(f.getCropNumTotal())).sum();
            int sewingNumTotal = otherSummaryReportGetVos.stream().mapToInt(f -> Integer.parseInt(f.getSewingNumTotal())).sum();

            BigDecimal orderEfficiency = BigDecimal.ZERO;
            if (sewingNumTotal > 0) {
                orderEfficiency = orderEfficiency.add(BigDecimal.valueOf(sewingNumTotal).divide(BigDecimal.valueOf(orderNumTotal), 3, RoundingMode.HALF_UP));
            }
            result.add(YieldProduceSummaryReportGetVo.builder().styleClassifyName("其他").orderNumTotal(String.valueOf(orderNumTotal)).cropNumTotal(String.valueOf(cropNumTotal)).sewingNumTotal(String.valueOf(sewingNumTotal)).orderCompleteEfficiency(orderEfficiency.toString()).build());
        }
        //合计处理
        int orderNumTotal = result.stream().mapToInt(f -> Integer.parseInt(f.getOrderNumTotal())).sum();
        int cropNumTotal = result.stream().mapToInt(f -> Integer.parseInt(f.getCropNumTotal())).sum();
        int sewingNumTotal = result.stream().mapToInt(f -> Integer.parseInt(f.getSewingNumTotal())).sum();
        BigDecimal reduce = result.stream().map(f -> new BigDecimal(f.getOrderCompleteEfficiency())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal orderEfficiency = BigDecimal.ZERO;
        if (!result.isEmpty()) {
            orderEfficiency = reduce.divide(BigDecimal.valueOf(result.size()), 3, RoundingMode.HALF_UP);
        }
        result.add(YieldProduceSummaryReportGetVo.builder().styleClassifyName("合计").orderNumTotal(String.valueOf(orderNumTotal)).cropNumTotal(String.valueOf(cropNumTotal)).sewingNumTotal(String.valueOf(sewingNumTotal)).orderCompleteEfficiency(orderEfficiency.toString()).build());
        //做缓存
        RedisUtils.setCacheList(redisKey, result);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);
        return result;
    }


    /**
     * 生产周报-周
     */
    @Override
    public List<ObjectNode> produceWeekReport(YieldSummaryAnalysisQueryVo queryVo) {
        List<LocalDate> dateList = getDate(queryVo);
        queryVo.setDayDateList(dateList);
        //缓存
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "YieldSummaryAnalysisServiceImpl:produceWeekReport" + ":" + queryVo.getDayDateList().get(0) + "-" + queryVo.getDayDateList().get(1);
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheList(redisKey);
        }
        //双周产量
        Map<String, Integer> lineAndNumSumMap = produceWeekReportGetLineAndNumSumMap(dateList);
        //车缝数(上吊挂的产量)
        Map<String, Integer> lineIdAndSewNumMap = produceWeekReportGetLineIdAndSewNumMap(dateList);
        //产线汇总返回
        List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();
        //处理对应时间区间的数据
        if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
            return null;
        }

        //按照科室分组处理
        Map<String, List<YieldSummaryAnalysisGetVo>> departmentCodeGroup = lineSummaryAnalysisGetVos.stream()
                .sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getDepartmentCodeName))
                .collect(Collectors.groupingBy(YieldSummaryAnalysisGetVo::getDepartmentCodeName, Collectors.toList()));


        List<ObjectNode> result = new ArrayList<>();
        //车缝生产人数
        ObjectNode objectNode1 = JsonUtils.createJson();
        result.add(objectNode1);
        objectNode1.put("typeName", "生产人数");
        //计划产量
        ObjectNode objectNode2 = JsonUtils.createJson();
        result.add(objectNode2);
        objectNode2.put("typeName", "计划产量");
        //车缝数
        ObjectNode objectNode3 = JsonUtils.createJson();
        result.add(objectNode3);
        objectNode3.put("typeName", "车缝数");
        //完成率
        ObjectNode objectNode4 = JsonUtils.createJson();
        result.add(objectNode4);
        objectNode4.put("typeName", "完成率");
        //平均效率
        ObjectNode objectNode5 = JsonUtils.createJson();
        result.add(objectNode5);
        objectNode5.put("typeName", "平均效率");
        //台产
        ObjectNode objectNode6 = JsonUtils.createJson();
        result.add(objectNode6);
        objectNode6.put("typeName", "台产");
        //人均件资
        ObjectNode objectNode7 = JsonUtils.createJson();
        result.add(objectNode7);
        objectNode7.put("typeName", "人均件资");
        //遍历科室
        departmentCodeGroup.forEach((departmentCodeName, lineSummaryAnalysisGetVos1) -> {
            //数据处理
            //科室产线
            List<String> lineIdList = lineSummaryAnalysisGetVos1.stream().map(YieldSummaryAnalysisGetVo::getLineId).distinct().toList();
            //生产天数
            long dayCount = lineSummaryAnalysisGetVos1.stream().map(YieldSummaryAnalysisGetVo::getCountDate).distinct().count();
            //车缝生产人数 (平均每天生产人数（吊挂+线外报工人员）取看板人数)
            int totalPeopleNumber = BigDecimal.valueOf(lineSummaryAnalysisGetVos1.stream().mapToInt(m -> m.getTotalPeopleNumber().get()).sum()).divide(BigDecimal.valueOf(dayCount), RoundingMode.UP).intValue();
            //实际人数
            int totalRealityPeopleNumber = lineSummaryAnalysisGetVos1.stream().mapToInt(m -> m.getTotalRealityPeopleNumber().get()).sum();


            //计划产量 （双周计划产量）
            int planNumber = lineIdList.stream().mapToInt(m -> lineAndNumSumMap.getOrDefault(m, 0)).sum();
            //车缝数 （车间车缝完成产量）
            int sewerageNumber = lineIdList.stream().mapToInt(m -> lineIdAndSewNumMap.getOrDefault(m, 0)).sum();
            //完成率 （车缝数/计划产量）
            BigDecimal completeEfficiency = planNumber > 0 ? BigDecimal.valueOf(sewerageNumber).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(planNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;

            //生产效率  （产量*SAH）总和/（出勤人数*出勤时间）
            BigDecimal totalOutputWorkHour = lineSummaryAnalysisGetVos1.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            int totalInputWorkHours = lineSummaryAnalysisGetVos1.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            BigDecimal averageEfficiency = totalInputWorkHours > 0 ? totalOutputWorkHour.multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(totalInputWorkHours), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //人均台产
            BigDecimal planYield = totalRealityPeopleNumber > 0 ? BigDecimal.valueOf(sewerageNumber).divide(BigDecimal.valueOf(totalRealityPeopleNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //人均件资
            BigDecimal totalWages = lineSummaryAnalysisGetVos1.stream().map(m -> m.getTotalWages().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal singleItemPrice = totalRealityPeopleNumber > 0 ? totalWages.divide(BigDecimal.valueOf(totalRealityPeopleNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;

            //数据组装初始化
            objectNode1.put(departmentCodeName, totalPeopleNumber);
            objectNode1.put("total", !objectNode1.has("total") ? totalPeopleNumber : objectNode1.get("total").asInt(0) + totalPeopleNumber);
            objectNode2.put(departmentCodeName, planNumber);
            objectNode2.put("total", !objectNode2.has("total") ? planNumber : objectNode2.get("total").asInt(0) + planNumber);
            objectNode3.put(departmentCodeName, sewerageNumber);
            objectNode3.put("total", !objectNode3.has("total") ? sewerageNumber : objectNode3.get("total").asInt(0) + sewerageNumber);
            objectNode4.put(departmentCodeName, completeEfficiency);
            objectNode4.put("total", !objectNode4.has("total") ? completeEfficiency : new BigDecimal(objectNode4.get("total").asText("0")).add(completeEfficiency));
            objectNode5.put(departmentCodeName, averageEfficiency);
            objectNode5.put("total", !objectNode5.has("total") ? averageEfficiency : new BigDecimal(objectNode5.get("total").asText("0")).add(averageEfficiency));
            objectNode6.put(departmentCodeName, planYield);
            objectNode6.put("total", !objectNode6.has("total") ? planYield : new BigDecimal(objectNode6.get("total").asText("0")).add(planYield));
            objectNode7.put(departmentCodeName, singleItemPrice);
            objectNode7.put("total", !objectNode7.has("total") ? singleItemPrice : new BigDecimal(objectNode7.get("total").asText("0")).add(singleItemPrice));
        });
        //合计数据处理
        handleTotal(result);
        //做缓存
        RedisUtils.setCacheList(redisKey, result);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);
        return result;

    }

    /**
     * 车缝数(上吊挂的产量)
     * @param dateList
     * @return
     */
    private Map<String, Integer> produceWeekReportGetLineIdAndSewNumMap(List<LocalDate> dateList) {
        Map<String, Integer> lineIdAndSewNumMap = new HashMap<>();
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder()
                .startDayDate(dateList.get(0))
                .endDayDate(dateList.get(1))
                .processLibCode(DefaultProcess.GROUP_CHECK.getCode())
                .sortStatus(Boolean.FALSE)
                .selectColumns(List.of("line_id", "sum(day_num) as day_num"))
                .groupByColumns(List.of("line_id")).build());
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            lineIdAndSewNumMap.putAll(yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId, Collectors.summingInt(YieldDayViewDto::getDayNum))));
        }
        return lineIdAndSewNumMap;
    }

    /**
     * 双周产量
     * @param dateList
     * @return
     */
    private Map<String, Integer> produceWeekReportGetLineAndNumSumMap(List<LocalDate> dateList) {
        Map<String, Integer> lineAndNumSumMap = new HashMap<>();
        List<BiweeklyPlanItemViewDto> itemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder()
                .sortStatus(Boolean.FALSE)
                .selectColumns(List.of("hanger_line_id", "sum(number) as number"))
                .groupByColumns(List.of("hanger_line_id"))
                .startPlantTime(dateList.get(0))
                .endPlantTime(dateList.get(1))
                .build());
        if (CollUtil.isNotEmpty(itemViewDtos)) {
            lineAndNumSumMap.putAll(itemViewDtos.stream()
                    .collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getHangerLineId, Collectors.summingInt(BiweeklyPlanItemViewDto::getNumber))));
        }
        return lineAndNumSumMap;
    }

    private static void handleTotal(List<ObjectNode> result) {
        result.forEach(objectNode -> {
            if (objectNode.get("typeName").asText().equals("完成率")
                    || objectNode.get("typeName").asText().equals("平均效率")
                    || objectNode.get("typeName").asText().equals("台产")
                    || objectNode.get("typeName").asText().equals("人均件资")) {
                objectNode.put("total", new BigDecimal(objectNode.get("total").asText()).divide(BigDecimal.valueOf(objectNode.size() - 2L), 3, RoundingMode.HALF_UP));
            }
        });
    }

    private static List<LocalDate> getDate(YieldSummaryAnalysisQueryVo queryVo) {
        LocalDate startDate;
        LocalDate endDate;
        //按照日期查询(校验)
        if (queryVo.getWeek() == null || queryVo.getYear() == null) {
            //没有日期就默认查询本周
            startDate = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            endDate = LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        } else {
            //默认初始时间(当年的一月一号)  根据第几周查询对应的时间区间
            LocalDate startYartDate = LocalDate.of(queryVo.getYear(), 1, 1);
            //本周开始结束时间
            startDate = startYartDate.plusDays((queryVo.getWeek() - 1) * 7L);
            endDate = startYartDate.plusDays(queryVo.getWeek() * 7L - 1);
        }
        return List.of(startDate, endDate);
    }

    /**
     * 处理不同品类获取数据
     */
    private void handleQuarteSum(Map<String, Long> modelIdAndOrderNumMap, Map<String, Long> modelIdAndSewNumMap, Map<String, Integer> articleNoAndNumGroup, Map<String, List<String>> modelIdAndArticleNoGroup, List<YieldProduceSummaryReportGetVo> result, Map<String, List<ModelViewDto>> styleClassifyAndModelIdZSZGroup) {
        styleClassifyAndModelIdZSZGroup.forEach((styleClassifyId, modelViewDtoList) -> {
            //过滤款id
            List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).distinct().toList();
            ModelViewDto modelViewDto = modelViewDtoList.get(0);
            //订单总数
            AtomicInteger orderTotal = new AtomicInteger(0);
            //车缝总数
            AtomicInteger sewNumTotal = new AtomicInteger(0);
            //裁剪数(比较对应布种是否有裁剪数)
            AtomicInteger cropNumTotal = new AtomicInteger(0);
            modelIdList.forEach(modelId -> {

                //订单总数
                orderTotal.getAndAdd(modelIdAndOrderNumMap.getOrDefault(modelId, 0L).intValue());
                //车缝总数
                sewNumTotal.getAndAdd(modelIdAndSewNumMap.getOrDefault(modelId, 0L).intValue());

                //裁剪配套数
                List<String> articleNoList = modelIdAndArticleNoGroup.get(modelId);
                if (articleNoList != null) {
                    articleNoList.forEach(articleNo -> {
                        Integer receiveLogNum = articleNoAndNumGroup.get(articleNo);
                        if (receiveLogNum != null) {
                            cropNumTotal.getAndAdd(receiveLogNum);
                        }
                    });
                }
            });

            BigDecimal orderEfficiency = BigDecimal.ZERO;
            if (orderTotal.get() > 0) {
                orderEfficiency = orderEfficiency.add(BigDecimal.valueOf(sewNumTotal.get()).divide(BigDecimal.valueOf(orderTotal.get()), 3, RoundingMode.HALF_UP));
            }
            result.add(YieldProduceSummaryReportGetVo.builder().styleClassifyName(styleClassifyId).styleClassifyName(modelViewDto.getStyleClassifyName()).orderNumTotal(String.valueOf(orderTotal.get())).cropNumTotal(String.valueOf(cropNumTotal.get())).sewingNumTotal(String.valueOf(sewNumTotal.get())).orderCompleteEfficiency(orderEfficiency.toString()).build());

        });
    }


    /**
     * 处理科室分析
     */
    private void handleDepartmentAnalysis(YieldSummaryAnalysisQueryVo queryVo, List<YieldDepartmentAnalysisGetVo> analysisGetVos) {
        LocalDate startDate = queryVo.getDayDateList().get(0);
        LocalDate endDate = queryVo.getDayDateList().get(1);
        for (int i = 1; i <= 4; i++) {
            //设置类型，下面做一个判断
            queryVo.setType(i);

            if (i == 1) {
                //本周
                queryVo.setDayDateList(List.of(startDate, endDate));
            } else if (i == 2) {
                //上周
                queryVo.setDayDateList(List.of(startDate.minusWeeks(1), endDate.minusWeeks(1)));
            } else if (i == 3) {
                //本月
                //查询本月数据
                queryVo.setDayDateList(List.of(startDate.with(TemporalAdjusters.firstDayOfMonth()), startDate.with(TemporalAdjusters.lastDayOfMonth())));
            } else {
                //上月
                LocalDate lastMonth = startDate.minusMonths(1);
                queryVo.setDayDateList(List.of(lastMonth.with(TemporalAdjusters.firstDayOfMonth()), lastMonth.with(TemporalAdjusters.lastDayOfMonth())));
            }
            //产线汇总返回
            List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos = new ArrayList<>();
            //处理对应时间区间的数据
            if (summaryQuery(queryVo, lineSummaryAnalysisGetVos)) {
                continue;
            }
            //上班天数
            long dayCount = lineSummaryAnalysisGetVos.stream().map(YieldSummaryAnalysisGetVo::getCountDate).distinct().count();
            //产能
            int totalDayNumSum = lineSummaryAnalysisGetVos.stream().mapToInt(m -> m.getTotalDayNumSum().get()).sum();
            //平均工资
            BigDecimal averagewages = dayCount > 0 ? lineSummaryAnalysisGetVos.stream().map(m -> m.getTotalWages().get()).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(dayCount), 2, RoundingMode.HALF_UP) : new BigDecimal(0);
            //产出工时
            BigDecimal totalOutputWorkHours = lineSummaryAnalysisGetVos.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            //出勤工时(投入工时)
            int totalAttendanceHours = lineSummaryAnalysisGetVos.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            //效率
            //生产效率  （产量*SAH）总和/（出勤人数*出勤时间*出勤天数）
            BigDecimal totalOutputWorkHour = lineSummaryAnalysisGetVos.stream().map(m -> m.getTotalOutputWorkHours().get()).reduce(BigDecimal.ZERO, BigDecimal::add);
            int totalInputWorkHours = lineSummaryAnalysisGetVos.stream().mapToInt(m -> m.getTotalInputWorkHours().get()).sum();
            BigDecimal productivity = totalInputWorkHours > 0 ? totalOutputWorkHour.multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(totalInputWorkHours), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;

            //计效人数
            int realityPeopleNumberSum = lineSummaryAnalysisGetVos.stream().mapToInt(m -> m.getTotalRealityPeopleNumber().get()).sum();
            int totalPeopleNumber = lineSummaryAnalysisGetVos.stream().mapToInt(m -> m.getTotalPeopleNumber().get()).sum();
            //出勤率
            BigDecimal attendanceEfficiency = totalPeopleNumber > 0 ? BigDecimal.valueOf(realityPeopleNumberSum).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(totalPeopleNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //判断类型.如果是对应的类型，且是对应的日期，则将对应的数据赋值
            analysisGetVos.forEach(analysisGetVo -> {
                if ("产能".equals(analysisGetVo.getTypeName())) {
                    assembleAnalysisVo(queryVo, analysisGetVo, String.valueOf(totalDayNumSum));
                }
                if ("平均工资".equals(analysisGetVo.getTypeName())) {
                    assembleAnalysisVo(queryVo, analysisGetVo, String.valueOf(averagewages));
                }
                if ("产出工时(单位:小时)".equals(analysisGetVo.getTypeName())) {
                    assembleAnalysisVo(queryVo, analysisGetVo, String.valueOf(totalOutputWorkHours));
                }
                if ("出勤工时(单位:小时)".equals(analysisGetVo.getTypeName())) {
                    assembleAnalysisVo(queryVo, analysisGetVo, String.valueOf(totalAttendanceHours));
                }
                if ("效率(%)".equals(analysisGetVo.getTypeName())) {
                    assembleAnalysisVo(queryVo, analysisGetVo, String.valueOf(productivity));
                }
                if ("出勤率(%)".equals(analysisGetVo.getTypeName())) {
                    assembleAnalysisVo(queryVo, analysisGetVo, String.valueOf(attendanceEfficiency));
                }

            });
        }
    }

    /**
     * 组装分析数据
     */
    private void assembleAnalysisVo(YieldSummaryAnalysisQueryVo queryVo, YieldDepartmentAnalysisGetVo analysisGetVo, String dateStr) {
        if (queryVo.getType() == 1) {
            //本周
            analysisGetVo.setCurrentWeek(dateStr);
        } else if (queryVo.getType() == 2) {
            //上周
            analysisGetVo.setLastWeek(dateStr);
        } else if (queryVo.getType() == 3) {
            //本月
            analysisGetVo.setCurrentMonth(dateStr);
        } else if (queryVo.getType() == 4) {
            //上月
            analysisGetVo.setLastMonth(dateStr);
        }
    }

    /**
     * 查询看板数据,查询SAH\出勤人数
     */
    private void getKanbanMaintain(YieldSummaryAnalysisQueryVo queryVo,
                                   List<HangerLineViewDto> hangerLineViewDtos,
                                   Map<String, Map<LocalDate, Integer>> lineIdAndDateAndKanbanUserSizeMap,
                                   Map<LocalDate, Map<String, BigDecimal>> dateLineAndModelAndSAHMap) {
        KanbanMaintainQueryDto maintainQueryDto = KanbanMaintainQueryDto.builder().lineIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList()).build();
        //按照日期查询
        if (queryVo.getDayDate() != null) {
            maintainQueryDto.setMaintainDate(queryVo.getDayDate());
        }
        //按照时间区间查询
        if (CollUtil.isNotEmpty(queryVo.getDayDateList())) {
            maintainQueryDto.setStartMaintainDate(queryVo.getDayDateList().get(0));
            maintainQueryDto.setEndMaintainDate(queryVo.getDayDateList().get(1));
        }

        List<KanbanMaintainViewDto> maintainList = maintainClient.queryList(maintainQueryDto);
        if (CollUtil.isNotEmpty(maintainList)) {
            lineIdAndDateAndKanbanUserSizeMap.putAll(maintainList.stream().collect(Collectors.groupingBy(KanbanMaintainViewDto::getLineId, Collectors.groupingBy(KanbanMaintainViewDto::getMaintainDate, Collectors.summingInt(KanbanMaintainViewDto::getAttendance)))));
        }


        KanbanMaintainDetailQueryDto detailQueryDto = KanbanMaintainDetailQueryDto.builder().lineIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList()).maintainDate(queryVo.getDayDate()).build();
        //按照日期查询
        if (queryVo.getDayDate() != null) {
            detailQueryDto.setMaintainDate(queryVo.getDayDate());
        }
        //按照时间区间查询
        if (CollUtil.isNotEmpty(queryVo.getDayDateList())) {
            detailQueryDto.setStartMaintainDate(queryVo.getDayDateList().get(0));
            detailQueryDto.setEndMaintainDate(queryVo.getDayDateList().get(1));
        }
        List<KanbanMaintainDetailViewDto> maintainDetailList = maintainDetailClient.queryList(detailQueryDto);
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            dateLineAndModelAndSAHMap.putAll(maintainDetailList.stream().map(m -> m.setPieceMinute(m.getPieceMinute() == null ? BigDecimal.ZERO : m.getPieceMinute())).collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getMaintainDate, Collectors.toMap(item -> item.getLineId() + item.getModelId(), KanbanMaintainDetailViewDto::getPieceMinute, (k1, k2) -> k2))));
        }
    }


    /**
     * 按照产线下面、款式分组产量汇总
     */
    private void getLineIdAndModelIdAndDayNumSumGroup(YieldSummaryAnalysisQueryVo queryVo, List<HangerLineViewDto> hangerLineViewDtos, Map<String, BigDecimal> modelIdAndWagesGroup, Map<String, Map<LocalDate, Map<String, Integer>>> lineIdAndDateAndModelIdAndDayNumSumMap) {
        //查询组检(进入组检代表完成一件产量)
        YieldDayQueryDto dayQueryDto = YieldDayQueryDto.builder()
                .sortStatus(Boolean.FALSE)
                .processLibCode(DefaultProcess.GROUP_CHECK.getCode())
                .selectColumns(List.of("model_id", "model_code", "line_id", "sum(day_num) as day_num", "day_date"))
                .groupByColumns(List.of("model_id", "model_code", "line_id", "day_date"))
                .build();
        if (StrUtil.isNotBlank(queryVo.getDepartmentCode())) {
            dayQueryDto.setLineIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList());
        }
        //按照日查询
        if (queryVo.getDayDate() != null) {
            dayQueryDto.setDayDate(queryVo.getDayDate());
        }
        //按照时间区间查询
        if (CollUtil.isNotEmpty(queryVo.getDayDateList())) {
            dayQueryDto.setStartDayDate(queryVo.getDayDateList().get(0));
            dayQueryDto.setEndDayDate(queryVo.getDayDateList().get(1));
        }
        //按照按照时间区间查询
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(dayQueryDto);

        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            Map<String, Map<LocalDate, Map<String, Integer>>> lineDateMapMap = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId, Collectors.groupingBy(YieldDayViewDto::getDayDate, Collectors.groupingBy(YieldDayViewDto::getModelId, Collectors.summingInt(YieldDayViewDto::getDayNum)))));
            lineIdAndDateAndModelIdAndDayNumSumMap.putAll(lineDateMapMap);

            //按照款式分组，汇总工价
            if (modelIdAndWagesGroup != null) {
                //查询吊挂工段单价
                DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryModel(DataWorkshopQueryDto.builder().code(WorkshopCodeEnum.DG.getCode()).build());
                //款式id
                //查询工价创建为吊挂工段的 工序价格
                ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder().modelIdList(yieldDayViewDtos.stream().map(YieldDayViewDto::getModelId).distinct().toList()).stage(AnalysisStage.WAGES_CREATE.getCode()).build();
                List<ModelAnalysisViewDto> modelAnalysisViewDtos = modelAnalysisClient.queryList(analysisQueryDto);
                if (CollUtil.isNotEmpty(modelAnalysisViewDtos)) {
                    List<ModelAnalysisProcessViewDto> analysisProcessList = modelAnalysisProcessClient.queryListDto(ModelAnalysisProcessQueryDto.builder()
                            .modelIdList(yieldDayViewDtos.stream().map(YieldDayViewDto::getModelId).distinct().toList())
                            .analysisIdList(modelAnalysisViewDtos.stream().map(ModelAnalysisViewDto::getId).toList())
                            .workshop(workshopViewDto.getId())
                            .disableFlag(DisableFlag.ABLE.getCode())
                            .build());
                    if (CollUtil.isNotEmpty(analysisProcessList)) {

                        analysisProcessList.forEach(item -> {
                            if (item.getWages() != null && item.getWages().compareTo(BigDecimal.ZERO) > 0) {
                                modelIdAndWagesGroup.merge(item.getModelId(), item.getWages(), BigDecimal::add);
                            }
                        });
                    }
                }
            }
        }
    }


    /**
     * 查询计效人数
     *
     * @param queryVo            查询条件
     * @param hangerLineViewDtos 产线
     */
    private HashMap<String, Map<LocalDate, Long>> getDeptAndUserSizeGroup(YieldSummaryAnalysisQueryVo queryVo, List<HangerLineViewDto> hangerLineViewDtos) {

        //计效人数
        HashMap<String, Map<LocalDate, Long>> lineIdAndDateAndUserSizeMap = new HashMap<>();

        YieldDayQueryDto yieldDayQueryDto = YieldDayQueryDto.builder().build();
        //按照日查询
        if (queryVo.getDayDate() != null) {
            yieldDayQueryDto.setDayDate(queryVo.getDayDate());
        }
        //按照时间区间查询
        if (CollUtil.isNotEmpty(queryVo.getDayDateList())) {
            yieldDayQueryDto.setStartDayDate(queryVo.getDayDateList().get(0));
            yieldDayQueryDto.setEndDayDate(queryVo.getDayDateList().get(1));
        }
        //按照产线查询
        if (StrUtil.isNotBlank(queryVo.getDepartmentCode())) {
            yieldDayQueryDto.setLineIdList(hangerLineViewDtos.stream().map(HangerLineViewDto::getId).toList());
        }
        yieldDayQueryDto.setSortStatus(Boolean.FALSE);
        yieldDayQueryDto.setSelectColumns(List.of("user_id", "line_id", "day_date"));
        yieldDayQueryDto.setGroupByColumns(List.of("user_id", "line_id", "day_date"));

        //查询产量数据
        List<YieldDayViewDto> yieldDayUserDtos = yieldDayClient.queryList(yieldDayQueryDto);
        if (CollUtil.isNotEmpty(yieldDayUserDtos)) {

            Map<String, Map<LocalDate, Long>> collect = yieldDayUserDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId, Collectors.groupingBy(YieldDayViewDto::getDayDate, Collectors.counting())));
            lineIdAndDateAndUserSizeMap.putAll(collect);

        }
        return lineIdAndDateAndUserSizeMap;
    }

    /**
     * 产线班组出勤时间
     */
    private HashMap<String, Map<LocalDate, Integer>> getDeptWorkTimeMap(YieldSummaryAnalysisQueryVo queryVo, List<HangerLineViewDto> hangerLineViewDtos) {

        //产线 班组—日期-出勤时间
        HashMap<String, Map<LocalDate, Integer>> deptIdAndLocalDateAndWorkTime = new HashMap<>();

        //查询每个产线的出勤时间
        List<String> depIdList = hangerLineViewDtos.stream().map(m -> Arrays.asList(m.getDeptId().split(","))).flatMap(List::stream).toList();

        CalendarSettingDeptQueryDto settingDeptQueryDto = CalendarSettingDeptQueryDto.builder().accountDeptIdList(depIdList).build();
        if (CollUtil.isNotEmpty(queryVo.getDayDateList())) {
            settingDeptQueryDto.setStartSolarCalendarTime(queryVo.getDayDateList().get(0));
            settingDeptQueryDto.setEndSolarCalendarTime(queryVo.getDayDateList().get(1));
        }

        List<CalendarSettingDeptViewDto> deptViewDtos = calendarSettingDeptClient.queryList(settingDeptQueryDto);
        if (CollUtil.isNotEmpty(deptViewDtos)) {
            //按照时间产线班组分组
            Map<String, Map<LocalDate, Integer>> map = deptViewDtos.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getAccountDeptId, Collectors.toMap(CalendarSettingDeptViewDto::getSolarCalendarTime, CalendarSettingDeptViewDto::getWorkTime)));
            deptIdAndLocalDateAndWorkTime.putAll(map);
        }
        //遍历班组(没有数据的都默认11)
        if (queryVo.getDayDate() != null) {
            queryVo.setDayDateList(List.of(queryVo.getDayDate(), queryVo.getDayDate()));
        }
        settingDeptQueryDto.setAccountDeptIdList(depIdList);
        settingDeptQueryDto.setDeptWorkDateInterval(List.of(queryVo.getDayDateList().get(0), queryVo.getDayDateList().get(1)));
        List<LocalDate> localDateList = calendarSettingDeptClient.filterDeptCalendarByLineId(settingDeptQueryDto);

        //遍历设置默认时间
        depIdList.forEach(deptId -> {
            if (!deptIdAndLocalDateAndWorkTime.containsKey(deptId)) {
                Map<LocalDate, Integer> map = new HashMap<>();
                localDateList.forEach(date -> {
                    map.put(date, 11);
                });
                deptIdAndLocalDateAndWorkTime.put(deptId, map);
            } else {
                Map<LocalDate, Integer> deptWorkTimeMap = deptIdAndLocalDateAndWorkTime.get(deptId);
                localDateList.forEach(date -> {
                    deptWorkTimeMap.put(date, deptWorkTimeMap.getOrDefault(date, 11));
                });

                deptIdAndLocalDateAndWorkTime.put(deptId, deptWorkTimeMap);
            }
        });
        return deptIdAndLocalDateAndWorkTime;
    }

    /**
     * 查询产线数据
     *
     * @param queryVo                       查询条件
     * @param departmentAndLineIdAndDeptMap 科室和产线
     */
    private List<HangerLineViewDto> getHangerLineViewDtos(YieldSummaryAnalysisQueryVo queryVo, Map<String, Map<String, List<LineDeptViewDto>>> departmentAndLineIdAndDeptMap) {
        if (StrUtil.isNotBlank(queryVo.getLineId())) {
            queryVo.setLineId(queryVo.getLineId());
        } else if (queryVo.getDepartmentCode() != null) {
            queryVo.setLineIdList(ClassRoom.getLineIdListByCode(Integer.parseInt(queryVo.getDepartmentCode())));
        } else if (CollUtil.isEmpty(queryVo.getLineIdList())) {
            queryVo.setLineIdList(ClassRoom.getAllLineId());
        }

        HangerLineQueryDto lineQueryDto = HangerLineQueryDto.builder()./*departmentCode(queryVo.getDepartmentCode()).*/idList(queryVo.getLineIdList()).id(queryVo.getLineId()).lineStatus(Boolean.TRUE).build();
        lineQueryDto.setSortColumn("+sortNum");
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(lineQueryDto);
        if (CollUtil.isEmpty(hangerLineViewDtos)) {
            return null;
        }
        //这里科室应该不会为空
        departmentAndLineIdAndDeptMap.putAll(hangerLineViewDtos.stream()
                .map(m -> m.setDepartmentCode(StrUtil.isBlank(m.getDepartmentCode()) ? "null" : m.getDepartmentCode()))
                .collect(Collectors.groupingBy(HangerLineViewDto::getDepartmentCode, Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineDeptList))));
        return hangerLineViewDtos;
    }


    /**
     * 处理分析数据
     */
    private void getSummaryAnalysisGetVos(Map<String, Map<String, List<LineDeptViewDto>>> departmentAndLineIdAndDeptMap,
                                          HashMap<String, Map<LocalDate, Integer>> deptIdAndLocalDateAndWorkTime,
                                          HashMap<String, Map<LocalDate, Long>> lineIdAndDateAndUserSizeMap,
                                          Map<String, Map<LocalDate, Map<String, Integer>>> lineIdAndDateAndModelIdAndDayNumSumMap,
                                          Map<String, Map<LocalDate, Integer>> lineIdAndDateAndKanbanUserSizeMap,
                                          Map<LocalDate, Map<String, BigDecimal>> dateLineAndModelAndPieceMinuteMap,
                                          List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos,
                                          Map<String, BigDecimal> modelIdAndWagesGroup) {
        //按科室遍历 （科室+产线）
        departmentAndLineIdAndDeptMap.forEach((departmentCode, lineAndDeptList) -> {
            //遍历产线 （产线+班组）
            lineAndDeptList.forEach((lineId, deptList) -> {

                //产线日期(排版日历生产日期)
                List<LocalDate> lineLocalDateList = new ArrayList<>();
                //日期下面的工时(产权管理两个班组的情况下任意取一条，不然不好算)
                Map<LocalDate, Integer> dateWorkTimeMap = new HashMap<>();
                //遍历班组
                deptList.forEach(deptDto -> {
                    Map<LocalDate, Integer> deptDateWorkTimeMap = deptIdAndLocalDateAndWorkTime.get(deptDto.getDeptId());
                    if (CollUtil.isNotEmpty(deptDateWorkTimeMap)) {
                        lineLocalDateList.addAll(deptDateWorkTimeMap.keySet());
                        dateWorkTimeMap.putAll(deptDateWorkTimeMap);
                    }
                });
                if (CollUtil.isEmpty(lineLocalDateList)) {
                    return;
                }
                //实际出勤人数
                Map<LocalDate, Long> dateAndUserSize = lineIdAndDateAndUserSizeMap.get(lineId);
                //款式产量
                Map<LocalDate, Map<String, Integer>> dateAndModelIdAndDayNumSumMap = lineIdAndDateAndModelIdAndDayNumSumMap.get(lineId);
                //看板维护出勤人数
                Map<LocalDate, Integer> dateAndKanbanUserSizeMap = lineIdAndDateAndKanbanUserSizeMap.get(lineId);
                //排序去重产线下的日期
                List<LocalDate> localDateListSort = lineLocalDateList.stream().distinct().sorted().toList();
                //遍历日期
                localDateListSort.forEach(localDate -> {

                    //总投入工时
                    AtomicInteger lineInputWorkHours = new AtomicInteger(0);
                    //总产出工时
                    AtomicReference<BigDecimal> lineOutputWorkHours = new AtomicReference<>(BigDecimal.ZERO);
                    //总工价(款式产量 * 吊挂工段单价)
                    AtomicReference<BigDecimal> lineWages = new AtomicReference<>(BigDecimal.ZERO);
                    //总出勤人数
                    AtomicInteger linePeopleNumber = new AtomicInteger(0);
                    //实际出勤人数，计效人数
                    AtomicInteger lineRealityPeopleNumber = new AtomicInteger(0);
                    // 总出勤时间
                    AtomicInteger lineWorkTimeAtmoic = new AtomicInteger(0);
                    //总产量
                    AtomicInteger lineDayNumSum = new AtomicInteger(0);
                    //出勤天数
                    AtomicInteger lineAttendanceDayNum = new AtomicInteger(0);
                    //转款款式id集合
                    Set<String> lineModelIdSet = new HashSet<>();
                    //班组日期当日工时（出勤时间）
                    Integer workTime = dateWorkTimeMap.getOrDefault(localDate, 0);
                    //计效人数（实际出勤人数）
                    long userSize = dateAndUserSize != null ? dateAndUserSize.getOrDefault(localDate, 0L) : 0L;
                    //看板维护出勤人数
                    int kanbanUserSize = dateAndKanbanUserSizeMap != null ? dateAndKanbanUserSizeMap.getOrDefault(localDate, 0) : 0;
                    Map<String, BigDecimal> lineAndModelAndSAHMap = dateLineAndModelAndPieceMinuteMap.get(localDate);
                    //产量
                    if (dateAndModelIdAndDayNumSumMap != null) {
                        //款式产量
                        Map<String, Integer> modelIdAndDayNumMap = dateAndModelIdAndDayNumSumMap.get(localDate);
                        if (modelIdAndDayNumMap != null) {
                            modelIdAndDayNumMap.forEach((modelId, dayNum) -> {
                                //SAh值 (款式SAh值)
                                BigDecimal modelSah = lineAndModelAndSAHMap != null ? lineAndModelAndSAHMap.getOrDefault(lineId + modelId, BigDecimal.ZERO) : BigDecimal.ZERO;
                                //当前产线当前款 ---> 产出工时
                                BigDecimal inputWorkHours = BigDecimal.valueOf(dayNum).multiply(modelSah);
                                //款式工段总价格(款式价格*产量)
                                BigDecimal dgModelWages = modelIdAndWagesGroup != null ? modelIdAndWagesGroup.getOrDefault(modelId, BigDecimal.ZERO) : BigDecimal.ZERO;
                                BigDecimal dayModelWages = dgModelWages.multiply(BigDecimal.valueOf(dayNum));

                                //数据汇总
                                lineWages.getAndAccumulate(dayModelWages, BigDecimal::add);
                                lineOutputWorkHours.getAndAccumulate(inputWorkHours, BigDecimal::add);
                                lineDayNumSum.getAndAdd(dayNum);
                            });
                            //款式数量
                            lineModelIdSet.addAll(modelIdAndDayNumMap.keySet());
                        }
                    }
                    linePeopleNumber.getAndAdd(kanbanUserSize);
                    lineInputWorkHours.getAndAdd(workTime * (int) userSize);
                    lineRealityPeopleNumber.getAndAdd((int) userSize);
                    lineWorkTimeAtmoic.getAndAdd(workTime);
                    lineAttendanceDayNum.set(localDateListSort.size());
                    //新增数据
                    if (lineSummaryAnalysisGetVos != null) {
                        //产线数据
                        YieldSummaryAnalysisGetVo lineAnalysisGetVo = YieldSummaryAnalysisGetVo.builder().build();
                        lineAnalysisGetVo.setLineId(lineId)
                                .setDepartmentCode(departmentCode)
                                .setCountDate(localDate)
                                .setChangeModelNum(lineModelIdSet.size());
                        lineAnalysisGetVo.getTotalInputWorkHours().set(lineInputWorkHours.get());
                        lineAnalysisGetVo.getTotalOutputWorkHours().set(lineOutputWorkHours.get());
                        lineAnalysisGetVo.getTotalWages().set(lineWages.get());
                        lineAnalysisGetVo.getTotalPeopleNumber().set(linePeopleNumber.get());
                        lineAnalysisGetVo.getTotalRealityPeopleNumber().set(lineRealityPeopleNumber.get());
                        lineAnalysisGetVo.getTotalWorkTimeAtmoic().set(lineWorkTimeAtmoic.get());
                        lineAnalysisGetVo.getTotalDayNumSum().set(lineDayNumSum.get());
                        lineAnalysisGetVo.getTotalAttendanceDayNum().set(lineAttendanceDayNum.get());
                        lineAnalysisGetVo.setModelIdSet(lineModelIdSet);
                        //新增产线数据
                        lineSummaryAnalysisGetVos.add(lineAnalysisGetVo);
                    }
                });
            });
        });
    }

    /**
     * 汇总查询数据
     */
    private boolean summaryQuery(YieldSummaryAnalysisQueryVo queryVo, List<YieldSummaryAnalysisGetVo> lineSummaryAnalysisGetVos) {
        //查询所有产线（   {"科室":{"产线":"部门"}}）
        Map<String, Map<String, List<LineDeptViewDto>>> departmentAndLineIdAndDeptMap = new HashMap<>();
        //产线汇总
        List<HangerLineViewDto> hangerLineViewDtos = getHangerLineViewDtos(queryVo, departmentAndLineIdAndDeptMap);
        if (hangerLineViewDtos == null) {
            return true;
        }
        //上班时间
        //产线班组出勤时间  产线 班组—日期-出勤时间
        HashMap<String, Map<LocalDate, Integer>> deptIdAndLocalDateAndWorkTime = getDeptWorkTimeMap(queryVo, hangerLineViewDtos);
        //查询
        //计效人数(按照产线分组)
        //产线 --日期  --> 实际出勤人数
        HashMap<String, Map<LocalDate, Long>> lineIdAndDateAndUserSizeMap = getDeptAndUserSizeGroup(queryVo, hangerLineViewDtos);

        //按照产线下面、款式分组产量汇总
        //款式工价(吊挂工段单价)
        Map<String, BigDecimal> modelIdAndWagesGroup = new HashMap<>();
        //产线 --日期  --> 款式 ---产量
        Map<String, Map<LocalDate, Map<String, Integer>>> lineIdAndDateAndModelIdAndDayNumSumMap = new HashMap<>();
        getLineIdAndModelIdAndDayNumSumGroup(queryVo, hangerLineViewDtos, modelIdAndWagesGroup, lineIdAndDateAndModelIdAndDayNumSumMap);
        //查询看板数据,查询SAH\出勤人数
        //看板维护各组出勤人数 -->  产线 -日期 -- 设置出勤人数
        Map<String, Map<LocalDate, Integer>> lineIdAndDateAndKanbanUserSizeMap = new HashMap<>();
        // SAH值 (产线+款号)({”日期“:{"产线+款式":"SAH值"}})
        Map<LocalDate, Map<String, BigDecimal>> dateLineAndModelAndPieceMinuteMap = new HashMap<>();
        //查询看板数据,查询SAH\出勤人数
        getKanbanMaintain(queryVo, hangerLineViewDtos, lineIdAndDateAndKanbanUserSizeMap, dateLineAndModelAndPieceMinuteMap);
        //组装汇总数据
        getSummaryAnalysisGetVos(departmentAndLineIdAndDeptMap,
                deptIdAndLocalDateAndWorkTime,
                lineIdAndDateAndUserSizeMap,
                lineIdAndDateAndModelIdAndDayNumSumMap,
                lineIdAndDateAndKanbanUserSizeMap,
                dateLineAndModelAndPieceMinuteMap,
                lineSummaryAnalysisGetVos,
                modelIdAndWagesGroup);
        //组装产线、科室数据
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
        Map<String, String> departmentCodeMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getDepartmentCode, HangerLineViewDto::getDepartmentCodeName, (k1, k2) -> k2));
        if (CollUtil.isNotEmpty(lineSummaryAnalysisGetVos) && CollUtil.isNotEmpty(hangerLineViewDtoMap) && CollUtil.isNotEmpty(departmentCodeMap)) {
            lineSummaryAnalysisGetVos.forEach(analysisGetVo -> {
                analysisGetVo.setDepartmentCodeName(departmentCodeMap.get(analysisGetVo.getDepartmentCode()));
                HangerLineViewDto hangerLineViewDto = hangerLineViewDtoMap.get(analysisGetVo.getLineId());
                if (hangerLineViewDto != null) {
                    analysisGetVo.setLineCode(hangerLineViewDto.getLineCode());
                    analysisGetVo.setLineName(hangerLineViewDto.getLineName());
                    analysisGetVo.setLineSort(hangerLineViewDto.getSortNum());
                }
            });
            //防止被代码扫描器扫描这里没用到，先情况再赋值排序过后的数据
            List<YieldSummaryAnalysisGetVo> yieldSummaryAnalysisGetVos = lineSummaryAnalysisGetVos.stream().sorted(Comparator.comparing(YieldSummaryAnalysisGetVo::getLineSort).thenComparing(YieldSummaryAnalysisGetVo::getCountDate)).toList();
            lineSummaryAnalysisGetVos.clear();
            lineSummaryAnalysisGetVos.addAll(yieldSummaryAnalysisGetVos);
        }
        return false;
    }
}
