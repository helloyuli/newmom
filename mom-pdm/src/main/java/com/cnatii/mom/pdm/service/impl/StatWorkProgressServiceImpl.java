package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import com.alibaba.nacos.client.naming.utils.CollectionUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.pdm.WorkTeamType;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.pdm.dao.StatWorkProgressDao;
import com.cnatii.mom.pdm.entity.StatWorkProgress;
import com.cnatii.mom.pdm.entity.WorkTeam;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.service.StatWorkProgressService;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskProocessGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * <p>
 * 工作进度统计中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Slf4j
@Service
public class StatWorkProgressServiceImpl implements StatWorkProgressService {

    private final StatWorkProgressDao statWorkProgressDao;

    @Resource
    private RedissonClient redissonClient;

    @Autowired
    private ModelSamplingTaskProocessService modelSamplingTaskProocessService;

    @Autowired
    private WorkTeamService workTeamService;

    @Autowired
    private AccountUserClient accountUserClient;

    @Autowired
    public StatWorkProgressServiceImpl(StatWorkProgressDao statWorkProgressDao) {
        this.statWorkProgressDao = statWorkProgressDao;
    }

    @Override
    public List<StatWorkProgress> selectList(LambdaQueryWrapper<StatWorkProgress> wrapper) {
        return statWorkProgressDao.selectList(wrapper);
    }

    @Override
    public void refreshDataStatWorkProgress(String roleType) {
        String lockKey = "lock:pdm:workProgress:" + roleType;
        RLock lock = redissonClient.getLock(lockKey);

        try {
            // 尝试获取锁：等待5秒，锁60秒自动释放
            boolean locked = lock.tryLock(5, 60, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取工作进度统计数据刷新锁失败，角色类型：{}，跳过本次刷新", roleType);
                return;
            }

            log.info("获取锁成功，开始刷新工作进度统计数据，角色类型：{}", roleType);
            LocalDateTime now = LocalDateTime.now();

            // 根据角色类型执行不同的刷新逻辑
            switch (roleType) {
                case "CUTTING_TEAM":
                    refreshCuttingTeamData(now);
                    break;
                case "MERCHANDISER":
                    refreshMerchandiserData(now);
                    break;
                case "PATTERN_MASTER":
                    refreshPatternMasterData(now);
                    break;
                case "MARKER_MASTER":
                    refreshMarkerMasterData(now);
                    break;
                default:
                    throw new IllegalArgumentException("不支持的角色类型：" + roleType);
            }

            log.info("工作进度统计数据刷新完成，角色类型：{}", roleType);
        } catch (InterruptedException e) {
            log.error("获取工作进度统计数据分布式锁被中断，角色类型：{}", roleType, e);
            Thread.currentThread().interrupt();
        } finally {
            // 确保锁被正确释放
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.info("释放工作进度统计数据刷新锁，角色类型：{}", roleType);
            }
        }
    }

    /**
     * 刷新裁剪班组数据
     */
    private void refreshCuttingTeamData(LocalDateTime now) {
        log.info("开始刷新裁剪班组工作进度数据");

        try {
            // 1. 获取所有研发裁剪班组
            List<WorkTeam> cuttingTeams = getCuttingTeams();
            log.info("查询到裁剪班组数量：{}", cuttingTeams.size());

            // 2. 获取当前日期信息
            LocalDate today = now.toLocalDate();
            LocalDate threeDaysLater = today.plusDays(3);
            LocalDate monthStart = today.withDayOfMonth(1);

            // 3. 遍历每个班组，统计数据
            for (WorkTeam team : cuttingTeams) {
                try {
                    // 统计各项数据
                    Integer pendingCount = calculatePendingCount(team.getId(), today);
                    Integer urgentCount = calculateUrgentCount(team.getId(), today, threeDaysLater);
                    Integer dailyCompleted = calculateDailyCompleted(team.getId(), today);
                    Integer monthlyCompleted = calculateMonthlyCompleted(team.getId(), monthStart, today);

                    // 4. 保存或更新统计数据
                    saveOrUpdateWorkProgress(team, today, pendingCount, urgentCount,
                            dailyCompleted, monthlyCompleted, now);

                    log.debug("班组 [{}] 统计完成：待完成={}, 临期={}, 日完成={}, 月累计={}",
                            team.getTeamName(), pendingCount, urgentCount, dailyCompleted, monthlyCompleted);
                } catch (Exception e) {
                    log.error("处理班组 [{}] 数据时发生错误", team.getTeamName(), e);
                    // 继续处理其他班组
                }
            }

            log.info("裁剪班组工作进度数据刷新完成");
        } catch (Exception e) {
            log.error("刷新裁剪班组数据时发生异常", e);
            throw new RuntimeException("刷新裁剪班组数据失败", e);
        }
    }

    /**
     * 获取所有研发裁剪班组
     */
    private List<WorkTeam> getCuttingTeams() {
        // 查询班组类型为裁剪的班组
        WorkTeamQueryDto queryDto = WorkTeamQueryDto.builder()
                .teamType(WorkTeamType.CROP.getCode().toString()) // 裁剪班组类型
                .build();

        List<WorkTeamGetVo> teamVos = workTeamService.queryList(queryDto);
        if (CollectionUtils.isEmpty(teamVos)) {
            throw new ServiceException("不存在裁剪班组");
        }

        return teamVos.stream()
                .map(vo -> WorkTeam.builder()
                        .id(vo.getId())
                        .teamNo(vo.getTeamNo())
                        .teamName(vo.getTeamName())
                        .teamType(vo.getTeamType())
                        .teamTypeName(vo.getTeamTypeName())
                        .build())
                .toList();
    }

    /**
     * 计算待完成数量（已分配但未完成的裁剪任务）
     */
    private Integer calculatePendingCount(String teamId, LocalDate today) {
        // 查询已分配到该班组但未完成的裁剪任务
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .completeTeamId(teamId)
                .processCode(DataProcessConfigType.CROP.getCode()) // 裁剪流程
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollectionUtils.isEmpty(tasks)) {
            return 0;
        }

        // 统计未完成的任务（状态不为已完成）
        return (int) tasks.stream()
                .filter(task -> task.getModelTaskFlag() != null
                        && !task.getModelTaskFlag().equals((byte) 2)) // 2表示已完成
                .count();
    }

    /**
     * 计算临期数量（3天内到期的未完成任务）
     */
    private Integer calculateUrgentCount(String teamId, LocalDate today, LocalDate threeDaysLater) {
        // 查询已分配到该班组的裁剪任务
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .completeTeamId(teamId)
                .processCode(DataProcessConfigType.CROP.getCode()) // 裁剪流程
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计3天内到期且未完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getModelTaskFlag() != null
                        && !task.getModelTaskFlag().equals((byte) 2)) // 未完成
                .filter(task -> task.getPlanFinishDateTime() != null)
                .filter(task -> {
                    LocalDate planDate = task.getPlanFinishDateTime();
                    return !planDate.isBefore(today) && !planDate.isAfter(threeDaysLater);
                })
                .count();
    }

    /**
     * 计算日完成数量（当天完成的裁剪任务）
     */
    private Integer calculateDailyCompleted(String teamId, LocalDate today) {
        // 查询该班组完成的裁剪任务
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .completeTeamId(teamId)
                .processCode(DataProcessConfigType.CROP.getCode()) // 裁剪流程
                .modelTaskFlag((byte) 2) // 已完成
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计当天完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> task.getActualFinishTime().toLocalDate().equals(today))
                .count();
    }

    /**
     * 计算月累计完成数量（当月完成的所有裁剪任务）
     */
    private Integer calculateMonthlyCompleted(String teamId, LocalDate monthStart, LocalDate today) {
        // 查询该班组完成的裁剪任务
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .completeTeamId(teamId)
                .processCode(DataProcessConfigType.CROP.getCode()) // 裁剪流程
                .modelTaskFlag((byte) 2) // 已完成
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计当月完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> {
                    LocalDate finishDate = task.getActualFinishTime().toLocalDate();
                    return !finishDate.isBefore(monthStart) && !finishDate.isAfter(today);
                })
                .count();
    }

    /**
     * 保存或更新工作进度统计数据
     */
    private void saveOrUpdateWorkProgress(WorkTeam team, LocalDate statDate,
                                          Integer pendingCount, Integer urgentCount,
                                          Integer dailyCompleted, Integer monthlyCompleted,
                                          LocalDateTime now) {

        // 检查是否已存在该班组当天的数据
        LambdaQueryWrapper<StatWorkProgress> wrapper = new LambdaQueryWrapper<StatWorkProgress>()
                .eq(StatWorkProgress::getRoleType, "CUTTING_TEAM")
                .eq(StatWorkProgress::getWorkTeamId, team.getId())
                .eq(StatWorkProgress::getStatDate, statDate);

        List<StatWorkProgress> existingList = statWorkProgressDao.selectList(wrapper);

        StatWorkProgress progress;
        if (existingList.isEmpty()) {
            // 创建新记录
            progress = StatWorkProgress.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .statDate(statDate)
                    .statYear(statDate.getYear())
                    .statMonth(statDate.getMonthValue())
                    .roleType("CUTTING_TEAM")
                    .personId(null)
                    .personName(null)
                    .workTeamId(team.getId())
                    .workTeamName(team.getTeamName())
                    .pendingCount(pendingCount)
                    .urgentCount(urgentCount)
                    .dailyCompleted(dailyCompleted)
                    .monthlyCompleted(monthlyCompleted)
                    .build();
        } else {
            // 更新现有记录
            progress = existingList.get(0);
            progress.setPendingCount(pendingCount);
            progress.setUrgentCount(urgentCount);
            progress.setDailyCompleted(dailyCompleted);
            progress.setMonthlyCompleted(monthlyCompleted);
        }

        VOUtil.fillCreateSpecial(progress);

        if (existingList.isEmpty()) {
            progress.setCreateTime(now);
            statWorkProgressDao.insert(progress);
        } else {
            statWorkProgressDao.updateById(progress);
        }
    }

    /**
     * 跟单员信息内部类
     */
    private static class MerchandiserInfo {
        private String personId;
        private String personName;

        public MerchandiserInfo(String personId, String personName) {
            this.personId = personId;
            this.personName = personName;
        }

        public String getPersonId() {
            return personId;
        }

        public String getPersonName() {
            return personName;
        }
    }

    /**
     * 刷新跟单员数据
     */
    private void refreshMerchandiserData(LocalDateTime now) {
        log.info("开始刷新跟单员工作进度数据");

        try {
            // 1. 获取所有跟单员列表
            List<MerchandiserInfo> merchandisers = getMerchandisers();
            log.info("查询到跟单员数量：{}", merchandisers.size());

            // 2. 获取当前日期信息
            LocalDate today = now.toLocalDate();
            LocalDate threeDaysLater = today.plusDays(3);
            LocalDate monthStart = today.withDayOfMonth(1);

            // 3. 遍历每个跟单员，统计数据
            for (MerchandiserInfo merchandiser : merchandisers) {
                try {
                    String personId = merchandiser.getPersonId();
                    String personName = merchandiser.getPersonName();

                    // 统计各项数据
                    Integer pendingCount = calculateMerchandiserPendingCount(personId);
                    Integer urgentCount = calculateMerchandiserUrgentCount(personId, today, threeDaysLater);
                    Integer dailyCompleted = calculateMerchandiserDailyCompleted(personId, today);
                    Integer monthlyCompleted = calculateMerchandiserMonthlyCompleted(personId, monthStart, today);

                    // 4. 保存或更新统计数据
                    saveOrUpdateMerchandiserProgress(personId, personName, today,
                            pendingCount, urgentCount, dailyCompleted, monthlyCompleted, now);

                    log.debug("跟单员 [{}] 统计完成：待完成={}, 临期={}, 日完成={}, 月累计={}",
                            personName, pendingCount, urgentCount, dailyCompleted, monthlyCompleted);
                } catch (Exception e) {
                    log.error("处理跟单员 [{}] 数据时发生错误", merchandiser.getPersonName(), e);
                    // 继续处理其他跟单员
                }
            }

            log.info("跟单员工作进度数据刷新完成");
        } catch (Exception e) {
            log.error("刷新跟单员数据时发生异常", e);
            throw new RuntimeException("刷新跟单员数据失败", e);
        }
    }

    /**
     * 刷新版师数据
     */
    private void refreshPatternMasterData(LocalDateTime now) {
        log.info("开始刷新版师工作进度数据");

        try {
            // 1. 获取所有版师列表（RoleEnum.BS, code=4）
            List<AccountUserViewDto> patternMasters = getAccountByRole(RoleEnum.BS);
            if (CollUtil.isEmpty(patternMasters)) {
                log.warn("没有版师数据，请检查数据源");
                return;
            }
            log.info("查询到版师数量：{}", patternMasters.size());

            // 2. 获取当前日期信息
            LocalDate today = now.toLocalDate();
            LocalDate threeDaysLater = today.plusDays(3);
            LocalDate monthStart = today.withDayOfMonth(1);

            // 3. 遍历每个版师，统计数据
            for (AccountUserViewDto patternMaster : patternMasters) {
                try {
                    String personId = patternMaster.getId();
                    String personName = patternMaster.getName();

                    // 统计各项数据
                    Integer pendingCount = calculatePatternMasterPendingCount(personId);
                    Integer urgentCount = calculatePatternMasterUrgentCount(personId, today, threeDaysLater);
                    Integer dailyCompleted = calculatePatternMasterDailyCompleted(personId, today);
                    Integer monthlyCompleted = calculatePatternMasterMonthlyCompleted(personId, monthStart, today);

                    // 4. 保存或更新统计数据
                    saveOrUpdatePatternMasterProgress(personId, personName, today,
                            pendingCount, urgentCount, dailyCompleted, monthlyCompleted, now);

                    log.debug("版师 [{}] 统计完成：待完成={}, 临期={}, 日完成={}, 月累计={}",
                            personName, pendingCount, urgentCount, dailyCompleted, monthlyCompleted);
                } catch (Exception e) {
                    log.error("处理版师 [{}] 数据时发生错误", patternMaster.getName(), e);
                    // 继续处理其他版师
                }
            }

            log.info("版师工作进度数据刷新完成");
        } catch (Exception e) {
            log.error("刷新版师数据时发生异常", e);
            throw new RuntimeException("刷新版师数据失败", e);
        }
    }

    /**
     * 获取所有版师列表
     */
    private List<AccountUserViewDto> getAccountByRole(RoleEnum roleEnum) {
        AccountUserQueryDto queryDto = AccountUserQueryDto.builder()
                .roleId(String.valueOf(roleEnum.getCode()))
                .build();
        return accountUserClient.queryList(queryDto);
    }

    /**
     * 计算版师待完成数量（已分配但未完成的打版任务）
     */
    private Integer calculatePatternMasterPendingCount(String personId) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.PATTERN_MAKER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollUtil.isEmpty(tasks)) {
            return 0;
        }

        // 统计未完成的任务（状态不为已完成，2表示已完成）
        return (int) tasks.stream()
                .filter(task -> task.getModelTaskFlag() != null
                        && !task.getModelTaskFlag().equals((byte) 2))
                .count();
    }

    /**
     * 计算版师临期数量（3天内到期的未完成任务）
     */
    private Integer calculatePatternMasterUrgentCount(String personId, LocalDate today, LocalDate threeDaysLater) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.PATTERN_MAKER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollUtil.isEmpty(tasks)) {
            return 0;
        }

        // 统计3天内到期且未完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getModelTaskFlag() != null
                        && !task.getModelTaskFlag().equals((byte) 2))
                .filter(task -> task.getPlanFinishDateTime() != null)
                .filter(task -> {
                    LocalDate planDate = task.getPlanFinishDateTime();
                    return !planDate.isBefore(today) && !planDate.isAfter(threeDaysLater);
                })
                .count();
    }

    /**
     * 计算版师日完成数量（当天完成的打版任务）
     */
    private Integer calculatePatternMasterDailyCompleted(String personId, LocalDate today) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.PATTERN_MAKER.getCode())
                .modelTaskFlag((byte) 2)
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计当天完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> task.getActualFinishTime().toLocalDate().equals(today))
                .count();
    }

    /**
     * 计算版师月累计完成数量（当月完成的所有打版任务）
     */
    private Integer calculatePatternMasterMonthlyCompleted(String personId, LocalDate monthStart, LocalDate today) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.PATTERN_MAKER.getCode())
                .modelTaskFlag((byte) 2)
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计当月完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> {
                    LocalDate finishDate = task.getActualFinishTime().toLocalDate();
                    return !finishDate.isBefore(monthStart) && !finishDate.isAfter(today);
                })
                .count();
    }

    /**
     * 保存或更新版师工作进度统计数据
     */
    private void saveOrUpdatePatternMasterProgress(String personId, String personName, LocalDate statDate,
                                                    Integer pendingCount, Integer urgentCount,
                                                    Integer dailyCompleted, Integer monthlyCompleted,
                                                    LocalDateTime now) {

        // 检查是否已存在该版师当天的数据
        LambdaQueryWrapper<StatWorkProgress> wrapper = new LambdaQueryWrapper<StatWorkProgress>()
                .eq(StatWorkProgress::getRoleType, "PATTERN_MASTER")
                .eq(StatWorkProgress::getPersonId, personId)
                .eq(StatWorkProgress::getStatDate, statDate);

        List<StatWorkProgress> existingList = statWorkProgressDao.selectList(wrapper);

        StatWorkProgress progress;
        if (existingList.isEmpty()) {
            // 创建新记录
            progress = StatWorkProgress.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .statDate(statDate)
                    .statYear(statDate.getYear())
                    .statMonth(statDate.getMonthValue())
                    .roleType("PATTERN_MASTER")
                    .personId(personId)
                    .personName(personName)
                    .workTeamId(null)
                    .workTeamName(null)
                    .pendingCount(pendingCount)
                    .urgentCount(urgentCount)
                    .dailyCompleted(dailyCompleted)
                    .monthlyCompleted(monthlyCompleted)
                    .build();
        } else {
            // 更新现有记录
            progress = existingList.get(0);
            progress.setPendingCount(pendingCount);
            progress.setUrgentCount(urgentCount);
            progress.setDailyCompleted(dailyCompleted);
            progress.setMonthlyCompleted(monthlyCompleted);
        }

        VOUtil.fillCreateSpecial(progress);

        if (existingList.isEmpty()) {
            progress.setCreateTime(now);
            statWorkProgressDao.insert(progress);
        } else {
            statWorkProgressDao.updateById(progress);
        }
    }

    /**
     * 计算唛架师待完成数量（已分配但未完成的唛架任务）
     */
    private Integer calculateMarkerMasterPendingCount(String personId) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.MARKER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollUtil.isEmpty(tasks)) {
            return 0;
        }

        // 统计未完成的任务（状态不为已完成，2表示已完成）
        return (int) tasks.stream()
                .filter(task -> task.getModelTaskFlag() != null
                        && !task.getModelTaskFlag().equals((byte) 2))
                .count();
    }

    /**
     * 计算唛架师临期数量（3天内到期的未完成任务）
     */
    private Integer calculateMarkerMasterUrgentCount(String personId, LocalDate today, LocalDate threeDaysLater) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.MARKER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollUtil.isEmpty(tasks)) {
            return 0;
        }

        // 统计3天内到期且未完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getModelTaskFlag() != null
                        && !task.getModelTaskFlag().equals((byte) 2))
                .filter(task -> task.getPlanFinishDateTime() != null)
                .filter(task -> {
                    LocalDate planDate = task.getPlanFinishDateTime();
                    return !planDate.isBefore(today) && !planDate.isAfter(threeDaysLater);
                })
                .count();
    }

    /**
     * 计算唛架师日完成数量（当天完成的唛架任务）
     */
    private Integer calculateMarkerMasterDailyCompleted(String personId, LocalDate today) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.MARKER.getCode())
                .modelTaskFlag((byte) 2)
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollUtil.isEmpty(tasks)) {
            return 0;
        }

        // 统计当天完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> task.getActualFinishTime().toLocalDate().equals(today))
                .count();
    }

    /**
     * 计算唛架师月累计完成数量（当月完成的所有唛架任务）
     */
    private Integer calculateMarkerMasterMonthlyCompleted(String personId, LocalDate monthStart, LocalDate today) {
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.MARKER.getCode())
                .modelTaskFlag((byte) 2)
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollUtil.isEmpty(tasks)) {
            return 0;
        }

        // 统计当月完成的任务
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> {
                    LocalDate finishDate = task.getActualFinishTime().toLocalDate();
                    return !finishDate.isBefore(monthStart) && !finishDate.isAfter(today);
                })
                .count();
    }

    /**
     * 保存或更新唛架师工作进度统计数据
     */
    private void saveOrUpdateMarkerMasterProgress(String personId, String personName, LocalDate statDate,
                                                  Integer pendingCount, Integer urgentCount,
                                                  Integer dailyCompleted, Integer monthlyCompleted,
                                                  LocalDateTime now) {

        // 检查是否已存在该唛架师当天的数据
        LambdaQueryWrapper<StatWorkProgress> wrapper = new LambdaQueryWrapper<StatWorkProgress>()
                .eq(StatWorkProgress::getRoleType, "MARKER_MASTER")
                .eq(StatWorkProgress::getPersonId, personId)
                .eq(StatWorkProgress::getStatDate, statDate);

        List<StatWorkProgress> existingList = statWorkProgressDao.selectList(wrapper);

        StatWorkProgress progress;
        if (existingList.isEmpty()) {
            // 创建新记录
            progress = StatWorkProgress.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .statDate(statDate)
                    .statYear(statDate.getYear())
                    .statMonth(statDate.getMonthValue())
                    .roleType("MARKER_MASTER")
                    .personId(personId)
                    .personName(personName)
                    .workTeamId(null)
                    .workTeamName(null)
                    .pendingCount(pendingCount)
                    .urgentCount(urgentCount)
                    .dailyCompleted(dailyCompleted)
                    .monthlyCompleted(monthlyCompleted)
                    .build();
        } else {
            // 更新现有记录
            progress = existingList.get(0);
            progress.setPendingCount(pendingCount);
            progress.setUrgentCount(urgentCount);
            progress.setDailyCompleted(dailyCompleted);
            progress.setMonthlyCompleted(monthlyCompleted);
        }

        VOUtil.fillCreateSpecial(progress);

        if (existingList.isEmpty()) {
            progress.setCreateTime(now);
            statWorkProgressDao.insert(progress);
        } else {
            statWorkProgressDao.updateById(progress);
        }
    }

    /**
     * 刷新唛架师数据
     */
    private void refreshMarkerMasterData(LocalDateTime now) {
        log.info("开始刷新唛架师工作进度数据");

        try {
            // 1. 获取所有唛架师列表（RoleEnum.MJS, code=7）
            List<AccountUserViewDto> markerMasters = getAccountByRole(RoleEnum.MJS);
            if (CollUtil.isEmpty(markerMasters)) {
                log.info("没有查询到任何 MARKS_MASTER 数据");
                return;
            }
            log.info("查询到唛架师数量：{}", markerMasters.size());

            // 2. 获取当前日期信息
            LocalDate today = now.toLocalDate();
            LocalDate threeDaysLater = today.plusDays(3);
            LocalDate monthStart = today.withDayOfMonth(1);

            // 3. 遍历每个唛架师，统计数据
            for (AccountUserViewDto markerMaster : markerMasters) {
                try {
                    String personId = markerMaster.getId();
                    String personName = markerMaster.getName();

                    // 统计各项数据
                    Integer pendingCount = calculateMarkerMasterPendingCount(personId);
                    Integer urgentCount = calculateMarkerMasterUrgentCount(personId, today, threeDaysLater);
                    Integer dailyCompleted = calculateMarkerMasterDailyCompleted(personId, today);
                    Integer monthlyCompleted = calculateMarkerMasterMonthlyCompleted(personId, monthStart, today);

                    // 4. 保存或更新统计数据
                    saveOrUpdateMarkerMasterProgress(personId, personName, today,
                            pendingCount, urgentCount, dailyCompleted, monthlyCompleted, now);

                    log.debug("唛架师 [{}] 统计完成：待完成={}, 临期={}, 日完成={}, 月累计={}",
                            personName, pendingCount, urgentCount, dailyCompleted, monthlyCompleted);
                } catch (Exception e) {
                    log.error("处理唛架师 [{}] 数据时发生错误", markerMaster.getName(), e);
                    // 继续处理其他唛架师
                }
            }

            log.info("唛架师工作进度数据刷新完成");
        } catch (Exception e) {
            log.error("刷新唛架师数据时发生异常", e);
            throw new RuntimeException("刷新唛架师数据失败", e);
        }
    }

    /**
     * 获取所有跟单员列表
     */
    private List<MerchandiserInfo> getMerchandisers() {
        // 查询跟单流程（确认开发订单）的所有跟单员，去重
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .processCode(DataProcessConfigType.DEVELOP_ORDER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> processes = modelSamplingTaskProocessService.queryList(queryDto);
        if (CollectionUtils.isEmpty(processes)) {
            return Collections.emptyList();
        }
        // 按跟单员ID去重
        return processes.stream()
                .filter(process -> process.getDefaultResponsibilityPersonId() != null
                        && process.getDefaultResponsibilityPersonName() != null)
                .collect(Collectors.groupingBy(
                        process -> process.getDefaultResponsibilityPersonId(),
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(ModelSamplingTaskProocessGetVo::getUpdateTime)),
                                opt -> opt.orElse(null)
                        )
                ))
                .values()
                .stream()
                .filter(Objects::nonNull)
                .map(process -> new MerchandiserInfo(
                        process.getDefaultResponsibilityPersonId(),
                        process.getDefaultResponsibilityPersonName()
                ))
                .collect(Collectors.toList());
    }

    /**
     * 计算跟单员待完成数量（已分配但未缝制完成的开发订单单数）
     */
    private Integer calculateMerchandiserPendingCount(String personId) {
        // 查询跟单员关联的开发订单
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.DEVELOP_ORDER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计未缝制完成的开发订单（samplingStatus != 3）
        return (int) tasks.stream()
                .filter(task -> {
                    // 获取开发订单的samplingStatus
                    // 这里需要通过samplingTaskId关联查询ModelSamplingTask
                    // 暂时使用task的modelTaskFlag作为判断（2表示已完成所有流程）
                    return task.getModelTaskFlag() == null || !task.getModelTaskFlag().equals((byte) 2);
                })
                .count();
    }

    /**
     * 计算跟单员临期数量（3天内到期的未完成开发订单单数）
     */
    private Integer calculateMerchandiserUrgentCount(String personId, LocalDate today, LocalDate threeDaysLater) {
        // 查询跟单员关联的开发订单
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.DEVELOP_ORDER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计未完成且3天内到期的开发订单
        return (int) tasks.stream()
                .filter(task -> {
                    // 未完成判断
                    return task.getModelTaskFlag() == null || !task.getModelTaskFlag().equals((byte) 2);
                })
                .filter(task -> task.getPlanFinishDateTime() != null)
                .filter(task -> {
                    // 查询缝制流程的计划完成时间作为临期判断基准
                    ModelSamplingTaskProocessQueryDto sewingQueryDto = ModelSamplingTaskProocessQueryDto.builder()
                            .sampleingTaskId(task.getSampleingTaskId())
                            .processCode(DataProcessConfigType.SEWING.getCode())
                            .build();

                    List<ModelSamplingTaskProocessGetVo> sewingTasks = modelSamplingTaskProocessService.queryList(sewingQueryDto);
                    if (sewingTasks.isEmpty()) {
                        return false;
                    }

                    // 使用缝制流程的计划完成时间
                    LocalDate sewingPlanDate = sewingTasks.get(0).getPlanFinishDateTime();
                    return sewingPlanDate != null
                            && !sewingPlanDate.isBefore(today)
                            && !sewingPlanDate.isAfter(threeDaysLater);
                })
                .count();
    }

    /**
     * 计算跟单员日完成数量（当日完成的开发订单单数）
     */
    private Integer calculateMerchandiserDailyCompleted(String personId, LocalDate today) {
        // 查询跟单员关联的开发订单
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.DEVELOP_ORDER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计当天完成的开发订单
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> task.getActualFinishTime().toLocalDate().equals(today))
                .count();
    }

    /**
     * 计算跟单员月累计完成数量（当月完成的开发订单单数）
     */
    private Integer calculateMerchandiserMonthlyCompleted(String personId, LocalDate monthStart, LocalDate today) {
        // 查询跟单员关联的开发订单
        ModelSamplingTaskProocessQueryDto queryDto = ModelSamplingTaskProocessQueryDto.builder()
                .likeDefaultResponsibilityPersonId(personId)
                .processCode(DataProcessConfigType.DEVELOP_ORDER.getCode())
                .build();

        List<ModelSamplingTaskProocessGetVo> tasks = modelSamplingTaskProocessService.queryList(queryDto);

        // 统计当月完成的开发订单
        return (int) tasks.stream()
                .filter(task -> task.getActualFinishTime() != null)
                .filter(task -> {
                    LocalDate finishDate = task.getActualFinishTime().toLocalDate();
                    return !finishDate.isBefore(monthStart) && !finishDate.isAfter(today);
                })
                .count();
    }

    /**
     * 保存或更新跟单员工作进度统计数据
     */
    private void saveOrUpdateMerchandiserProgress(String personId, String personName, LocalDate statDate,
                                                  Integer pendingCount, Integer urgentCount,
                                                  Integer dailyCompleted, Integer monthlyCompleted,
                                                  LocalDateTime now) {

        // 检查是否已存在该跟单员当天的数据
        LambdaQueryWrapper<StatWorkProgress> wrapper = new LambdaQueryWrapper<StatWorkProgress>()
                .eq(StatWorkProgress::getRoleType, "MERCHANDISER")
                .eq(StatWorkProgress::getPersonId, personId)
                .eq(StatWorkProgress::getStatDate, statDate);

        List<StatWorkProgress> existingList = statWorkProgressDao.selectList(wrapper);

        StatWorkProgress progress;
        if (existingList.isEmpty()) {
            // 创建新记录
            progress = StatWorkProgress.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .statDate(statDate)
                    .statYear(statDate.getYear())
                    .statMonth(statDate.getMonthValue())
                    .roleType("MERCHANDISER")
                    .personId(personId)
                    .personName(personName)
                    .workTeamId(null)
                    .workTeamName(null)
                    .pendingCount(pendingCount)
                    .urgentCount(urgentCount)
                    .dailyCompleted(dailyCompleted)
                    .monthlyCompleted(monthlyCompleted)
                    .build();
        } else {
            // 更新现有记录
            progress = existingList.get(0);
            progress.setPendingCount(pendingCount);
            progress.setUrgentCount(urgentCount);
            progress.setDailyCompleted(dailyCompleted);
            progress.setMonthlyCompleted(monthlyCompleted);
        }

        VOUtil.fillCreateSpecial(progress);

        if (existingList.isEmpty()) {
            progress.setCreateTime(now);
            statWorkProgressDao.insert(progress);
        } else {
            statWorkProgressDao.updateById(progress);
        }
    }
}
