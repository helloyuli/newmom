package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.DevelopProblemBiz;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemViewDto;
import com.cnatii.mom.pdm.entity.DevelopProblem;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.DevelopProblemMapper;
import com.cnatii.mom.pdm.mapper.SampleClothingQualityMapper;
import com.cnatii.mom.pdm.service.DevelopProblemService;
import com.cnatii.mom.pdm.vo.input.DevelopProblemPostVo;
import com.cnatii.mom.pdm.vo.input.DevelopProblemPutVo;
import com.cnatii.mom.pdm.vo.output.DevelopProblemGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopProblemQueryVo;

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
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 开发问题汇总主表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/develop-problem")
@Tag(name = "开发问题汇总主表")
public class DevelopProblemController {

    private final DevelopProblemBiz biz;
    private final DevelopProblemService service;

    @Autowired(required = false)
    public DevelopProblemController(DevelopProblemBiz biz, DevelopProblemService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成开发问题汇总主表
     *
     * @param postDevelopProblemVo 生成开发问题汇总主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增开发问题汇总主表")
    public RestResult<String> add(@RequestBody @Valid DevelopProblemPostVo postDevelopProblemVo) {

        // 1、新增处理
        DevelopProblemAddDto addDto = DevelopProblemMapper.INSTANCE.postVo2Dto(postDevelopProblemVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新开发问题汇总主表
     *
     * @param putDevelopProblemVo 更新开发问题汇总主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新开发问题汇总主表")
    public RestResult<String> update(@RequestBody @Valid DevelopProblemPutVo putDevelopProblemVo) {

        // 1、更新处理
        DevelopProblemModifyDto modifyDto = DevelopProblemMapper.INSTANCE.putVo2Dto(putDevelopProblemVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除开发问题汇总主表
     *
     * @param id 开发问题汇总主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除开发问题汇总主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询开发问题汇总主表列表
     *
     * @param queryDevelopProblemVo 查询开发问题汇总主表vo
     * @return 开发问题汇总主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询开发问题汇总主表列表")
    public RestResult<List<DevelopProblemGetVo>> queryPage(@RequestBody @Valid DevelopProblemQueryVo queryDevelopProblemVo) {

        //1、信息转换处理
        DevelopProblemQueryDto queryDevelopProblemDto = DevelopProblemMapper.INSTANCE.queryVo2Dto(queryDevelopProblemVo);

        //2、查询处理
        PageInfo<DevelopProblemViewDto> pageInfo = service.queryDevelopProblemPage(queryDevelopProblemDto);

        List<DevelopProblemGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DevelopProblemMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }



    /**
     * 查询开发问题汇总主表详情
     *
     * @param id 开发问题汇总主表ID
     * @return 开发问题汇总主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据开发问题汇总主表ID查询开发问题汇总主表详情")
    public RestResult<DevelopProblemGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        DevelopProblem viewDevelopProblemDto = biz.queryById(id);
        if (viewDevelopProblemDto == null) {
            return RestResult.success(null);
        }

        DevelopProblemGetVo getDevelopProblemVo = DevelopProblemMapper.INSTANCE.entity2Vo(viewDevelopProblemDto);
        return RestResult.success(getDevelopProblemVo);
    }

}
