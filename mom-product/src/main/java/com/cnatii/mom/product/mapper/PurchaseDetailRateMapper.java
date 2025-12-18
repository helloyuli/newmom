package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PurchaseDetailRateAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseDetailRateModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseDetailRateQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseDetailRateViewDto;
import com.cnatii.mom.product.entity.PurchaseDetailRate;
import com.cnatii.mom.product.vo.input.PurchaseDetailRatePostVo;
import com.cnatii.mom.product.vo.input.PurchaseDetailRatePutVo;
import com.cnatii.mom.product.vo.output.PurchaseDetailRateGetVo;
import com.cnatii.mom.product.vo.query.PurchaseDetailRateQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 采购订单详情料率表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PurchaseDetailRateMapper {

    PurchaseDetailRateMapper INSTANCE = Mappers.getMapper(PurchaseDetailRateMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseDetailRateAddDto }
     */
    PurchaseDetailRateAddDto postVo2Dto(PurchaseDetailRatePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseDetailRate }
     */
    PurchaseDetailRate addDto2Entity(PurchaseDetailRateAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseDetailRate }>
     */
    List<PurchaseDetailRate> addDtoList2Entity(List<PurchaseDetailRateAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseDetailRateModifyDto }
     */
    PurchaseDetailRateModifyDto putVo2Dto(PurchaseDetailRatePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseDetailRate }
     */
    PurchaseDetailRate modifyDto2Entity(PurchaseDetailRateModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseDetailRateQueryDto }
     */
    PurchaseDetailRateQueryDto queryVo2Dto(PurchaseDetailRateQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link PurchaseDetailRateViewDto }
     */
    PurchaseDetailRateViewDto entity2ViewDto(PurchaseDetailRate source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseDetailRateViewDto }>
     */
    List<PurchaseDetailRateViewDto> entityList2ViewDtoList(List<PurchaseDetailRate> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PurchaseDetailRateGetVo }
     */
    PurchaseDetailRateGetVo entity2Vo(PurchaseDetailRate source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseDetailRateGetVo }>
     */
    List<PurchaseDetailRateGetVo> entityList2VoList(List<PurchaseDetailRate> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link PurchaseDetailRateGetVo }
     */
    PurchaseDetailRateGetVo viewDto2Vo(PurchaseDetailRateViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseDetailRateGetVo }>
     */
    List<PurchaseDetailRateGetVo> viewDtoList2Vo(List<PurchaseDetailRateViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PurchaseDetailRateViewDto }>
     */
    PageInfo<PurchaseDetailRateViewDto> entityPage2ViewPage(PageInfo<PurchaseDetailRate> source);
}
