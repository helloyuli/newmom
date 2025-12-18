package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.QuarterlyCapacityBiz;
import com.cnatii.mom.common.pdm.dto.add.QuarterlyCapacityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.QuarterlyCapacityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.QuarterlyCapacityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.QuarterlyCapacityViewDto;
import com.cnatii.mom.pdm.entity.QuarterlyCapacity;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.QuarterlyCapacityMapper;
import com.cnatii.mom.pdm.service.QuarterlyCapacityService;
import com.cnatii.mom.pdm.vo.input.QuarterlyCapacityPostVo;
import com.cnatii.mom.pdm.vo.input.QuarterlyCapacityPutVo;
import com.cnatii.mom.pdm.vo.output.QuarterlyCapacityGetVo;
import com.cnatii.mom.pdm.vo.query.QuarterlyCapacityQueryVo;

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
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 开发季度产能表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/quarterly-capacity")
@Tag(name = "开发季度产能表")
public class QuarterlyCapacityController {

    private final QuarterlyCapacityBiz biz;

    @Resource
    private QuarterlyCapacityService service;

    @Autowired(required = false)
    public QuarterlyCapacityController(QuarterlyCapacityBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成开发季度产能表
     *
     * @param postQuarterlyCapacityVo 生成开发季度产能表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增开发季度产能表")
    public RestResult<String> add(@RequestBody @Valid QuarterlyCapacityPostVo postQuarterlyCapacityVo) {

        // 1、新增处理
        QuarterlyCapacityAddDto addDto = QuarterlyCapacityMapper.INSTANCE.postVo2Dto(postQuarterlyCapacityVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新开发季度产能表
     *
     * @param putQuarterlyCapacityVo 更新开发季度产能表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新开发季度产能表")
    public RestResult<String> update(@RequestBody @Valid QuarterlyCapacityPutVo putQuarterlyCapacityVo) {

        // 1、更新处理
        QuarterlyCapacityModifyDto modifyDto = QuarterlyCapacityMapper.INSTANCE.putVo2Dto(putQuarterlyCapacityVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除开发季度产能表
     *
     * @param id 开发季度产能表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除开发季度产能表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询开发季度产能表列表
     *
     * @param queryQuarterlyCapacityVo 查询开发季度产能表vo
     * @return 开发季度产能表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询开发季度产能表列表")
    public RestResult<List<QuarterlyCapacityGetVo>> queryPage(@RequestBody @Valid QuarterlyCapacityQueryVo queryQuarterlyCapacityVo) {

        //1、信息转换处理
        QuarterlyCapacityQueryDto queryQuarterlyCapacityDto = QuarterlyCapacityMapper.INSTANCE.queryVo2Dto(queryQuarterlyCapacityVo);

        //2、查询处理
        PageInfo<QuarterlyCapacityViewDto> pageInfo = biz.queryQuarterlyCapacityPage(queryQuarterlyCapacityDto);

        List<QuarterlyCapacityGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = QuarterlyCapacityMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询开发季度产能表列表（不分页）
     *
     * @param queryQuarterlyCapacityVo 查询开发季度产能表vo
     * @return 开发季度产能表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询开发季度产能表列表")
    public RestResult<List<QuarterlyCapacityGetVo>> queryList(@RequestBody @Valid QuarterlyCapacityQueryVo queryQuarterlyCapacityVo) {

        //1、信息转换处理
        QuarterlyCapacityQueryDto queryQuarterlyCapacityDto = QuarterlyCapacityMapper.INSTANCE.queryVo2Dto(queryQuarterlyCapacityVo);

        //2、查询处理
        List<QuarterlyCapacity> viewDtoList = biz.queryList(queryQuarterlyCapacityDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<QuarterlyCapacityGetVo> getVoList = QuarterlyCapacityMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询开发季度产能表详情
     *
     * @param id 开发季度产能表ID
     * @return 开发季度产能表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据开发季度产能表ID查询开发季度产能表详情")
    public RestResult<QuarterlyCapacityGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        QuarterlyCapacity viewQuarterlyCapacityDto = biz.queryById(id);
        if (viewQuarterlyCapacityDto == null) {
            return RestResult.success(null);
        }

        QuarterlyCapacityGetVo getQuarterlyCapacityVo = QuarterlyCapacityMapper.INSTANCE.entity2Vo(viewQuarterlyCapacityDto);
        return RestResult.success(getQuarterlyCapacityVo);
    }


    /**
     *  导入开发季度产能表
     *
     * @param file  文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "导入开发季度产能表")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file) {
        Boolean importFlg = service.importExcel(file);
        return importFlg ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

}
