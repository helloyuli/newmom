package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.IndividualTaxDeductionsAddDto;
import com.cnatii.mom.common.report.dto.modify.IndividualTaxDeductionsModifyDto;
import com.cnatii.mom.common.report.dto.query.IndividualTaxDeductionsQueryDto;
import com.cnatii.mom.common.report.dto.view.IndividualTaxDeductionsViewDto;
import com.cnatii.mom.report.entity.IndividualTaxDeductions;
import com.cnatii.mom.report.vo.input.IndividualTaxDeductionsPostVo;
import com.cnatii.mom.report.vo.input.IndividualTaxDeductionsPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiIndividualTaxDeductions;
import com.cnatii.mom.report.vo.output.IndividualTaxDeductionsGetVo;
import com.cnatii.mom.report.vo.query.IndividualTaxDeductionsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 个税附加专项扣除表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface IndividualTaxDeductionsMapper {

    IndividualTaxDeductionsMapper INSTANCE = Mappers.getMapper(IndividualTaxDeductionsMapper.class);

    IndividualTaxDeductionsAddDto postVo2Dto(IndividualTaxDeductionsPostVo source);

    IndividualTaxDeductions addDto2Entity(IndividualTaxDeductionsAddDto source);

    List<IndividualTaxDeductions> addDtoList2Entity(List<IndividualTaxDeductionsAddDto> source);

    IndividualTaxDeductionsModifyDto putVo2Dto(IndividualTaxDeductionsPutVo source);

    IndividualTaxDeductions modifyDto2Entity(IndividualTaxDeductionsModifyDto source);

    IndividualTaxDeductionsQueryDto queryVo2Dto(IndividualTaxDeductionsQueryVo source);

    IndividualTaxDeductionsViewDto entity2ViewDto(IndividualTaxDeductions source);

    List<IndividualTaxDeductionsViewDto> entityList2ViewDtoList(List<IndividualTaxDeductions> source);

    IndividualTaxDeductionsGetVo entity2Vo(IndividualTaxDeductions source);

    List<IndividualTaxDeductionsGetVo> entityList2VoList(List<IndividualTaxDeductions> source);

    IndividualTaxDeductionsGetVo viewDto2Vo(IndividualTaxDeductionsViewDto source);

    List<IndividualTaxDeductionsGetVo> viewDtoList2Vo(List<IndividualTaxDeductionsViewDto> source);

    PageInfo<IndividualTaxDeductionsViewDto> entityPage2ViewPage(PageInfo<IndividualTaxDeductions> source);

    List<IndividualTaxDeductionsAddDto> easyPoiList2AddList(List<EasyPoiIndividualTaxDeductions> source);

    List<EasyPoiIndividualTaxDeductions> entityList2EasyPoiList(List<IndividualTaxDeductions> source);
}
