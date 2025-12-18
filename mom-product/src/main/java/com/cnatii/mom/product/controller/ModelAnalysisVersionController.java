package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ModelAnalysisVersionBiz;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisVersionAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisVersionModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisVersionQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisVersionViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisVersion;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisVersionMapper;
import com.cnatii.mom.product.service.ModelAnalysisVersionService;
import com.cnatii.mom.product.vo.input.ModelAnalysisVersionPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisVersionPutVo;
import com.cnatii.mom.product.vo.input.ReportRecordBagPostVoV2;
import com.cnatii.mom.product.vo.output.ModelAnalysisVersionGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisVersionQueryVo;

import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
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
 * 款式分析版本表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-version")
@Tag(name = "款式分析版本表")
public class ModelAnalysisVersionController {
    @Resource
    private ModelAnalysisVersionBiz biz;

    @Resource
    private ModelAnalysisVersionService service;


    /**
     * 生成款式分析版本表
     *
     * @param postModelAnalysisVersionVo 生成款式分析版本表vo
     * @return 新增结果
     */
    @PostMapping("/createVersion")
    @Operation(summary = "新增款式分析版本表")
    public RestResult<String> add(@RequestBody @Valid ModelAnalysisVersionPostVo postModelAnalysisVersionVo) {

        // 1、新增处理
        ModelAnalysisVersionAddDto addDto = ModelAnalysisVersionMapper.INSTANCE.postVo2Dto(postModelAnalysisVersionVo);

        Boolean addFlg = service.createVersion(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式分析版本表
     *
     * @param putModelAnalysisVersionVo 更新款式分析版本表vo
     * @return 更新结果
     */
    @PutMapping("/updateVersion")
    @Operation(summary = "更新款式分析版本表")
    public RestResult<String> update(@RequestBody @Valid ModelAnalysisVersionPutVo putModelAnalysisVersionVo) {

        // 1、更新处理
        ModelAnalysisVersionModifyDto modifyDto = ModelAnalysisVersionMapper.INSTANCE.putVo2Dto(putModelAnalysisVersionVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 新增或更新款式分析版本表-报工提交提示
     * @param putModelAnalysisVersionVo 请求信息
     * @return 提示信息
     */
    @PostMapping({"/createOrUpdateVersionPrompt"})
    @Operation(summary = "新增或更新款式分析版本表-报工提交提示")
    @RepeatSubmit
    public RestResult<ObjectNode> createOrUpdateVersionPrompt(@RequestBody @Valid ModelAnalysisVersionPutVo putModelAnalysisVersionVo) {
        // 1、更新处理
        ModelAnalysisVersionModifyDto modifyDto = ModelAnalysisVersionMapper.INSTANCE.putVo2Dto(putModelAnalysisVersionVo);
        return RestResult.success(service.createOrUpdateVersionPrompt(modifyDto));
    }


    /**
     * 删除款式分析版本表
     *
     * @param id 款式分析版本表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式分析版本表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式分析版本表列表
     *
     * @param queryModelAnalysisVersionVo 查询款式分析版本表vo
     * @return 款式分析版本表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式分析版本表列表")
    public RestResult<List<ModelAnalysisVersionGetVo>> queryPage(@RequestBody @Valid ModelAnalysisVersionQueryVo queryModelAnalysisVersionVo) {

        //1、信息转换处理
        ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto = ModelAnalysisVersionMapper.INSTANCE.queryVo2Dto(queryModelAnalysisVersionVo);

        //2、查询处理
        PageInfo<ModelAnalysisVersionViewDto> pageInfo = biz.queryModelAnalysisVersionPage(queryModelAnalysisVersionDto);

        List<ModelAnalysisVersionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisVersionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式分析版本表列表（不分页）
     *
     * @param queryModelAnalysisVersionVo 查询款式分析版本表vo
     * @return 款式分析版本表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式分析版本表列表")
    public RestResult<List<ModelAnalysisVersionGetVo>> queryList(@RequestBody @Valid ModelAnalysisVersionQueryVo queryModelAnalysisVersionVo) {

        //1、信息转换处理
        ModelAnalysisVersionQueryDto queryModelAnalysisVersionDto = ModelAnalysisVersionMapper.INSTANCE.queryVo2Dto(queryModelAnalysisVersionVo);

        //2、查询处理
        List<ModelAnalysisVersion> viewDtoList = biz.queryList(queryModelAnalysisVersionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisVersionGetVo> getVoList = ModelAnalysisVersionMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式分析版本表详情
     *
     * @param id 款式分析版本表ID
     * @return 款式分析版本表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式分析版本表ID查询款式分析版本表详情")
    public RestResult<ModelAnalysisVersionGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelAnalysisVersion viewModelAnalysisVersionDto = biz.queryById(id);
        if (viewModelAnalysisVersionDto == null) {
            return RestResult.success(null);
        }

        ModelAnalysisVersionGetVo getModelAnalysisVersionVo = ModelAnalysisVersionMapper.INSTANCE.entity2Vo(viewModelAnalysisVersionDto);
        return RestResult.success(getModelAnalysisVersionVo);
    }

}
