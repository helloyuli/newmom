package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanViewDto;
import com.cnatii.mom.pdm.entity.SchedulingPlan;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanPutVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 排产计划主表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
public interface SchedulingPlanService {

    /**
     * 根据查询pdm排产计划
     *
     * @param querySchedulingPlanDto 查询dto
     * @return {@link List }<{@link SchedulingPlan }>
     */
    List<SchedulingPlanViewDto> querySchedulePlanList(SchedulingPlanQueryDto querySchedulingPlanDto);

    /**
     * 保存排产计划明细
     *
     * @param addDto 新增dto
     * @return {@link Boolean }
     */
    Boolean createSchedulePlan(SchedulingPlanAddDto addDto);

    /**
     * 批量删除排产计划明细
     *
     * @param putSchedulingPlanVo 更新dto
     * @return {@link Boolean }
     */
    Boolean batchDeleteDateList(SchedulingPlanPutVo putSchedulingPlanVo);

    /**
     * 根据条件导出pdm排产计划
     *
     * @param querySchedulingPlanDto 查询dto
     * @param response 回答
     */
    void exportSchedule(SchedulingPlanQueryDto querySchedulingPlanDto, HttpServletResponse response);
}
