package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataSupplierAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSupplierModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.data.entity.Supplier;
import com.cnatii.mom.data.vo.input.DataSupplierPostVo;
import com.cnatii.mom.data.vo.input.DataSupplierPutVo;
import com.cnatii.mom.data.vo.output.DataSupplierGetVo;
import com.cnatii.mom.data.vo.query.DataSupplierQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 供应商信息维护 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DataSupplierMapper {

    DataSupplierMapper INSTANCE = Mappers.getMapper(DataSupplierMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataSupplierAddDto }
     */
    DataSupplierAddDto postVo2Dto(DataSupplierPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Supplier }
     */
    Supplier addDto2Entity(DataSupplierAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Supplier }>
     */
    List<Supplier> addDtoList2Entity(List<DataSupplierAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataSupplierModifyDto }
     */
    DataSupplierModifyDto putVo2Dto(DataSupplierPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Supplier }
     */
    Supplier modifyDto2Entity(DataSupplierModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataSupplierQueryDto }
     */
    DataSupplierQueryDto queryVo2Dto(DataSupplierQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataSupplierViewDto }
     */
    DataSupplierViewDto entity2ViewDto(Supplier source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataSupplierViewDto }>
     */
    List<DataSupplierViewDto> entityList2ViewDtoList(List<Supplier> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DataSupplierGetVo }
     */
    DataSupplierGetVo entity2Vo(Supplier source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataSupplierGetVo }>
     */
    List<DataSupplierGetVo> entityList2VoList(List<Supplier> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link DataSupplierGetVo }
     */
    DataSupplierGetVo viewDto2Vo(DataSupplierViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataSupplierGetVo }>
     */
    List<DataSupplierGetVo> viewDtoList2Vo(List<DataSupplierViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataSupplierViewDto }>
     */
    PageInfo<DataSupplierViewDto> entityPage2ViewPage(PageInfo<Supplier> source);
}
