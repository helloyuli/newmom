package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.ModelPlushBasicSizeBiz;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushBasicSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushBasicSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushBasicSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelPlushBasicSize;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.ModelPlushBasicSizeMapper;
import com.cnatii.mom.pdm.service.ModelPlushBasicSizeService;
import com.cnatii.mom.pdm.vo.input.ModelPlushBasicSizePostVo;
import com.cnatii.mom.pdm.vo.input.ModelPlushBasicSizePutVo;
import com.cnatii.mom.pdm.vo.output.ModelPlushBasicSizeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelPlushBasicSizeQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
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
 * 款式基码充绒量表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-plush-basic-size")
@RequiredArgsConstructor
@Tag(name = "款式基码充绒量表")
public class ModelPlushBasicSizeController {

    private final ModelPlushBasicSizeBiz biz;
    private final ModelPlushBasicSizeService service;


    /**
     * 生成款式基码充绒量表
     *
     * @param postModelPlushBasicSizeVo 生成款式基码充绒量表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式基码充绒量表")
    public RestResult<String> add(@RequestBody @Valid ModelPlushBasicSizePostVo postModelPlushBasicSizeVo) {

        // 1、新增处理
        ModelPlushBasicSizeAddDto addDto = ModelPlushBasicSizeMapper.INSTANCE.postVo2Dto(postModelPlushBasicSizeVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式基码充绒量表
     *
     * @param putModelPlushBasicSizeVo 更新款式基码充绒量表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式基码充绒量表")
    public RestResult<String> update(@RequestBody @Valid ModelPlushBasicSizePutVo putModelPlushBasicSizeVo) {

        // 1、更新处理
        ModelPlushBasicSizeModifyDto modifyDto = ModelPlushBasicSizeMapper.INSTANCE.putVo2Dto(putModelPlushBasicSizeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式基码充绒量表
     *
     * @param id 款式基码充绒量表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基码充绒量表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式基码充绒量表列表
     *
     * @param queryModelPlushBasicSizeVo 查询款式基码充绒量表vo
     * @return 款式基码充绒量表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基码充绒量表列表")
    public RestResult<List<ModelPlushBasicSizeGetVo>> queryPage(@RequestBody @Valid ModelPlushBasicSizeQueryVo queryModelPlushBasicSizeVo) {

        //1、信息转换处理
        ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto = ModelPlushBasicSizeMapper.INSTANCE.queryVo2Dto(queryModelPlushBasicSizeVo);

        //2、查询处理
        PageInfo<ModelPlushBasicSizeViewDto> pageInfo = biz.queryModelPlushBasicSizePage(queryModelPlushBasicSizeDto);

        List<ModelPlushBasicSizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelPlushBasicSizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式基码充绒量表列表（不分页）
     *
     * @param queryModelPlushBasicSizeVo 查询款式基码充绒量表vo
     * @return 款式基码充绒量表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式基码充绒量表列表")
    public RestResult<List<ModelPlushBasicSizeGetVo>> queryList(@RequestBody @Valid ModelPlushBasicSizeQueryVo queryModelPlushBasicSizeVo) {

        //1、信息转换处理
        ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto = ModelPlushBasicSizeMapper.INSTANCE.queryVo2Dto(queryModelPlushBasicSizeVo);

        //2、查询处理
        List<ModelPlushBasicSize> viewDtoList = biz.queryList(queryModelPlushBasicSizeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelPlushBasicSizeGetVo> getVoList = ModelPlushBasicSizeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式基码充绒量表详情
     *
     * @param id 款式基码充绒量表ID
     * @return 款式基码充绒量表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基码充绒量表ID查询款式基码充绒量表详情")
    public RestResult<ModelPlushBasicSizeGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelPlushBasicSize viewModelPlushBasicSizeDto = biz.queryById(id);
        if (viewModelPlushBasicSizeDto == null) {
            return RestResult.success(null);
        }

        ModelPlushBasicSizeGetVo getModelPlushBasicSizeVo = ModelPlushBasicSizeMapper.INSTANCE.entity2Vo(viewModelPlushBasicSizeDto);
        return RestResult.success(getModelPlushBasicSizeVo);
    }


    /**
     * 设置基本尺寸
     *
     * @param postModelPlushBasicSizeVo 后置模型毛绒基本尺寸vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2025/01/06 09:37:37
     */
    @PostMapping("/setUpBasicSize")
    @Operation(summary = "设置基码充绒量接口")
    public RestResult<String> setUpBasicSize(@RequestBody @Valid ModelPlushBasicSizePostVo postModelPlushBasicSizeVo) {

        // 1、新增处理
        ModelPlushBasicSizeAddDto addDto = ModelPlushBasicSizeMapper.INSTANCE.postVo2Dto(postModelPlushBasicSizeVo);

        Boolean addFlg = service.setUpBasicSize(addDto);

        return addFlg ? RestResult.success("设置成功") : RestResult.fail("设置失败");
    }


    /**
     * 根据每平方厘米充绒量计算充绒量
     *
     * @param param 参数
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/calculateRibbon")
    @Operation(summary = "根据每平方厘米充绒量计算充绒量")
    public RestResult<String> calculateRibbon(@RequestBody String param) {
        Boolean addFlg = service.calculateRibbon(param);

        return addFlg ? RestResult.success("设置成功") : RestResult.fail("设置失败");
    }

}
