package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.TeamPositioningAddDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningViewDto;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.cnatii.mom.product.vo.input.TeamPositioningPostVo;
import com.cnatii.mom.product.vo.input.TeamPositioningPutVo;
import com.cnatii.mom.product.vo.output.TeamPositioningGetVo;
import com.cnatii.mom.product.vo.query.TeamPositioningQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 班组定位 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TeamPositioningMapper {

    TeamPositioningMapper INSTANCE = Mappers.getMapper(TeamPositioningMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link TeamPositioningAddDto }
     */
    TeamPositioningAddDto postVo2Dto(TeamPositioningPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link TeamPositioning }
     */
    TeamPositioning addDto2Entity(TeamPositioningAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link TeamPositioning }>
     */
    List<TeamPositioning> addDtoList2Entity(List<TeamPositioningAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link TeamPositioningModifyDto }
     */
    TeamPositioningModifyDto putVo2Dto(TeamPositioningPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link TeamPositioning }
     */
    TeamPositioning modifyDto2Entity(TeamPositioningModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link TeamPositioningQueryDto }
     */
    TeamPositioningQueryDto queryVo2Dto(TeamPositioningQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link TeamPositioningViewDto }
     */
    TeamPositioningViewDto entity2ViewDto(TeamPositioning source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link TeamPositioningViewDto }>
     */
    List<TeamPositioningViewDto> entityList2ViewDtoList(List<TeamPositioning> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TeamPositioningGetVo }
     */
    TeamPositioningGetVo entity2Vo(TeamPositioning source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TeamPositioningGetVo }>
     */
    List<TeamPositioningGetVo> entityList2VoList(List<TeamPositioning> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link TeamPositioningGetVo }
     */
    TeamPositioningGetVo viewDto2Vo(TeamPositioningViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TeamPositioningGetVo }>
     */
    List<TeamPositioningGetVo> viewDtoList2Vo(List<TeamPositioningViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link TeamPositioningViewDto }>
     */
    PageInfo<TeamPositioningViewDto> entityPage2ViewPage(PageInfo<TeamPositioning> source);

    /**
     * 将vo列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link TeamPositioningModifyDto }>
     */
    List<TeamPositioningModifyDto> putVoList2DtoList(List<TeamPositioningPutVo> source);
}
