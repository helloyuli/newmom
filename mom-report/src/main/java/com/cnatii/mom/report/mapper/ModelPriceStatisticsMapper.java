package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.ModelPriceStatisticsAddDto;
import com.cnatii.mom.common.report.dto.modify.ModelPriceStatisticsModifyDto;
import com.cnatii.mom.common.report.dto.query.ModelPriceStatisticsQueryDto;
import com.cnatii.mom.common.report.dto.view.ModelPriceStatisticsViewDto;
import com.cnatii.mom.report.entity.ModelPriceStatistics;
import com.cnatii.mom.report.vo.input.ModelPriceStatisticsPostVo;
import com.cnatii.mom.report.vo.input.ModelPriceStatisticsPutVo;
import com.cnatii.mom.report.vo.input.poi.EasyPoiModelPriceStatisticsVo;
import com.cnatii.mom.report.vo.output.ModelPriceStatisticsGetVo;
import com.cnatii.mom.report.vo.query.ModelPriceStatisticsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 货号工价统计表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPriceStatisticsMapper {

    ModelPriceStatisticsMapper INSTANCE = Mappers.getMapper(ModelPriceStatisticsMapper.class);

    ModelPriceStatisticsAddDto postVo2Dto(ModelPriceStatisticsPostVo source);

    ModelPriceStatistics addDto2Entity(ModelPriceStatisticsAddDto source);

    List<ModelPriceStatistics> addDtoList2Entity(List<ModelPriceStatisticsAddDto> source);

    ModelPriceStatisticsModifyDto putVo2Dto(ModelPriceStatisticsPutVo source);

    ModelPriceStatistics modifyDto2Entity(ModelPriceStatisticsModifyDto source);

    ModelPriceStatisticsQueryDto queryVo2Dto(ModelPriceStatisticsQueryVo source);

    ModelPriceStatisticsViewDto entity2ViewDto(ModelPriceStatistics source);

    List<ModelPriceStatisticsViewDto> entityList2ViewDtoList(List<ModelPriceStatistics> source);

    ModelPriceStatisticsGetVo entity2Vo(ModelPriceStatistics source);

    List<ModelPriceStatisticsGetVo> entityList2VoList(List<ModelPriceStatistics> source);

    ModelPriceStatisticsGetVo viewDto2Vo(ModelPriceStatisticsViewDto source);

    List<ModelPriceStatisticsGetVo> viewDtoList2Vo(List<ModelPriceStatisticsViewDto> source);

    PageInfo<ModelPriceStatisticsViewDto> entityPage2ViewPage(PageInfo<ModelPriceStatistics> source);

    List<ModelPriceStatisticsAddDto> poiList2AddList(List<EasyPoiModelPriceStatisticsVo> source);

    List<EasyPoiModelPriceStatisticsVo> entityList2PoiList(List<ModelPriceStatistics> source);
}
