package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.QualityInspectionReworkAddDto;
import com.cnatii.mom.common.hanger.dto.modify.QualityInspectionReworkModifyDto;
import com.cnatii.mom.common.hanger.dto.query.QualityInspectionReworkQueryDto;
import com.cnatii.mom.common.hanger.dto.view.QualityInspectionReworkViewDto;
import com.cnatii.mom.hanger.entity.QualityInspectionRework;
import com.cnatii.mom.hanger.vo.input.QualityInspectionReworkPostVo;
import com.cnatii.mom.hanger.vo.input.QualityInspectionReworkPutVo;
import com.cnatii.mom.hanger.vo.output.QualityInspectionReworkGetVo;
import com.cnatii.mom.hanger.vo.query.QualityInspectionReworkQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 线外质检返工表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QualityInspectionReworkMapper {

    QualityInspectionReworkMapper INSTANCE = Mappers.getMapper(QualityInspectionReworkMapper.class);

    QualityInspectionReworkAddDto postVo2Dto(QualityInspectionReworkPostVo source);

    QualityInspectionRework addDto2Entity(QualityInspectionReworkAddDto source);

    List<QualityInspectionRework> addDtoList2Entity(List<QualityInspectionReworkAddDto> source);

    QualityInspectionReworkModifyDto putVo2Dto(QualityInspectionReworkPutVo source);

    QualityInspectionRework modifyDto2Entity(QualityInspectionReworkModifyDto source);

    QualityInspectionReworkQueryDto queryVo2Dto(QualityInspectionReworkQueryVo source);

    QualityInspectionReworkViewDto entity2ViewDto(QualityInspectionRework source);

    List<QualityInspectionReworkViewDto> entityList2ViewDtoList(List<QualityInspectionRework> source);

    QualityInspectionReworkGetVo entity2Vo(QualityInspectionRework source);

    List<QualityInspectionReworkGetVo> entityList2VoList(List<QualityInspectionRework> source);

    QualityInspectionReworkGetVo viewDto2Vo(QualityInspectionReworkViewDto source);

    List<QualityInspectionReworkGetVo> viewDtoList2Vo(List<QualityInspectionReworkViewDto> source);

    PageInfo<QualityInspectionReworkViewDto> entityPage2ViewPage(PageInfo<QualityInspectionRework> source);
}
