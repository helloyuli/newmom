package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapAddDto;
import com.cnatii.mom.common.system.dto.add.SystemFunctionMenuMapPostDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionMenuMapModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionMenuMapQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionMenuMapViewDto;
import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.cnatii.mom.system.vo.input.SystemFunctionMenuMapPostVo;
import com.cnatii.mom.system.vo.output.SystemFunctionMenuMapGetVo;
import com.cnatii.mom.system.vo.query.SystemFunctionMenuMapQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 功能菜单映射 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SystemFunctionMenuMapMapper {

    SystemFunctionMenuMapMapper INSTANCE = Mappers.getMapper(SystemFunctionMenuMapMapper.class);


    SystemFunctionMenuMapPostDto postVo2Dto(SystemFunctionMenuMapPostVo source);

    SystemFunctionMenuMapAddDto postDto2AddDto(SystemFunctionMenuMapPostDto source);

    SystemFunctionMenuMap addDto2Entity(SystemFunctionMenuMapAddDto source);
    SystemFunctionMenuMap viewDto2Entity(SystemFunctionMenuMapViewDto source);


    List<SystemFunctionMenuMap> addDtoList2Entity(List<SystemFunctionMenuMapAddDto> source);

    SystemFunctionMenuMap modifyDto2Entity(SystemFunctionMenuMapModifyDto source);

    SystemFunctionMenuMapQueryDto queryVo2Dto(SystemFunctionMenuMapQueryVo source);

    SystemFunctionMenuMapViewDto entity2ViewDto(SystemFunctionMenuMap source);

    List<SystemFunctionMenuMapViewDto> entityList2ViewDtoList(List<SystemFunctionMenuMap> source);

    SystemFunctionMenuMapGetVo entity2Vo(SystemFunctionMenuMap source);

    List<SystemFunctionMenuMapGetVo> entityList2VoList(List<SystemFunctionMenuMap> source);

    SystemFunctionMenuMapGetVo viewDto2Vo(SystemFunctionMenuMapViewDto source);

    List<SystemFunctionMenuMapGetVo> viewDtoList2Vo(List<SystemFunctionMenuMapViewDto> source);

    PageInfo<SystemFunctionMenuMapViewDto> entityPage2ViewPage(PageInfo<SystemFunctionMenuMap> source);
}
