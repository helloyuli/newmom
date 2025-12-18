package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.entity.ModelBom;
import com.cnatii.mom.product.vo.input.ModelBomPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式基础信息-BOM表 转换器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelBomMapper {

    ModelBomMapper INSTANCE = Mappers.getMapper(ModelBomMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBomAddDto }
     */
    ModelBomAddDto postVo2Dto(ModelBomPostVo source);

    ModelBomAddDto entity2Dto(ModelBom source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelBom }
     */
    ModelBom addDto2Entity(ModelBomAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBom }>
     */
    List<ModelBom> addDtoList2Entity(List<ModelBomAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBomModifyDto }
     */
    ModelBomModifyDto putVo2Dto(ModelBomPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelBom }
     */
    ModelBom modifyDto2Entity(ModelBomModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelBomQueryDto }
     */
    ModelBomQueryDto queryVo2Dto(ModelBomQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelBomViewDto }
     */
    ModelBomViewDto entity2ViewDto(ModelBom source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomViewDto }>
     */
    List<ModelBomViewDto> entityList2ViewDtoList(List<ModelBom> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelBomGetVo }
     */
    ModelBomGetVo entity2Vo(ModelBom source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomGetVo }>
     */
    List<ModelBomGetVo> entityList2VoList(List<ModelBom> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelBomGetVo }
     */
    ModelBomGetVo viewDto2Vo(ModelBomViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelBomGetVo }>
     */
    List<ModelBomGetVo> viewDtoList2Vo(List<ModelBomViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelBomViewDto }>
     */
    List<ModelBom> viewDtoList2Entity(List<ModelBomViewDto> source);

    PageInfo<ModelBomViewDto> entityPage2ViewPage(PageInfo<ModelBom> source);

    ModelBomAddDto entity2AddDto(ModelBom source);
}
