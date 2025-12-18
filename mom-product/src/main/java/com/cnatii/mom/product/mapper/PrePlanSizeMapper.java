package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.cnatii.mom.product.vo.input.PrePlanSizePostVo;
import com.cnatii.mom.product.vo.input.PrePlanSizePutVo;
import com.cnatii.mom.product.vo.output.PrePlanSizeGetVo;
import com.cnatii.mom.product.vo.query.PrePlanSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划-尺码 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanSizeMapper {

    PrePlanSizeMapper INSTANCE = Mappers.getMapper(PrePlanSizeMapper.class);

    PrePlanSizeAddDto postVo2Dto(PrePlanSizePostVo source);

    PrePlanSize addDto2Entity(PrePlanSizeAddDto source);

    List<PrePlanSize> addDtoList2Entity(List<PrePlanSizeAddDto> source);

    PrePlanSizeModifyDto putVo2Dto(PrePlanSizePutVo source);

    PrePlanSize modifyDto2Entity(PrePlanSizeModifyDto source);

    List<PrePlanSize> modifyDtoList2EntityList(List<PrePlanSizeModifyDto> source);

    List<PrePlanSizeAddDto> modifyDtoList2DtoList(List<PrePlanSizeModifyDto> source);

    PrePlanSizeQueryDto queryVo2Dto(PrePlanSizeQueryVo source);

    PrePlanSizeViewDto entity2ViewDto(PrePlanSize source);

    List<PrePlanSizeViewDto> entityList2ViewDtoList(List<PrePlanSize> source);

    PrePlanSizeGetVo entity2Vo(PrePlanSize source);

    PrePlanSizeAddDto entity2Dto(PrePlanSize source);

    List<PrePlanSizeGetVo> entityList2VoList(List<PrePlanSize> source);

    PrePlanSizeGetVo viewDto2Vo(PrePlanSizeViewDto source);

    List<PrePlanSizeGetVo> viewDtoList2Vo(List<PrePlanSizeViewDto> source);

    PageInfo<PrePlanSizeViewDto> entityPage2ViewPage(PageInfo<PrePlanSize> source);
}
