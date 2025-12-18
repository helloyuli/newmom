package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryHoursWagesBiz;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryHoursWagesMapper;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryHoursWagesService;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportUserSummaryHoursWagesGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryHoursWagesQueryVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamPersonQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 缝制报工用户特殊工时表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/seaming-report-user-summary-hours-wages")
@Tag(name = "缝制报工用户特殊工时表")
public class OutSeamingReportUserSummaryHoursWagesController {

    private final SeamingReportUserSummaryHoursWagesBiz biz;
    private final SeamingReportUserSummaryHoursWagesService service;

    @Autowired(required = false)
    public OutSeamingReportUserSummaryHoursWagesController(SeamingReportUserSummaryHoursWagesBiz biz, SeamingReportUserSummaryHoursWagesService service) {
        this.biz = biz;
        this.service = service;
    }



    @PostMapping("/saveOrUpdate")
    @Operation(summary = "新增或者修改")
    public RestResult<String> saveOrUpdate(@RequestBody @Valid SeamingReportUserSummaryHoursWagesPutVo putVo) {

        // 1、新增处理
        SeamingReportUserSummaryHoursWagesModifyDto modifyDto = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveOrUpdateFlg = service.saveOrUpdate(modifyDto);

        return saveOrUpdateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/saveOrUpdateList")
    @Operation(summary = "新增或者修改")
    public RestResult<String> saveOrUpdateList(@RequestBody @Valid List<SeamingReportUserSummaryHoursWagesPutVo> putVoList) {

        // 1、新增处理
        List<SeamingReportUserSummaryHoursWagesModifyDto> modifyListDto = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.putListVo2ListDto(putVoList);

        Boolean saveOrUpdateFlg = service.saveOrUpdateList(modifyListDto);

        return saveOrUpdateFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }



    @PostMapping("/queryListBySummaryId")
    @Operation(summary = "查询用户报工汇总工时绑定数据")
    public RestResult<List<SeamingReportUserSummaryHoursWagesGetVo>> queryListBySummaryId(@RequestBody SeamingReportUserSummaryHoursWagesQueryVo queryVo) {

        //1、信息转换处理
        SeamingReportUserSummaryHoursWagesQueryDto queryDto = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        List<SeamingReportUserSummaryHoursWagesViewDto> viewDtoList = service.queryListBySummaryId(queryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SeamingReportUserSummaryHoursWagesGetVo> getVoList = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }




}
