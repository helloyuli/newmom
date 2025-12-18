package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductCalendarSettingDeptClient;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;


/**
 * <p>
 * 班组部门-日历设置表
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@Component
public class ProductCalendarSettingDeptClientFallback implements ProductCalendarSettingDeptClient {


    @Override
    public CalendarSettingDeptViewDto queryModel(CalendarSettingDeptQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<CalendarSettingDeptViewDto> queryList(CalendarSettingDeptQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<LocalDate> filterDeptCalendarByLineId(CalendarSettingDeptQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean update(CalendarSettingDeptModifyDto modifyDto) {
        return false;
    }

    @Override
    public Boolean add(CalendarSettingDeptAddDto addDto) {
        return false;
    }
}
