package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.BrandStandardRatioBiz;
import com.cnatii.mom.common.data.dto.add.BrandStandardRatioAddDto;
import com.cnatii.mom.common.data.dto.modify.BrandStandardRatioModifyDto;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.cnatii.mom.data.entity.BrandStandardRatio;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.BrandStandardRatioMapper;
import com.cnatii.mom.data.service.BrandStandardRatioService;
import com.cnatii.mom.data.vo.input.BrandStandardRatioPostVo;
import com.cnatii.mom.data.vo.input.BrandStandardRatioPutVo;
import com.cnatii.mom.data.vo.input.TaBrandStandardRatioPostVo;
import com.cnatii.mom.data.vo.input.TaBrandStandardRatioPutVo;
import com.cnatii.mom.data.vo.output.BrandStandardRatioGetVo;
import com.cnatii.mom.data.vo.query.BrandStandardRatioQueryVo;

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
 * 品牌订单标准比例表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/brand-standard-ratio")
@RequiredArgsConstructor
@Tag(name = "品牌订单标准比例表")
public class BrandStandardRatioController {

    private final BrandStandardRatioBiz biz;
    private final BrandStandardRatioService service;


    /**
     * 生成品牌订单标准比例表
     *
     * @param postBrandStandardRatioVo 生成品牌订单标准比例表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增品牌订单标准比例表")
    public RestResult<String> add(@RequestBody @Valid BrandStandardRatioPostVo postBrandStandardRatioVo) {

        // 1、新增处理
        BrandStandardRatioAddDto addDto = BrandStandardRatioMapper.INSTANCE.postVo2Dto(postBrandStandardRatioVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 生成品牌订单标准比例表
     *
     * @param taPostVo 生成品牌订单标准比例表vo
     * @return 新增结果
     */
    @PostMapping("/taCreate")
    @Operation(summary = "同安-新增品牌订单标准比例表")
    public RestResult<String> taCreate(@RequestBody @Valid TaBrandStandardRatioPostVo  taPostVo) {
        BrandStandardRatioAddDto addDto = BrandStandardRatioMapper.INSTANCE.taPostVo2Dto(taPostVo);

        Boolean addFlg = service.taAdd(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新品牌订单标准比例表
     *
     * @param putBrandStandardRatioVo 更新品牌订单标准比例表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新品牌订单标准比例表")
    public RestResult<String> update(@RequestBody @Valid BrandStandardRatioPutVo putBrandStandardRatioVo) {

        // 1、更新处理
        BrandStandardRatioModifyDto modifyDto = BrandStandardRatioMapper.INSTANCE.putVo2Dto(putBrandStandardRatioVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 同安-更新品牌订单标准比例表
     *
     * @param taPutVo 更新品牌订单标准比例表vo
     * @return 更新结果
     */
    @PutMapping("/taUpdate")
    @Operation(summary = "同安-更新品牌订单标准比例表")
    public RestResult<String> taUpdate(@RequestBody @Valid TaBrandStandardRatioPutVo taPutVo) {
        BrandStandardRatioModifyDto modifyDto = BrandStandardRatioMapper.INSTANCE.taPutVo2Dto(taPutVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除品牌订单标准比例表
     *
     * @param id 品牌订单标准比例表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除品牌订单标准比例表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询品牌订单标准比例表列表
     *
     * @param queryVo 查询品牌订单标准比例表vo
     * @return 品牌订单标准比例表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询品牌订单标准比例表列表")
    public RestResult<List<BrandStandardRatioGetVo>> queryPage(@RequestBody @Valid BrandStandardRatioQueryVo queryVo) {
        //1、信息转换处理
        BrandStandardRatioQueryDto queryBrandStandardRatioDto = BrandStandardRatioMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        PageInfo<BrandStandardRatioViewDto> pageInfo = biz.queryBrandStandardRatioPage(queryBrandStandardRatioDto);

        List<BrandStandardRatioGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = BrandStandardRatioMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询品牌订单标准比例表列表（不分页）
     *
     * @param queryBrandStandardRatioVo 查询品牌订单标准比例表vo
     * @return 品牌订单标准比例表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询品牌订单标准比例表列表")
    public RestResult<List<BrandStandardRatioGetVo>> queryList(@RequestBody @Valid BrandStandardRatioQueryVo queryBrandStandardRatioVo) {
        //1、信息转换处理
        BrandStandardRatioQueryDto queryDto = BrandStandardRatioMapper.INSTANCE.queryVo2Dto(queryBrandStandardRatioVo);

        //2、查询处理
        List<BrandStandardRatioViewDto> viewDtoList = service.queryList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }

        return RestResult.success(BrandStandardRatioMapper.INSTANCE.viewDtoList2Vo(viewDtoList));
    }


    /**
     * 查询品牌订单标准比例表详情
     *
     * @param id 品牌订单标准比例表ID
     * @return 品牌订单标准比例表信息
     */
        @GetMapping("/queryById/{id}")
    @Operation(summary = "根据品牌订单标准比例表ID查询品牌订单标准比例表详情")
    public RestResult<BrandStandardRatioGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        BrandStandardRatioViewDto viewBrandStandardRatioDto = service.queryById(id);
        if (viewBrandStandardRatioDto == null) {
            return RestResult.success(null);
        }

        BrandStandardRatioGetVo ratioVo = BrandStandardRatioMapper.INSTANCE.viewDto2Vo(viewBrandStandardRatioDto);
        return RestResult.success(ratioVo);
    }

}
