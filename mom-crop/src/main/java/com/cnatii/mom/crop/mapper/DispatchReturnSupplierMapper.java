package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.modify.DispatchReturnSupplierModifyDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.cnatii.mom.crop.entity.DispatchReturnSupplier;
import com.cnatii.mom.crop.vo.input.DispatchReturnSupplierPostVo;
import com.cnatii.mom.crop.vo.input.DispatchReturnSupplierPutVo;
import com.cnatii.mom.crop.vo.output.DispatchReturnSupplierGetVo;
import com.cnatii.mom.crop.vo.query.DispatchReturnSupplierQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片验片退供应商 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface DispatchReturnSupplierMapper {


    DispatchReturnSupplierMapper INSTANCE = Mappers.getMapper(DispatchReturnSupplierMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplierAddDto }
     */
    DispatchReturnSupplierAddDto postVo2Dto(DispatchReturnSupplierPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplier }
     */
    DispatchReturnSupplier addDto2Entity(DispatchReturnSupplierAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link DispatchReturnSupplier }>
     */
    List<DispatchReturnSupplier> addDtoList2Entity(List<DispatchReturnSupplierAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplierModifyDto }
     */
    DispatchReturnSupplierModifyDto putVo2Dto(DispatchReturnSupplierPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplier }
     */
    DispatchReturnSupplier modifyDto2Entity(DispatchReturnSupplierModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplierQueryDto }
     */
    DispatchReturnSupplierQueryDto queryVo2Dto(DispatchReturnSupplierQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplierViewDto }
     */
    DispatchReturnSupplierViewDto entity2ViewDto(DispatchReturnSupplier source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DispatchReturnSupplierViewDto }>
     */
    List<DispatchReturnSupplierViewDto> entityList2ViewDtoList(List<DispatchReturnSupplier> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplierGetVo }
     */
    DispatchReturnSupplierGetVo entity2Vo(DispatchReturnSupplier source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DispatchReturnSupplierGetVo }>
     */
    List<DispatchReturnSupplierGetVo> entityList2VoList(List<DispatchReturnSupplier> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link DispatchReturnSupplierGetVo }
     */
    DispatchReturnSupplierGetVo viewDto2Vo(DispatchReturnSupplierViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link DispatchReturnSupplierGetVo }>
     */
    List<DispatchReturnSupplierGetVo> viewDtoList2Vo(List<DispatchReturnSupplierViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DispatchReturnSupplierViewDto }>
     */
    PageInfo<DispatchReturnSupplierViewDto> entityPage2ViewPage(PageInfo<DispatchReturnSupplier> source);

    List<DispatchReturnSupplierAddDto> postListVo2DtoList(List<DispatchReturnSupplierPostVo> source);
}
