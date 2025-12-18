package com.cnatii.mom.third.mapper.zzmes;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderSizeDetailDto;
import com.cnatii.mom.third.entity.zzmes.PlanOrderSizeDetailEntity;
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
public interface PlanOrderSizeDetailMapper {
    PlanOrderSizeDetailMapper INSTANCE = Mappers.getMapper(PlanOrderSizeDetailMapper.class);

    ThirdZZMesPlanOrderSizeDetailDto entity2Dto(PlanOrderSizeDetailEntity source);

    List<ThirdZZMesPlanOrderSizeDetailDto> entityList2DtoList(List<PlanOrderSizeDetailEntity> source);

}
