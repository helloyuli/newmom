package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PrePlanConfJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfJobViewDto;
import com.cnatii.mom.product.entity.PrePlanConfJob;
import com.cnatii.mom.product.vo.input.PrePlanConfJobPostVo;
import com.cnatii.mom.product.vo.input.PrePlanConfJobPutVo;
import com.cnatii.mom.product.vo.output.PrePlanConfJobGetVo;
import com.cnatii.mom.product.vo.query.PrePlanConfJobQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前计划-当前计划任务表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PrePlanConfJobMapper {

    PrePlanConfJobMapper INSTANCE = Mappers.getMapper(PrePlanConfJobMapper.class);

    PrePlanConfJobAddDto postVo2Dto(PrePlanConfJobPostVo source);

    PrePlanConfJob addDto2Entity(PrePlanConfJobAddDto source);

    List<PrePlanConfJob> addDtoList2Entity(List<PrePlanConfJobAddDto> source);

    PrePlanConfJobModifyDto putVo2Dto(PrePlanConfJobPutVo source);

    PrePlanConfJob modifyDto2Entity(PrePlanConfJobModifyDto source);

    PrePlanConfJobQueryDto queryVo2Dto(PrePlanConfJobQueryVo source);

    PrePlanConfJobViewDto entity2ViewDto(PrePlanConfJob source);

    List<PrePlanConfJobViewDto> entityList2ViewDtoList(List<PrePlanConfJob> source);

    PrePlanConfJobGetVo entity2Vo(PrePlanConfJob source);

    List<PrePlanConfJobGetVo> entityList2VoList(List<PrePlanConfJob> source);

    PrePlanConfJobGetVo viewDto2Vo(PrePlanConfJobViewDto source);

    List<PrePlanConfJobGetVo> viewDtoList2Vo(List<PrePlanConfJobViewDto> source);

    PageInfo<PrePlanConfJobViewDto> entityPage2ViewPage(PageInfo<PrePlanConfJob> source);
}
