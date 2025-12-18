package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankStationProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessHisViewDto;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.cnatii.mom.hanger.entity.RankStationProcessHis;
import com.cnatii.mom.hanger.vo.input.RankStationProcessHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationProcessHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationProcessHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationProcessHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位站位工序表-历史表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankStationProcessHisMapper {

    RankStationProcessHisMapper INSTANCE = Mappers.getMapper(RankStationProcessHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationProcessHisAddDto }
     */
    RankStationProcessHisAddDto postVo2Dto(RankStationProcessHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankStationProcessHis }
     */
    RankStationProcessHis addDto2Entity(RankStationProcessHisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessHis }>
     */
    List<RankStationProcessHis> addDtoList2Entity(List<RankStationProcessHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationProcessHisModifyDto }
     */
    RankStationProcessHisModifyDto putVo2Dto(RankStationProcessHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankStationProcessHis }
     */
    RankStationProcessHis modifyDto2Entity(RankStationProcessHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationProcessHisQueryDto }
     */
    RankStationProcessHisQueryDto queryVo2Dto(RankStationProcessHisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankStationProcessHisViewDto }
     */
    RankStationProcessHisViewDto entity2ViewDto(RankStationProcessHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessHisViewDto }>
     */
    List<RankStationProcessHisViewDto> entityList2ViewDtoList(List<RankStationProcessHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankStationProcessHisGetVo }
     */
    RankStationProcessHisGetVo entity2Vo(RankStationProcessHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessHisGetVo }>
     */
    List<RankStationProcessHisGetVo> entityList2VoList(List<RankStationProcessHis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankStationProcessHisGetVo }
     */
    RankStationProcessHisGetVo viewDto2Vo(RankStationProcessHisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationProcessHisGetVo }>
     */
    List<RankStationProcessHisGetVo> viewDtoList2Vo(List<RankStationProcessHisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankStationProcessHisViewDto }>
     */
    PageInfo<RankStationProcessHisViewDto> entityPage2ViewPage(PageInfo<RankStationProcessHis> source);

}
