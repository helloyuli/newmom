package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataMergingRuleBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMergingRuleBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleBrandViewDto;
import com.cnatii.mom.data.entity.MergingRuleBrand;
import com.cnatii.mom.data.vo.input.MergingRuleBrandPostVo;
import com.cnatii.mom.data.vo.input.MergingRuleBrandPutVo;
import com.cnatii.mom.data.vo.output.MergingRuleBrandGetVo;
import com.cnatii.mom.data.vo.query.MergingRuleBrandQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 合并规则品牌表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MergingRuleBrandMapper {

    MergingRuleBrandMapper INSTANCE = Mappers.getMapper(MergingRuleBrandMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataMergingRuleBrandAddDto }
     */
    DataMergingRuleBrandAddDto postVo2Dto(MergingRuleBrandPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MergingRuleBrand }
     */
    MergingRuleBrand addDto2Entity(DataMergingRuleBrandAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MergingRuleBrand }>
     */
    List<MergingRuleBrand> addDtoList2Entity(List<DataMergingRuleBrandAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataMergingRuleBrandModifyDto }
     */
    DataMergingRuleBrandModifyDto putVo2Dto(MergingRuleBrandPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MergingRuleBrand }
     */
    MergingRuleBrand modifyDto2Entity(DataMergingRuleBrandModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataMergingRuleBrandQueryDto }
     */
    DataMergingRuleBrandQueryDto queryVo2Dto(MergingRuleBrandQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataMergingRuleBrandViewDto }
     */
    DataMergingRuleBrandViewDto entity2ViewDto(MergingRuleBrand source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataMergingRuleBrandViewDto }>
     */
    List<DataMergingRuleBrandViewDto> entityList2ViewDtoList(List<MergingRuleBrand> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MergingRuleBrandGetVo }
     */
    MergingRuleBrandGetVo entity2Vo(MergingRuleBrand source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MergingRuleBrandGetVo }>
     */
    List<MergingRuleBrandGetVo> entityList2VoList(List<MergingRuleBrand> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MergingRuleBrandGetVo }
     */
    MergingRuleBrandGetVo viewDto2Vo(DataMergingRuleBrandViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MergingRuleBrandGetVo }>
     */
    List<MergingRuleBrandGetVo> viewDtoList2Vo(List<DataMergingRuleBrandViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataMergingRuleBrandViewDto }>
     */
    PageInfo<DataMergingRuleBrandViewDto> entityPage2ViewPage(PageInfo<MergingRuleBrand> source);
}
