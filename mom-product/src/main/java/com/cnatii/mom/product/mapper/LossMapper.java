package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.LossAddDto;
import com.cnatii.mom.common.product.dto.modify.LossModifyDto;
import com.cnatii.mom.common.product.dto.query.LossQueryDto;
import com.cnatii.mom.common.product.dto.view.LossViewDto;
import com.cnatii.mom.product.entity.Loss;
import com.cnatii.mom.product.vo.input.LossPostVo;
import com.cnatii.mom.product.vo.input.LossPutVo;
import com.cnatii.mom.product.vo.output.LossGetVo;
import com.cnatii.mom.product.vo.query.LossQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface LossMapper {

    LossMapper INSTANCE = Mappers.getMapper(LossMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link LossAddDto }
     */
    LossAddDto postVo2Dto(LossPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Loss }
     */
    Loss addDto2Entity(LossAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Loss }>
     */
    List<Loss> addDtoList2Entity(List<LossAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link LossModifyDto }
     */
    LossModifyDto putVo2Dto(LossPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Loss }
     */
    Loss modifyDto2Entity(LossModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link LossQueryDto }
     */
    LossQueryDto queryVo2Dto(LossQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link LossViewDto }
     */
    LossViewDto entity2ViewDto(Loss source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link LossViewDto }>
     */
    List<LossViewDto> entityList2ViewDtoList(List<Loss> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link LossGetVo }
     */
    LossGetVo entity2Vo(Loss source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LossGetVo }>
     */
    List<LossGetVo> entityList2VoList(List<Loss> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link LossGetVo }
     */
    LossGetVo viewDto2Vo(LossViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link LossGetVo }>
     */
    List<LossGetVo> viewDtoList2Vo(List<LossViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link LossViewDto }>
     */
    PageInfo<LossViewDto> entityPage2ViewPage(PageInfo<Loss> source);

    /**
     * 修改dto-list2实体
     *
     * @param lossPutVoList 损失投入vo列表
     * @return {@link List }<{@link Loss }>
     */
    List<Loss> modifyDtoList2Entity(List<LossModifyDto> lossPutVoList);

}
