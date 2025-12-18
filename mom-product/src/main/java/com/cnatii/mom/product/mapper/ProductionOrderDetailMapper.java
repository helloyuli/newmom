package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderDetailViewDto;
import com.cnatii.mom.product.entity.ProductionOrderDetail;
import com.cnatii.mom.product.vo.input.ProductionOrderDetailPostVo;
import com.cnatii.mom.product.vo.input.ProductionOrderDetailPutVo;
import com.cnatii.mom.product.vo.output.ProductionOrderDetailGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产订单详情表 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionOrderDetailMapper {


    ProductionOrderDetailMapper INSTANCE = Mappers.getMapper(ProductionOrderDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderDetailAddDto }
     */
    ProductionOrderDetailAddDto postVo2Dto(ProductionOrderDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderDetail }
     */
    ProductionOrderDetail addDto2Entity(ProductionOrderDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderDetail }>
     */
    List<ProductionOrderDetail> addDtoList2Entity(List<ProductionOrderDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderDetailModifyDto }
     */
    ProductionOrderDetailModifyDto putVo2Dto(ProductionOrderDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderDetail }
     */
    ProductionOrderDetail modifyDto2Entity(ProductionOrderDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderDetailQueryDto }
     */
    ProductionOrderDetailQueryDto queryVo2Dto(ProductionOrderDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ProductionOrderDetailViewDto }
     */
    ProductionOrderDetailViewDto entity2ViewDto(ProductionOrderDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderDetailViewDto }>
     */
    List<ProductionOrderDetailViewDto> entityList2ViewDtoList(List<ProductionOrderDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProductionOrderDetailGetVo }
     */
    ProductionOrderDetailGetVo entity2Vo(ProductionOrderDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderDetailGetVo }>
     */
    List<ProductionOrderDetailGetVo> entityList2VoList(List<ProductionOrderDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ProductionOrderDetailGetVo }
     */
    ProductionOrderDetailGetVo viewDto2Vo(ProductionOrderDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderDetailGetVo }>
     */
    List<ProductionOrderDetailGetVo> viewDtoList2Vo(List<ProductionOrderDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductionOrderDetailViewDto }>
     */
    PageInfo<ProductionOrderDetailViewDto> entityPage2ViewPage(PageInfo<ProductionOrderDetail> source);
}
