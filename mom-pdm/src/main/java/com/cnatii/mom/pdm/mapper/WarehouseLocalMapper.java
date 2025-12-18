package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.WarehouseLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseLocalViewDto;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.cnatii.mom.pdm.vo.input.WarehouseLocalPostVo;
import com.cnatii.mom.pdm.vo.input.WarehouseLocalPutVo;
import com.cnatii.mom.pdm.vo.output.WarehouseLocalGetVo;
import com.cnatii.mom.pdm.vo.query.WarehouseLocalQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 库位维护表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarehouseLocalMapper {

    WarehouseLocalMapper INSTANCE = Mappers.getMapper(WarehouseLocalMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseLocalAddDto }
     */
    WarehouseLocalAddDto postVo2Dto(WarehouseLocalPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WarehouseLocal }
     */
    WarehouseLocal addDto2Entity(WarehouseLocalAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocal }>
     */
    List<WarehouseLocal> addDtoList2Entity(List<WarehouseLocalAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseLocalModifyDto }
     */
    WarehouseLocalModifyDto putVo2Dto(WarehouseLocalPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WarehouseLocal }
     */
    WarehouseLocal modifyDto2Entity(WarehouseLocalModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseLocalQueryDto }
     */
    WarehouseLocalQueryDto queryVo2Dto(WarehouseLocalQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WarehouseLocalViewDto }
     */
    WarehouseLocalViewDto entity2ViewDto(WarehouseLocal source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocalViewDto }>
     */
    List<WarehouseLocalViewDto> entityList2ViewDtoList(List<WarehouseLocal> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WarehouseLocalGetVo }
     */
    WarehouseLocalGetVo entity2Vo(WarehouseLocal source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocalGetVo }>
     */
    List<WarehouseLocalGetVo> entityList2VoList(List<WarehouseLocal> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WarehouseLocalGetVo }
     */
    WarehouseLocalGetVo viewDto2Vo(WarehouseLocalViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseLocalGetVo }>
     */
    List<WarehouseLocalGetVo> viewDtoList2Vo(List<WarehouseLocalViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WarehouseLocalViewDto }>
     */
    PageInfo<WarehouseLocalViewDto> entityPage2ViewPage(PageInfo<WarehouseLocal> source);
}
