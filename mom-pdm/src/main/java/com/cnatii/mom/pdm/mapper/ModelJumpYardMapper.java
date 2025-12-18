package com.cnatii.mom.pdm.mapper;


import com.cnatii.mom.pdm.dto.add.ModelJumpYardAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYard;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardPostVo;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardPutVo;
import com.cnatii.mom.pdm.vo.output.ModelJumpYardGetVo;
import com.cnatii.mom.pdm.vo.query.ModelJumpYardQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 跳码配置主表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelJumpYardMapper {


    ModelJumpYardMapper INSTANCE = Mappers.getMapper(ModelJumpYardMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardAddDto }
     */
    ModelJumpYardAddDto postVo2Dto(ModelJumpYardPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelJumpYard }
     */
    ModelJumpYard addDto2Entity(ModelJumpYardAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYard }>
     */
    List<ModelJumpYard> addDtoList2Entity(List<ModelJumpYardAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardModifyDto }
     */
    ModelJumpYardModifyDto putVo2Dto(ModelJumpYardPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelJumpYard }
     */
    ModelJumpYard modifyDto2Entity(ModelJumpYardModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardQueryDto }
     */
    ModelJumpYardQueryDto queryVo2Dto(ModelJumpYardQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ModelJumpYardViewDto }
     */
    ModelJumpYardViewDto entity2ViewDto(ModelJumpYard source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardViewDto }>
     */
    List<ModelJumpYardViewDto> entityList2ViewDtoList(List<ModelJumpYard> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelJumpYardGetVo }
     */
    ModelJumpYardGetVo entity2Vo(ModelJumpYard source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardGetVo }>
     */
    List<ModelJumpYardGetVo> entityList2VoList(List<ModelJumpYard> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ModelJumpYardGetVo }
     */
    ModelJumpYardGetVo viewDto2Vo(ModelJumpYardViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelJumpYardGetVo }>
     */
    List<ModelJumpYardGetVo> viewDtoList2Vo(List<ModelJumpYardViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelJumpYardViewDto }>
     */
    PageInfo<ModelJumpYardViewDto> entityPage2ViewPage(PageInfo<ModelJumpYard> source);
}
