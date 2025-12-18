package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingProduceCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingProduceCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProduceCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProduceCostViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingProduceCost;
import com.cnatii.mom.pdm.vo.input.SampleClothingProduceCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingProduceCostPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingProduceCostGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingProduceCostQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣核算-生产成本 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingProduceCostMapper {

    SampleClothingProduceCostMapper INSTANCE = Mappers.getMapper(SampleClothingProduceCostMapper.class);

    SampleClothingProduceCostAddDto postVo2Dto(SampleClothingProduceCostPostVo source);

    SampleClothingProduceCost addDto2Entity(SampleClothingProduceCostAddDto source);

    List<SampleClothingProduceCost> addDtoList2Entity(List<SampleClothingProduceCostAddDto> source);

    SampleClothingProduceCostModifyDto putVo2Dto(SampleClothingProduceCostPutVo source);

    SampleClothingProduceCost modifyDto2Entity(SampleClothingProduceCostModifyDto source);

    SampleClothingProduceCostQueryDto queryVo2Dto(SampleClothingProduceCostQueryVo source);

    SampleClothingProduceCostViewDto entity2ViewDto(SampleClothingProduceCost source);

    List<SampleClothingProduceCostViewDto> entityList2ViewDtoList(List<SampleClothingProduceCost> source);

    SampleClothingProduceCostGetVo entity2Vo(SampleClothingProduceCost source);

    List<SampleClothingProduceCostGetVo> entityList2VoList(List<SampleClothingProduceCost> source);

    SampleClothingProduceCostGetVo viewDto2Vo(SampleClothingProduceCostViewDto source);

    List<SampleClothingProduceCostGetVo> viewDtoList2Vo(List<SampleClothingProduceCostViewDto> source);

    PageInfo<SampleClothingProduceCostViewDto> entityPage2ViewPage(PageInfo<SampleClothingProduceCost> source);

    List<SampleClothingProduceCostAddDto> postListVo2Dto(List<SampleClothingProduceCostPostVo> source);
}
