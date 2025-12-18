package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanConfBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanConfAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.cnatii.mom.product.entity.PrePlanConf;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanConfMapper;
import com.cnatii.mom.product.service.PrePlanConfService;
import com.cnatii.mom.product.service.PrePlanService;
import com.cnatii.mom.product.vo.input.PrePlanConfPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfQueryVo;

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
 * 产前计划-计划配置 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-conf")
@RequiredArgsConstructor
@Tag(name = "产前计划-计划配置")
public class PrePlanConfController {

    private final PrePlanConfBiz biz;
    private final PrePlanConfService service;
    private final PrePlanService prePlanService;


    /**
     * 生成产前计划-计划配置
     *
     * @param postPrePlanConfVo 生成产前计划-计划配置vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划-计划配置")
    public RestResult<String> add(@RequestBody @Valid PrePlanConfPostVo postPrePlanConfVo) {

        // 1、新增处理
        PrePlanConfAddDto addDto = PrePlanConfMapper.INSTANCE.postVo2Dto(postPrePlanConfVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前计划-计划配置
     *
     * @param putPrePlanConfVo 更新产前计划-计划配置vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前计划-计划配置")
    public RestResult<String> update(@RequestBody @Valid PrePlanConfPutVo putPrePlanConfVo) {

        // 1、更新处理
        PrePlanConfModifyDto modifyDto = PrePlanConfMapper.INSTANCE.putVo2Dto(putPrePlanConfVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 删除产前计划-计划配置
     *
     * @param id 产前计划-计划配置Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前计划-计划配置")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前计划-计划配置列表
     *
     * @param queryPrePlanConfVo 查询产前计划-计划配置vo
     * @return 产前计划-计划配置列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划-计划配置列表")
    public RestResult<List<PrePlanConfGetVo>> queryPage(@RequestBody @Valid PrePlanConfQueryVo queryPrePlanConfVo) {

        //1、信息转换处理
        PrePlanConfQueryDto queryPrePlanConfDto = PrePlanConfMapper.INSTANCE.queryVo2Dto(queryPrePlanConfVo);

        //2、查询处理
        PageInfo<PrePlanConfViewDto> pageInfo = biz.queryPrePlanConfPage(queryPrePlanConfDto);

        List<PrePlanConfGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanConfMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前计划-计划配置列表（不分页）
     *
     * @param queryPrePlanConfVo 查询产前计划-计划配置vo
     * @return 产前计划-计划配置列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前计划-计划配置列表")
    public RestResult<List<PrePlanConfGetVo>> queryList(@RequestBody @Valid PrePlanConfQueryVo queryPrePlanConfVo) {

        //1、信息转换处理
        PrePlanConfQueryDto queryPrePlanConfDto = PrePlanConfMapper.INSTANCE.queryVo2Dto(queryPrePlanConfVo);

        //2、查询处理
        List<PrePlanConfViewDto> viewDtoList = service.queryList(queryPrePlanConfDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanConfGetVo> getVoList = PrePlanConfMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前计划-计划配置详情
     *
     * @param id 产前计划-计划配置ID
     * @return 产前计划-计划配置信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划-计划配置ID查询产前计划-计划配置详情")
    public RestResult<PrePlanConfGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanConf viewPrePlanConfDto = biz.queryById(id);
        if (viewPrePlanConfDto == null) {
            return RestResult.success(null);
        }

        PrePlanConfGetVo getPrePlanConfVo = PrePlanConfMapper.INSTANCE.entity2Vo(viewPrePlanConfDto);
        return RestResult.success(getPrePlanConfVo);
    }
}
