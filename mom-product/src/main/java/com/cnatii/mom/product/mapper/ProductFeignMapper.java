package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.view.*;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 生产服务Feign接口类型转换
 *
 * @author WangY
 * @date 2025/03/17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductFeignMapper {

    ProductFeignMapper INSTANCE = Mappers.getMapper(ProductFeignMapper.class);

    ModelDetailSizeAddDto view2AddDto(ModelDetailSizeViewDto source);

    ModelSizeGroupAddDto sizeGroupView2AddDto(ModelSizeGroupViewDto source);

    List<ModelSizeGroupDetailAddDto> sizeGroupDetailView2AddDto(List<ModelSizeGroupDetailViewDto> source);

    ModelPrintEmbroideryAddDto printEmbroideryView2Dto(ModelPrintEmbroideryViewDto source);

    ModelPlushFillingAddDto plushFillingView2Dto(ModelPlushFillingViewDto source);

    ModelNodeExplainAddDto nodeExplainView2Dto(ModelNodeExplainViewDto source);
}
