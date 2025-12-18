package com.cnatii.mom.product.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.product.biz.CalendarSettingDeptBiz;
import com.cnatii.mom.product.entity.CalendarSettingDept;
import com.cnatii.mom.product.mapper.CalendarSettingDeptMapper;
import com.cnatii.mom.product.service.CalendarSettingDeptService;
import com.cnatii.mom.product.vo.input.CalendarSettingDeptPostVo;
import com.cnatii.mom.product.vo.output.DataCalendarSettingGetVo;
import com.cnatii.mom.product.vo.query.CalendarSettingDeptQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 班组部门-日历设置表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/calendar-setting-dept")
@Tag(name = "班组部门-日历设置表")
public class CalendarSettingDeptController {

    private final CalendarSettingDeptBiz biz;
    private final CalendarSettingDeptService service;

    @Autowired(required = false)
    public CalendarSettingDeptController(CalendarSettingDeptBiz biz, CalendarSettingDeptService service) {
        this.biz = biz;
        this.service = service;
    }

    @PostMapping("/saveCalendarSettingDept")
    @Operation(summary = "保存班组部门-日历设置表")
    public RestResult<String> saveCalendarSettingDept(@RequestBody @Valid CalendarSettingDeptPostVo postCalendarSettingDeptVo) {
        log.info("CalendarSettingDeptController#saveCalendarSettingDept,请求参数信息为postCalendarSettingDeptVo:{}", JsonUtils.toJsonString(postCalendarSettingDeptVo));

        Boolean workStatus = Boolean.TRUE;
        if (postCalendarSettingDeptVo.getWorkStatusStr().equals(BooleanEnum.YES.getCode().toString())) {
            workStatus = Boolean.TRUE;
        } else {
            workStatus = Boolean.FALSE;
        }

        Boolean saveFlg = true;
        if (StrUtil.isBlank(postCalendarSettingDeptVo.getCalendarSettingDeptId())) {
            //新增处理
            CalendarSettingDeptAddDto addDto = CalendarSettingDeptMapper.INSTANCE.postVo2Dto(postCalendarSettingDeptVo);
            addDto.setWorkStatus(workStatus);
            WorkTimeEnum workTimeByCode = WorkTimeEnum.getWorkTimeByCode(postCalendarSettingDeptVo.getTimeCode());
            addDto.setWorkStartTime(workTimeByCode.getStartTime());
            addDto.setWorkEndTime(workTimeByCode.getEndTime());
            addDto.setWorkTime(workTimeByCode.getWorkTime());
            saveFlg = biz.add(addDto);
        } else {
            //更新处理
            CalendarSettingDeptModifyDto deptModifyDto = CalendarSettingDeptModifyDto.builder().build();
            deptModifyDto.setId(postCalendarSettingDeptVo.getCalendarSettingDeptId());
            deptModifyDto.setWorkStatus(workStatus);
            WorkTimeEnum workTimeByCode = WorkTimeEnum.getWorkTimeByCode(postCalendarSettingDeptVo.getTimeCode());
            deptModifyDto.setWorkStartTime(workTimeByCode.getStartTime());
            deptModifyDto.setWorkEndTime(workTimeByCode.getEndTime());
            deptModifyDto.setWorkTime(workTimeByCode.getWorkTime());
            saveFlg = biz.update(deptModifyDto);
        }

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 更新日历设置-上班状态
     *
     * @return 更新结果
     */
    @PostMapping("/queryDeptCalendarMonth")
    @Operation(summary = "按照条件-查询班组下面的日历-查询整个月")
    public RestResult<List<DataCalendarSettingGetVo>> queryDeptCalendarMonth(@RequestBody CalendarSettingDeptQueryVo queryVo) {
        log.info("CalendarSettingDeptController#queryDeptCalendarMonth,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));
        CalendarSettingDeptQueryDto deptQueryDto = CalendarSettingDeptMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryDeptCalendarMonth(deptQueryDto));
    }


    /**
     * 根据传入的时间区间过滤当前班组上班日期
     *
     * @return
     */
    @PostMapping("/filterDeptCalendar")
    @Operation(summary = "根据传入的时间区间过滤当前班组上班日期")
    public RestResult<List<LocalDate>> filterDeptCalendar(@RequestBody CalendarSettingDeptQueryVo queryVo) {
        log.info("CalendarSettingDeptController#filterDeptCalendar,请求参数信息为queryVo:{}", JsonUtils.toJsonString(queryVo));
        CalendarSettingDeptQueryDto deptQueryDto = CalendarSettingDeptMapper.INSTANCE.queryVo2Dto(queryVo);
        deptQueryDto.setAccountDeptId(queryVo.getHangerLineId());

        return RestResult.success(service.filterDeptCalendar(deptQueryDto));
    }


    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    RestResult<List<CalendarSettingDeptViewDto>> queryList(@RequestBody CalendarSettingDeptQueryDto queryDto) {
        List<CalendarSettingDept> calendarSettingDepts = biz.queryList(queryDto);
        return RestResult.success(CalendarSettingDeptMapper.INSTANCE.entityList2ViewDtoList(calendarSettingDepts));
    }


}
