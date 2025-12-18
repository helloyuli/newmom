package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.CuttingPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.CuttingPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.CuttingPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.CuttingPriceMaintainViewDto;
import com.cnatii.mom.report.entity.CuttingPriceMaintain;
import com.cnatii.mom.report.vo.input.CuttingPriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.CuttingPriceMaintainPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiCuttingPriceMaintainVo;
import com.cnatii.mom.report.vo.output.CuttingPriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.CuttingPriceMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪单价维护表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CuttingPriceMaintainMapper {

    CuttingPriceMaintainMapper INSTANCE = Mappers.getMapper(CuttingPriceMaintainMapper.class);

    CuttingPriceMaintainAddDto postVo2Dto(CuttingPriceMaintainPostVo source);

    CuttingPriceMaintain addDto2Entity(CuttingPriceMaintainAddDto source);

    List<CuttingPriceMaintain> addDtoList2Entity(List<CuttingPriceMaintainAddDto> source);

    CuttingPriceMaintainModifyDto putVo2Dto(CuttingPriceMaintainPutVo source);

    CuttingPriceMaintain modifyDto2Entity(CuttingPriceMaintainModifyDto source);

    CuttingPriceMaintainQueryDto queryVo2Dto(CuttingPriceMaintainQueryVo source);

    CuttingPriceMaintainViewDto entity2ViewDto(CuttingPriceMaintain source);

    List<CuttingPriceMaintainViewDto> entityList2ViewDtoList(List<CuttingPriceMaintain> source);

    CuttingPriceMaintainGetVo entity2Vo(CuttingPriceMaintain source);

    List<CuttingPriceMaintainGetVo> entityList2VoList(List<CuttingPriceMaintain> source);

    CuttingPriceMaintainGetVo viewDto2Vo(CuttingPriceMaintainViewDto source);

    List<CuttingPriceMaintainGetVo> viewDtoList2Vo(List<CuttingPriceMaintainViewDto> source);

    PageInfo<CuttingPriceMaintainViewDto> entityPage2ViewPage(PageInfo<CuttingPriceMaintain> source);

    List<CuttingPriceMaintainAddDto> poiList2AddList(List<EasyPoiCuttingPriceMaintainVo> source);

    CuttingPriceMaintainAddDto poi2AddDto(EasyPoiCuttingPriceMaintainVo source);

    List<EasyPoiCuttingPriceMaintainVo> entityList2EasyPoiList(List<CuttingPriceMaintain> source);

}
