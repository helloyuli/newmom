package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.StatAnnualStatisticsMapper;
import com.cnatii.mom.pdm.mapper.StatOrderStageProgressMapper;
import com.cnatii.mom.pdm.service.*;
import com.cnatii.mom.pdm.vo.output.*;
import com.cnatii.mom.pdm.vo.query.*;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 研发管理大屏 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-05
 */
@Slf4j
@Service
public class DashboardServiceImpl implements DashboardService {

    @Resource
    private StatAnnualStatisticsService statAnnualStatisticsService;
    @Resource
    private StatQuarterAnalysisService statQuarterAnalysisService;
    @Resource
    private StatWorkProgressService statWorkProgressService;
    @Resource
    private StatSewingProgressService statSewingProgressService;
    @Resource
    private StatOrderStageProgressService statOrderStageProgressService;

    @Override
    public RestResult<StatAnnualStatisticsGetVo> getStatistics(StatAnnualStatisticsQueryVo queryVo) {
        // 年份筛选，默认当年
        Integer year = queryVo.getYear();
        if (year == null) {
            year = LocalDate.now().getYear();
        }

        // 查询最新统计数据
        StatAnnualStatistics statistics = statAnnualStatisticsService.getLatestStatistics(year);

        // 如果没有数据或数据过期，则刷新数据
        if (statistics == null || this.isDataExpired(statistics.getUpdateTime(), 1440)) {
            statistics = statAnnualStatisticsService.refreshDataStatAnnualStatistics(year);
        }

        // 转换为VO并返回单对象
        StatAnnualStatisticsGetVo result = StatAnnualStatisticsMapper.INSTANCE.entity2Vo(statistics);

        // 格式化数字：根据四个数值的最大长度+3，最小长度5
        int maxValue = Math.max(Math.max(statistics.getSamplingStyleCount(), statistics.getSamplingOrderCount()),
                Math.max(statistics.getOrderSampleCount(), statistics.getCompletedSampleCount()));
        int maxLength = String.valueOf(maxValue).length();
        int formatLength = Math.max(5, maxLength + 1);
        String format = "%0" + formatLength + "d";

        result.setSamplingStyleCount(String.format(format, statistics.getSamplingStyleCount()));
        result.setSamplingOrderCount(String.format(format, statistics.getSamplingOrderCount()));
        result.setOrderSampleCount(String.format(format, statistics.getOrderSampleCount()));
        result.setCompletedSampleCount(String.format(format, statistics.getCompletedSampleCount()));
        return RestResult.success(result);
    }

    @Override
    public RestResult<StatQuarterAnalysisGetVo> getQuarterData(StatQuarterAnalysisQueryVo queryVo) {
        // 检查是否有数据或数据是否过期
        LambdaQueryWrapper<StatQuarterAnalysis> checkWrapper = Wrappers.lambdaQuery();
        checkWrapper.orderByDesc(StatQuarterAnalysis::getUpdateTime).last("LIMIT 1");

        List<StatQuarterAnalysis> checkEntities = statQuarterAnalysisService.selectList(checkWrapper);

        // 如果没有数据或数据过期，则刷新数据
        if (checkEntities.isEmpty() ||
                this.isDataExpired(checkEntities.get(0).getUpdateTime(), 240)) {
            log.info("季度统计数据过期或不存在，开始刷新数据");
            statQuarterAnalysisService.refreshDataStatQuarterAnalysis();
        }

        // 构建查询条件
        LambdaQueryWrapper<StatQuarterAnalysis> wrapper = new LambdaQueryWrapper<>();

        // 季度筛选（支持单个或多个季度）
        if (queryVo.getQuarters() != null && !queryVo.getQuarters().isEmpty()) {
            wrapper.in(StatQuarterAnalysis::getQuarterCode, queryVo.getQuarters());
        } else if (StringUtils.hasText(queryVo.getQuarterCode())) {
            wrapper.eq(StatQuarterAnalysis::getQuarterCode, queryVo.getQuarterCode());
        } else {
            wrapper.in(StatQuarterAnalysis::getQuarterCode, statQuarterAnalysisService.getCurrYearQuarterList());
        }

        // 阶段筛选
        if (queryVo.getStages() != null && !queryVo.getStages().isEmpty()) {
            wrapper.in(StatQuarterAnalysis::getStageName, queryVo.getStages());
        }

        // 按季度和阶段排序
        wrapper.orderByAsc(StatQuarterAnalysis::getQuarterCode)
                .orderByAsc(StatQuarterAnalysis::getStageCode);

        List<StatQuarterAnalysis> entities = statQuarterAnalysisService.selectList(wrapper);

        // 构建嵌套结构返回数据
        StatQuarterAnalysisGetVo result = buildNestedStructure(entities, queryVo);

        return RestResult.success(result);
    }

    /**
     * 构建嵌套数据结构
     */
    private StatQuarterAnalysisGetVo buildNestedStructure(List<StatQuarterAnalysis> statQuarterAnalysisList,
                                                          StatQuarterAnalysisQueryVo queryVo) {
        if (CollUtil.isEmpty(statQuarterAnalysisList)) {
            return new StatQuarterAnalysisGetVo();
        }

        String year = queryVo.getYear();
        if (year == null) {
            year = String.valueOf(LocalDate.now().getYear());
        }

        List<String> currYearQuarterList = statQuarterAnalysisService.getCurrYearQuarterList();

        String currentQuarter = !currYearQuarterList.isEmpty() ? currYearQuarterList.get(0) : "";

        // 按季度分组
        Map<String, List<StatQuarterAnalysis>> quarterGroup = statQuarterAnalysisList.stream()
                .collect(Collectors.groupingBy(StatQuarterAnalysis::getQuarterCode));

        // 构建季度数据列表
        List<StatQuarterAnalysisGetVo.QuarterlyData> quarterlyDataList = new ArrayList<>();
        int maxValue = 0;
        BigDecimal totalProgress = BigDecimal.ZERO;
        int quarterCount = 0;

        for (String quarterCode : currYearQuarterList) {
            if (CharSequenceUtil.isBlank(quarterCode)) {
                continue;
            }

            List<StatQuarterAnalysis> quarterEntities = quarterGroup.get(quarterCode);
            if (quarterEntities == null || quarterEntities.isEmpty()) {
                continue;
            }

            // 构建阶段数据列表
            List<StatQuarterAnalysisGetVo.StageData> stageDataList = new ArrayList<>();
            BigDecimal quarterProgressSum = BigDecimal.ZERO;
            int stageCount = 0;

            // 对阶段数据进行筛选和排序
            List<StatQuarterAnalysis> filteredEntities = filterAndSortStages(quarterEntities);

            for (StatQuarterAnalysis entity : filteredEntities) {
                // 计算进度百分比
                BigDecimal progress = BigDecimal.ZERO;
                if (entity.getPlanCount() != null && entity.getPlanCount() > 0) {
                    progress = BigDecimal.valueOf(entity.getCompletedCount())
                            .divide(BigDecimal.valueOf(entity.getPlanCount()), 2, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100));
                }

                // 更新最大值
                if (entity.getPlanCount() != null && entity.getPlanCount() > maxValue) {
                    maxValue = entity.getPlanCount();
                }

                // 构建阶段数据
                StatQuarterAnalysisGetVo.StageData stageData = StatQuarterAnalysisGetVo.StageData.builder()
                        .stage(entity.getStageName())
                        .planCount(entity.getPlanCount())
                        .completedCount(entity.getCompletedCount())
                        .progress(progress)
                        .isCurrentStage(isCurrentStage(entity.getStageName()))
                        .build();

                stageDataList.add(stageData);
                quarterProgressSum = quarterProgressSum.add(progress);
                stageCount++;
            }

            // 计算当前季度标识
            boolean isCurrentQuarter = quarterCode.equals(currentQuarter);

            // 构建季度数据
            StatQuarterAnalysisGetVo.QuarterlyData quarterlyData = StatQuarterAnalysisGetVo.QuarterlyData.builder()
                    .quarter(quarterCode)
                    .isCurrentQuarter(isCurrentQuarter)
                    .stageData(stageDataList)
                    .build();

            quarterlyDataList.add(quarterlyData);

            // 计算整体进度
            if (stageCount > 0) {
                BigDecimal quarterAvgProgress = quarterProgressSum.divide(BigDecimal.valueOf(stageCount), 2, RoundingMode.HALF_UP);
                totalProgress = totalProgress.add(quarterAvgProgress);
                quarterCount++;
            }
        }

        // 计算当前季度整体进度
        BigDecimal overallProgress = BigDecimal.ZERO;
        if (quarterCount > 0) {
            overallProgress = totalProgress.divide(BigDecimal.valueOf(quarterCount), 2, RoundingMode.HALF_UP);
        }

        // 构建最终返回对象
        return StatQuarterAnalysisGetVo.builder()
                .currentQuarter(currentQuarter)
                .year(year)
                .quarterlyData(quarterlyDataList)
                .maxValue(maxValue)
                .overallProgress(overallProgress)
                .updateTime(LocalDateTime.now())
                .build();
    }

    /**
     * 判断是否为当前主要阶段
     */
    private boolean isCurrentStage(String stageName) {
        // 根据当前时间或业务规则判断，当前阶段可以是"一选"
        return "一选".equals(stageName);
    }

    @Override
    public RestResult<StatWorkProgressGetVo> getWorkProgress(StatWorkProgressQueryVo queryVo) {
        // 角色类型不能为空
        String roleType = queryVo.getRoleType();
        if (!StringUtils.hasText(roleType)) {
            return RestResult.error("角色类型不能为空");
        }

        // 检查是否有数据或数据是否过期
        LambdaQueryWrapper<StatWorkProgress> checkWrapper = Wrappers.lambdaQuery();
        checkWrapper.eq(StatWorkProgress::getRoleType, roleType)
                .orderByDesc(StatWorkProgress::getUpdateTime)
                .last("LIMIT 1");

        List<StatWorkProgress> checkEntities = statWorkProgressService.selectList(checkWrapper);

        // 如果没有数据或数据过期，则刷新数据
        if (checkEntities.isEmpty() ||
                this.isDataExpired(checkEntities.get(0).getUpdateTime(), 30)) {
            log.info("工作进度统计数据过期或不存在，角色类型：{}，开始刷新数据", roleType);
            statWorkProgressService.refreshDataStatWorkProgress(roleType);
        }

        // 查询刷新后的数据
        LambdaQueryWrapper<StatWorkProgress> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(StatWorkProgress::getRoleType, roleType);

        // 计算默认查询范围：当月1号到当天
        LocalDate now = LocalDate.now();

        // 筛选当前年份和月份的数据
        wrapper.eq(StatWorkProgress::getStatYear, now.getYear())
               .eq(StatWorkProgress::getStatMonth, now.getMonthValue());

        wrapper.orderByDesc(StatWorkProgress::getUpdateTime);

        List<StatWorkProgress> entities = statWorkProgressService.selectList(wrapper);

        // 构建嵌套响应结构
        StatWorkProgressGetVo result = buildNestedWorkProgressStructure(entities, roleType);

        return RestResult.success(result);
    }

    /**
     * 构建工作进度嵌套数据结构
     */
    private StatWorkProgressGetVo buildNestedWorkProgressStructure(List<StatWorkProgress> entities,
                                                                    String roleType) {
        List<StatWorkProgressGetVo.ProgressItem> progressItems = new ArrayList<>();
        int totalPending = 0;
        int totalUrgent = 0;
        int totalDailyCompleted = 0;
        int totalMonthlyCompleted = 0;

        // 按角色类型分组处理数据
        Map<String, List<StatWorkProgress>> groupByPerson = entities.stream()
                .collect(Collectors.groupingBy(entity -> {
                    // 裁剪班组按班组分组，其他人按人员分组
                    if ("CUTTING_TEAM".equals(roleType)) {
                        return entity.getWorkTeamId();
                    } else {
                        return entity.getPersonId();
                    }
                }));

        for (Map.Entry<String, List<StatWorkProgress>> entry : groupByPerson.entrySet()) {
            String key = entry.getKey();
            List<StatWorkProgress> personEntities = entry.getValue();

            // 获取最新的一条记录
            StatWorkProgress latestEntity = personEntities.stream()
                    .max(Comparator.comparing(StatWorkProgress::getUpdateTime))
                    .orElse(null);

            if (latestEntity != null) {
                // 构建 ProgressItem
                StatWorkProgressGetVo.ProgressItem progressItem;

                if ("CUTTING_TEAM".equals(roleType)) {
                    // 裁剪班组使用 teamId/teamName
                    progressItem = StatWorkProgressGetVo.ProgressItem.builder()
                            .teamId(latestEntity.getWorkTeamId())
                            .teamName(latestEntity.getWorkTeamName())
                            .pendingCount(latestEntity.getPendingCount())
                            .urgentCount(latestEntity.getUrgentCount())
                            .dailyCompleted(latestEntity.getDailyCompleted())
                            .monthlyCompleted(latestEntity.getMonthlyCompleted())
                            .updateTime(latestEntity.getUpdateTime())
                            .build();
                } else {
                    // 其他角色使用 personId/personName
                    progressItem = StatWorkProgressGetVo.ProgressItem.builder()
                            .personId(latestEntity.getPersonId())
                            .personName(latestEntity.getPersonName())
                            .pendingCount(latestEntity.getPendingCount())
                            .urgentCount(latestEntity.getUrgentCount())
                            .dailyCompleted(latestEntity.getDailyCompleted())
                            .monthlyCompleted(latestEntity.getMonthlyCompleted())
                            .updateTime(latestEntity.getUpdateTime())
                            .build();
                }

                progressItems.add(progressItem);

                // 累加汇总字段
                if (latestEntity.getPendingCount() != null) {
                    totalPending += latestEntity.getPendingCount();
                }
                if (latestEntity.getUrgentCount() != null) {
                    totalUrgent += latestEntity.getUrgentCount();
                }
                if (latestEntity.getDailyCompleted() != null) {
                    totalDailyCompleted += latestEntity.getDailyCompleted();
                }
                if (latestEntity.getMonthlyCompleted() != null) {
                    totalMonthlyCompleted += latestEntity.getMonthlyCompleted();
                }
            }
        }

        // 构建最终返回对象
        return StatWorkProgressGetVo.builder()
                .roleType(roleType)
                .progressList(progressItems)
                .totalPending(totalPending)
                .totalUrgent(totalUrgent)
                .totalDailyCompleted(totalDailyCompleted)
                .totalMonthlyCompleted(totalMonthlyCompleted)
                .updateTime(LocalDateTime.now())
                .build();
    }

    @Override
    public RestResult<StatSewingProgressGetVo> getSewingProgress(StatSewingProgressQueryVo queryVo) {
        // 检查是否有数据或数据是否过期
        LambdaQueryWrapper<StatSewingProgress> checkWrapper = Wrappers.lambdaQuery();
        checkWrapper.orderByDesc(StatSewingProgress::getUpdateTime)
                .last("LIMIT 1");

        List<StatSewingProgress> checkEntities = statSewingProgressService.selectList(checkWrapper);

        // 如果没有数据或数据过期，则刷新数据
        if (checkEntities.isEmpty() ||
                this.isDataExpired(checkEntities.get(0).getUpdateTime(), 15)) {
            log.info("缝制进度统计数据过期或不存在，开始刷新数据");
            statSewingProgressService.refreshDataStatSewingProgress();
        }

        // 构建查询条件
        LambdaQueryWrapper<StatSewingProgress> wrapper = new LambdaQueryWrapper<>();

        // 统计日期筛选，默认当日
        LocalDate statDate = queryVo.getStatDate();
        if (statDate == null) {
            statDate = LocalDate.now();
        }
        wrapper.eq(StatSewingProgress::getStatDate, statDate);

        // 统计年份筛选
        if (queryVo.getStatYear() != null) {
            wrapper.eq(StatSewingProgress::getStatYear, queryVo.getStatYear());
        }

        // 统计月份筛选
        if (queryVo.getStatMonth() != null) {
            wrapper.eq(StatSewingProgress::getStatMonth, queryVo.getStatMonth());
        }

        // 按班组和更新时间降序
        wrapper.orderByAsc(StatSewingProgress::getWorkTeamId)
                .orderByDesc(StatSewingProgress::getUpdateTime);

        // 查询数据库
        List<StatSewingProgress> entities = statSewingProgressService.selectList(wrapper);

        // 按班组分组构建嵌套结构
        Map<String, StatSewingProgressGetVo.TeamData> teamDataMap = new LinkedHashMap<>();
        Integer totalDailyCompleted = 0;

        for (StatSewingProgress entity : entities) {
            String teamId = entity.getWorkTeamId();
            String teamName = entity.getWorkTeamName();

            // 获取或创建班组数据
            StatSewingProgressGetVo.TeamData teamData = teamDataMap.computeIfAbsent(teamId, k ->
                    StatSewingProgressGetVo.TeamData.builder()
                            .teamId(teamId)
                            .teamName(teamName)
                            .workers(new ArrayList<>())
                            .totalDailyCompleted(0)
                            .build()
            );

            // 创建车工数据
            StatSewingProgressGetVo.WorkerData workerData = StatSewingProgressGetVo.WorkerData.builder()
                    .teamId(teamId)
                    .teamName(teamName)
                    .personId(entity.getPersonId())
                    .personName(entity.getPersonName())
                    .dailyCompleted(entity.getDailyCompleted())
                    .updateTime(entity.getUpdateTime())
                    .build();

            teamData.getWorkers().add(workerData);

            // 累加班组日完成数
            if (entity.getDailyCompleted() != null) {
                teamData.setTotalDailyCompleted(teamData.getTotalDailyCompleted() + entity.getDailyCompleted());
                totalDailyCompleted += entity.getDailyCompleted();
            }
        }

        // 构建最终返回对象
        StatSewingProgressGetVo resultVo = StatSewingProgressGetVo.builder()
                .teamList(new ArrayList<>(teamDataMap.values()))
                .totalDailyCompleted(totalDailyCompleted)
                .build();

        return RestResult.success(resultVo);
    }

    @Override
    public RestResult<List<StatOrderStageProgressGetVo>> getOrderProgressPage(StatOrderStageProgressQueryVo queryVo) {
        // 检查是否有数据或数据是否过期
        LambdaQueryWrapper<StatOrderStageProgress> checkWrapper = Wrappers.lambdaQuery();
        checkWrapper.orderByDesc(StatOrderStageProgress::getUpdateTime)
                .last("LIMIT 1");

        List<StatOrderStageProgress> checkEntities = statOrderStageProgressService.selectList(checkWrapper);

        // 如果没有数据或数据过期，则刷新数据
        if (checkEntities.isEmpty() ||
                this.isDataExpired(checkEntities.get(0).getUpdateTime(), 10)) {
            log.info("订单进度数据过期或不存在，开始刷新数据");
            statOrderStageProgressService.refreshDataStatOrderStageProgress();
        }

        // 设置分页参数，默认第1页，每页20条
        int pageNum = queryVo.getIndex() != null ? queryVo.getIndex() : 1;
        int pageSize = queryVo.getSize() != null ? queryVo.getSize() : 20;
        PageHelper.startPage(pageNum, pageSize);

        LambdaQueryWrapper<StatOrderStageProgress> wrapper = new LambdaQueryWrapper<>();

        // 按更新时间降序
        wrapper.orderByDesc(StatOrderStageProgress::getUpdateTime);

        List<StatOrderStageProgress> entities = statOrderStageProgressService.selectList(wrapper);
        PageInfo<StatOrderStageProgress> pageInfo = statOrderStageProgressService.getPageInfo(entities);

        List<StatOrderStageProgressGetVo> result = StatOrderStageProgressMapper.INSTANCE.entityList2VoList(entities);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(result, page);
    }

    /**
     * 筛选和排序阶段数据
     * 限制最多6个阶段，根据标准阶段的包含情况采用不同的排序策略
     */
    private List<StatQuarterAnalysis> filterAndSortStages(List<StatQuarterAnalysis> quarterEntities) {
        if (CollUtil.isEmpty(quarterEntities)) {
            return new ArrayList<>();
        }


        List<String> standardStageCodes = List.of("一选", "二选", "销样", "封样");

        // 统计包含 standardStageCodes 的阶段
        List<StatQuarterAnalysis> standardStageEntities = new ArrayList<>();
        List<StatQuarterAnalysis> nonStandardStageEntities = new ArrayList<>();

        for (StatQuarterAnalysis entity : quarterEntities) {
            if (standardStageCodes.contains(entity.getStageName())) {
                standardStageEntities.add(entity);
            } else {
                nonStandardStageEntities.add(entity);
            }
        }

        // 按阶段分组，计算每个阶段的总记录数（completedCount）
        Map<String, Long> nonStandardStageTotalMap = nonStandardStageEntities.stream()
                .collect(Collectors.groupingBy(
                        entity -> entity.getStageCode(),
                        Collectors.counting()
                ));


        // 按照 standardStageCodes 的顺序排序
        standardStageEntities.sort(Comparator.comparingInt(entity -> {
            String stageName = entity.getStageName();
            int index = standardStageCodes.indexOf(stageName);
            return index >= 0 ? index : Integer.MAX_VALUE;
        }));

        // 按总记录数降序排序非标准阶段
        nonStandardStageEntities.sort((e1, e2) -> {
            Long total1 = nonStandardStageTotalMap.get(e1.getStageCode());
            Long total2 = nonStandardStageTotalMap.get(e2.getStageCode());
            return total2.compareTo(total1);
        });

        List<StatQuarterAnalysis> result = new ArrayList<>();

        // 策略1：完全包含 standardStageCodes（4个）
        if (standardStageEntities.size() == standardStageCodes.size()) {
            // 优先取4个标准阶段（已按standardStageCodes排序）
            result.addAll(standardStageEntities);
            // 再取记录数最多的2个非标准阶段
            result.addAll(nonStandardStageEntities.stream().limit(2).toList());
        }
        // 策略2：完全不包含 standardStageCodes
        else if (standardStageEntities.isEmpty()) {
            // 按阶段分组，计算每个阶段的记录条数
            Map<String, Long> allStageTotalMap = quarterEntities.stream()
                    .collect(Collectors.groupingBy(
                            entity -> entity.getStageCode(),
                            Collectors.counting()
                    ));

            // 按记录条数降序排序，取前4个
            List<String> topStages = allStageTotalMap.entrySet().stream()
                    .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                    .limit(4)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            // 按排序后的阶段顺序添加数据
            for (String stageCode : topStages) {
                quarterEntities.stream()
                        .filter(entity -> stageCode.equals(entity.getStageCode()))
                        .findFirst()
                        .ifPresent(result::add);
            }
        }
        // 策略3：部分包含 standardStageCodes
        else {
            // 先取所有包含的标准阶段（保持standardStageCodes顺序）
            result.addAll(standardStageEntities);
            // 再按记录数排序补齐到最多6个
            int remainingSlots = 6 - result.size();
            if (remainingSlots > 0) {
                result.addAll(nonStandardStageEntities.stream()
                        .limit(remainingSlots)
                        .toList());
            }
        }

        // 最终限制不超过6个
        return result.stream().limit(6).toList();
    }

    private boolean isDataExpired(LocalDateTime updateTime, int intervalMinutes) {
        if (updateTime == null) {
            return true; // 无数据视为过期
        }

        LocalDateTime expireTime = LocalDateTime.now().minusMinutes(intervalMinutes);
        return updateTime.isBefore(expireTime);
    }
}
