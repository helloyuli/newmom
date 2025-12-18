package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.cnatii.mom.data.entity.Series;
import com.cnatii.mom.data.vo.input.SeriesPostVo;
import com.cnatii.mom.data.vo.input.SeriesPutVo;
import com.cnatii.mom.data.vo.output.SeriesGetVo;
import com.cnatii.mom.data.vo.query.SeriesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 系列表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SeriesMapper {

    SeriesMapper INSTANCE = Mappers.getMapper(SeriesMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataSeriesAddDto }
     */
    DataSeriesAddDto postVo2Dto(SeriesPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Series }
     */
    Series addDto2Entity(DataSeriesAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Series }>
     */
    List<Series> addDtoList2Entity(List<DataSeriesAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataSeriesModifyDto }
     */
    DataSeriesModifyDto putVo2Dto(SeriesPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Series }
     */
    Series modifyDto2Entity(DataSeriesModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataSeriesQueryDto }
     */
    DataSeriesQueryDto queryVo2Dto(SeriesQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataSeriesViewDto }
     */
    DataSeriesViewDto entity2ViewDto(Series source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataSeriesViewDto }>
     */
    List<DataSeriesViewDto> entityList2ViewDtoList(List<Series> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SeriesGetVo }
     */
    SeriesGetVo entity2Vo(Series source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeriesGetVo }>
     */
    List<SeriesGetVo> entityList2VoList(List<Series> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SeriesGetVo }
     */
    SeriesGetVo viewDto2Vo(DataSeriesViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeriesGetVo }>
     */
    List<SeriesGetVo> viewDtoList2Vo(List<DataSeriesViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataSeriesViewDto }>
     */
    PageInfo<DataSeriesViewDto> entityPage2ViewPage(PageInfo<Series> source);
}
