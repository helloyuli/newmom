package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.SchedulingProductionBiz;
import com.cnatii.mom.common.product.dto.add.SchedulingProductionAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingProductionModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingProductionQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingProductionViewDto;
import com.cnatii.mom.product.entity.SchedulingProduction;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.SchedulingProductionMapper;
import com.cnatii.mom.product.service.SchedulingProductionService;
import com.cnatii.mom.product.vo.input.SchedulingProductionPostVo;
import com.cnatii.mom.product.vo.input.SchedulingProductionPutVo;
import com.cnatii.mom.product.vo.output.SchedulingProductionGetVo;
import com.cnatii.mom.product.vo.query.SchedulingProductionQueryVo;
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
 * 预排产数量 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/scheduling-production")
@Tag(name = "预排产数量")
public class SchedulingProductionController {

    private final SchedulingProductionBiz biz;

    private final SchedulingProductionService service;

    @Autowired(required = false)
    public SchedulingProductionController(SchedulingProductionBiz biz, SchedulingProductionService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成预排产数量
     *
     * @param postSchedulingProductionVo 生成预排产数量vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增预排产数量")
    public RestResult<String> add(@RequestBody @Valid SchedulingProductionPostVo postSchedulingProductionVo) {

        // 1、新增处理
        SchedulingProductionAddDto addDto = SchedulingProductionMapper.INSTANCE.postVo2Dto(postSchedulingProductionVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 批量更新预排产数量
     *
     * @param putSchedulingProductionVos 更新预排产数量vo
     * @return 更新结果
     */
    @PutMapping("/batchUpdate")
    @Operation(summary = "批量更新预排产数量")
    public RestResult<String> update(@RequestBody @Valid List<SchedulingProductionPutVo> putSchedulingProductionVos) {

        // 1、更新处理
        List<SchedulingProductionModifyDto> modifyDtos = SchedulingProductionMapper.INSTANCE.putListVo2DtoList(putSchedulingProductionVos);

        Boolean updateFlg = service.batchUpdate(modifyDtos);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除预排产数量
     *
     * @param id 预排产数量Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除预排产数量")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询预排产数量列表
     *
     * @param querySchedulingProductionVo 查询预排产数量vo
     * @return 预排产数量列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询预排产数量列表")
    public RestResult<List<SchedulingProductionGetVo>> queryPage(@RequestBody @Valid SchedulingProductionQueryVo querySchedulingProductionVo) {

        //1、信息转换处理
        SchedulingProductionQueryDto querySchedulingProductionDto = SchedulingProductionMapper.INSTANCE.queryVo2Dto(querySchedulingProductionVo);

        //2、查询处理
        PageInfo<SchedulingProductionViewDto> pageInfo = biz.querySchedulingProductionPage(querySchedulingProductionDto);

        List<SchedulingProductionGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = SchedulingProductionMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询预排产数量列表（不分页）
     *
     * @param querySchedulingProductionVo 查询预排产数量vo
     * @return 预排产数量列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询预排产数量列表")
    public RestResult<List<SchedulingProductionGetVo>> queryList(@RequestBody @Valid SchedulingProductionQueryVo querySchedulingProductionVo) {

        //1、信息转换处理
        SchedulingProductionQueryDto querySchedulingProductionDto = SchedulingProductionMapper.INSTANCE.queryVo2Dto(querySchedulingProductionVo);

        //2、查询处理
        List<SchedulingProductionViewDto> viewDtoList = service.queryList(querySchedulingProductionDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<SchedulingProductionGetVo> getVoList = SchedulingProductionMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询预排产数量详情
     *
     * @param id 预排产数量ID
     * @return 预排产数量信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据预排产数量ID查询预排产数量详情")
    public RestResult<SchedulingProductionGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        SchedulingProduction viewSchedulingProductionDto = biz.queryById(id);
        if (viewSchedulingProductionDto == null) {
            return RestResult.success(null);
        }

        SchedulingProductionGetVo getSchedulingProductionVo = SchedulingProductionMapper.INSTANCE.entity2Vo(viewSchedulingProductionDto);
        return RestResult.success(getSchedulingProductionVo);
    }

}
