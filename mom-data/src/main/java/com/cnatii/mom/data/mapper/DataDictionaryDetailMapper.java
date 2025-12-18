package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataDictionaryDetailAddDto;
import com.cnatii.mom.common.data.dto.modify.DataDictionaryDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.data.entity.DictionaryDetail;
import com.cnatii.mom.data.vo.input.DataDictionaryDetailPostVo;
import com.cnatii.mom.data.vo.input.DataDictionaryDetailPutVo;
import com.cnatii.mom.data.vo.output.DataDictionaryDetailGetVo;
import com.cnatii.mom.data.vo.query.DataDictionaryDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 数据字典详情表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DataDictionaryDetailMapper {

    DataDictionaryDetailMapper INSTANCE = Mappers.getMapper(DataDictionaryDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataDictionaryDetailAddDto }
     */
    DataDictionaryDetailAddDto postVo2Dto(DataDictionaryDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DictionaryDetail }
     */
    DictionaryDetail addDto2Entity(DataDictionaryDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DictionaryDetail }>
     */
    List<DictionaryDetail> addDtoList2Entity(List<DataDictionaryDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataDictionaryDetailModifyDto }
     */
    DataDictionaryDetailModifyDto putVo2Dto(DataDictionaryDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DictionaryDetail }
     */
    DictionaryDetail modifyDto2Entity(DataDictionaryDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataDictionaryDetailQueryDto }
     */
    DataDictionaryDetailQueryDto queryVo2Dto(DataDictionaryDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataDictionaryDetailViewDto }
     */
    DataDictionaryDetailViewDto entity2ViewDto(DictionaryDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDictionaryDetailViewDto }>
     */
    List<DataDictionaryDetailViewDto> entityList2ViewDtoList(List<DictionaryDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DataDictionaryDetailGetVo }
     */
    DataDictionaryDetailGetVo entity2Vo(DictionaryDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDictionaryDetailGetVo }>
     */
    List<DataDictionaryDetailGetVo> entityList2VoList(List<DictionaryDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DataDictionaryDetailGetVo }
     */
    DataDictionaryDetailGetVo viewDto2Vo(DataDictionaryDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataDictionaryDetailGetVo }>
     */
    List<DataDictionaryDetailGetVo> viewDtoList2Vo(List<DataDictionaryDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataDictionaryDetailViewDto }>
     */
    PageInfo<DataDictionaryDetailViewDto> entityPage2ViewPage(PageInfo<DictionaryDetail> source);
}
