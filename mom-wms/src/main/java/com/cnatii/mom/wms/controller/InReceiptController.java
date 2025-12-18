package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.wms.biz.InReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.InReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.InReceiptMapper;
import com.cnatii.mom.wms.service.InReceiptService;
import com.cnatii.mom.wms.vo.input.InReceiptPostVo;
import com.cnatii.mom.wms.vo.input.InReceiptPutVo;
import com.cnatii.mom.wms.vo.output.InReceiptGetVo;
import com.cnatii.mom.wms.vo.query.InReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * WMS入库单主表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/in-receipt")
@RequiredArgsConstructor
@Tag(name = "WMS入库单主表")
public class InReceiptController {

    private final InReceiptBiz biz;
    private final InReceiptService service;


    /**
     * 生成WMS入库单主表
     *
     * @param postInReceiptVo 生成WMS入库单主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS入库单主表")
    public RestResult<String> add(@RequestBody @Valid InReceiptPostVo postInReceiptVo) {
        // 新增处理
        InReceiptAddDto addDto = InReceiptMapper.INSTANCE.postVo2Dto(postInReceiptVo);
        return biz.add(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS入库单主表
     *
     * @param putInReceiptVo 更新WMS入库单主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS入库单主表")
    public RestResult<String> update(@RequestBody @Valid InReceiptPutVo putInReceiptVo) {

        // 更新处理
        InReceiptModifyDto modifyDto = InReceiptMapper.INSTANCE.putVo2Dto(putInReceiptVo);

        return biz.update(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS入库单主表
     *
     * @param id WMS入库单主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS入库单主表")
    public RestResult<String> delete(@PathVariable String id) {
        return biz.delete(id) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS入库单主表列表
     *
     * @param queryInReceiptVo 查询WMS入库单主表vo
     * @return WMS入库单主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS入库单主表列表")
    public RestResult<List<InReceiptGetVo>> queryPage(@RequestBody @Valid InReceiptQueryVo queryInReceiptVo) {

        //1、信息转换处理
        InReceiptQueryDto queryInReceiptDto = InReceiptMapper.INSTANCE.queryVo2Dto(queryInReceiptVo);

        //2、查询处理
        PageInfo<InReceiptViewDto> pageInfo = service.queryInReceiptPage(queryInReceiptDto);

        List<InReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = InReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        // 汇总入库总数量
        BigDecimal inreceiptSum = getVoList.stream()
                .map(InReceiptGetVo::getInQuantity)
                .filter(Objects::nonNull)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        BigDecimal freeInQuantitySum = getVoList.stream()
                .map(InReceiptGetVo::getFreeInQuantity)
                .filter(Objects::nonNull)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        //3、组装返回结果
        List<TotalVO> totalList = new ArrayList<>(2);
        totalList.add(TotalVO.builder().title("入库总数量(含免费入库)").number(String.valueOf(inreceiptSum)).build());
        totalList.add(TotalVO.builder().title("免费入库数量合计").number(String.valueOf(freeInQuantitySum)).build());

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }

    /**
     * 查询WMS入库单主表列表（不分页）
     *
     * @param queryInReceiptVo 查询WMS入库单主表vo
     * @return WMS入库单主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS入库单主表列表")
    public RestResult<List<InReceiptGetVo>> queryList(@RequestBody @Valid InReceiptQueryVo queryInReceiptVo) {

        //1、信息转换处理
        InReceiptQueryDto queryInReceiptDto = InReceiptMapper.INSTANCE.queryVo2Dto(queryInReceiptVo);

        //2、查询处理
        List<InReceipt> viewDtoList = biz.queryList(queryInReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<InReceiptGetVo> getVoList = InReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS入库单主表详情
     *
     * @param id WMS入库单主表ID
     * @return WMS入库单主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS入库单主表ID查询WMS入库单主表详情")
    public RestResult<InReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        InReceipt viewInReceiptDto = biz.queryById(id);
        if (viewInReceiptDto == null) {
            return RestResult.success(null);
        }

        InReceiptGetVo getInReceiptVo = InReceiptMapper.INSTANCE.entity2Vo(viewInReceiptDto);
        return RestResult.success(getInReceiptVo);
    }

    /**
     * 导出WMS检验单数据
     *
     * @param param 查询vo
     */
    @PostMapping("/export")
    @Operation(summary = "导出检验单详情数据")
    public void export(@RequestBody @Valid InReceiptQueryVo param, HttpServletResponse response) {
        service.export(InReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 检验单确认入库按钮接口
     */
    @RepeatSubmit
    @PostMapping("/confirmReceipt")
    @Operation(summary = "确认入库")
    public RestResult<String> confirmReceipt(@RequestBody @Valid InReceiptPutVo putInReceiptVo) {
        // 1、更新处理
        InReceiptModifyDto modifyDto = InReceiptMapper.INSTANCE.putVo2Dto(putInReceiptVo);

        return service.confirmReceipt(modifyDto) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 批量入库 按钮接口
     */
    @RepeatSubmit
    @PostMapping("/confirmBatchReceipt")
    @Operation(summary = "批量入库(手持入库)")
    public RestResult<String> confirmBatchReceipt(@RequestBody @Valid List<InReceiptPutVo> putInReceiptVos) {
        // 1、更新处理
        List<InReceiptModifyDto> modifyDtos = InReceiptMapper.INSTANCE.putVoList2DtoList(putInReceiptVos);

        return service.confirmBatchReceipt(modifyDtos) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 检验单取消入库按钮接口
     */
    @DeleteMapping("/cancelReceipt/{id}")
    @Operation(summary = "取消入库")
    public RestResult<String> cancelReceipt(@PathVariable String id) {
        return service.cancelReceipt(id) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

}
