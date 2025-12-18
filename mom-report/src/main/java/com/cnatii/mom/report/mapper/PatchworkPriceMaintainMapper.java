package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.PatchworkPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PatchworkPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PatchworkPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PatchworkPriceMaintainViewDto;
import com.cnatii.mom.report.entity.PatchworkPriceMaintain;
import com.cnatii.mom.report.vo.input.PatchworkPriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.PatchworkPriceMaintainPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiPatchworkPriceMaintainVo;
import com.cnatii.mom.report.vo.output.PatchworkPriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.PatchworkPriceMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 补片单价维护表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PatchworkPriceMaintainMapper {

    PatchworkPriceMaintainMapper INSTANCE = Mappers.getMapper(PatchworkPriceMaintainMapper.class);

    PatchworkPriceMaintainAddDto postVo2Dto(PatchworkPriceMaintainPostVo source);

    PatchworkPriceMaintain addDto2Entity(PatchworkPriceMaintainAddDto source);

    List<PatchworkPriceMaintain> addDtoList2Entity(List<PatchworkPriceMaintainAddDto> source);

    PatchworkPriceMaintainModifyDto putVo2Dto(PatchworkPriceMaintainPutVo source);

    PatchworkPriceMaintain modifyDto2Entity(PatchworkPriceMaintainModifyDto source);

    PatchworkPriceMaintainQueryDto queryVo2Dto(PatchworkPriceMaintainQueryVo source);

    PatchworkPriceMaintainViewDto entity2ViewDto(PatchworkPriceMaintain source);

    List<PatchworkPriceMaintainViewDto> entityList2ViewDtoList(List<PatchworkPriceMaintain> source);

    PatchworkPriceMaintainGetVo entity2Vo(PatchworkPriceMaintain source);

    List<PatchworkPriceMaintainGetVo> entityList2VoList(List<PatchworkPriceMaintain> source);

    PatchworkPriceMaintainGetVo viewDto2Vo(PatchworkPriceMaintainViewDto source);

    List<PatchworkPriceMaintainGetVo> viewDtoList2Vo(List<PatchworkPriceMaintainViewDto> source);

    PageInfo<PatchworkPriceMaintainViewDto> entityPage2ViewPage(PageInfo<PatchworkPriceMaintain> source);

    List<PatchworkPriceMaintainAddDto> easyPoiList2AddDtoList(List<EasyPoiPatchworkPriceMaintainVo> source);

    PatchworkPriceMaintainAddDto poi2AddDto(EasyPoiPatchworkPriceMaintainVo source);

    List<EasyPoiPatchworkPriceMaintainVo> entityList2PoiList(List<PatchworkPriceMaintain> source);
}
