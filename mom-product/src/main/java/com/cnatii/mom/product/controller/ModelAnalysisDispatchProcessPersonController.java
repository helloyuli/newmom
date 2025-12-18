package com.cnatii.mom.product.controller;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessPersonBiz;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessPersonModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcessPerson;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessPersonMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchProcessPersonService;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPersonPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisDispatchProcessPersonPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisDispatchProcessPersonGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessPersonQueryVo;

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
 * 工序派工员工表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-dispatch-process-person")
@Tag(name = "工序派工员工表")
public class ModelAnalysisDispatchProcessPersonController {

    private final ModelAnalysisDispatchProcessPersonBiz biz;
    private final ModelAnalysisDispatchProcessPersonService service;

    @Autowired(required = false)
    public ModelAnalysisDispatchProcessPersonController(ModelAnalysisDispatchProcessPersonBiz biz, ModelAnalysisDispatchProcessPersonService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成工序派工员工表
     *
     * @param putVo 生成工序派工员工表vo
     * @return 新增结果
     */
    @PostMapping("/save")
    @Operation(summary = "保存员工")
    public RestResult<String> saveOrUpdate(@RequestBody @Valid ModelAnalysisDispatchProcessPersonPutVo putVo) {

        // 1、新增处理
        ModelAnalysisDispatchProcessPersonModifyDto personModifyDto = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.saveOrUpdate(personModifyDto);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    /**
     * 批量派工、生成工序派工员工表
     *
     * @param putVo 生成工序派工员工表vo
     * @return 新增结果
     */
    @PostMapping("/batchSave")
    @Operation(summary = "保存员工")
    public RestResult<String> batchSaveOrUpdate(@RequestBody @Valid ModelAnalysisDispatchProcessPersonPutVo putVo) {

        // 1、新增处理
        ModelAnalysisDispatchProcessPersonModifyDto personModifyDto = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.batchSaveOrUpdate(personModifyDto);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    /**
     * 删除员工信息根据工序来
     *
     * @param putVo 修改vo
     * @return 新增结果
     */
    @PostMapping("/deleteByProcess")
    @Operation(summary = "删除员工信息根据工序来")
    public RestResult<String> deleteByProcess(@RequestBody @Valid ModelAnalysisDispatchProcessPersonPutVo putVo) {

        // 1、新增处理
        ModelAnalysisDispatchProcessPersonModifyDto personModifyDto = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.deleteByProcess(personModifyDto);

        return saveFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 生成工序派工员工表
     *
     * @param putVo 生成工序派工员工表vo
     * @return 新增结果
     */
    @PostMapping("/updateOpenFlag")
    @Operation(summary = "修改启用状态")
    public RestResult<String> updateOpenFlag(@RequestBody @Valid ModelAnalysisDispatchProcessPersonPutVo putVo) {

        // 1、新增处理
        Boolean saveFlg = biz.update(ModelAnalysisDispatchProcessPersonModifyDto.builder().id(putVo.getId()).openFlag(putVo.getOpenFlag()).build());

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    /**
     * 删除员工信息根据工序来
     *
     * @param putVo 修改vo
     * @return 新增结果
     */
    @PostMapping("/updateOpenFlagByProcess")
    @Operation(summary = "修改启用状态员工信息根据工序来")
    public RestResult<String> updateOpenFlagByProcess(@RequestBody @Valid ModelAnalysisDispatchProcessPersonPutVo putVo) {

        // 1、新增处理
        ModelAnalysisDispatchProcessPersonModifyDto personModifyDto = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.putVo2Dto(putVo);

        Boolean saveFlg = service.updateOpenFlagByProcess(personModifyDto);

        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    /**
     * 删除工序派工员工表
     *
     * @param id 工序派工员工表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工序派工员工表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    //todo 待定(后续等部门确定之后再完善)
//    @PostMapping("/queryDeptTree")
//    @Operation(summary = "查询部门信息(默认车分、配套部门)信息")
//    public RestResult<List<JSONObject>> queryDeptTree(@RequestBody ModelAnalysisDispatchProcessPersonQueryVo queryVo) {
//
//        return RestResult.success(service.queryDeptTree(queryVo));
//    }


    /**
     * 查询工序派工员工表
     * @param queryVo
     * @return
     */
    @PostMapping("/queryUserList")
    @Operation(summary = "查询员工信息")
    public RestResult<List<JSONObject>> queryUserList(@RequestBody ModelAnalysisDispatchProcessPersonQueryVo queryVo) {

        return RestResult.success(service.queryUserList(queryVo));
    }



}
