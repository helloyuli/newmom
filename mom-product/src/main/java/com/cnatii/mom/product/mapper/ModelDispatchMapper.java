package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ModelDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchViewDto;
import com.cnatii.mom.product.entity.ModelDispatch;
import com.cnatii.mom.product.vo.input.ModelDispatchPostVo;
import com.cnatii.mom.product.vo.input.ModelDispatchPutVo;
import com.cnatii.mom.product.vo.output.ModelDispatchGetVo;
import com.cnatii.mom.product.vo.query.ModelDispatchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式信息-派工 转换器
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelDispatchMapper {

    ModelDispatchMapper INSTANCE = Mappers.getMapper(ModelDispatchMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDispatchAddDto }
     */
    ModelDispatchAddDto postVo2Dto(ModelDispatchPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDispatch }
     */
    ModelDispatch addDto2Entity(ModelDispatchAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatch }>
     */
    List<ModelDispatch> addDtoList2Entity(List<ModelDispatchAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDispatchModifyDto }
     */
    ModelDispatchModifyDto putVo2Dto(ModelDispatchPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelDispatch }
     */
    ModelDispatch modifyDto2Entity(ModelDispatchModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelDispatchQueryDto }
     */
    ModelDispatchQueryDto queryVo2Dto(ModelDispatchQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelDispatchViewDto }
     */
    ModelDispatchViewDto entity2ViewDto(ModelDispatch source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchViewDto }>
     */
    List<ModelDispatchViewDto> entityList2ViewDtoList(List<ModelDispatch> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelDispatchGetVo }
     */
    ModelDispatchGetVo entity2Vo(ModelDispatch source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchGetVo }>
     */
    List<ModelDispatchGetVo> entityList2VoList(List<ModelDispatch> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelDispatchGetVo }
     */
    ModelDispatchGetVo viewDto2Vo(ModelDispatchViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelDispatchGetVo }>
     */
    List<ModelDispatchGetVo> viewDtoList2Vo(List<ModelDispatchViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelDispatchViewDto }>
     */
    PageInfo<ModelDispatchViewDto> entityPage2ViewPage(PageInfo<ModelDispatch> source);
}
