package com.cnatii.mom.pdm.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.pdm.entity.StatOrderStageProgress;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 订单阶段进度中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatOrderStageProgressService {

    /**
     * 根据查询条件获取订单阶段进度列表
     *
     * @param wrapper 查询条件
     * @return 订单阶段进度列表
     */
    List<StatOrderStageProgress> selectList(LambdaQueryWrapper<StatOrderStageProgress> wrapper);

    /**
     * 根据查询条件获取订单阶段进度分页信息
     *
     * @param entities 实体列表
     * @return 分页信息
     */
    PageInfo<StatOrderStageProgress> getPageInfo(List<StatOrderStageProgress> entities);

    /**
     * 刷新订单阶段进度统计数据
     * <p>
     * 从开发订单表获取数据，统计每个订单在各阶段的进度状态，
     * 保存到中间表供大屏查询使用。
     * <p>
     * 刷新范围：前三个月创建的开发订单
     * 过滤条件：排除已完成、取消、中止的订单
     */
    void refreshDataStatOrderStageProgress();

}
