package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.WorkTeamPersonAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamPersonModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamPersonViewDto;
import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.cnatii.mom.pdm.vo.input.WorkTeamPersonPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPersonPutVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamPersonGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamPersonQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 班组人员表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorkTeamPersonMapper {

    WorkTeamPersonMapper INSTANCE = Mappers.getMapper(WorkTeamPersonMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WorkTeamPersonAddDto }
     */
    WorkTeamPersonAddDto postVo2Dto(WorkTeamPersonPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WorkTeamPerson }
     */
    WorkTeamPerson addDto2Entity(WorkTeamPersonAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamPerson }>
     */
    List<WorkTeamPerson> addDtoList2Entity(List<WorkTeamPersonAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WorkTeamPersonModifyDto }
     */
    WorkTeamPersonModifyDto putVo2Dto(WorkTeamPersonPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WorkTeamPerson }
     */
    WorkTeamPerson modifyDto2Entity(WorkTeamPersonModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WorkTeamPersonQueryDto }
     */
    WorkTeamPersonQueryDto queryVo2Dto(WorkTeamPersonQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WorkTeamPersonViewDto }
     */
    WorkTeamPersonViewDto entity2ViewDto(WorkTeamPerson source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamPersonViewDto }>
     */
    List<WorkTeamPersonViewDto> entityList2ViewDtoList(List<WorkTeamPerson> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WorkTeamPersonGetVo }
     */
    WorkTeamPersonGetVo entity2Vo(WorkTeamPerson source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamPersonGetVo }>
     */
    List<WorkTeamPersonGetVo> entityList2VoList(List<WorkTeamPerson> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WorkTeamPersonGetVo }
     */
    WorkTeamPersonGetVo viewDto2Vo(WorkTeamPersonViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkTeamPersonGetVo }>
     */
    List<WorkTeamPersonGetVo> viewDtoList2Vo(List<WorkTeamPersonViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WorkTeamPersonViewDto }>
     */
    PageInfo<WorkTeamPersonViewDto> entityPage2ViewPage(PageInfo<WorkTeamPerson> source);

    /**
     * 后vo列表2 dto
     *
     * @param workTeamPersonList 工作组人员列表
     * @return {@link List }<{@link WorkTeamPersonAddDto }>
     */
    List<WorkTeamPersonAddDto> postVoList2Dto(List<WorkTeamPersonPostVo> workTeamPersonList);
}
