package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingFlowLogAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingFlowLogModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingFlowLogQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingFlowLogViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingFlowLog;
import com.cnatii.mom.pdm.vo.input.SampleClothingFlowLogPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingFlowLogPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingFlowLogGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingFlowLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 样衣流向日志 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SampleClothingFlowLogMapper {

    SampleClothingFlowLogMapper INSTANCE = Mappers.getMapper(SampleClothingFlowLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLogAddDto }
     */
    SampleClothingFlowLogAddDto postVo2Dto(SampleClothingFlowLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLog }
     */
    SampleClothingFlowLog addDto2Entity(SampleClothingFlowLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingFlowLog }>
     */
    List<SampleClothingFlowLog> addDtoList2Entity(List<SampleClothingFlowLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLogModifyDto }
     */
    SampleClothingFlowLogModifyDto putVo2Dto(SampleClothingFlowLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLog }
     */
    SampleClothingFlowLog modifyDto2Entity(SampleClothingFlowLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLogQueryDto }
     */
    SampleClothingFlowLogQueryDto queryVo2Dto(SampleClothingFlowLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLogViewDto }
     */
    SampleClothingFlowLogViewDto entity2ViewDto(SampleClothingFlowLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingFlowLogViewDto }>
     */
    List<SampleClothingFlowLogViewDto> entityList2ViewDtoList(List<SampleClothingFlowLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLogGetVo }
     */
    SampleClothingFlowLogGetVo entity2Vo(SampleClothingFlowLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingFlowLogGetVo }>
     */
    List<SampleClothingFlowLogGetVo> entityList2VoList(List<SampleClothingFlowLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SampleClothingFlowLogGetVo }
     */
    SampleClothingFlowLogGetVo viewDto2Vo(SampleClothingFlowLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SampleClothingFlowLogGetVo }>
     */
    List<SampleClothingFlowLogGetVo> viewDtoList2Vo(List<SampleClothingFlowLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SampleClothingFlowLogViewDto }>
     */
    PageInfo<SampleClothingFlowLogViewDto> entityPage2ViewPage(PageInfo<SampleClothingFlowLog> source);
}
