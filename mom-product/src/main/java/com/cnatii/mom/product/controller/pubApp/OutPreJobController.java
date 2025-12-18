package com.cnatii.mom.product.controller.pubApp;


import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.biz.PreProductionSampleBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanSizeMapper;
import com.cnatii.mom.product.service.PrePlanSizeService;
import com.cnatii.mom.product.vo.output.PrePlanSizeGetVo;
import com.cnatii.mom.product.vo.query.PrePlanSizeQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/pre-job")
@RequiredArgsConstructor
@Tag(name = "移动端-产前样报工（同安)")
public class OutPreJobController {

    private final PreJobBiz preJobBiz;
    private final PrePlanSizeService prePlanSizeService;
    private final PreProductionSampleBiz preProductionSampleBiz;



    /**
     * APP-分页查询产前尺码报工列表 (同安)
     *
     * @param queryPrePlanSizeVo 分页查询产前尺码报工列表 vo
     * @return 产前-尺码列表
     */
    @PostMapping("/queryPrePlanSizeReportPage")
    @Operation(summary = "APP-分页查询产前尺码报工列表 (同安)")
    public RestResult<List<PrePlanSizeGetVo>> queryPrePlanSizeReportPage(@RequestBody @Valid PrePlanSizeQueryVo queryPrePlanSizeVo) {

        //1、信息转换处理
        PrePlanSizeQueryDto queryPrePlanSizeDto = PrePlanSizeMapper.INSTANCE.queryVo2Dto(queryPrePlanSizeVo);

        //2、查询处理
        PageInfo<PrePlanSizeViewDto> pageInfo = prePlanSizeService.queryPrePlanSizeReportPage(queryPrePlanSizeDto);

        List<PrePlanSizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanSizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }
}
