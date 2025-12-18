package com.cnatii.mom.third.mapper;

import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.third.vo.output.PubApiPurchaseOrderGetVo;
import com.cnatii.mom.third.vo.query.PubApiPurchaseOrderDetailQueryVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 公共API采购订单类型转换
 *
 * @author WangY
 * @date 2025/01/14
 */
@Mapper
public interface PubApiPurchaseOrderMapper {
    PubApiPurchaseOrderMapper INSTANCE = Mappers.getMapper(PubApiPurchaseOrderMapper.class);


    PurchaseOrderDetailQueryDto pubApiQueryVo2Dto(PubApiPurchaseOrderDetailQueryVo source);


    List<PubApiPurchaseOrderGetVo> detailDtoList2PubApiVoList (List<PurchaseOrderDetailViewDto> source);
}
