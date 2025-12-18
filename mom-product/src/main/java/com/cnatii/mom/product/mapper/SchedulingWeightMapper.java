package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.SchedulingWeightAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingWeightModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingWeightQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingWeightViewDto;
import com.cnatii.mom.product.entity.SchedulingWeight;
import com.cnatii.mom.product.vo.input.SchedulingWeightPostVo;
import com.cnatii.mom.product.vo.input.SchedulingWeightPutVo;
import com.cnatii.mom.product.vo.output.SchedulingWeightGetVo;
import com.cnatii.mom.product.vo.query.SchedulingWeightQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 预排产权重 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SchedulingWeightMapper {

    SchedulingWeightMapper INSTANCE = Mappers.getMapper(SchedulingWeightMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SchedulingWeightAddDto }
     */
    SchedulingWeightAddDto postVo2Dto(SchedulingWeightPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SchedulingWeight }
     */
    SchedulingWeight addDto2Entity(SchedulingWeightAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeight }>
     */
    List<SchedulingWeight> addDtoList2Entity(List<SchedulingWeightAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SchedulingWeightModifyDto }
     */
    SchedulingWeightModifyDto putVo2Dto(SchedulingWeightPutVo source);

    /**
     * 将vo列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeightModifyDto }>
     */
    List<SchedulingWeightModifyDto> putVoList2DtoList(List<SchedulingWeightPutVo> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SchedulingWeight }
     */
    SchedulingWeight modifyDto2Entity(SchedulingWeightModifyDto source);

    /**
     * 修改dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeight }>
     */
    List<SchedulingWeight> modifyDtoList2EntityList(List<SchedulingWeightModifyDto> source);

    /**
     * 修改dto列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeightAddDto }>
     */
    List<SchedulingWeightAddDto> modifyDtoList2DtoList(List<SchedulingWeightModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SchedulingWeightQueryDto }
     */
    SchedulingWeightQueryDto queryVo2Dto(SchedulingWeightQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SchedulingWeightViewDto }
     */
    SchedulingWeightViewDto entity2ViewDto(SchedulingWeight source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeightViewDto }>
     */
    List<SchedulingWeightViewDto> entityList2ViewDtoList(List<SchedulingWeight> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SchedulingWeightGetVo }
     */
    SchedulingWeightGetVo entity2Vo(SchedulingWeight source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeightGetVo }>
     */
    List<SchedulingWeightGetVo> entityList2VoList(List<SchedulingWeight> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SchedulingWeightGetVo }
     */
    SchedulingWeightGetVo viewDto2Vo(SchedulingWeightViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingWeightGetVo }>
     */
    List<SchedulingWeightGetVo> viewDtoList2Vo(List<SchedulingWeightViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SchedulingWeightViewDto }>
     */
    PageInfo<SchedulingWeightViewDto> entityPage2ViewPage(PageInfo<SchedulingWeight> source);
}
