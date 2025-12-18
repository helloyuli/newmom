package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.MatingStatisticAddDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.report.entity.MatingStatisticMain;
import com.cnatii.mom.report.vo.output.MatingStatisticGetVo;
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
public interface MatingStatisticMainMapper {

    MatingStatisticMainMapper INSTANCE = Mappers.getMapper(MatingStatisticMainMapper.class);


    MatingStatisticMain addDto2Entity(MatingStatisticAddDto source);

    List<MatingStatisticMain> addDtoList2Entity(List<MatingStatisticAddDto> source);


    MatingStatisticViewDto entity2ViewDto(MatingStatisticMain source);

    List<MatingStatisticViewDto> entityList2ViewDtoList(List<MatingStatisticMain> source);

    MatingStatisticGetVo entity2Vo(MatingStatisticMain source);

    List<MatingStatisticGetVo> entityList2VoList(List<MatingStatisticMain> source);

    MatingStatisticGetVo viewDto2Vo(MatingStatisticViewDto source);

    List<MatingStatisticGetVo> viewDtoList2Vo(List<MatingStatisticViewDto> source);

}
