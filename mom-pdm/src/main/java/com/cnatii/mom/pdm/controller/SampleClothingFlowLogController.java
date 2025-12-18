package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.pdm.biz.SampleClothingFlowLogBiz;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.SampleClothingFlowLogService;
import com.cnatii.mom.pdm.vo.output.SampleClothingFlowLogGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingFlowLogQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
@RequestMapping("/sample-clothing-flow-log")
@Tag(name = "样衣流向日志")
public class SampleClothingFlowLogController {

    private final SampleClothingFlowLogBiz biz;
    private final SampleClothingFlowLogService service;

    @Autowired(required = false)
    public SampleClothingFlowLogController(SampleClothingFlowLogBiz biz, SampleClothingFlowLogService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 分页查询样衣流向日志列表
     *
     * @param querySampleClothingFlowLogVo 查询样衣流向日志vo
     * @return 样衣流向日志列表
     */
    @PostMapping("/flowLogPage")
    @Operation(summary = "根据条件分页查询样衣流向日志列表")
    public RestResult<List<SampleClothingFlowLogGetVo>> flowLogPage(@RequestBody @Valid SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo) {
        //2、查询处理
        PageInfo<SampleClothingFlowLogGetVo> pageInfo = service.flowLogPage(querySampleClothingFlowLogVo);

        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping("/exportXls")
    @Operation(summary = "样衣流向日志导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo) {


        //3、查询处理
        service.exportXls(response,querySampleClothingFlowLogVo);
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
