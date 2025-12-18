package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.pdm.biz.SampleClothingLocalBiz;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.service.SampleClothingLocalService;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.ModelStockQueryVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLocalQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 样衣库位表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/sample-clothing-local")
@Tag(name = "样衣库位表")
public class SampleClothingLocalController {

    private final SampleClothingLocalService service;
    private final SampleClothingLocalBiz biz;

    @Autowired(required = false)
    public SampleClothingLocalController(SampleClothingLocalService service, SampleClothingLocalBiz biz) {
        this.service = service;
        this.biz = biz;
    }


    @PostMapping("/modelStockPage")
    @Operation(summary = "款样衣库存列表-分页")
    public RestResult<List<ObjectNode>> modelStockPage(@RequestBody ModelStockQueryVo modelStockQueryVo) {
        PageInfo<ObjectNode> pageInfo = service.modelStockPage(modelStockQueryVo);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }

    @PostMapping("/stockListByModel")
    @Operation(summary = "款样衣列表-根据款id")
    public RestResult<List<SampleClothingLocalGetVo>> stockList(@RequestBody ModelStockQueryVo modelStockQueryVo) {
        return RestResult.success(service.stockList(modelStockQueryVo));
    }

    /**
     * 更新样衣库位表
     *
     * @param putSampleClothingLocalVo 更新样衣库位表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新样衣库位表")
    public RestResult<String> update(@RequestBody @Valid SampleClothingLocalPutVo putSampleClothingLocalVo) {
        Boolean updateFlg = service.update(putSampleClothingLocalVo);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 分页查询样衣库位表列表
     *
     * @param querySampleClothingLocalVo 查询样衣库位表vo
     * @return 样衣库位表列表
     */
    @PostMapping("/stockPage")
    @Operation(summary = "根据条件分页查询样衣库位表列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryStockPage(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //1、特殊处理款号模糊查询(PDA|APP需要发版)
        if (querySampleClothingLocalVo != null && StrUtil.isNotBlank(querySampleClothingLocalVo.getModelCode())){
            querySampleClothingLocalVo.setLikeModelCode(querySampleClothingLocalVo.getModelCode());
            querySampleClothingLocalVo.setModelCode(null);
        }

        //2、查询处理
        PageInfo<SampleClothingLocalGetVo> pageInfo = service.queryStockPage(querySampleClothingLocalVo);
        if (pageInfo == null) {
            return RestResult.success(null);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        //3、组装返回结果
        List<TotalVO> totalList = new ArrayList<>(3);
        QueryWrapper<SampleClothingLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("del_flag", 0);
        queryWrapper.eq("status", StockStatus.STOCK.getCode());
        totalList.add(TotalVO.builder().title("在库数").number(String.valueOf(biz.count(queryWrapper))).build());
        QueryWrapper<SampleClothingLocal> queryWrapper1 = new QueryWrapper<>();
        queryWrapper1.eq("del_flag", 0);
        queryWrapper1.eq("status", StockStatus.LEND.getCode());
        totalList.add(TotalVO.builder().title("借出数").number(String.valueOf(biz.count(queryWrapper1))).build());

        QueryWrapper<SampleClothingLocal> queryWrapper2 = new QueryWrapper<>();
        queryWrapper2.eq("del_flag", 0);
        queryWrapper2.in("status", List.of(StockStatus.LEND.getCode(), StockStatus.STOCK.getCode()));
        totalList.add(TotalVO.builder().title("合计数").number(String.valueOf(biz.count(queryWrapper2))).build());


        return RestResult.success(pageInfo.getList(), page, totalList);
    }

    /**
     * 分页查询样衣库位表列表
     *
     * @param queryVo 查询样衣库位表vo
     * @return 样衣库位表列表
     */
    @PostMapping("/taStockPage")
    @Operation(summary = "根据条件分页查询样衣库位表列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryTaStockPage(@RequestBody @Valid SampleClothingLocalQueryVo queryVo) {
        //1、查询处理
        PageInfo<SampleClothingLocalGetVo> pageInfo = service.queryStockPage(queryVo);
        if (pageInfo == null) {
            return RestResult.success(null);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        //2、组装返回结果
        return RestResult.success(pageInfo.getList(), page, new ArrayList<>(3));
    }


    /**
     * 导出样衣库位表列表
     *
     * @param querySampleClothingLocalVo 查询服装样品本地vo
     * @param response                   响应
     */
    @PostMapping("/exportStockList")
    @Operation(summary = "导出样衣库位表列表")
    public void exportStockList(@RequestBody SampleClothingLocalQueryVo querySampleClothingLocalVo, HttpServletResponse response) {
        service.exportStockList(querySampleClothingLocalVo, response);
    }

    /**
     * 样衣在库数量统计 -APP
     *
     * @param querySampleClothingLocalVo 样衣在库数量统计vo
     * @return 样衣在库数量统计
     */
    @PostMapping("/queryStockCount")
    @Operation(summary = "样衣在库数量统计 -APP")
    public RestResult<Object> queryStockCount(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        return RestResult.success(service.queryStockCount(querySampleClothingLocalVo));
    }

    /**
     * 样衣出入库记录列表
     *
     * @param querySampleClothingLocalVo 样衣出入库记录vo
     * @return 样衣出入库记录列表
     */
    @PostMapping("/stockLogPage")
    @Operation(summary = "样衣出入库记录列表")
    public RestResult<List<SampleClothingLocalGetVo>> queryStockLogPage(@RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        PageInfo<SampleClothingLocalGetVo> pageInfo = service.queryStockLogPage(querySampleClothingLocalVo);

        if (pageInfo == null) {
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);

    }

    /**
     * 样衣出入库记录导出
     *
     * @param response
     * @param querySampleClothingLocalVo
     */
    @PostMapping("/stockLogExportXls")
    @Operation(summary = "样衣出入库记录导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid SampleClothingLocalQueryVo querySampleClothingLocalVo) {

        //3、查询处理
        service.exportXls(response, querySampleClothingLocalVo);

    }

    /**
     * 批量移动库存明细库位
     *
     * @param param
     * @return
     */
    @PostMapping("/batchLocalMove")
    @Operation(summary = "批量移动库存明细库位")
    public RestResult<String> batchLocalMove(@RequestBody String param) {
        Boolean localMove = service.batchLocalMove(param);
        return Boolean.TRUE.equals(localMove) ? RestResult.success("移动成功") : RestResult.fail("移动失败");

    }

    /**
     * 装箱
     *
     * @param putVo
     * @return
     */
    @PostMapping("/packing")
    @Operation(summary = "装箱")
    public RestResult<String> packing(@RequestBody @Valid SampleClothingLocalPutVo putVo) {
        if (putVo == null || CollUtil.isEmpty(putVo.getIdList())) {
            return RestResult.fail("请选择需要操作装箱的数据");
        }

        Boolean localMove = service.packing(putVo);
        return localMove ? RestResult.success("装箱成功") : RestResult.fail("装箱失败");
    }

    /**
     * 库存明细操作
     *
     * @param putVo
     * @return
     */
    @PostMapping("/inventoryDetailsOpera")
    @Operation(summary = "库存明细操作")
    public RestResult<String> inventoryDetailsOpera(@RequestBody @Valid SampleClothingLocalPutVo putVo) {
        if (putVo == null || CollUtil.isEmpty(putVo.getIdList())) {
            return RestResult.fail("请选择需要操作的数据");
        }

        if (putVo.getStatus() == null) {
            return RestResult.fail("非法的操作动作");
        }

        Boolean localMove = service.inventoryDetailsOpera(putVo);
        return localMove ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }
}
