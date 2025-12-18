package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.StatOrderStageProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatOrderStageProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatOrderStageProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatOrderStageProgressViewDto;
import com.cnatii.mom.pdm.entity.StatOrderStageProgress;
import com.cnatii.mom.pdm.vo.input.StatOrderStageProgressPostVo;
import com.cnatii.mom.pdm.vo.input.StatOrderStageProgressPutVo;
import com.cnatii.mom.pdm.vo.output.StatOrderStageProgressGetVo;
import com.cnatii.mom.pdm.vo.query.StatOrderStageProgressQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 订单阶段进度中间表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StatOrderStageProgressMapper {


    StatOrderStageProgressMapper INSTANCE = Mappers.getMapper(StatOrderStageProgressMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StatOrderStageProgressAddDto }
     */
    StatOrderStageProgressAddDto postVo2Dto(StatOrderStageProgressPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StatOrderStageProgress }
     */
    StatOrderStageProgress addDto2Entity(StatOrderStageProgressAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StatOrderStageProgress }>
     */
    List<StatOrderStageProgress> addDtoList2Entity(List<StatOrderStageProgressAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StatOrderStageProgressModifyDto }
     */
    StatOrderStageProgressModifyDto putVo2Dto(StatOrderStageProgressPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StatOrderStageProgress }
     */
    StatOrderStageProgress modifyDto2Entity(StatOrderStageProgressModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StatOrderStageProgressQueryDto }
     */
    StatOrderStageProgressQueryDto queryVo2Dto(StatOrderStageProgressQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link StatOrderStageProgressViewDto }
     */
    StatOrderStageProgressViewDto entity2ViewDto(StatOrderStageProgress source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatOrderStageProgressViewDto }>
     */
    List<StatOrderStageProgressViewDto> entityList2ViewDtoList(List<StatOrderStageProgress> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StatOrderStageProgressGetVo }
     */
    StatOrderStageProgressGetVo entity2Vo(StatOrderStageProgress source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatOrderStageProgressGetVo }>
     */
    List<StatOrderStageProgressGetVo> entityList2VoList(List<StatOrderStageProgress> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link StatOrderStageProgressGetVo }
     */
    StatOrderStageProgressGetVo viewDto2Vo(StatOrderStageProgressViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatOrderStageProgressGetVo }>
     */
    List<StatOrderStageProgressGetVo> viewDtoList2Vo(List<StatOrderStageProgressViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StatOrderStageProgressViewDto }>
     */
    PageInfo<StatOrderStageProgressViewDto> entityPage2ViewPage(PageInfo<StatOrderStageProgress> source);
}
