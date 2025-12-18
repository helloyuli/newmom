package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.TransferEfficiencySpecifyTimeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.TransferEfficiencySpecifyTimeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.TransferEfficiencySpecifyTimeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.TransferEfficiencySpecifyTimeViewDto;
import com.cnatii.mom.hanger.entity.TransferEfficiencySpecifyTime;
import com.cnatii.mom.hanger.vo.input.TransferEfficiencySpecifyTimePostVo;
import com.cnatii.mom.hanger.vo.input.TransferEfficiencySpecifyTimePutVo;
import com.cnatii.mom.hanger.vo.output.TransferEfficiencySpecifyTimeGetVo;
import com.cnatii.mom.hanger.vo.query.TransferEfficiencySpecifyTimeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转款效率指定时间表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TransferEfficiencySpecifyTimeMapper {

    TransferEfficiencySpecifyTimeMapper INSTANCE = Mappers.getMapper(TransferEfficiencySpecifyTimeMapper.class);

    TransferEfficiencySpecifyTimeAddDto postVo2Dto(TransferEfficiencySpecifyTimePostVo source);

    List<TransferEfficiencySpecifyTimeAddDto> postVoList2DtoList(List<TransferEfficiencySpecifyTimeModifyDto> source);

    TransferEfficiencySpecifyTime addDto2Entity(TransferEfficiencySpecifyTimeAddDto source);

    List<TransferEfficiencySpecifyTime> addDtoList2Entity(List<TransferEfficiencySpecifyTimeAddDto> source);

    TransferEfficiencySpecifyTimeModifyDto putVo2Dto(TransferEfficiencySpecifyTimePutVo source);

    List<TransferEfficiencySpecifyTimeModifyDto> putVoList2DtoList(List<TransferEfficiencySpecifyTimePutVo> source);

    TransferEfficiencySpecifyTime modifyDto2Entity(TransferEfficiencySpecifyTimeModifyDto source);

    List<TransferEfficiencySpecifyTime> modifyDtoList2EntityList(List<TransferEfficiencySpecifyTimeModifyDto> source);

    TransferEfficiencySpecifyTimeQueryDto queryVo2Dto(TransferEfficiencySpecifyTimeQueryVo source);

    TransferEfficiencySpecifyTimeViewDto entity2ViewDto(TransferEfficiencySpecifyTime source);

    List<TransferEfficiencySpecifyTimeViewDto> entityList2ViewDtoList(List<TransferEfficiencySpecifyTime> source);

    TransferEfficiencySpecifyTimeGetVo entity2Vo(TransferEfficiencySpecifyTime source);

    List<TransferEfficiencySpecifyTimeGetVo> entityList2VoList(List<TransferEfficiencySpecifyTime> source);

    TransferEfficiencySpecifyTimeGetVo viewDto2Vo(TransferEfficiencySpecifyTimeViewDto source);

    List<TransferEfficiencySpecifyTimeGetVo> viewDtoList2Vo(List<TransferEfficiencySpecifyTimeViewDto> source);

    PageInfo<TransferEfficiencySpecifyTimeViewDto> entityPage2ViewPage(PageInfo<TransferEfficiencySpecifyTime> source);
}
