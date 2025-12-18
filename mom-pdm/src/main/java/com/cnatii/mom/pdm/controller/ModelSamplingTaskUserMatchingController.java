package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskUserMatchingBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskUserMatchingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskUserMatchingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskUserMatchingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskUserMatchingViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskUserMatching;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskUserMatchingMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskUserMatchingService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskUserMatchingPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskUserMatchingPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskUserMatchingGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskUserMatchingQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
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
 * 打版任务用户匹配表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-sampling-task-user-matching")
@Tag(name = "打版任务用户匹配表")
public class ModelSamplingTaskUserMatchingController {

    private final ModelSamplingTaskUserMatchingBiz biz;
    private final ModelSamplingTaskUserMatchingService service;

    @Autowired(required = false)
    public ModelSamplingTaskUserMatchingController(ModelSamplingTaskUserMatchingBiz biz, ModelSamplingTaskUserMatchingService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成打版任务用户匹配表
     *
     * @param postModelSamplingTaskUserMatchingVo 生成打版任务用户匹配表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增打版任务用户匹配表")
    public RestResult<String> add(@RequestBody @Valid ModelSamplingTaskUserMatchingPostVo postModelSamplingTaskUserMatchingVo) {

        // 1、新增处理
        ModelSamplingTaskUserMatchingAddDto addDto = ModelSamplingTaskUserMatchingMapper.INSTANCE.postVo2Dto(postModelSamplingTaskUserMatchingVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新打版任务用户匹配表
     *
     * @param putModelSamplingTaskUserMatchingVo 更新打版任务用户匹配表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新打版任务用户匹配表")
    public RestResult<String> update(@RequestBody @Valid ModelSamplingTaskUserMatchingPutVo putModelSamplingTaskUserMatchingVo) {

        // 1、更新处理
        ModelSamplingTaskUserMatchingModifyDto modifyDto = ModelSamplingTaskUserMatchingMapper.INSTANCE.putVo2Dto(putModelSamplingTaskUserMatchingVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除打版任务用户匹配表
     *
     * @param id 打版任务用户匹配表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除打版任务用户匹配表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询打版任务用户匹配表列表
     *
     * @param queryModelSamplingTaskUserMatchingVo 查询打版任务用户匹配表vo
     * @return 打版任务用户匹配表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询打版任务用户匹配表列表")
    public RestResult<List<ModelSamplingTaskUserMatchingGetVo>> queryPage(@RequestBody @Valid ModelSamplingTaskUserMatchingQueryVo queryModelSamplingTaskUserMatchingVo) {

        //1、信息转换处理
        ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto = ModelSamplingTaskUserMatchingMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskUserMatchingVo);

        //2、查询处理
        PageInfo<ModelSamplingTaskUserMatchingViewDto> pageInfo = biz.queryModelSamplingTaskUserMatchingPage(queryModelSamplingTaskUserMatchingDto);

        List<ModelSamplingTaskUserMatchingGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelSamplingTaskUserMatchingMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询打版任务用户匹配表列表（不分页）
     *
     * @param queryModelSamplingTaskUserMatchingVo 查询打版任务用户匹配表vo
     * @return 打版任务用户匹配表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询打版任务用户匹配表列表")
    public RestResult<List<ModelSamplingTaskUserMatchingGetVo>> queryList(@RequestBody @Valid ModelSamplingTaskUserMatchingQueryVo queryModelSamplingTaskUserMatchingVo) {

        //1、信息转换处理
        ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto = ModelSamplingTaskUserMatchingMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskUserMatchingVo);

        //2、查询处理
        List<ModelSamplingTaskUserMatching> viewDtoList = biz.queryList(queryModelSamplingTaskUserMatchingDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelSamplingTaskUserMatchingGetVo> getVoList = ModelSamplingTaskUserMatchingMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询打版任务用户匹配表详情
     *
     * @param id 打版任务用户匹配表ID
     * @return 打版任务用户匹配表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据打版任务用户匹配表ID查询打版任务用户匹配表详情")
    public RestResult<ModelSamplingTaskUserMatchingGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelSamplingTaskUserMatching viewModelSamplingTaskUserMatchingDto = biz.queryById(id);
        if (viewModelSamplingTaskUserMatchingDto == null) {
            return RestResult.success(null);
        }

        ModelSamplingTaskUserMatchingGetVo getModelSamplingTaskUserMatchingVo = ModelSamplingTaskUserMatchingMapper.INSTANCE.entity2Vo(viewModelSamplingTaskUserMatchingDto);
        return RestResult.success(getModelSamplingTaskUserMatchingVo);
    }


    /**
     * 通过excel导入用户匹配数据
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "通过excel导入用户匹配数据")
    public RestResult<String> importExcel(@Valid MultipartFile file) {
        return service.importExcel(file);
    }




    /**
     * 根据条件筛选进行匹配纸样师
     *
     * @param queryModelSamplingTaskUserMatchingVo 查询打版任务用户匹配表vo
     * @return 结果
     */
    @PostMapping("/match")
    @Operation(summary = "根据条件筛选进行匹配纸样师")
    public RestResult<String> match(@RequestBody @Valid ModelSamplingTaskUserMatchingQueryVo queryModelSamplingTaskUserMatchingVo) {
        ModelSamplingTaskUserMatchingQueryDto queryDto = ModelSamplingTaskUserMatchingMapper.INSTANCE.queryVo2Dto(queryModelSamplingTaskUserMatchingVo);
        return RestResult.success(service.match(queryDto)? "匹配成功" : "匹配失败");
    }


}
