package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.wms.biz.StockReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.StockReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.StockReceiptMapper;
import com.cnatii.mom.wms.service.StockReceiptService;
import com.cnatii.mom.wms.vo.input.StockReceiptPostVo;
import com.cnatii.mom.wms.vo.input.StockReceiptPutVo;
import com.cnatii.mom.wms.vo.output.StockReceiptGetVo;
import com.cnatii.mom.wms.vo.query.StockReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * WMS库存表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/stock-receipt")
@Tag(name = "WMS库存表")
public class StockReceiptController {

    private final StockReceiptBiz biz;

    private final StockReceiptService service;

    @Autowired(required = false)
    public StockReceiptController(StockReceiptBiz biz, StockReceiptService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS库存表
     *
     * @param postStockReceiptVo 生成WMS库存表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS库存表")
    public RestResult<String> add(@RequestBody @Valid StockReceiptPostVo postStockReceiptVo) {

        // 1、新增处理
        StockReceiptAddDto addDto = StockReceiptMapper.INSTANCE.postVo2Dto(postStockReceiptVo);

        StockReceipt stockReceipt = biz.add(addDto);

        return stockReceipt != null ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS库存表
     *
     * @param putStockReceiptVo 更新WMS库存表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS库存表")
    public RestResult<String> update(@RequestBody @Valid StockReceiptPutVo putStockReceiptVo) {

        // 1、更新处理
        StockReceiptModifyDto modifyDto = StockReceiptMapper.INSTANCE.putVo2Dto(putStockReceiptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS库存表
     *
     * @param id WMS库存表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS库存表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS库存表列表
     *
     * @param queryStockReceiptVo 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS库存表列表")
    public RestResult<List<StockReceiptGetVo>> queryPage(@RequestBody @Valid StockReceiptQueryVo queryStockReceiptVo) {

        //1、信息转换处理
        StockReceiptQueryDto queryStockReceiptDto = StockReceiptMapper.INSTANCE.queryVo2Dto(queryStockReceiptVo);

        //2、查询处理
        PageInfo<StockReceiptViewDto> pageInfo = service.queryStockReceiptPage(queryStockReceiptDto);

        List<StockReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StockReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        //3、计算总库存
        BigDecimal stockQuantity = getVoList
                .stream()
                .filter(stockReceiptGetVo -> stockReceiptGetVo.getStockQuantity() != null)
                .map(StockReceiptGetVo::getStockQuantity)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        //3、组装返回结果
        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder().title("入库总数量(含免费入库)").number(String.valueOf(stockQuantity)).build());


        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }


    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptVo 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS库存表列表")
    public RestResult<List<StockReceiptGetVo>> queryList(@RequestBody @Valid StockReceiptQueryVo queryStockReceiptVo) {

        //1、信息转换处理
        StockReceiptQueryDto queryStockReceiptDto = StockReceiptMapper.INSTANCE.queryVo2Dto(queryStockReceiptVo);

        //2、查询处理
        List<StockReceipt> viewDtoList = biz.queryList(queryStockReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StockReceiptGetVo> getVoList = StockReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptVo 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/queryQuantity")
    @Operation(summary = "根据条件查询WMS库存表列表")
    public RestResult<List<StockReceiptGetVo>> queryQuantity(@RequestBody @Valid StockReceiptQueryVo queryStockReceiptVo) {

        //1、信息转换处理
        StockReceiptQueryDto queryStockReceiptDto = StockReceiptMapper.INSTANCE.queryVo2Dto(queryStockReceiptVo);

        //2、查询处理
        List<StockReceipt> viewDtoList = service.queryQuantity(queryStockReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StockReceiptGetVo> getVoList = StockReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS库存表详情
     *
     * @param id WMS库存表ID
     * @return WMS库存表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS库存表ID查询WMS库存表详情")
    public RestResult<StockReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        StockReceipt viewStockReceiptDto = biz.queryById(id);
        if (viewStockReceiptDto == null) {
            return RestResult.success(null);
        }

        StockReceiptGetVo getStockReceiptVo = StockReceiptMapper.INSTANCE.entity2Vo(viewStockReceiptDto);
        return RestResult.success(getStockReceiptVo);
    }

    /**
     * 库存导出
     *
     * @param param 查询vo
     * @return 库存导出数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出库存详情数据")
    public void export(@RequestBody @Valid StockReceiptQueryVo param, HttpServletResponse response) {
        service.export(StockReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 调拨页面库存导出
     *
     * @param param 查询vo
     * @return 调拨页面库存导出数据
     */
    @PostMapping("/transferStockExport")
    @Operation(summary = "调拨页面库存导出")
    public void transferStockExport(@RequestBody @Valid StockReceiptQueryVo param, HttpServletResponse response) {
        service.transferStockExport(StockReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 新增退货任务选择款式查询接口
     *
     * @param queryStockReceiptVo 查询入库单
     * @return {@link RestResult }<{@link List }<{@link StockReceiptGetVo }>>
     * @author lifuhao
     * @date 2024/12/27 18:39:08
     */
    @PostMapping("/returnStockList")
    @Operation(summary = "新增退货任务选择款式查询接口")
    public RestResult<List<ModelViewDto>> returnStockList(@RequestBody @Valid StockReceiptQueryVo queryStockReceiptVo) {
        PageInfo<ModelViewDto> pageInfo = service.returnStockList(queryStockReceiptVo);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(),page);
    }

}
