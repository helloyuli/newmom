package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanConfPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.cnatii.mom.product.entity.PrePlanConfPrint;
import com.cnatii.mom.product.vo.input.PrePlanConfPrintPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfPrintPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfPrintGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfPrintQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前任务-菲票表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanConfPrintMapper {

    PrePlanConfPrintMapper INSTANCE = Mappers.getMapper(PrePlanConfPrintMapper.class);

    PrePlanConfPrintAddDto postVo2Dto(PrePlanConfPrintPostVo source);

    PrePlanConfPrint addDto2Entity(PrePlanConfPrintAddDto source);

    List<PrePlanConfPrint> addDtoList2Entity(List<PrePlanConfPrintAddDto> source);

    PrePlanConfPrintModifyDto putVo2Dto(PrePlanConfPrintPutVo source);

    PrePlanConfPrint modifyDto2Entity(PrePlanConfPrintModifyDto source);

    PrePlanConfPrintQueryDto queryVo2Dto(PrePlanConfPrintQueryVo source);

    PrePlanConfPrintViewDto entity2ViewDto(PrePlanConfPrint source);

    List<PrePlanConfPrintViewDto> entityList2ViewDtoList(List<PrePlanConfPrint> source);

    PrePlanConfPrintGetVo entity2Vo(PrePlanConfPrint source);

    List<PrePlanConfPrintGetVo> entityList2VoList(List<PrePlanConfPrint> source);

    PrePlanConfPrintGetVo viewDto2Vo(PrePlanConfPrintViewDto source);

    List<PrePlanConfPrintGetVo> viewDtoList2Vo(List<PrePlanConfPrintViewDto> source);

    PageInfo<PrePlanConfPrintViewDto> entityPage2ViewPage(PageInfo<PrePlanConfPrint> source);
}
