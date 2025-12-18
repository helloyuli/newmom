package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingCostViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingCost;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingCostPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingCostGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingCostQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣核算成本 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingCostMapper {

    SampleClothingCostMapper INSTANCE = Mappers.getMapper(SampleClothingCostMapper.class);

    SampleClothingCostAddDto postVo2Dto(SampleClothingCostPostVo source);

    SampleClothingCost addDto2Entity(SampleClothingCostAddDto source);

    List<SampleClothingCost> addDtoList2Entity(List<SampleClothingCostAddDto> source);

    SampleClothingCostModifyDto putVo2Dto(SampleClothingCostPutVo source);

    SampleClothingCost modifyDto2Entity(SampleClothingCostModifyDto source);

    SampleClothingCostQueryDto queryVo2Dto(SampleClothingCostQueryVo source);

    SampleClothingCostViewDto entity2ViewDto(SampleClothingCost source);

    List<SampleClothingCostViewDto> entityList2ViewDtoList(List<SampleClothingCost> source);

    SampleClothingCostGetVo entity2Vo(SampleClothingCost source);

    List<SampleClothingCostGetVo> entityList2VoList(List<SampleClothingCost> source);

    SampleClothingCostGetVo viewDto2Vo(SampleClothingCostViewDto source);

    List<SampleClothingCostGetVo> viewDtoList2Vo(List<SampleClothingCostViewDto> source);

    PageInfo<SampleClothingCostViewDto> entityPage2ViewPage(PageInfo<SampleClothingCost> source);
}
