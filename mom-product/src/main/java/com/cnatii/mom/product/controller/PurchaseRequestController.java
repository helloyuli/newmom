package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.product.RequestTypeEnum;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.biz.PurchaseRequestBiz;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseRequestModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.entity.PurchaseRequest;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PurchaseOrderDetailMapper;
import com.cnatii.mom.product.mapper.PurchaseRequestMapper;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.cnatii.mom.product.service.PurchaseRequestService;
import com.cnatii.mom.product.vo.input.PurchaseRequestPostVo;
import com.cnatii.mom.product.vo.input.PurchaseRequestPutVo;
import com.cnatii.mom.product.vo.output.PurchaseOrderDetailGetVo;
import com.cnatii.mom.product.vo.output.PurchaseRequestGetVo;
import com.cnatii.mom.product.vo.query.PurchaseRequestQueryVo;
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
 * 采购申请 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/purchase-request")
@Tag(name = "采购申请")
public class PurchaseRequestController {

    private final PurchaseRequestBiz biz;
    private final PurchaseRequestService service;
    private final PurchaseOrderDetailService purchaseOrderDetailService;

    @Autowired(required = false)
    public PurchaseRequestController(PurchaseRequestBiz biz, PurchaseRequestService service, PurchaseOrderDetailService purchaseOrderDetailService) {
        this.biz = biz;
        this.service = service;
        this.purchaseOrderDetailService = purchaseOrderDetailService;
    }


    /**
     * 生成采购申请
     *
     * @param postPurchaseRequestVo 生成采购申请vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增采购申请")
    public RestResult<String> add(@RequestBody @Valid PurchaseRequestPostVo postPurchaseRequestVo) {

        // 1、新增处理
        PurchaseRequestAddDto addDto = PurchaseRequestMapper.INSTANCE.postVo2Dto(postPurchaseRequestVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新采购申请
     *
     * @param putPurchaseRequestVo 更新采购申请vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新采购申请")
    public RestResult<String> update(@RequestBody @Valid PurchaseRequestPutVo putPurchaseRequestVo) {

        // 1、更新处理
        PurchaseRequestModifyDto modifyDto = PurchaseRequestMapper.INSTANCE.putVo2Dto(putPurchaseRequestVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除采购申请
     *
     * @param id 采购申请Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除采购申请")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询采购申请列表
     *
     * @param queryPurchaseRequestVo 查询采购申请vo
     * @return 采购申请列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询采购申请列表")
    public RestResult<List<PurchaseRequestGetVo>> queryPage(@RequestBody @Valid PurchaseRequestQueryVo queryPurchaseRequestVo) {

        //1、信息转换处理
        PurchaseRequestQueryDto queryPurchaseRequestDto = PurchaseRequestMapper.INSTANCE.queryVo2Dto(queryPurchaseRequestVo);

        //2、查询处理
        queryPurchaseRequestDto.setRequestType(RequestTypeEnum.NORMAL.getCode());
        PageInfo<PurchaseRequestViewDto> pageInfo = service.queryPurchaseRequestPage(queryPurchaseRequestDto);

        List<PurchaseRequestGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PurchaseRequestMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询采购申请列表（不分页）
     *
     * @param queryPurchaseRequestVo 查询采购申请vo
     * @return 采购申请列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询采购申请列表")
    public RestResult<List<PurchaseRequestGetVo>> queryList(@RequestBody @Valid PurchaseRequestQueryVo queryPurchaseRequestVo) {

        //1、信息转换处理
        PurchaseRequestQueryDto queryPurchaseRequestDto = PurchaseRequestMapper.INSTANCE.queryVo2Dto(queryPurchaseRequestVo);

        //2、查询处理
        List<PurchaseRequest> viewDtoList = biz.queryList(queryPurchaseRequestDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PurchaseRequestGetVo> getVoList = PurchaseRequestMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询采购申请详情
     *
     * @param id 采购申请ID
     * @return 采购申请信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据采购申请ID查询采购申请详情")
    public RestResult<List<PurchaseOrderDetailGetVo>> queryById(@PathVariable String id) {

        //TODO 1、查询处理
        List<PurchaseOrderDetailViewDto> purchaseOrderDetailViewDtos = purchaseOrderDetailService
                .queryList(PurchaseOrderDetailQueryDto.builder().eqRequestOrderId(id).build());
        if (CollUtil.isEmpty(purchaseOrderDetailViewDtos)) {
            return RestResult.success(null);
        }

        List<PurchaseOrderDetailGetVo> getVoList = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2Vo(purchaseOrderDetailViewDtos);
        return RestResult.success(getVoList);
    }


    /**
     * 采购申请通过
     *
     * @param putPurchaseRequestVo 采购申请通过vo
     * @return 采购申请通过
     */
    @PutMapping("/pass")
    @Operation(summary = "采购申请通过")
    public RestResult<String> pass(@RequestBody @Valid PurchaseRequestPutVo putPurchaseRequestVo) {
        PurchaseRequestModifyDto modifyDto = PurchaseRequestMapper.INSTANCE.putVo2Dto(putPurchaseRequestVo);
        return service.pass(modifyDto) ? RestResult.success("审批完成") : RestResult.fail("审批失败");
    }

    /**
     * 批量采购申请通过
     *
     * @param putPurchaseRequestVo 批量采购申请通过vo
     * @return 批量采购申请通过
     */
    @PostMapping("/batchPass")
    @Operation(summary = "批量采购申请通过")
    public RestResult<String> batchPass(@RequestBody @Valid PurchaseRequestPutVo putPurchaseRequestVo) {
        PurchaseRequestModifyDto modifyDto = PurchaseRequestMapper.INSTANCE.putVo2Dto(putPurchaseRequestVo);
        return service.batchPass(modifyDto) ? RestResult.success("审批完成") : RestResult.fail("审批失败");
    }

    /**
     * 采购申请驳回
     *
     * @param putPurchaseRequestVo 采购申请驳回vo
     * @return 采购申请驳回
     */
    @PutMapping("/reject")
    @Operation(summary = "采购申请驳回")
    public RestResult<String> reject(@RequestBody @Valid PurchaseRequestPutVo putPurchaseRequestVo) {
        PurchaseRequestModifyDto modifyDto = PurchaseRequestMapper.INSTANCE.putVo2Dto(putPurchaseRequestVo);
        return  service.reject(modifyDto) ? RestResult.success("审批完成") : RestResult.fail("审批失败");
    }

    /**
     * 批量采购申请驳回
     *
     * @param putPurchaseRequestVo 采购申请驳回vo
     * @return 采购申请驳回
     */
    @PostMapping("/batchReject")
    @Operation(summary = "批量采购申请驳回")
    public RestResult<String> batchReject(@RequestBody @Valid  PurchaseRequestPutVo putPurchaseRequestVo) {
        PurchaseRequestModifyDto modifyDto = PurchaseRequestMapper.INSTANCE.putVo2Dto(putPurchaseRequestVo);
        return service.batchReject(modifyDto) ? RestResult.success("审批完成") : RestResult.fail("审批失败");
    }

    /**
     * 采购申请通过
     *
     * @param putPurchaseRequestVo 采购申请通过vo
     * @return 采购申请通过
     */
    @PostMapping("/cancel")
    @Operation(summary = "采购申请取消")
    public RestResult<String> cancel(@RequestBody @Valid PurchaseRequestPutVo putPurchaseRequestVo) {
        PurchaseRequestModifyDto modifyDto = PurchaseRequestMapper.INSTANCE.putVo2Dto(putPurchaseRequestVo);
        return service.cancel(modifyDto) ? RestResult.success("取消成功") : RestResult.fail("取消失败");
    }

}
