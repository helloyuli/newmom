package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataCalendarSettingClientFallback;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 日历设置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/calendarSetting", contextId = "DataCalendarSettingClient", fallback = DataCalendarSettingClientFallback.class)
public interface DataCalendarSettingClient {

    /**
     * 按照条件查询日期设置
     * @param queryDto
     */
    @PostMapping("/queryCalendarMonth")
    List<CalendarSettingViewDto> queryCalendarMonth(@RequestBody CalendarSettingQueryDto queryDto);

    @PostMapping("/queryList")
    List<CalendarSettingViewDto> queryList(@RequestBody CalendarSettingQueryDto queryDto);


    /**
     * 初始化日历
     * @param objectNode 日期
     * @return
     */
    @PostMapping("/initCalendarSetting")
    Boolean initCalendarSetting(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody ObjectNode objectNode);
}
