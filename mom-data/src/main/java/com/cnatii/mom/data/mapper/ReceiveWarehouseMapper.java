package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataReceiveWarehouseAddDto;
import com.cnatii.mom.common.data.dto.modify.DataReceiveWarehouseModifyDto;
import com.cnatii.mom.common.data.dto.query.DataReceiveWarehouseQueryDto;
import com.cnatii.mom.common.data.dto.view.DataReceiveWarehouseViewDto;
import com.cnatii.mom.data.entity.ReceiveWarehouse;
import com.cnatii.mom.data.vo.input.ReceiveWarehousePostVo;
import com.cnatii.mom.data.vo.input.ReceiveWarehousePutVo;
import com.cnatii.mom.data.vo.output.ReceiveWarehouseGetVo;
import com.cnatii.mom.data.vo.query.ReceiveWarehouseQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 收货仓 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ReceiveWarehouseMapper {

    ReceiveWarehouseMapper INSTANCE = Mappers.getMapper(ReceiveWarehouseMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataReceiveWarehouseAddDto }
     */
    DataReceiveWarehouseAddDto postVo2Dto(ReceiveWarehousePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ReceiveWarehouse }
     */
    ReceiveWarehouse addDto2Entity(DataReceiveWarehouseAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ReceiveWarehouse }>
     */
    List<ReceiveWarehouse> addDtoList2Entity(List<DataReceiveWarehouseAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataReceiveWarehouseModifyDto }
     */
    DataReceiveWarehouseModifyDto putVo2Dto(ReceiveWarehousePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ReceiveWarehouse }
     */
    ReceiveWarehouse modifyDto2Entity(DataReceiveWarehouseModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataReceiveWarehouseQueryDto }
     */
    DataReceiveWarehouseQueryDto queryVo2Dto(ReceiveWarehouseQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataReceiveWarehouseViewDto }
     */
    DataReceiveWarehouseViewDto entity2ViewDto(ReceiveWarehouse source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataReceiveWarehouseViewDto }>
     */
    List<DataReceiveWarehouseViewDto> entityList2ViewDtoList(List<ReceiveWarehouse> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ReceiveWarehouseGetVo }
     */
    ReceiveWarehouseGetVo entity2Vo(ReceiveWarehouse source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReceiveWarehouseGetVo }>
     */
    List<ReceiveWarehouseGetVo> entityList2VoList(List<ReceiveWarehouse> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ReceiveWarehouseGetVo }
     */
    ReceiveWarehouseGetVo viewDto2Vo(DataReceiveWarehouseViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ReceiveWarehouseGetVo }>
     */
    List<ReceiveWarehouseGetVo> viewDtoList2Vo(List<DataReceiveWarehouseViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataReceiveWarehouseViewDto }>
     */
    PageInfo<DataReceiveWarehouseViewDto> entityPage2ViewPage(PageInfo<ReceiveWarehouse> source);
}
