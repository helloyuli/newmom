package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.cnatii.mom.pdm.entity.AgencyMonthWages;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesPostVo;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesPutVo;
import com.cnatii.mom.pdm.vo.output.AgencyMonthWagesGetVo;
import com.cnatii.mom.pdm.vo.poi.EasyAgencyMonthWagesVo;
import com.cnatii.mom.pdm.vo.query.AgencyMonthWagesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 研发机构月工资表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AgencyMonthWagesMapper {


    AgencyMonthWagesMapper INSTANCE = Mappers.getMapper(AgencyMonthWagesMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AgencyMonthWagesAddDto }
     */
    AgencyMonthWagesAddDto postVo2Dto(AgencyMonthWagesPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AgencyMonthWages }
     */
    AgencyMonthWages addDto2Entity(AgencyMonthWagesAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AgencyMonthWages }>
     */
    List<AgencyMonthWages> addDtoList2Entity(List<AgencyMonthWagesAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AgencyMonthWagesModifyDto }
     */
    AgencyMonthWagesModifyDto putVo2Dto(AgencyMonthWagesPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AgencyMonthWages }
     */
    AgencyMonthWages modifyDto2Entity(AgencyMonthWagesModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AgencyMonthWagesQueryDto }
     */
    AgencyMonthWagesQueryDto queryVo2Dto(AgencyMonthWagesQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link AgencyMonthWagesViewDto }
     */
    AgencyMonthWagesViewDto entity2ViewDto(AgencyMonthWages source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencyMonthWagesViewDto }>
     */
    List<AgencyMonthWagesViewDto> entityList2ViewDtoList(List<AgencyMonthWages> source);

    /**
     * 实体列表转换AddDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencyMonthWagesViewDto }>
     */
    List<AgencyMonthWagesAddDto> entityList2AddDtoList(List<AgencyMonthWages> source);


    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AgencyMonthWagesGetVo }
     */
    AgencyMonthWagesGetVo entity2Vo(AgencyMonthWages source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencyMonthWagesGetVo }>
     */
    List<AgencyMonthWagesGetVo> entityList2VoList(List<AgencyMonthWages> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link AgencyMonthWagesGetVo }
     */
    AgencyMonthWagesGetVo viewDto2Vo(AgencyMonthWagesViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AgencyMonthWagesGetVo }>
     */
    List<AgencyMonthWagesGetVo> viewDtoList2Vo(List<AgencyMonthWagesViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AgencyMonthWagesViewDto }>
     */
    PageInfo<AgencyMonthWagesViewDto> entityPage2ViewPage(PageInfo<AgencyMonthWages> source);


    /**
     *  entity列表转easyVo列表
     *
     * @param source  来源
     * @return {@link List }<{@link EasyAgencyMonthWagesVo }>
     */
    List<EasyAgencyMonthWagesVo> entityList2EasyVoList(List<AgencyMonthWages> source);


}
