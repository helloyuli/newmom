package com.cnatii.mom.system.service;


import com.cnatii.mom.common.system.dto.query.UserUsedDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyViewDto;
import com.cnatii.mom.system.vo.export.UserUsedMenuVo;
import com.cnatii.mom.system.vo.query.UserUsedDailyQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
public interface UserUsedDailyService {

    /**
     * 分页查询列表
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 列表
     */
    PageInfo<UserUsedDailyViewDto> queryUserUsedDailySummaryPage(UserUsedDailyQueryDto queryUserUsedDailyDto);

    /**
     * 导出报表
     *
     * @param param
     * @param response
     */
    void exportReport(UserUsedDailyQueryVo param, HttpServletResponse response);

    /**
     * 导出汇总报表
     *
     * @param param
     * @param response
     */
    void exportSummaryReport(UserUsedDailyQueryVo param, HttpServletResponse response);

    /**
     * 导出菜单报表
     *
     * @param param
     * @param response
     */
    void exportMenuReport(UserUsedDailyQueryVo param, HttpServletResponse response);

    /**
     * 菜单报表
     * @param tenantId
     * @param start
     * @param end
     * @return
     */
    List<UserUsedMenuVo> getUsedMenuReport(String tenantId, LocalDate start, LocalDate end);
}
