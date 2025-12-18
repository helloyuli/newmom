package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.product.biz.PurchaseDetailRateBiz;
import com.cnatii.mom.common.product.dto.add.PurchaseDetailRateAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseDetailRateModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseDetailRateQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseDetailRateViewDto;
import com.cnatii.mom.product.entity.PurchaseDetailRate;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PurchaseDetailRateMapper;
import com.cnatii.mom.product.service.PurchaseDetailRateService;
import com.cnatii.mom.product.vo.input.PurchaseDetailRatePostVo;
import com.cnatii.mom.product.vo.input.PurchaseDetailRatePutVo;
import com.cnatii.mom.product.vo.output.PurchaseDetailRateGetVo;
import com.cnatii.mom.product.vo.query.PurchaseDetailRateQueryVo;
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
 * 采购订单详情料率表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@Slf4j
@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/purchase-detail-rate")
@Tag(name = "采购订单详情料率表")
public class PurchaseDetailRateController {

    private final PurchaseDetailRateBiz biz;
    private final PurchaseDetailRateService service;


    /**
     * 生成采购订单详情料率表
     *
     * @param postPurchaseDetailRateVo 生成采购订单详情料率表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增采购订单详情料率表")
    public RestResult<String> add(@RequestBody @Valid PurchaseDetailRatePostVo postPurchaseDetailRateVo) {

        // 1、新增处理
        PurchaseDetailRateAddDto addDto = PurchaseDetailRateMapper.INSTANCE.postVo2Dto(postPurchaseDetailRateVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新采购订单详情料率表
     *
     * @param putPurchaseDetailRateVo 更新采购订单详情料率表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新采购订单详情料率表")
    public RestResult<String> update(@RequestBody @Valid PurchaseDetailRatePutVo putPurchaseDetailRateVo) {

        // 1、更新处理
        PurchaseDetailRateModifyDto modifyDto = PurchaseDetailRateMapper.INSTANCE.putVo2Dto(putPurchaseDetailRateVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除采购订单详情料率表
     *
     * @param id 采购订单详情料率表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除采购订单详情料率表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 删除
     *
     * @param putPurchaseDetailRateVo 把购买明细率vo
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/09/18 14:51:02
     */
    @PutMapping("/delete")
    @Operation(summary = "删除料率")
    public RestResult<String> delete(@RequestBody @Valid PurchaseDetailRatePutVo putPurchaseDetailRateVo) {

        // 1、更新处理
        PurchaseDetailRateModifyDto modifyDto = PurchaseDetailRateMapper.INSTANCE.putVo2Dto(putPurchaseDetailRateVo);

        Boolean updateFlg = service.delete(modifyDto);

        return updateFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询采购订单详情料率表列表
     *
     * @param queryPurchaseDetailRateVo 查询采购订单详情料率表vo
     * @return 采购订单详情料率表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询采购订单详情料率表列表")
    public RestResult<List<PurchaseDetailRateGetVo>> queryPage(@RequestBody @Valid PurchaseDetailRateQueryVo queryPurchaseDetailRateVo) {

        //1、信息转换处理
        PurchaseDetailRateQueryDto queryPurchaseDetailRateDto = PurchaseDetailRateMapper.INSTANCE.queryVo2Dto(queryPurchaseDetailRateVo);

        //2、查询处理
        PageInfo<PurchaseDetailRateViewDto> pageInfo = biz.queryPurchaseDetailRatePage(queryPurchaseDetailRateDto);

        List<PurchaseDetailRateGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PurchaseDetailRateMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询采购订单详情料率表列表（不分页）
     *
     * @param queryPurchaseDetailRateVo 查询采购订单详情料率表vo
     * @return 采购订单详情料率表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询采购订单详情料率表列表")
    public RestResult<List<PurchaseDetailRateGetVo>> queryList(@RequestBody @Valid PurchaseDetailRateQueryVo queryPurchaseDetailRateVo) {

        //1、信息转换处理
        PurchaseDetailRateQueryDto queryPurchaseDetailRateDto = PurchaseDetailRateMapper.INSTANCE.queryVo2Dto(queryPurchaseDetailRateVo);

        //2、查询处理
        List<PurchaseDetailRate> viewDtoList = biz.queryList(queryPurchaseDetailRateDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PurchaseDetailRateGetVo> getVoList = PurchaseDetailRateMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询采购订单详情料率表列表（不分页）
     *
     * @param queryPurchaseDetailRateVo 查询采购订单详情料率表vo
     * @return 采购订单详情料率表列表
     */
    @PostMapping("/queryDeleteList")
    @Operation(summary = "料率维护删除查询列表")
    public RestResult<List<PurchaseDetailRateGetVo>> queryDeleteList(@RequestBody @Valid PurchaseDetailRateQueryVo queryPurchaseDetailRateVo) {

        //1、信息转换处理
        PurchaseDetailRateQueryDto queryPurchaseDetailRateDto = PurchaseDetailRateMapper.INSTANCE.queryVo2Dto(queryPurchaseDetailRateVo);

        //2、查询处理
        List<PurchaseDetailRate> viewDtoList = service.queryDeleteList(queryPurchaseDetailRateDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PurchaseDetailRateGetVo> getVoList = PurchaseDetailRateMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询采购订单详情料率表详情
     *
     * @param id 采购订单详情料率表ID
     * @return 采购订单详情料率表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据采购订单详情料率表ID查询采购订单详情料率表详情")
    public RestResult<PurchaseDetailRateGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PurchaseDetailRate viewPurchaseDetailRateDto = biz.queryById(id);
        if (viewPurchaseDetailRateDto == null) {
            return RestResult.success(null);
        }

        PurchaseDetailRateGetVo getPurchaseDetailRateVo = PurchaseDetailRateMapper.INSTANCE.entity2Vo(viewPurchaseDetailRateDto);
        return RestResult.success(getPurchaseDetailRateVo);
    }

}
