package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.hanger.entity.KanbanMaintain;
import com.cnatii.mom.hanger.vo.input.KanbanMaintainPostVo;
import com.cnatii.mom.hanger.vo.input.KanbanMaintainPutVo;
import com.cnatii.mom.hanger.vo.output.KanbanMaintainGetVo;
import com.cnatii.mom.hanger.vo.query.KanbanMaintainQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 看板数据维护 转换器
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface KanbanMaintainMapper {

    KanbanMaintainMapper INSTANCE = Mappers.getMapper(KanbanMaintainMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link KanbanMaintainAddDto }
     */
    KanbanMaintainAddDto postVo2Dto(KanbanMaintainPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link KanbanMaintain }
     */
    KanbanMaintain addDto2Entity(KanbanMaintainAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintain }>
     */
    List<KanbanMaintain> addDtoList2Entity(List<KanbanMaintainAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link KanbanMaintainModifyDto }
     */
    KanbanMaintainModifyDto putVo2Dto(KanbanMaintainPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link KanbanMaintain }
     */
    KanbanMaintain modifyDto2Entity(KanbanMaintainModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link KanbanMaintainQueryDto }
     */
    KanbanMaintainQueryDto queryVo2Dto(KanbanMaintainQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link KanbanMaintainViewDto }
     */
    KanbanMaintainViewDto entity2ViewDto(KanbanMaintain source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainViewDto }>
     */
    List<KanbanMaintainViewDto> entityList2ViewDtoList(List<KanbanMaintain> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link KanbanMaintainGetVo }
     */
    KanbanMaintainGetVo entity2Vo(KanbanMaintain source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainGetVo }>
     */
    List<KanbanMaintainGetVo> entityList2VoList(List<KanbanMaintain> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link KanbanMaintainGetVo }
     */
    KanbanMaintainGetVo viewDto2Vo(KanbanMaintainViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link KanbanMaintainGetVo }>
     */
    List<KanbanMaintainGetVo> viewDtoList2Vo(List<KanbanMaintainViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link KanbanMaintainViewDto }>
     */
    PageInfo<KanbanMaintainViewDto> entityPage2ViewPage(PageInfo<KanbanMaintain> source);
}
