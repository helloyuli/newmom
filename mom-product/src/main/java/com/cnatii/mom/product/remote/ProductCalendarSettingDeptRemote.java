package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.product.biz.CalendarSettingDeptBiz;
import com.cnatii.mom.product.entity.CalendarSettingDept;
import com.cnatii.mom.product.mapper.CalendarSettingDeptMapper;
import com.cnatii.mom.product.service.CalendarSettingDeptService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

/**
 * @program: mom_git
 * @description:
 * @author: sxm
 * @create: 2024-08-06 17:27
 **/
@RestController
@RequestMapping("/remote/product_calendar_setting_dept")
public class ProductCalendarSettingDeptRemote {

    @Resource
    CalendarSettingDeptBiz biz;

    @Resource
    CalendarSettingDeptService service;

    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryModel")
    CalendarSettingDeptViewDto queryModel(@RequestBody CalendarSettingDeptQueryDto queryDto) {
        CalendarSettingDept calendarSettingDept = biz.queryByModel(queryDto);
        return CalendarSettingDeptMapper.INSTANCE.entity2ViewDto(calendarSettingDept);
    }


    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<CalendarSettingDeptViewDto> queryList(@RequestBody CalendarSettingDeptQueryDto queryDto) {
        List<CalendarSettingDept> calendarSettingDepts = biz.queryList(queryDto);
        return CalendarSettingDeptMapper.INSTANCE.entityList2ViewDtoList(calendarSettingDepts);
    }

    @PostMapping("/filterDeptCalendarByLineId")
    List<LocalDate> filterDeptCalendarByLineId(@RequestBody CalendarSettingDeptQueryDto queryDto){
        return service.filterDeptCalendar(queryDto);
    }


    @PutMapping("/update")
    Boolean update(@RequestBody CalendarSettingDeptModifyDto modifyDto){
        return biz.update(modifyDto);
    }

    @PostMapping("/add")
    Boolean add(@RequestBody CalendarSettingDeptAddDto addDto){
        return biz.add(addDto);
    }


}
