package com.cnatii.mom.pdm.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.pdm.entity.StatWorkProgress;

import java.util.List;

/**
 * <p>
 * 工作进度统计中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatWorkProgressService {

    /**
     * 根据查询条件获取工作进度列表
     *
     * @param wrapper 查询条件
     * @return 工作进度列表
     */
    List<StatWorkProgress> selectList(LambdaQueryWrapper<StatWorkProgress> wrapper);

    /**
     * 刷新工作进度统计数据
     *
     * @param roleType 角色类型：CUTTING_TEAM,MERCHANDISER,PATTERN_MASTER,MARKER_MASTER
     */
    void refreshDataStatWorkProgress(String roleType);
}
