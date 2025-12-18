package com.cnatii.mom.common.report.client.fallback;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.report.client.DeliveryStatisticClient;
import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 报工记录表
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Component
public class DeliveryStatisticClientFallback implements DeliveryStatisticClient {
    @Override
    public Boolean deliveryStatisticAnalysis(ReportMatingStatisticQueryDto param) {
        throw new ServiceException("");
    }
}
