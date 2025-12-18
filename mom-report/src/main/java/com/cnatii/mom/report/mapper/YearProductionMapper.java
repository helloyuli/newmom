package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.cnatii.mom.report.entity.YearProduction;
import com.cnatii.mom.report.vo.input.YearProductionPostVo;
import com.cnatii.mom.report.vo.input.YearProductionPutVo;
import com.cnatii.mom.report.vo.output.YearProductionGetVo;
import com.cnatii.mom.report.vo.query.YearProductionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转换器
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface YearProductionMapper {

    YearProductionMapper INSTANCE = Mappers.getMapper(YearProductionMapper.class);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link YearProduction }
     */
    YearProduction addDto2Entity(YearProductionAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link YearProduction }>
     */
    List<YearProduction> addDtoList2Entity(List<YearProductionAddDto> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link YearProduction }
     */
    YearProduction modifyDto2Entity(YearProductionModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link YearProductionQueryDto }
     */
    YearProductionQueryDto queryVo2Dto(YearProductionQueryVo source);


    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link YearProductionViewDto }>
     */
    List<YearProductionViewDto> entityList2ViewDtoList(List<YearProduction> source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link YearProductionGetVo }>
     */
    List<YearProductionGetVo> viewDtoList2Vo(List<YearProductionViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link YearProductionViewDto }>
     */
    PageInfo<YearProductionViewDto> entityPage2ViewPage(PageInfo<YearProduction> source);
}
