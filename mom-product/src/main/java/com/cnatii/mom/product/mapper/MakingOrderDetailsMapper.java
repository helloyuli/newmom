package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MakingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderDetailsViewDto;
import com.cnatii.mom.product.entity.MakingOrderDetails;
import com.cnatii.mom.product.vo.input.MakingOrderDetailsPostVo;
import com.cnatii.mom.product.vo.input.MakingOrderDetailsPutVo;
import com.cnatii.mom.product.vo.output.MakingOrderDetailsGetVo;
import com.cnatii.mom.product.vo.query.MakingOrderDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 生产制单详情表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-12-17
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MakingOrderDetailsMapper {


    MakingOrderDetailsMapper INSTANCE = Mappers.getMapper(MakingOrderDetailsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MakingOrderDetailsAddDto }
     */
    MakingOrderDetailsAddDto postVo2Dto(MakingOrderDetailsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MakingOrderDetails }
     */
    MakingOrderDetails addDto2Entity(MakingOrderDetailsAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderDetails }>
     */
    List<MakingOrderDetails> addDtoList2Entity(List<MakingOrderDetailsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MakingOrderDetailsModifyDto }
     */
    MakingOrderDetailsModifyDto putVo2Dto(MakingOrderDetailsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MakingOrderDetails }
     */
    MakingOrderDetails modifyDto2Entity(MakingOrderDetailsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MakingOrderDetailsQueryDto }
     */
    MakingOrderDetailsQueryDto queryVo2Dto(MakingOrderDetailsQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MakingOrderDetailsViewDto }
     */
    MakingOrderDetailsViewDto entity2ViewDto(MakingOrderDetails source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderDetailsViewDto }>
     */
    List<MakingOrderDetailsViewDto> entityList2ViewDtoList(List<MakingOrderDetails> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MakingOrderDetailsGetVo }
     */
    MakingOrderDetailsGetVo entity2Vo(MakingOrderDetails source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderDetailsGetVo }>
     */
    List<MakingOrderDetailsGetVo> entityList2VoList(List<MakingOrderDetails> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MakingOrderDetailsGetVo }
     */
    MakingOrderDetailsGetVo viewDto2Vo(MakingOrderDetailsViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MakingOrderDetailsGetVo }>
     */
    List<MakingOrderDetailsGetVo> viewDtoList2Vo(List<MakingOrderDetailsViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MakingOrderDetailsViewDto }>
     */
    PageInfo<MakingOrderDetailsViewDto> entityPage2ViewPage(PageInfo<MakingOrderDetails> source);
}
