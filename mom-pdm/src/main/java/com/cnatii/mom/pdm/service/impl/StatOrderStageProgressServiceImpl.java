package com.cnatii.mom.pdm.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.enums.data.DataProcessConfigType;
import com.cnatii.mom.common.enums.pdm.DevelopOrderStatus;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskBomViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskViewDto;
import com.cnatii.mom.common.product.client.PreSampleMaterialManagementClient;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBomBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskEmbroideryDao;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskProocessDao;
import com.cnatii.mom.pdm.dao.StatOrderStageProgressDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskEmbroidery;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.entity.StatOrderStageProgress;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskBomMapper;
import com.cnatii.mom.pdm.service.StatOrderStageProgressService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 订单阶段进度中间表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Slf4j
@Service
public class StatOrderStageProgressServiceImpl implements StatOrderStageProgressService {

    private final StatOrderStageProgressDao statOrderStageProgressDao;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelSamplingTaskProocessDao modelSamplingTaskProocessDao;
    private final ModelSamplingTaskEmbroideryDao modelSamplingTaskEmbroideryDao;
    private final PreSampleMaterialManagementClient preSampleMaterialManagementClient;
    private final ModelSamplingTaskBomBiz modelSamplingTaskBomBiz;

    @Resource
    private RedissonClient redissonClient;

    @Autowired
    public StatOrderStageProgressServiceImpl(StatOrderStageProgressDao statOrderStageProgressDao,
                                             ModelSamplingTaskBiz modelSamplingTaskBiz,
                                             ModelSamplingTaskProocessDao modelSamplingTaskProocessDao,
                                             ModelSamplingTaskEmbroideryDao modelSamplingTaskEmbroideryDao,
                                             PreSampleMaterialManagementClient preSampleMaterialManagementClient,
                                             ModelSamplingTaskBomBiz modelSamplingTaskBomBiz) {
        this.statOrderStageProgressDao = statOrderStageProgressDao;
        this.modelSamplingTaskBiz = modelSamplingTaskBiz;
        this.modelSamplingTaskProocessDao = modelSamplingTaskProocessDao;
        this.modelSamplingTaskEmbroideryDao = modelSamplingTaskEmbroideryDao;
        this.preSampleMaterialManagementClient = preSampleMaterialManagementClient;
        this.modelSamplingTaskBomBiz = modelSamplingTaskBomBiz;
    }

    @Override
    public List<StatOrderStageProgress> selectList(LambdaQueryWrapper<StatOrderStageProgress> wrapper) {
        return statOrderStageProgressDao.selectList(wrapper);
    }

    @Override
    public PageInfo<StatOrderStageProgress> getPageInfo(List<StatOrderStageProgress> entities) {
        return new PageInfo<>(entities);
    }

    @Override
    public void refreshDataStatOrderStageProgress() {
        String lockKey = "lock:pdm:orderStageProgress:refresh";

        // 检查RedissonClient是否已初始化
        if (redissonClient == null) {
            log.error("RedissonClient未初始化，无法获取分布式锁");
            throw new IllegalStateException("RedissonClient未初始化");
        }

        RLock lock = redissonClient.getLock(lockKey);

        try {
            // 尝试获取锁：等待5秒，锁60秒自动释放
            boolean locked = lock.tryLock(5, 60, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取订单阶段进度刷新锁失败，跳过本次刷新");
                return;
            }

            log.info("获取锁成功，开始刷新订单阶段进度统计数据");
            LocalDateTime now = LocalDateTime.now();

            try {
                // 1. 从业务表获取前三个月创建的开发订单
                List<ModelSamplingTaskViewDto> recentTasks = getRecentSamplingTasks();
                if (CollUtil.isEmpty(recentTasks)) {
                    log.info("没有查询到符合条件的开发订单，跳过本次刷新");
                    return;
                }
                log.info("查询到开发订单数量：{}", recentTasks.size());

                // 2. 获取当前日期信息
                LocalDate today = now.toLocalDate();

                // 3. 批量预加载所有数据，优化性能（避免N+1查询问题）
                log.info("开始批量加载流程进度数据...");
                Map<String, Map<String, ModelSamplingTaskProocess>> stageProgressMap =
                        batchLoadStageProgressData(recentTasks.stream()
                                .map(ModelSamplingTaskViewDto::getId)
                                .toList());
                log.info("流程进度数据加载完成，共加载 {} 个订单的数据", stageProgressMap.size());

                log.info("开始批量加载印绣花进度数据...");
                Map<String, String[]> embroideryProgressMap =
                        batchLoadEmbroideryProgressData(recentTasks.stream()
                                .map(ModelSamplingTaskViewDto::getId)
                                .toList());
                log.info("印绣花进度数据加载完成，共加载 {} 个订单的数据", embroideryProgressMap.size());

                log.info("开始批量加载物料进度数据...");
                Map<String, String[]> materialProgressMap =
                        batchLoadMaterialProgressData(recentTasks);
                log.info("物料进度数据加载完成，共加载 {} 个订单的数据", materialProgressMap.size());

                // 4. 遍历每个订单，保存或更新统计数据（使用预加载的数据）
                int successCount = 0;
                int errorCount = 0;
                for (ModelSamplingTaskViewDto task : recentTasks) {
                    try {
                        // 保存或更新统计数据（传入预加载的数据Map）
                        saveOrUpdateProgress(task, today, now,
                                stageProgressMap.get(task.getId()),
                                embroideryProgressMap.get(task.getId()),
                                materialProgressMap.get(task.getId()));

                        successCount++;
                        log.debug("订单 [{}] 统计完成", task.getId());
                    } catch (Exception e) {
                        errorCount++;
                        log.error("处理订单 [{}] 数据时发生错误", task.getId(), e);
                        // 继续处理其他订单
                    }
                }

                log.info("订单阶段进度统计数据刷新完成，成功：{}，失败：{}", successCount, errorCount);
            } catch (Exception e) {
                log.error("刷新订单阶段进度数据时发生异常", e);
                throw new RuntimeException("刷新订单阶段进度数据失败", e);
            }
        } catch (InterruptedException e) {
            log.error("获取分布式锁被中断", e);
            Thread.currentThread().interrupt();
        } finally {
            // 确保锁被正确释放
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.info("释放订单阶段进度刷新锁");
            }
        }
    }


    /**
     * 批量加载所有订单的流程进度数据
     * <p>
     * 优化性能：一次性查询所有订单的流程配置数据，
     * 避免在循环中逐个查询导致的 N+1 问题
     *
     * @param samplingTaskIds 打样任务ID列表
     * @return 以订单ID为key，流程配置Map为value的Map
     */
    private Map<String, Map<String, ModelSamplingTaskProocess>> batchLoadStageProgressData(List<String> samplingTaskIds) {
        if (CollUtil.isEmpty(samplingTaskIds)) {
            return Map.of();
        }

        // 批量查询所有订单的流程配置数据
        LambdaQueryWrapper<ModelSamplingTaskProocess> wrapper = new LambdaQueryWrapper<ModelSamplingTaskProocess>()
                .in(ModelSamplingTaskProocess::getSampleingTaskId, samplingTaskIds)
                .eq(ModelSamplingTaskProocess::getOpenFlag, Boolean.TRUE)
                .in(ModelSamplingTaskProocess::getProcessCode,
                        DataProcessConfigType.PATTERN_MAKER.getCode(),
                        DataProcessConfigType.MARKER.getCode(),
                        DataProcessConfigType.CROP.getCode(),
                        DataProcessConfigType.SEWING.getCode());

        List<ModelSamplingTaskProocess> processList = modelSamplingTaskProocessDao.selectList(wrapper);

        // 按订单ID分组，每个订单内的流程按编码分组
        return processList.stream()
                .collect(Collectors.groupingBy(
                        ModelSamplingTaskProocess::getSampleingTaskId,
                        Collectors.toMap(
                                ModelSamplingTaskProocess::getProcessCode,
                                Function.identity(),
                                (existing, replacement) -> existing
                        )
                ));
    }

    /**
     * 批量加载所有订单的印绣花进度数据
     * <p>
     * 优化性能：一次性查询所有订单的印绣花任务数据，
     * 避免在循环中逐个查询导致的 N+1 问题
     *
     * @param samplingTaskIds 打样任务ID列表
     * @return 以订单ID为key，进度数据数组为value的Map
     */
    private Map<String, String[]> batchLoadEmbroideryProgressData(List<String> samplingTaskIds) {
        if (CollUtil.isEmpty(samplingTaskIds)) {
            return Map.of();
        }

        // 批量查询所有订单的印绣花任务
        LambdaQueryWrapper<ModelSamplingTaskEmbroidery> wrapper = new LambdaQueryWrapper<ModelSamplingTaskEmbroidery>()
                .in(ModelSamplingTaskEmbroidery::getSampleingTaskId, samplingTaskIds);

        List<ModelSamplingTaskEmbroidery> embroideryList = modelSamplingTaskEmbroideryDao.selectList(wrapper);

        // 按订单ID分组
        Map<String, List<ModelSamplingTaskEmbroidery>> embroideryMap = embroideryList.stream()
                .collect(Collectors.groupingBy(ModelSamplingTaskEmbroidery::getSampleingTaskId));

        // 获取当前日期用于判断完成状态
        LocalDate currentDate = LocalDate.now();

        // 计算每个订单的印绣花进度
        return samplingTaskIds.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        samplingTaskId -> {
                            List<ModelSamplingTaskEmbroidery> taskEmbroideryList = embroideryMap.get(samplingTaskId);
                            if (CollUtil.isEmpty(taskEmbroideryList)) {
                                // 该开发订单无印绣花任务
                                return new String[]{"", "1"};
                            }

                            // 检查是否所有印绣花任务都已完成
                            boolean allCompleted = taskEmbroideryList.stream()
                                    .allMatch(embroidery -> {
                                        LocalDate actualRecycleTime = embroidery.getActualRecycleTime();
                                        // actualRecycleTime 必须非空且当前日期 >= actualRecycleTime
                                        return actualRecycleTime != null && !currentDate.isBefore(actualRecycleTime);
                                    });

                            if (allCompleted) {
                                return new String[]{"√已完成", "1"};
                            } else {
                                return new String[]{"·待完成", "1"};
                            }
                        }
                ));
    }

    /**
     * 批量加载所有订单的物料进度数据
     * <p>
     * 优化性能：一次性查询所有订单的物料数据，
     * 避免在循环中逐个查询或调用Feign导致的 N+1 问题
     * <p>
     * 注意：封样订单（有preJobId）和普通订单（无preJobId）需要分别处理
     *
     * @param taskList 开发订单列表
     * @return 以订单ID为key，计算后的物料进度数据为value的Map
     */
    private Map<String, String[]> batchLoadMaterialProgressData(List<ModelSamplingTaskViewDto> taskList) {
        if (CollUtil.isEmpty(taskList)) {
            return Map.of();
        }

        // 分离封样订单和普通订单
        List<String> sealedSampleTaskIds = taskList.stream()
                .filter(task -> StrUtil.isNotBlank(task.getPreJobId()))
                .map(ModelSamplingTaskViewDto::getId)
                .toList();

        List<String> normalTaskIds = taskList.stream()
                .filter(task -> StrUtil.isBlank(task.getPreJobId()))
                .map(ModelSamplingTaskViewDto::getId)
                .toList();

        Map<String, String[]> resultMap = new java.util.HashMap<>();

        // 处理封样订单：查询 PreSampleMaterialManagement 数据
        if (CollUtil.isNotEmpty(sealedSampleTaskIds)) {
            // 批量获取所有封样订单的 preJobId
            Map<String, String> taskIdToPreJobIdMap = taskList.stream()
                    .filter(task -> StrUtil.isNotBlank(task.getPreJobId()))
                    .collect(Collectors.toMap(
                            ModelSamplingTaskViewDto::getId,
                            ModelSamplingTaskViewDto::getPreJobId
                    ));

            // 批量查询所有封样物料数据
            List<String> preJobIds = taskIdToPreJobIdMap.values().stream().distinct().toList();
            Map<String, List<PreSampleMaterialManagementViewDto>> preJobIdToMaterialMap = new java.util.HashMap<>();

            PreSampleMaterialManagementQueryDto queryDto = PreSampleMaterialManagementQueryDto.builder()
                    .preJobIdList(preJobIds)
                    .build();
            List<PreSampleMaterialManagementViewDto> sampleMaterialManagementList = preSampleMaterialManagementClient.queryList(queryDto);
            Map<String, List<PreSampleMaterialManagementViewDto>> sampleMaterialManagementMap = Optional.ofNullable(sampleMaterialManagementList)
                    .orElse(List.of()).stream()
                    .collect(Collectors.groupingBy(PreSampleMaterialManagementViewDto::getPreJobId));
            for (String preJobId : preJobIds) {
                try {
                    List<PreSampleMaterialManagementViewDto> materialList = sampleMaterialManagementMap.getOrDefault(preJobId, new ArrayList<>());
                    preJobIdToMaterialMap.put(preJobId, materialList);
                } catch (Exception e) {
                    log.error("批量查询封样物料数据失败，preJobId={}", preJobId, e);
                    preJobIdToMaterialMap.put(preJobId, List.of());
                }
            }

            // 为每个封样订单计算进度
            for (Map.Entry<String, String> entry : taskIdToPreJobIdMap.entrySet()) {
                String taskId = entry.getKey();
                String preJobId = entry.getValue();
                List<PreSampleMaterialManagementViewDto> materialList = preJobIdToMaterialMap.getOrDefault(preJobId, new ArrayList<>());
                String[] progressData = calculateMaterialProgress(materialList);
                resultMap.put(taskId, progressData);
            }
        }

        // 处理普通订单：查询 BOM 物料数据
        if (CollUtil.isNotEmpty(normalTaskIds)) {
            // 批量查询所有普通订单的BOM物料数据
            ModelSamplingTaskBomQueryDto queryDto = ModelSamplingTaskBomQueryDto.builder()
                    .sampleingTaskIdList(normalTaskIds)
                    .build();
            List<ModelSamplingTaskBom> bomList = modelSamplingTaskBomBiz.queryBomList(queryDto);

            // 按订单ID分组BOM数据
            Map<String, List<ModelSamplingTaskBomViewDto>> taskIdToBomMap = Optional.ofNullable(bomList).orElseGet(List::of).stream()
                    .map(ModelSamplingTaskBomMapper.INSTANCE::entity2ViewDto)
                    .collect(Collectors.groupingBy(ModelSamplingTaskBomViewDto::getSampleingTaskId));

            // 为每个普通订单计算进度
            for (String taskId : normalTaskIds) {
                List<ModelSamplingTaskBomViewDto> bomDataList = taskIdToBomMap.get(taskId);
                String[] progressData = calculateMaterialProgress(bomDataList);
                resultMap.put(taskId, progressData);
            }
        }

        return resultMap;
    }

    /**
     * 获取最近三个月创建的开发订单
     * <p>
     * 从业务表 ModelSamplingTask 查询前三个月创建的所有开发订单，
     * 排除已完成、取消、中止状态的订单
     *
     * @return 开发订单列表
     */
    private List<ModelSamplingTaskViewDto> getRecentSamplingTasks() {
        // 构建查询条件
        ModelSamplingTaskQueryDto queryDto = ModelSamplingTaskQueryDto.builder()
                // 创建时间在前三个月内
                .startCreateTime(LocalDateTime.now().minusMonths(3))
                .endCreateTime(LocalDateTime.now())
                // 排除已完成状态的订单（samplingStatus = 3 表示已完成）
                .neSamplingStatus((byte) 3)
                .build();

        // 排除中止和完成状态的开发订单
        // DevelopOrderStatus: 1-正常 2-暂停 3-中止 4-急单 5-完成
        // 需要查询的是：正常(1)、暂停(2)、急单(4) 状态的订单
        // 通过 queryProgressTrackingList 方法查询，该方法会自动排除不需要的状态

        List<ModelSamplingTaskViewDto> taskList = modelSamplingTaskBiz.queryProgressTrackingList(queryDto);

        if (CollUtil.isEmpty(taskList)) {
            return List.of();
        }

        // 过滤掉中止(3)和完成(5)状态的开发订单
        return taskList.stream()
                .filter(task -> {
                    Integer status = task.getDevelopOrderStatus();
                    return status == null ||
                            (!status.equals(DevelopOrderStatus.DISCONTINUE.getCode()) &&
                                    !status.equals(DevelopOrderStatus.COMPLETE.getCode()));
                })
                .toList();
    }

    /**
     * 获取物料进度数据
     * <p>
     * 根据打样任务ID和preJobId获取物料数据：
     * - 如果有preJobId（封样订单），查询封样物料数据
     * - 如果无preJobId（普通订单），查询BOM物料数据
     * - 返回的数据将用于计算ZF02（辅料）的进度
     *
     * @param samplingTaskId 打样任务ID
     * @param preJobId 产前任务ID（可为null）
     * @return 物料数据列表
     */
    private Object getMaterialProgressData(String samplingTaskId, String preJobId) {
        try {
            // 封样订单：有preJobId，查询封样物料数据
            if (StrUtil.isNotBlank(preJobId)) {
                PreSampleMaterialManagementQueryDto queryDto = PreSampleMaterialManagementQueryDto.builder()
                        .preJobId(preJobId)
                        .build();
                List<PreSampleMaterialManagementViewDto> materialList =
                        preSampleMaterialManagementClient.queryList(queryDto);
                // 处理Feign调用返回null的情况
                if (materialList == null) {
                    return List.of();
                }
                return materialList;
            }

            // 普通订单：无preJobId，查询BOM物料数据
            ModelSamplingTaskBomQueryDto queryDto = ModelSamplingTaskBomQueryDto.builder()
                    .sampleingTaskId(samplingTaskId)
                    .build();
            List<com.cnatii.mom.pdm.entity.ModelSamplingTaskBom> bomList = modelSamplingTaskBomBiz.queryBomList(queryDto);
            // 处理返回null的情况
            if (bomList == null) {
                return List.of();
            }
            return ModelSamplingTaskBomMapper.INSTANCE.entityList2ViewDtoList(bomList);
        } catch (Exception e) {
            log.error("查询物料进度数据失败，samplingTaskId={}, preJobId={}", samplingTaskId, preJobId, e);
            return null;
        }
    }

    /**
     * 计算物料进度
     * <p>
     * 从物料数据中计算ZF02（辅料）的进度：
     * - 统计ZF02类型物料的总数和已完成数
     * - 已完成定义为deliveryDate不为空
     * - 格式化为"总数/已完成数"（如："25/50"）
     * - 根据完成状态设置进度状态值（1-正常，2-延期，3-超期）
     *
     * @param data 物料数据（可能是PreSampleMaterialManagementViewDto或ModelSamplingTaskBomViewDto）
     * @return 包含进度值和状态值的数组，[0]=进度值, [1]=状态值
     */
    private String[] calculateMaterialProgress(Object data) {
        // 无数据时返回默认值
        if (data == null) {
            return new String[]{"0/0", "1"};
        }

        int totalCount = 0;
        int completedCount = 0;

        // 处理封样物料数据
        if (data instanceof List) {
            List<?> materialList = (List<?>) data;
            for (Object item : materialList) {
                if (item instanceof PreSampleMaterialManagementViewDto) {
                    PreSampleMaterialManagementViewDto dto = (PreSampleMaterialManagementViewDto) item;
                    // 只统计ZF02（辅料）类型
                    if ("ZF02".equals(dto.getMaterialType())) {
                        totalCount++;
                        // 到料时间不为空表示已完成
                        if (dto.getDeliveryDate() != null) {
                            completedCount++;
                        }
                    }
                } else if (item instanceof ModelSamplingTaskBomViewDto) {
                    ModelSamplingTaskBomViewDto dto = (ModelSamplingTaskBomViewDto) item;
                    // 只统计ZF02（辅料）类型
                    if ("ZF02".equals(dto.getBigCategoryCode())) {
                        totalCount++;
                        // 收货日期不为空表示已完成
                        if (dto.getDeliveryDate() != null) {
                            completedCount++;
                        }
                    }
                }
            }
        }

        // 格式化进度值：总数/已完成数
        String progressValue = totalCount + "/" + completedCount;

        // 计算状态值：根据计划时间与实际时间（或当前时间）的对比
        String statusValue = calculateMaterialStatusValue(data);

        return new String[]{progressValue, statusValue};
    }

    /**
     * 计算物料进度状态值
     * <p>
     * 根据计划完成时间与实际到货时间（或当前时间）的对比计算物料进度状态：
     * - 1-正常：按时完成或未到计划时间
     * - 2-延期：超过计划时间但未完成，或完成时间晚于计划时间但不超过7天
     * - 3-超期：超过计划时间7天以上仍未完成，或完成时间晚于计划时间7天以上
     * <p>
     * 支持两种物料数据类型：
     * - PreSampleMaterialManagementViewDto（封样物料）：使用 expectedDeliveryDate 或 requiredDate 作为计划时间
     * - ModelSamplingTaskBomViewDto（BOM物料）：使用 lastQty 或 originalDate 作为计划时间
     *
     * @param data 物料数据（可能是PreSampleMaterialManagementViewDto或ModelSamplingTaskBomViewDto）
     * @return 状态值：1-正常 2-延期 3-超期
     */
    private String calculateMaterialStatusValue(Object data) {
        // 无数据时返回正常状态
        if (data == null) {
            return "1";
        }

        // 超期判断天数
        int days = 7;
        LocalDate currentDate = LocalDate.now();

        // 获取所有 ZF02 物料的完成情况
        List<MaterialStatusInfo> materialStatusList = new java.util.ArrayList<>();

        if (data instanceof List) {
            List<?> materialList = (List<?>) data;
            for (Object item : materialList) {
                MaterialStatusInfo statusInfo = new MaterialStatusInfo();

                if (item instanceof PreSampleMaterialManagementViewDto) {
                    PreSampleMaterialManagementViewDto dto = (PreSampleMaterialManagementViewDto) item;
                    // 只统计 ZF02（辅料）类型
                    if ("ZF02".equals(dto.getMaterialType())) {
                        // 计划时间：优先使用 expectedDeliveryDate，其次使用 requiredDate
                        LocalDate planDate = dto.getExpectedDeliveryDate();
                        if (planDate == null) {
                            planDate = dto.getRequiredDate();
                        }
                        statusInfo.setPlanDate(planDate);
                        statusInfo.setDeliveryDate(dto.getDeliveryDate());
                        materialStatusList.add(statusInfo);
                    }
                } else if (item instanceof ModelSamplingTaskBomViewDto) {
                    ModelSamplingTaskBomViewDto dto = (ModelSamplingTaskBomViewDto) item;
                    // 只统计 ZF02（辅料）类型
                    if ("ZF02".equals(dto.getBigCategoryCode())) {
                        // 计划时间：优先使用 lastQty（最新复期），其次使用 originalDate（原始复期）
                        LocalDate planDate = dto.getLastQty();
                        if (planDate == null) {
                            planDate = dto.getOriginalDate();
                        }
                        statusInfo.setPlanDate(planDate);
                        statusInfo.setDeliveryDate(dto.getDeliveryDate());
                        materialStatusList.add(statusInfo);
                    }
                }
            }
        }

        // 如果没有 ZF02 物料数据，返回正常状态
        if (materialStatusList.isEmpty()) {
            return "1";
        }

        // 统计已完成和未完成物料的状态
        int delayedCount = 0;    // 延期数量
        int overdueCount = 0;    // 超期数量

        for (MaterialStatusInfo statusInfo : materialStatusList) {
            LocalDate planDate = statusInfo.getPlanDate();
            LocalDate deliveryDate = statusInfo.getDeliveryDate();

            // 无计划时间，无法判断，返回正常
            if (planDate == null) {
                continue;
            }

            if (deliveryDate != null) {
                // 已完成：比较实际完成时间与计划时间
                int daysDifference = deliveryDate.compareTo(planDate);
                if (daysDifference > 0 && daysDifference <= days) {
                    delayedCount++;
                } else if (daysDifference > days) {
                    overdueCount++;
                }
            } else {
                // 未完成：比较当前时间与计划时间
                int daysDifference = currentDate.compareTo(planDate);
                if (daysDifference > 0 && daysDifference <= days) {
                    delayedCount++;
                } else if (daysDifference > days) {
                    overdueCount++;
                }
            }
        }

        // 根据延期和超期物料的比例返回状态
        int totalCount = materialStatusList.size();
        if (overdueCount > 0) {
            // 有超期物料：返回超期状态
            return "3";
        } else if (delayedCount > 0) {
            // 有延期物料但无超期物料：返回延期状态
            return "2";
        } else {
            // 无延期或超期物料：返回正常状态
            return "1";
        }
    }

    /**
     * 物料状态信息内部类
     */
    private static class MaterialStatusInfo {
        private LocalDate planDate;      // 计划时间
        private LocalDate deliveryDate;  // 实际完成时间

        public LocalDate getPlanDate() {
            return planDate;
        }

        public void setPlanDate(LocalDate planDate) {
            this.planDate = planDate;
        }

        public LocalDate getDeliveryDate() {
            return deliveryDate;
        }

        public void setDeliveryDate(LocalDate deliveryDate) {
            this.deliveryDate = deliveryDate;
        }
    }

    /**
     * 保存或更新订单进度统计数据
     * <p>
     * 使用联合索引 (tenant_id, sampling_task_id, stat_date) 保证幂等性
     * 如果不存在记录则插入新记录，否则更新现有记录
     * <p>
     * 物料进度计算逻辑：
     * - 封样订单（有preJobId）：查询PreSampleMaterialManagementViewDto数据
     * - 普通订单（无preJobId）：查询ModelSamplingTaskBomViewDto数据
     * - 统计ZF02类型物料的总数和已完成数
     * - 格式化为"总数/已完成数"（如："25/50"）
     *
     * @param task              业务订单数据
     * @param statDate          统计日期
     * @param now               当前时间
     * @param processMap        预加载的流程进度数据Map（已批量查询）
     * @param embroideryProgressData 预加载的印绣花进度数据数组
     * @param materialProgressData   预加载的物料进度数据数组
     */
    private void saveOrUpdateProgress(ModelSamplingTaskViewDto task,
                                      LocalDate statDate, LocalDateTime now,
                                      Map<String, ModelSamplingTaskProocess> processMap,
                                      String[] embroideryProgressData,
                                      String[] materialProgressData) {
        // 检查是否已存在该订单当天的数据
        LambdaQueryWrapper<StatOrderStageProgress> wrapper = new LambdaQueryWrapper<StatOrderStageProgress>()
                .eq(StatOrderStageProgress::getSamplingTaskId, task.getId())
                .eq(StatOrderStageProgress::getStatDate, statDate);

        List<StatOrderStageProgress> existingList = statOrderStageProgressDao.selectList(wrapper);

        // 使用预加载的印绣花进度数据
        String embroideryProgress = (embroideryProgressData != null) ? embroideryProgressData[0] : "";
        Byte embroideryProgressStatus = (embroideryProgressData != null)
                ? Byte.valueOf(embroideryProgressData[1]) : Byte.valueOf("1");

        // 使用预加载的物料进度数据
        String materialProgress = (materialProgressData != null) ? materialProgressData[0] : "0/0";
        Byte materialProgressStatus = (materialProgressData != null)
                ? Byte.valueOf(materialProgressData[1]) : Byte.valueOf("1");

        // 计算各阶段进度
        String layoutProgress = calcStageProgress(processMap.get(DataProcessConfigType.PATTERN_MAKER.getCode()));
        String markerProgress = calcStageProgress(processMap.get(DataProcessConfigType.MARKER.getCode()));
        String cuttingProgress = calcStageProgress(processMap.get(DataProcessConfigType.CROP.getCode()));
        String sewingProgress = calcStageProgress(processMap.get(DataProcessConfigType.SEWING.getCode()));

        // 计算各阶段进度状态
        Byte layoutProgressStatus = calcStageProgressStatus(processMap.get(DataProcessConfigType.PATTERN_MAKER.getCode()));
        Byte markerProgressStatus = calcStageProgressStatus(processMap.get(DataProcessConfigType.MARKER.getCode()));
        Byte cuttingProgressStatus = calcStageProgressStatus(processMap.get(DataProcessConfigType.CROP.getCode()));
        Byte sewingProgressStatus = calcStageProgressStatus(processMap.get(DataProcessConfigType.SEWING.getCode()));

        StatOrderStageProgress progress;
        if (existingList.isEmpty()) {
            // 创建新记录，从业务DTO映射字段
            progress = StatOrderStageProgress.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .statDate(statDate)
                    .samplingTaskId(task.getId())
                    .samplingTaskNo(task.getSamplingTaskNo())
                    .modelId(task.getModelId())
                    .modelCode(task.getModelCode())
                    .quarterCode(task.getQuarterDictionaryDetailCode())
                    .quarterName(task.getQuarterDictionaryDetailName())
                    .stageCode(task.getStageDictionaryDetailCode())
                    .stageName(task.getStageDictionaryDetailName())
                    .samplingStatus(task.getSamplingStatus())
                    .urgentSign(task.getUrgentSign() != null && task.getUrgentSign() ? Byte.valueOf("1") : Byte.valueOf("0"))
                    // 各阶段进度
                    .layoutProgress(layoutProgress)
                    .layoutProgressStatus(layoutProgressStatus)
                    .markerProgress(markerProgress)
                    .markerProgressStatus(markerProgressStatus)
                    .cuttingProgress(cuttingProgress)
                    .cuttingProgressStatus(cuttingProgressStatus)
                    .sewingProgress(sewingProgress)
                    .sewingProgressStatus(sewingProgressStatus)
                    // 印绣花进度
                    .embroideryProgress(embroideryProgress)
                    .embroideryProgressStatus(embroideryProgressStatus)
                    // 物料进度
                    .materialProgress(materialProgress)
                    .materialProgressStatus(materialProgressStatus)
                    .build();
        } else {
            // 更新现有记录的基本信息和进度字段
            progress = existingList.get(0);
            progress.setSamplingTaskNo(task.getSamplingTaskNo());
            progress.setModelCode(task.getModelCode());
            progress.setQuarterCode(task.getQuarterDictionaryDetailCode());
            progress.setQuarterName(task.getQuarterDictionaryDetailName());
            progress.setStageCode(task.getStageDictionaryDetailCode());
            progress.setStageName(task.getStageDictionaryDetailName());
            progress.setSamplingStatus(task.getSamplingStatus());
            progress.setUrgentSign(task.getUrgentSign() != null && task.getUrgentSign() ? Byte.valueOf("1") : Byte.valueOf("0"));
            // 更新各阶段进度
            progress.setLayoutProgress(layoutProgress);
            progress.setLayoutProgressStatus(layoutProgressStatus);
            progress.setMarkerProgress(markerProgress);
            progress.setMarkerProgressStatus(markerProgressStatus);
            progress.setCuttingProgress(cuttingProgress);
            progress.setCuttingProgressStatus(cuttingProgressStatus);
            progress.setSewingProgress(sewingProgress);
            progress.setSewingProgressStatus(sewingProgressStatus);
            // 更新印绣花进度
            progress.setEmbroideryProgress(embroideryProgress);
            progress.setEmbroideryProgressStatus(embroideryProgressStatus);
            // 更新物料进度
            progress.setMaterialProgress(materialProgress);
            progress.setMaterialProgressStatus(materialProgressStatus);
        }

        VOUtil.fillCreateSpecial(progress);

        if (existingList.isEmpty()) {
            progress.setCreateTime(now);
            statOrderStageProgressDao.insert(progress);
        } else {
            statOrderStageProgressDao.updateById(progress);
        }
    }

    /**
     * 计算阶段进度显示值
     * <p>
     * 根据流程配置的责任人和完成状态判断进度：
     * - 未分配责任人且未完成：空字符串
     * - 已完成：√已完成
     * - 已分配但未完成：·待完成
     *
     * @param process 流程配置实体，可为 null
     * @return 进度显示值
     */
    private String calcStageProgress(ModelSamplingTaskProocess process) {
        if (process == null) {
            return "";
        }

        if (Objects.equals(process.getModelTaskFlag(), SamplingTaskProocessStatus.COMPLETE.getCode())) {
            return "√已完成";
        }

        if (StrUtil.isBlank(process.getDefaultResponsibilityPersonId())) {
            return "";
        }

        return "·待完成";
    }

    /**
     * 计算阶段进度状态值
     * <p>
     * 根据计划完成时间与实际完成时间（或当前时间）的对比计算进度状态：
     * - 1-正常：按时完成或未到计划时间
     * - 2-延期：超过计划时间但未完成，或完成时间晚于计划时间但不超过7天
     * - 3-超期：超过计划时间7天以上仍未完成，或完成时间晚于计划时间7天以上
     *
     * @param process 流程配置实体，可为 null
     * @return 进度状态值：1-正常 2-延期 3-超期
     */
    private Byte calcStageProgressStatus(ModelSamplingTaskProocess process) {
        // 无流程数据时返回正常状态
        if (process == null) {
            return Byte.valueOf("1");
        }

        // 获取计划完成时间
        LocalDate planFinishDate = process.getPlanFinishDateTime();
        if (planFinishDate == null) {
            // 无计划时间，无法判断，返回正常状态
            return Byte.valueOf("1");
        }

        // 超期 计划时间间隔
        int days = 7;

        // 获取任务状态
        Byte taskStatus = process.getModelTaskFlag();

        // 已完成的任务：比较实际完成时间与计划时间
        if (SamplingTaskProocessStatus.COMPLETE.getCode().equals(taskStatus)) {
            LocalDateTime actualFinishTime = process.getActualFinishTime();
            if (actualFinishTime != null) {
                // 转换为LocalDate进行比较（忽略时间部分）
                LocalDate actualFinishDate = actualFinishTime.toLocalDate();
                int daysDifference = actualFinishDate.compareTo(planFinishDate);

                if (daysDifference <= 0) {
                    // 按时或提前完成：正常
                    return Byte.valueOf("1");
                } else if (daysDifference <= days) {
                    // 延期完成但不超过7天：延期
                    return Byte.valueOf("2");
                } else {
                    // 延期完成超过7天：超期
                    return Byte.valueOf("3");
                }
            }
            // 有完成状态但无实际完成时间，按计划时间判断
        }

        // 未完成的任务：比较当前时间与计划时间
        LocalDate currentDate = LocalDate.now();
        int daysDifference = currentDate.compareTo(planFinishDate);

        if (daysDifference < 0) {
            // 未到计划时间：正常
            return Byte.valueOf("1");
        } else if (daysDifference <= days) {
            // 超过计划时间但不超过7天：延期
            return Byte.valueOf("2");
        } else {
            // 超过计划时间7天以上：超期
            return Byte.valueOf("3");
        }
    }

}
