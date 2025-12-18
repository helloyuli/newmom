package com.cnatii.mom.hanger.service;


import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulStatisticsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulStatisticsViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 吊挂返修处理统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
public interface OverhaulStatisticsService {


    /**
     * 新增记录
     *
     * @param addDto 添加dto
     */
    void create(OverhaulStatisticsAddDto addDto);

    /**
     * 吊挂返修处理统计表(分页查询)
     * @param queryOverhaulStatisticsDto
     * @return
     */
    PageInfo<OverhaulStatisticsViewDto> queryOverhaulStatisticsPage(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto);

    /**
     * 导出吊挂返修处理统计表
     * @param overhaulStatisticsQueryDto
     * @param response
     */
    void export(OverhaulStatisticsQueryDto overhaulStatisticsQueryDto, HttpServletResponse response);
}
