package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.cnatii.mom.product.entity.ProductionOrder;
import com.cnatii.mom.product.vo.input.ProductionOrderPostVo;
import com.cnatii.mom.product.vo.input.ProductionOrderPutVo;
import com.cnatii.mom.product.vo.output.ProductionOrderGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产订单表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionOrderMapper {


    ProductionOrderMapper INSTANCE = Mappers.getMapper(ProductionOrderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderAddDto }
     */
    ProductionOrderAddDto postVo2Dto(ProductionOrderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrder }
     */
    ProductionOrder addDto2Entity(ProductionOrderAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrder }>
     */
    List<ProductionOrder> addDtoList2Entity(List<ProductionOrderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderModifyDto }
     */
    ProductionOrderModifyDto putVo2Dto(ProductionOrderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrder }
     */
    ProductionOrder modifyDto2Entity(ProductionOrderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderQueryDto }
     */
    @Mappings({
            @Mapping(source = "quarterDictionaryDetailCode", target = "quarterCode")
    })
    ProductionOrderQueryDto queryVo2Dto(ProductionOrderQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ProductionOrderViewDto }
     */
    ProductionOrderViewDto entity2ViewDto(ProductionOrder source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderViewDto }>
     */
    List<ProductionOrderViewDto> entityList2ViewDtoList(List<ProductionOrder> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProductionOrderGetVo }
     */
    ProductionOrderGetVo entity2Vo(ProductionOrder source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderGetVo }>
     */
    List<ProductionOrderGetVo> entityList2VoList(List<ProductionOrder> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ProductionOrderGetVo }
     */
    ProductionOrderGetVo viewDto2Vo(ProductionOrderViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderGetVo }>
     */
    List<ProductionOrderGetVo> viewDtoList2Vo(List<ProductionOrderViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductionOrderViewDto }>
     */
    PageInfo<ProductionOrderViewDto> entityPage2ViewPage(PageInfo<ProductionOrder> source);
}
