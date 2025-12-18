package com.cnatii.mom.pdm.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.pdm.entity.StatSewingProgress;

import java.util.List;

/**
 * <p>
 * 缝制进度中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatSewingProgressService {

    /**
     * 根据查询条件获取缝制进度列表
     *
     * @param wrapper 查询条件
     * @return 缝制进度列表
     */
    List<StatSewingProgress> selectList(LambdaQueryWrapper<StatSewingProgress> wrapper);

    /**
     * 刷新缝制进度统计数据
     * <p>
     * 从缝制报工表获取数据，统计每个班组车工的当日完成样衣数
     */
    void refreshDataStatSewingProgress();

}
