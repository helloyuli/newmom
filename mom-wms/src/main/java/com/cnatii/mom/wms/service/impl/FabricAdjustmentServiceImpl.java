package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.product.client.OrderClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.wms.dto.add.FabricAdjustmentAddDto;
import com.cnatii.mom.common.wms.dto.add.StockDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockDetailsReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.wms.biz.FabricAdjustmentBiz;
import com.cnatii.mom.wms.biz.StockDetailsReceiptBiz;
import com.cnatii.mom.wms.biz.StockReceiptBiz;
import com.cnatii.mom.wms.entity.FabricAdjustment;
import com.cnatii.mom.wms.entity.StockDetailsReceipt;
import com.cnatii.mom.wms.entity.StockReceipt;
import com.cnatii.mom.wms.service.FabricAdjustmentService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 面料调整单 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Service
@RequiredArgsConstructor
public class FabricAdjustmentServiceImpl implements FabricAdjustmentService {

    private final StockDetailsReceiptBiz stockDetailsReceiptBiz;
    private final StockReceiptBiz stockReceiptBiz;
    private final FabricAdjustmentBiz biz;
    @Resource
    private final ProductModelClient productModelClient;
    @Resource
    private final OrderClient orderClient;

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/14 11:07:45
     */
    @Override
    public Boolean add(FabricAdjustmentAddDto addDto) {

        if (CollUtil.isEmpty(addDto.getStockDetailsReceiptGetVos())){
            throw new ServiceException("请选择需要调整面料信息");
        }
        // 查询所有面料调整单
        List<FabricAdjustment> fabricAdjustments = biz.queryList(FabricAdjustmentQueryDto.builder().build());

        List<OrderViewDto> orderViewDtos = orderClient.queryList(OrderQueryDto.builder().id(addDto.getTransferModelCode()).build());
        ModelViewDto modelViewDto = null;
        if (CollUtil.isNotEmpty(orderViewDtos)){
            modelViewDto = productModelClient.queryById(orderViewDtos.get(0).getStyleId());
        }

        List<FabricAdjustmentAddDto> fabricAdjustmentAddDtos = new ArrayList<>();

        // 查询面料库存明细
        List<String> stockDetailsReceiptGetVoIds = addDto.getStockDetailsReceiptGetVos().stream().map(StockDetailsReceiptAddDto::getId).distinct().toList();
        // 查询面料库存主表
        List<String> stockReceiptIds = addDto.getStockDetailsReceiptGetVos().stream().map(StockDetailsReceiptAddDto::getStockReceiptId).distinct().toList();

        List<StockDetailsReceipt> stockDetailsReceipts = stockDetailsReceiptBiz.queryList(StockDetailsReceiptQueryDto.builder().idList(stockDetailsReceiptGetVoIds).build());
        List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().idList(stockReceiptIds).build());

        Map<String, StockReceipt> stockReceiptMap = new HashMap<>(stockReceipts.size());
        if (CollUtil.isNotEmpty(stockReceipts)){
            stockReceiptMap = stockReceipts.stream().collect(Collectors.toMap(StockReceipt::getId, Function.identity()));
        }

        // 调整单号有序生成
        int i = fabricAdjustments.size();

        // 循环添加面料调整单
        for (StockDetailsReceipt stockDetailsReceipt : stockDetailsReceipts) {
            if (stockReceiptMap.containsKey(stockDetailsReceipt.getStockReceiptId())){
                StockReceipt stockReceipt = stockReceiptMap.get(stockDetailsReceipt.getStockReceiptId());
                FabricAdjustmentAddDto s = new FabricAdjustmentAddDto();
                s.setTenantId(TenantEnum.CHANGTING.getCode());
                s.setAdjustNumber("T"+String.format("%06d", i));
                s.setMaterialCode(stockReceipt.getMaterialCode());
                s.setMaterialName(stockReceipt.getMaterialName());
                s.setColor(stockReceipt.getColor());
                s.setMaterialType(stockReceipt.getMaterialType());
                s.setCustomer(stockReceipt.getCustomer());
                s.setDeliveryDyelot(stockReceipt.getDeliveryDyelot());
                s.setVolumeNumber(stockDetailsReceipt.getVolumeNumber());
                if (modelViewDto != null){
                    s.setNewModelCode(modelViewDto.getModelCode());
                }
                s.setOldModelCode(stockReceipt.getModelCode());
                i++;
                fabricAdjustmentAddDtos.add(s);
            }
        }

        if (CollUtil.isNotEmpty(fabricAdjustmentAddDtos)){
            biz.batchAdd(fabricAdjustmentAddDtos);
        }
        return Boolean.TRUE;
    }
}
