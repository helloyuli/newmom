package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.StatWorkProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatWorkProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatWorkProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatWorkProgressViewDto;
import com.cnatii.mom.pdm.entity.StatWorkProgress;
import com.cnatii.mom.pdm.vo.input.StatWorkProgressPostVo;
import com.cnatii.mom.pdm.vo.input.StatWorkProgressPutVo;
import com.cnatii.mom.pdm.vo.output.StatWorkProgressGetVo;
import com.cnatii.mom.pdm.vo.query.StatWorkProgressQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作进度统计中间表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StatWorkProgressMapper {


    StatWorkProgressMapper INSTANCE = Mappers.getMapper(StatWorkProgressMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StatWorkProgressAddDto }
     */
    StatWorkProgressAddDto postVo2Dto(StatWorkProgressPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StatWorkProgress }
     */
    StatWorkProgress addDto2Entity(StatWorkProgressAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StatWorkProgress }>
     */
    List<StatWorkProgress> addDtoList2Entity(List<StatWorkProgressAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StatWorkProgressModifyDto }
     */
    StatWorkProgressModifyDto putVo2Dto(StatWorkProgressPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StatWorkProgress }
     */
    StatWorkProgress modifyDto2Entity(StatWorkProgressModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StatWorkProgressQueryDto }
     */
    StatWorkProgressQueryDto queryVo2Dto(StatWorkProgressQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link StatWorkProgressViewDto }
     */
    StatWorkProgressViewDto entity2ViewDto(StatWorkProgress source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatWorkProgressViewDto }>
     */
    List<StatWorkProgressViewDto> entityList2ViewDtoList(List<StatWorkProgress> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StatWorkProgressGetVo }
     */
    StatWorkProgressGetVo entity2Vo(StatWorkProgress source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatWorkProgressGetVo }>
     */
    List<StatWorkProgressGetVo> entityList2VoList(List<StatWorkProgress> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link StatWorkProgressGetVo }
     */
    StatWorkProgressGetVo viewDto2Vo(StatWorkProgressViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StatWorkProgressGetVo }>
     */
    List<StatWorkProgressGetVo> viewDtoList2Vo(List<StatWorkProgressViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StatWorkProgressViewDto }>
     */
    PageInfo<StatWorkProgressViewDto> entityPage2ViewPage(PageInfo<StatWorkProgress> source);
}
