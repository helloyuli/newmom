package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelMessageConsumptionAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageConsumptionModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.cnatii.mom.pdm.vo.input.ModelMessageConsumptionPostVo;
import com.cnatii.mom.pdm.vo.input.ModelMessageConsumptionPutVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageConsumptionGetVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageConsumptionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式消息消费表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelMessageConsumptionMapper {

    ModelMessageConsumptionMapper INSTANCE = Mappers.getMapper(ModelMessageConsumptionMapper.class);

    ModelMessageConsumptionAddDto postVo2Dto(ModelMessageConsumptionPostVo source);

    ModelMessageConsumption addDto2Entity(ModelMessageConsumptionAddDto source);

    List<ModelMessageConsumption> addDtoList2Entity(List<ModelMessageConsumptionAddDto> source);

    ModelMessageConsumptionModifyDto putVo2Dto(ModelMessageConsumptionPutVo source);

    ModelMessageConsumption modifyDto2Entity(ModelMessageConsumptionModifyDto source);

    ModelMessageConsumptionQueryDto queryVo2Dto(ModelMessageConsumptionQueryVo source);

    ModelMessageConsumptionViewDto entity2ViewDto(ModelMessageConsumption source);

    List<ModelMessageConsumptionViewDto> entityList2ViewDtoList(List<ModelMessageConsumption> source);

    ModelMessageConsumptionGetVo entity2Vo(ModelMessageConsumption source);

    List<ModelMessageConsumptionGetVo> entityList2VoList(List<ModelMessageConsumption> source);

    ModelMessageConsumptionGetVo viewDto2Vo(ModelMessageConsumptionViewDto source);

    List<ModelMessageConsumptionGetVo> viewDtoList2Vo(List<ModelMessageConsumptionViewDto> source);

    PageInfo<ModelMessageConsumptionViewDto> entityPage2ViewPage(PageInfo<ModelMessageConsumption> source);
}
