package com.cnatii.mom.data.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.data.biz.CalendarSettingBiz;
import com.cnatii.mom.common.data.dto.modify.CalendarSettingModifyDto;
import com.cnatii.mom.data.entity.CalendarSetting;
import com.cnatii.mom.data.mapper.CalendarSettingMapper;
import com.cnatii.mom.data.service.CalendarSettingService;
import com.cnatii.mom.data.vo.input.CalendarSettingPutVo;
import com.cnatii.mom.data.vo.output.CalendarSettingGetVo;
import com.cnatii.mom.data.vo.query.CalendarSettingQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.List;


/**
 * <p>
 * 日历设置表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/calendar-setting")
@Tag(name = "日历设置表")
public class CalendarSettingController {

    private final CalendarSettingBiz biz;
    private final CalendarSettingService service;

    @Autowired(required = false)
    public CalendarSettingController(CalendarSettingBiz biz, CalendarSettingService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 更新日历设置-上班状态
     *
     * @param putCalendarSettingVo 更新日历设置表vo
     * @return 更新结果
     */
    @PutMapping("/updateWorkStatus")
    @Operation(summary = "更新日历设置-上班状态")
    public RestResult<String> updateWorkStatus(@RequestBody @Valid CalendarSettingPutVo putCalendarSettingVo) {
        log.info("CalendarSettingController#updateWorkStatus,请求参数信息为putCalendarSettingVo:{}", JsonUtils.toJsonString(putCalendarSettingVo));

        // 1、更新处理
        CalendarSettingModifyDto modifyDto = CalendarSettingMapper.INSTANCE.putVo2Dto(putCalendarSettingVo);

        if (putCalendarSettingVo.getWorkStatusStr().equals(BooleanEnum.YES.getCode().toString())){
            modifyDto.setWorkStatus(Boolean.TRUE);
        }else {
            modifyDto.setWorkStatus(Boolean.FALSE);
        }

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 按照条件查询日历-查询整个月
     *
     * @return 查询结果
     */
    @PostMapping("/queryCalendarMonth")
    @Operation(summary = "按照条件查询日历-查询整个月")
    public RestResult<List<CalendarSettingGetVo>> queryCalendarMonth(@RequestBody CalendarSettingQueryVo queryVo) {
        log.info("CalendarSettingController#queryCalendar,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));
        CalendarSettingQueryDto queryDto = CalendarSettingMapper.INSTANCE.queryVo2Dto(queryVo);

        List<CalendarSetting> calendarSettings = service.queryCalendarMonth(queryDto);
        if (CollUtil.isEmpty(calendarSettings)){
            return RestResult.success(null);
        }
        List<CalendarSettingGetVo> calendarSettingGetVos = CalendarSettingMapper.INSTANCE.entityList2VoList(calendarSettings);
        calendarSettingGetVos.forEach( f -> {
            if (f.getWorkStatus()){
                f.setWorkStatusStr(BooleanEnum.YES.getCode().toString());
            }else {
                f.setWorkStatusStr(BooleanEnum.NO.getCode().toString());
            }
        });
        return RestResult.success(calendarSettingGetVos);
    }



    /**
     * 初始化日历
     *
     * @return 初始化日历
     */
    @PostMapping("/initCalendarSetting")
    @Operation(summary = "初始化日历")
    public RestResult<String> initCalendarSetting(@RequestBody ObjectNode objectNode) {
        // 1、更新处理
        service.initCalendarSetting("");

        return RestResult.success("成功");
    }
}
