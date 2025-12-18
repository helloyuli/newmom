package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseViewDto;
import com.cnatii.mom.wms.entity.Warehouse;
import com.cnatii.mom.wms.vo.input.WarehousePostVo;
import com.cnatii.mom.wms.vo.input.WarehousePutVo;
import com.cnatii.mom.wms.vo.output.WarehouseGetVo;
import com.cnatii.mom.wms.vo.query.WarehouseQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS仓库表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WarehouseMapper {

    WarehouseMapper INSTANCE = Mappers.getMapper(WarehouseMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseAddDto }
     */
    WarehouseAddDto postVo2Dto(WarehousePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Warehouse }
     */
    Warehouse addDto2Entity(WarehouseAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Warehouse }>
     */
    List<Warehouse> addDtoList2Entity(List<WarehouseAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseModifyDto }
     */
    WarehouseModifyDto putVo2Dto(WarehousePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Warehouse }
     */
    Warehouse modifyDto2Entity(WarehouseModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WarehouseQueryDto }
     */
    WarehouseQueryDto queryVo2Dto(WarehouseQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WarehouseViewDto }
     */
    WarehouseViewDto entity2ViewDto(Warehouse source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseViewDto }>
     */
    List<WarehouseViewDto> entityList2ViewDtoList(List<Warehouse> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WarehouseGetVo }
     */
    WarehouseGetVo entity2Vo(Warehouse source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseGetVo }>
     */
    List<WarehouseGetVo> entityList2VoList(List<Warehouse> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WarehouseGetVo }
     */
    WarehouseGetVo viewDto2Vo(WarehouseViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WarehouseGetVo }>
     */
    List<WarehouseGetVo> viewDtoList2Vo(List<WarehouseViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WarehouseViewDto }>
     */
    PageInfo<WarehouseViewDto> entityPage2ViewPage(PageInfo<Warehouse> source);
}
