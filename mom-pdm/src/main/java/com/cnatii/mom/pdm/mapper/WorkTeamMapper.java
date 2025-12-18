package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.WorkTeamAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.cnatii.mom.pdm.entity.WorkTeam;
import com.cnatii.mom.pdm.vo.input.WorkTeamPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPutVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 班组管理表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorkTeamMapper {

    WorkTeamMapper INSTANCE = Mappers.getMapper(WorkTeamMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WorkTeamAddDto }
     */
    WorkTeamAddDto postVo2Dto(WorkTeamPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WorkTeam }
     */
    WorkTeam addDto2Entity(WorkTeamAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeam }>
     */
    List<WorkTeam> addDtoList2Entity(List<WorkTeamAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WorkTeamModifyDto }
     */
    WorkTeamModifyDto putVo2Dto(WorkTeamPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WorkTeam }
     */
    WorkTeam modifyDto2Entity(WorkTeamModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WorkTeamQueryDto }
     */
    WorkTeamQueryDto queryVo2Dto(WorkTeamQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WorkTeamViewDto }
     */
    WorkTeamViewDto entity2ViewDto(WorkTeam source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamViewDto }>
     */
    List<WorkTeamViewDto> entityList2ViewDtoList(List<WorkTeam> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WorkTeamGetVo }
     */
    WorkTeamGetVo entity2Vo(WorkTeam source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamGetVo }>
     */
    List<WorkTeamGetVo> entityList2VoList(List<WorkTeam> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WorkTeamGetVo }
     */
    WorkTeamGetVo viewDto2Vo(WorkTeamViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamGetVo }>
     */
    List<WorkTeamGetVo> viewDtoList2Vo(List<WorkTeamViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WorkTeamViewDto }>
     */
    PageInfo<WorkTeamViewDto> entityPage2ViewPage(PageInfo<WorkTeam> source);
}
