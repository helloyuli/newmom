package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.WarningRoleTimeAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleTimeModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.system.entity.WarningRoleTime;
import com.cnatii.mom.system.vo.input.WarningRoleTimePostVo;
import com.cnatii.mom.system.vo.input.WarningRoleTimePutVo;
import com.cnatii.mom.system.vo.output.WarningRoleTimeGetVo;
import com.cnatii.mom.system.vo.query.WarningRoleTimeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 消息预警规则时间表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarningRoleTimeMapper {

    WarningRoleTimeMapper INSTANCE = Mappers.getMapper(WarningRoleTimeMapper.class);

    WarningRoleTimeAddDto postVo2Dto(WarningRoleTimePostVo source);

    WarningRoleTime addDto2Entity(WarningRoleTimeAddDto source);

    List<WarningRoleTime> addDtoList2Entity(List<WarningRoleTimeAddDto> source);

    WarningRoleTimeModifyDto putVo2Dto(WarningRoleTimePutVo source);

    WarningRoleTime modifyDto2Entity(WarningRoleTimeModifyDto source);

    WarningRoleTimeQueryDto queryVo2Dto(WarningRoleTimeQueryVo source);

    WarningRoleTimeViewDto entity2ViewDto(WarningRoleTime source);

    List<WarningRoleTimeViewDto> entityList2ViewDtoList(List<WarningRoleTime> source);

    WarningRoleTimeGetVo entity2Vo(WarningRoleTime source);

    List<WarningRoleTimeGetVo> entityList2VoList(List<WarningRoleTime> source);

    WarningRoleTimeGetVo viewDto2Vo(WarningRoleTimeViewDto source);

    List<WarningRoleTimeGetVo> viewDtoList2Vo(List<WarningRoleTimeViewDto> source);

    PageInfo<WarningRoleTimeViewDto> entityPage2ViewPage(PageInfo<WarningRoleTime> source);
}
