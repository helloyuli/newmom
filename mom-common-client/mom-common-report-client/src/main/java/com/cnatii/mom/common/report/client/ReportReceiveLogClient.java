package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.dto.modify.ReceiveLogSyncProductionDate;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_receive_log", contextId = "ReportReceiveLogClient")
public interface ReportReceiveLogClient {
    @PostMapping("/queryList")
    List<ReceiveLogViewDto> queryList(@RequestBody ReceiveLogQueryDto queryDto);

    /**
     * 同步生产时间
     *
     * @param vo
     * @return
     */
    @PostMapping("/syncProductionDate")
    void syncProductionDate(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody ReceiveLogSyncProductionDate vo);

    /**
     * 新增
     *
     * @param list
     * @return
     */
    @PostMapping("/addList")
    void addList(@RequestBody List<ReceiveLogViewDto> list);

}
