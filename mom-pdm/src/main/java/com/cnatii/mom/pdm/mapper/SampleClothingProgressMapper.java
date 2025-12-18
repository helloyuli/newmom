package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.query.SampleClothingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProgressViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingProgress;
import com.cnatii.mom.pdm.vo.output.SampleClothingProgressGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingProgressQueryVo;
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
public interface SampleClothingProgressMapper {

    SampleClothingProgressMapper INSTANCE = Mappers.getMapper(SampleClothingProgressMapper.class);

    SampleClothingProgressQueryDto queryVo2Dto(SampleClothingProgressQueryVo queryVo);

    SampleClothingProgressGetVo viewDtoList2Vo(SampleClothingProgressViewDto list);

    List<SampleClothingProgressGetVo> viewDtoList2Vo(List<SampleClothingProgressViewDto> list);

    PageInfo<SampleClothingProgressViewDto> entityPage2ViewPage(PageInfo<SampleClothingProgress> srcPageInfo);
}
