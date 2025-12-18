package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.ProcurementOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcurementOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcurementOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcurementOrderViewDto;
import com.cnatii.mom.product.entity.ProcurementOrder;
import com.cnatii.mom.product.vo.input.ProcurementOrderPostVo;
import com.cnatii.mom.product.vo.input.ProcurementOrderPutVo;
import com.cnatii.mom.product.vo.output.ProcurementOrderGetVo;
import com.cnatii.mom.product.vo.query.ProcurementOrderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 采购销售订单 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ProcurementOrderMapper {

    ProcurementOrderMapper INSTANCE = Mappers.getMapper(ProcurementOrderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ProcurementOrderAddDto }
     */
    ProcurementOrderAddDto postVo2Dto(ProcurementOrderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ProcurementOrder }
     */
    ProcurementOrder addDto2Entity(ProcurementOrderAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementOrder }>
     */
    List<ProcurementOrder> addDtoList2Entity(List<ProcurementOrderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ProcurementOrderModifyDto }
     */
    ProcurementOrderModifyDto putVo2Dto(ProcurementOrderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ProcurementOrder }
     */
    ProcurementOrder modifyDto2Entity(ProcurementOrderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ProcurementOrderQueryDto }
     */
    ProcurementOrderQueryDto queryVo2Dto(ProcurementOrderQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ProcurementOrderViewDto }
     */
    ProcurementOrderViewDto entity2ViewDto(ProcurementOrder source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementOrderViewDto }>
     */
    List<ProcurementOrderViewDto> entityList2ViewDtoList(List<ProcurementOrder> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ProcurementOrderGetVo }
     */
    ProcurementOrderGetVo entity2Vo(ProcurementOrder source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementOrderGetVo }>
     */
    List<ProcurementOrderGetVo> entityList2VoList(List<ProcurementOrder> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ProcurementOrderGetVo }
     */
    ProcurementOrderGetVo viewDto2Vo(ProcurementOrderViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ProcurementOrderGetVo }>
     */
    List<ProcurementOrderGetVo> viewDtoList2Vo(List<ProcurementOrderViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ProcurementOrderViewDto }>
     */
    PageInfo<ProcurementOrderViewDto> entityPage2ViewPage(PageInfo<ProcurementOrder> source);
}
