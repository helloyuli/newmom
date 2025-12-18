package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SeamingReportUserSummaryHoursWagesBiz;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryHoursWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SeamingReportUserSummaryHoursWagesMapper;
import com.cnatii.mom.pdm.service.SeamingReportUserSummaryHoursWagesService;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPostVo;
import com.cnatii.mom.pdm.vo.input.SeamingReportUserSummaryHoursWagesPutVo;
import com.cnatii.mom.pdm.vo.output.SeamingReportUserSummaryHoursWagesGetVo;
import com.cnatii.mom.pdm.vo.query.SeamingReportUserSummaryHoursWagesQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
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
@RequestMapping("/seaming-report-user-summary-hours-wages")
@Tag(name = "缝制报工用户特殊工时表")
public class SeamingReportUserSummaryHoursWagesController {

    private final SeamingReportUserSummaryHoursWagesBiz biz;
    private final SeamingReportUserSummaryHoursWagesService service;

    @Autowired(required = false)
    public SeamingReportUserSummaryHoursWagesController(SeamingReportUserSummaryHoursWagesBiz biz, SeamingReportUserSummaryHoursWagesService service) {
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


    /**
     * 更新缝制报工用户特殊工时表
     *
     * @param putSeamingReportUserSummaryHoursWagesVo 更新缝制报工用户特殊工时表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新缝制报工用户特殊工时表")
    public RestResult<String> update(@RequestBody @Valid SeamingReportUserSummaryHoursWagesPutVo putSeamingReportUserSummaryHoursWagesVo) {

        // 1、更新处理
        SeamingReportUserSummaryHoursWagesModifyDto modifyDto = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.putVo2Dto(putSeamingReportUserSummaryHoursWagesVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除缝制报工用户特殊工时表
     *
     * @param id 缝制报工用户特殊工时表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除缝制报工用户特殊工时表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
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


    /**
     * 查询缝制报工用户特殊工时表详情
     *
     * @param id 缝制报工用户特殊工时表ID
     * @return 缝制报工用户特殊工时表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据缝制报工用户特殊工时表ID查询缝制报工用户特殊工时表详情")
    public RestResult<SeamingReportUserSummaryHoursWagesGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SeamingReportUserSummaryHoursWages viewSeamingReportUserSummaryHoursWagesDto = biz.queryById(id);
        if (viewSeamingReportUserSummaryHoursWagesDto == null) {
            return RestResult.success(null);
        }

        SeamingReportUserSummaryHoursWagesGetVo getSeamingReportUserSummaryHoursWagesVo = SeamingReportUserSummaryHoursWagesMapper.INSTANCE.entity2Vo(viewSeamingReportUserSummaryHoursWagesDto);
        return RestResult.success(getSeamingReportUserSummaryHoursWagesVo);
    }

}
