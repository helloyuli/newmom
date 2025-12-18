package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.wms.dto.modify.InReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import com.cnatii.mom.wms.biz.OutReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.OutReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.OutReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.wms.entity.OutReceipt;
import com.cnatii.mom.wms.mapper.*;
import com.cnatii.mom.wms.service.OutReceiptService;
import com.cnatii.mom.wms.vo.input.InReceiptPutVo;
import com.cnatii.mom.wms.vo.input.OutReceiptPostVo;
import com.cnatii.mom.wms.vo.input.OutReceiptPutVo;
import com.cnatii.mom.wms.vo.output.OutReceiptGetVo;
import com.cnatii.mom.wms.vo.output.StockDetailsReceiptGetVo;
import com.cnatii.mom.wms.vo.output.StockReceiptGetVo;
import com.cnatii.mom.wms.vo.query.OutReceiptQueryVo;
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
 * WMS出库单 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/out-receipt")
@Tag(name = "WMS出库单")
public class OutReceiptController {

    private final OutReceiptBiz biz;

    private final OutReceiptService service;

    @Autowired(required = false)
    public OutReceiptController(OutReceiptBiz biz, OutReceiptService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS出库单
     *
     * @param postOutReceiptVo 生成WMS出库单vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS出库单")
    public RestResult<String> add(@RequestBody @Valid OutReceiptPostVo postOutReceiptVo) {

        // 1、新增处理
        OutReceiptAddDto addDto = OutReceiptMapper.INSTANCE.postVo2Dto(postOutReceiptVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS出库单
     *
     * @param putOutReceiptVo 更新WMS出库单vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "修改WMS出库单")
    public RestResult<String> update(@RequestBody @Valid OutReceiptPutVo putOutReceiptVo) {

        // 1、更新处理
        OutReceiptModifyDto modifyDto = OutReceiptMapper.INSTANCE.putVo2Dto(putOutReceiptVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 删除WMS出库单
     *
     * @param id WMS出库单Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS出库单")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS出库单列表
     *
     * @param queryOutReceiptVo 查询WMS出库单vo
     * @return WMS出库单列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS出库单列表")
    public RestResult<List<OutReceiptGetVo>> queryPage(@RequestBody @Valid OutReceiptQueryVo queryOutReceiptVo) {

        //1、信息转换处理
        OutReceiptQueryDto queryOutReceiptDto = OutReceiptMapper.INSTANCE.queryVo2Dto(queryOutReceiptVo);

        //2、查询处理
        PageInfo<OutReceiptViewDto> pageInfo = service.queryOutReceiptPage(queryOutReceiptDto);

        List<OutReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OutReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        // 已出库数量
        BigDecimal outQuantity = getVoList.stream()
                .filter(outReceiptGetVo -> outReceiptGetVo.getOutQuantity() != null && Boolean.TRUE.equals(outReceiptGetVo.getOutStatus()))
                .map(outReceiptGetVo -> outReceiptGetVo.getOutQuantity())
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        // 待出库数量
        BigDecimal noOutQuantity = getVoList.stream()
                .filter(outReceiptGetVo -> outReceiptGetVo.getOutQuantity() != null && Boolean.FALSE.equals(outReceiptGetVo.getOutStatus()))
                .map(outReceiptGetVo -> outReceiptGetVo.getOutQuantity())
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        //3、组装返回结果
        List<TotalVO> totalList = new ArrayList<>(2);
        totalList.add(TotalVO.builder().title("待出库数量").number(String.valueOf(noOutQuantity)).build());
        totalList.add(TotalVO.builder().title("已出库数量").number(String.valueOf(outQuantity)).build());

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page,totalList);
    }

    /**
     * 分页条件查询WMS库存列表
     *
     * @param queryOutReceiptVo 分页条件查询WMS库存列表vo
     * @return WMS出库单列表
     */
    @PostMapping("/queryStockPage")
    @Operation(summary = "分页条件查询WMS库存列表")
    public RestResult<List<StockDetailsReceiptGetVo>> queryStockPage(@RequestBody @Valid OutReceiptQueryVo queryOutReceiptVo) {

        //1、信息转换处理
        OutReceiptQueryDto queryOutReceiptDto = OutReceiptMapper.INSTANCE.queryVo2Dto(queryOutReceiptVo);

        //2、查询处理
        PageInfo<StockDetailsReceiptViewDto> pageInfo = service.queryStockPage(queryOutReceiptDto);

        List<StockDetailsReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = StockDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询WMS出库单列表（不分页）
     *
     * @param queryOutReceiptVo 查询WMS出库单vo
     * @return WMS出库单列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS出库单列表")
    public RestResult<List<OutReceiptGetVo>> queryList(@RequestBody @Valid OutReceiptQueryVo queryOutReceiptVo) {

        //1、信息转换处理
        OutReceiptQueryDto queryOutReceiptDto = OutReceiptMapper.INSTANCE.queryVo2Dto(queryOutReceiptVo);

        //2、查询处理
        List<OutReceipt> viewDtoList = biz.queryList(queryOutReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<OutReceiptGetVo> getVoList = OutReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 出库扫描查询库存
     *
     * @param queryOutReceiptVo 查询出收据
     * @return {@link RestResult }<{@link List }<{@link OutReceiptGetVo }>>
     * @author lifuhao
     * @date 2024/07/25 15:56:08
     */
    @PostMapping("/scanQueryStock")
    @Operation(summary = "出库扫描查询库存")
    public RestResult<List<StockDetailsReceiptGetVo>> scanQueryStock(@RequestBody @Valid OutReceiptQueryVo queryOutReceiptVo) {

        //1、信息转换处理
        OutReceiptQueryDto queryOutReceiptDto = OutReceiptMapper.INSTANCE.queryVo2Dto(queryOutReceiptVo);

        //2、查询处理
        List<StockDetailsReceiptViewDto> viewDtoList = service.scanQueryStock(queryOutReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<StockDetailsReceiptGetVo> getVoList = StockDetailsReceiptMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS出库单详情
     *
     * @param id WMS出库单ID
     * @return WMS出库单信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS出库单ID查询WMS出库单详情")
    public RestResult<OutReceiptViewDto> queryById(@PathVariable String id) {

        //1、查询处理
        OutReceiptViewDto outReceiptViewDto = service.queryById(id);
        if (outReceiptViewDto == null) {
            return RestResult.success(null);
        }
        return RestResult.success(outReceiptViewDto);
    }

    /**
     * 确认出库二次确认校验
     */
    @RepeatSubmit
    @PostMapping("/secondaryOutBound")
    @Operation(summary = "确认出库二次确认校验")
    public RestResult<String> secondaryOutBound(@RequestBody @Valid OutReceiptPutVo putOutReceiptVo) {
        return RestResult.success(service.secondaryOutBound(OutReceiptMapper.INSTANCE.putVo2Dto(putOutReceiptVo)));
    }

    /**
     * 确认出库按钮接口
     */
    @RepeatSubmit
    @PostMapping("/confirmOutBound")
    @Operation(summary = "确认出库")
    public RestResult<String> outBound(@RequestBody @Valid OutReceiptPutVo putOutReceiptVo) {
        // 1、更新处理
        OutReceiptModifyDto modifyDto = OutReceiptMapper.INSTANCE.putVo2Dto(putOutReceiptVo);

        //2、查询处理
        Boolean confirmCheckFlg = service.outBound(modifyDto);

        return confirmCheckFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 手持确认出库按钮接口
     */
    @RepeatSubmit
    @PostMapping("/handConfirmOutBound")
    @Operation(summary = "手持确认出库")
    public RestResult<String> handConfirmOutBound(@RequestBody @Valid OutReceiptPutVo putOutReceiptVo) {
        // 1、更新处理
        OutReceiptModifyDto modifyDto = OutReceiptMapper.INSTANCE.putVo2Dto(putOutReceiptVo);

        //2、查询处理
        Boolean confirmCheckFlg = service.handConfirmOutBound(modifyDto);

        return confirmCheckFlg ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 取消出库按钮接口
     */
    @DeleteMapping("/cancelOutBound/{id}")
    @Operation(summary = "取消出库")
    public RestResult<String> cancelOutBound(@PathVariable String id) {
        return service.cancelOutBound(id) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }


    /**
     * 出库单导出
     *
     * @param param 查询vo
     * @return 出库单导出数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出出库详情数据")
    public void export(@RequestBody @Valid OutReceiptQueryVo param, HttpServletResponse response) {
        service.export( OutReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 自动出库 定时任务
     *
     * @author lifuhao
     * @date 2024/07/29 21:51:55
     */
    @PostMapping("/outReceiptScheduledTasks")
    @Operation(summary = "松布结束自动出库任务")
    public void outReceiptScheduledTasks() {
        service.outReceiptScheduledTasks();
    }

}
