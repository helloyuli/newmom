package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanPrintInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanPrintInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanPrintInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanPrintInfoViewDto;
import com.cnatii.mom.product.entity.PrePlanPrintInfo;
import com.cnatii.mom.product.vo.input.PrePlanPrintInfoPostVo;
import com.cnatii.mom.product.vo.input.PrePlanPrintInfoPutVo;
import com.cnatii.mom.product.vo.output.PrePlanPrintInfoGetVo;
import com.cnatii.mom.product.vo.query.PrePlanPrintInfoQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划-印绣花信息 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanPrintInfoMapper {

    PrePlanPrintInfoMapper INSTANCE = Mappers.getMapper(PrePlanPrintInfoMapper.class);

    PrePlanPrintInfoAddDto postVo2Dto(PrePlanPrintInfoPostVo source);

    PrePlanPrintInfo addDto2Entity(PrePlanPrintInfoAddDto source);

    List<PrePlanPrintInfo> addDtoList2Entity(List<PrePlanPrintInfoAddDto> source);

    PrePlanPrintInfoModifyDto putVo2Dto(PrePlanPrintInfoPutVo source);

    PrePlanPrintInfo modifyDto2Entity(PrePlanPrintInfoModifyDto source);

    PrePlanPrintInfoQueryDto queryVo2Dto(PrePlanPrintInfoQueryVo source);

    PrePlanPrintInfoViewDto entity2ViewDto(PrePlanPrintInfo source);

    List<PrePlanPrintInfoViewDto> entityList2ViewDtoList(List<PrePlanPrintInfo> source);

    PrePlanPrintInfoGetVo entity2Vo(PrePlanPrintInfo source);

    List<PrePlanPrintInfoGetVo> entityList2VoList(List<PrePlanPrintInfo> source);

    PrePlanPrintInfoGetVo viewDto2Vo(PrePlanPrintInfoViewDto source);

    List<PrePlanPrintInfoGetVo> viewDtoList2Vo(List<PrePlanPrintInfoViewDto> source);

    PageInfo<PrePlanPrintInfoViewDto> entityPage2ViewPage(PageInfo<PrePlanPrintInfo> source);
}
