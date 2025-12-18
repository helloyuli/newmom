package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelWorkshopTimeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopTimeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopTimeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopTimeViewDto;
import com.cnatii.mom.product.entity.ModelWorkshopTime;
import com.cnatii.mom.product.vo.input.ModelWorkshopTimePostVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopTimePutVo;
import com.cnatii.mom.product.vo.output.ModelWorkshopTimeGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkshopTimeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式-加工方案-工段时间 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelWorkshopTimeMapper {

    ModelWorkshopTimeMapper INSTANCE = Mappers.getMapper(ModelWorkshopTimeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopTimeAddDto }
     */
    ModelWorkshopTimeAddDto postVo2Dto(ModelWorkshopTimePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkshopTime }
     */
    ModelWorkshopTime addDto2Entity(ModelWorkshopTimeAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopTime }>
     */
    List<ModelWorkshopTime> addDtoList2Entity(List<ModelWorkshopTimeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopTimeModifyDto }
     */
    ModelWorkshopTimeModifyDto putVo2Dto(ModelWorkshopTimePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelWorkshopTime }
     */
    ModelWorkshopTime modifyDto2Entity(ModelWorkshopTimeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelWorkshopTimeQueryDto }
     */
    ModelWorkshopTimeQueryDto queryVo2Dto(ModelWorkshopTimeQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelWorkshopTimeViewDto }
     */
    ModelWorkshopTimeViewDto entity2ViewDto(ModelWorkshopTime source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopTimeViewDto }>
     */
    List<ModelWorkshopTimeViewDto> entityList2ViewDtoList(List<ModelWorkshopTime> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkshopTimeGetVo }
     */
    ModelWorkshopTimeGetVo entity2Vo(ModelWorkshopTime source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopTimeGetVo }>
     */
    List<ModelWorkshopTimeGetVo> entityList2VoList(List<ModelWorkshopTime> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelWorkshopTimeGetVo }
     */
    ModelWorkshopTimeGetVo viewDto2Vo(ModelWorkshopTimeViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelWorkshopTimeGetVo }>
     */
    List<ModelWorkshopTimeGetVo> viewDtoList2Vo(List<ModelWorkshopTimeViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelWorkshopTimeViewDto }>
     */
    PageInfo<ModelWorkshopTimeViewDto> entityPage2ViewPage(PageInfo<ModelWorkshopTime> source);
}
