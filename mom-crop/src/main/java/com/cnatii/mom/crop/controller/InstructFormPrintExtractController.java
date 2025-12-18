package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.InstructFormPrintExtractBiz;
import com.cnatii.mom.common.crop.dto.add.InstructFormPrintExtractAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintExtractModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintExtractQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintExtractViewDto;
import com.cnatii.mom.crop.entity.InstructFormPrintExtract;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.InstructFormPrintExtractMapper;
import com.cnatii.mom.crop.vo.input.InstructFormPrintExtractPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormPrintExtractPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormPrintExtractGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormPrintExtractQueryVo;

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
 * 裁片抽包记录 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-print-extract")
@Tag(name = "裁片抽包记录")
public class InstructFormPrintExtractController {

    private final InstructFormPrintExtractBiz biz;

    @Autowired(required = false)
    public InstructFormPrintExtractController(InstructFormPrintExtractBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成裁片抽包记录
     *
     * @param postInstructFormPrintExtractVo 生成裁片抽包记录vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁片抽包记录")
    public RestResult<String> add(@RequestBody @Valid InstructFormPrintExtractPostVo postInstructFormPrintExtractVo) {

        // 1、新增处理
        InstructFormPrintExtractAddDto addDto = InstructFormPrintExtractMapper.INSTANCE.postVo2Dto(postInstructFormPrintExtractVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁片抽包记录
     *
     * @param putInstructFormPrintExtractVo 更新裁片抽包记录vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁片抽包记录")
    public RestResult<String> update(@RequestBody @Valid InstructFormPrintExtractPutVo putInstructFormPrintExtractVo) {

        // 1、更新处理
        InstructFormPrintExtractModifyDto modifyDto = InstructFormPrintExtractMapper.INSTANCE.putVo2Dto(putInstructFormPrintExtractVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁片抽包记录
     *
     * @param id 裁片抽包记录Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁片抽包记录")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁片抽包记录列表
     *
     * @param queryInstructFormPrintExtractVo 查询裁片抽包记录vo
     * @return 裁片抽包记录列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁片抽包记录列表")
    public RestResult<List<InstructFormPrintExtractGetVo>> queryPage(@RequestBody @Valid InstructFormPrintExtractQueryVo queryInstructFormPrintExtractVo) {

        //1、信息转换处理
        InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto = InstructFormPrintExtractMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintExtractVo);

        //2、查询处理
        PageInfo<InstructFormPrintExtractViewDto> pageInfo = biz.queryInstructFormPrintExtractPage(queryInstructFormPrintExtractDto);

        List<InstructFormPrintExtractGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormPrintExtractMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁片抽包记录列表（不分页）
     *
     * @param queryInstructFormPrintExtractVo 查询裁片抽包记录vo
     * @return 裁片抽包记录列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁片抽包记录列表")
    public RestResult<List<InstructFormPrintExtractGetVo>> queryList(@RequestBody @Valid InstructFormPrintExtractQueryVo queryInstructFormPrintExtractVo) {

        //1、信息转换处理
        InstructFormPrintExtractQueryDto queryInstructFormPrintExtractDto = InstructFormPrintExtractMapper.INSTANCE.queryVo2Dto(queryInstructFormPrintExtractVo);

        //2、查询处理
        List<InstructFormPrintExtract> viewDtoList = biz.queryList(queryInstructFormPrintExtractDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructFormPrintExtractGetVo> getVoList = InstructFormPrintExtractMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁片抽包记录详情
     *
     * @param id 裁片抽包记录ID
     * @return 裁片抽包记录信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁片抽包记录ID查询裁片抽包记录详情")
    public RestResult<InstructFormPrintExtractGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InstructFormPrintExtract viewInstructFormPrintExtractDto = biz.queryById(id);
        if (viewInstructFormPrintExtractDto == null) {
            return RestResult.success(null);
        }

        InstructFormPrintExtractGetVo getInstructFormPrintExtractVo = InstructFormPrintExtractMapper.INSTANCE.entity2Vo(viewInstructFormPrintExtractDto);
        return RestResult.success(getInstructFormPrintExtractVo);
    }

}
