package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.vo.input.MarkerPropBedPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedPutVo;
import com.cnatii.mom.product.vo.output.MarkerPropBedGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 唛架床次表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MarkerPropBedMapper {

    MarkerPropBedMapper INSTANCE = Mappers.getMapper(MarkerPropBedMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBedAddDto }
     */
    MarkerPropBedAddDto postVo2Dto(MarkerPropBedPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropBed }
     */
    MarkerPropBed addDto2Entity(MarkerPropBedAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBed }>
     */
    List<MarkerPropBed> addDtoList2Entity(List<MarkerPropBedAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBedModifyDto }
     */
    MarkerPropBedModifyDto putVo2Dto(MarkerPropBedPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropBed }
     */
    MarkerPropBed modifyDto2Entity(MarkerPropBedModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBedQueryDto }
     */
    MarkerPropBedQueryDto queryVo2Dto(MarkerPropBedQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MarkerPropBedViewDto }
     */
    MarkerPropBedViewDto entity2ViewDto(MarkerPropBed source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedViewDto }>
     */
    List<MarkerPropBedViewDto> entityList2ViewDtoList(List<MarkerPropBed> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropBedGetVo }
     */
    MarkerPropBedGetVo entity2Vo(MarkerPropBed source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedGetVo }>
     */
    List<MarkerPropBedGetVo> entityList2VoList(List<MarkerPropBed> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropBedGetVo }
     */
    MarkerPropBedGetVo viewDto2Vo(MarkerPropBedViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBedGetVo }>
     */
    List<MarkerPropBedGetVo> viewDtoList2Vo(List<MarkerPropBedViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MarkerPropBedViewDto }>
     */
    PageInfo<MarkerPropBedViewDto> entityPage2ViewPage(PageInfo<MarkerPropBed> source);
}
