package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowLogViewDto;
import com.cnatii.mom.hanger.entity.RankProcessFlowLog;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowLogPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessFlowLogPutVo;
import com.cnatii.mom.hanger.vo.output.RankProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessFlowLogQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式工序流日志表 转换器
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankProcessFlowLogMapper {

    RankProcessFlowLogMapper INSTANCE = Mappers.getMapper(RankProcessFlowLogMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessFlowLogAddDto }
     */
    RankProcessFlowLogAddDto postVo2Dto(RankProcessFlowLogPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcessFlowLog }
     */
    RankProcessFlowLog addDto2Entity(RankProcessFlowLogAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowLog }>
     */
    List<RankProcessFlowLog> addDtoList2Entity(List<RankProcessFlowLogAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessFlowLogModifyDto }
     */
    RankProcessFlowLogModifyDto putVo2Dto(RankProcessFlowLogPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcessFlowLog }
     */
    RankProcessFlowLog modifyDto2Entity(RankProcessFlowLogModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessFlowLogQueryDto }
     */
    RankProcessFlowLogQueryDto queryVo2Dto(RankProcessFlowLogQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankProcessFlowLogViewDto }
     */
    RankProcessFlowLogViewDto entity2ViewDto(RankProcessFlowLog source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowLogViewDto }>
     */
    List<RankProcessFlowLogViewDto> entityList2ViewDtoList(List<RankProcessFlowLog> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankProcessFlowLogGetVo }
     */
    RankProcessFlowLogGetVo entity2Vo(RankProcessFlowLog source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowLogGetVo }>
     */
    List<RankProcessFlowLogGetVo> entityList2VoList(List<RankProcessFlowLog> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankProcessFlowLogGetVo }
     */
    RankProcessFlowLogGetVo viewDto2Vo(RankProcessFlowLogViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessFlowLogGetVo }>
     */
    List<RankProcessFlowLogGetVo> viewDtoList2Vo(List<RankProcessFlowLogViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankProcessFlowLogViewDto }>
     */
    PageInfo<RankProcessFlowLogViewDto> entityPage2ViewPage(PageInfo<RankProcessFlowLog> source);

    /**
     * 查看vo2add dto
     *
     * @param flowLogViewDto 流日志视图dto
     * @return {@link RankProcessFlowLogAddDto }
     */
    RankProcessFlowLogAddDto viewVo2addDto(RankProcessFlowLogViewDto flowLogViewDto);
}
