package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PreProductionSampleBiz;
import com.cnatii.mom.common.product.dto.add.PreProductionSampleAddDto;
import com.cnatii.mom.common.product.dto.modify.PreProductionSampleModifyDto;
import com.cnatii.mom.common.product.dto.query.PreProductionSampleQueryDto;
import com.cnatii.mom.common.product.dto.view.PreProductionSampleViewDto;
import com.cnatii.mom.product.entity.PreProductionSample;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PreProductionSampleMapper;
import com.cnatii.mom.product.service.PreProductionSampleService;
import com.cnatii.mom.product.vo.input.PreProductionSamplePostVo;
import com.cnatii.mom.product.vo.input.PreProductionSamplePutVo;
import com.cnatii.mom.product.vo.output.PreProductionSampleGetVo;
import com.cnatii.mom.product.vo.query.PreProductionSampleQueryVo;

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
 * 产前样技术 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-production-sample")
@Tag(name = "产前样技术")
public class PreProductionSampleController {

    private final PreProductionSampleBiz biz;
    private final PreProductionSampleService service;

    @Autowired(required = false)
    public PreProductionSampleController(PreProductionSampleBiz biz, PreProductionSampleService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成产前样技术
     *
     * @param postPreProductionSampleVo 生成产前样技术vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前样技术")
    public RestResult<String> add(@RequestBody @Valid PreProductionSamplePostVo postPreProductionSampleVo) {

        // 1、新增处理
        PreProductionSampleAddDto addDto = PreProductionSampleMapper.INSTANCE.postVo2Dto(postPreProductionSampleVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前样技术
     *
     * @param putPreProductionSampleVo 更新产前样技术vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前样技术")
    public RestResult<String> update(@RequestBody @Valid PreProductionSamplePutVo putPreProductionSampleVo) {

        // 1、更新处理
        PreProductionSampleModifyDto modifyDto = PreProductionSampleMapper.INSTANCE.putVo2Dto(putPreProductionSampleVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前样技术
     *
     * @param id 产前样技术Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前样技术")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前样技术列表
     *
     * @param queryPreProductionSampleVo 查询产前样技术vo
     * @return 产前样技术列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前样技术列表")
    public RestResult<List<PreProductionSampleGetVo>> queryPage(@RequestBody @Valid PreProductionSampleQueryVo queryPreProductionSampleVo) {

        //1、信息转换处理
        PreProductionSampleQueryDto queryPreProductionSampleDto = PreProductionSampleMapper.INSTANCE.queryVo2Dto(queryPreProductionSampleVo);

        //2、查询处理
        PageInfo<PreProductionSampleViewDto> pageInfo = service.queryPreProductionSamplePage(queryPreProductionSampleDto);

        List<PreProductionSampleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PreProductionSampleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前样技术列表（不分页）
     *
     * @param queryPreProductionSampleVo 查询产前样技术vo
     * @return 产前样技术列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前样技术列表")
    public RestResult<List<PreProductionSampleGetVo>> queryList(@RequestBody @Valid PreProductionSampleQueryVo queryPreProductionSampleVo) {

        //1、信息转换处理
        PreProductionSampleQueryDto queryPreProductionSampleDto = PreProductionSampleMapper.INSTANCE.queryVo2Dto(queryPreProductionSampleVo);

        //2、查询处理
        List<PreProductionSample> viewDtoList = biz.queryList(queryPreProductionSampleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PreProductionSampleGetVo> getVoList = PreProductionSampleMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前样技术详情
     *
     * @param id 产前样技术ID
     * @return 产前样技术信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前样技术ID查询产前样技术详情")
    public RestResult<PreProductionSampleGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PreProductionSample viewPreProductionSampleDto = biz.queryById(id);
        if (viewPreProductionSampleDto == null) {
            return RestResult.success(null);
        }

        PreProductionSampleGetVo getPreProductionSampleVo = PreProductionSampleMapper.INSTANCE.entity2Vo(viewPreProductionSampleDto);
        return RestResult.success(getPreProductionSampleVo);
    }


    /**
     * 批量分配
     *
     * @param putPreProductionSampleVo 批量分配 vo
     * @return 分配结果
     */
    @PostMapping("/batchAllocation")
    @Operation(summary = "批量分配")
    public RestResult<String> batchAllocation(@RequestBody @Valid PreProductionSamplePutVo putPreProductionSampleVo) {
        return service.batchAllocation(PreProductionSampleMapper.INSTANCE.putVo2Dto(putPreProductionSampleVo)) ?
                RestResult.success("分配成功") : RestResult.fail("分配失败");
    }

    /**
     * 批量完成
     *
     * @param putPreProductionSampleVo 批量完成 vo
     * @return 完成结果
     */
    @PostMapping("/batchCompletion")
    @Operation(summary = "批量完成")
    public RestResult<String> batchCompletion(@RequestBody @Valid PreProductionSamplePutVo putPreProductionSampleVo) {
        return service.batchCompletion(PreProductionSampleMapper.INSTANCE.putVo2Dto(putPreProductionSampleVo)) ?
                RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


}
