package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.InterfaceTabulationAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.cnatii.mom.system.entity.InterfaceTabulation;
import com.cnatii.mom.system.vo.input.InterfaceTabulationPostVo;
import com.cnatii.mom.system.vo.input.InterfaceTabulationPutVo;
import com.cnatii.mom.system.vo.output.InterfaceTabulationGetVo;
import com.cnatii.mom.system.vo.query.InterfaceTabulationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 接口列表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InterfaceTabulationMapper {

    InterfaceTabulationMapper INSTANCE = Mappers.getMapper(InterfaceTabulationMapper.class);

    InterfaceTabulationAddDto postVo2Dto(InterfaceTabulationPostVo source);

    InterfaceTabulation addDto2Entity(InterfaceTabulationAddDto source);

    List<InterfaceTabulation> addDtoList2Entity(List<InterfaceTabulationAddDto> source);

    InterfaceTabulationModifyDto putVo2Dto(InterfaceTabulationPutVo source);

    InterfaceTabulation modifyDto2Entity(InterfaceTabulationModifyDto source);

    InterfaceTabulationQueryDto queryVo2Dto(InterfaceTabulationQueryVo source);

    InterfaceTabulationViewDto entity2ViewDto(InterfaceTabulation source);

    List<InterfaceTabulationViewDto> entityList2ViewDtoList(List<InterfaceTabulation> source);

    InterfaceTabulationGetVo entity2Vo(InterfaceTabulation source);

    List<InterfaceTabulationGetVo> entityList2VoList(List<InterfaceTabulation> source);

    InterfaceTabulationGetVo viewDto2Vo(InterfaceTabulationViewDto source);

    List<InterfaceTabulationGetVo> viewDtoList2Vo(List<InterfaceTabulationViewDto> source);

    PageInfo<InterfaceTabulationViewDto> entityPage2ViewPage(PageInfo<InterfaceTabulation> source);
}
