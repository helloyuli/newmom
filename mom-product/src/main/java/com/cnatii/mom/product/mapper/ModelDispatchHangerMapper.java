package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelDispatchHangerAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchHangerModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchHangerQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.product.entity.ModelDispatchHanger;
import com.cnatii.mom.product.vo.input.ModelDispatchHangerPostVo;
import com.cnatii.mom.product.vo.input.ModelDispatchHangerPutVo;
import com.cnatii.mom.product.vo.output.ModelDispatchHangerGetVo;
import com.cnatii.mom.product.vo.query.ModelDispatchHangerQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式信息-车缝派工 转换器
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelDispatchHangerMapper {

    ModelDispatchHangerMapper INSTANCE = Mappers.getMapper(ModelDispatchHangerMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDispatchHangerAddDto }
     */
    ModelDispatchHangerAddDto postVo2Dto(ModelDispatchHangerPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDispatchHanger }
     */
    ModelDispatchHanger addDto2Entity(ModelDispatchHangerAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchHanger }>
     */
    List<ModelDispatchHanger> addDtoList2Entity(List<ModelDispatchHangerAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDispatchHangerModifyDto }
     */
    ModelDispatchHangerModifyDto putVo2Dto(ModelDispatchHangerPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDispatchHanger }
     */
    ModelDispatchHanger modifyDto2Entity(ModelDispatchHangerModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDispatchHangerQueryDto }
     */
    ModelDispatchHangerQueryDto queryVo2Dto(ModelDispatchHangerQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelDispatchHangerViewDto }
     */
    ModelDispatchHangerViewDto entity2ViewDto(ModelDispatchHanger source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    List<ModelDispatchHangerViewDto> entityList2ViewDtoList(List<ModelDispatchHanger> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelDispatchHangerGetVo }
     */
    ModelDispatchHangerGetVo entity2Vo(ModelDispatchHanger source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchHangerGetVo }>
     */
    List<ModelDispatchHangerGetVo> entityList2VoList(List<ModelDispatchHanger> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelDispatchHangerGetVo }
     */
    ModelDispatchHangerGetVo viewDto2Vo(ModelDispatchHangerViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchHangerGetVo }>
     */
    List<ModelDispatchHangerGetVo> viewDtoList2Vo(List<ModelDispatchHangerViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelDispatchHangerViewDto }>
     */
    PageInfo<ModelDispatchHangerViewDto> entityPage2ViewPage(PageInfo<ModelDispatchHanger> source);
}
