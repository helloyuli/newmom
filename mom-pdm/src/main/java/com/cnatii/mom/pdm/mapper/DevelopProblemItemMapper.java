package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.DevelopProblemItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemItemViewDto;
import com.cnatii.mom.pdm.entity.DevelopProblemItem;
import com.cnatii.mom.pdm.vo.input.DevelopProblemItemPostVo;
import com.cnatii.mom.pdm.vo.input.DevelopProblemItemPutVo;
import com.cnatii.mom.pdm.vo.output.DevelopProblemItemGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopProblemItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发问题汇总明细表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DevelopProblemItemMapper {

    DevelopProblemItemMapper INSTANCE = Mappers.getMapper(DevelopProblemItemMapper.class);

    DevelopProblemItemAddDto postVo2Dto(DevelopProblemItemPostVo source);

    DevelopProblemItem addDto2Entity(DevelopProblemItemAddDto source);

    List<DevelopProblemItem> addDtoList2Entity(List<DevelopProblemItemAddDto> source);

    DevelopProblemItemModifyDto putVo2Dto(DevelopProblemItemPutVo source);

    DevelopProblemItem modifyDto2Entity(DevelopProblemItemModifyDto source);

    DevelopProblemItemQueryDto queryVo2Dto(DevelopProblemItemQueryVo source);

    DevelopProblemItemViewDto entity2ViewDto(DevelopProblemItem source);

    List<DevelopProblemItemViewDto> entityList2ViewDtoList(List<DevelopProblemItem> source);

    DevelopProblemItemGetVo entity2Vo(DevelopProblemItem source);

    List<DevelopProblemItemGetVo> entityList2VoList(List<DevelopProblemItem> source);

    DevelopProblemItemGetVo viewDto2Vo(DevelopProblemItemViewDto source);

    List<DevelopProblemItemGetVo> viewDtoList2Vo(List<DevelopProblemItemViewDto> source);

    PageInfo<DevelopProblemItemViewDto> entityPage2ViewPage(PageInfo<DevelopProblemItem> source);
}
