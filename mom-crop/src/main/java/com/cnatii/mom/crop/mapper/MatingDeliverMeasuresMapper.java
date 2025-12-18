package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresViewDto;
import com.cnatii.mom.crop.entity.MatingDeliverMeasures;
import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresPostVo;
import com.cnatii.mom.crop.vo.input.MatingDeliverMeasuresPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverMeasuresGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverMeasuresQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 配套交接尺码配套数表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MatingDeliverMeasuresMapper {


    MatingDeliverMeasuresMapper INSTANCE = Mappers.getMapper(MatingDeliverMeasuresMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresAddDto }
     */
    MatingDeliverMeasuresAddDto postVo2Dto(MatingDeliverMeasuresPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasures }
     */
    MatingDeliverMeasures addDto2Entity(MatingDeliverMeasuresAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasures }>
     */
    List<MatingDeliverMeasures> addDtoList2Entity(List<MatingDeliverMeasuresAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresModifyDto }
     */
    MatingDeliverMeasuresModifyDto putVo2Dto(MatingDeliverMeasuresPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasures }
     */
    MatingDeliverMeasures modifyDto2Entity(MatingDeliverMeasuresModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresQueryDto }
     */
    MatingDeliverMeasuresQueryDto queryVo2Dto(MatingDeliverMeasuresQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresViewDto }
     */
    MatingDeliverMeasuresViewDto entity2ViewDto(MatingDeliverMeasures source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresViewDto }>
     */
    List<MatingDeliverMeasuresViewDto> entityList2ViewDtoList(List<MatingDeliverMeasures> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresGetVo }
     */
    MatingDeliverMeasuresGetVo entity2Vo(MatingDeliverMeasures source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresGetVo }>
     */
    List<MatingDeliverMeasuresGetVo> entityList2VoList(List<MatingDeliverMeasures> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MatingDeliverMeasuresGetVo }
     */
    MatingDeliverMeasuresGetVo viewDto2Vo(MatingDeliverMeasuresViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MatingDeliverMeasuresGetVo }>
     */
    List<MatingDeliverMeasuresGetVo> viewDtoList2Vo(List<MatingDeliverMeasuresViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MatingDeliverMeasuresViewDto }>
     */
    PageInfo<MatingDeliverMeasuresViewDto> entityPage2ViewPage(PageInfo<MatingDeliverMeasures> source);
}
