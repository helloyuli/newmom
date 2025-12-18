package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ShippingOrderAddDto;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.product.entity.ShippingOrder;
import com.cnatii.mom.product.vo.input.ShippingOrderDetailsExcelPutVo;
import com.cnatii.mom.product.vo.input.ShippingOrderPostVo;
import com.cnatii.mom.product.vo.input.ShippingOrderPutVo;
import com.cnatii.mom.product.vo.output.ShippingOrderGetVo;
import com.cnatii.mom.product.vo.query.ShippingOrderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 发货单主表 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ShippingOrderMapper {

    ShippingOrderMapper INSTANCE = Mappers.getMapper(ShippingOrderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ShippingOrderAddDto }
     */
    ShippingOrderAddDto postVo2Dto(ShippingOrderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ShippingOrder }
     */
    ShippingOrder addDto2Entity(ShippingOrderAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrder }>
     */
    List<ShippingOrder> addDtoList2Entity(List<ShippingOrderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ShippingOrderModifyDto }
     */
    ShippingOrderModifyDto putVo2Dto(ShippingOrderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ShippingOrder }
     */
    ShippingOrder modifyDto2Entity(ShippingOrderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ShippingOrderQueryDto }
     */
    ShippingOrderQueryDto queryVo2Dto(ShippingOrderQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ShippingOrderViewDto }
     */
    ShippingOrderViewDto entity2ViewDto(ShippingOrder source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderViewDto }>
     */
    List<ShippingOrderViewDto> entityList2ViewDtoList(List<ShippingOrder> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ShippingOrderGetVo }
     */
    ShippingOrderGetVo entity2Vo(ShippingOrder source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderGetVo }>
     */
    List<ShippingOrderGetVo> entityList2VoList(List<ShippingOrder> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ShippingOrderGetVo }
     */
    ShippingOrderGetVo viewDto2Vo(ShippingOrderViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ShippingOrderGetVo }>
     */
    List<ShippingOrderGetVo> viewDtoList2Vo(List<ShippingOrderViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ShippingOrderViewDto }>
     */
    PageInfo<ShippingOrderViewDto> entityPage2ViewPage(PageInfo<ShippingOrder> source);
}
