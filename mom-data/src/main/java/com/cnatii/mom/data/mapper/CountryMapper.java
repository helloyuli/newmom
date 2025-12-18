package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.data.entity.Country;
import com.cnatii.mom.data.vo.input.CountryPostVo;
import com.cnatii.mom.data.vo.input.CountryPutVo;
import com.cnatii.mom.data.vo.output.CountryGetVo;
import com.cnatii.mom.data.vo.query.CountryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 国家 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CountryMapper {

    CountryMapper INSTANCE = Mappers.getMapper(CountryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataCountryAddDto }
     */
    DataCountryAddDto postVo2Dto(CountryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Country }
     */
    Country addDto2Entity(DataCountryAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Country }>
     */
    List<Country> addDtoList2Entity(List<DataCountryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataCountryModifyDto }
     */
    DataCountryModifyDto putVo2Dto(CountryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Country }
     */
    Country modifyDto2Entity(DataCountryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataCountryQueryDto }
     */
    DataCountryQueryDto queryVo2Dto(CountryQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataCountryViewDto }
     */
    DataCountryViewDto entity2ViewDto(Country source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataCountryViewDto }>
     */
    List<DataCountryViewDto> entityList2ViewDtoList(List<Country> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CountryGetVo }
     */
    CountryGetVo entity2Vo(Country source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CountryGetVo }>
     */
    List<CountryGetVo> entityList2VoList(List<Country> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CountryGetVo }
     */
    CountryGetVo viewDto2Vo(DataCountryViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CountryGetVo }>
     */
    List<CountryGetVo> viewDtoList2Vo(List<DataCountryViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataCountryViewDto }>
     */
    PageInfo<DataCountryViewDto> entityPage2ViewPage(PageInfo<Country> source);
}
