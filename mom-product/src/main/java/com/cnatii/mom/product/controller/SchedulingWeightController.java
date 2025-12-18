package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.SchedulingWeightBiz;
import com.cnatii.mom.common.product.dto.add.SchedulingWeightAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingWeightModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingWeightQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingWeightViewDto;
import com.cnatii.mom.product.entity.SchedulingWeight;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.SchedulingWeightMapper;
import com.cnatii.mom.product.service.SchedulingWeightService;
import com.cnatii.mom.product.vo.input.SchedulingWeightPostVo;
import com.cnatii.mom.product.vo.input.SchedulingWeightPutVo;
import com.cnatii.mom.product.vo.output.SchedulingWeightGetVo;
import com.cnatii.mom.product.vo.query.SchedulingWeightQueryVo;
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
 * 预排产权重 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/scheduling-weight")
@Tag(name = "预排产权重")
public class SchedulingWeightController {

    private final SchedulingWeightBiz biz;

    private final SchedulingWeightService service;

    @Autowired(required = false)
    public SchedulingWeightController(SchedulingWeightBiz biz, SchedulingWeightService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成预排产权重
     *
     * @param postSchedulingWeightVo 生成预排产权重vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增预排产权重")
    public RestResult<String> add(@RequestBody @Valid SchedulingWeightPostVo postSchedulingWeightVo) {

        // 1、新增处理
        SchedulingWeightAddDto addDto = SchedulingWeightMapper.INSTANCE.postVo2Dto(postSchedulingWeightVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 批量更新预排产权重
     *
     * @param putSchedulingWeightVos 更新预排产权重vo
     * @return 更新结果
     */
    @PutMapping("/batchUpdate")
    @Operation(summary = "批量更新预排产权重")
    public RestResult<String> update(@RequestBody @Valid List<SchedulingWeightPutVo> putSchedulingWeightVos) {

        // 1、更新处理
        List<SchedulingWeightModifyDto> modifyDtos = SchedulingWeightMapper.INSTANCE.putVoList2DtoList(putSchedulingWeightVos);

        Boolean updateFlg = service.batchUpdate(modifyDtos);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除预排产权重
     *
     * @param id 预排产权重Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除预排产权重")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询预排产权重列表
     *
     * @param querySchedulingWeightVo 查询预排产权重vo
     * @return 预排产权重列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询预排产权重列表")
    public RestResult<List<SchedulingWeightGetVo>> queryPage(@RequestBody @Valid SchedulingWeightQueryVo querySchedulingWeightVo) {

        //1、信息转换处理
        SchedulingWeightQueryDto querySchedulingWeightDto = SchedulingWeightMapper.INSTANCE.queryVo2Dto(querySchedulingWeightVo);

        //2、查询处理
        PageInfo<SchedulingWeightViewDto> pageInfo = biz.querySchedulingWeightPage(querySchedulingWeightDto);

        List<SchedulingWeightGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SchedulingWeightMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询预排产权重列表（不分页）
     *
     * @param querySchedulingWeightVo 查询预排产权重vo
     * @return 预排产权重列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询预排产权重列表")
    public RestResult<List<SchedulingWeightGetVo>> queryList(@RequestBody @Valid SchedulingWeightQueryVo querySchedulingWeightVo) {

        //1、信息转换处理
        SchedulingWeightQueryDto querySchedulingWeightDto = SchedulingWeightMapper.INSTANCE.queryVo2Dto(querySchedulingWeightVo);

        //2、查询处理
        List<SchedulingWeight> viewDtoList = service.queryList(querySchedulingWeightDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SchedulingWeightGetVo> getVoList = SchedulingWeightMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询预排产权重详情
     *
     * @param id 预排产权重ID
     * @return 预排产权重信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据预排产权重ID查询预排产权重详情")
    public RestResult<SchedulingWeightGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SchedulingWeight viewSchedulingWeightDto = biz.queryById(id);
        if (viewSchedulingWeightDto == null) {
            return RestResult.success(null);
        }

        SchedulingWeightGetVo getSchedulingWeightVo = SchedulingWeightMapper.INSTANCE.entity2Vo(viewSchedulingWeightDto);
        return RestResult.success(getSchedulingWeightVo);
    }


    @PostMapping("/getPriorityRule")
    @Operation(summary = "预排权重优先规则")
    public RestResult<Object> getPriorityRule() {
        return RestResult.success(service.getPriorityRule());
    }

}
