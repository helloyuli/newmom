package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.crop.vo.output.ModelPartGetVo;
import com.cnatii.mom.crop.vo.query.ModelPartQueryVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基础信息-部位表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPartMapper {

    ModelPartMapper INSTANCE = Mappers.getMapper(ModelPartMapper.class);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelPartGetVo }
     */
    ModelPartGetVo viewDto2Vo(ModelPartViewDto source);

    /**
     * viewDto列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPartGetVo }>
     */
    List<ModelPartGetVo> viewDtoList2Vo(List<ModelPartViewDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPartQueryDto }
     */
    ModelPartQueryDto queryVo2Dto(ModelPartQueryVo source);


}
