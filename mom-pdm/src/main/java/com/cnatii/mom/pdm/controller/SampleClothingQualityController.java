package com.cnatii.mom.pdm.controller;

import cn.hutool.core.bean.BeanUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SampleClothingQualityBiz;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingQualityViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingQuality;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SampleClothingQualityMapper;
import com.cnatii.mom.pdm.service.SampleClothingQualityService;
import com.cnatii.mom.pdm.vo.input.SampleClothingQualityPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingQualityPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingQualityGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingQualityQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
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
 * 样衣品质分析 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sample-clothing-quality")
@Tag(name = "样衣品质分析")
public class SampleClothingQualityController {

    private final SampleClothingQualityBiz biz;
    private final SampleClothingQualityService service;

    @Autowired(required = false)
    public SampleClothingQualityController(SampleClothingQualityBiz biz, SampleClothingQualityService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成样衣品质分析
     *
     * @param postSampleClothingQualityVo 生成样衣品质分析vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增样衣品质分析")
    public RestResult<String> add(@RequestBody @Valid SampleClothingQualityPostVo postSampleClothingQualityVo) {

        // 1、新增处理
        SampleClothingQualityAddDto addDto = SampleClothingQualityMapper.INSTANCE.postVo2Dto(postSampleClothingQualityVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新样衣品质分析
     *
     * @param putSampleClothingQualityVo 更新样衣品质分析vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新样衣品质分析")
    public RestResult<String> update(@RequestBody @Valid SampleClothingQualityPutVo putSampleClothingQualityVo) {

        // 1、更新处理
        SampleClothingQualityModifyDto modifyDto = SampleClothingQualityMapper.INSTANCE.putVo2Dto(putSampleClothingQualityVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除样衣品质分析
     *
     * @param id 样衣品质分析Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除样衣品质分析")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询样衣品质分析列表
     *
     * @param querySampleClothingQualityVo 查询样衣品质分析vo
     * @return 样衣品质分析列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询样衣品质分析列表")
    public RestResult<List<SampleClothingQualityGetVo>> queryPage(@RequestBody @Valid SampleClothingQualityQueryVo querySampleClothingQualityVo) {

        //1、信息转换处理
        SampleClothingQualityQueryDto querySampleClothingQualityDto = SampleClothingQualityMapper.INSTANCE.queryVo2Dto(querySampleClothingQualityVo);

        //2、查询处理
        PageInfo<SampleClothingQualityViewDto> pageInfo = biz.querySampleClothingQualityPage(querySampleClothingQualityDto);

        List<SampleClothingQualityGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SampleClothingQualityMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach(f -> f.setModelModelViewDtoList(Collections.singletonList(BeanUtil.copyProperties(f, SampleClothingQualityGetVo.class))));
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询样衣品质分析详情
     *
     * @param id 样衣品质分析ID
     * @return 样衣品质分析信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据样衣品质分析ID查询样衣品质分析详情")
    public RestResult<SampleClothingQualityGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SampleClothingQuality viewSampleClothingQualityDto = biz.queryById(id);
        if (viewSampleClothingQualityDto == null) {
            return RestResult.success(null);
        }

        SampleClothingQualityGetVo getSampleClothingQualityVo = SampleClothingQualityMapper.INSTANCE.entity2Vo(viewSampleClothingQualityDto);
        return RestResult.success(getSampleClothingQualityVo);
    }

}
