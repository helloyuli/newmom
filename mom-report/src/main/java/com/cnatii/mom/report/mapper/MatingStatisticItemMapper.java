package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.MatingStatisticItemAddDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticItemViewDto;
import com.cnatii.mom.report.entity.MatingStatisticItem;
import com.cnatii.mom.report.vo.output.MatingStatisticItemGetVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工记录表 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatingStatisticItemMapper {

    MatingStatisticItemMapper INSTANCE = Mappers.getMapper(MatingStatisticItemMapper.class);


    MatingStatisticItem addDto2Entity(MatingStatisticItemAddDto source);

    List<MatingStatisticItem> addDtoList2Entity(List<MatingStatisticItemAddDto> source);


   MatingStatisticItemViewDto entity2ViewDto(MatingStatisticItem source);

    List<MatingStatisticItemViewDto> entityList2ViewDtoList(List<MatingStatisticItem> source);

    MatingStatisticItemGetVo entity2Vo(MatingStatisticItem source);

    List<MatingStatisticItemGetVo> entityList2VoList(List<MatingStatisticItem> source);

   MatingStatisticItemGetVo viewDto2Vo(MatingStatisticItemViewDto source);

    List<MatingStatisticItemGetVo> viewDtoList2Vo(List<MatingStatisticItemViewDto> source);

}
