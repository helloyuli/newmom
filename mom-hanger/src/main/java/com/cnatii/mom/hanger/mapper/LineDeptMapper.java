package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.LineDeptAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineDeptModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.hanger.entity.LineDept;
import com.cnatii.mom.hanger.vo.input.LineDeptPostVo;
import com.cnatii.mom.hanger.vo.input.LineDeptPutVo;
import com.cnatii.mom.hanger.vo.output.LineDeptGetVo;
import com.cnatii.mom.hanger.vo.query.LineDeptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂产线班组详情表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-08-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LineDeptMapper {

    LineDeptMapper INSTANCE = Mappers.getMapper(LineDeptMapper.class);

    LineDeptAddDto postVo2Dto(LineDeptPostVo source);

    LineDept addDto2Entity(LineDeptAddDto source);

    List<LineDept> addDtoList2Entity(List<LineDeptAddDto> source);

    LineDeptModifyDto putVo2Dto(LineDeptPutVo source);

    LineDept modifyDto2Entity(LineDeptModifyDto source);

    LineDeptQueryDto queryVo2Dto(LineDeptQueryVo source);

    LineDeptViewDto entity2ViewDto(LineDept source);

    List<LineDeptViewDto> entityList2ViewDtoList(List<LineDept> source);

    LineDeptGetVo entity2Vo(LineDept source);

    List<LineDeptGetVo> entityList2VoList(List<LineDept> source);

    LineDeptGetVo viewDto2Vo(LineDeptViewDto source);

    List<LineDeptGetVo> viewDtoList2Vo(List<LineDeptViewDto> source);

    PageInfo<LineDeptViewDto> entityPage2ViewPage(PageInfo<LineDept> source);
}
