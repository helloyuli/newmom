package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptDetailViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.OutReceiptDetailBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.service.OutReceiptDetailService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 出库单明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@Service
public class OutReceiptDetailServiceImpl implements OutReceiptDetailService {

    @Resource
    private OutReceiptDetailBiz outReceiptDetailBiz;

    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;

    @Resource
    private DeliveryReceiptBiz deliveryReceiptBiz;


    /**
     * 查询出入库明细页
     *
     * @param queryOutReceiptDetailDto 查询出收据明细dto
     * @return {@link PageInfo }<{@link OutReceiptDetailViewDto }>
     * @author lifuhao
     * @date 2024/08/02 19:14:53
     */
    @Override
    public PageInfo<OutReceiptDetailViewDto> queryOutReceiptDetailPage(OutReceiptDetailQueryDto queryOutReceiptDetailDto) {
        PageInfo<OutReceiptDetailViewDto> outReceiptDetailViewDtoPageInfo = outReceiptDetailBiz.queryOutReceiptDetailPage(queryOutReceiptDetailDto);
        if (outReceiptDetailViewDtoPageInfo == null){
            return null;
        }
        List<OutReceiptDetailViewDto> outReceiptDetailViewDtos = outReceiptDetailViewDtoPageInfo.getList();
        List<String> shippingOrderDetailsIds = outReceiptDetailViewDtos.stream().map(OutReceiptDetailViewDto::getShippingOrderDetailsId).collect(Collectors.toList());

        List<DeliveryReceipt> deliveryReceipts = deliveryReceiptBiz.queryList(DeliveryReceiptQueryDto.builder().shippingOrderDetailsIdList(shippingOrderDetailsIds).build());
        Map<String, DeliveryReceipt> deliveryReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deliveryReceipts)){
            deliveryReceiptMap = deliveryReceipts.stream().collect(Collectors.toMap(DeliveryReceipt::getShippingOrderDetailsId, deliveryReceipt -> deliveryReceipt));
        }
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(ShippingOrderDetailsQueryDto.builder().idList(shippingOrderDetailsIds).build());
        Map<String, ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(shippingOrderDetailsViewDtos)){
            shippingOrderDetailsViewDtoMap = shippingOrderDetailsViewDtos.stream().collect(Collectors.toMap(ShippingOrderDetailsViewDto::getId, shippingOrderDetailsViewDto -> shippingOrderDetailsViewDto));
        }

        for (OutReceiptDetailViewDto outReceiptDetailViewDto : outReceiptDetailViewDtoPageInfo.getList()) {
            if (shippingOrderDetailsViewDtoMap.containsKey(outReceiptDetailViewDto.getShippingOrderDetailsId())){
                ShippingOrderDetailsViewDto shippingOrderDetailsViewDto = shippingOrderDetailsViewDtoMap.get(outReceiptDetailViewDto.getShippingOrderDetailsId());
                outReceiptDetailViewDto.setMaterialCode(shippingOrderDetailsViewDto.getMaterialCode());
                outReceiptDetailViewDto.setMaterialName(shippingOrderDetailsViewDto.getMaterialName());
                outReceiptDetailViewDto.setVolumeNumber(shippingOrderDetailsViewDto.getVolumeNumber());
            }
            if (deliveryReceiptMap.containsKey(outReceiptDetailViewDto.getShippingOrderDetailsId())){
                DeliveryReceipt deliveryReceipt = deliveryReceiptMap.get(outReceiptDetailViewDto.getShippingOrderDetailsId());
                outReceiptDetailViewDto.setRowNo(deliveryReceipt.getProcureBatchCode());
            }
        }


        return outReceiptDetailViewDtoPageInfo;
    }
}
