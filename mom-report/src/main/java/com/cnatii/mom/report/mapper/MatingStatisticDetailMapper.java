package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticDetailViewDto;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import com.cnatii.mom.report.vo.input.MatingStatisticDetailPostVo;
import com.cnatii.mom.report.vo.output.MatingStatisticDetailGetVo;
import com.github.pagehelper.PageInfo;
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
public interface MatingStatisticDetailMapper {

    MatingStatisticDetailMapper INSTANCE = Mappers.getMapper(MatingStatisticDetailMapper.class);

   MatingStatisticDetailAddDto postVo2Dto(MatingStatisticDetailPostVo source);

    MatingStatisticDetail addDto2Entity(MatingStatisticDetailAddDto source);

    List<MatingStatisticDetail> addDtoList2Entity(List<MatingStatisticDetailAddDto> source);

    MatingStatisticDetailViewDto entity2ViewDto(MatingStatisticDetail source);

    List<MatingStatisticDetailViewDto> entityList2ViewDtoList(List<MatingStatisticDetail> source);

    MatingStatisticDetailGetVo entity2Vo(MatingStatisticDetail source);

    List<MatingStatisticDetailGetVo> entityList2VoList(List<MatingStatisticDetail> source);

    MatingStatisticDetailGetVo viewDto2Vo(MatingStatisticDetailViewDto source);

    List<MatingStatisticDetailGetVo> viewDtoList2Vo(List<MatingStatisticDetailViewDto> source);

    PageInfo<MatingStatisticDetailViewDto> entityPage2ViewPage(PageInfo<MatingStatisticDetail> source);
}
