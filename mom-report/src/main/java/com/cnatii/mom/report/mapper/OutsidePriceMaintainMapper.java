package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.OutsidePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.OutsidePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.OutsidePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.OutsidePriceMaintainViewDto;
import com.cnatii.mom.report.entity.OutsidePriceMaintain;
import com.cnatii.mom.report.vo.input.OutsidePriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.OutsidePriceMaintainPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiOutsidePriceMaintainVo;
import com.cnatii.mom.report.vo.output.OutsidePriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.OutsidePriceMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线外工序单价维护表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OutsidePriceMaintainMapper {

    OutsidePriceMaintainMapper INSTANCE = Mappers.getMapper(OutsidePriceMaintainMapper.class);

    OutsidePriceMaintainAddDto postVo2Dto(OutsidePriceMaintainPostVo source);

    OutsidePriceMaintain addDto2Entity(OutsidePriceMaintainAddDto source);

    List<OutsidePriceMaintain> addDtoList2Entity(List<OutsidePriceMaintainAddDto> source);

    OutsidePriceMaintainModifyDto putVo2Dto(OutsidePriceMaintainPutVo source);

    OutsidePriceMaintain modifyDto2Entity(OutsidePriceMaintainModifyDto source);

    OutsidePriceMaintainQueryDto queryVo2Dto(OutsidePriceMaintainQueryVo source);

    OutsidePriceMaintainViewDto entity2ViewDto(OutsidePriceMaintain source);

    List<OutsidePriceMaintainViewDto> entityList2ViewDtoList(List<OutsidePriceMaintain> source);

    OutsidePriceMaintainGetVo entity2Vo(OutsidePriceMaintain source);

    List<OutsidePriceMaintainGetVo> entityList2VoList(List<OutsidePriceMaintain> source);

    OutsidePriceMaintainGetVo viewDto2Vo(OutsidePriceMaintainViewDto source);

    List<OutsidePriceMaintainGetVo> viewDtoList2Vo(List<OutsidePriceMaintainViewDto> source);

    PageInfo<OutsidePriceMaintainViewDto> entityPage2ViewPage(PageInfo<OutsidePriceMaintain> source);

    List<OutsidePriceMaintainAddDto> poiList2AddList(List<EasyPoiOutsidePriceMaintainVo> source);

    OutsidePriceMaintainAddDto poi2AddDto(EasyPoiOutsidePriceMaintainVo source);

    List<EasyPoiOutsidePriceMaintainVo> entityList2PoiList(List<OutsidePriceMaintain> source);
}
