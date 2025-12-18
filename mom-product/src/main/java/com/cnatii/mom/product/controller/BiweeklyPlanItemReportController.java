package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.product.biz.BiweeklyPlanItemBiz;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemMapper;
import com.cnatii.mom.product.service.BiweeklyPlanItemReportService;
import com.cnatii.mom.product.vo.input.BiweeklyPlanItemPutVo;
import com.cnatii.mom.product.vo.query.BiweeklyPlanItemQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 双周计划明细表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/biweekly-plan-item/report")
@Tag(name = "双周计划明细表")
public class BiweeklyPlanItemReportController {

    private final BiweeklyPlanItemReportService biweeklyPlanItemReportService;
    private final BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    @Autowired
    public BiweeklyPlanItemReportController(BiweeklyPlanItemReportService biweeklyPlanItemReportService, BiweeklyPlanItemBiz biweeklyPlanItemBiz) {
        this.biweeklyPlanItemReportService = biweeklyPlanItemReportService;
        this.biweeklyPlanItemBiz = biweeklyPlanItemBiz;
    }



    /**
     * 配送表-按照双周计维度查询配送表信息
     *
     * @return
     */
    @PostMapping("/deliveryStatistic")
    @Operation(summary = "配送报表主表数据")
    public RestResult<ObjectNode> deliveryStatistic(@RequestBody @Valid BiweeklyPlanItemQueryVo queryVo) {

        //配送表新-按照款式组装
        return biweeklyPlanItemReportService.deliveryStatistic(BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(queryVo),Boolean.TRUE);
    }

    /**
     * 配送表-导出
     *
     * @return
     */
    @PostMapping("/deliveryStatisticExport")
    @Operation(summary = "配送报表主表数据导出")
    public void deliveryStatisticExport(@RequestBody @Valid BiweeklyPlanItemQueryVo queryVo, HttpServletResponse response) {
        biweeklyPlanItemReportService.deliveryStatisticExport(BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(queryVo), response);
    }


    @PostMapping("/deliveryStatisticTableTitle")
    @Operation(summary = "配送报表主表数据->表头")
    public RestResult<ObjectNode> deliveryStatisticTableTitle(@RequestBody @Valid BiweeklyPlanItemQueryVo queryVo) {

        //配送表新-按照款式组装
        return biweeklyPlanItemReportService.deliveryStatisticTableTitle(BiweeklyPlanItemMapper.INSTANCE.queryVo2Dto(queryVo));
    }

    @PutMapping("/updateYxhReply")
    @Operation(summary = "报表修改印绣花回复")
    public RestResult<String> updateYxhReply(@RequestBody @Valid BiweeklyPlanItemPutVo putVo) {

        Boolean updateFlag = biweeklyPlanItemBiz.update(BiweeklyPlanItemModifyDto.builder().id(putVo.getId()).yxhReply(putVo.getYxhReply()).build());

        return updateFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }
}
