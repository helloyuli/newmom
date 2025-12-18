package com.cnatii.mom.product.service;

import com.cnatii.mom.product.dto.query.MasterPlanQuarterQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterDeliveryViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterViewDto;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSplitPostVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 主计划-季度计划 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanQuarterService {

    Boolean copy(@NotBlank(message = "主计划表主键id不能为空") String id);

    Boolean split(@Valid MasterPlanQuarterSplitPostVo splitPostVo);

    PageInfo<MasterPlanQuarterViewDto> queryMasterPlanQuarterPage(MasterPlanQuarterQueryDto queryMasterPlanQuarterDto);

    Boolean updateItem(@NotBlank String itemId, String teamId, Integer teamAllocationNum, LocalDate planLaunchDate);

    void refreshMasterPlan(List<String> productionNumberList);

    Boolean refreshMasterPlanByIds(@Size(min = 1, message = "请选择要刷新的记录") List<String> idList);

    Boolean scheduleMasterPlanByIds(@Size(min = 1, message = "请选择要刷新的记录") List<String> idList);

    List<MasterPlanQuarterDeliveryViewDto> queryDeliveryList(String id);
}
