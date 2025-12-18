package com.cnatii.mom.product.controller.pubWeb;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.PurchaseOrderDetailMapper;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import com.cnatii.mom.product.vo.output.PurchaseOrderDetailGetVo;
import com.cnatii.mom.product.vo.query.PurchaseOrderDetailQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 对外供应商采购订单明细管理 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-21
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_WEB_ROUTE + "/PurchaseOrderDetail")
@Tag(name = "对外供应商采购订单明细管理")
public class PubWebPurchaseOrderDetailController {
    @Resource
    private PurchaseOrderDetailService purchaseOrderDetailService;

    /**
     * 对外供应商采购订单查询 分页
     *
     * @param queryPurchaseOrderDetailVo 对外供应商采购订单查询
     * @return 对外供应商采购订单查询
     */
    @PostMapping("/page")
    @Operation(summary = "对外供应商采购订单查询")
    public RestResult<List<PurchaseOrderDetailGetVo>> queryPage(@RequestBody @Valid PurchaseOrderDetailQueryVo queryPurchaseOrderDetailVo) {

        //1、信息转换处理
        PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryPurchaseOrderDetailVo);
        //2、查询处理
        PageInfo<PurchaseOrderDetailViewDto> pageInfo = purchaseOrderDetailService.queryOutPurchaseOrderDetailPage(queryPurchaseOrderDetailDto);

        List<PurchaseOrderDetailGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PurchaseOrderDetailMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 订单查询导出excel
     *
     * @param queryVo  查询vo
     * @param response 回答
     * @author lifuhao
     * @date 2024/05/18 10:15:59
     */
    @PostMapping("/orderInquiryExportExcel")
    @Operation(summary = "订单详情导出表格")
    public void orderInquiryExportExcel(@RequestBody PurchaseOrderDetailQueryVo queryVo, HttpServletResponse response) {
        PurchaseOrderDetailQueryDto purchaseOrderDetailQueryDto = PurchaseOrderDetailMapper.INSTANCE.queryVo2Dto(queryVo);
        purchaseOrderDetailService.orderInquiryExportExcel(purchaseOrderDetailQueryDto, response);
    }
}
