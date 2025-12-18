package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.cnatii.mom.product.entity.ModelComponent;
import com.cnatii.mom.product.vo.input.ModelComponentPostVo;
import com.cnatii.mom.product.vo.input.ModelComponentPutVo;
import com.cnatii.mom.product.vo.output.ModelComponentGetVo;
import com.cnatii.mom.product.vo.query.ModelComponentQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基础信息-部件表 转换器
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelComponentMapper {

    ModelComponentMapper INSTANCE = Mappers.getMapper(ModelComponentMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelComponentAddDto }
     */
    ModelComponentAddDto postVo2Dto(ModelComponentPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelComponent }
     */
    ModelComponent addDto2Entity(ModelComponentAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelComponent }>
     */
    List<ModelComponent> addDtoList2Entity(List<ModelComponentAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelComponentModifyDto }
     */
    ModelComponentModifyDto putVo2Dto(ModelComponentPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelComponent }
     */
    ModelComponent modifyDto2Entity(ModelComponentModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelComponentQueryDto }
     */
    ModelComponentQueryDto queryVo2Dto(ModelComponentQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelComponentViewDto }
     */
    ModelComponentViewDto entity2ViewDto(ModelComponent source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelComponentViewDto }>
     */
    List<ModelComponentViewDto> entityList2ViewDtoList(List<ModelComponent> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelComponentGetVo }
     */
    ModelComponentGetVo entity2Vo(ModelComponent source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelComponentGetVo }>
     */
    List<ModelComponentGetVo> entityList2VoList(List<ModelComponent> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelComponentGetVo }
     */
    ModelComponentGetVo viewDto2Vo(ModelComponentViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelComponentGetVo }>
     */
    List<ModelComponentGetVo> viewDtoList2Vo(List<ModelComponentViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelComponentViewDto }>
     */
    PageInfo<ModelComponentViewDto> entityPage2ViewPage(PageInfo<ModelComponent> source);
}
