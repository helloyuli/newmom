package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanReportRecordViewDto;
import com.cnatii.mom.product.entity.PrePlanReportRecord;
import com.cnatii.mom.product.vo.input.PrePlanReportRecordPostVo;
import com.cnatii.mom.product.vo.input.PrePlanReportRecordPutVo;
import com.cnatii.mom.product.vo.output.PrePlanReportRecordGetVo;
import com.cnatii.mom.product.vo.query.PrePlanReportRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 报工记录表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanReportRecordMapper {

    PrePlanReportRecordMapper INSTANCE = Mappers.getMapper(PrePlanReportRecordMapper.class);

    PrePlanReportRecordAddDto postVo2Dto(PrePlanReportRecordPostVo source);

    PrePlanReportRecord addDto2Entity(PrePlanReportRecordAddDto source);

    List<PrePlanReportRecord> addDtoList2Entity(List<PrePlanReportRecordAddDto> source);

    PrePlanReportRecordModifyDto putVo2Dto(PrePlanReportRecordPutVo source);

    PrePlanReportRecord modifyDto2Entity(PrePlanReportRecordModifyDto source);

    List<PrePlanReportRecordAddDto> modifyDtoList2DtoList(List<PrePlanReportRecordModifyDto> source);

    PrePlanReportRecordQueryDto queryVo2Dto(PrePlanReportRecordQueryVo source);

    PrePlanReportRecordViewDto entity2ViewDto(PrePlanReportRecord source);

    List<PrePlanReportRecordViewDto> entityList2ViewDtoList(List<PrePlanReportRecord> source);

    PrePlanReportRecordGetVo entity2Vo(PrePlanReportRecord source);

    List<PrePlanReportRecordGetVo> entityList2VoList(List<PrePlanReportRecord> source);

    PrePlanReportRecordGetVo viewDto2Vo(PrePlanReportRecordViewDto source);

    List<PrePlanReportRecordGetVo> viewDtoList2Vo(List<PrePlanReportRecordViewDto> source);

    PageInfo<PrePlanReportRecordViewDto> entityPage2ViewPage(PageInfo<PrePlanReportRecord> source);
}
