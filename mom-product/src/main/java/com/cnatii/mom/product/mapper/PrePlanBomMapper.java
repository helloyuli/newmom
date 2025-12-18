package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanBomAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanBomModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanBomQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanBomViewDto;
import com.cnatii.mom.product.entity.PrePlanBom;
import com.cnatii.mom.product.vo.input.PrePlanBomPostVo;
import com.cnatii.mom.product.vo.input.PrePlanBomPutVo;
import com.cnatii.mom.product.vo.output.PrePlanBomGetVo;
import com.cnatii.mom.product.vo.query.PrePlanBomQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划-bom 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanBomMapper {

    PrePlanBomMapper INSTANCE = Mappers.getMapper(PrePlanBomMapper.class);

    PrePlanBomAddDto postVo2Dto(PrePlanBomPostVo source);

    PrePlanBom addDto2Entity(PrePlanBomAddDto source);

    List<PrePlanBom> addDtoList2Entity(List<PrePlanBomAddDto> source);

    PrePlanBomModifyDto putVo2Dto(PrePlanBomPutVo source);

    PrePlanBom modifyDto2Entity(PrePlanBomModifyDto source);

    PrePlanBomQueryDto queryVo2Dto(PrePlanBomQueryVo source);

    PrePlanBomViewDto entity2ViewDto(PrePlanBom source);

    List<PrePlanBomViewDto> entityList2ViewDtoList(List<PrePlanBom> source);

    PrePlanBomGetVo entity2Vo(PrePlanBom source);

    List<PrePlanBomGetVo> entityList2VoList(List<PrePlanBom> source);

    PrePlanBomGetVo viewDto2Vo(PrePlanBomViewDto source);

    List<PrePlanBomGetVo> viewDtoList2Vo(List<PrePlanBomViewDto> source);

    PageInfo<PrePlanBomViewDto> entityPage2ViewPage(PageInfo<PrePlanBom> source);
}
