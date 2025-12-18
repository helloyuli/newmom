package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.product.CommonRate;
import com.cnatii.mom.common.product.dto.modify.PurchaseDetailRateModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseDetailRateQueryDto;
import com.cnatii.mom.product.biz.PurchaseDetailRateBiz;
import com.cnatii.mom.product.entity.PurchaseDetailRate;
import com.cnatii.mom.product.mapper.PurchaseDetailRateMapper;
import com.cnatii.mom.product.service.PurchaseDetailRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


/**
 * <p>
 * 采购订单详情料率表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@Service
@RequiredArgsConstructor
public class PurchaseDetailRateServiceImpl implements PurchaseDetailRateService {

    private final PurchaseDetailRateBiz biz;

    /**
     * 查询删除列表
     *
     * @param queryPurchaseDetailRateDto 查询采购明细费率dto
     * @return {@link List }<{@link PurchaseDetailRate }>
     * @author lifuhao
     * @date 2024/09/18 14:51:46
     */
    @Override
    public List<PurchaseDetailRate> queryDeleteList(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto) {

        List<PurchaseDetailRate> purchaseDetailRateList = biz.queryList(queryPurchaseDetailRateDto.setDelFlag(false));
        if (CollUtil.isEmpty(purchaseDetailRateList)){
            return new ArrayList<>();
        }
        List<PurchaseDetailRate> purchaseDetailRates = purchaseDetailRateList.stream().filter(s -> !CommonRate.SYSTEM.getCode().equals(s.getPassRateCode())).collect(Collectors.toMap(
                PurchaseDetailRate::getPassRateCode, s -> s, (existing, replacement) -> existing)).values().stream().toList();

        return purchaseDetailRates;
    }

    /**
     * 删除
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/18 14:51:44
     */
    @Override
    public Boolean delete(PurchaseDetailRateModifyDto modifyDto) {

        List<PurchaseDetailRate> purchaseDetailRateList = biz.queryList(PurchaseDetailRateQueryDto.builder().procurementOrderIdList(modifyDto.getProcurementOrderIdList())
                .passRateName(modifyDto.getPassRateName()).build());
        if (CollUtil.isEmpty(purchaseDetailRateList)){
            return Boolean.FALSE;
        }
        biz.deleteBatch(purchaseDetailRateList.stream().map(PurchaseDetailRate::getId).collect(Collectors.toList()));
        return Boolean.TRUE;
    }
}
