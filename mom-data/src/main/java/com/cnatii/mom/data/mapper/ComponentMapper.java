package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataComponentAddDto;
import com.cnatii.mom.common.data.dto.modify.DataComponentModifyDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.data.entity.Component;
import com.cnatii.mom.data.vo.input.ComponentPostVo;
import com.cnatii.mom.data.vo.input.ComponentPutVo;
import com.cnatii.mom.data.vo.output.ComponentGetVo;
import com.cnatii.mom.data.vo.query.ComponentQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 部件 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ComponentMapper {

    ComponentMapper INSTANCE = Mappers.getMapper(ComponentMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataComponentAddDto }
     */
    DataComponentAddDto postVo2Dto(ComponentPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Component }
     */
    Component addDto2Entity(DataComponentAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Component }>
     */
    List<Component> addDtoList2Entity(List<DataComponentAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataComponentModifyDto }
     */
    DataComponentModifyDto putVo2Dto(ComponentPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Component }
     */
    Component modifyDto2Entity(DataComponentModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataComponentQueryDto }
     */
    DataComponentQueryDto queryVo2Dto(ComponentQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataComponentViewDto }
     */
    DataComponentViewDto entity2ViewDto(Component source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataComponentViewDto }>
     */
    List<DataComponentViewDto> entityList2ViewDtoList(List<Component> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ComponentGetVo }
     */
    ComponentGetVo entity2Vo(Component source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ComponentGetVo }>
     */
    List<ComponentGetVo> entityList2VoList(List<Component> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ComponentGetVo }
     */
    ComponentGetVo viewDto2Vo(DataComponentViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ComponentGetVo }>
     */
    List<ComponentGetVo> viewDtoList2Vo(List<DataComponentViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataComponentViewDto }>
     */
    PageInfo<DataComponentViewDto> entityPage2ViewPage(PageInfo<Component> source);
}
