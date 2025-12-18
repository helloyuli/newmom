package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.InstructSettingCropMergeBiz;
import com.cnatii.mom.common.product.dto.add.InstructSettingCropMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingCropMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingCropMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingCropMergeViewDto;
import com.cnatii.mom.product.entity.InstructSettingCropMerge;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.InstructSettingCropMergeMapper;
import com.cnatii.mom.product.service.InstructSettingCropMergeService;
import com.cnatii.mom.product.vo.input.InstructSettingCropMergePostVo;
import com.cnatii.mom.product.vo.input.InstructSettingCropMergePutVo;
import com.cnatii.mom.product.vo.output.InstructSettingCropMergeGetVo;
import com.cnatii.mom.product.vo.query.InstructSettingCropMergeQueryVo;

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
 * 工作指令单裁剪信息合并表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-setting-crop-merge")
@Tag(name = "工作指令单裁剪信息合并表")
public class InstructSettingCropMergeController {

    private final InstructSettingCropMergeBiz biz;

    private final InstructSettingCropMergeService service;

    @Autowired(required = false)
    public InstructSettingCropMergeController(InstructSettingCropMergeBiz biz, InstructSettingCropMergeService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成工作指令单裁剪信息合并表
     *
     * @param postInstructSettingCropMergeVo 生成工作指令单裁剪信息合并表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工作指令单裁剪信息合并表")
    public RestResult<String> add(@RequestBody @Valid InstructSettingCropMergePostVo postInstructSettingCropMergeVo) {

        // 1、新增处理
        InstructSettingCropMergeAddDto addDto = InstructSettingCropMergeMapper.INSTANCE.postVo2Dto(postInstructSettingCropMergeVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新工作指令单裁剪信息合并表
     *
     * @param putInstructSettingCropMergeVo 更新工作指令单裁剪信息合并表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新工作指令单裁剪信息合并表")
    public RestResult<String> update(@RequestBody @Valid InstructSettingCropMergePutVo putInstructSettingCropMergeVo) {

        // 1、更新处理
        InstructSettingCropMergeModifyDto modifyDto = InstructSettingCropMergeMapper.INSTANCE.putVo2Dto(putInstructSettingCropMergeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除工作指令单裁剪信息合并表
     *
     * @param id 工作指令单裁剪信息合并表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除工作指令单裁剪信息合并表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询工作指令单裁剪信息合并表列表
     *
     * @param queryInstructSettingCropMergeVo 查询工作指令单裁剪信息合并表vo
     * @return 工作指令单裁剪信息合并表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工作指令单裁剪信息合并表列表")
    public RestResult<List<InstructSettingCropMergeGetVo>> queryPage(@RequestBody @Valid InstructSettingCropMergeQueryVo queryInstructSettingCropMergeVo) {

        //1、信息转换处理
        InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto = InstructSettingCropMergeMapper.INSTANCE.queryVo2Dto(queryInstructSettingCropMergeVo);

        //2、查询处理
        PageInfo<InstructSettingCropMergeViewDto> pageInfo = biz.queryInstructSettingCropMergePage(queryInstructSettingCropMergeDto);

        List<InstructSettingCropMergeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructSettingCropMergeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 分页查询工作指令单裁剪信息可合并表列表
     *
     * @param queryInstructSettingCropMergeVo 分页查询工作指令单裁剪信息可合并表列表vo
     * @return 工作指令单裁剪信息合并表列表
     */
    @PostMapping("/queryInformationThatCanBeMerged")
    @Operation(summary = "分页查询工作指令单裁剪信息可合并表列表")
    public RestResult<List<InstructSettingCropMergeGetVo>> queryInformationThatCanBeMerged(@RequestBody @Valid InstructSettingCropMergeQueryVo queryInstructSettingCropMergeVo) {

        //1、信息转换处理
        InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto = InstructSettingCropMergeMapper.INSTANCE.queryVo2Dto(queryInstructSettingCropMergeVo);

        //2、查询处理
        List<InstructSettingCropMerge> viewDtoList = service.queryInformationThatCanBeMerged(queryInstructSettingCropMergeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructSettingCropMergeGetVo> getVoList = InstructSettingCropMergeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 裁剪信息合并提交接口
     *
     * @param InstructSettingCropMergePutVo 裁剪信息合并提交接口vo
     * @return 新增结果
     */
    @PostMapping("/mergeCommit")
    @Operation(summary = "裁剪信息合并提交接口")
    public RestResult<String> mergeCommit(@RequestBody @Valid InstructSettingCropMergePutVo InstructSettingCropMergePutVo) {

        InstructSettingCropMergeModifyDto modifyDto = InstructSettingCropMergeMapper.INSTANCE.putVo2Dto(InstructSettingCropMergePutVo);
        modifyDto.setIdList(InstructSettingCropMergePutVo.getIdList());
        Boolean addFlg = service.mergeCommit(modifyDto);

        return addFlg ? RestResult.success("合并成功") : RestResult.fail("合并失败");
    }


    /**
     * 查询工作指令单裁剪信息合并表列表（不分页）
     *
     * @param queryInstructSettingCropMergeVo 查询工作指令单裁剪信息合并表vo
     * @return 工作指令单裁剪信息合并表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工作指令单裁剪信息合并表列表")
    public RestResult<List<InstructSettingCropMergeGetVo>> queryList(@RequestBody @Valid InstructSettingCropMergeQueryVo queryInstructSettingCropMergeVo) {

        //1、信息转换处理
        InstructSettingCropMergeQueryDto queryInstructSettingCropMergeDto = InstructSettingCropMergeMapper.INSTANCE.queryVo2Dto(queryInstructSettingCropMergeVo);

        //2、查询处理
        List<InstructSettingCropMerge> viewDtoList = biz.queryList(queryInstructSettingCropMergeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructSettingCropMergeGetVo> getVoList = InstructSettingCropMergeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询工作指令单裁剪信息合并表详情
     *
     * @param id 工作指令单裁剪信息合并表ID
     * @return 工作指令单裁剪信息合并表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工作指令单裁剪信息合并表ID查询工作指令单裁剪信息合并表详情")
    public RestResult<InstructSettingCropMergeGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InstructSettingCropMerge viewInstructSettingCropMergeDto = biz.queryById(id);
        if (viewInstructSettingCropMergeDto == null) {
            return RestResult.success(null);
        }

        InstructSettingCropMergeGetVo getInstructSettingCropMergeVo = InstructSettingCropMergeMapper.INSTANCE.entity2Vo(viewInstructSettingCropMergeDto);
        return RestResult.success(getInstructSettingCropMergeVo);
    }

}
