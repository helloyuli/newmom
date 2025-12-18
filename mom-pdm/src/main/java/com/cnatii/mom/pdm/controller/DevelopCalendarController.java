package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.pdm.biz.DevelopCalendarBiz;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.pdm.mapper.DevelopCalendarMapper;
import com.cnatii.mom.pdm.service.DevelopCalendarService;
import com.cnatii.mom.pdm.vo.input.DevelopCalendarPostVo;
import com.cnatii.mom.pdm.vo.output.DevelopCalendarSettingGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopCalendarQueryVo;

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
 * 开发日历 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/develop-calendar")
@Tag(name = "开发日历")
public class DevelopCalendarController {

    private final DevelopCalendarBiz biz;
    private final DevelopCalendarService service;

    @Autowired(required = false)
    public DevelopCalendarController(DevelopCalendarBiz biz, DevelopCalendarService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 更新日历设置-上班状态
     *
     * @return 更新结果
     */
    @PostMapping("/queryDeptCalendarMonth")
    @Operation(summary = "按照条件-查询班组下面的日历-查询整个月")
    public RestResult<List<DevelopCalendarSettingGetVo>> queryDeptCalendarMonth(@RequestBody DevelopCalendarQueryVo queryVo) {

        return RestResult.success(service.queryDeptCalendarMonth(queryVo));
    }



    @PostMapping("/saveCalendarSettingDept")
    @Operation(summary = "保存款式-日历设置表")
    public RestResult<String> saveCalendarSettingDept(@RequestBody @Valid DevelopCalendarPostVo postVo) {

        return service.saveCalendarSettingDept(postVo) ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

}
