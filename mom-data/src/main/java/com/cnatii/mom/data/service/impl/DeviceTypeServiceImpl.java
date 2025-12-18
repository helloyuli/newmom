package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataDeviceTypeAddDto;
import com.cnatii.mom.common.data.dto.add.DeviceTypeThreadAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDeviceTypeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDeviceTypeQueryDto;
import com.cnatii.mom.common.data.dto.query.DeviceTypeThreadQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDeviceTypeViewDto;
import com.cnatii.mom.common.data.dto.view.DeviceTypeThreadViewDto;
import com.cnatii.mom.common.enums.data.ThreadTypeEnum;
import com.cnatii.mom.data.biz.DeviceTypeBiz;
import com.cnatii.mom.data.biz.DeviceTypeThreadBiz;
import com.cnatii.mom.data.entity.DeviceType;
import com.cnatii.mom.data.entity.DeviceTypeThread;
import com.cnatii.mom.data.mapper.DeviceTypeMapper;
import com.cnatii.mom.data.mapper.DeviceTypeThreadMapper;
import com.cnatii.mom.data.service.DeviceTypeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 设备类型表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@Service
public class DeviceTypeServiceImpl implements DeviceTypeService {

    // 线程配置相关常量
    private static final String KEY_SURFACE_THREAD_COUNT = "surfaceThreadCount";
    private static final String KEY_BOTTOM_THREAD_COUNT = "bottomThreadCount";
    private static final String KEY_DATA_SOURCE = "dataSource";
    private static final String KEY_SURFACE_THREAD_PREFIX = "surfaceThread";
    private static final String KEY_BOTTOM_THREAD_PREFIX = "bottomThread";

    @Resource
    private DeviceTypeBiz deviceTypeBiz;
    @Resource
    private DeviceTypeThreadBiz deviceTypeThreadBiz;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean add(DataDeviceTypeAddDto addDto) {
        // 保存设备类型基本信息
        String deviceId = IdUtil.getSnowflakeNextIdStr();
        DeviceType deviceType = DeviceTypeMapper.INSTANCE.addDto2Entity(addDto);
        deviceType.setId(deviceId);
        deviceTypeBiz.save(deviceType);

        // 处理线材配置数据
        List<DeviceTypeThreadAddDto> deviceTypeThreadList = buildDeviceTypeThreads(deviceId, addDto.getThreadsJson());
        if (CollUtil.isNotEmpty(deviceTypeThreadList)) {
            deviceTypeThreadBiz.batchAdd(deviceTypeThreadList);
        }

        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(DataDeviceTypeModifyDto modifyDto) {
        // 更新设备类型基本信息
        deviceTypeBiz.update(modifyDto);

        if (modifyDto.getThreadsJson() != null) {
            // 先删除该设备类型的所有线材配置
            List<DeviceTypeThread> currDeviceTypeThreadList = deviceTypeThreadBiz.queryList(DeviceTypeThreadQueryDto.builder()
                    .deviceTypeId(modifyDto.getId())
                    .build());
            if (CollUtil.isNotEmpty(currDeviceTypeThreadList)) {
                deviceTypeThreadBiz.removeBatchByIds(currDeviceTypeThreadList.stream().map(DeviceTypeThread::getId).toList());
            }

            // 重新创建线材配置数据
            List<DeviceTypeThreadAddDto> deviceTypeThreadList = buildDeviceTypeThreads(modifyDto.getId(), modifyDto.getThreadsJson());
            if (CollUtil.isNotEmpty(deviceTypeThreadList)) {
                deviceTypeThreadBiz.batchAdd(deviceTypeThreadList);
            }
        }

        return true;
    }

    /**
     * 构建设备线程列表
     */
    private List<DeviceTypeThreadAddDto> buildDeviceTypeThreads(String deviceId, String threadsJson) {
        try {
            if (CharSequenceUtil.isBlank(threadsJson)) {
                return List.of();
            }

            JSONObject jsonObject0 = JSONUtil.parseObj(threadsJson);

            Integer surfaceThreadCount = jsonObject0.getInt(KEY_SURFACE_THREAD_COUNT);
            Integer bottomThreadCount = jsonObject0.getInt(KEY_BOTTOM_THREAD_COUNT);
            if (surfaceThreadCount == null || bottomThreadCount == null || surfaceThreadCount <= 0 || bottomThreadCount <= 0) {
                throw new ServiceException("线材配置数据有误");
            }

            JSONArray dataSource = jsonObject0.getJSONArray(KEY_DATA_SOURCE);
            if (dataSource == null || dataSource.size() != 2) {
                throw new ServiceException("线材配置数据有误");
            }

            JSONObject currJson = dataSource.getJSONObject(0);
            JSONObject originalJson = dataSource.getJSONObject(1);

            // 验证personId字段是否存在（根据业务逻辑要求）
            String currPersonId = currJson.getStr("personId");
            String originalPersonId = originalJson.getStr("personId");
            if (CharSequenceUtil.isBlank(currPersonId) || CharSequenceUtil.isBlank(originalPersonId)) {
                throw new ServiceException("线材配置数据缺少personId字段");
            }

            List<DeviceTypeThreadAddDto> deviceTypeThreadList = new ArrayList<>();

            // 处理面线数据
            processThreadData(deviceId, currJson, originalJson, surfaceThreadCount, KEY_SURFACE_THREAD_PREFIX, ThreadTypeEnum.FACE.getCode(), deviceTypeThreadList);

            // 处理底线数据
            processThreadData(deviceId, currJson, originalJson, bottomThreadCount, KEY_BOTTOM_THREAD_PREFIX, ThreadTypeEnum.BOTTOM.getCode(), deviceTypeThreadList);

            return deviceTypeThreadList;
        } catch (Exception e) {
            throw new ServiceException("解析线材配置数据失败");
        }
    }


    /**
     * 通用线程数据处理方法
     */
    private void processThreadData(String deviceId, JSONObject currJson, JSONObject oriJson,
                                   Integer threadCount, String threadKeyPrefix, String threadType,
                                   List<DeviceTypeThreadAddDto> threadList) {
        for (int i = 1; i <= threadCount; i++) {
            BigDecimal currUsage = currJson.getBigDecimal(threadKeyPrefix + i);
            BigDecimal originalUsage = oriJson.getBigDecimal(threadKeyPrefix + i);

            DeviceTypeThreadAddDto threadDto = DeviceTypeThreadAddDto.builder()
                    .threadType(threadType)
                    .deviceTypeId(deviceId)
                    .currentUsage(currUsage)
                    .originalUsage(originalUsage)
                    .sort(i)
                    .build();

            threadList.add(threadDto);
        }
    }

    /**
     * 构建线程数据的JSON字符串
     */
    private String buildThreadsJson(List<DeviceTypeThreadViewDto> threads) {
        try {
            // 按类型分组统计线材数量
            long surfaceThreadCount = threads.stream()
                    .filter(t -> ThreadTypeEnum.FACE.getCode().equals(t.getThreadType()))
                    .count();
            long bottomThreadCount = threads.stream()
                    .filter(t -> ThreadTypeEnum.BOTTOM.getCode().equals(t.getThreadType()))
                    .count();

            // 创建数据源
            JSONObject currJson = new JSONObject();
            JSONObject oriJson = new JSONObject();

            // 添加personId字段（根据业务逻辑，第一个数据源为"总长"，第二个为"原总长"）
            currJson.set("key", "1");
            currJson.set("personId", "总长");
            oriJson.set("key", "2");
            oriJson.set("personId", "原总长");

            // 填充面线数据
            threads.stream()
                    .filter(t -> ThreadTypeEnum.FACE.getCode().equals(t.getThreadType()))
                    .forEach(t -> {
                        int index = getThreadIndex(t, threads, ThreadTypeEnum.FACE.getCode());
                        currJson.set(KEY_SURFACE_THREAD_PREFIX + index, t.getCurrentUsage());
                        oriJson.set(KEY_SURFACE_THREAD_PREFIX + index, t.getOriginalUsage());
                    });

            // 填充底线数据
            threads.stream()
                    .filter(t -> ThreadTypeEnum.BOTTOM.getCode().equals(t.getThreadType()))
                    .forEach(t -> {
                        int index = getThreadIndex(t, threads, ThreadTypeEnum.BOTTOM.getCode());
                        currJson.set(KEY_BOTTOM_THREAD_PREFIX + index, t.getCurrentUsage());
                        oriJson.set(KEY_BOTTOM_THREAD_PREFIX + index, t.getOriginalUsage());
                    });

            // 构建数据源数组
            JSONArray dataSource = new JSONArray();
            dataSource.add(currJson);
            dataSource.add(oriJson);

            // 构建主JSON对象
            JSONObject mainJson = new JSONObject();
            mainJson.set(KEY_SURFACE_THREAD_COUNT, (int) surfaceThreadCount);
            mainJson.set(KEY_BOTTOM_THREAD_COUNT, (int) bottomThreadCount);
            mainJson.set(KEY_DATA_SOURCE, dataSource);

            return mainJson.toString();
        } catch (Exception e) {
            throw new ServiceException("构建线程数据JSON失败");
        }
    }

    /**
     * 获取同类型线程中的索引
     */
    private int getThreadIndex(DeviceTypeThreadViewDto thread, List<DeviceTypeThreadViewDto> threads, String threadType) {
        // 如果存在 sort 字段，优先使用 sort 字段排序
        if (thread.getSort() != null) {
            return thread.getSort();
        }

        return (int) threads.stream()
                .filter(t -> threadType.equals(t.getThreadType()))
                .sorted((a, b) -> {
                    // 优先使用 sort 字段排序
                    if (a.getSort() != null && b.getSort() != null) {
                        return a.getSort().compareTo(b.getSort());
                    }
                    // 如果 sort 为空，则按 ID 排序作为后备
                    return a.getId().compareTo(b.getId());
                })
                .takeWhile(t -> !t.getId().equals(thread.getId()))
                .count() + 1;
    }

    @Override
    public PageInfo<DataDeviceTypeViewDto> queryDeviceTypePage(DataDeviceTypeQueryDto queryDeviceTypeDto) {
        // 查询设备类型基本信息
        PageInfo<DataDeviceTypeViewDto> pageInfo = deviceTypeBiz.queryDeviceTypePage(queryDeviceTypeDto);

        // 填充设备类型线材配置信息
        enrichDeviceTypeWithThreads(pageInfo);

        return pageInfo;
    }

    /**
     * 填充设备类型的线材配置信息
     */
    private void enrichDeviceTypeWithThreads(PageInfo<DataDeviceTypeViewDto> pageInfo) {
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return;
        }

        List<DataDeviceTypeViewDto> deviceTypeViewList = pageInfo.getList();

        // 查询线材配置数据
        List<DeviceTypeThreadViewDto> allThreadViewList = queryDeviceTypeThreads(deviceTypeViewList);

        // 设置每个设备类型的线材配置
        if (CollUtil.isNotEmpty(allThreadViewList)) {

            // 设置每个设备类型的线材配置（按sort字段排序）
            deviceTypeViewList.forEach(deviceTypeView -> {
                List<DeviceTypeThreadViewDto> threads = allThreadViewList.stream()
                        .filter(thread -> deviceTypeView.getId().equals(thread.getDeviceTypeId()))
                        .sorted((a, b) -> {
                            // 优先按threadType排序，面线优先于底线
                            int typeCompare = a.getThreadType().compareTo(b.getThreadType());
                            if (typeCompare != 0) {
                                return typeCompare;
                            }
                            // 然后按sort字段排序
                            if (a.getSort() != null && b.getSort() != null) {
                                return a.getSort().compareTo(b.getSort());
                            }
                            // 如果sort为空，按ID排序
                            return a.getId().compareTo(b.getId());
                        })
                        .toList();
                deviceTypeView.setThreads(threads);
            });

            // 生成 threadsJson 字段
            deviceTypeViewList.forEach(deviceTypeView -> {
                List<DeviceTypeThreadViewDto> threads = deviceTypeView.getThreads();
                if (CollUtil.isNotEmpty(threads)) {
                    String threadsJson = buildThreadsJson(threads);
                    deviceTypeView.setThreadsJson(threadsJson);
                }
            });
        }
    }

    /**
     * 查询设备类型的线材配置数据
     */
    private List<DeviceTypeThreadViewDto> queryDeviceTypeThreads(List<DataDeviceTypeViewDto> deviceTypeViewList) {
        List<String> deviceIds = deviceTypeViewList.stream()
                .map(DataDeviceTypeViewDto::getId)
                .toList();

        List<DeviceTypeThread> deviceTypeThreadList = deviceTypeThreadBiz.queryList(
                DeviceTypeThreadQueryDto.builder()
                        .deviceTypeIdList(deviceIds)
                        .build());

        if (CollUtil.isNotEmpty(deviceTypeThreadList)) {
            return DeviceTypeThreadMapper.INSTANCE.entityList2ViewDtoList(deviceTypeThreadList);
        }

        return new ArrayList<>();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(String id) {
        deviceTypeBiz.delete(id);

        List<DeviceTypeThread> deviceTypeThreadList = deviceTypeThreadBiz.queryList(DeviceTypeThreadQueryDto.builder()
                .deviceTypeId(id)
                .build());
        if (CollUtil.isNotEmpty(deviceTypeThreadList)) {
            deviceTypeThreadBiz.removeBatchByIds(deviceTypeThreadList.stream().map(DeviceTypeThread::getId).toList());
        }
        return true;
    }


}
