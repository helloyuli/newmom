package com.cnatii.mom.third.mapper.zzmes;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomItemColorDto;
import com.cnatii.mom.third.entity.zzmes.DevBomItemColorEntity;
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
public interface DevBomItemColorMapper {
    DevBomItemColorMapper INSTANCE = Mappers.getMapper(DevBomItemColorMapper.class);

    ThirdZZMesDevBomItemColorDto entity2Dto(DevBomItemColorEntity source);

    List<ThirdZZMesDevBomItemColorDto> entityList2DtoList(List<DevBomItemColorEntity> source);
}
