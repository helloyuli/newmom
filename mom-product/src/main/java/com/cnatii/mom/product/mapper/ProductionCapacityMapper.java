package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.ProductionCapacityAddDto;
import com.cnatii.mom.product.dto.modify.ProductionCapacityModifyDto;
import com.cnatii.mom.product.dto.query.ProductionCapacityQueryDto;
import com.cnatii.mom.product.dto.view.ProductionCapacityViewDto;
import com.cnatii.mom.product.entity.ProductionCapacity;
import com.cnatii.mom.product.vo.input.ProductionCapacityPostVo;
import com.cnatii.mom.product.vo.input.ProductionCapacityPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiProductionCapacityViewDto;
import com.cnatii.mom.product.vo.output.ProductionCapacityGetVo;
import com.cnatii.mom.product.vo.query.ProductionCapacityQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产产能表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionCapacityMapper {


    ProductionCapacityMapper INSTANCE = Mappers.getMapper(ProductionCapacityMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionCapacityAddDto }
     */
    ProductionCapacityAddDto postVo2Dto(ProductionCapacityPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionCapacity }
     */
    ProductionCapacity addDto2Entity(ProductionCapacityAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionCapacity }>
     */
    List<ProductionCapacity> addDtoList2Entity(List<ProductionCapacityAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionCapacityModifyDto }
     */
    ProductionCapacityModifyDto putVo2Dto(ProductionCapacityPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionCapacity }
     */
    ProductionCapacity modifyDto2Entity(ProductionCapacityModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionCapacityQueryDto }
     */
    ProductionCapacityQueryDto queryVo2Dto(ProductionCapacityQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ProductionCapacityViewDto }
     */
    ProductionCapacityViewDto entity2ViewDto(ProductionCapacity source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionCapacityViewDto }>
     */
    List<ProductionCapacityViewDto> entityList2ViewDtoList(List<ProductionCapacity> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProductionCapacityGetVo }
     */
    ProductionCapacityGetVo entity2Vo(ProductionCapacity source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionCapacityGetVo }>
     */
    List<ProductionCapacityGetVo> entityList2VoList(List<ProductionCapacity> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ProductionCapacityGetVo }
     */
    ProductionCapacityGetVo viewDto2Vo(ProductionCapacityViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionCapacityGetVo }>
     */
    List<ProductionCapacityGetVo> viewDtoList2Vo(List<ProductionCapacityViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductionCapacityViewDto }>
     */
    PageInfo<ProductionCapacityViewDto> entityPage2ViewPage(PageInfo<ProductionCapacity> source);

    /**
     * viewDto列表转easyPoiView列表
     *
     * @param exportDataList 来源
     * @return {@link List }<{@link EasyPoiProductionCapacityViewDto }>
     */
    List<EasyPoiProductionCapacityViewDto> viewList2EasyPoiViewList(List<ProductionCapacityViewDto> exportDataList);
}
