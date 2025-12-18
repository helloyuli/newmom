package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.WelfareSubsidiesAddDto;
import com.cnatii.mom.common.report.dto.modify.WelfareSubsidiesModifyDto;
import com.cnatii.mom.common.report.dto.query.WelfareSubsidiesQueryDto;
import com.cnatii.mom.common.report.dto.view.WelfareSubsidiesViewDto;
import com.cnatii.mom.report.entity.WelfareSubsidies;
import com.cnatii.mom.report.vo.input.WelfareSubsidiesPostVo;
import com.cnatii.mom.report.vo.input.WelfareSubsidiesPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyWelfareSubsidiesVo;
import com.cnatii.mom.report.vo.output.WelfareSubsidiesGetVo;
import com.cnatii.mom.report.vo.query.WelfareSubsidiesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 固定薪及非福利性补贴 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WelfareSubsidiesMapper {

    WelfareSubsidiesMapper INSTANCE = Mappers.getMapper(WelfareSubsidiesMapper.class);

    WelfareSubsidiesAddDto postVo2Dto(WelfareSubsidiesPostVo source);

    WelfareSubsidies addDto2Entity(WelfareSubsidiesAddDto source);

    List<WelfareSubsidies> addDtoList2Entity(List<WelfareSubsidiesAddDto> source);

    WelfareSubsidiesModifyDto putVo2Dto(WelfareSubsidiesPutVo source);

    WelfareSubsidies modifyDto2Entity(WelfareSubsidiesModifyDto source);

    WelfareSubsidiesQueryDto queryVo2Dto(WelfareSubsidiesQueryVo source);

    WelfareSubsidiesViewDto entity2ViewDto(WelfareSubsidies source);

    List<WelfareSubsidiesViewDto> entityList2ViewDtoList(List<WelfareSubsidies> source);

    WelfareSubsidiesGetVo entity2Vo(WelfareSubsidies source);

    List<WelfareSubsidiesGetVo> entityList2VoList(List<WelfareSubsidies> source);
    List<EasyWelfareSubsidiesVo> entityList2EasyVoList(List<WelfareSubsidies> source);

    WelfareSubsidiesGetVo viewDto2Vo(WelfareSubsidiesViewDto source);

    List<WelfareSubsidiesGetVo> viewDtoList2Vo(List<WelfareSubsidiesViewDto> source);

    PageInfo<WelfareSubsidiesViewDto> entityPage2ViewPage(PageInfo<WelfareSubsidies> source);
}
