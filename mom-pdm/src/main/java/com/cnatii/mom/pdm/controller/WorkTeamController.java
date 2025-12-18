package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.pdm.biz.WorkTeamBiz;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.cnatii.mom.pdm.entity.WorkTeam;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WorkTeamMapper;
import com.cnatii.mom.pdm.service.WorkTeamService;
import com.cnatii.mom.pdm.vo.input.WorkTeamPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPutVo;
import com.cnatii.mom.pdm.vo.output.AccountUserGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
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
@RequestMapping("/work-team")
@Tag(name = "班组管理表")
public class WorkTeamController {

    private final WorkTeamBiz biz;
    private final WorkTeamService service;

    @Autowired(required = false)
    public WorkTeamController(WorkTeamBiz biz, WorkTeamService service) {
        this.biz = biz;
        this.service = service;
    }





    /**
     * 生成班组管理表
     *
     * @param postWorkTeamVo 生成班组管理表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增班组管理表")
    public RestResult<String> add(@RequestBody @Valid WorkTeamPostVo postWorkTeamVo) {


        Boolean addFlg = service.add(postWorkTeamVo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新班组管理表
     *
     * @param putWorkTeamVo 更新班组管理表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新班组管理表")
    public RestResult<String> update(@RequestBody @Valid WorkTeamPutVo putWorkTeamVo) {


        Boolean updateFlg = service.update(putWorkTeamVo);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除班组管理表
     *
     * @param id 班组管理表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除班组管理表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询班组管理表列表
     *
     * @param queryWorkTeamVo 查询班组管理表vo
     * @return 班组管理表列表
     */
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

    @PostMapping("/queryAccountList")
    @Operation(summary = "班组管理查询用户")
    public RestResult<List<AccountUserGetVo>> queryAccountList(@RequestBody @Valid WorkTeamPostVo postWorkTeamVo) {

        return RestResult.success(service.queryAccountList(postWorkTeamVo));
    }



    /**
     * 查询班组管理表详情
     *
     * @param id 班组管理表ID
     * @return 班组管理表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据班组管理表ID查询班组管理表详情")
    public RestResult<WorkTeamGetVo> queryById(@PathVariable String id) {


        return RestResult.success(service.queryById(id));
    }



}
