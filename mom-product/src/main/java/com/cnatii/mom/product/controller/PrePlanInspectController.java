package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanInspectBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanInspectAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanInspectViewDto;
import com.cnatii.mom.product.entity.PrePlanInspect;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanInspectMapper;
import com.cnatii.mom.product.service.PrePlanInspectService;
import com.cnatii.mom.product.vo.input.PrePlanInspectPostVo;
import com.cnatii.mom.product.vo.input.PrePlanInspectPutVo;
import com.cnatii.mom.product.vo.output.PrePlanInspectGetVo;
import com.cnatii.mom.product.vo.query.PrePlanInspectQueryVo;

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
 * 封样品检 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-inspect")
@RequiredArgsConstructor
@Tag(name = "封样品检")
public class PrePlanInspectController {

    private final PrePlanInspectBiz biz;
    private final PrePlanInspectService service;


    /**
     * 生成封样品检
     *
     * @param postPrePlanInspectVo 生成封样品检vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增封样品检")
    public RestResult<String> add(@RequestBody @Valid PrePlanInspectPostVo postPrePlanInspectVo) {

        // 1、新增处理
        PrePlanInspectAddDto addDto = PrePlanInspectMapper.INSTANCE.postVo2Dto(postPrePlanInspectVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新封样品检
     *
     * @param putPrePlanInspectVo 更新封样品检vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新封样品检")
    public RestResult<String> update(@RequestBody @Valid PrePlanInspectPutVo putPrePlanInspectVo) {

        // 1、更新处理
        PrePlanInspectModifyDto modifyDto = PrePlanInspectMapper.INSTANCE.putVo2Dto(putPrePlanInspectVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 更新封样品检
     *
     * @param putPrePlanInspectVo 更新封样品检vo
     * @return 更新结果
     */
    @PutMapping("/internalOrExternalInspec")
    @Operation(summary = "内检/外检接口")
    public RestResult<String> internalOrExternalInspec(@RequestBody @Valid PrePlanInspectPutVo putPrePlanInspectVo) {

        // 1、更新处理
        PrePlanInspectModifyDto modifyDto = PrePlanInspectMapper.INSTANCE.putVo2Dto(putPrePlanInspectVo);

        Boolean updateFlg = service.internalOrExternalInspec(modifyDto);

        return updateFlg ? RestResult.success("检验成功") : RestResult.fail("检验失败");
    }



    /**
     * 删除封样品检
     *
     * @param id 封样品检Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除封样品检")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询封样品检列表
     *
     * @param queryPrePlanInspectVo 查询封样品检vo
     * @return 封样品检列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询封样品检列表")
    public RestResult<List<PrePlanInspectGetVo>> queryPage(@RequestBody @Valid PrePlanInspectQueryVo queryPrePlanInspectVo) {

        //1、信息转换处理
        PrePlanInspectQueryDto queryPrePlanInspectDto = PrePlanInspectMapper.INSTANCE.queryVo2Dto(queryPrePlanInspectVo);

        //2、查询处理
        PageInfo<PrePlanInspectViewDto> pageInfo = service.queryPrePlanInspectPage(queryPrePlanInspectDto);

        List<PrePlanInspectGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanInspectMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询封样品检列表（不分页）
     *
     * @param queryPrePlanInspectVo 查询封样品检vo
     * @return 封样品检列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询封样品检列表")
    public RestResult<List<PrePlanInspectGetVo>> queryList(@RequestBody @Valid PrePlanInspectQueryVo queryPrePlanInspectVo) {

        //1、信息转换处理
        PrePlanInspectQueryDto queryPrePlanInspectDto = PrePlanInspectMapper.INSTANCE.queryVo2Dto(queryPrePlanInspectVo);

        //2、查询处理
        List<PrePlanInspect> viewDtoList = biz.queryList(queryPrePlanInspectDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanInspectGetVo> getVoList = PrePlanInspectMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询封样品检详情
     *
     * @param id 封样品检ID
     * @return 封样品检信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据封样品检ID查询封样品检详情")
    public RestResult<PrePlanInspectGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanInspect viewPrePlanInspectDto = biz.queryById(id);
        if (viewPrePlanInspectDto == null) {
            return RestResult.success(null);
        }

        PrePlanInspectGetVo getPrePlanInspectVo = PrePlanInspectMapper.INSTANCE.entity2Vo(viewPrePlanInspectDto);
        return RestResult.success(getPrePlanInspectVo);
    }



    /**
     * 批量生成产前品检 (同安)
     *
     * @param postPrePlanInspectVo 生成产前品检 vo
     * @return 新增结果
     */
    @PostMapping("/taBatchCreate")
    @Operation(summary = "批量生成产前品检 (同安)")
    public RestResult<String> taBatchAdd(@RequestBody @Valid PrePlanInspectPostVo postPrePlanInspectVo) {
        PrePlanInspectAddDto addDto = PrePlanInspectMapper.INSTANCE.postVo2Dto(postPrePlanInspectVo);
        return service.taBatchAdd(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 分页查询产前品检列表 (同安)
     *
     * @param queryPrePlanInspectVo 查询产前品检vo
     * @return 查询产前品检列表
     */
    @PostMapping("/taPage")
    @Operation(summary = "分页查询产前品检列表 (同安)")
    public RestResult<List<PrePlanInspectGetVo>> taQueryPage(@RequestBody @Valid PrePlanInspectQueryVo queryPrePlanInspectVo) {

        //1、信息转换处理
        PrePlanInspectQueryDto queryPrePlanInspectDto = PrePlanInspectMapper.INSTANCE.queryVo2Dto(queryPrePlanInspectVo);

        //2、查询处理
        PageInfo<PrePlanInspectViewDto> pageInfo = service.taQueryPage(queryPrePlanInspectDto);

        List<PrePlanInspectGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanInspectMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 检验接口 (同安)
     *
     * @param putPrePlanInspectVo 检验接口vo
     * @return 更新结果
     */
    @PutMapping("/taInternalOrExternalInspec")
    @Operation(summary = "检验接口(同安)")
    public RestResult<String> taInternalOrExternalInspec(@RequestBody @Valid PrePlanInspectPutVo putPrePlanInspectVo) {

        // 1、更新处理
        PrePlanInspectModifyDto modifyDto = PrePlanInspectMapper.INSTANCE.putVo2Dto(putPrePlanInspectVo);

        Boolean updateFlg = service.taInternalOrExternalInspec(modifyDto);

        return updateFlg ? RestResult.success("检验成功") : RestResult.fail("检验失败");
    }

}
