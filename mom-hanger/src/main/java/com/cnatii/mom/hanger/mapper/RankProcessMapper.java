package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessViewDto;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.vo.input.RankProcessChangLineTypeVo;
import com.cnatii.mom.hanger.vo.input.RankProcessPostVo;
import com.cnatii.mom.hanger.vo.input.RankProcessPutVo;
import com.cnatii.mom.hanger.vo.output.RankProcessGetVo;
import com.cnatii.mom.hanger.vo.query.RankProcessQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位工序表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankProcessMapper {

    RankProcessMapper INSTANCE = Mappers.getMapper(RankProcessMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessAddDto }
     */
    RankProcessAddDto postVo2Dto(RankProcessPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcess }
     */
    RankProcess addDto2Entity(RankProcessAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcess }>
     */
    List<RankProcess> addDtoList2Entity(List<RankProcessAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessModifyDto }
     */
    RankProcessModifyDto putVo2Dto(RankProcessPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankProcess }
     */
    RankProcess modifyDto2Entity(RankProcessModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankProcessQueryDto }
     */
    RankProcessQueryDto queryVo2Dto(RankProcessQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankProcessViewDto }
     */
    RankProcessViewDto entity2ViewDto(RankProcess source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessViewDto }>
     */
    List<RankProcessViewDto> entityList2ViewDtoList(List<RankProcess> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankProcessGetVo }
     */
    RankProcessGetVo entity2Vo(RankProcess source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessGetVo }>
     */
    List<RankProcessGetVo> entityList2VoList(List<RankProcess> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankProcessGetVo }
     */
    RankProcessGetVo viewDto2Vo(RankProcessViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankProcessGetVo }>
     */
    List<RankProcessGetVo> viewDtoList2Vo(List<RankProcessViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankProcessViewDto }>
     */
    PageInfo<RankProcessViewDto> entityPage2ViewPage(PageInfo<RankProcess> source);

}
