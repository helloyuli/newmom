package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.vo.input.ModelPartPostVo;
import com.cnatii.mom.product.vo.input.ModelPartPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModelPart;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModelPartConver;
import com.cnatii.mom.product.vo.output.ModelPartGetVo;
import com.cnatii.mom.product.vo.output.ModelProcessLibGetNewVo;
import com.cnatii.mom.product.vo.query.ModelPartQueryVo;
import com.github.pagehelper.PageInfo;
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
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPartAddDto }
     */
    ModelPartAddDto postVo2Dto(ModelPartPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelPart }
     */
    ModelPart addDto2Entity(ModelPartAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPart }>
     */
    List<ModelPart> addDtoList2Entity(List<ModelPartAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPartModifyDto }
     */
    ModelPartModifyDto putVo2Dto(ModelPartPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelPart }
     */
    ModelPart modifyDto2Entity(ModelPartModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelPartQueryDto }
     */
    ModelPartQueryDto queryVo2Dto(ModelPartQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelPartViewDto }
     */
    ModelPartViewDto entity2ViewDto(ModelPart source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPartViewDto }>
     */
    List<ModelPartViewDto> entityList2ViewDtoList(List<ModelPart> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelPartGetVo }
     */
    ModelPartGetVo entity2Vo(ModelPart source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPartGetVo }>
     */
    List<ModelPartGetVo> entityList2VoList(List<ModelPart> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelPartGetVo }
     */
    ModelPartGetVo viewDto2Vo(ModelPartViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelPartGetVo }>
     */
    List<ModelPartGetVo> viewDtoList2Vo(List<ModelPartViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelPartViewDto }>
     */
    PageInfo<ModelPartViewDto> entityPage2ViewPage(PageInfo<ModelPart> source);

    /**
     * 查看dto列表2新vo
     *
     * @param source 来源
     * @return {@link List }<{@link ModelProcessLibGetNewVo }>
     */
    List<ModelProcessLibGetNewVo> viewDtoList2NewVo(List<ModelProcessLibViewDto> source);

    /**
     * 转换vo2轻松vo
     *
     * @param source 来源
     * @return {@link List }<{@link EasyPoiModelPart }>
     */
    List<EasyPoiModelPart> converVo2EasyVo(List<EasyPoiModelPartConver> source);
}
