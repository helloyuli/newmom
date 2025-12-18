package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.SystemFunctionAddDto;
import com.cnatii.mom.common.system.dto.modify.SystemFunctionModifyDto;
import com.cnatii.mom.common.system.dto.query.SystemFunctionQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemFunctionViewDto;
import com.cnatii.mom.system.entity.SystemFunction;
import com.cnatii.mom.system.vo.input.SystemFunctionPostVo;
import com.cnatii.mom.system.vo.input.SystemFunctionPutVo;
import com.cnatii.mom.system.vo.input.poi.EasyPoiSystemFunctionVo;
import com.cnatii.mom.system.vo.output.SystemFunctionGetVo;
import com.cnatii.mom.system.vo.query.SystemFunctionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SystemFunctionMapper {

    SystemFunctionMapper INSTANCE = Mappers.getMapper(SystemFunctionMapper.class);

    SystemFunctionAddDto postVo2Dto(SystemFunctionPostVo source);

    SystemFunction addDto2Entity(SystemFunctionAddDto source);

    List<SystemFunction> addDtoList2Entity(List<SystemFunctionAddDto> source);

    SystemFunctionModifyDto putVo2Dto(SystemFunctionPutVo source);

    SystemFunction modifyDto2Entity(SystemFunctionModifyDto source);

    SystemFunctionQueryDto queryVo2Dto(SystemFunctionQueryVo source);

    SystemFunctionViewDto entity2ViewDto(SystemFunction source);

    List<SystemFunctionViewDto> entityList2ViewDtoList(List<SystemFunction> source);

    SystemFunctionGetVo entity2Vo(SystemFunction source);

    List<SystemFunctionGetVo> entityList2VoList(List<SystemFunction> source);

    SystemFunctionGetVo viewDto2Vo(SystemFunctionViewDto source);
    SystemFunction viewDto2Entity(SystemFunctionViewDto source);

    List<SystemFunctionGetVo> viewDtoList2Vo(List<SystemFunctionViewDto> source);

    PageInfo<SystemFunctionViewDto> entityPage2ViewPage(PageInfo<SystemFunction> source);

    List<SystemFunctionAddDto> easypoiList2AddDtoList(List<EasyPoiSystemFunctionVo> source);

    SystemFunction easypoi2entity(EasyPoiSystemFunctionVo source);
}
