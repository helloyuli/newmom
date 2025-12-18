package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.StatSewingProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatSewingProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatSewingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatSewingProgressViewDto;
import com.cnatii.mom.pdm.entity.StatSewingProgress;
import com.cnatii.mom.pdm.vo.input.StatSewingProgressPostVo;
import com.cnatii.mom.pdm.vo.input.StatSewingProgressPutVo;
import com.cnatii.mom.pdm.vo.output.StatSewingProgressGetVo;
import com.cnatii.mom.pdm.vo.query.StatSewingProgressQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 缝制进度中间表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StatSewingProgressMapper {


    StatSewingProgressMapper INSTANCE = Mappers.getMapper(StatSewingProgressMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StatSewingProgressAddDto }
     */
    StatSewingProgressAddDto postVo2Dto(StatSewingProgressPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StatSewingProgress }
     */
    StatSewingProgress addDto2Entity(StatSewingProgressAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StatSewingProgress }>
     */
    List<StatSewingProgress> addDtoList2Entity(List<StatSewingProgressAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StatSewingProgressModifyDto }
     */
    StatSewingProgressModifyDto putVo2Dto(StatSewingProgressPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StatSewingProgress }
     */
    StatSewingProgress modifyDto2Entity(StatSewingProgressModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StatSewingProgressQueryDto }
     */
    StatSewingProgressQueryDto queryVo2Dto(StatSewingProgressQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link StatSewingProgressViewDto }
     */
    StatSewingProgressViewDto entity2ViewDto(StatSewingProgress source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatSewingProgressViewDto }>
     */
    List<StatSewingProgressViewDto> entityList2ViewDtoList(List<StatSewingProgress> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StatSewingProgressGetVo }
     */
    StatSewingProgressGetVo entity2Vo(StatSewingProgress source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatSewingProgressGetVo }>
     */
    List<StatSewingProgressGetVo> entityList2VoList(List<StatSewingProgress> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link StatSewingProgressGetVo }
     */
    StatSewingProgressGetVo viewDto2Vo(StatSewingProgressViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatSewingProgressGetVo }>
     */
    List<StatSewingProgressGetVo> viewDtoList2Vo(List<StatSewingProgressViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StatSewingProgressViewDto }>
     */
    PageInfo<StatSewingProgressViewDto> entityPage2ViewPage(PageInfo<StatSewingProgress> source);
}
