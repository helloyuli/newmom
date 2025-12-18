package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataMergingRuleCountryAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleCountryModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.data.entity.MergingRuleCountry;
import com.cnatii.mom.data.vo.input.MergingRuleCountryPostVo;
import com.cnatii.mom.data.vo.input.MergingRuleCountryPutVo;
import com.cnatii.mom.data.vo.output.MergingRuleCountryGetVo;
import com.cnatii.mom.data.vo.query.MergingRuleCountryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 合并规则(品牌国家)表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MergingRuleCountryMapper {

    MergingRuleCountryMapper INSTANCE = Mappers.getMapper(MergingRuleCountryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataMergingRuleCountryAddDto }
     */
    DataMergingRuleCountryAddDto postVo2Dto(MergingRuleCountryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MergingRuleCountry }
     */
    MergingRuleCountry addDto2Entity(DataMergingRuleCountryAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MergingRuleCountry }>
     */
    List<MergingRuleCountry> addDtoList2Entity(List<DataMergingRuleCountryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataMergingRuleCountryModifyDto }
     */
    DataMergingRuleCountryModifyDto putVo2Dto(MergingRuleCountryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MergingRuleCountry }
     */
    MergingRuleCountry modifyDto2Entity(DataMergingRuleCountryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataMergingRuleCountryQueryDto }
     */
    DataMergingRuleCountryQueryDto queryVo2Dto(MergingRuleCountryQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataMergingRuleCountryViewDto }
     */
    DataMergingRuleCountryViewDto entity2ViewDto(MergingRuleCountry source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataMergingRuleCountryViewDto }>
     */
    List<DataMergingRuleCountryViewDto> entityList2ViewDtoList(List<MergingRuleCountry> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MergingRuleCountryGetVo }
     */
    MergingRuleCountryGetVo entity2Vo(MergingRuleCountry source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MergingRuleCountryGetVo }>
     */
    List<MergingRuleCountryGetVo> entityList2VoList(List<MergingRuleCountry> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MergingRuleCountryGetVo }
     */
    MergingRuleCountryGetVo viewDto2Vo(DataMergingRuleCountryViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MergingRuleCountryGetVo }>
     */
    List<MergingRuleCountryGetVo> viewDtoList2Vo(List<DataMergingRuleCountryViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataMergingRuleCountryViewDto }>
     */
    PageInfo<DataMergingRuleCountryViewDto> entityPage2ViewPage(PageInfo<MergingRuleCountry> source);
}
