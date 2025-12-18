package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.InspectionBiz;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionViewDto;
import com.cnatii.mom.product.entity.Inspection;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.InspectionMapper;
import com.cnatii.mom.product.service.InspectionService;
import com.cnatii.mom.product.vo.input.InspectionPostVo;
import com.cnatii.mom.product.vo.input.InspectionPutVo;
import com.cnatii.mom.product.vo.output.InspectionGetVo;
import com.cnatii.mom.product.vo.query.InspectionQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 巡检管理主表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/inspection")
@Tag(name = "巡检管理主表")
@RequiredArgsConstructor
public class InspectionController {

    private final InspectionBiz biz;
    private final InspectionService service;


    /**
     * 生成巡检管理主表
     *
     * @param postInspectionVo 生成巡检管理主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增巡检管理主表")
    public RestResult<String> add(@RequestBody @Valid InspectionPostVo postInspectionVo) {
        return service.add(InspectionMapper.INSTANCE.postVo2Dto(postInspectionVo)) ?
                RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新巡检管理主表
     *
     * @param putInspectionVo 更新巡检管理主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新巡检管理主表")
    public RestResult<String> update(@RequestBody @Valid InspectionPutVo putInspectionVo) {
        Boolean updateFlg = service.update(InspectionMapper.INSTANCE.putVo2Dto(putInspectionVo));
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除巡检管理主表
     *
     * @param id 巡检管理主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除巡检管理主表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询巡检管理主表列表
     *
     * @param queryInspectionVo 查询巡检管理主表vo
     * @return 巡检管理主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询巡检管理主表列表")
    public RestResult<List<InspectionGetVo>> queryPage(@RequestBody @Valid InspectionQueryVo queryInspectionVo) {

        //1、信息转换处理
        InspectionQueryDto queryInspectionDto = InspectionMapper.INSTANCE.queryVo2Dto(queryInspectionVo);

        //2、查询处理
        PageInfo<InspectionViewDto> pageInfo = service.queryInspectionPage(queryInspectionDto);

        List<InspectionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InspectionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询巡检管理主表列表（不分页）
     *
     * @param queryInspectionVo 查询巡检管理主表vo
     * @return 巡检管理主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询巡检管理主表列表")
    public RestResult<List<InspectionGetVo>> queryList(@RequestBody @Valid InspectionQueryVo queryInspectionVo) {

        //1、信息转换处理
        InspectionQueryDto queryInspectionDto = InspectionMapper.INSTANCE.queryVo2Dto(queryInspectionVo);

        //2、查询处理
        List<Inspection> viewDtoList = biz.queryList(queryInspectionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InspectionGetVo> getVoList = InspectionMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询巡检管理主表详情
     *
     * @param id 巡检管理主表ID
     * @return 巡检管理主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据巡检管理主表ID查询巡检管理主表详情")
    public RestResult<InspectionGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Inspection viewInspectionDto = biz.queryById(id);
        if (viewInspectionDto == null) {
            return RestResult.success(null);
        }

        InspectionGetVo getInspectionVo = InspectionMapper.INSTANCE.entity2Vo(viewInspectionDto);
        return RestResult.success(getInspectionVo);
    }

}
