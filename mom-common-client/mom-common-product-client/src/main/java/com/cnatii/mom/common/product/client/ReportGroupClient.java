package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ReportGroupClientFallback;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 报工汇总表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productReportGroup", contextId = "ReportGroupClient", fallback = ReportGroupClientFallback.class)
public interface ReportGroupClient {

    /**
     * 统计报工记录数据
     *
     * @param date
     * @return
     */
    @GetMapping(value = "/recordGroup")
    Boolean recordGroup(@RequestParam("date") String date);

    /**
     * 获取统计报工记录数据
     *
     * @param queryReportGroupDto
     * @return
     */
    @PostMapping("/queryList")
    List<ReportGroupViewDto> queryList(@RequestBody ReportGroupQueryDto queryReportGroupDto);

    /**
     * @param list
     * @return
     */
    @PostMapping("/batchUpdate")
    Boolean batchUpdate(@RequestBody List<ReportGroupViewDto> list);
}
