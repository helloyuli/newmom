package com.cnatii.mom.report.controller;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionViewDto;
import com.cnatii.mom.common.report.dto.view.AppProductOrderViewDto;
import com.cnatii.mom.report.mapper.AppProductOrderMapper;
import com.cnatii.mom.report.service.AppProductOrderService;
import com.cnatii.mom.report.vo.output.AppDayProductionGetVo;
import com.cnatii.mom.report.vo.output.AppProductOrderGetVo;
import com.cnatii.mom.report.vo.query.AppProductOrderQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 在产订单报表  前端控制器
 *
 * @author WangY
 * @date 2024/04/25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/appProductOrder")
@Tag(name = "在产订单报表")
public class AppProductOrderController {

    @Resource
    private AppProductOrderService appProductOrderService;

    /**
     * 在线订单报表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link List}<{@link AppProductOrderGetVo}>>
     */
    @PostMapping({"/queryProductOrderList"})
    @Operation(summary = "根据条件查询在线订单报表")
    public RestResult<List<AppProductOrderGetVo>> queryProductOrderList(@RequestBody @Validated AppProductOrderQueryVo queryVo) {
        AppProductOrderQueryDto appProductOrderQueryDto = AppProductOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        List<AppProductOrderViewDto> returnList = appProductOrderService.queryProductOrderList(appProductOrderQueryDto);
        return RestResult.success(AppProductOrderMapper.INSTANCE.viewDtoList2GetList(returnList));
    }


    /**
     * 查询日生产列表
     *
     * @return {@link RestResult}<{@link List}<>>
     */
    @PostMapping({"/queryDayProductionList"})
    @Operation(summary = "根据条件查询日产量报表")
    public RestResult<List<AppDayProductionGetVo>> queryDayProductionList(@RequestBody @Validated AppProductOrderQueryVo queryVo) {
        AppProductOrderQueryDto appProductOrderQueryDto = AppProductOrderMapper.INSTANCE.queryVo2Dto(queryVo);
        List<AppDayProductionViewDto> returnList = appProductOrderService.queryDayProductionList(appProductOrderQueryDto);
        return RestResult.success(AppProductOrderMapper.INSTANCE.dayViewDtoList2GetList(returnList));
    }
}
