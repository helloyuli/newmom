package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.cnatii.mom.hanger.entity.RankStation;
import com.cnatii.mom.hanger.vo.input.RankStationAddProcessVo;
import com.cnatii.mom.hanger.vo.input.RankStationPostVo;
import com.cnatii.mom.hanger.vo.input.RankStationPutVo;
import com.cnatii.mom.hanger.vo.output.RankStationGetVo;
import com.cnatii.mom.hanger.vo.query.RankStationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 人机排位站位表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RankStationMapper {

    RankStationMapper INSTANCE = Mappers.getMapper(RankStationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationAddDto }
     */
    RankStationAddDto postVo2Dto(RankStationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RankStation }
     */
    RankStation addDto2Entity(RankStationAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RankStation }>
     */
    List<RankStation> addDtoList2Entity(List<RankStationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationModifyDto }
     */
    RankStationModifyDto putVo2Dto(RankStationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RankStation }
     */
    RankStation modifyDto2Entity(RankStationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RankStationQueryDto }
     */
    RankStationQueryDto queryVo2Dto(RankStationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RankStationViewDto }
     */
    RankStationViewDto entity2ViewDto(RankStation source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationViewDto }>
     */
    List<RankStationViewDto> entityList2ViewDtoList(List<RankStation> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RankStationGetVo }
     */
    RankStationGetVo entity2Vo(RankStation source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationGetVo }>
     */
    List<RankStationGetVo> entityList2VoList(List<RankStation> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RankStationGetVo }
     */
    RankStationGetVo viewDto2Vo(RankStationViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RankStationGetVo }>
     */
    List<RankStationGetVo> viewDtoList2Vo(List<RankStationViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RankStationViewDto }>
     */
    PageInfo<RankStationViewDto> entityPage2ViewPage(PageInfo<RankStation> source);

    /**
     * 查看dto2实体
     *
     * @param source 来源
     * @return {@link RankStation }
     */
    RankStation viewDto2Entity(RankStationViewDto source);

    /**
     * 添加进程vo2 dto
     *
     * @param source 来源
     * @return {@link RankStationModifyDto }
     */
    RankStationModifyDto addProcessVo2Dto(RankStationAddProcessVo source);
}
