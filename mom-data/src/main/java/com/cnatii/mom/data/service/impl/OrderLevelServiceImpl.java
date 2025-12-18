package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataOrderLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataOrderLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.data.biz.BrandBiz;
import com.cnatii.mom.data.biz.OrderLevelBiz;
import com.cnatii.mom.data.biz.WorkshopBiz;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.entity.OrderLevel;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.service.OrderLevelService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 订单系数 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class OrderLevelServiceImpl implements OrderLevelService {

    private final OrderLevelBiz biz;

    @Resource
    private WorkshopBiz workshopBiz;

    @Resource
    private BrandBiz brandBiz;

    @Autowired
    public OrderLevelServiceImpl(OrderLevelBiz biz) {
        this.biz = biz;
    }

    /**
     * 新增订单系数    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertOrderLevel(DataOrderLevelAddDto addDto) {
        List<OrderLevel> orderLevels = biz.queryList(DataOrderLevelQueryDto.builder().build());
        if (!checkInterval(orderLevels, addDto.getOrderNumberBegin(), addDto.getOrderNumberEnd())) {
            throw new ServiceException("订单系数起止区间存在重叠");
        }
        return biz.add(addDto);
    }

    /**
     * 修改订单系数    实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateOrderLevel(DataOrderLevelModifyDto modifyDto) {
        DataOrderLevelQueryDto levelQueryDto = DataOrderLevelQueryDto.builder().neId(modifyDto.getId()).build();
        List<OrderLevel> orderLevelList = biz.queryList(levelQueryDto);
        if (!checkInterval(orderLevelList, modifyDto.getOrderNumberBegin(), modifyDto.getOrderNumberEnd())) {
            throw new ServiceException("订单系数起止区间存在重叠");
        }
        return biz.update(modifyDto);
    }


    /**
     * 检查添加或修改的间隔
     *
     * @param orderNumberBegin 订单号开始
     * @param orderNumberEnd   订单号结束
     * @return {@link Boolean}
     */
    private Boolean checkInterval( List<OrderLevel> orderLevels, Integer orderNumberBegin, Integer orderNumberEnd) {
        if (CollUtil.isEmpty(orderLevels)) {
            return true;
        }
        // 当结束值为空时，只需要检查开始值是否与现有区间冲突
        if (orderNumberEnd == null) {
            // 检查开始值是否在任何现有区间内
            for (OrderLevel level : orderLevels) {
                Integer begin = level.getOrderNumberBegin();
                Integer end = level.getOrderNumberEnd();

                // 如果现有区间有结束值，且新开始值在该区间内
                if (end != null && orderNumberBegin >= begin && orderNumberBegin <= end) {
                    return false;
                }
            }
            return true;
        }

        //获取已存数据的最大值
        Integer maxNum = orderLevels.stream().map(OrderLevel::getOrderNumberEnd).max(Comparator.comparing(i -> i)).orElse(0);
        Integer minNum = orderLevels.stream().map(OrderLevel::getOrderNumberBegin).min(Comparator.comparing(i -> i)).orElse(0);
        if (orderNumberBegin > maxNum || orderNumberEnd < minNum) {
            return true;
        }
        //当新增的区间在已存的区间内，用所有有效区间判断是否符合，不符合则区间定义有误
        for (int i = 0; i < orderLevels.size() - 1; i++) {
            if (orderLevels.get(i + 1).getOrderNumberBegin() - orderLevels.get(i).getOrderNumberEnd() == 1) {
                continue;
            }
            if (orderLevels.get(i).getOrderNumberEnd() < orderNumberBegin &&
                    orderLevels.get(i + 1).getOrderNumberBegin() > orderNumberEnd) {
                return true;
            }
        }
        return false;

    }


    /**
     *  同安-新增订单系数
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean taInsertOrderLevel(DataOrderLevelAddDto addDto) {
        List<String> workshopIdList = addDto.getWorkshopIdList();
        String brandId = addDto.getBrandId();

        // 查询品牌信息（提前查询，为checkSign提供品牌名称）
        Brand brand = brandBiz.queryByModel(DataBrandQueryDto.builder().id(brandId).enableFlag(1).build());
        if (brand == null) {
            throw new ServiceException("品牌不存在或者未启用请检查！");
        }
        String brandName = brand.getBrandName();

        // 获取工段信息（提前查询，为checkSign提供工段名称）
        List<Workshop> workshops = getWorkShopName(workshopIdList);
        Map<String, String> workshopMap = workshops.stream().collect(Collectors.toMap(Workshop::getId, Workshop::getName));
        List<String> workshopNames = workshops.stream().map(Workshop::getName).collect(Collectors.toList());

        // ✅ 这里会进行null检查，使用动态的品牌名称和工段名称
        checkSign(addDto.getOrderNumberBegin(), addDto.getOrderNumberEnd(), brandName, workshopNames);

        addDto.setWorkshopId(workshops.stream().map(Workshop::getId).collect(Collectors.joining(",")));
        addDto.setWorkshopName(workshops.stream().map(Workshop::getName).collect(Collectors.joining(",")));
        addDto.setBrandName(brandName);

        // 查询对应的区间列表
        DataOrderLevelQueryDto queryDto = DataOrderLevelQueryDto.builder().brandId(brandId).build();
        checkOrderRange(addDto.getOrderNumberBegin(), addDto.getOrderNumberEnd(), queryDto, workshopIdList, workshopMap);


        return biz.add(addDto);
    }

    /**
     *  同安-检查签名
     *
     * @param brandId 品牌
     * @param workshopIdList 工段
     */
    private void checkSign(Integer orderNumberBegin, Integer orderNumberEnd, String brandName, List<String> workshopNames) {
        if (StrUtil.isBlank(brandName) || CollUtil.isEmpty(workshopNames)) {
            throw new ServiceException("品牌或工段是必填项,不能为空！");
        }

        // 新增：检查订单系数数量起止的null值
        if (orderNumberBegin == null) {
            throw new ServiceException(brandName + "品牌" + String.join(",", workshopNames) + "工段数量起为空，请先维护");
        }
        if (orderNumberEnd == null) {
            throw new ServiceException(brandName + "品牌" + String.join(",", workshopNames) + "工段数量止为空，请先维护");
        }

        // 校验数量起和数量止
        if (orderNumberBegin != null && orderNumberEnd != null && orderNumberBegin > orderNumberEnd){
            throw new ServiceException("订单系数数量起止区间有误");
        }
    }

    /**
     * 同安-修改订单系数
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean taUpdateOrderLevel(DataOrderLevelModifyDto modifyDto) {
        // 查询当前数据
        OrderLevel orderLevel = biz.queryById(modifyDto.getId());
        if (orderLevel == null) {
            throw new ServiceException("数据不存在");
        }

        List<String> workshopIdList = modifyDto.getWorkshopIdList();
        String brandId = modifyDto.getBrandId();

        // 查询品牌信息（提前查询，为checkSign提供品牌名称）
        Brand brand = brandBiz.queryByModel(DataBrandQueryDto.builder().id(brandId).enableFlag(1).build());
        if (brand == null) {
            throw new ServiceException("品牌不存在或者未启用请检查！");
        }
        String brandName = brand.getBrandName();

        // 获取工段信息（提前查询，为checkSign提供工段名称）
        List<Workshop> workshops = getWorkShopName(workshopIdList);
        List<String> workshopNames = workshops.stream().map(Workshop::getName).collect(Collectors.toList());

        // ✅ 这里会进行null检查，使用动态的品牌名称和工段名称
        checkSign(modifyDto.getOrderNumberBegin(), modifyDto.getOrderNumberEnd(), brandName, workshopNames);

        Map<String, String> workshopMap = workshops.stream().collect(Collectors.toMap(Workshop::getId, Workshop::getName));
        modifyDto.setWorkshopId(workshops.stream().map(Workshop::getId).collect(Collectors.joining(",")));
        modifyDto.setWorkshopName(workshops.stream().map(Workshop::getName).collect(Collectors.joining(",")));

        // 校验区间
        DataOrderLevelQueryDto queryDto = DataOrderLevelQueryDto.builder().neId(orderLevel.getId()).brandId(brandId).build();
        checkOrderRange(modifyDto.getOrderNumberBegin(), modifyDto.getOrderNumberEnd(), queryDto, workshopIdList, workshopMap);

        if (!Objects.equals(orderLevel.getBrandId(), brandId)) {
            modifyDto.setBrandName(brandName);
        }

        return biz.update(modifyDto);
    }

    /**
     * 同安-检查工段区间
     *
     * @param queryDto       查询dto
     * @param workshopIdList 工段列表
     * @param workshopMap    工段Map
     */
    private void checkOrderRange(Integer orderNumberBegin, Integer orderNumberEnd,
                                 DataOrderLevelQueryDto queryDto,
                                 List<String> workshopIdList,
                                 Map<String, String> workshopMap) {
        List<OrderLevel> orderLevelList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(orderLevelList)) {
            return;
        }
        List<OrderLevel> copyOrderLevelList = new ArrayList<>();
        for (OrderLevel level : orderLevelList) {
            // 拆分对应的工段
            String[] workshopIds = level.getWorkshopId().split(",");
            for (String workshopId : workshopIds) {
                if (!workshopIdList.contains(workshopId)) {
                    continue;
                }
                String workshopMapName = workshopMap.getOrDefault(workshopId, "");
                copyOrderLevelList.add(OrderLevel.builder()
                        .workshopId(workshopId)
                        .orderNumberBegin(level.getOrderNumberBegin())
                        .orderNumberEnd(level.getOrderNumberEnd())
                        .workshopName(workshopMapName)
                        .build());
            }
        }

        if (CollUtil.isNotEmpty(copyOrderLevelList)) {
            Map<String, List<OrderLevel>> OrderLevelGroup = copyOrderLevelList.stream()
                    .collect(Collectors.groupingBy(OrderLevel::getWorkshopId));
            for (Map.Entry<String, List<OrderLevel>> levelEntry : OrderLevelGroup.entrySet()) {
                List<OrderLevel> value = levelEntry.getValue();
                if (!checkInterval(value, orderNumberBegin, orderNumberEnd)) {
                    throw new ServiceException("工段: " + value.get(0).getWorkshopName() + ", " +
                            "区间[" + orderNumberBegin + "-" + orderNumberEnd + "]与现有区间冲突");
                }
            }
        }
    }

    /**
     * 查询订单系数分页
     *
     * @param queryOrderLevelDto 查询dto
     * @return {@link PageInfo }<{@link DataOrderLevelViewDto }>
     */
    @Override
    public PageInfo<DataOrderLevelViewDto> queryOrderLevelPage(DataOrderLevelQueryDto queryOrderLevelDto) {
        PageInfo<DataOrderLevelViewDto> pageInfo = biz.queryOrderLevelPage(queryOrderLevelDto);
        if (pageInfo == null) {
            return null;
        }
        List<DataOrderLevelViewDto> viewDtoList = pageInfo.getList();
        for (DataOrderLevelViewDto dataOrderLevelViewDto : viewDtoList) {
            String workshopId = dataOrderLevelViewDto.getWorkshopId();
            if (StrUtil.isNotBlank(workshopId)) {
                dataOrderLevelViewDto.setWorkshopIdList(Arrays.asList(workshopId.split(",")));
            }

        }

        return pageInfo;
    }

    /**
     * 获取工段名称
     *
     * @param workshopIdList 工段id列表
     * @return {@link String }
     */
    private List<Workshop>  getWorkShopName(List<String> workshopIdList) {
        List<Workshop> workshopList = workshopBiz.queryList(DataWorkshopQueryDto.
                builder().idList(workshopIdList).build());
        if (CollUtil.isEmpty(workshopList)) {
            throw new ServiceException("工段不存在");
        }
        return workshopList;
    }


    /**
     * 获取订单系数列表
     *
     * @param levelQueryDto 查询dto
     * @return {@link List }<{@link OrderLevel }>
     */
    private List<String> getOrderLevels(DataOrderLevelQueryDto levelQueryDto, List<String> workshopIdList) {
        List<OrderLevel> orderLevelList = biz.queryList(levelQueryDto);
        if (CollUtil.isEmpty(orderLevelList)) {
            return null;
        }
        List<String> workShopIdList = new ArrayList<>();
        for (OrderLevel orderLevel : orderLevelList) {
            String workshopId = orderLevel.getWorkshopId();
            if (StrUtil.isNotBlank(workshopId)) {
                workShopIdList.addAll(Arrays.asList(workshopId.split(",")));
            }
        }

        // 过滤出目标工段
        return workShopIdList.stream()
                .filter(workshopIdList::contains).collect(Collectors.toList());
    }

}
