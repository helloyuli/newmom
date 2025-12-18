package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.SchedulingPlanItemBiz;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanItemViewDto;
import com.cnatii.mom.pdm.entity.SchedulingPlanItem;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SchedulingPlanItemMapper;
import com.cnatii.mom.pdm.service.SchedulingPlanItemService;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanItemPostVo;
import com.cnatii.mom.pdm.vo.input.SchedulingPlanItemPutVo;
import com.cnatii.mom.pdm.vo.output.SchedulingPlanItemGetVo;
import com.cnatii.mom.pdm.vo.query.SchedulingPlanItemQueryVo;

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

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 排产计划明细表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/scheduling-plan-item")
@Tag(name = "排产计划明细表")
public class SchedulingPlanItemController {

    private final SchedulingPlanItemBiz biz;

    @Autowired(required = false)
    public SchedulingPlanItemController(SchedulingPlanItemBiz biz) {
        this.biz = biz;
    }

    @Resource
    private SchedulingPlanItemService service;


    /**
     * 生成排产计划明细表
     *
     * @param postSchedulingPlanItemVo 生成排产计划明细表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增排产计划明细表")
    public RestResult<String> add(@RequestBody @Valid SchedulingPlanItemPostVo postSchedulingPlanItemVo) {

        // 1、新增处理
        SchedulingPlanItemAddDto addDto = SchedulingPlanItemMapper.INSTANCE.postVo2Dto(postSchedulingPlanItemVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新排产计划明细表
     *
     * @param putSchedulingPlanItemVo 更新排产计划明细表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新排产计划明细表")
    public RestResult<String> update(@RequestBody @Valid SchedulingPlanItemPutVo putSchedulingPlanItemVo) {

        // 1、更新处理
        SchedulingPlanItemModifyDto modifyDto = SchedulingPlanItemMapper.INSTANCE.putVo2Dto(putSchedulingPlanItemVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除排产计划明细表
     *
     * @param id 排产计划明细表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除排产计划明细表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询排产计划明细表列表
     *
     * @param querySchedulingPlanItemVo 查询排产计划明细表vo
     * @return 排产计划明细表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询排产计划明细表列表")
    public RestResult<List<SchedulingPlanItemGetVo>> queryPage(@RequestBody @Valid SchedulingPlanItemQueryVo querySchedulingPlanItemVo) {

        //1、信息转换处理
        SchedulingPlanItemQueryDto querySchedulingPlanItemDto = SchedulingPlanItemMapper.INSTANCE.queryVo2Dto(querySchedulingPlanItemVo);

        //2、查询处理
        PageInfo<SchedulingPlanItemViewDto> pageInfo = biz.querySchedulingPlanItemPage(querySchedulingPlanItemDto);

        List<SchedulingPlanItemGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SchedulingPlanItemMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询排产计划明细表列表（不分页）
     *
     * @param querySchedulingPlanItemVo 查询排产计划明细表vo
     * @return 排产计划明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询排产计划明细表列表")
    public RestResult<List<SchedulingPlanItemGetVo>> queryList(@RequestBody @Valid SchedulingPlanItemQueryVo querySchedulingPlanItemVo) {

        //1、信息转换处理
        SchedulingPlanItemQueryDto querySchedulingPlanItemDto = SchedulingPlanItemMapper.INSTANCE.queryVo2Dto(querySchedulingPlanItemVo);

        //2、查询处理
        List<SchedulingPlanItem> viewDtoList = biz.queryList(querySchedulingPlanItemDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SchedulingPlanItemGetVo> getVoList = SchedulingPlanItemMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询排产计划明细表详情
     *
     * @param id 排产计划明细表ID
     * @return 排产计划明细表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据排产计划明细表ID查询排产计划明细表详情")
    public RestResult<SchedulingPlanItemGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SchedulingPlanItem viewSchedulingPlanItemDto = biz.queryById(id);
        if (viewSchedulingPlanItemDto == null) {
            return RestResult.success(null);
        }

        SchedulingPlanItemGetVo getSchedulingPlanItemVo = SchedulingPlanItemMapper.INSTANCE.entity2Vo(viewSchedulingPlanItemDto);
        return RestResult.success(getSchedulingPlanItemVo);
    }

}
