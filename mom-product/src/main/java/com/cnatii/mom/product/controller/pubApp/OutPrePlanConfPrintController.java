package com.cnatii.mom.product.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.cnatii.mom.product.mapper.PrePlanConfPrintMapper;
import com.cnatii.mom.product.service.PrePlanConfPrintService;
import com.cnatii.mom.product.vo.output.PrePlanConfPrintGetVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * APP-产前任务-菲票表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE +"/pre-plan-conf-print")
@Tag(name = "APP-产前任务-菲票表")
public class OutPrePlanConfPrintController {
    @Resource
    private PrePlanConfPrintService service;


    /**
     * 查询 产前任务-菲票表详情
     *
     * @param id 产前任务-菲票表ID
     * @return 产前任务-菲票表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据 产前任务-菲票表ID查询 产前任务-菲票表详情")
    public RestResult<PrePlanConfPrintGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanConfPrintViewDto viewPrePlanConfPrintDto = service.queryById(id);
        if (viewPrePlanConfPrintDto == null) {
            return RestResult.success(null);
        }

        PrePlanConfPrintGetVo getPrePlanConfPrintVo = PrePlanConfPrintMapper.INSTANCE.viewDto2Vo(viewPrePlanConfPrintDto);
        return RestResult.success(getPrePlanConfPrintVo);
    }

}
