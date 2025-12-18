package com.cnatii.mom.crop.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.crop.biz.InstructFormBedNumBiz;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedNumModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.mapper.InstructFormBedNumMapper;
import com.cnatii.mom.crop.vo.input.InstructFormBedNumPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormBedNumPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedNumGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedNumQueryVo;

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
 * 裁剪任务床次唛架 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form-bed-num")
@Tag(name = "裁剪任务床次唛架")
public class InstructFormBedNumController {

    private final InstructFormBedNumBiz biz;

    @Autowired(required = false)
    public InstructFormBedNumController(InstructFormBedNumBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成裁剪任务床次唛架
     *
     * @param postInstructFormBedNumVo 生成裁剪任务床次唛架vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增裁剪任务床次唛架")
    public RestResult<String> add(@RequestBody @Valid InstructFormBedNumPostVo postInstructFormBedNumVo) {

        // 1、新增处理
        InstructFormBedNumAddDto addDto = InstructFormBedNumMapper.INSTANCE.postVo2Dto(postInstructFormBedNumVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新裁剪任务床次唛架
     *
     * @param putInstructFormBedNumVo 更新裁剪任务床次唛架vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪任务床次唛架")
    public RestResult<String> update(@RequestBody @Valid InstructFormBedNumPutVo putInstructFormBedNumVo) {

        // 1、更新处理
        InstructFormBedNumModifyDto modifyDto = InstructFormBedNumMapper.INSTANCE.putVo2Dto(putInstructFormBedNumVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪任务床次唛架
     *
     * @param id 裁剪任务床次唛架Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪任务床次唛架")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪任务床次唛架列表
     *
     * @param queryInstructFormBedNumVo 查询裁剪任务床次唛架vo
     * @return 裁剪任务床次唛架列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪任务床次唛架列表")
    public RestResult<List<InstructFormBedNumGetVo>> queryPage(@RequestBody @Valid InstructFormBedNumQueryVo queryInstructFormBedNumVo) {

        //1、信息转换处理
        InstructFormBedNumQueryDto queryInstructFormBedNumDto = InstructFormBedNumMapper.INSTANCE.queryVo2Dto(queryInstructFormBedNumVo);

        //2、查询处理
        PageInfo<InstructFormBedNumViewDto> pageInfo = biz.queryInstructFormBedNumPage(queryInstructFormBedNumDto);

        List<InstructFormBedNumGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InstructFormBedNumMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪任务床次唛架列表（不分页）
     *
     * @param queryInstructFormBedNumVo 查询裁剪任务床次唛架vo
     * @return 裁剪任务床次唛架列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪任务床次唛架列表")
    public RestResult<List<InstructFormBedNumGetVo>> queryList(@RequestBody @Valid InstructFormBedNumQueryVo queryInstructFormBedNumVo) {

        //1、信息转换处理
        InstructFormBedNumQueryDto queryInstructFormBedNumDto = InstructFormBedNumMapper.INSTANCE.queryVo2Dto(queryInstructFormBedNumVo);

        //2、查询处理
        List<InstructFormBedNum> viewDtoList = biz.queryList(queryInstructFormBedNumDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InstructFormBedNumGetVo> getVoList = InstructFormBedNumMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪任务床次唛架详情
     *
     * @param id 裁剪任务床次唛架ID
     * @return 裁剪任务床次唛架信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪任务床次唛架ID查询裁剪任务床次唛架详情")
    public RestResult<InstructFormBedNumGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InstructFormBedNum viewInstructFormBedNumDto = biz.queryById(id);
        if (viewInstructFormBedNumDto == null) {
            return RestResult.success(null);
        }

        InstructFormBedNumGetVo getInstructFormBedNumVo = InstructFormBedNumMapper.INSTANCE.entity2Vo(viewInstructFormBedNumDto);
        return RestResult.success(getInstructFormBedNumVo);
    }

}
