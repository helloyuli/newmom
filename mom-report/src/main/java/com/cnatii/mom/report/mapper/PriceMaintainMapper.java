package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.PriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PriceMaintainViewDto;
import com.cnatii.mom.report.entity.PriceMaintain;
import com.cnatii.mom.report.vo.input.PriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.PriceMaintainPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiPriceMaintainVo;
import com.cnatii.mom.report.vo.output.PriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.PriceMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 验片单价维护表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PriceMaintainMapper {

    PriceMaintainMapper INSTANCE = Mappers.getMapper(PriceMaintainMapper.class);

    PriceMaintainAddDto postVo2Dto(PriceMaintainPostVo source);

    PriceMaintain addDto2Entity(PriceMaintainAddDto source);

    List<PriceMaintain> addDtoList2Entity(List<PriceMaintainAddDto> source);

    PriceMaintainModifyDto putVo2Dto(PriceMaintainPutVo source);

    PriceMaintain modifyDto2Entity(PriceMaintainModifyDto source);

    PriceMaintainQueryDto queryVo2Dto(PriceMaintainQueryVo source);

    PriceMaintainViewDto entity2ViewDto(PriceMaintain source);

    List<PriceMaintainViewDto> entityList2ViewDtoList(List<PriceMaintain> source);

    PriceMaintainGetVo entity2Vo(PriceMaintain source);

    List<PriceMaintainGetVo> entityList2VoList(List<PriceMaintain> source);

    PriceMaintainGetVo viewDto2Vo(PriceMaintainViewDto source);

    List<PriceMaintainGetVo> viewDtoList2Vo(List<PriceMaintainViewDto> source);

    PageInfo<PriceMaintainViewDto> entityPage2ViewPage(PageInfo<PriceMaintain> source);


    List<PriceMaintainAddDto> easyPoiList2AddDtoList(List<EasyPoiPriceMaintainVo> source);

    PriceMaintainAddDto poi2AddDto(EasyPoiPriceMaintainVo source);

    List<EasyPoiPriceMaintainVo> entityList2EasyPoiList(List<PriceMaintain> source);
}
