package com.cnatii.mom.product.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchViewDto;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchService;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工序派工货号表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/model-analysis-dispatch")
@Tag(name = "工序派工货号表")
public class OutModelAnalysisDispatchController {

    @Resource
    private  ModelAnalysisDispatchService service;



    @PostMapping("/sewingReportRecordPage")
    @Operation(summary = "车缝派工派工主数据列表-查询自己的派工数据")
    public RestResult<List<ModelAnalysisDispatchGetVo>> sewingReportRecordPage(@RequestBody @Valid ModelAnalysisDispatchQueryVo queryModelAnalysisDispatchVo) {

        //1、信息转换处理
        ModelAnalysisDispatchQueryDto queryModelAnalysisDispatchDto = ModelAnalysisDispatchMapper.INSTANCE.queryVo2Dto(queryModelAnalysisDispatchVo);
        queryModelAnalysisDispatchDto.setDispatchType(Boolean.TRUE);
        //2、查询处理
        PageInfo<ModelAnalysisDispatchGetVo> pageInfo = service.sewingReportRecordPage(queryModelAnalysisDispatchDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

}
