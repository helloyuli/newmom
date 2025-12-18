package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InspectionDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionDetailsViewDto;
import com.cnatii.mom.product.entity.InspectionDetails;
import com.cnatii.mom.product.vo.input.InspectionDetailsPostVo;
import com.cnatii.mom.product.vo.input.InspectionDetailsPutVo;
import com.cnatii.mom.product.vo.output.InspectionDetailsGetVo;
import com.cnatii.mom.product.vo.query.InspectionDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 巡检管理明细表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InspectionDetailsMapper {

    InspectionDetailsMapper INSTANCE = Mappers.getMapper(InspectionDetailsMapper.class);

    InspectionDetailsAddDto postVo2Dto(InspectionDetailsPostVo source);

    InspectionDetails addDto2Entity(InspectionDetailsAddDto source);

    List<InspectionDetails> addDtoList2Entity(List<InspectionDetailsAddDto> source);

    InspectionDetailsModifyDto putVo2Dto(InspectionDetailsPutVo source);

    InspectionDetails modifyDto2Entity(InspectionDetailsModifyDto source);

    List<InspectionDetails> modifyDtoList2EntityList(List<InspectionDetailsModifyDto> source);

    InspectionDetailsQueryDto queryVo2Dto(InspectionDetailsQueryVo source);

    InspectionDetailsViewDto entity2ViewDto(InspectionDetails source);

    List<InspectionDetailsViewDto> entityList2ViewDtoList(List<InspectionDetails> source);

    InspectionDetailsGetVo entity2Vo(InspectionDetails source);

    List<InspectionDetailsGetVo> entityList2VoList(List<InspectionDetails> source);

    InspectionDetailsGetVo viewDto2Vo(InspectionDetailsViewDto source);

    List<InspectionDetailsGetVo> viewDtoList2Vo(List<InspectionDetailsViewDto> source);

    PageInfo<InspectionDetailsViewDto> entityPage2ViewPage(PageInfo<InspectionDetails> source);
}
