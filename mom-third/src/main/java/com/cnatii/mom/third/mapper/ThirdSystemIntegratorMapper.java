package com.cnatii.mom.third.mapper;

import com.cnatii.mom.third.dto.add.ThirdSystemIntegratorAddDto;
import com.cnatii.mom.third.dto.modify.ThirdSystemIntegratorModifyDto;
import com.cnatii.mom.third.dto.query.ThirdSystemIntegratorQueryDto;
import com.cnatii.mom.third.dto.view.ThirdAppinfoViewDto;
import com.cnatii.mom.third.entity.ThirdSystemIntegrator;
import com.cnatii.mom.third.vo.input.ThirdSystemIntegratorPostVo;
import com.cnatii.mom.third.vo.input.ThirdSystemIntegratorPutVo;
import com.cnatii.mom.third.vo.output.ThirdSystemIntegratorGetVo;
import com.cnatii.mom.third.vo.query.ThirdSystemIntegratorQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 三方接口应用信息 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ThirdSystemIntegratorMapper {

    ThirdSystemIntegratorMapper INSTANCE = Mappers.getMapper(ThirdSystemIntegratorMapper.class);

    ThirdSystemIntegratorAddDto postVo2Dto(ThirdSystemIntegratorPostVo source);

    ThirdSystemIntegrator addDto2Entity(ThirdSystemIntegratorAddDto source);

    List<ThirdSystemIntegrator> addDtoList2Entity(List<ThirdSystemIntegratorAddDto> source);

    ThirdSystemIntegratorModifyDto putVo2Dto(ThirdSystemIntegratorPutVo source);

    ThirdSystemIntegrator modifyDto2Entity(ThirdSystemIntegratorModifyDto source);

    ThirdSystemIntegratorQueryDto queryVo2Dto(ThirdSystemIntegratorQueryVo source);

    ThirdAppinfoViewDto entity2ViewDto(ThirdSystemIntegrator source);

    List<ThirdAppinfoViewDto> entityList2ViewDtoList(List<ThirdSystemIntegrator> source);

    ThirdSystemIntegratorGetVo entity2Vo(ThirdSystemIntegrator source);

    List<ThirdSystemIntegratorGetVo> entityList2VoList(List<ThirdSystemIntegrator> source);

    ThirdSystemIntegratorGetVo viewDto2Vo(ThirdAppinfoViewDto source);

    List<ThirdSystemIntegratorGetVo> viewDtoList2Vo(List<ThirdAppinfoViewDto> source);

    PageInfo<ThirdAppinfoViewDto> entityPage2ViewPage(PageInfo<ThirdSystemIntegrator> source);
}
