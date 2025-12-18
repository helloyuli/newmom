package com.cnatii.mom.system.mapper;

import com.cnatii.mom.common.system.dto.add.WarningRoleAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.cnatii.mom.system.entity.WarningRole;
import com.cnatii.mom.system.vo.input.WarningRolePostVo;
import com.cnatii.mom.system.vo.input.WarningRolePutVo;
import com.cnatii.mom.system.vo.output.WarningRoleGetVo;
import com.cnatii.mom.system.vo.query.WarningRoleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 消息预警规则表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarningRoleMapper {

    WarningRoleMapper INSTANCE = Mappers.getMapper(WarningRoleMapper.class);

    WarningRoleAddDto postVo2Dto(WarningRolePostVo source);

    WarningRole addDto2Entity(WarningRoleAddDto source);

    List<WarningRole> addDtoList2Entity(List<WarningRoleAddDto> source);

    WarningRoleModifyDto putVo2Dto(WarningRolePutVo source);

    WarningRole modifyDto2Entity(WarningRoleModifyDto source);

    WarningRoleQueryDto queryVo2Dto(WarningRoleQueryVo source);

    WarningRoleViewDto entity2ViewDto(WarningRole source);

    List<WarningRoleViewDto> entityList2ViewDtoList(List<WarningRole> source);

    WarningRoleGetVo entity2Vo(WarningRole source);

    List<WarningRoleGetVo> entityList2VoList(List<WarningRole> source);

    WarningRoleGetVo viewDto2Vo(WarningRoleViewDto source);

    List<WarningRoleGetVo> viewDtoList2Vo(List<WarningRoleViewDto> source);

    PageInfo<WarningRoleViewDto> entityPage2ViewPage(PageInfo<WarningRole> source);
}
