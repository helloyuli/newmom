package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;


/**
 * <p>
 * 日历设置表
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@Component
public class DataCalendarSettingClientFallback implements DataCalendarSettingClient {

    @Override
    public List<CalendarSettingViewDto> queryCalendarMonth(CalendarSettingQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<CalendarSettingViewDto> queryList(CalendarSettingQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean initCalendarSetting(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody ObjectNode objectNode) {
        throw new RuntimeException();
    }
}
