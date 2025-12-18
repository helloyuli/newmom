package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.enums.pdm.WorkTeamType;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.cnatii.mom.pdm.dao.SeamingReportDao;
import com.cnatii.mom.pdm.dao.StatSewingProgressDao;
import com.cnatii.mom.pdm.entity.SeamingReport;
import com.cnatii.mom.pdm.entity.StatSewingProgress;
import com.cnatii.mom.pdm.service.StatSewingProgressService;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * <p>
 * 缝制进度中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Slf4j
@Service
public class StatSewingProgressServiceImpl implements StatSewingProgressService {

    private final StatSewingProgressDao statSewingProgressDao;
    private final WorkTeamService workTeamService;
    private final SeamingReportDao seamingReportDao;

    @Resource
    private RedissonClient redissonClient;

    @Autowired
    public StatSewingProgressServiceImpl(StatSewingProgressDao statSewingProgressDao,
                                         WorkTeamService workTeamService,
                                         SeamingReportDao seamingReportDao) {
        this.statSewingProgressDao = statSewingProgressDao;
        this.workTeamService = workTeamService;
        this.seamingReportDao = seamingReportDao;
    }

    @Override
    public List<StatSewingProgress> selectList(LambdaQueryWrapper<StatSewingProgress> wrapper) {
        return statSewingProgressDao.selectList(wrapper);
    }

    @Override
    public void refreshDataStatSewingProgress() {
        String lockKey = "lock:pdm:sewingProgress:refresh";
        RLock lock = redissonClient.getLock(lockKey);

        try {
            // 尝试获取锁：等待5秒，锁60秒自动释放
            boolean locked = lock.tryLock(5, 60, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取缝制进度统计数据刷新锁失败，跳过本次刷新");
                return;
            }

            log.info("获取锁成功，开始刷新缝制进度统计数据");
            LocalDateTime now = LocalDateTime.now();

            try {
                // 1. 获取所有缝制班组列表
                List<WorkTeamViewDto> sewingTeams = getSewingTeams();
                log.info("查询到缝制班组数量：{}", sewingTeams.size());

                // 2. 获取当前日期信息
                LocalDate today = now.toLocalDate();

                // 计算该班组车工的当日完成数量
                Map<String, Integer> workerCompletedMap = calculateWorkerDailyCompleted(today);

                // 3. 遍历每个班组，统计数据
                for (WorkTeamViewDto team : sewingTeams) {
                    try {
                        // 4. 保存统计数据
                        saveOrUpdateSewingProgress(team, today, workerCompletedMap, now);

                        log.debug("班组 [{}] 统计完成，处理车工数量：{}", team.getTeamName(), workerCompletedMap.size());
                    } catch (Exception e) {
                        log.error("处理班组 [{}] 数据时发生错误", team.getTeamName(), e);
                        // 继续处理其他班组
                    }
                }

                log.info("缝制进度统计数据刷新完成");
            } catch (Exception e) {
                log.error("刷新缝制进度数据时发生异常", e);
                throw new RuntimeException("刷新缝制进度数据失败", e);
            }
        } catch (InterruptedException e) {
            log.error("获取缝制进度统计数据分布式锁被中断", e);
            Thread.currentThread().interrupt();
        } finally {
            // 确保锁被正确释放
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.info("释放缝制进度统计数据刷新锁");
            }
        }
    }

    /**
     * 获取所有缝制班组列表
     * <p>
     * 从 WorkTeam 表查询班组类型为"缝制"的班组信息
     * 注意：具体的班组类型筛选逻辑需要根据实际业务确定
     *
     * @return 缝制班组列表，包含班组ID、名称等信息
     */
    private List<WorkTeamViewDto> getSewingTeams() {
        // 查询班组类型为"缝制"的班组
        // 注意：具体的班组类型值需要根据实际业务确定，这里使用"缝制"作为示例
        WorkTeamQueryDto queryDto = WorkTeamQueryDto.builder()
                .teamType(WorkTeamType.SEWING.getCode().toString())
                .build();

        List<WorkTeamGetVo> teamVos = workTeamService.queryList(queryDto);
        if (CollUtil.isEmpty(teamVos)) {
            return new ArrayList<>();
        }

        // 这里假设班组类型包含"缝制"字样
        return teamVos.stream()
                .map(vo -> WorkTeamViewDto.builder()
                        .id(vo.getId())
                        .teamNo(vo.getTeamNo())
                        .teamName(vo.getTeamName())
                        .teamType(vo.getTeamType())
                        .teamTypeName(vo.getTeamTypeName())
                        .build())
                .collect(Collectors.toList());
    }

    /**
     * 计算车工当日完成数量
     * <p>
     * 从缝制报工表查询指定班组在指定日期的报工记录，
     * 按车工（person_id）分组统计完成数量
     * <p>
     * 注意：当前实现基于 SeamingReport 实体结构，
     * 如果实际业务需要通过其他表关联获取班组信息，
     * 需要根据实际数据模型调整实现
     *
     * @param today  统计日期
     * @return 车工ID到当日完成数量的映射
     */
    private Map<String, Integer> calculateWorkerDailyCompleted(LocalDate today) {
        // 查询该班组当日的缝制报工记录
        LambdaQueryWrapper<SeamingReport> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SeamingReport::getDelFlag, false) // 排除已删除的记录
                .eq(SeamingReport::getReportStatus, (byte) 1) // 只统计审核通过的记录
                .ge(SeamingReport::getUpdateTime, today.atStartOfDay()) // 当天0点之后
                .lt(SeamingReport::getUpdateTime, today.plusDays(1).atStartOfDay()); // 次天0点之前

        List<SeamingReport> reports = seamingReportDao.selectList(wrapper);

        // 按车工分组统计完成数量
        // 注意：这里需要根据实际的报工表字段来确定如何获取车工信息和班组信息
        // 假设报工表中有workTeamId和personId字段
        Map<String, Integer> completedMap = new HashMap<>();

        for (SeamingReport report : reports) {
            // 这里需要根据实际的缝制报工表结构来实现
            String personId = report.getReportPersonId();

            if (!StringUtils.hasText(personId)) {
                continue; // 跳过没有人员信息的记录
            }

            // 使用personId作为key，如果需要可以根据实际情况调整
            String key = personId;
            completedMap.merge(key, report.getReportNum() != null ? report.getReportNum() : 0, Integer::sum);
        }

        return completedMap;
    }

    /**
     * 保存或更新缝制进度统计数据
     * <p>
     * 使用联合索引 (tenant_id, work_team_id, person_id, stat_date) 保证幂等性
     * 如果不存在记录则插入新记录，否则更新现有记录
     *
     * @param team               班组信息
     * @param statDate           统计日期
     * @param workerCompletedMap 车工完成数量映射（key=车工ID，value=完成数量）
     * @param now                当前时间
     */
    private void saveOrUpdateSewingProgress(WorkTeamViewDto team, LocalDate statDate,
                                            Map<String, Integer> workerCompletedMap,
                                            LocalDateTime now) {
        // 为每个车工保存或更新统计数据
        for (Map.Entry<String, Integer> entry : workerCompletedMap.entrySet()) {
            String personKey = entry.getKey();
            Integer dailyCompleted = entry.getValue();

            // 解析personKey获取personId和personName
            // 这里需要根据calculateWorkerDailyCompleted方法的实现来调整
            String personId = personKey;
            String personName = personKey; // 如果需要从其他地方获取personName，需要调整calculateWorkerDailyCompleted方法

            // 检查是否已存在该车工当天的数据
            LambdaQueryWrapper<StatSewingProgress> wrapper = new LambdaQueryWrapper<StatSewingProgress>()
                    .eq(StatSewingProgress::getWorkTeamId, team.getId())
                    .eq(StatSewingProgress::getPersonId, personId)
                    .eq(StatSewingProgress::getStatDate, statDate);

            List<StatSewingProgress> existingList = statSewingProgressDao.selectList(wrapper);

            StatSewingProgress progress;
            if (existingList.isEmpty()) {
                // 创建新记录
                progress = StatSewingProgress.builder()
                        .id(IdUtil.getSnowflakeNextIdStr())
                        .statDate(statDate)
                        .statYear(statDate.getYear())
                        .statMonth(statDate.getMonthValue())
                        .statDay(statDate.getDayOfMonth())
                        .workTeamId(team.getId())
                        .workTeamName(team.getTeamName())
                        .personId(personId)
                        .personName(personName)
                        .dailyCompleted(dailyCompleted)
                        .build();
            } else {
                // 更新现有记录
                progress = existingList.get(0);
                progress.setDailyCompleted(dailyCompleted);
            }

            VOUtil.fillCreateSpecial(progress);

            if (existingList.isEmpty()) {
                progress.setCreateTime(now);
                statSewingProgressDao.insert(progress);
            } else {
                statSewingProgressDao.updateById(progress);
            }
        }
    }

}
