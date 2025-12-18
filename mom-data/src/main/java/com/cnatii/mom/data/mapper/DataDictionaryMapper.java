package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataDictionaryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.data.entity.Dictionary;
import com.cnatii.mom.data.vo.input.DataDictionaryPostVo;
import com.cnatii.mom.data.vo.input.DataDictionaryPutVo;
import com.cnatii.mom.data.vo.output.DataDictionaryGetVo;
import com.cnatii.mom.data.vo.query.DataDictionaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 数据字典表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DataDictionaryMapper {

    DataDictionaryMapper INSTANCE = Mappers.getMapper(DataDictionaryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataDictionaryAddDto }
     */
    DataDictionaryAddDto postVo2Dto(DataDictionaryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Dictionary }
     */
    Dictionary addDto2Entity(DataDictionaryAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Dictionary }>
     */
    List<Dictionary> addDtoList2Entity(List<DataDictionaryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataDictionaryModifyDto }
     */
    DataDictionaryModifyDto putVo2Dto(DataDictionaryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Dictionary }
     */
    Dictionary modifyDto2Entity(DataDictionaryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataDictionaryQueryDto }
     */
    DataDictionaryQueryDto queryVo2Dto(DataDictionaryQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataDictionaryViewDto }
     */
    DataDictionaryViewDto entity2ViewDto(Dictionary source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDictionaryViewDto }>
     */
    List<DataDictionaryViewDto> entityList2ViewDtoList(List<Dictionary> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DataDictionaryGetVo }
     */
    DataDictionaryGetVo entity2Vo(Dictionary source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDictionaryGetVo }>
     */
    List<DataDictionaryGetVo> entityList2VoList(List<Dictionary> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DataDictionaryGetVo }
     */
    DataDictionaryGetVo viewDto2Vo(DataDictionaryViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDictionaryGetVo }>
     */
    List<DataDictionaryGetVo> viewDtoList2Vo(List<DataDictionaryViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataDictionaryViewDto }>
     */
    PageInfo<DataDictionaryViewDto> entityPage2ViewPage(PageInfo<Dictionary> source);
}
