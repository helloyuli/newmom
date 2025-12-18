package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.AgencyMonthWagesClientFallback;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 研发机构月工资表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_agency_month_wages", contextId = "AgencyMonthWagesClient", fallback = AgencyMonthWagesClientFallback.class)
public interface AgencyMonthWagesClient {

    /**
     *  统计并新增研发机构月工资表
     *
     * @param addDto 更新
     */
    @PostMapping("/statisticsWages")
    void statisticsWages(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId,
                         @RequestBody AgencyMonthWagesAddDto addDto);

}
