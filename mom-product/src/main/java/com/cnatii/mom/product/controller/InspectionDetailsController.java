package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.InspectionDetailsBiz;
import com.cnatii.mom.common.product.dto.add.InspectionDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionDetailsViewDto;
import com.cnatii.mom.product.entity.InspectionDetails;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.InspectionDetailsMapper;
import com.cnatii.mom.product.service.InspectionDetailsService;
import com.cnatii.mom.product.vo.input.InspectionDetailsPostVo;
import com.cnatii.mom.product.vo.input.InspectionDetailsPutVo;
import com.cnatii.mom.product.vo.output.InspectionDetailsGetVo;
import com.cnatii.mom.product.vo.query.InspectionDetailsQueryVo;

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
 * 巡检管理明细表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/inspection-details")
@Tag(name = "巡检管理明细表")
@RequiredArgsConstructor
public class InspectionDetailsController {

    private final InspectionDetailsBiz biz;
    private final InspectionDetailsService service;


    /**
     * 生成巡检管理明细表
     *
     * @param postInspectionDetailsVo 生成巡检管理明细表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增巡检管理明细表")
    public RestResult<String> add(@RequestBody @Valid InspectionDetailsPostVo postInspectionDetailsVo) {

        // 1、新增处理
        InspectionDetailsAddDto addDto = InspectionDetailsMapper.INSTANCE.postVo2Dto(postInspectionDetailsVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新巡检管理明细表
     *
     * @param putInspectionDetailsVo 更新巡检管理明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新巡检管理明细表")
    public RestResult<String> update(@RequestBody @Valid InspectionDetailsPutVo putInspectionDetailsVo) {

        // 1、更新处理
        InspectionDetailsModifyDto modifyDto = InspectionDetailsMapper.INSTANCE.putVo2Dto(putInspectionDetailsVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除巡检管理明细表
     *
     * @param id 巡检管理明细表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除巡检管理明细表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询巡检管理明细表列表
     *
     * @param queryInspectionDetailsVo 查询巡检管理明细表vo
     * @return 巡检管理明细表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询巡检管理明细表列表")
    public RestResult<List<InspectionDetailsGetVo>> queryPage(@RequestBody @Valid InspectionDetailsQueryVo queryInspectionDetailsVo) {

        //1、信息转换处理
        InspectionDetailsQueryDto queryInspectionDetailsDto = InspectionDetailsMapper.INSTANCE.queryVo2Dto(queryInspectionDetailsVo);

        //2、查询处理
        PageInfo<InspectionDetailsViewDto> pageInfo = biz.queryInspectionDetailsPage(queryInspectionDetailsDto);

        List<InspectionDetailsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InspectionDetailsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询巡检管理明细表列表（不分页）
     *
     * @param queryInspectionDetailsVo 查询巡检管理明细表vo
     * @return 巡检管理明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询巡检管理明细表列表")
    public RestResult<List<InspectionDetailsGetVo>> queryList(@RequestBody @Valid InspectionDetailsQueryVo queryInspectionDetailsVo) {

        //1、信息转换处理
        InspectionDetailsQueryDto queryInspectionDetailsDto = InspectionDetailsMapper.INSTANCE.queryVo2Dto(queryInspectionDetailsVo);

        //2、查询处理
        List<InspectionDetails> viewDtoList = service.queryList(queryInspectionDetailsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InspectionDetailsGetVo> getVoList = InspectionDetailsMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询巡检管理明细表详情
     *
     * @param id 巡检管理明细表ID
     * @return 巡检管理明细表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据巡检管理明细表ID查询巡检管理明细表详情")
    public RestResult<InspectionDetailsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InspectionDetails viewInspectionDetailsDto = biz.queryById(id);
        if (viewInspectionDetailsDto == null) {
            return RestResult.success(null);
        }

        InspectionDetailsGetVo getInspectionDetailsVo = InspectionDetailsMapper.INSTANCE.entity2Vo(viewInspectionDetailsDto);
        return RestResult.success(getInspectionDetailsVo);
    }

}
