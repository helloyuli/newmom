package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.AgencyMonthWagesClient;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 研发机构月工资表
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Component
public class AgencyMonthWagesClientFallback implements AgencyMonthWagesClient {
    @Override
    public void statisticsWages(String jobTenantId, AgencyMonthWagesAddDto addDto) {
        throw new RuntimeException();
    }
}
