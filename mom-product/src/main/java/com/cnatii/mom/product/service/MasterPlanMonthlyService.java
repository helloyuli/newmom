package com.cnatii.mom.product.service;

/**
 * <p>
 * 主计划-月度计划 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanMonthlyService {

    Object queryAllocationList(String jsonParam);

    void allocationSave(String jsonParam);

    void cleanMonthlyPlanByQuarterId(String quarterId);

    void cleanDailyPlanByMonthlyId(String masterPlanMonthlyId);
}
