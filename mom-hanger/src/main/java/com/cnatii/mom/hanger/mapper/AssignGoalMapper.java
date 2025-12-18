package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.AssignGoalAddDto;
import com.cnatii.mom.common.hanger.dto.modify.AssignGoalModifyDto;
import com.cnatii.mom.common.hanger.dto.query.AssignGoalQueryDto;
import com.cnatii.mom.common.hanger.dto.view.AssignGoalViewDto;
import com.cnatii.mom.hanger.entity.AssignGoal;
import com.cnatii.mom.hanger.vo.input.AssignGoalPostVo;
import com.cnatii.mom.hanger.vo.input.AssignGoalPutVo;
import com.cnatii.mom.hanger.vo.output.AssignGoalGetVo;
import com.cnatii.mom.hanger.vo.query.AssignGoalQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂指定打站记录表 转换器
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AssignGoalMapper {

    AssignGoalMapper INSTANCE = Mappers.getMapper(AssignGoalMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AssignGoalAddDto }
     */
    AssignGoalAddDto postVo2Dto(AssignGoalPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AssignGoal }
     */
    AssignGoal addDto2Entity(AssignGoalAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AssignGoal }>
     */
    List<AssignGoal> addDtoList2Entity(List<AssignGoalAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AssignGoalModifyDto }
     */
    AssignGoalModifyDto putVo2Dto(AssignGoalPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AssignGoal }
     */
    AssignGoal modifyDto2Entity(AssignGoalModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AssignGoalQueryDto }
     */
    AssignGoalQueryDto queryVo2Dto(AssignGoalQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AssignGoalViewDto }
     */
    AssignGoalViewDto entity2ViewDto(AssignGoal source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AssignGoalViewDto }>
     */
    List<AssignGoalViewDto> entityList2ViewDtoList(List<AssignGoal> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AssignGoalGetVo }
     */
    AssignGoalGetVo entity2Vo(AssignGoal source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AssignGoalGetVo }>
     */
    List<AssignGoalGetVo> entityList2VoList(List<AssignGoal> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link AssignGoalGetVo }
     */
    AssignGoalGetVo viewDto2Vo(AssignGoalViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AssignGoalGetVo }>
     */
    List<AssignGoalGetVo> viewDtoList2Vo(List<AssignGoalViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AssignGoalViewDto }>
     */
    PageInfo<AssignGoalViewDto> entityPage2ViewPage(PageInfo<AssignGoal> source);
}
