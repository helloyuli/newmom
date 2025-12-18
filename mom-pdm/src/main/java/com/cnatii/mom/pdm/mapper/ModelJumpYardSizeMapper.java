package com.cnatii.mom.pdm.mapper;


import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardSizeModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYardSize;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSizePostVo;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSizePutVo;
import com.cnatii.mom.pdm.vo.output.ModelJumpYardSizeGetVo;
import com.cnatii.mom.pdm.vo.query.ModelJumpYardSizeQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 跳码配置基础码表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelJumpYardSizeMapper {


    ModelJumpYardSizeMapper INSTANCE = Mappers.getMapper(ModelJumpYardSizeMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeAddDto }
     */
    ModelJumpYardSizeAddDto postVo2Dto(ModelJumpYardSizePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelJumpYardSize }
     */
    ModelJumpYardSize addDto2Entity(ModelJumpYardSizeAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSize }>
     */
    List<ModelJumpYardSize> addDtoList2Entity(List<ModelJumpYardSizeAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeModifyDto }
     */
    ModelJumpYardSizeModifyDto putVo2Dto(ModelJumpYardSizePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelJumpYardSize }
     */
    ModelJumpYardSize modifyDto2Entity(ModelJumpYardSizeModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeQueryDto }
     */
    ModelJumpYardSizeQueryDto queryVo2Dto(ModelJumpYardSizeQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeViewDto }
     */
    ModelJumpYardSizeViewDto entity2ViewDto(ModelJumpYardSize source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeViewDto }>
     */
    List<ModelJumpYardSizeViewDto> entityList2ViewDtoList(List<ModelJumpYardSize> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeGetVo }
     */
    ModelJumpYardSizeGetVo entity2Vo(ModelJumpYardSize source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeGetVo }>
     */
    List<ModelJumpYardSizeGetVo> entityList2VoList(List<ModelJumpYardSize> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelJumpYardSizeGetVo }
     */
    ModelJumpYardSizeGetVo viewDto2Vo(ModelJumpYardSizeViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardSizeGetVo }>
     */
    List<ModelJumpYardSizeGetVo> viewDtoList2Vo(List<ModelJumpYardSizeViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelJumpYardSizeViewDto }>
     */
    PageInfo<ModelJumpYardSizeViewDto> entityPage2ViewPage(PageInfo<ModelJumpYardSize> source);
}
