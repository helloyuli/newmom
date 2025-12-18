package com.cnatii.mom.system.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.system.biz.WorkFileBiz;
import com.cnatii.mom.common.system.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.system.dto.modify.WorkFileModifyDto;
import com.cnatii.mom.common.system.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.system.dto.view.WorkFileViewDto;
import com.cnatii.mom.system.entity.WorkFile;
import com.cnatii.mom.system.mapper.PageMapper;
import com.cnatii.mom.system.mapper.WorkFileMapper;
import com.cnatii.mom.system.vo.input.WorkFilePostVo;
import com.cnatii.mom.system.vo.input.WorkFilePutVo;
import com.cnatii.mom.system.vo.output.WorkFileGetVo;
import com.cnatii.mom.system.vo.query.WorkFileQueryVo;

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
 * 公共文件库 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/work-file")
@Tag(name = "公共文件库")
public class WorkFileController {

    private final WorkFileBiz biz;

    @Autowired(required = false)
    public WorkFileController(WorkFileBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成公共文件库
     *
     * @param postWorkFileVo 生成公共文件库vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增公共文件库")
    public RestResult<String> add(@RequestBody @Valid WorkFilePostVo postWorkFileVo) {

        // 1、新增处理
        WorkFileAddDto addDto = WorkFileMapper.INSTANCE.postVo2Dto(postWorkFileVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新公共文件库
     *
     * @param putWorkFileVo 更新公共文件库vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新公共文件库")
    public RestResult<String> update(@RequestBody @Valid WorkFilePutVo putWorkFileVo) {

        // 1、更新处理
        WorkFileModifyDto modifyDto = WorkFileMapper.INSTANCE.putVo2Dto(putWorkFileVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除公共文件库
     *
     * @param id 公共文件库Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除公共文件库")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询公共文件库列表
     *
     * @param queryWorkFileVo 查询公共文件库vo
     * @return 公共文件库列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询公共文件库列表")
    public RestResult<List<WorkFileGetVo>> queryPage(@RequestBody @Valid WorkFileQueryVo queryWorkFileVo) {

        //1、信息转换处理
        WorkFileQueryDto queryWorkFileDto = WorkFileMapper.INSTANCE.queryVo2Dto(queryWorkFileVo);

        //2、查询处理
        PageInfo<WorkFileViewDto> pageInfo = biz.queryWorkFilePage(queryWorkFileDto);

        List<WorkFileGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WorkFileMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询公共文件库列表（不分页）
     *
     * @param queryWorkFileVo 查询公共文件库vo
     * @return 公共文件库列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询公共文件库列表")
    public RestResult<List<WorkFileGetVo>> queryList(@RequestBody @Valid WorkFileQueryVo queryWorkFileVo) {

        //1、信息转换处理
        WorkFileQueryDto queryWorkFileDto = WorkFileMapper.INSTANCE.queryVo2Dto(queryWorkFileVo);

        //2、查询处理
        List<WorkFile> viewDtoList = biz.queryList(queryWorkFileDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WorkFileGetVo> getVoList = WorkFileMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询公共文件库详情
     *
     * @param id 公共文件库ID
     * @return 公共文件库信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据公共文件库ID查询公共文件库详情")
    public RestResult<WorkFileGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WorkFile viewWorkFileDto = biz.queryById(id);
        if (viewWorkFileDto == null) {
            return RestResult.success(null);
        }

        WorkFileGetVo getWorkFileVo = WorkFileMapper.INSTANCE.entity2Vo(viewWorkFileDto);
        return RestResult.success(getWorkFileVo);
    }

}
