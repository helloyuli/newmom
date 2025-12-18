package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductCalendarSettingDeptClientFallback;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 班组部门-日历设置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_calendar_setting_dept", contextId = "ProductCalendarSettingDeptClient", fallback = ProductCalendarSettingDeptClientFallback.class)
public interface ProductCalendarSettingDeptClient {

    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryModel")
    CalendarSettingDeptViewDto queryModel(@RequestBody CalendarSettingDeptQueryDto queryDto);

    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<CalendarSettingDeptViewDto> queryList(@RequestBody CalendarSettingDeptQueryDto queryDto);

    /**
     * 根据产线查询班组部门上班日期
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/filterDeptCalendarByLineId")
    List<LocalDate> filterDeptCalendarByLineId(@RequestBody CalendarSettingDeptQueryDto queryDto);

    @PutMapping("/update")
    Boolean update(@RequestBody CalendarSettingDeptModifyDto modifyDto);

    @PostMapping("/add")
    Boolean add(@RequestBody CalendarSettingDeptAddDto addDto);
}
