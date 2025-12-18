package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.dao.StatQuarterAnalysisDao;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.StatQuarterAnalysis;
import com.cnatii.mom.pdm.service.StatQuarterAnalysisService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.IsoFields;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * <p>
 * 季度数据分析中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Slf4j
@Service
public class StatQuarterAnalysisServiceImpl implements StatQuarterAnalysisService {

    @Resource
    private StatQuarterAnalysisDao statQuarterAnalysisDao;
    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private RedissonClient redissonClient;

    @Override
    public List<String> getCurrYearQuarterList() {
        List<String> quarterList = new ArrayList<>();
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int quarter = now.get(IsoFields.QUARTER_OF_YEAR);

        for (int i = 1; i <= quarter; i++) {
            quarterList.add((year % 100) + "Q" + i);
        }

        return quarterList;
    }

    @Override
    public List<StatQuarterAnalysis> selectList(LambdaQueryWrapper<StatQuarterAnalysis> wrapper) {
        return statQuarterAnalysisDao.selectList(wrapper);
    }

    @Override
    public List<StatQuarterAnalysis> refreshDataStatQuarterAnalysis() {
        String lockKey = "lock:pdm:quarterAnalysis:refresh";
        RLock lock = redissonClient.getLock(lockKey);

        try {
            // 尝试获取锁：等待5秒，锁60秒自动释放
            boolean locked = lock.tryLock(5, 60, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取季度统计数据刷新锁失败，跳过本次刷新");
                return Collections.emptyList();
            }

            log.info("获取锁成功，开始刷新季度统计数据");

            // 查询近半年内的所有开发订单进行汇总
            List<StatQuarterAnalysis> statisticsList = buildStatisticsFromBusinessData();

            // 清空现有数据（根据需要可改为增量更新）
            LambdaQueryWrapper<StatQuarterAnalysis> deleteWrapper = Wrappers.lambdaQuery();
            statQuarterAnalysisDao.delete(deleteWrapper);

            // 批量插入新数据
            if (CollUtil.isNotEmpty(statisticsList)) {
                statisticsList.forEach(stat -> {
                    stat.setCreateTime(LocalDateTime.now());
                    stat.setUpdateTime(LocalDateTime.now());
                    statQuarterAnalysisDao.insert(stat);
                });
            }

            log.info("季度统计数据刷新完成，共刷新{}条记录", statisticsList.size());
            return statisticsList;
        } catch (InterruptedException e) {
            log.error("获取季度统计数据分布式锁被中断", e);
            Thread.currentThread().interrupt();
            return Collections.emptyList();
        } finally {
            // 确保锁被正确释放
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.info("释放季度统计数据刷新锁");
            }
        }
    }


    /**
     * 根据业务数据构建季度统计实体列表
     *
     * @return 统计实体列表
     */
    private List<StatQuarterAnalysis> buildStatisticsFromBusinessData() {
        // 计算近半年的日期范围
        LocalDateTime endTime = LocalDateTime.now();
        LocalDateTime startTime = endTime.minusMonths(6);

        // 查询近半年内的所有开发订单
        ModelSamplingTaskQueryDto queryDto = new ModelSamplingTaskQueryDto();
        queryDto.setStartCreateTime(startTime);
        queryDto.setEndCreateTime(endTime);
        queryDto.setStageDictionaryDetailCodeList(this.getCurrYearQuarterList());

        List<ModelSamplingTaskViewDto> taskList = modelSamplingTaskBiz.queryProgressTrackingList(queryDto);

        if (CollUtil.isEmpty(taskList)) {
            log.info("近半年内无开发订单数据");
            return Collections.emptyList();
        }

        // 获取字典名称映射
        Map<String, String> quarterDictMap = getDictionaryDetailMap(SelectDataSource.QUARTER.getCode());
        Map<String, String> stageDictMap = getDictionaryDetailMap(SelectDataSource.DEVELOPMENT_PHASE.getCode());

        // 提取任务ID列表（使用 sampleingTaskId 关联 ModelDetailSize 表）
        List<String> taskIds = taskList.stream()
                .map(ModelSamplingTaskViewDto::getId)
                .filter(Objects::nonNull)
                .toList();

        // 批量查询所有任务的 ModelDetailSize 数据
        Map<String, Integer> taskIdAndTotalNumMap = new HashMap<>();
        if (CollUtil.isNotEmpty(taskIds)) {
            ModelDetailSizeQueryDto batchQueryDto = ModelDetailSizeQueryDto.builder()
                    .sampleingTaskIdList(taskIds)
                    .build();

            List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(batchQueryDto);

            // 按任务ID分组聚合样衣数量（与 StatAnnualStatisticsServiceImpl#calculateSamplingOrderCount 逻辑一致）
            if (CollUtil.isNotEmpty(modelDetailSizes)) {
                taskIdAndTotalNumMap = modelDetailSizes.stream()
                        .filter(size -> size.getSampleingTaskId() != null && size.getQuantity() != null)
                        .collect(Collectors.groupingBy(
                                ModelDetailSize::getSampleingTaskId,
                                Collectors.summingInt(ModelDetailSize::getQuantity)));
            }
        }

        // 按季度和阶段分组统计
        Map<String, Map<String, Integer>> quarterStagePlanCountMap = new HashMap<>();
        Map<String, Map<String, Integer>> quarterStageCompletedCountMap = new HashMap<>();

        // 处理开发订单数据（计划数和完成数）
        for (ModelSamplingTaskViewDto task : taskList) {
            String quarterCode = task.getQuarterDictionaryDetailCode();  // 季度编码
            String stageCode = task.getStageDictionaryDetailCode();      // 阶段编码
            String taskId = task.getId();  // 统一使用 getId()，与第106行保持一致

            if (quarterCode == null || stageCode == null) {
                continue;
            }

            String stageName = stageDictMap.get(stageCode);
            if ("技转".equals(stageName)) {
                // 产品要求 跳过技转阶段
                continue;
            }

            // 统计计划数（样衣总数，与 StatAnnualStatisticsServiceImpl#calculateSamplingOrderCount 中的 samplingOrderCount 逻辑一致）
            Integer totalQuantity = taskIdAndTotalNumMap.getOrDefault(taskId, 0);
            quarterStagePlanCountMap
                    .computeIfAbsent(quarterCode, k -> new HashMap<>())
                    .merge(stageCode, totalQuantity, Integer::sum);

            // 统计完成数（样衣报工数 = 缝制任务数，产品确认的业务逻辑）
            quarterStageCompletedCountMap
                    .computeIfAbsent(quarterCode, k -> new HashMap<>())
                    .merge(stageCode, 1, Integer::sum);
        }

        // 构建StatQuarterAnalysis实体列表
        List<StatQuarterAnalysis> statisticsList = new ArrayList<>();
        LocalDate statDate = LocalDate.now();

        for (Map.Entry<String, Map<String, Integer>> quarterEntry : quarterStagePlanCountMap.entrySet()) {
            String quarterCode = quarterEntry.getKey();
            String quarterName = quarterDictMap.getOrDefault(quarterCode, quarterCode);
            Map<String, Integer> stagePlanMap = quarterEntry.getValue();
            Map<String, Integer> stageCompletedMap = quarterStageCompletedCountMap.getOrDefault(quarterCode, new HashMap<>());

            for (Map.Entry<String, Integer> stageEntry : stagePlanMap.entrySet()) {
                String stageCode = stageEntry.getKey();  // 阶段编码
                String stageName = stageDictMap.getOrDefault(stageCode, stageCode);  // 阶段名称
                Integer planCount = stageEntry.getValue();
                Integer completedCount = stageCompletedMap.getOrDefault(stageCode, 0);
                if (StrUtil.isBlank(quarterCode) || StrUtil.isBlank(stageCode)) {
                    continue;
                }

                StatQuarterAnalysis stat = new StatQuarterAnalysis();
                stat.setStatDate(statDate);
                stat.setQuarterCode(quarterCode);   // 季度编码
                stat.setQuarterName(quarterName);   // 季度名称（通过字典接口获取）
                stat.setStageCode(stageCode);       // 阶段编码
                stat.setStageName(stageName);       // 阶段名称（通过字典接口获取）
                stat.setPlanCount(planCount);
                stat.setCompletedCount(completedCount);

                // 计算进度百分比
                if (planCount > 0) {
                    BigDecimal progressRate = BigDecimal.valueOf(completedCount)
                            .divide(BigDecimal.valueOf(planCount), 2, RoundingMode.HALF_UP)
                            .multiply(BigDecimal.valueOf(100));
                    stat.setProgressRate(progressRate);
                } else {
                    stat.setProgressRate(BigDecimal.ZERO);
                }

                statisticsList.add(stat);
            }
        }

        VOUtil.fillCreateListSpecial(statisticsList);

        log.info("季度统计数据汇总完成，共汇总{}条记录", statisticsList.size());
        return statisticsList;
    }

    /**
     * 获取字典详情映射表（编码 -> 名称）
     *
     * @param dictionaryCode 字典编码
     * @return 字典详情映射表
     */
    private Map<String, String> getDictionaryDetailMap(String dictionaryCode) {
        DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(dictionaryCode)
                .build();

        List<DataDictionaryDetailViewDto> detailList = dataDictionaryDetailClient.queryList(TenantEnum.TONGAN.getCode(), queryDto);
        if (CollUtil.isEmpty(detailList)) {
            return Collections.emptyMap();
        }

        return detailList.stream()
                .collect(Collectors.toMap(
                        DataDictionaryDetailViewDto::getDictCode,
                        DataDictionaryDetailViewDto::getDictName
                ));
    }
}
