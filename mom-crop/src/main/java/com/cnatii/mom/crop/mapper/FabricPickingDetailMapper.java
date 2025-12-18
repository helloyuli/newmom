package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.crop.vo.output.FabricPickingDetailGetVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @Description
 * @Author fyname
 * @Date 2023-10-14 14:42
 * @Version 1.0
 */

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FabricPickingDetailMapper {
    FabricPickingDetailMapper INSTANCE = Mappers.getMapper(FabricPickingDetailMapper.class);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingDetailGetVo }
     */
    FabricPickingDetailGetVo view2get(FabricPickingDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailGetVo }>
     */
    List<FabricPickingDetailGetVo> view2get(List<FabricPickingDetailViewDto> source);

}
