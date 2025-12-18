package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanSizeBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanSizeMapper;
import com.cnatii.mom.product.service.PrePlanSizeService;
import com.cnatii.mom.product.vo.input.PrePlanSizePostVo;
import com.cnatii.mom.product.vo.input.PrePlanSizePutVo;
import com.cnatii.mom.product.vo.output.PrePlanSizeGetVo;
import com.cnatii.mom.product.vo.query.PrePlanSizeQueryVo;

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
 * 产前计划-尺码 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-size")
@RequiredArgsConstructor
@Tag(name = "产前计划-尺码")
public class PrePlanSizeController {

    private final PrePlanSizeBiz biz;
    private final PrePlanSizeService service;


    /**
     * 生成产前计划-尺码
     *
     * @param postPrePlanSizeVo 生成产前计划-尺码vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划-尺码")
    public RestResult<String> add(@RequestBody @Valid PrePlanSizePostVo postPrePlanSizeVo) {

        // 1、新增处理
        PrePlanSizeAddDto addDto = PrePlanSizeMapper.INSTANCE.postVo2Dto(postPrePlanSizeVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前计划-尺码
     *
     * @param putPrePlanSizeVo 更新产前计划-尺码vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前计划-尺码")
    public RestResult<String> update(@RequestBody @Valid PrePlanSizePutVo putPrePlanSizeVo) {

        // 1、更新处理
        PrePlanSizeModifyDto modifyDto = PrePlanSizeMapper.INSTANCE.putVo2Dto(putPrePlanSizeVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前计划-尺码
     *
     * @param id 产前计划-尺码Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前计划-尺码")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前计划-尺码列表
     *
     * @param queryPrePlanSizeVo 查询产前计划-尺码vo
     * @return 产前计划-尺码列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划-尺码列表")
    public RestResult<List<PrePlanSizeGetVo>> queryPage(@RequestBody @Valid PrePlanSizeQueryVo queryPrePlanSizeVo) {

        //1、信息转换处理
        PrePlanSizeQueryDto queryPrePlanSizeDto = PrePlanSizeMapper.INSTANCE.queryVo2Dto(queryPrePlanSizeVo);

        //2、查询处理
        PageInfo<PrePlanSizeViewDto> pageInfo = service.queryPrePlanSizePage(queryPrePlanSizeDto);

        List<PrePlanSizeGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanSizeMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前计划-尺码列表（不分页）
     *
     * @param queryPrePlanSizeVo 查询产前计划-尺码vo
     * @return 产前计划-尺码列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前计划-尺码列表")
    public RestResult<List<PrePlanSizeGetVo>> queryList(@RequestBody @Valid PrePlanSizeQueryVo queryPrePlanSizeVo) {

        //1、信息转换处理
        PrePlanSizeQueryDto queryPrePlanSizeDto = PrePlanSizeMapper.INSTANCE.queryVo2Dto(queryPrePlanSizeVo);

        //2、查询处理
        List<PrePlanSize> viewDtoList = service.queryList(queryPrePlanSizeDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanSizeGetVo> getVoList = PrePlanSizeMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前计划-尺码详情
     *
     * @param id 产前计划-尺码ID
     * @return 产前计划-尺码信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划-尺码ID查询产前计划-尺码详情")
    public RestResult<PrePlanSizeGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanSize viewPrePlanSizeDto = biz.queryById(id);
        if (viewPrePlanSizeDto == null) {
            return RestResult.success(null);
        }

        PrePlanSizeGetVo getPrePlanSizeVo = PrePlanSizeMapper.INSTANCE.entity2Vo(viewPrePlanSizeDto);
        return RestResult.success(getPrePlanSizeVo);
    }

}
