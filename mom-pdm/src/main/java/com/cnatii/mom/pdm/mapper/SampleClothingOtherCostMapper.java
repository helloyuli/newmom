package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingOtherCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingOtherCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingOtherCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingOtherCostViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingOtherCost;
import com.cnatii.mom.pdm.vo.input.SampleClothingOtherCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingOtherCostPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingOtherCostGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingOtherCostQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣核算-其他成本 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingOtherCostMapper {

    SampleClothingOtherCostMapper INSTANCE = Mappers.getMapper(SampleClothingOtherCostMapper.class);

    SampleClothingOtherCostAddDto postVo2Dto(SampleClothingOtherCostPostVo source);

    SampleClothingOtherCost addDto2Entity(SampleClothingOtherCostAddDto source);

    List<SampleClothingOtherCost> addDtoList2Entity(List<SampleClothingOtherCostAddDto> source);

    SampleClothingOtherCostModifyDto putVo2Dto(SampleClothingOtherCostPutVo source);

    SampleClothingOtherCost modifyDto2Entity(SampleClothingOtherCostModifyDto source);

    SampleClothingOtherCostQueryDto queryVo2Dto(SampleClothingOtherCostQueryVo source);

    SampleClothingOtherCostViewDto entity2ViewDto(SampleClothingOtherCost source);

    List<SampleClothingOtherCostViewDto> entityList2ViewDtoList(List<SampleClothingOtherCost> source);

    SampleClothingOtherCostGetVo entity2Vo(SampleClothingOtherCost source);

    List<SampleClothingOtherCostGetVo> entityList2VoList(List<SampleClothingOtherCost> source);

    SampleClothingOtherCostGetVo viewDto2Vo(SampleClothingOtherCostViewDto source);

    List<SampleClothingOtherCostGetVo> viewDtoList2Vo(List<SampleClothingOtherCostViewDto> source);

    PageInfo<SampleClothingOtherCostViewDto> entityPage2ViewPage(PageInfo<SampleClothingOtherCost> source);

    List<SampleClothingOtherCostAddDto> postListVo2Dto(List<SampleClothingOtherCostPostVo> source);
}
