package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankStationHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationHisViewDto;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.entity.RankStationHis;
import com.cnatii.mom.hanger.vo.input.RankStationHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位站位表-历史表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankStationHisMapper {

    RankStationHisMapper INSTANCE = Mappers.getMapper(RankStationHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationHisAddDto }
     */
    RankStationHisAddDto postVo2Dto(RankStationHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankStationHis }
     */
    RankStationHis addDto2Entity(RankStationHisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationHis }>
     */
    List<RankStationHis> addDtoList2Entity(List<RankStationHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationHisModifyDto }
     */
    RankStationHisModifyDto putVo2Dto(RankStationHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankStationHis }
     */
    RankStationHis modifyDto2Entity(RankStationHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationHisQueryDto }
     */
    RankStationHisQueryDto queryVo2Dto(RankStationHisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankStationHisViewDto }
     */
    RankStationHisViewDto entity2ViewDto(RankStationHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationHisViewDto }>
     */
    List<RankStationHisViewDto> entityList2ViewDtoList(List<RankStationHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankStationHisGetVo }
     */
    RankStationHisGetVo entity2Vo(RankStationHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationHisGetVo }>
     */
    List<RankStationHisGetVo> entityList2VoList(List<RankStationHis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankStationHisGetVo }
     */
    RankStationHisGetVo viewDto2Vo(RankStationHisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationHisGetVo }>
     */
    List<RankStationHisGetVo> viewDtoList2Vo(List<RankStationHisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankStationHisViewDto }>
     */
    PageInfo<RankStationHisViewDto> entityPage2ViewPage(PageInfo<RankStationHis> source);

}
