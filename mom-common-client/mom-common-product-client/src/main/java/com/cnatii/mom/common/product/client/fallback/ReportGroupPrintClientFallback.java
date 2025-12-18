package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ReportGroupPrintClient;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 报工汇总查询表
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@Component
public class ReportGroupPrintClientFallback implements ReportGroupPrintClient {

    @Override
    public Boolean recordGroup(String date) {
        throw new RuntimeException("访问接口异常");
    }
}
