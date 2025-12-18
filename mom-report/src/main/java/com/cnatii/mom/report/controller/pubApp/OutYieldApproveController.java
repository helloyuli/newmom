package com.cnatii.mom.report.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.YieldApproveMapper;
import com.cnatii.mom.report.service.YieldApproveService;
import com.cnatii.mom.report.vo.output.YieldApproveGetVo;
import com.cnatii.mom.report.vo.query.YieldApproveQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * APP-吊挂产量
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/yield-approve")
@Tag(name = "APP-产量上报数据")
public class OutYieldApproveController {


    @Resource
    private YieldApproveService service;


    /**
     * 查询吊挂产量上报汇总
     *
     * @param queryVo 查询产量上报数据vo
     * @return 产量上报数据列表
     */
    @PostMapping("/querySummaryReport")
    @Operation(summary = "查询吊挂产量上报工资系统汇总")
    public RestResult<List<YieldApproveGetVo>> querySummaryReport(@RequestBody @Valid YieldApproveQueryVo queryVo) {

        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);

        //查询自己的产量汇总
        queryDto.setUserId(LoginHelper.getUserId());
        //查询已经上报到工资系统的
        queryDto.setApproveStatus(YieldApproveStatus.END.getCode());

        PageInfo<YieldApproveViewDto> pageInfo = service.queryAppSummaryReport(queryDto);

        List<YieldApproveGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = YieldApproveMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        // 1、信息转换处理
        return RestResult.success(getVoList, page);
    }
}
