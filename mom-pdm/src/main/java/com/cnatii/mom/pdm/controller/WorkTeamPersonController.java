package com.cnatii.mom.pdm.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.WorkTeamPersonBiz;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamPersonAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamPersonModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamPersonViewDto;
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
 * 班组人员表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/work-team-person")
@Tag(name = "班组人员表")
public class WorkTeamPersonController {

    private final WorkTeamPersonBiz biz;
    private final WorkTeamPersonService service;

    @Autowired(required = false)
    public WorkTeamPersonController(WorkTeamPersonBiz biz, WorkTeamPersonService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成班组人员表
     *
     * @param postWorkTeamPersonVo 生成班组人员表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增班组人员表")
    public RestResult<String> add(@RequestBody @Valid WorkTeamPersonPostVo postWorkTeamPersonVo) {

        // 1、新增处理
        WorkTeamPersonAddDto addDto = WorkTeamPersonMapper.INSTANCE.postVo2Dto(postWorkTeamPersonVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新班组人员表
     *
     * @param putWorkTeamPersonVo 更新班组人员表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新班组人员表")
    public RestResult<String> update(@RequestBody @Valid WorkTeamPersonPutVo putWorkTeamPersonVo) {

        // 1、更新处理
        WorkTeamPersonModifyDto modifyDto = WorkTeamPersonMapper.INSTANCE.putVo2Dto(putWorkTeamPersonVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除班组人员表
     *
     * @param id 班组人员表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除班组人员表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询班组人员表列表
     *
     * @param queryWorkTeamPersonVo 查询班组人员表vo
     * @return 班组人员表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询班组人员表列表")
    public RestResult<List<WorkTeamPersonGetVo>> queryPage(@RequestBody @Valid WorkTeamPersonQueryVo queryWorkTeamPersonVo) {

        //1、信息转换处理
        WorkTeamPersonQueryDto queryWorkTeamPersonDto = WorkTeamPersonMapper.INSTANCE.queryVo2Dto(queryWorkTeamPersonVo);

        //2、查询处理
        PageInfo<WorkTeamPersonViewDto> pageInfo = biz.queryWorkTeamPersonPage(queryWorkTeamPersonDto);

        List<WorkTeamPersonGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WorkTeamPersonMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询班组人员表列表（不分页）
     *
     * @param queryWorkTeamPersonVo 查询班组人员表vo
     * @return 班组人员表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询班组人员表列表")
    public RestResult<List<WorkTeamPersonGetVo>> queryList(@RequestBody @Valid WorkTeamPersonQueryVo queryWorkTeamPersonVo) {

        //1、信息转换处理
        WorkTeamPersonQueryDto queryWorkTeamPersonDto = WorkTeamPersonMapper.INSTANCE.queryVo2Dto(queryWorkTeamPersonVo);

        //2、查询处理
        List<WorkTeamPerson> viewDtoList = biz.queryList(queryWorkTeamPersonDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkTeamPersonGetVo> getVoList = WorkTeamPersonMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询班组人员表详情
     *
     * @param id 班组人员表ID
     * @return 班组人员表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据班组人员表ID查询班组人员表详情")
    public RestResult<WorkTeamPersonGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WorkTeamPerson viewWorkTeamPersonDto = biz.queryById(id);
        if (viewWorkTeamPersonDto == null) {
            return RestResult.success(null);
        }

        WorkTeamPersonGetVo getWorkTeamPersonVo = WorkTeamPersonMapper.INSTANCE.entity2Vo(viewWorkTeamPersonDto);
        return RestResult.success(getWorkTeamPersonVo);
    }


    @PostMapping("/queryUserList")
    @Operation(summary = "查询班组分配下面人员数据")
    public RestResult<List<JSONObject>> queryUserList(@RequestBody @Valid WorkTeamPersonQueryVo queryWorkTeamPersonVo) {
        //1、信息转换处理
        //2、查询处理
        List<JSONObject> viewDtoList = service.queryUserList(WorkTeamPersonQueryDto.builder().teamType(queryWorkTeamPersonVo.getTeamType()).build());
        return RestResult.success(viewDtoList);
    }

}
