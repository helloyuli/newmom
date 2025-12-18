package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.BundlePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.BundlePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.BundlePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.BundlePriceMaintainViewDto;
import com.cnatii.mom.report.entity.BundlePriceMaintain;
import com.cnatii.mom.report.vo.input.BundlePriceMaintainPostVo;
import com.cnatii.mom.report.vo.input.BundlePriceMaintainPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiBundlePriceMaintainVo;
import com.cnatii.mom.report.vo.output.BundlePriceMaintainGetVo;
import com.cnatii.mom.report.vo.query.BundlePriceMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 车捆条单价维护表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BundlePriceMaintainMapper {

    BundlePriceMaintainMapper INSTANCE = Mappers.getMapper(BundlePriceMaintainMapper.class);

    BundlePriceMaintainAddDto postVo2Dto(BundlePriceMaintainPostVo source);

    BundlePriceMaintain addDto2Entity(BundlePriceMaintainAddDto source);

    List<BundlePriceMaintain> addDtoList2Entity(List<BundlePriceMaintainAddDto> source);

    BundlePriceMaintainModifyDto putVo2Dto(BundlePriceMaintainPutVo source);

    BundlePriceMaintain modifyDto2Entity(BundlePriceMaintainModifyDto source);

    BundlePriceMaintainQueryDto queryVo2Dto(BundlePriceMaintainQueryVo source);

    BundlePriceMaintainViewDto entity2ViewDto(BundlePriceMaintain source);

    List<BundlePriceMaintainViewDto> entityList2ViewDtoList(List<BundlePriceMaintain> source);

    BundlePriceMaintainGetVo entity2Vo(BundlePriceMaintain source);

    List<BundlePriceMaintainGetVo> entityList2VoList(List<BundlePriceMaintain> source);

    BundlePriceMaintainGetVo viewDto2Vo(BundlePriceMaintainViewDto source);

    List<BundlePriceMaintainGetVo> viewDtoList2Vo(List<BundlePriceMaintainViewDto> source);

    PageInfo<BundlePriceMaintainViewDto> entityPage2ViewPage(PageInfo<BundlePriceMaintain> source);

    List<BundlePriceMaintainAddDto> poiList2AddList(List<EasyPoiBundlePriceMaintainVo> source);

    BundlePriceMaintainAddDto poi2AddDto(EasyPoiBundlePriceMaintainVo source);

    List<EasyPoiBundlePriceMaintainVo> entityList2PoiList(List<BundlePriceMaintain> source);

}
