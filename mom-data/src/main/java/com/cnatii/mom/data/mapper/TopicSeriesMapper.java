package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataTopicSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicSeriesViewDto;
import com.cnatii.mom.data.entity.TopicSeries;
import com.cnatii.mom.data.vo.input.TopicSeriesPostVo;
import com.cnatii.mom.data.vo.input.TopicSeriesPutVo;
import com.cnatii.mom.data.vo.output.TopicSeriesGetVo;
import com.cnatii.mom.data.vo.query.TopicSeriesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主题系列关联表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TopicSeriesMapper {

    TopicSeriesMapper INSTANCE = Mappers.getMapper(TopicSeriesMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataTopicSeriesAddDto }
     */
    DataTopicSeriesAddDto postVo2Dto(TopicSeriesPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link TopicSeries }
     */
    TopicSeries addDto2Entity(DataTopicSeriesAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link TopicSeries }>
     */
    List<TopicSeries> addDtoList2Entity(List<DataTopicSeriesAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataTopicSeriesModifyDto }
     */
    DataTopicSeriesModifyDto putVo2Dto(TopicSeriesPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link TopicSeries }
     */
    TopicSeries modifyDto2Entity(DataTopicSeriesModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataTopicSeriesQueryDto }
     */
    DataTopicSeriesQueryDto queryVo2Dto(TopicSeriesQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataTopicSeriesViewDto }
     */
    DataTopicSeriesViewDto entity2ViewDto(TopicSeries source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataTopicSeriesViewDto }>
     */
    List<DataTopicSeriesViewDto> entityList2ViewDtoList(List<TopicSeries> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TopicSeriesGetVo }
     */
    TopicSeriesGetVo entity2Vo(TopicSeries source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TopicSeriesGetVo }>
     */
    List<TopicSeriesGetVo> entityList2VoList(List<TopicSeries> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link TopicSeriesGetVo }
     */
    TopicSeriesGetVo viewDto2Vo(DataTopicSeriesViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TopicSeriesGetVo }>
     */
    List<TopicSeriesGetVo> viewDtoList2Vo(List<DataTopicSeriesViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataTopicSeriesViewDto }>
     */
    PageInfo<DataTopicSeriesViewDto> entityPage2ViewPage(PageInfo<TopicSeries> source);
}
