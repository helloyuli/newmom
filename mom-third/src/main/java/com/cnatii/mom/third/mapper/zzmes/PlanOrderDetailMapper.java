package com.cnatii.mom.third.mapper.zzmes;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDetailDto;
import com.cnatii.mom.third.entity.zzmes.PlanOrderDetailEntity;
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
public interface PlanOrderDetailMapper {
    PlanOrderDetailMapper INSTANCE = Mappers.getMapper(PlanOrderDetailMapper.class);

    ThirdZZMesPlanOrderDetailDto entity2Dto(PlanOrderDetailEntity source);

    List<ThirdZZMesPlanOrderDetailDto> entityList2DtoList(List<PlanOrderDetailEntity> source);
}
