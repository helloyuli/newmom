package com.cnatii.mom.third.mapper.zzmes;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomItemDto;
import com.cnatii.mom.third.entity.zzmes.DevBomItemEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DevBomItemMapper {
    DevBomItemMapper INSTANCE = Mappers.getMapper(DevBomItemMapper.class);

    ThirdZZMesDevBomItemDto entity2Dto(DevBomItemEntity source);

    List<ThirdZZMesDevBomItemDto> entityList2DtoList(List<DevBomItemEntity> source);
}
