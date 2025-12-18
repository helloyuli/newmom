package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreProductionSampleAddDto;
import com.cnatii.mom.common.product.dto.modify.PreProductionSampleModifyDto;
import com.cnatii.mom.common.product.dto.query.PreProductionSampleQueryDto;
import com.cnatii.mom.common.product.dto.view.PreProductionSampleViewDto;
import com.cnatii.mom.product.entity.PreProductionSample;
import com.cnatii.mom.product.vo.input.PreProductionSamplePostVo;
import com.cnatii.mom.product.vo.input.PreProductionSamplePutVo;
import com.cnatii.mom.product.vo.output.PreProductionSampleGetVo;
import com.cnatii.mom.product.vo.query.PreProductionSampleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前样技术 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreProductionSampleMapper {


    PreProductionSampleMapper INSTANCE = Mappers.getMapper(PreProductionSampleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PreProductionSampleAddDto }
     */
    PreProductionSampleAddDto postVo2Dto(PreProductionSamplePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PreProductionSample }
     */
    PreProductionSample addDto2Entity(PreProductionSampleAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PreProductionSample }>
     */
    List<PreProductionSample> addDtoList2Entity(List<PreProductionSampleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PreProductionSampleModifyDto }
     */
    PreProductionSampleModifyDto putVo2Dto(PreProductionSamplePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PreProductionSample }
     */
    PreProductionSample modifyDto2Entity(PreProductionSampleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PreProductionSampleQueryDto }
     */
    PreProductionSampleQueryDto queryVo2Dto(PreProductionSampleQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PreProductionSampleViewDto }
     */
    PreProductionSampleViewDto entity2ViewDto(PreProductionSample source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreProductionSampleViewDto }>
     */
    List<PreProductionSampleViewDto> entityList2ViewDtoList(List<PreProductionSample> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PreProductionSampleGetVo }
     */
    PreProductionSampleGetVo entity2Vo(PreProductionSample source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreProductionSampleGetVo }>
     */
    List<PreProductionSampleGetVo> entityList2VoList(List<PreProductionSample> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PreProductionSampleGetVo }
     */
    PreProductionSampleGetVo viewDto2Vo(PreProductionSampleViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreProductionSampleGetVo }>
     */
    List<PreProductionSampleGetVo> viewDtoList2Vo(List<PreProductionSampleViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PreProductionSampleViewDto }>
     */
    PageInfo<PreProductionSampleViewDto> entityPage2ViewPage(PageInfo<PreProductionSample> source);
}
