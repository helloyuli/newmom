package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.service.SampleClothingFlowLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 样衣流向日志 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/sample-clothing-flow-log")
@Tag(name = "样衣流向日志")
public class OutSampleClothingFlowLogController {

    private final SampleClothingFlowLogService service;

    @Autowired(required = false)
    public OutSampleClothingFlowLogController(SampleClothingFlowLogService service) {
        this.service = service;
    }



    /**
     * 查询样衣流向日志详情
     *
     * @param sampleNo
     * @return
     */
    @GetMapping("/queryBySampleNo/{sampleNo}")
    @Operation(summary = "根据样衣编号查询样衣流转日志记录(查看轨迹)")
    public RestResult<Object> queryBySampleNo(@PathVariable String sampleNo) {

        //1、查询处理
        return RestResult.success(service.queryBySampleNo(sampleNo));
    }

}
