package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.SizeRecordAddDto;
import com.cnatii.mom.common.hanger.dto.modify.SizeRecordModifyDto;
import com.cnatii.mom.common.hanger.dto.query.SizeRecordQueryDto;
import com.cnatii.mom.common.hanger.dto.view.SizeRecordViewDto;
import com.cnatii.mom.hanger.entity.SizeRecord;
import com.cnatii.mom.hanger.vo.input.SizeRecordPostVo;
import com.cnatii.mom.hanger.vo.input.SizeRecordPutVo;
import com.cnatii.mom.hanger.vo.output.SizeRecordGetVo;
import com.cnatii.mom.hanger.vo.query.SizeRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线外质检尺码记录表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SizeRecordMapper {

        SizeRecordMapper INSTANCE = Mappers.getMapper(SizeRecordMapper.class);

        SizeRecordAddDto postVo2Dto(SizeRecordPostVo source);

    SizeRecord addDto2Entity(SizeRecordAddDto source);

    List<SizeRecord> addDtoList2Entity(List<SizeRecordAddDto> source);

        SizeRecordModifyDto putVo2Dto(SizeRecordPutVo source);
    SizeRecord modifyDto2Entity(SizeRecordModifyDto source);

        SizeRecordQueryDto queryVo2Dto(SizeRecordQueryVo source);

        SizeRecordViewDto entity2ViewDto(SizeRecord source);

    List<SizeRecordViewDto> entityList2ViewDtoList(List<SizeRecord> source);

        SizeRecordGetVo entity2Vo(SizeRecord source);

    List<SizeRecordGetVo> entityList2VoList(List<SizeRecord> source);

        SizeRecordGetVo viewDto2Vo(SizeRecordViewDto source);

    List<SizeRecordGetVo> viewDtoList2Vo(List<SizeRecordViewDto> source);

    PageInfo<SizeRecordViewDto> entityPage2ViewPage(PageInfo<SizeRecord> source);
}
