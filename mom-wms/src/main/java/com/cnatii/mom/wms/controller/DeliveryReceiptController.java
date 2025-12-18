package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.DeliveryReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.vo.input.DeliveryReceiptPostVo;
import com.cnatii.mom.wms.vo.input.DeliveryReceiptPutVo;
import com.cnatii.mom.wms.vo.output.DeliveryReceiptGetVo;
import com.cnatii.mom.wms.vo.query.DeliveryReceiptQueryVo;
import com.cnatii.mom.wms.vo.query.ScanCodeQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * WMS收货单主表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/delivery-receipt")
@RequiredArgsConstructor
@Tag(name = "WMS收货单主表")
public class DeliveryReceiptController {

    private final DeliveryReceiptBiz biz;
    private final DeliveryReceiptService service;


    /**
     * 生成WMS收货单主表
     *
     * @param postDeliveryReceiptVo 生成WMS收货单主表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS收货单主表")
    public RestResult<String> add(@RequestBody @Valid DeliveryReceiptPostVo postDeliveryReceiptVo) {
        DeliveryReceiptAddDto addDto = DeliveryReceiptMapper.INSTANCE.postVo2Dto(postDeliveryReceiptVo);
        return  biz.add(addDto) ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

    /**
     * 收货单通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "通过excel导入收货单数据")
    public RestResult<String> importExcel(@Valid MultipartFile file) {
        return service.importExcel(file);
    }


    /**
     * 更新WMS收货单主表
     *
     * @param putDeliveryReceiptVo 更新WMS收货单主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS收货单主表")
    public RestResult<String> update(@RequestBody @Valid DeliveryReceiptPutVo putDeliveryReceiptVo) {
        DeliveryReceiptModifyDto modifyDto = DeliveryReceiptMapper.INSTANCE.putVo2Dto(putDeliveryReceiptVo);
        return biz.update(modifyDto) ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS收货单主表
     *
     * @param id WMS收货单主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS收货单主表")
    public RestResult<String> delete(@PathVariable String id) {
        return service.delete(id, LoginHelper.getUserId()) ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS收货单主表列表
     *
     * @param queryDeliveryReceiptVo 查询WMS收货单主表vo
     * @return WMS收货单主表列表信息
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS收货单主表列表")
    public RestResult<List<DeliveryReceiptGetVo>> queryPage(@RequestBody @Valid DeliveryReceiptQueryVo queryDeliveryReceiptVo) {

        //1、信息转换处理
        DeliveryReceiptQueryDto queryDeliveryReceiptDto = DeliveryReceiptMapper.INSTANCE.queryVo2Dto(queryDeliveryReceiptVo);

        //2、查询处理
        PageInfo<DeliveryReceiptViewDto> pageInfo = service.queryDeliveryReceiptPage(queryDeliveryReceiptDto);

        List<DeliveryReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeliveryReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 3.汇总当日产量数据
        BigDecimal deliverySum = getVoList.stream()
                .filter(DeliveryReceiptViewDto -> DeliveryReceiptViewDto.getDeliverySum() != null)
                .map(DeliveryReceiptGetVo::getDeliverySum)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder()
                .title("收货数量合计")
                .number(String.valueOf(deliverySum))
                .build());

        // 4.返回查询数据
        return RestResult.success(getVoList, page, totalList);
    }

    /**
     * 仓储手持公共扫码接口
     *
     * @param scanCodeQueryVo 仓储公共扫码接口
     * @return {@link RestResult }<{@link List }<{@link DeliveryReceiptGetVo }>>
     * @author lifuhao
     * @date 2024/07/22 08:54:06
     */
    @PostMapping("/publicScanningInterface")
    @Operation(summary = "仓储手持公共扫码接口")
    public RestResult<List<ShippingOrderDetailsViewDto>> publicScanningInterface(@RequestBody @Valid ScanCodeQueryVo scanCodeQueryVo) {
        //1、查询处理
        List<ShippingOrderDetailsViewDto> deliveryReceiptViewDtos = service.publicScanningInterface(scanCodeQueryVo);

        if (CollUtil.isEmpty(deliveryReceiptViewDtos)) {
            return RestResult.success(null);
        }
        return RestResult.success(deliveryReceiptViewDtos);
    }

    /**
     * 查询WMS收货单主表列表（不分页）
     *
     * @param queryDeliveryReceiptVo 查询WMS收货单主表vo
     * @return WMS收货单主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS收货单主表列表")
    public RestResult<List<DeliveryReceiptGetVo>> queryList(@RequestBody @Valid DeliveryReceiptQueryVo queryDeliveryReceiptVo) {

        //1、信息转换处理
        DeliveryReceiptQueryDto queryDeliveryReceiptDto = DeliveryReceiptMapper.INSTANCE.queryVo2Dto(queryDeliveryReceiptVo);

        //2、查询处理
        List<DeliveryReceipt> viewDtoList = biz.queryList(queryDeliveryReceiptDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DeliveryReceiptGetVo> getVoList = DeliveryReceiptMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS收货单主表详情
     *
     * @param id WMS收货单主表ID
     * @return WMS收货单主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS收货单主表ID查询WMS收货单主表详情")
    public RestResult<DeliveryReceiptGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        DeliveryReceipt viewDeliveryReceiptDto = biz.queryById(id);
        if (viewDeliveryReceiptDto == null) {
            return RestResult.success(null);
        }

        DeliveryReceiptGetVo getDeliveryReceiptVo = DeliveryReceiptMapper.INSTANCE.entity2Vo(viewDeliveryReceiptDto);
        return RestResult.success(getDeliveryReceiptVo);
    }


    /**
     * 导出收货单信息
     *
     * @param param 导出收货单信息vo
     */
    @PostMapping("/export")
    @Operation(summary = "导出收货单详情数据")
    public void export(@RequestBody @Valid  DeliveryReceiptQueryVo param, HttpServletResponse response) {
        service.export(DeliveryReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 确认收货按钮接口
     *
     * @param putDeliveryReceiptVo 当前收货单数据
     * @return 确认收货结果
     */
    @RepeatSubmit
    @PostMapping("/confirmReceipt")
    @Operation(summary = "确认收货按钮接口 ")
    public RestResult<String> confirmReceipt(@RequestBody @Valid DeliveryReceiptPutVo putDeliveryReceiptVo) {
        DeliveryReceiptModifyDto modifyDto = DeliveryReceiptMapper.INSTANCE.putVo2Dto(putDeliveryReceiptVo);
        return service.confirmReceipt(modifyDto) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 批量确认收货
     *
     * @param deliveryReceiptPutVos 当前收货单数据
     * @return 批量确认收货
     */
    @RepeatSubmit
    @PostMapping("/batchConfirmReceipt")
    @Operation(summary = "批量确认收货")
    public RestResult<String> batchConfirmReceipt(@RequestBody @Valid DeliveryReceiptPutVo deliveryReceiptPutVos) {
        DeliveryReceiptModifyDto modifyDtoList = DeliveryReceiptMapper.INSTANCE.putVo2Dto(deliveryReceiptPutVos);
        return  service.batchConfirmReceipt(modifyDtoList) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 手持批量确认收货
     *
     * @param deliveryReceiptPutVos 当前收货单数据
     * @return 手持批量确认收货
     */
    @RepeatSubmit
    @PostMapping("/handBatchConfirmReceipt")
    @Operation(summary = "手持批量确认收货")
    public RestResult<String> handBatchConfirmReceipt(@RequestBody @Valid List<DeliveryReceiptPutVo> deliveryReceiptPutVos) {
        List<DeliveryReceiptModifyDto> modifyDtoList = DeliveryReceiptMapper.INSTANCE.putVoList2DtoList(deliveryReceiptPutVos);
        return service.handBatchConfirmReceipt(modifyDtoList) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 手持批量确认收货二次提示信息接口
     *
     * @param deliveryReceiptPutVos 当前收货单数据
     * @return 手持批量确认收货
     */
    @RepeatSubmit
    @PostMapping("/handSecondaryConfirmation")
    @Operation(summary = "手持批量确认收货二次提示信息接口")
    public RestResult<ObjectNode> handSecondaryConfirmation(@RequestBody @Valid List<DeliveryReceiptPutVo> deliveryReceiptPutVos) {
        List<DeliveryReceiptModifyDto> modifyDtoList = DeliveryReceiptMapper.INSTANCE.putVoList2DtoList(deliveryReceiptPutVos);
        return service.handSecondaryConfirmation(modifyDtoList);
    }



    /**
     * 收货单取消按钮接口
     *
     * @param id 当前收货单id
     * @return 确认取消结果
     */
    @DeleteMapping("/cancelBtn/{id}")
    @Operation(summary = "收货单取消按钮接口")
    public RestResult<String> cancelBtn(@PathVariable String id) {
        return service.cancelBtn(id, LoginHelper.getUserId()) ? RestResult.success("操作成功") : RestResult.fail("操作失败");
    }

    /**
     * 收货统计查询 分页
     *
     * @param queryDeliveryReceiptVo 收货统计查询 分页
     * @return 收货统计查询 分页
     */
    @PostMapping("/receiptStatistics")
    @Operation(summary = "收货统计查询")
    public RestResult<List<DeliveryReceiptGetVo>> receiptStatistics(@RequestBody @Valid DeliveryReceiptQueryVo queryDeliveryReceiptVo) {

        //1、信息转换处理
        DeliveryReceiptQueryDto queryDeliveryReceiptDto = DeliveryReceiptMapper.INSTANCE.queryVo2Dto(queryDeliveryReceiptVo);

        //2、查询处理
        PageInfo<DeliveryReceiptViewDto> pageInfo = service.receiptStatistics(queryDeliveryReceiptDto);

        List<DeliveryReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeliveryReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        // 3.汇总当日产量数据
        BigDecimal deliverySum = getVoList.stream()
                .filter(DeliveryReceiptViewDto -> DeliveryReceiptViewDto.getDeliverySum() != null)
                .map(DeliveryReceiptGetVo::getDeliverySum)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        List<TotalVO> totalList = new ArrayList<>(1);
        totalList.add(TotalVO.builder()
                .title("收货数量合计")
                .number(String.valueOf(deliverySum))
                .build());

        // 4.返回查询数据
        return RestResult.success(getVoList, page, totalList);
    }


    /**
     * 收货统计导出信息
     *
     * @param param 收货统计导出信息vo
     */
    @PostMapping("/receiptExport")
    @Operation(summary = "收货统计导出信息")
    public void receiptExport(@RequestBody @Valid  DeliveryReceiptQueryVo param, HttpServletResponse response) {
        service.receiptExport(DeliveryReceiptMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 根据条件获取发货单栈板管理信息
     *
     * @param queryDeliveryReceiptVo 查询收货单
     * @return {@link RestResult }<{@link List }<{@link DeliveryReceiptGetVo }>>
     * @author lifuhao
     * @date 2024/12/18 10:27:10
     */
    @PostMapping("/queryListDeliveryPallet")
    @Operation(summary = "根据条件获取发货单栈板管理信息")
    public RestResult<List<DeliveryReceiptGetVo>> queryListDeliveryPallet(@RequestBody @Valid DeliveryReceiptQueryVo queryDeliveryReceiptVo) {

        //1、信息转换处理
        DeliveryReceiptQueryDto queryDeliveryReceiptDto = DeliveryReceiptMapper.INSTANCE.queryVo2Dto(queryDeliveryReceiptVo);

        //2、查询处理
        PageInfo<DeliveryReceiptViewDto> pageInfo = service.queryListDeliveryPallet(queryDeliveryReceiptDto);

        List<DeliveryReceiptGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DeliveryReceiptMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        // 4.返回查询数据
        return RestResult.success(getVoList, page);
    }


    /**
     * 根据条件获取发货单栈板管理信息
     *
     * @param queryDeliveryReceiptVo 查询收货单
     * @return {@link RestResult }<{@link List }<{@link DeliveryReceiptGetVo }>>
     * @author lifuhao
     * @date 2024/12/18 10:27:10
     */
    @PostMapping("/queryPalletDetail")
    @Operation(summary = "根据条件获取发货单栈板管理明细信息")
    public RestResult<List<ObjectNode>> queryPalletDetail(@RequestBody @Valid DeliveryReceiptQueryVo queryDeliveryReceiptVo) {

        //1、信息转换处理
        DeliveryReceiptQueryDto queryDeliveryReceiptDto = DeliveryReceiptMapper.INSTANCE.queryVo2Dto(queryDeliveryReceiptVo);
        // 2.返回查询数据
        return RestResult.success(service.queryPalletDetail(queryDeliveryReceiptDto));
    }


    /**
     * 根据发货单id查询缸号集合信息
     *
     * @param queryDeliveryReceiptVo 查询WMS收货单主表vo
     * @return WMS收货单主表列表
     */
    @PostMapping("/queryDeliveryDyelotList")
    @Operation(summary = "根据发货单id查询缸号集合信息")
    public RestResult<List<ObjectNode>> queryDeliveryDyelotList(@RequestBody @Valid DeliveryReceiptQueryVo queryDeliveryReceiptVo) {
        return RestResult.success(service.queryDeliveryDyelotList(queryDeliveryReceiptVo));
    }


    /**
     * 新增或编辑栈板分配信息
     * @param objectNodes 对象节点
     * @return {@link RestResult }<{@link List }<{@link ObjectNode }>>
     * @author lifuhao
     * @date 2024/12/18 16:45:13
     */
    @PostMapping("/addorUpdatePallet")
    @Operation(summary = "新增或编辑栈板分配信息")
    public RestResult<String> addorUpdatePallet(@RequestBody @Valid List<ObjectNode> objectNodes) {
        return RestResult.success(service.addorUpdatePallet(objectNodes)? "操作成功" : "操作失败");
    }
}
