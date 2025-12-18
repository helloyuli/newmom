package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankLogViewDto;
import com.cnatii.mom.hanger.entity.RankLog;
import com.cnatii.mom.hanger.vo.input.RankLogPostVo;
import com.cnatii.mom.hanger.vo.input.RankLogPutVo;
import com.cnatii.mom.hanger.vo.output.RankLogGetVo;
import com.cnatii.mom.hanger.vo.query.RankLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位日志表 转换器
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankLogMapper {

    RankLogMapper INSTANCE = Mappers.getMapper(RankLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankLogAddDto }
     */
    RankLogAddDto postVo2Dto(RankLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankLog }
     */
    RankLog addDto2Entity(RankLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankLog }>
     */
    List<RankLog> addDtoList2Entity(List<RankLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankLogModifyDto }
     */
    RankLogModifyDto putVo2Dto(RankLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankLog }
     */
    RankLog modifyDto2Entity(RankLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankLogQueryDto }
     */
    RankLogQueryDto queryVo2Dto(RankLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankLogViewDto }
     */
    RankLogViewDto entity2ViewDto(RankLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankLogViewDto }>
     */
    List<RankLogViewDto> entityList2ViewDtoList(List<RankLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankLogGetVo }
     */
    RankLogGetVo entity2Vo(RankLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankLogGetVo }>
     */
    List<RankLogGetVo> entityList2VoList(List<RankLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankLogGetVo }
     */
    RankLogGetVo viewDto2Vo(RankLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankLogGetVo }>
     */
    List<RankLogGetVo> viewDtoList2Vo(List<RankLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankLogViewDto }>
     */
    PageInfo<RankLogViewDto> entityPage2ViewPage(PageInfo<RankLog> source);
}
