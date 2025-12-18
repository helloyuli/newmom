package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProductionOrderHisAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderHisModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderHisViewDto;
import com.cnatii.mom.product.entity.ProductionOrderHis;
import com.cnatii.mom.product.vo.input.ProductionOrderHisPostVo;
import com.cnatii.mom.product.vo.input.ProductionOrderHisPutVo;
import com.cnatii.mom.product.vo.output.ProductionOrderHisGetVo;
import com.cnatii.mom.product.vo.query.ProductionOrderHisQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产订单变更记录 转换器
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProductionOrderHisMapper {


    ProductionOrderHisMapper INSTANCE = Mappers.getMapper(ProductionOrderHisMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderHisAddDto }
     */
    ProductionOrderHisAddDto postVo2Dto(ProductionOrderHisPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderHis }
     */
    ProductionOrderHis addDto2Entity(ProductionOrderHisAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderHis }>
     */
    List<ProductionOrderHis> addDtoList2Entity(List<ProductionOrderHisAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderHisModifyDto }
     */
    ProductionOrderHisModifyDto putVo2Dto(ProductionOrderHisPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProductionOrderHis }
     */
    ProductionOrderHis modifyDto2Entity(ProductionOrderHisModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProductionOrderHisQueryDto }
     */
    ProductionOrderHisQueryDto queryVo2Dto(ProductionOrderHisQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link ProductionOrderHisViewDto }
     */
    ProductionOrderHisViewDto entity2ViewDto(ProductionOrderHis source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderHisViewDto }>
     */
    List<ProductionOrderHisViewDto> entityList2ViewDtoList(List<ProductionOrderHis> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProductionOrderHisGetVo }
     */
    ProductionOrderHisGetVo entity2Vo(ProductionOrderHis source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderHisGetVo }>
     */
    List<ProductionOrderHisGetVo> entityList2VoList(List<ProductionOrderHis> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link ProductionOrderHisGetVo }
     */
    ProductionOrderHisGetVo viewDto2Vo(ProductionOrderHisViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProductionOrderHisGetVo }>
     */
    List<ProductionOrderHisGetVo> viewDtoList2Vo(List<ProductionOrderHisViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProductionOrderHisViewDto }>
     */
    PageInfo<ProductionOrderHisViewDto> entityPage2ViewPage(PageInfo<ProductionOrderHis> source);
}
