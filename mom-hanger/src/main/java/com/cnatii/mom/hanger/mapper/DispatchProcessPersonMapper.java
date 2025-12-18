package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.DispatchProcessPersonAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessPersonModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessPersonQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPersonPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPersonPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchProcessPersonGetVo;
import com.cnatii.mom.hanger.vo.query.DispatchProcessPersonQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 派工工序员工表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DispatchProcessPersonMapper {

    DispatchProcessPersonMapper INSTANCE = Mappers.getMapper(DispatchProcessPersonMapper.class);

    DispatchProcessPersonAddDto postVo2Dto(DispatchProcessPersonPostVo source);

    DispatchProcessPerson addDto2Entity(DispatchProcessPersonAddDto source);

    List<DispatchProcessPerson> addDtoList2Entity(List<DispatchProcessPersonAddDto> source);

    DispatchProcessPersonModifyDto putVo2Dto(DispatchProcessPersonPutVo source);

    DispatchProcessPerson modifyDto2Entity(DispatchProcessPersonModifyDto source);

    DispatchProcessPersonQueryDto queryVo2Dto(DispatchProcessPersonQueryVo source);

    DispatchProcessPersonViewDto entity2ViewDto(DispatchProcessPerson source);

    List<DispatchProcessPersonViewDto> entityList2ViewDtoList(List<DispatchProcessPerson> source);

    DispatchProcessPersonGetVo entity2Vo(DispatchProcessPerson source);

    List<DispatchProcessPersonGetVo> entityList2VoList(List<DispatchProcessPerson> source);

    DispatchProcessPersonGetVo viewDto2Vo(DispatchProcessPersonViewDto source);

    List<DispatchProcessPersonGetVo> viewDtoList2Vo(List<DispatchProcessPersonViewDto> source);

    PageInfo<DispatchProcessPersonViewDto> entityPage2ViewPage(PageInfo<DispatchProcessPerson> source);
}
