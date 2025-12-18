package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FabricAdjustmentAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricAdjustmentModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricAdjustmentQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricAdjustmentViewDto;
import com.cnatii.mom.wms.entity.FabricAdjustment;
import com.cnatii.mom.wms.vo.input.FabricAdjustmentPostVo;
import com.cnatii.mom.wms.vo.input.FabricAdjustmentPutVo;
import com.cnatii.mom.wms.vo.output.FabricAdjustmentGetVo;
import com.cnatii.mom.wms.vo.query.FabricAdjustmentQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 面料调整单 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FabricAdjustmentMapper {

    FabricAdjustmentMapper INSTANCE = Mappers.getMapper(FabricAdjustmentMapper.class);

    FabricAdjustmentAddDto postVo2Dto(FabricAdjustmentPostVo source);

    FabricAdjustment addDto2Entity(FabricAdjustmentAddDto source);

    List<FabricAdjustment> addDtoList2Entity(List<FabricAdjustmentAddDto> source);

    FabricAdjustmentModifyDto putVo2Dto(FabricAdjustmentPutVo source);

    FabricAdjustment modifyDto2Entity(FabricAdjustmentModifyDto source);

    FabricAdjustmentQueryDto queryVo2Dto(FabricAdjustmentQueryVo source);

    FabricAdjustmentViewDto entity2ViewDto(FabricAdjustment source);

    List<FabricAdjustmentViewDto> entityList2ViewDtoList(List<FabricAdjustment> source);

    FabricAdjustmentGetVo entity2Vo(FabricAdjustment source);

    List<FabricAdjustmentGetVo> entityList2VoList(List<FabricAdjustment> source);

    FabricAdjustmentGetVo viewDto2Vo(FabricAdjustmentViewDto source);

    List<FabricAdjustmentGetVo> viewDtoList2Vo(List<FabricAdjustmentViewDto> source);

    PageInfo<FabricAdjustmentViewDto> entityPage2ViewPage(PageInfo<FabricAdjustment> source);
}
