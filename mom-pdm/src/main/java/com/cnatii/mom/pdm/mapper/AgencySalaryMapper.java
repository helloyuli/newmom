package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.AgencySalaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencySalaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencySalaryViewDto;
import com.cnatii.mom.pdm.entity.AgencySalary;
import com.cnatii.mom.pdm.vo.input.AgencySalaryPostVo;
import com.cnatii.mom.pdm.vo.input.AgencySalaryPutVo;
import com.cnatii.mom.pdm.vo.output.AgencySalaryGetVo;
import com.cnatii.mom.pdm.vo.query.AgencySalaryQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 研发机构薪资表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AgencySalaryMapper {


    AgencySalaryMapper INSTANCE = Mappers.getMapper(AgencySalaryMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AgencySalaryAddDto }
     */
    AgencySalaryAddDto postVo2Dto(AgencySalaryPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AgencySalary }
     */
    AgencySalary addDto2Entity(AgencySalaryAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AgencySalary }>
     */
    List<AgencySalary> addDtoList2Entity(List<AgencySalaryAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AgencySalaryModifyDto }
     */
    AgencySalaryModifyDto putVo2Dto(AgencySalaryPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AgencySalary }
     */
    AgencySalary modifyDto2Entity(AgencySalaryModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AgencySalaryQueryDto }
     */
    AgencySalaryQueryDto queryVo2Dto(AgencySalaryQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link AgencySalaryViewDto }
     */
    AgencySalaryViewDto entity2ViewDto(AgencySalary source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencySalaryViewDto }>
     */
    List<AgencySalaryViewDto> entityList2ViewDtoList(List<AgencySalary> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AgencySalaryGetVo }
     */
    AgencySalaryGetVo entity2Vo(AgencySalary source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencySalaryGetVo }>
     */
    List<AgencySalaryGetVo> entityList2VoList(List<AgencySalary> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link AgencySalaryGetVo }
     */
    AgencySalaryGetVo viewDto2Vo(AgencySalaryViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencySalaryGetVo }>
     */
    List<AgencySalaryGetVo> viewDtoList2Vo(List<AgencySalaryViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AgencySalaryViewDto }>
     */
    PageInfo<AgencySalaryViewDto> entityPage2ViewPage(PageInfo<AgencySalary> source);
}
