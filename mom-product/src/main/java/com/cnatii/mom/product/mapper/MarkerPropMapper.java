package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.vo.input.MarkerPropPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMarkerProp;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMarkerPropConver;
import com.cnatii.mom.product.vo.output.MarkerPropGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 唛架配比主表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MarkerPropMapper {

    MarkerPropMapper INSTANCE = Mappers.getMapper(MarkerPropMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropAddDto }
     */
    MarkerPropAddDto postVo2Dto(MarkerPropPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerProp }
     */
    MarkerProp addDto2Entity(MarkerPropAddDto source);

    List<MarkerProp> addDtoList2Entity(List<MarkerPropAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropModifyDto }
     */
    MarkerPropModifyDto putVo2Dto(MarkerPropPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerProp }
     */
    MarkerProp modifyDto2Entity(MarkerPropModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropQueryDto }
     */
    MarkerPropQueryDto queryVo2Dto(MarkerPropQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MarkerPropViewDto }
     */
    MarkerPropViewDto entity2ViewDto(MarkerProp source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropViewDto }>
     */
    List<MarkerPropViewDto> entityList2ViewDtoList(List<MarkerProp> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropGetVo }
     */
    MarkerPropGetVo entity2Vo(MarkerProp source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropGetVo }>
     */
    List<MarkerPropGetVo> entityList2VoList(List<MarkerProp> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropGetVo }
     */
    MarkerPropGetVo viewDto2Vo(MarkerPropViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropGetVo }>
     */
    List<MarkerPropGetVo> viewDtoList2Vo(List<MarkerPropViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MarkerPropViewDto }>
     */
    PageInfo<MarkerPropViewDto> entityPage2ViewPage(PageInfo<MarkerProp> source);

    /**
     * conver列表2简易列表
     *
     * @param source 来源
     * @return {@link List }<{@link EasyPoiMarkerProp }>
     */
    List<EasyPoiMarkerProp> converList2EasyList(List<EasyPoiMarkerPropConver> source);

    List<MarkerPropAddDto> postListVo2Dto(List<MarkerPropPostVo> source);
}
