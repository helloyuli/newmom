package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanConfAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.cnatii.mom.product.entity.PrePlanConf;
import com.cnatii.mom.product.vo.input.PrePlanConfPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划-计划配置 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanConfMapper {

    PrePlanConfMapper INSTANCE = Mappers.getMapper(PrePlanConfMapper.class);

    PrePlanConfAddDto postVo2Dto(PrePlanConfPostVo source);

    PrePlanConf addDto2Entity(PrePlanConfAddDto source);

    List<PrePlanConf> addDtoList2Entity(List<PrePlanConfAddDto> source);

    PrePlanConfModifyDto putVo2Dto(PrePlanConfPutVo source);

    PrePlanConfModifyDto entity2Dto(PrePlanConf source);

    PrePlanConf modifyDto2Entity(PrePlanConfModifyDto source);

    PrePlanConfQueryDto queryVo2Dto(PrePlanConfQueryVo source);

    PrePlanConfViewDto entity2ViewDto(PrePlanConf source);

    List<PrePlanConfViewDto> entityList2ViewDtoList(List<PrePlanConf> source);

    PrePlanConfGetVo entity2Vo(PrePlanConf source);

    List<PrePlanConfGetVo> entityList2VoList(List<PrePlanConf> source);

    PrePlanConfGetVo viewDto2Vo(PrePlanConfViewDto source);

    List<PrePlanConfGetVo> viewDtoList2Vo(List<PrePlanConfViewDto> source);

    PageInfo<PrePlanConfViewDto> entityPage2ViewPage(PageInfo<PrePlanConf> source);

    List<PrePlanConf> modifyDtoList2EntityList(List<PrePlanConfModifyDto> prePlanConfPutVos);
}
