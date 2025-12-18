package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.StockDetailsReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.StockDetailsReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.StockDetailsReceiptMapper;
import com.cnatii.mom.wms.service.StockDetailsReceiptService;
import com.cnatii.mom.wms.vo.input.StockDetailsReceiptPostVo;
import com.cnatii.mom.wms.vo.input.StockDetailsReceiptPutVo;
import com.cnatii.mom.wms.vo.output.StockDetailsReceiptGetVo;
import com.cnatii.mom.wms.vo.query.StockDetailsReceiptQueryVo;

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
 * 库存详情表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/stock-details-receipt")
@Tag(name = "库存详情表")
public class StockDetailsReceiptController {

    private final StockDetailsReceiptBiz biz;

    private final StockDetailsReceiptService service;

    @Autowired(required = false)
    public StockDetailsReceiptController(StockDetailsReceiptBiz biz, StockDetailsReceiptService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成库存详情表
     *
     * @param postStockDetailsReceiptVo 生成库存详情表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增库存详情表")
    public RestResult<String> add(@RequestBody @Valid StockDetailsReceiptPostVo postStockDetailsReceiptVo) {

        // 1、新增处理
        StockDetailsReceiptAddDto addDto = StockDetailsReceiptMapper.INSTANCE.postVo2Dto(postStockDetailsReceiptVo);

        StockDetailsReceipt stockDetailsReceipt = biz.add(addDto);

        return stockDetailsReceipt != null ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新库存详情表
     *
     * @param putStockDetailsReceiptVo 更新库存详情表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新库存详情表")
    public RestResult<String> update(@RequestBody @Valid StockDetailsReceiptPutVo putStockDetailsReceiptVo) {

        // 1、更新处理
        StockDetailsReceiptModifyDto modifyDto = StockDetailsReceiptMapper.INSTANCE.putVo2Dto(putStockDetailsReceiptVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除库存详情表
     *
     * @param id 库存详情表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除库存详情表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询库存详情表列表
     *
     * @param queryStockDetailsReceiptVo 查询库存详情表vo
     * @return 库存详情表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询库存详情表列表")
    public RestResult<List<StockDetailsReceiptGetVo>> queryPage(@RequestBody @Valid StockDetailsReceiptQueryVo queryStockDetailsReceiptVo) {

        //1、信息转换处理
        StockDetailsReceiptQueryDto queryStockDetailsReceiptDto = StockDetailsReceiptMapper.INSTANCE.queryVo2Dto(queryStockDetailsReceiptVo);

        //2、查询处理
        PageInfo<StockDetailsReceiptViewDto> pageInfo = service.queryStockDetailsReceiptPage(queryStockDetailsReceiptDto);

        List<StockDetailsReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StockDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询库存详情表列表（不分页）
     *
     * @param queryStockDetailsReceiptVo 查询库存详情表vo
     * @return 库存详情表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询库存详情表列表")
    public RestResult<List<StockDetailsReceiptGetVo>> queryList(@RequestBody @Valid StockDetailsReceiptQueryVo queryStockDetailsReceiptVo) {

        //1、信息转换处理
        StockDetailsReceiptQueryDto queryStockDetailsReceiptDto = StockDetailsReceiptMapper.INSTANCE.queryVo2Dto(queryStockDetailsReceiptVo);

        //2、查询处理
        List<StockDetailsReceiptViewDto> viewDtoList = service.queryList(queryStockDetailsReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StockDetailsReceiptGetVo> getVoList = StockDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询库存详情表详情
     *
     * @param id 库存详情表ID
     * @return 库存详情表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据库存详情表ID查询库存详情表详情")
    public RestResult<StockDetailsReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        StockDetailsReceipt viewStockDetailsReceiptDto = biz.queryById(id);
        if (viewStockDetailsReceiptDto == null) {
            return RestResult.success(null);
        }

        StockDetailsReceiptGetVo getStockDetailsReceiptVo = StockDetailsReceiptMapper.INSTANCE.entity2Vo(viewStockDetailsReceiptDto);
        return RestResult.success(getStockDetailsReceiptVo);
    }


    /**
     * 退货查询库存明细库存信息
     *
     * @param queryStockDetailsReceiptVo 查询库存明细收据
     * @return {@link RestResult }<{@link List }<{@link StockDetailsReceiptGetVo }>>
     * @author lifuhao
     * @date 2024/12/27 19:04:51
     */
    @PostMapping("/returnQueryStockDetailsReceiptPage")
    @Operation(summary = "退货查询库存明细库存信息")
    public RestResult<List<StockDetailsReceiptGetVo>> returnQueryStockDetailsReceiptPage(@RequestBody @Valid StockDetailsReceiptQueryVo queryStockDetailsReceiptVo) {

        //1、信息转换处理
        StockDetailsReceiptQueryDto queryStockDetailsReceiptDto = StockDetailsReceiptMapper.INSTANCE.queryVo2Dto(queryStockDetailsReceiptVo);

        //2、查询处理
        PageInfo<StockDetailsReceiptViewDto> pageInfo = service.returnQueryStockDetailsReceiptPage(queryStockDetailsReceiptDto);

        List<StockDetailsReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StockDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
