package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MarkerPropBatchAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBatchModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBatchQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBatchViewDto;
import com.cnatii.mom.product.entity.MarkerPropBatch;
import com.cnatii.mom.product.vo.input.MarkerPropBatchPostVo;
import com.cnatii.mom.product.vo.input.MarkerPropBatchPutVo;
import com.cnatii.mom.product.vo.output.MarkerPropBatchGetVo;
import com.cnatii.mom.product.vo.query.MarkerPropBatchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 唛架配比批次表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MarkerPropBatchMapper {

    MarkerPropBatchMapper INSTANCE = Mappers.getMapper(MarkerPropBatchMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBatchAddDto }
     */
    MarkerPropBatchAddDto postVo2Dto(MarkerPropBatchPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropBatch }
     */
    MarkerPropBatch addDto2Entity(MarkerPropBatchAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBatch }>
     */
    List<MarkerPropBatch> addDtoList2Entity(List<MarkerPropBatchAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBatchModifyDto }
     */
    MarkerPropBatchModifyDto putVo2Dto(MarkerPropBatchPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MarkerPropBatch }
     */
    MarkerPropBatch modifyDto2Entity(MarkerPropBatchModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MarkerPropBatchQueryDto }
     */
    MarkerPropBatchQueryDto queryVo2Dto(MarkerPropBatchQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MarkerPropBatchViewDto }
     */
    MarkerPropBatchViewDto entity2ViewDto(MarkerPropBatch source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBatchViewDto }>
     */
    List<MarkerPropBatchViewDto> entityList2ViewDtoList(List<MarkerPropBatch> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropBatchGetVo }
     */
    MarkerPropBatchGetVo entity2Vo(MarkerPropBatch source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBatchGetVo }>
     */
    List<MarkerPropBatchGetVo> entityList2VoList(List<MarkerPropBatch> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MarkerPropBatchGetVo }
     */
    MarkerPropBatchGetVo viewDto2Vo(MarkerPropBatchViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MarkerPropBatchGetVo }>
     */
    List<MarkerPropBatchGetVo> viewDtoList2Vo(List<MarkerPropBatchViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MarkerPropBatchViewDto }>
     */
    PageInfo<MarkerPropBatchViewDto> entityPage2ViewPage(PageInfo<MarkerPropBatch> source);
}
