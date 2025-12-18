package com.cnatii.mom.third.mapper.zzmes;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDto;
import com.cnatii.mom.third.entity.zzmes.PlanOrderEntity;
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
public interface PlanOrderMapper {
    PlanOrderMapper INSTANCE = Mappers.getMapper(PlanOrderMapper.class);

    ThirdZZMesPlanOrderDto entity2Dto(PlanOrderEntity source);

    List<ThirdZZMesPlanOrderDto> entityList2DtoList(List<PlanOrderEntity> source);
}
