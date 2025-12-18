package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;

import java.util.List;

/**
 * <p>
 * 产前任务-菲票表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
public interface PrePlanConfPrintService {


    /**
     * 更新打印次数
     *
     * @param printIdList 打印id列表
     */
    void updatePrintNum(List<String> printIdList);

    /**
     * 根据ID查询记录
     *
     * @param id 身份证件
     * @return {@link PrePlanConfPrintViewDto }
     */
    PrePlanConfPrintViewDto queryById(String id);
}
