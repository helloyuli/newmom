package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.DevelopProblemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemViewDto;
import com.cnatii.mom.pdm.entity.DevelopProblem;
import com.cnatii.mom.pdm.vo.input.DevelopProblemPostVo;
import com.cnatii.mom.pdm.vo.input.DevelopProblemPutVo;
import com.cnatii.mom.pdm.vo.output.DevelopProblemGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopProblemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发问题汇总主表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DevelopProblemMapper {

    DevelopProblemMapper INSTANCE = Mappers.getMapper(DevelopProblemMapper.class);

    DevelopProblemAddDto postVo2Dto(DevelopProblemPostVo source);

    DevelopProblem addDto2Entity(DevelopProblemAddDto source);

    List<DevelopProblem> addDtoList2Entity(List<DevelopProblemAddDto> source);

    DevelopProblemModifyDto putVo2Dto(DevelopProblemPutVo source);

    DevelopProblem modifyDto2Entity(DevelopProblemModifyDto source);

    DevelopProblemQueryDto queryVo2Dto(DevelopProblemQueryVo source);

    DevelopProblemViewDto entity2ViewDto(DevelopProblem source);

    List<DevelopProblemViewDto> entityList2ViewDtoList(List<DevelopProblem> source);

    DevelopProblemGetVo entity2Vo(DevelopProblem source);

    List<DevelopProblemGetVo> entityList2VoList(List<DevelopProblem> source);

    DevelopProblemGetVo viewDto2Vo(DevelopProblemViewDto source);

    List<DevelopProblemGetVo> viewDtoList2Vo(List<DevelopProblemViewDto> source);

    PageInfo<DevelopProblemViewDto> entityPage2ViewPage(PageInfo<DevelopProblem> source);
}
