package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.SchedulingProductionAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingProductionModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingProductionQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingProductionViewDto;
import com.cnatii.mom.product.entity.SchedulingProduction;
import com.cnatii.mom.product.vo.input.SchedulingProductionPostVo;
import com.cnatii.mom.product.vo.input.SchedulingProductionPutVo;
import com.cnatii.mom.product.vo.output.SchedulingProductionGetVo;
import com.cnatii.mom.product.vo.query.SchedulingProductionQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 预排产数量 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SchedulingProductionMapper {

    SchedulingProductionMapper INSTANCE = Mappers.getMapper(SchedulingProductionMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SchedulingProductionAddDto }
     */
    SchedulingProductionAddDto postVo2Dto(SchedulingProductionPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SchedulingProduction }
     */
    SchedulingProduction addDto2Entity(SchedulingProductionAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProduction }>
     */
    List<SchedulingProduction> addDtoList2Entity(List<SchedulingProductionAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SchedulingProductionModifyDto }
     */
    SchedulingProductionModifyDto putVo2Dto(SchedulingProductionPutVo source);

    /**
     * 将列表vo2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProductionModifyDto }>
     */
    List<SchedulingProductionModifyDto> putListVo2DtoList(List<SchedulingProductionPutVo> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SchedulingProduction }
     */
    SchedulingProduction modifyDto2Entity(SchedulingProductionModifyDto source);

    /**
     * 修改dto列表2实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProduction }>
     */
    List<SchedulingProduction> modifyDtoList2EntityList(List<SchedulingProductionModifyDto> source);

    /**
     * 修改dto列表2 dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProductionAddDto }>
     */
    List<SchedulingProductionAddDto> modifyDtoList2DtoList(List<SchedulingProductionModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SchedulingProductionQueryDto }
     */
    SchedulingProductionQueryDto queryVo2Dto(SchedulingProductionQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SchedulingProductionViewDto }
     */
    SchedulingProductionViewDto entity2ViewDto(SchedulingProduction source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProductionViewDto }>
     */
    List<SchedulingProductionViewDto> entityList2ViewDtoList(List<SchedulingProduction> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SchedulingProductionGetVo }
     */
    SchedulingProductionGetVo entity2Vo(SchedulingProduction source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProductionGetVo }>
     */
    List<SchedulingProductionGetVo> entityList2VoList(List<SchedulingProduction> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SchedulingProductionGetVo }
     */
    SchedulingProductionGetVo viewDto2Vo(SchedulingProductionViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SchedulingProductionGetVo }>
     */
    List<SchedulingProductionGetVo> viewDtoList2Vo(List<SchedulingProductionViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SchedulingProductionViewDto }>
     */
    PageInfo<SchedulingProductionViewDto> entityPage2ViewPage(PageInfo<SchedulingProduction> source);
}
