package com.cnatii.mom.resource.es.mapper;

import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import com.cnatii.mom.resource.es.entity.ThirdApiLog;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


/**
 * @author liyang
 */
@Mapper
public interface ThirdApiLogMapper {

    ThirdApiLogMapper INSTANCE = Mappers.getMapper(ThirdApiLogMapper.class);

    ThirdApiLog addDto2Entity(ThirdApiLogAddDto addDto);


}


