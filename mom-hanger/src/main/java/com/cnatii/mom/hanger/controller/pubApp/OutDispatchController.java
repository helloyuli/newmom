package com.cnatii.mom.hanger.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.hanger.dto.add.ReportRecordFlowAddDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.mapper.DispatchMapper;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.ReportRecordFlowMapper;
import com.cnatii.mom.hanger.service.DispatchService;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowPostVo;
import com.cnatii.mom.hanger.vo.input.ReportRecordFlowTotalPostVo;
import com.cnatii.mom.hanger.vo.output.DispatchGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 派工控制器
 *
 * @author WangY
 * @date 2025/03/19
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/dispatch")
@Tag(name = "APP-派工管理控制器")
public class OutDispatchController {

    @Resource
    private DispatchService dispatchService;


    /**
     * 查询报工列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link DispatchGetVo }>>
     */
    @PostMapping("/queryReportList")
    @Operation(summary = "根据条件查询派工列表")
    public RestResult<List<DispatchGetVo>> queryReportList(@RequestBody DispatchQueryVo queryVo){
        DispatchQueryDto queryDto = DispatchMapper.INSTANCE.queryVo2Dto(queryVo);
//        queryDto.setReportSelect(Boolean.TRUE);
        if (TenantEnum.TONGAN.equals(LoginHelper.getTenantId())){
            queryDto.setNeProcessCodeList(CollUtil.toList(DefaultProcess.FOOTAGE.getCode()/*,
                DefaultProcess.GROUP_CHECK.getCode()*/));
        }
        if (StrUtil.isEmpty(queryDto.getSelectParam())){
            queryDto.setSelectParam(null);
        }
        PageInfo<DispatchViewDto> pageInfo = dispatchService.queryReportPage(queryDto);
        List<DispatchGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DispatchMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询报表详细信息
     *
     * @param queryVo 查询对象
     * @return {@link RestResult }<{@link DispatchGetVo }>
     */
    @PostMapping("/queryReportDetail")
    @Operation(summary = "查询报工页面详情")
    public RestResult<DispatchGetVo> queryReportDetail(@RequestBody DispatchQueryVo queryVo){
        DispatchViewDto dispatchViewDto = dispatchService.queryReportDetail(queryVo.getId(), queryVo.getRankProcessFlowId());
        if (dispatchViewDto == null) {
            return RestResult.success(null);
        }
        DispatchGetVo getDispatchVo = DispatchMapper.INSTANCE.viewDto2Vo(dispatchViewDto);
        return RestResult.success(getDispatchVo);
    }



    /**
     * 查询质检报工部门列表
     *
     * @param param 查询对象
     * @return {@link RestResult }<{@link DispatchGetVo }>
     */
    @PostMapping("/queryReportDeptList")
    @Operation(summary = "查询老厂报工部门列表")
    public RestResult<List<JSONObject>> queryReportDeptList(@RequestBody String param){
        //
        return RestResult.success(dispatchService.queryReportDeptList());
    }

    /**
     * 提交报工
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitReport")
    @Operation(summary = "提交报工")
    @RepeatSubmit
    public RestResult<String> submitReport(@RequestBody ReportRecordFlowPostVo postVo){
        ReportRecordFlowAddDto addDto = ReportRecordFlowMapper.INSTANCE.postVo2Dto(postVo);
        dispatchService.submitReport(addDto);
        return RestResult.success("报工成功");
    }

    /**
     * 查询配片报工
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link DispatchGetVo }>
     */
    @PostMapping("/queryPartFitting")
    @Operation(summary = "查询配片报工")
    public RestResult<DispatchGetVo> queryPartFitting(@RequestBody DispatchQueryVo queryVo){
        DispatchQueryDto queryDto = DispatchMapper.INSTANCE.queryVo2Dto(queryVo);
        DispatchViewDto dispatchViewDto = dispatchService.queryPartFitting(queryDto);
        if (dispatchViewDto == null) {
            return RestResult.success(null);
        }
        DispatchGetVo dispatchGetVo = DispatchMapper.INSTANCE.viewDto2Vo(dispatchViewDto);
        return RestResult.success(dispatchGetVo);
    }


    /**
     * 提交质检报工
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitCheckReport")
    @Operation(summary = "提交质检报工")
    @RepeatSubmit
    public RestResult<String> submitCheckReport(@RequestBody ReportRecordFlowPostVo postVo){
        ReportRecordFlowAddDto addDto = ReportRecordFlowMapper.INSTANCE.postVo2Dto(postVo);
        dispatchService.submitCheckReport(addDto);
        return RestResult.success("报工成功");
    }

    /**
     * 提交质检报工
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/submitTotalCheckReport")
    @Operation(summary = "提交总检报工")
    @RepeatSubmit
    public RestResult<String> submitTotalCheckReport(@RequestBody ReportRecordFlowTotalPostVo postVo){
        ReportRecordFlowAddDto addDto = ReportRecordFlowMapper.INSTANCE.postVoDto(postVo);
        dispatchService.submitTotalCheckReport(addDto);
        return RestResult.success("报工成功");
    }


}
