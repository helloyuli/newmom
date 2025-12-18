package com.cnatii.mom.pdm.controller.pubApp;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamPersonAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamPersonModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamPersonViewDto;
import com.cnatii.mom.pdm.biz.WorkTeamPersonBiz;
import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WorkTeamPersonMapper;
import com.cnatii.mom.pdm.service.WorkTeamPersonService;
import com.cnatii.mom.pdm.vo.input.WorkTeamPersonPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPersonPutVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamPersonGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamPersonQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 班组人员表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/work-team-person")
@Tag(name = "班组人员表")
public class OutWorkTeamPersonController {

    private final WorkTeamPersonService service;

    @Autowired(required = false)
    public OutWorkTeamPersonController(WorkTeamPersonService service) {
        this.service = service;
    }


    /**
     * 查询班组人员表列表（不分页）
     *
     * @param queryWorkTeamPersonVo 查询班组人员表vo
     * @return 班组人员表列表
     */
    @PostMapping("/queryPage")
    @Operation(summary = "根据条件查询班组人员表列表")
    public RestResult<List<WorkTeamPersonGetVo>> queryPage(@RequestBody @Valid WorkTeamPersonQueryVo queryWorkTeamPersonVo) {

        //1、信息转换处理
        WorkTeamPersonQueryDto queryWorkTeamPersonDto = WorkTeamPersonMapper.INSTANCE.queryVo2Dto(queryWorkTeamPersonVo);

        return service.queryList(queryWorkTeamPersonDto);
    }


    /**
     * 查询班组人员表列表（不分页）
     *
     * @param queryWorkTeamPersonVo 查询班组人员表vo
     * @return 班组人员表列表
     */
    @PostMapping("/queryCorrelationPage")
    @Operation(summary = "根据条件查询班组人员表列表")
    public RestResult<List<WorkTeamPersonGetVo>> queryCorrelationPage(@RequestBody @Valid WorkTeamPersonQueryVo queryWorkTeamPersonVo) {

        //1、信息转换处理
        WorkTeamPersonQueryDto queryWorkTeamPersonDto = WorkTeamPersonMapper.INSTANCE.queryVo2Dto(queryWorkTeamPersonVo);

        return service.queryCorrelationPage(queryWorkTeamPersonDto);
    }

    @PostMapping("/queryUserList")
    @Operation(summary = "查询班组分配下面人员数据")
    public RestResult<List<JSONObject>> queryUserList(@RequestBody @Valid WorkTeamPersonQueryVo queryWorkTeamPersonVo) {
        //1、信息转换处理
        //2、查询处理
        List<JSONObject> viewDtoList = service.queryUserList(WorkTeamPersonQueryDto.builder().personName(queryWorkTeamPersonVo.getPersonName()).teamType(queryWorkTeamPersonVo.getTeamType()).build());
        return RestResult.success(viewDtoList);
    }


}
