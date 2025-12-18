package com.cnatii.mom.product.service;

import com.cnatii.mom.product.vo.output.MasterPlanDailyGanttGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanDailyGanttQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;

/**
 * <p>
 * 主计划-日计划 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanDailyService {

    PageInfo<MasterPlanDailyGanttGetVo> queryMasterPlanGanttDailyPage(@Valid MasterPlanDailyGanttQueryVo planDailyGanttQueryVo);
}
