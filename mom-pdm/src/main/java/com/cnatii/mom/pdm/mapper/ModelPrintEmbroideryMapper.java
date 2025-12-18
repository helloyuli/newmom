package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPutVo;
import com.cnatii.mom.pdm.vo.output.ModelPrintEmbroideryGetVo;
import com.cnatii.mom.pdm.vo.query.ModelPrintEmbroideryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式印绣花表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelPrintEmbroideryMapper {

    ModelPrintEmbroideryMapper INSTANCE = Mappers.getMapper(ModelPrintEmbroideryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroideryAddDto }
     */
    ModelPrintEmbroideryAddDto postVo2Dto(ModelPrintEmbroideryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroidery }
     */
    ModelPrintEmbroidery addDto2Entity(ModelPrintEmbroideryAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPrintEmbroidery }>
     */
    List<ModelPrintEmbroidery> addDtoList2Entity(List<ModelPrintEmbroideryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroideryModifyDto }
     */
    ModelPrintEmbroideryModifyDto putVo2Dto(ModelPrintEmbroideryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroidery }
     */
    ModelPrintEmbroidery modifyDto2Entity(ModelPrintEmbroideryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroideryQueryDto }
     */
    ModelPrintEmbroideryQueryDto queryVo2Dto(ModelPrintEmbroideryQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroideryViewDto }
     */
    ModelPrintEmbroideryViewDto entity2ViewDto(ModelPrintEmbroidery source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPrintEmbroideryViewDto }>
     */
    List<ModelPrintEmbroideryViewDto> entityList2ViewDtoList(List<ModelPrintEmbroidery> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroideryGetVo }
     */
    ModelPrintEmbroideryGetVo entity2Vo(ModelPrintEmbroidery source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPrintEmbroideryGetVo }>
     */
    List<ModelPrintEmbroideryGetVo> entityList2VoList(List<ModelPrintEmbroidery> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelPrintEmbroideryGetVo }
     */
    ModelPrintEmbroideryGetVo viewDto2Vo(ModelPrintEmbroideryViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPrintEmbroideryGetVo }>
     */
    List<ModelPrintEmbroideryGetVo> viewDtoList2Vo(List<ModelPrintEmbroideryViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelPrintEmbroideryViewDto }>
     */
    PageInfo<ModelPrintEmbroideryViewDto> entityPage2ViewPage(PageInfo<ModelPrintEmbroidery> srcPageInfo);

    ModelPrintEmbroideryAddDto entity2AddDto(ModelPrintEmbroidery entity);

    List<ModelPrintEmbroideryAddDto> postVoList2Dto(List<ModelPrintEmbroideryPostVo> source);

    List<ModelPrintEmbroideryModifyDto> putVoList2Dto(List<ModelPrintEmbroideryPutVo> source);

    List<ModelPrintEmbroidery> modifyDtoList2Entity(List<ModelPrintEmbroideryModifyDto> source);
}
