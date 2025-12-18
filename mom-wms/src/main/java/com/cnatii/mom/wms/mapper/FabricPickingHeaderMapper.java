package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FabricPickingHeaderAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingHeaderModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingHeaderQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingHeaderViewDto;
import com.cnatii.mom.wms.entity.FabricPickingHeader;
import com.cnatii.mom.wms.vo.input.FabricPickingHeaderPostVo;
import com.cnatii.mom.wms.vo.input.FabricPickingHeaderPutVo;
import com.cnatii.mom.wms.vo.output.FabricPickingHeaderGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingHeaderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 面料领料单主表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FabricPickingHeaderMapper {

    FabricPickingHeaderMapper INSTANCE = Mappers.getMapper(FabricPickingHeaderMapper.class);

    FabricPickingHeaderAddDto postVo2Dto(FabricPickingHeaderPostVo source);

    FabricPickingHeader addDto2Entity(FabricPickingHeaderAddDto source);

    List<FabricPickingHeader> addDtoList2Entity(List<FabricPickingHeaderAddDto> source);

    FabricPickingHeaderModifyDto putVo2Dto(FabricPickingHeaderPutVo source);

    FabricPickingHeader modifyDto2Entity(FabricPickingHeaderModifyDto source);

    FabricPickingHeaderQueryDto queryVo2Dto(FabricPickingHeaderQueryVo source);

    FabricPickingHeaderViewDto entity2ViewDto(FabricPickingHeader source);

    List<FabricPickingHeaderViewDto> entityList2ViewDtoList(List<FabricPickingHeader> source);

    FabricPickingHeaderGetVo entity2Vo(FabricPickingHeader source);

    List<FabricPickingHeaderGetVo> entityList2VoList(List<FabricPickingHeader> source);

    FabricPickingHeaderGetVo viewDto2Vo(FabricPickingHeaderViewDto source);

    List<FabricPickingHeaderGetVo> viewDtoList2Vo(List<FabricPickingHeaderViewDto> source);

    PageInfo<FabricPickingHeaderViewDto> entityPage2ViewPage(PageInfo<FabricPickingHeader> source);
}
