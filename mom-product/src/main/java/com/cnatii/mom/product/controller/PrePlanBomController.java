package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PrePlanBomBiz;
import com.cnatii.mom.common.product.dto.add.PrePlanBomAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanBomModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanBomQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanBomViewDto;
import com.cnatii.mom.product.entity.PrePlanBom;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PrePlanBomMapper;
import com.cnatii.mom.product.vo.input.PrePlanBomPostVo;
import com.cnatii.mom.product.vo.input.PrePlanBomPutVo;
import com.cnatii.mom.product.vo.output.PrePlanBomGetVo;
import com.cnatii.mom.product.vo.query.PrePlanBomQueryVo;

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
 * 产前计划-bom 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pre-plan-bom")
@Tag(name = "产前计划-bom")
public class PrePlanBomController {

    private final PrePlanBomBiz biz;

    @Autowired(required = false)
    public PrePlanBomController(PrePlanBomBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成产前计划-bom
     *
     * @param postPrePlanBomVo 生成产前计划-bomvo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增产前计划-bom")
    public RestResult<String> add(@RequestBody @Valid PrePlanBomPostVo postPrePlanBomVo) {

        // 1、新增处理
        PrePlanBomAddDto addDto = PrePlanBomMapper.INSTANCE.postVo2Dto(postPrePlanBomVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新产前计划-bom
     *
     * @param putPrePlanBomVo 更新产前计划-bomvo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新产前计划-bom")
    public RestResult<String> update(@RequestBody @Valid PrePlanBomPutVo putPrePlanBomVo) {

        // 1、更新处理
        PrePlanBomModifyDto modifyDto = PrePlanBomMapper.INSTANCE.putVo2Dto(putPrePlanBomVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除产前计划-bom
     *
     * @param id 产前计划-bomId
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除产前计划-bom")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询产前计划-bom列表
     *
     * @param queryPrePlanBomVo 查询产前计划-bomvo
     * @return 产前计划-bom列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产前计划-bom列表")
    public RestResult<List<PrePlanBomGetVo>> queryPage(@RequestBody @Valid PrePlanBomQueryVo queryPrePlanBomVo) {

        //1、信息转换处理
        PrePlanBomQueryDto queryPrePlanBomDto = PrePlanBomMapper.INSTANCE.queryVo2Dto(queryPrePlanBomVo);

        //2、查询处理
        PageInfo<PrePlanBomViewDto> pageInfo = biz.queryPrePlanBomPage(queryPrePlanBomDto);

        List<PrePlanBomGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PrePlanBomMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询产前计划-bom列表（不分页）
     *
     * @param queryPrePlanBomVo 查询产前计划-bomvo
     * @return 产前计划-bom列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询产前计划-bom列表")
    public RestResult<List<PrePlanBomGetVo>> queryList(@RequestBody @Valid PrePlanBomQueryVo queryPrePlanBomVo) {

        //1、信息转换处理
        PrePlanBomQueryDto queryPrePlanBomDto = PrePlanBomMapper.INSTANCE.queryVo2Dto(queryPrePlanBomVo);

        //2、查询处理
        List<PrePlanBom> viewDtoList = biz.queryList(queryPrePlanBomDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PrePlanBomGetVo> getVoList = PrePlanBomMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询产前计划-bom详情
     *
     * @param id 产前计划-bomID
     * @return 产前计划-bom信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产前计划-bomID查询产前计划-bom详情")
    public RestResult<PrePlanBomGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PrePlanBom viewPrePlanBomDto = biz.queryById(id);
        if (viewPrePlanBomDto == null) {
            return RestResult.success(null);
        }

        PrePlanBomGetVo getPrePlanBomVo = PrePlanBomMapper.INSTANCE.entity2Vo(viewPrePlanBomDto);
        return RestResult.success(getPrePlanBomVo);
    }

}
