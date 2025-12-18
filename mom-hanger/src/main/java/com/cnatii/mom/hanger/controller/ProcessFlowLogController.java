package com.cnatii.mom.hanger.controller;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.hanger.ChangeType;
import com.cnatii.mom.common.enums.util.EnumMessage;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.hanger.biz.ProcessFlowLogBiz;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowLogViewDto;
import com.cnatii.mom.hanger.entity.ProcessFlowLog;
import com.cnatii.mom.hanger.mapper.PageMapper;
import com.cnatii.mom.hanger.mapper.ProcessFlowLogMapper;
import com.cnatii.mom.hanger.vo.input.ProcessFlowLogPostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowLogPutVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.query.ProcessFlowLogQueryVo;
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
 * 款式工序流日志表 前端控制器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/process-flow-log")
@Tag(name = "款式工序流日志表")
public class ProcessFlowLogController {

    private final ProcessFlowLogBiz biz;

    @Autowired(required = false)
    public ProcessFlowLogController(ProcessFlowLogBiz biz) {
        this.biz = biz;
    }


    /**
     * 分页查询款式工序流日志表列表
     *
     * @param queryProcessFlowLogVo 查询款式工序流日志表vo
     * @return 款式工序流日志表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式工序流日志表列表")
    public RestResult<List<ProcessFlowLogGetVo>> queryPage(@RequestBody @Valid ProcessFlowLogQueryVo queryProcessFlowLogVo) {
        log.info("ProcessFlowLogController#queryPage,请求参数信息为queryProcessFlowLogVo:{}", JsonUtils.toJsonString(queryProcessFlowLogVo));

        //1、信息转换处理
        ProcessFlowLogQueryDto queryProcessFlowLogDto = ProcessFlowLogMapper.INSTANCE.queryVo2Dto(queryProcessFlowLogVo);

        //2、查询处理
        PageInfo<ProcessFlowLogViewDto> pageInfo = biz.queryProcessFlowLogPage(queryProcessFlowLogDto);
        List<ProcessFlowLogGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcessFlowLogMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(item -> {
                item.setChangeTypeName(ChangeType.getNameByCode(Convert.toInt(item.getChangeType())));
                item.setChangePersonName(StrUtil.blankToDefault(item.getChangePersonName(), "系统"));
            });
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式工序流日志表列表（不分页）
     *
     * @param queryProcessFlowLogVo 查询款式工序流日志表vo
     * @return 款式工序流日志表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式工序流日志表列表")
    public RestResult<List<ProcessFlowLogGetVo>> queryList(@RequestBody @Valid ProcessFlowLogQueryVo queryProcessFlowLogVo) {
        log.info("ProcessFlowLogController#queryList,请求参数信息为queryProcessFlowLogVo:{}", JsonUtils.toJsonString(queryProcessFlowLogVo));

        //1、信息转换处理
        ProcessFlowLogQueryDto queryProcessFlowLogDto = ProcessFlowLogMapper.INSTANCE.queryVo2Dto(queryProcessFlowLogVo);

        //2、查询处理
        List<ProcessFlowLog> viewDtoList = biz.queryList(queryProcessFlowLogDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcessFlowLogGetVo> getVoList = ProcessFlowLogMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式工序流日志表详情
     *
     * @param id 款式工序流日志表ID
     * @return 款式工序流日志表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式工序流日志表ID查询款式工序流日志表详情")
    public RestResult<ProcessFlowLogGetVo> queryById(@PathVariable String id) {
        log.info("ProcessFlowLogController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ProcessFlowLog viewProcessFlowLogDto = biz.queryById(id);
        if (viewProcessFlowLogDto == null) {
            return RestResult.success(null);
        }

        ProcessFlowLogGetVo getProcessFlowLogVo = ProcessFlowLogMapper.INSTANCE.entity2Vo(viewProcessFlowLogDto);
        return RestResult.success(getProcessFlowLogVo);
    }

}
