package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ReportGroupPrintClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * <p>
 * 报工汇总查询表 服务类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-17
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/reportGroupPrint", contextId = "com.cnatii.mom.common.product.client.ReportGroupPrintClient", fallback = ReportGroupPrintClientFallback.class)
public interface ReportGroupPrintClient {

    /**
     * 统计报工记录数据
     *
     * @param date
     * @return
     */
    @GetMapping(value = "/group")
    Boolean recordGroup(@RequestParam("date") String date);

}
