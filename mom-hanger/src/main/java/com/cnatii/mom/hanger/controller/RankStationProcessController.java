package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.RankStationProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessViewDto;
import com.cnatii.mom.hanger.biz.RankStationProcessBiz;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.RankStationProcessMapper;
import com.cnatii.mom.hanger.service.RankStationProcessService;
import com.cnatii.mom.hanger.vo.input.RankStationClearProcessVo;
import com.cnatii.mom.hanger.vo.input.RankStationPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationProcessPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationProcessPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationProcessGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationProcessQueryVo;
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
 * 人机排位站位工序表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rankStationProcess")
@Tag(name = "人机排位站位工序表")
public class RankStationProcessController {

    private final RankStationProcessService service;
    @Autowired(required = false)
    public RankStationProcessController(RankStationProcessService service) {
        this.service = service;
    }


    /**
     * 修改站位工序状态
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/modifyProcessStatus")
    @Operation(summary = "修改站位工序状态")
    public RestResult<String> modifyProcessStatus(@RequestBody @Valid RankStationProcessPutVo requestVo){
        log.info("RankStationProcessController#modifyProcessStatus,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationProcessModifyDto modifyDto = RankStationProcessMapper.INSTANCE.putVo2Dto(requestVo);

        Boolean modifyFlag = service.modifyProcessStatus(modifyDto);

        return modifyFlag?RestResult.success("修改成功"):RestResult.fail("修改失败");
    }

    /**
     * 检查是否为最后一道工序
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/checkFinalProcess")
    @Operation(summary = "检查是否为最后一道工序(删除)")
    public RestResult<String> checkFinalProcess(@RequestBody RankStationProcessQueryVo requestVo){
        log.info("RankStationProcessController#checkFinalProcess,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationProcessQueryDto rankStationProcessQueryDto = RankStationProcessMapper.INSTANCE.queryVo2Dto(requestVo);

        Boolean checkFlag = service.checkFinalProcess(rankStationProcessQueryDto);

        return checkFlag?RestResult.success("当前工序在其他站位下没有备用工序，请谨慎删除"):RestResult.fail("");
    }

    /**
     * 检查是否为最后一道工序停用
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/checkFinalStopProcess")
    @Operation(summary = "检查是否为最后一道工序(停用)")
    public RestResult<String> checkFinalStopProcess(@RequestBody RankStationProcessQueryVo requestVo){
        log.info("RankStationProcessController#checkFinalStopProcess,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationProcessQueryDto rankStationProcessQueryDto = RankStationProcessMapper.INSTANCE.queryVo2Dto(requestVo);
        Boolean checkFlag = service.checkFinalStopProcess(rankStationProcessQueryDto);
        return checkFlag?RestResult.success("当前工序在其他站位下没有备用的有效工序，请谨慎禁用"):RestResult.fail("");
    }


    /**
     * 站位工序删除接口
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/removeProcess")
    @Operation(summary = "站位工序删除接口")
    public RestResult<String> removeProcess(@RequestBody RankStationProcessPutVo requestVo){
        log.info("RankStationProcessController#removeProcess,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationProcessModifyDto removeDto = RankStationProcessMapper.INSTANCE.putVo2Dto(requestVo);

        Boolean deleteFlag = service.removeProcess(removeDto);

        return deleteFlag?RestResult.success("删除成功"):RestResult.fail("删除失败");
    }

    /**
     * 站位工序清空
     *
     * @param requestVo 请求vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/clearProcess")
    @Operation(summary = "站位工序清空")
    public RestResult<String> clearProcess(@RequestBody RankStationClearProcessVo requestVo){
        log.info("RankStationProcessController#clearProcess,请求参数信息为requestVo:{}", JsonUtils.toJsonString(requestVo));

        RankStationProcessModifyDto modifyDto = RankStationProcessMapper.INSTANCE.clearVo2Dto(requestVo);

        Boolean deleteFlag = service.clearProcess(modifyDto);

        return deleteFlag?RestResult.success("删除成功"):RestResult.fail("删除失败");
    }



}
