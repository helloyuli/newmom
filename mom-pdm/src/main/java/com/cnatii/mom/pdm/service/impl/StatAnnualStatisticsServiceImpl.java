package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityMeasureBiz;
import com.cnatii.mom.pdm.biz.StatAnnualStatisticsBiz;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasure;
import com.cnatii.mom.pdm.entity.StatAnnualStatistics;
import com.cnatii.mom.pdm.service.StatAnnualStatisticsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.tuple.Pair;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * <p>
 * 研发年度统计中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Slf4j
@Service
public class StatAnnualStatisticsServiceImpl implements StatAnnualStatisticsService {

    @Resource
    private StatAnnualStatisticsBiz statAnnualStatisticsBiz;
    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;
    @Resource
    private ModelSamplingTaskQualityMeasureBiz modelSamplingTaskQualityMeasureBiz;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private RedissonClient redissonClient;


    @Override
    public StatAnnualStatistics getLatestStatistics(Integer year) {
        LambdaQueryWrapper<StatAnnualStatistics> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(StatAnnualStatistics::getStatYear, year)
                .orderByDesc(StatAnnualStatistics::getUpdateTime)
                .last("LIMIT 1");

        List<StatAnnualStatistics> entities = statAnnualStatisticsBiz.list(wrapper);
        return CollUtil.isNotEmpty(entities) ? entities.get(0) : null;
    }

    @Override
    public StatAnnualStatistics refreshDataStatAnnualStatistics(Integer year) {
        String lockKey = "lock:pdm:annualStatistics:" + year;
        RLock lock = redissonClient.getLock(lockKey);

        try {
            // 尝试获取锁：等待5秒，锁60秒自动释放
            boolean locked = lock.tryLock(5, 60, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取{}年度统计数据刷新锁失败，跳过本次刷新", year);
                return null;
            }

            log.info("获取锁成功，开始刷新{}年度统计数据", year);

            // 查询当年所有开发订单进行汇总
            StatAnnualStatistics statistics = buildStatisticsFromBusinessData(year);

            // 保存或更新统计数据
            LambdaQueryWrapper<StatAnnualStatistics> wrapper = Wrappers.lambdaQuery();
            wrapper.eq(StatAnnualStatistics::getStatYear, year);

            StatAnnualStatistics existing = statAnnualStatisticsBiz.getOne(wrapper);
            if (existing != null) {
                statistics.setId(existing.getId());
                statistics.setTenantId(existing.getTenantId());
                statAnnualStatisticsBiz.updateById(statistics);
            } else {
                statAnnualStatisticsBiz.save(statistics);
            }

            log.info("{}年度统计数据刷新完成", year);
            return statistics;
        } catch (InterruptedException e) {
            log.error("获取{}年度统计数据分布式锁被中断", year, e);
            Thread.currentThread().interrupt();
            return null;
        } finally {
            // 确保锁被正确释放
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.info("释放{}年度统计数据刷新锁", year);
            }
        }
    }


    /**
     * 根据业务数据构建年度统计实体
     *
     * @param year 统计年份
     * @return 统计实体
     */
    private StatAnnualStatistics buildStatisticsFromBusinessData(Integer year) {
        StatAnnualStatistics statistics = new StatAnnualStatistics();
        statistics.setStatYear(year);
        statistics.setStatDate(LocalDate.now());

        try {
            // 计算累计打样款式数
            int samplingStyleCount = calculateSamplingStyleCount(year);
            statistics.setSamplingStyleCount(samplingStyleCount);

            // 计算累计打样订单数
            Pair<Integer, Integer> samplingOrderCountPair = calculateSamplingOrderCount(year);
            int samplingOrderCount = samplingOrderCountPair.getLeft();
            int orderSampleCount = samplingOrderCountPair.getRight();
            statistics.setSamplingOrderCount(samplingOrderCount);
            statistics.setOrderSampleCount(orderSampleCount);

            // 计算累计完成样衣数
            int completedSampleCount = calculateCompletedSampleCount(year);
            statistics.setCompletedSampleCount(completedSampleCount);

            log.info("{}年度统计数据汇总完成，打样款式数：{}，打样订单数：{}，下单样衣数：{}，完成样衣数：{}",
                    year, samplingStyleCount, samplingOrderCount, orderSampleCount, completedSampleCount);
        } catch (Exception e) {
            log.error("查询{}年度业务数据汇总失败", year, e);
            // 发生异常时设置默认值
            statistics.setSamplingOrderCount(0);
            statistics.setSamplingStyleCount(0);
            statistics.setOrderSampleCount(0);
            statistics.setCompletedSampleCount(0);
        }

        VOUtil.fillCreateSpecial(statistics);

        return statistics;
    }

    /**
     * 计算累计打样订单数
     * <p>
     * 查询当年创建的开发订单，排除中止状态的数据，通过批量查询 ModelDetailSize 表累加样衣总数
     * </p>
     *
     * @param year 统计年份
     * @return 累计打样订单数
     */
    private Pair<Integer, Integer> calculateSamplingOrderCount(Integer year) {
        // 构建查询条件：查询当年创建的开发订单
        ModelSamplingTaskQueryDto queryDto = new ModelSamplingTaskQueryDto();
        // 设置年份范围：当年1月1日 00:00:00 到当年12月31日 23:59:59
        queryDto.setStartCreateTime(LocalDateTime.of(year, 1, 1, 0, 0, 0));
        queryDto.setEndCreateTime(LocalDateTime.of(year, 12, 31, 23, 59, 59));

        // 查询符合条件的打样任务列表
        List<ModelSamplingTaskViewDto> taskList = modelSamplingTaskBiz.queryProgressTrackingList(queryDto);

        if (CollUtil.isEmpty(taskList)) {
            log.info("{}年度无打样订单数据", year);
            return Pair.of(0, 0);
        }

        // 过滤掉开发订单状态为"中止"（code=3）的数据，并提取任务ID列表
        List<String> validTaskIds = taskList.stream()
                .filter(task -> task.getDevelopOrderStatus() == null || task.getDevelopOrderStatus() != 3)
                .map(ModelSamplingTaskViewDto::getId)
                .toList();

        if (CollUtil.isEmpty(validTaskIds)) {
            log.info("{}年度无有效打样订单数据（均被中止）", year);
            return Pair.of(0, taskList.size());
        }

        // 批量查询所有有效任务的 ModelDetailSize 数据（参考 ModelSamplingTaskServiceImpl.initListResult 实现）
        ModelDetailSizeQueryDto batchQueryDto = ModelDetailSizeQueryDto.builder()
                .sampleingTaskIdList(validTaskIds)
                .build();

        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(batchQueryDto);

        // 按任务ID分组聚合样衣数量
        Map<String, Integer> taskIdAndTotalNumMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelDetailSizes)) {
            taskIdAndTotalNumMap = modelDetailSizes.stream()
                    .filter(size -> size.getSampleingTaskId() != null && size.getQuantity() != null)
                    .collect(Collectors.groupingBy(
                            ModelDetailSize::getSampleingTaskId,
                            Collectors.summingInt(ModelDetailSize::getQuantity)));
        }

        // 累加所有有效任务的样衣数量
        int samplingOrderCount = taskIdAndTotalNumMap.values().stream()
                .mapToInt(Integer::intValue)
                .sum();

        int orderSampleCount = taskList.size();

        log.info("{}年度累计打样订单数统计完成，共查询到{}条记录（其中{}条有效），汇总数量：{}",
                year, taskList.size(), validTaskIds.size(), samplingOrderCount);
        return Pair.of(samplingOrderCount, orderSampleCount);
    }

    /**
     * 计算累计打样款式数
     * <p>
     * 查询当年创建的"开发管理阶段"(memo=1)的款式数量
     * </p>
     *
     * @param year 统计年份
     * @return 累计打样款式数
     */
    private int calculateSamplingStyleCount(Integer year) {
        // 获取开发管理阶段的字典code列表（memo=1）
        List<String> developmentStageCodes = getDevelopmentStageCodes();
        if (CollUtil.isEmpty(developmentStageCodes)) {
            log.warn("未找到开发管理阶段的字典配置（memo=1），打样款式数统计为0");
            return 0;
        }

        // 构建查询条件
        ModelQueryDto queryDto = ModelQueryDto.builder()
                .index(1)
                .size(1)
                // 设置年份范围：当年1月1日 00:00:00 到当年12月31日 23:59:59
                .startCreateTime(LocalDateTime.of(year, 1, 1, 0, 0, 0))
                .endCreateTime(LocalDateTime.of(year, 12, 31, 23, 59, 59))
                // 设置开发管理阶段过滤条件
                .stageDictionaryDetailCodeList(developmentStageCodes)
                .build();

        // 调用远程接口查询分页数据，获取总记录数
        PageInfo<ModelViewDto> pageInfo = productModelClient.page(TenantEnum.TONGAN.getCode(), queryDto);
        if (pageInfo == null) {
            log.warn("{}年度打样款式数查询返回空结果", year);
            return 0;
        }

        long total = pageInfo.getTotal();
        log.info("{}年度累计打样款式数统计完成，款式数量：{}", year, total);
        return (int) total;
    }

    /**
     * 获取开发管理阶段的字典code列表
     * <p>
     * 查询 DEVELOPMENT_PHASE 字典中 memo=1 的阶段code
     * </p>
     *
     * @return 开发管理阶段code列表
     */
    private List<String> getDevelopmentStageCodes() {
        DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .memo("1")
                .build();

        List<DataDictionaryDetailViewDto> detailList = dataDictionaryDetailClient.queryList(TenantEnum.TONGAN.getCode(), queryDto);
        if (CollUtil.isEmpty(detailList)) {
            return Collections.emptyList();
        }

        return detailList.stream()
                .map(DataDictionaryDetailViewDto::getDictCode)
                .distinct()
                .toList();
    }

    /**
     * 计算累计完成样衣数
     * <p>
     * 查询当年创建的开发订单中，已完成质检报工的样衣数量
     * 排除状态为"中止"（developOrderStatus=3）的开发订单数据
     * </p>
     *
     * @param year 统计年份
     * @return 累计完成样衣数
     */
    private int calculateCompletedSampleCount(Integer year) {
        // 构建查询条件：查询当年创建的开发订单
        ModelSamplingTaskQueryDto queryDto = new ModelSamplingTaskQueryDto();
        // 设置年份范围：当年1月1日 00:00:00 到当年12月31日 23:59:59
        queryDto.setStartCreateTime(LocalDateTime.of(year, 1, 1, 0, 0, 0));
        queryDto.setEndCreateTime(LocalDateTime.of(year, 12, 31, 23, 59, 59));

        // 查询符合条件的打样任务列表（排除中止状态）
        List<ModelSamplingTaskViewDto> taskList = modelSamplingTaskBiz.queryProgressTrackingList(queryDto);

        if (CollUtil.isEmpty(taskList)) {
            log.info("{}年度无开发订单数据，完成样衣数统计为0", year);
            return 0;
        }

        // 过滤掉开发订单状态为"中止"（code=3）的数据
        List<String> validTaskIds = taskList.stream()
                .filter(task -> task.getDevelopOrderStatus() == null || task.getDevelopOrderStatus() != 3)
                .map(ModelSamplingTaskViewDto::getId)
                .toList();

        if (CollUtil.isEmpty(validTaskIds)) {
            log.info("{}年度无有效开发订单数据，完成样衣数统计为0", year);
            return 0;
        }

        // 批量查询所有有效开发订单下的质检报工记录（性能优化）
        ModelSamplingTaskQualityMeasureQueryDto batchQueryDto = new ModelSamplingTaskQualityMeasureQueryDto();
        // 使用批量查询替代循环单条查询，解决 N+1 查询问题
        batchQueryDto.setSampleingTaskIdList(validTaskIds);

        List<ModelSamplingTaskQualityMeasure> allQualityMeasures = modelSamplingTaskQualityMeasureBiz.queryList(batchQueryDto);

        // 内存中聚合统计：筛选有质检报工人ID的记录并按任务ID分组计数
        int completedSampleCount = 0;
        if (CollUtil.isNotEmpty(allQualityMeasures)) {
            completedSampleCount = allQualityMeasures.stream()
                    .filter(measure -> measure.getQualityReportPersonId() != null &&
                            !measure.getQualityReportPersonId().trim().isEmpty())
                    .collect(Collectors.groupingBy(
                            ModelSamplingTaskQualityMeasure::getSampleingTaskId,
                            Collectors.counting()))
                    .values().stream()
                    .mapToInt(Long::intValue)
                    .sum();
        }

        log.info("{}年度累计完成样衣数统计完成，共查询到{}个有效任务，汇总数量：{}",
                year, validTaskIds.size(), completedSampleCount);
        return completedSampleCount;
    }
}
