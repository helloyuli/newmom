package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
public interface DeliveryStatisticItemService {

    /**
     * 配套统计项分析
     *
     * @param param
     */
    void deliveryStatisticAnalysis(ReportMatingStatisticQueryDto param);
}
