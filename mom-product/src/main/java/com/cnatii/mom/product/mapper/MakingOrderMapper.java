package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MakingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import com.cnatii.mom.product.entity.MakingOrder;
import com.cnatii.mom.product.vo.input.MakingOrderPostVo;
import com.cnatii.mom.product.vo.input.MakingOrderPutVo;
import com.cnatii.mom.product.vo.output.MakingOrderGetVo;
import com.cnatii.mom.product.vo.query.MakingOrderQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产制单表 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MakingOrderMapper {


    MakingOrderMapper INSTANCE = Mappers.getMapper(MakingOrderMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MakingOrderAddDto }
     */
    MakingOrderAddDto postVo2Dto(MakingOrderPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MakingOrder }
     */
    MakingOrder addDto2Entity(MakingOrderAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrder }>
     */
    List<MakingOrder> addDtoList2Entity(List<MakingOrderAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MakingOrderModifyDto }
     */
    MakingOrderModifyDto putVo2Dto(MakingOrderPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MakingOrder }
     */
    MakingOrder modifyDto2Entity(MakingOrderModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MakingOrderQueryDto }
     */
    MakingOrderQueryDto queryVo2Dto(MakingOrderQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MakingOrderViewDto }
     */
    MakingOrderViewDto entity2ViewDto(MakingOrder source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderViewDto }>
     */
    List<MakingOrderViewDto> entityList2ViewDtoList(List<MakingOrder> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MakingOrderGetVo }
     */
    MakingOrderGetVo entity2Vo(MakingOrder source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderGetVo }>
     */
    List<MakingOrderGetVo> entityList2VoList(List<MakingOrder> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MakingOrderGetVo }
     */
    MakingOrderGetVo viewDto2Vo(MakingOrderViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderGetVo }>
     */
    List<MakingOrderGetVo> viewDtoList2Vo(List<MakingOrderViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MakingOrderViewDto }>
     */
    PageInfo<MakingOrderViewDto> entityPage2ViewPage(PageInfo<MakingOrder> source);
}
