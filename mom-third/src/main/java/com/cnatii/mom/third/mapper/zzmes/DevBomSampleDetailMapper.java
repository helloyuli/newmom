package com.cnatii.mom.third.mapper.zzmes;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomSampleDetailDto;
import com.cnatii.mom.third.entity.zzmes.DevBomSampleDetailEntity;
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
public interface DevBomSampleDetailMapper {
    DevBomSampleDetailMapper INSTANCE = Mappers.getMapper(DevBomSampleDetailMapper.class);

    ThirdZZMesDevBomSampleDetailDto entity2Dto(DevBomSampleDetailEntity source);

    List<ThirdZZMesDevBomSampleDetailDto> entityList2DtoList(List<DevBomSampleDetailEntity> source);
}
