package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankStationProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.vo.input.RankStationClearProcessVo;
import com.cnatii.mom.hanger.vo.input.RankStationProcessPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationProcessPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationProcessGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationProcessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位站位工序表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankStationProcessMapper {

    RankStationProcessMapper INSTANCE = Mappers.getMapper(RankStationProcessMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationProcessAddDto }
     */
    RankStationProcessAddDto postVo2Dto(RankStationProcessPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankStationProcess }
     */
    RankStationProcess addDto2Entity(RankStationProcessAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcess }>
     */
    List<RankStationProcess> addDtoList2Entity(List<RankStationProcessAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationProcessModifyDto }
     */
    RankStationProcessModifyDto putVo2Dto(RankStationProcessPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankStationProcess }
     */
    RankStationProcess modifyDto2Entity(RankStationProcessModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationProcessQueryDto }
     */
    RankStationProcessQueryDto queryVo2Dto(RankStationProcessQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankStationProcessViewDto }
     */
    RankStationProcessViewDto entity2ViewDto(RankStationProcess source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessViewDto }>
     */
    List<RankStationProcessViewDto> entityList2ViewDtoList(List<RankStationProcess> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankStationProcessGetVo }
     */
    RankStationProcessGetVo entity2Vo(RankStationProcess source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessGetVo }>
     */
    List<RankStationProcessGetVo> entityList2VoList(List<RankStationProcess> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankStationProcessGetVo }
     */
    RankStationProcessGetVo viewDto2Vo(RankStationProcessViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessGetVo }>
     */
    List<RankStationProcessGetVo> viewDtoList2Vo(List<RankStationProcessViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankStationProcessViewDto }>
     */
    PageInfo<RankStationProcessViewDto> entityPage2ViewPage(PageInfo<RankStationProcess> source);


    /**
     * 清除vo2 dto
     *
     * @param source 来源
     * @return {@link RankStationProcessModifyDto }
     */
    RankStationProcessModifyDto clearVo2Dto(RankStationClearProcessVo source);

    /**
     * 实体列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcess }>
     */
    List<RankStationProcess> entityList2EntityList(List<RankStationProcess> source);
}
