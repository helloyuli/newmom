package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.DispatchProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.cnatii.mom.hanger.entity.DispatchProcess;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPostVo;
import com.cnatii.mom.hanger.vo.input.DispatchProcessPutVo;
import com.cnatii.mom.hanger.vo.output.DispatchProcessGetVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiDispatchProcessVo;
import com.cnatii.mom.hanger.vo.query.DispatchProcessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 派工工序表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DispatchProcessMapper {

    DispatchProcessMapper INSTANCE = Mappers.getMapper(DispatchProcessMapper.class);

    DispatchProcessAddDto postVo2Dto(DispatchProcessPostVo source);

    DispatchProcess addDto2Entity(DispatchProcessAddDto source);

    List<DispatchProcess> addDtoList2Entity(List<DispatchProcessAddDto> source);

    DispatchProcessModifyDto putVo2Dto(DispatchProcessPutVo source);

    DispatchProcess modifyDto2Entity(DispatchProcessModifyDto source);

    DispatchProcessQueryDto queryVo2Dto(DispatchProcessQueryVo source);

    DispatchProcessViewDto entity2ViewDto(DispatchProcess source);

    List<DispatchProcessViewDto> entityList2ViewDtoList(List<DispatchProcess> source);

    DispatchProcessGetVo entity2Vo(DispatchProcess source);

    List<DispatchProcessGetVo> entityList2VoList(List<DispatchProcess> source);

    DispatchProcessGetVo viewDto2Vo(DispatchProcessViewDto source);

    List<DispatchProcessGetVo> viewDtoList2Vo(List<DispatchProcessViewDto> source);

    PageInfo<DispatchProcessViewDto> entityPage2ViewPage(PageInfo<DispatchProcess> source);

    List<EasyPoiDispatchProcessVo> entityList2EasyPoiVoList(List<RankProcessFlow> source);
}
