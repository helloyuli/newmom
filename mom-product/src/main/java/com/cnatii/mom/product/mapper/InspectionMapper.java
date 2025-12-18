package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InspectionAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionViewDto;
import com.cnatii.mom.product.entity.Inspection;
import com.cnatii.mom.product.vo.input.InspectionPostVo;
import com.cnatii.mom.product.vo.input.InspectionPutVo;
import com.cnatii.mom.product.vo.output.InspectionGetVo;
import com.cnatii.mom.product.vo.query.InspectionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 巡检管理主表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InspectionMapper {

    InspectionMapper INSTANCE = Mappers.getMapper(InspectionMapper.class);

    InspectionAddDto postVo2Dto(InspectionPostVo source);

    Inspection addDto2Entity(InspectionAddDto source);

    List<Inspection> addDtoList2Entity(List<InspectionAddDto> source);

    InspectionModifyDto putVo2Dto(InspectionPutVo source);

    Inspection modifyDto2Entity(InspectionModifyDto source);

    InspectionQueryDto queryVo2Dto(InspectionQueryVo source);

    InspectionViewDto entity2ViewDto(Inspection source);

    List<InspectionViewDto> entityList2ViewDtoList(List<Inspection> source);

    InspectionGetVo entity2Vo(Inspection source);

    List<InspectionGetVo> entityList2VoList(List<Inspection> source);

    InspectionGetVo viewDto2Vo(InspectionViewDto source);

    List<InspectionGetVo> viewDtoList2Vo(List<InspectionViewDto> source);

    PageInfo<InspectionViewDto> entityPage2ViewPage(PageInfo<Inspection> source);
}
