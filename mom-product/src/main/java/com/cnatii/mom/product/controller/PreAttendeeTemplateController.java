package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PreAttendeeTemplateBiz;
import com.cnatii.mom.common.product.dto.add.PreAttendeeTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.PreAttendeeTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.PreAttendeeTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.cnatii.mom.product.entity.PreAttendeeTemplate;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreAttendeeTemplateMapper;
import com.cnatii.mom.product.service.PreAttendeeTemplateService;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplateBtachVo;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplatePostVo;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplatePutVo;
import com.cnatii.mom.product.vo.output.PreAttendeeTemplateGetVo;
import com.cnatii.mom.product.vo.query.PreAttendeeTemplateQueryVo;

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
 * 产前会议-参会人员模板表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-attendee-template")
@Tag(name = "产前会议-参会人员模板表")
public class PreAttendeeTemplateController {

    private final PreAttendeeTemplateBiz biz;
    private final PreAttendeeTemplateService service;

    @Autowired(required = false)
    public PreAttendeeTemplateController(PreAttendeeTemplateBiz biz, PreAttendeeTemplateService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成产前会议-参会人员模板表
     *
     * @param postPreAttendeeTemplateVo 生成产前会议-参会人员模板表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前会议-参会人员模板表")
    public RestResult<String> add(@RequestBody @Valid PreAttendeeTemplateBtachVo postPreAttendeeTemplateVo) {
        return  service.add(postPreAttendeeTemplateVo) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前会议-参会人员模板表
     *
     * @param postPreAttendeeTemplateVo 更新产前会议-参会人员模板表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前会议-参会人员模板表")
    public RestResult<String> update(@RequestBody @Valid PreAttendeeTemplateBtachVo postPreAttendeeTemplateVo) {
        return service.update(postPreAttendeeTemplateVo) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前会议-参会人员模板表
     *
     * @param id 产前会议-参会人员模板表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前会议-参会人员模板表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前会议-参会人员模板表列表
     *
     * @param queryPreAttendeeTemplateVo 查询产前会议-参会人员模板表vo
     * @return 产前会议-参会人员模板表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前会议-参会人员模板表列表")
    public RestResult<List<PreAttendeeTemplateGetVo>> queryPage(@RequestBody @Valid PreAttendeeTemplateQueryVo queryPreAttendeeTemplateVo) {

        //1、信息转换处理
        PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto = PreAttendeeTemplateMapper.INSTANCE.queryVo2Dto(queryPreAttendeeTemplateVo);

        //2、查询处理
        PageInfo<PreAttendeeTemplateViewDto> pageInfo = biz.queryPreAttendeeTemplatePage(queryPreAttendeeTemplateDto);

        List<PreAttendeeTemplateGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreAttendeeTemplateMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前会议-参会人员模板表列表（不分页）
     *
     * @param queryPreAttendeeTemplateVo 查询产前会议-参会人员模板表vo
     * @return 产前会议-参会人员模板表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前会议-参会人员模板表列表")
    public RestResult<List<PreAttendeeTemplateGetVo>> queryList(@RequestBody @Valid PreAttendeeTemplateQueryVo queryPreAttendeeTemplateVo) {

        //1、信息转换处理
        PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto = PreAttendeeTemplateMapper.INSTANCE.queryVo2Dto(queryPreAttendeeTemplateVo);

        //2、查询处理
        List<PreAttendeeTemplate> viewDtoList = biz.queryList(queryPreAttendeeTemplateDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreAttendeeTemplateGetVo> getVoList = PreAttendeeTemplateMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前会议-参会人员模板表详情
     *
     * @param id 产前会议-参会人员模板表ID
     * @return 产前会议-参会人员模板表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前会议-参会人员模板表ID查询产前会议-参会人员模板表详情")
    public RestResult<PreAttendeeTemplateGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreAttendeeTemplate viewPreAttendeeTemplateDto = biz.queryById(id);
        if (viewPreAttendeeTemplateDto == null) {
            return RestResult.success(null);
        }

        PreAttendeeTemplateGetVo getPreAttendeeTemplateVo = PreAttendeeTemplateMapper.INSTANCE.entity2Vo(viewPreAttendeeTemplateDto);
        return RestResult.success(getPreAttendeeTemplateVo);
    }


    /**
     * 发起会议 选择参会人员下拉框查询
     *
     * @param queryPreAttendeeTemplateVo 查询产前会议-参会人员模板表vo
     * @return 产前会议-参会人员模板表列表
     */
    @PostMapping("/queryDropDownList")
    @Operation(summary = "发起会议-选择参会人员下拉框查询")
    public RestResult<List<PreAttendeeTemplateBtachVo>> queryDropDownList(@RequestBody @Valid PreAttendeeTemplateQueryVo queryPreAttendeeTemplateVo) {

        //1、信息转换处理
        PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto = PreAttendeeTemplateMapper.INSTANCE.queryVo2Dto(queryPreAttendeeTemplateVo);

        //2、查询处理
        List<PreAttendeeTemplateBtachVo> viewDtoList = service.queryDropDownList(queryPreAttendeeTemplateDto);
        return RestResult.success(viewDtoList);
    }


    /**
     * 产前会议模板查询 列表
     *
     * @param queryPreAttendeeTemplateVo 查询产前会议-参会人员模板表vo
     * @return 产前会议-参会人员模板表列表
     */
    @PostMapping("/queryTemplateList")
    @Operation(summary = "根据条件查询产前会议模板")
    public RestResult<List<PreAttendeeTemplateGetVo>> queryTemplateList(@RequestBody @Valid PreAttendeeTemplateQueryVo queryPreAttendeeTemplateVo) {

        //1、信息转换处理
        PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto = PreAttendeeTemplateMapper.INSTANCE.queryVo2Dto(queryPreAttendeeTemplateVo);

        //2、查询处理
        List<PreAttendeeTemplateViewDto> viewDtoList = service.queryTemplateList(queryPreAttendeeTemplateDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreAttendeeTemplateGetVo> getVoList = PreAttendeeTemplateMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
