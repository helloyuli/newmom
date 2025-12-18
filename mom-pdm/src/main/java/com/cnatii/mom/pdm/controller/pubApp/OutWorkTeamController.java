package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.pdm.biz.WorkTeamBiz;
import com.cnatii.mom.pdm.mapper.WorkTeamMapper;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.input.WorkTeamPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPutVo;
import com.cnatii.mom.pdm.vo.output.AccountUserGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamQueryVo;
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
 * 班组管理表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/work-team")
@Tag(name = "班组管理表")
public class OutWorkTeamController {

    private final WorkTeamBiz biz;
    private final WorkTeamService service;

    @Autowired(required = false)
    public OutWorkTeamController(WorkTeamBiz biz, WorkTeamService service) {
        this.biz = biz;
        this.service = service;
    }



    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询班组管理表列表")
    public RestResult<List<WorkTeamGetVo>> queryPage(@RequestBody @Valid WorkTeamQueryVo queryWorkTeamVo) {

        return service.queryWorkTeamPage(queryWorkTeamVo);

    }

    @PostMapping("/queryList")
    @Operation(summary = "查询班组管理表列表")
    public RestResult<List<WorkTeamGetVo>> queryList(@RequestBody @Valid WorkTeamQueryVo queryWorkTeamVo) {
        //1、信息转换处理
        WorkTeamQueryDto queryWorkTeamDto = WorkTeamMapper.INSTANCE.queryVo2Dto(queryWorkTeamVo);
        return RestResult.success(service.queryList(queryWorkTeamDto));

    }



}
