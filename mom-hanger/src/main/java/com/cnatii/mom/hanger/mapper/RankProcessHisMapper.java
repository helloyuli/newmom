package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessHisViewDto;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.entity.RankProcessHis;
import com.cnatii.mom.hanger.vo.input.RankProcessHisPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessHisPutVo;
import com.cnatii.mom.hanger.vo.output.RankProcessHisGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位工序表-历史表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankProcessHisMapper {

    RankProcessHisMapper INSTANCE = Mappers.getMapper(RankProcessHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessHisAddDto }
     */
    RankProcessHisAddDto postVo2Dto(RankProcessHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcessHis }
     */
    RankProcessHis addDto2Entity(RankProcessHisAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessHis }>
     */
    List<RankProcessHis> addDtoList2Entity(List<RankProcessHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessHisModifyDto }
     */
    RankProcessHisModifyDto putVo2Dto(RankProcessHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcessHis }
     */
    RankProcessHis modifyDto2Entity(RankProcessHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessHisQueryDto }
     */
    RankProcessHisQueryDto queryVo2Dto(RankProcessHisQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankProcessHisViewDto }
     */
    RankProcessHisViewDto entity2ViewDto(RankProcessHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessHisViewDto }>
     */
    List<RankProcessHisViewDto> entityList2ViewDtoList(List<RankProcessHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankProcessHisGetVo }
     */
    RankProcessHisGetVo entity2Vo(RankProcessHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessHisGetVo }>
     */
    List<RankProcessHisGetVo> entityList2VoList(List<RankProcessHis> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankProcessHisGetVo }
     */
    RankProcessHisGetVo viewDto2Vo(RankProcessHisViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessHisGetVo }>
     */
    List<RankProcessHisGetVo> viewDtoList2Vo(List<RankProcessHisViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankProcessHisViewDto }>
     */
    PageInfo<RankProcessHisViewDto> entityPage2ViewPage(PageInfo<RankProcessHis> source);

}
