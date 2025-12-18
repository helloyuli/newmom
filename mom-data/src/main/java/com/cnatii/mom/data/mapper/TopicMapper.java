package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.cnatii.mom.data.entity.Topic;
import com.cnatii.mom.data.vo.input.TopicPostVo;
import com.cnatii.mom.data.vo.input.TopicPutVo;
import com.cnatii.mom.data.vo.output.TopicGetVo;
import com.cnatii.mom.data.vo.query.TopicQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 业务板块库 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TopicMapper {

    TopicMapper INSTANCE = Mappers.getMapper(TopicMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataTopicAddDto }
     */
    DataTopicAddDto postVo2Dto(TopicPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Topic }
     */
    Topic addDto2Entity(DataTopicAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Topic }>
     */
    List<Topic> addDtoList2Entity(List<DataTopicAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataTopicModifyDto }
     */
    DataTopicModifyDto putVo2Dto(TopicPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Topic }
     */
    Topic modifyDto2Entity(DataTopicModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataTopicQueryDto }
     */
    DataTopicQueryDto queryVo2Dto(TopicQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataTopicViewDto }
     */
    DataTopicViewDto entity2ViewDto(Topic source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataTopicViewDto }>
     */
    List<DataTopicViewDto> entityList2ViewDtoList(List<Topic> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TopicGetVo }
     */
    TopicGetVo entity2Vo(Topic source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TopicGetVo }>
     */
    List<TopicGetVo> entityList2VoList(List<Topic> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link TopicGetVo }
     */
    TopicGetVo viewDto2Vo(DataTopicViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TopicGetVo }>
     */
    List<TopicGetVo> viewDtoList2Vo(List<DataTopicViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataTopicViewDto }>
     */
    PageInfo<DataTopicViewDto> entityPage2ViewPage(PageInfo<Topic> source);
}
