package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.YieldDayAddDto;
import com.cnatii.mom.common.hanger.dto.modify.YieldDayModifyDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldAnalysisViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayLineSumViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayStationSumViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.hanger.entity.YieldDay;
import com.cnatii.mom.hanger.vo.input.YieldDayPostVo;
import com.cnatii.mom.hanger.vo.input.YieldDayPutVo;
import com.cnatii.mom.hanger.vo.output.YieldDayLineSumGetVo;
import com.cnatii.mom.hanger.vo.output.YieldDayStationSumGetVo;
import com.cnatii.mom.hanger.vo.output.YieldDayGetVo;
import com.cnatii.mom.hanger.vo.query.YieldDayQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 日产量汇总表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YieldDayMapper {

    YieldDayMapper INSTANCE = Mappers.getMapper(YieldDayMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link YieldDayAddDto }
     */
    YieldDayAddDto postVo2Dto(YieldDayPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link YieldDay }
     */
    YieldDay addDto2Entity(YieldDayAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link YieldDay }>
     */
    List<YieldDay> addDtoList2Entity(List<YieldDayAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link YieldDayModifyDto }
     */
    YieldDayModifyDto putVo2Dto(YieldDayPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link YieldDay }
     */
    YieldDay modifyDto2Entity(YieldDayModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link YieldDayQueryDto }
     */
    YieldDayQueryDto queryVo2Dto(YieldDayQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link YieldDayViewDto }
     */
    YieldDayViewDto entity2ViewDto(YieldDay source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldDayViewDto }>
     */
    List<YieldDayViewDto> entityList2ViewDtoList(List<YieldDay> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link YieldDayGetVo }
     */
    YieldDayGetVo entity2Vo(YieldDay source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldDayGetVo }>
     */
    List<YieldDayGetVo> entityList2VoList(List<YieldDay> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link YieldDayGetVo }
     */
    YieldDayGetVo viewDto2Vo(YieldDayViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YieldDayGetVo }>
     */
    List<YieldDayGetVo> viewDtoList2Vo(List<YieldDayViewDto> source);

    /**
     * 视图行dto列表2vo
     *
     * @param source 来源
     * @return {@link List }<{@link YieldDayLineSumGetVo }>
     */
    List<YieldDayLineSumGetVo> viewLineDtoList2Vo(List<YieldDayLineSumViewDto> source);

    /**
     * 查看电台dto列表2vo
     *
     * @param source 来源
     * @return {@link List }<{@link YieldDayStationSumGetVo }>
     */
    List<YieldDayStationSumGetVo> viewStationDtoList2Vo(List<YieldDayStationSumViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YieldDayViewDto }>
     */
    PageInfo<YieldDayViewDto> entityPage2ViewPage(PageInfo<YieldDay> source);

}
