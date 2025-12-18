package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskEmbroideryViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 开发订单印绣花任务表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
public interface ModelSamplingTaskEmbroideryService {

    /**
     * 获取开发订单印绣花任务表列表
     *
     * @param queryDto 查询参数
     * @return 开发订单印绣花任务表列表
     */
    PageInfo<ModelSamplingTaskEmbroideryViewDto> queryModelSamplingTaskEmbroideryPage(ModelSamplingTaskEmbroideryQueryDto queryDto);

    /**
     *  批量删除开发订单印绣花任务表详情
     *
     * @param idList ids
     * @return {@link Boolean }
     */
    Boolean batchDelete(List<String> idList);

    /**
     * 批量修改日期信息
     *
     * @param idList            id列表
     * @param sendOutTime       送出时间字符串（可选，空字符串表示清空）
     * @param expectRecycleTime 预计回期字符串（可选，空字符串表示清空）
     * @param actualRecycleTime 实际回期字符串（可选，空字符串表示清空）
     * @return {@link Boolean }
     */
    Boolean batchUpdateDates(List<String> idList, String sendOutTime, String expectRecycleTime, String actualRecycleTime);

    /**
     * 导出开发订单印绣花任务表列表
     *
     * @param queryVo2Dto 筛选条件
     */
    void export(ModelSamplingTaskEmbroideryQueryDto queryVo2Dto, HttpServletResponse response);
}

