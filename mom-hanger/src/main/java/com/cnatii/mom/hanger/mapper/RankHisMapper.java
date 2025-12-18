package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankHisViewDto;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.entity.RankHis;
import com.cnatii.mom.hanger.vo.input.RankHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位主表-历史表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankHisMapper {

    RankHisMapper INSTANCE = Mappers.getMapper(RankHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankHisAddDto }
     */
    RankHisAddDto postVo2Dto(RankHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankHis }
     */
    RankHis addDto2Entity(RankHisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankHis }>
     */
    List<RankHis> addDtoList2Entity(List<RankHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankHisModifyDto }
     */
    RankHisModifyDto putVo2Dto(RankHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankHis }
     */
    RankHis modifyDto2Entity(RankHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankHisQueryDto }
     */
    RankHisQueryDto queryVo2Dto(RankHisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankHisViewDto }
     */
    RankHisViewDto entity2ViewDto(RankHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankHisViewDto }>
     */
    List<RankHisViewDto> entityList2ViewDtoList(List<RankHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankHisGetVo }
     */
    RankHisGetVo entity2Vo(RankHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankHisGetVo }>
     */
    List<RankHisGetVo> entityList2VoList(List<RankHis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankHisGetVo }
     */
    RankHisGetVo viewDto2Vo(RankHisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankHisGetVo }>
     */
    List<RankHisGetVo> viewDtoList2Vo(List<RankHisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankHisViewDto }>
     */
    PageInfo<RankHisViewDto> entityPage2ViewPage(PageInfo<RankHis> source);

}
