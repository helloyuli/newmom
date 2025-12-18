package com.cnatii.mom.data.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.PurchaseUnitBiz;
import com.cnatii.mom.common.data.dto.add.PurchaseUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.PurchaseUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.cnatii.mom.data.entity.PurchaseUnit;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.PurchaseUnitMapper;
import com.cnatii.mom.data.vo.input.PurchaseUnitPostVo;
import com.cnatii.mom.data.vo.input.PurchaseUnitPutVo;
import com.cnatii.mom.data.vo.output.PurchaseUnitGetVo;
import com.cnatii.mom.data.vo.query.PurchaseUnitQueryVo;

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
 * 计量单位采购单位关联表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/purchase-unit")
@Tag(name = "计量单位采购单位关联表")
public class PurchaseUnitController {

    private final PurchaseUnitBiz biz;

    @Autowired(required = false)
    public PurchaseUnitController(PurchaseUnitBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成计量单位采购单位关联表
     *
     * @param postPurchaseUnitVo 生成计量单位采购单位关联表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增计量单位采购单位关联表")
    public RestResult<String> add(@RequestBody @Valid PurchaseUnitPostVo postPurchaseUnitVo) {

        // 1、新增处理
        PurchaseUnitAddDto addDto = PurchaseUnitMapper.INSTANCE.postVo2Dto(postPurchaseUnitVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新计量单位采购单位关联表
     *
     * @param putPurchaseUnitVo 更新计量单位采购单位关联表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新计量单位采购单位关联表")
    public RestResult<String> update(@RequestBody @Valid PurchaseUnitPutVo putPurchaseUnitVo) {

        // 1、更新处理
        PurchaseUnitModifyDto modifyDto = PurchaseUnitMapper.INSTANCE.putVo2Dto(putPurchaseUnitVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除计量单位采购单位关联表
     *
     * @param id 计量单位采购单位关联表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除计量单位采购单位关联表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询计量单位采购单位关联表列表
     *
     * @param queryPurchaseUnitVo 查询计量单位采购单位关联表vo
     * @return 计量单位采购单位关联表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询计量单位采购单位关联表列表")
    public RestResult<List<PurchaseUnitGetVo>> queryPage(@RequestBody @Valid PurchaseUnitQueryVo queryPurchaseUnitVo) {

        //1、信息转换处理
        PurchaseUnitQueryDto queryPurchaseUnitDto = PurchaseUnitMapper.INSTANCE.queryVo2Dto(queryPurchaseUnitVo);

        //2、查询处理
        PageInfo<PurchaseUnitViewDto> pageInfo = biz.queryPurchaseUnitPage(queryPurchaseUnitDto);

        List<PurchaseUnitGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PurchaseUnitMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询计量单位采购单位关联表列表（不分页）
     *
     * @param queryPurchaseUnitVo 查询计量单位采购单位关联表vo
     * @return 计量单位采购单位关联表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询计量单位采购单位关联表列表")
    public RestResult<List<PurchaseUnitGetVo>> queryList(@RequestBody @Valid PurchaseUnitQueryVo queryPurchaseUnitVo) {

        //1、信息转换处理
        PurchaseUnitQueryDto queryPurchaseUnitDto = PurchaseUnitMapper.INSTANCE.queryVo2Dto(queryPurchaseUnitVo);

        //2、查询处理
        List<PurchaseUnit> viewDtoList = biz.queryList(queryPurchaseUnitDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PurchaseUnitGetVo> getVoList = PurchaseUnitMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询计量单位采购单位关联表详情
     *
     * @param id 计量单位采购单位关联表ID
     * @return 计量单位采购单位关联表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据计量单位采购单位关联表ID查询计量单位采购单位关联表详情")
    public RestResult<PurchaseUnitGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PurchaseUnit viewPurchaseUnitDto = biz.queryById(id);
        if (viewPurchaseUnitDto == null) {
            return RestResult.success(null);
        }

        PurchaseUnitGetVo getPurchaseUnitVo = PurchaseUnitMapper.INSTANCE.entity2Vo(viewPurchaseUnitDto);
        return RestResult.success(getPurchaseUnitVo);
    }

}
