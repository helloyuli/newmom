package com.cnatii.mom.product.service;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.product.vo.output.DataCalendarSettingGetVo;
import org.springframework.web.multipart.MultipartFile;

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
public interface CalendarSettingDeptService {

    /**
     * 按照条件-查询班组下面的日历-查询整个月
     * @param deptQueryDto
     * @return
     */
    List<DataCalendarSettingGetVo> queryDeptCalendarMonth(CalendarSettingDeptQueryDto deptQueryDto);


    /**
     * 根据传入的时间区间过滤当前班组上班日期
     * @param deptQueryDto
     */
    List<LocalDate> filterDeptCalendar(CalendarSettingDeptQueryDto deptQueryDto);


}
