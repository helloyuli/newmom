package com.cnatii.mom.third.mapper;

import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.third.vo.input.PubApiShippingOrderDetailPostVo;
import com.cnatii.mom.third.vo.input.PubApiSupplierQrcodePostVo;
import com.cnatii.mom.third.vo.output.PubApiShippingOrderDetailGetVo;
import com.cnatii.mom.third.vo.query.PubApiShippingOrderDetailQueryVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 公共API发货明细类型转换
 *
 * @author WangY
 * @date 2025/01/13
 */
@Mapper
public interface PubApiShippingOrderDetailMapper {
    PubApiShippingOrderDetailMapper INSTANCE = Mappers.getMapper(PubApiShippingOrderDetailMapper.class);

    List<ShippingOrderDetailsAddDto> pubApiPostList2DtoList(List<PubApiShippingOrderDetailPostVo> postList);

    List<ShippingOrderDetailsAddDto> pubApiQrCodePostList2DtoList(List<PubApiSupplierQrcodePostVo> postList);

    ShippingOrderDetailsQueryDto pubApiQueryVo2Dto(PubApiShippingOrderDetailQueryVo queryVo);

    List<PubApiShippingOrderDetailGetVo> dtoList2PubApiGetList(List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos);
}
