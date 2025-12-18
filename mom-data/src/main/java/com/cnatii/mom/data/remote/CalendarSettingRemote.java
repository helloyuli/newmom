package com.cnatii.mom.data.remote;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.data.biz.CalendarSettingBiz;
import com.cnatii.mom.data.entity.CalendarSetting;
import com.cnatii.mom.data.mapper.CalendarSettingMapper;
import com.cnatii.mom.data.service.CalendarSettingService;
import com.cnatii.mom.data.vo.output.CalendarSettingGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 日历设置 前端控制器
 */
@RestController
@RequestMapping("/remote/calendarSetting")
@Slf4j
public class CalendarSettingRemote {

    private final CalendarSettingBiz calendarSettingBiz;
    private final CalendarSettingService service;

    @Autowired
    public CalendarSettingRemote(CalendarSettingBiz calendarSettingBiz, CalendarSettingService service) {
        this.calendarSettingBiz = calendarSettingBiz;
        this.service = service;
    }

    /**
     * 按照条件查询日期设置
     * @param queryDto
     */
    @PostMapping("/queryCalendarMonth")
    List<CalendarSettingViewDto> queryCalendarMonth(@RequestBody CalendarSettingQueryDto queryDto){
        List<CalendarSetting> calendarSettings = service.queryCalendarMonth(queryDto);
        if (CollectionUtil.isEmpty(calendarSettings)){
            return null;
        }
        return  CalendarSettingMapper.INSTANCE.entityList2ViewDtoList(calendarSettings);
    }

    @PostMapping("/queryList")
    List<CalendarSettingViewDto> queryList(@RequestBody CalendarSettingQueryDto queryDto){
        List<CalendarSetting> calendarSettings = calendarSettingBiz.queryList(queryDto);
        if (CollectionUtil.isEmpty(calendarSettings)){
            return null;
        }
        return  CalendarSettingMapper.INSTANCE.entityList2ViewDtoList(calendarSettings);
    }

    @PostMapping("/initCalendarSetting")
    public Boolean initCalendarSetting(@RequestBody ObjectNode objectNode) {

        log.info("初始化数据日志记录,参数,objectNode:{}", JSON.toJSONString(objectNode));

//        String initDateStr
        boolean initDateStrBoolean = objectNode.has("initDateStr");
        if (!initDateStrBoolean){
            return false;
        }
        String initDateStr = objectNode.get("initDateStr").asText();

        return service.initCalendarSetting(initDateStr);
    }
}
