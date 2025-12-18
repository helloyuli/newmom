package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.crop.vo.output.FabricPickingDetailItemGetVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 发货单明细 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FabricPickingDetailItemMapper {

    FabricPickingDetailItemMapper INSTANCE = Mappers.getMapper(FabricPickingDetailItemMapper.class);


    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemGetVo }
     */
    FabricPickingDetailItemGetVo viewDto2Vo(FabricPickingDetailItemViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailItemGetVo }>
     */
    List<FabricPickingDetailItemGetVo> viewDtoList2Vo(List<FabricPickingDetailItemViewDto> source);

}
