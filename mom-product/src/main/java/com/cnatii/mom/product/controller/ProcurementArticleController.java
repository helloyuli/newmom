package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.ProcurementArticleBiz;
import com.cnatii.mom.common.product.dto.add.ProcurementArticleAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementArticleModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementArticleQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementArticleViewDto;
import com.cnatii.mom.product.entity.ProcurementArticle;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.ProcurementArticleMapper;
import com.cnatii.mom.product.vo.input.ProcurementArticlePostVo;
import com.cnatii.mom.product.vo.input.ProcurementArticlePutVo;
import com.cnatii.mom.product.vo.output.ProcurementArticleGetVo;
import com.cnatii.mom.product.vo.query.ProcurementArticleQueryVo;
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
 * 待采购订单货号表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-05-14
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/procurementArticle")
@Tag(name = "待采购订单货号表")
public class ProcurementArticleController {

    private final ProcurementArticleBiz biz;

    @Autowired(required = false)
    public ProcurementArticleController(ProcurementArticleBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成待采购订单货号表
     *
     * @param postProcurementArticleVo 生成待采购订单货号表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增待采购订单货号表")
    public RestResult<String> add(@RequestBody @Valid ProcurementArticlePostVo postProcurementArticleVo) {

        // 1、新增处理
        ProcurementArticleAddDto addDto = ProcurementArticleMapper.INSTANCE.postVo2Dto(postProcurementArticleVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新待采购订单货号表
     *
     * @param putProcurementArticleVo 更新待采购订单货号表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新待采购订单货号表")
    public RestResult<String> update(@RequestBody @Valid ProcurementArticlePutVo putProcurementArticleVo) {

        // 1、更新处理
        ProcurementArticleModifyDto modifyDto = ProcurementArticleMapper.INSTANCE.putVo2Dto(putProcurementArticleVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除待采购订单货号表
     *
     * @param id 待采购订单货号表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除待采购订单货号表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询待采购订单货号表列表
     *
     * @param queryProcurementArticleVo 查询待采购订单货号表vo
     * @return 待采购订单货号表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询待采购订单货号表列表")
    public RestResult<List<ProcurementArticleGetVo>> queryPage(@RequestBody @Valid ProcurementArticleQueryVo queryProcurementArticleVo) {

        //1、信息转换处理
        ProcurementArticleQueryDto queryProcurementArticleDto = ProcurementArticleMapper.INSTANCE.queryVo2Dto(queryProcurementArticleVo);

        //2、查询处理
        PageInfo<ProcurementArticleViewDto> pageInfo = biz.queryProcurementArticlePage(queryProcurementArticleDto);

        List<ProcurementArticleGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ProcurementArticleMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询待采购订单货号表列表（不分页）
     *
     * @param queryProcurementArticleVo 查询待采购订单货号表vo
     * @return 待采购订单货号表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询待采购订单货号表列表")
    public RestResult<List<ProcurementArticleGetVo>> queryList(@RequestBody @Valid ProcurementArticleQueryVo queryProcurementArticleVo) {

        //1、信息转换处理
        ProcurementArticleQueryDto queryProcurementArticleDto = ProcurementArticleMapper.INSTANCE.queryVo2Dto(queryProcurementArticleVo);

        //2、查询处理
        List<ProcurementArticle> viewDtoList = biz.queryList(queryProcurementArticleDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ProcurementArticleGetVo> getVoList = ProcurementArticleMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询待采购订单货号表详情
     *
     * @param id 待采购订单货号表ID
     * @return 待采购订单货号表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据待采购订单货号表ID查询待采购订单货号表详情")
    public RestResult<ProcurementArticleGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ProcurementArticle viewProcurementArticleDto = biz.queryById(id);
        if (viewProcurementArticleDto == null) {
            return RestResult.success(null);
        }

        ProcurementArticleGetVo getProcurementArticleVo = ProcurementArticleMapper.INSTANCE.entity2Vo(viewProcurementArticleDto);
        return RestResult.success(getProcurementArticleVo);
    }

}
