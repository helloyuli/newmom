package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.QuarterlyCapacityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.QuarterlyCapacityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.QuarterlyCapacityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.QuarterlyCapacityViewDto;
import com.cnatii.mom.pdm.entity.QuarterlyCapacity;
import com.cnatii.mom.pdm.vo.input.QuarterlyCapacityPostVo;
import com.cnatii.mom.pdm.vo.input.QuarterlyCapacityPutVo;
import com.cnatii.mom.pdm.vo.output.QuarterlyCapacityGetVo;
import com.cnatii.mom.pdm.vo.query.QuarterlyCapacityQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 开发季度产能表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QuarterlyCapacityMapper {


    QuarterlyCapacityMapper INSTANCE = Mappers.getMapper(QuarterlyCapacityMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QuarterlyCapacityAddDto }
     */
    QuarterlyCapacityAddDto postVo2Dto(QuarterlyCapacityPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QuarterlyCapacity }
     */
    QuarterlyCapacity addDto2Entity(QuarterlyCapacityAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QuarterlyCapacity }>
     */
    List<QuarterlyCapacity> addDtoList2Entity(List<QuarterlyCapacityAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link QuarterlyCapacityModifyDto }
     */
    QuarterlyCapacityModifyDto putVo2Dto(QuarterlyCapacityPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link QuarterlyCapacity }
     */
    QuarterlyCapacity modifyDto2Entity(QuarterlyCapacityModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link QuarterlyCapacityQueryDto }
     */
    QuarterlyCapacityQueryDto queryVo2Dto(QuarterlyCapacityQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link QuarterlyCapacityViewDto }
     */
    QuarterlyCapacityViewDto entity2ViewDto(QuarterlyCapacity source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QuarterlyCapacityViewDto }>
     */
    List<QuarterlyCapacityViewDto> entityList2ViewDtoList(List<QuarterlyCapacity> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QuarterlyCapacityGetVo }
     */
    QuarterlyCapacityGetVo entity2Vo(QuarterlyCapacity source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QuarterlyCapacityGetVo }>
     */
    List<QuarterlyCapacityGetVo> entityList2VoList(List<QuarterlyCapacity> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link QuarterlyCapacityGetVo }
     */
    QuarterlyCapacityGetVo viewDto2Vo(QuarterlyCapacityViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QuarterlyCapacityGetVo }>
     */
    List<QuarterlyCapacityGetVo> viewDtoList2Vo(List<QuarterlyCapacityViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QuarterlyCapacityViewDto }>
     */
    PageInfo<QuarterlyCapacityViewDto> entityPage2ViewPage(PageInfo<QuarterlyCapacity> source);
}
