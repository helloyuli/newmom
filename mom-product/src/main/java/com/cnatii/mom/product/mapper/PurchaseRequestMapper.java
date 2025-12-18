package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseRequestModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.product.entity.PurchaseRequest;
import com.cnatii.mom.product.vo.input.PurchaseRequestPostVo;
import com.cnatii.mom.product.vo.input.PurchaseRequestPutVo;
import com.cnatii.mom.product.vo.output.PurchaseRequestGetVo;
import com.cnatii.mom.product.vo.query.PurchaseRequestQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 采购申请 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PurchaseRequestMapper {

    PurchaseRequestMapper INSTANCE = Mappers.getMapper(PurchaseRequestMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseRequestAddDto }
     */
    PurchaseRequestAddDto postVo2Dto(PurchaseRequestPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseRequest }
     */
    PurchaseRequest addDto2Entity(PurchaseRequestAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseRequest }>
     */
    List<PurchaseRequest> addDtoList2Entity(List<PurchaseRequestAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseRequestModifyDto }
     */
    PurchaseRequestModifyDto putVo2Dto(PurchaseRequestPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseRequest }
     */
    PurchaseRequest modifyDto2Entity(PurchaseRequestModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseRequestQueryDto }
     */
    PurchaseRequestQueryDto queryVo2Dto(PurchaseRequestQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link PurchaseRequestViewDto }
     */
    PurchaseRequestViewDto entity2ViewDto(PurchaseRequest source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseRequestViewDto }>
     */
    List<PurchaseRequestViewDto> entityList2ViewDtoList(List<PurchaseRequest> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PurchaseRequestGetVo }
     */
    PurchaseRequestGetVo entity2Vo(PurchaseRequest source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseRequestGetVo }>
     */
    List<PurchaseRequestGetVo> entityList2VoList(List<PurchaseRequest> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link PurchaseRequestGetVo }
     */
    PurchaseRequestGetVo viewDto2Vo(PurchaseRequestViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseRequestGetVo }>
     */
    List<PurchaseRequestGetVo> viewDtoList2Vo(List<PurchaseRequestViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PurchaseRequestViewDto }>
     */
    PageInfo<PurchaseRequestViewDto> entityPage2ViewPage(PageInfo<PurchaseRequest> source);
}
