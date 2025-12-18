package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.HangerWorktionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerWorktionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerWorktionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerWorktionViewDto;
import com.cnatii.mom.hanger.entity.Worktion;
import com.cnatii.mom.hanger.vo.input.WorktionPostVo;
import com.cnatii.mom.hanger.vo.input.WorktionPutVo;
import com.cnatii.mom.hanger.vo.output.WorktionGetVo;
import com.cnatii.mom.hanger.vo.query.WorktionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂工位管理 转换器
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorktionMapper {

    WorktionMapper INSTANCE = Mappers.getMapper(WorktionMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link HangerWorktionAddDto }
     */
    HangerWorktionAddDto postVo2Dto(WorktionPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Worktion }
     */
    Worktion addDto2Entity(HangerWorktionAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Worktion }>
     */
    List<Worktion> addDtoList2Entity(List<HangerWorktionAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link HangerWorktionModifyDto }
     */
    HangerWorktionModifyDto putVo2Dto(WorktionPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Worktion }
     */
    Worktion modifyDto2Entity(HangerWorktionModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link HangerWorktionQueryDto }
     */
    HangerWorktionQueryDto queryVo2Dto(WorktionQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link HangerWorktionViewDto }
     */
    HangerWorktionViewDto entity2ViewDto(Worktion source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HangerWorktionViewDto }>
     */
    List<HangerWorktionViewDto> entityList2ViewDtoList(List<Worktion> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WorktionGetVo }
     */
    WorktionGetVo entity2Vo(Worktion source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorktionGetVo }>
     */
    List<WorktionGetVo> entityList2VoList(List<Worktion> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WorktionGetVo }
     */
    WorktionGetVo viewDto2Vo(HangerWorktionViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorktionGetVo }>
     */
    List<WorktionGetVo> viewDtoList2Vo(List<HangerWorktionViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerWorktionViewDto }>
     */
    PageInfo<HangerWorktionViewDto> entityPage2ViewPage(PageInfo<Worktion> source);
}
