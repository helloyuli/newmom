package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.RestockPlanDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.RestockPlanDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.RestockPlanDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.RestockPlanDetailViewDto;
import com.cnatii.mom.product.entity.RestockPlanDetail;
import com.cnatii.mom.product.vo.input.RestockPlanDetailPostVo;
import com.cnatii.mom.product.vo.input.RestockPlanDetailPutVo;
import com.cnatii.mom.product.vo.output.CropPlanRestockDetailsGetVo;
import com.cnatii.mom.product.vo.output.CropPlanRestockGetVo;
import com.cnatii.mom.product.vo.output.RestockPlanDetailGetVo;
import com.cnatii.mom.product.vo.query.RestockPlanDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 补裁计划明细表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RestockPlanDetailMapper {


    RestockPlanDetailMapper INSTANCE = Mappers.getMapper(RestockPlanDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RestockPlanDetailAddDto }
     */
    RestockPlanDetailAddDto postVo2Dto(RestockPlanDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RestockPlanDetail }
     */
    RestockPlanDetail addDto2Entity(RestockPlanDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RestockPlanDetail }>
     */
    List<RestockPlanDetail> addDtoList2Entity(List<RestockPlanDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RestockPlanDetailModifyDto }
     */
    RestockPlanDetailModifyDto putVo2Dto(RestockPlanDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RestockPlanDetail }
     */
    RestockPlanDetail modifyDto2Entity(RestockPlanDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RestockPlanDetailQueryDto }
     */
    RestockPlanDetailQueryDto queryVo2Dto(RestockPlanDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link RestockPlanDetailViewDto }
     */
    RestockPlanDetailViewDto entity2ViewDto(RestockPlanDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RestockPlanDetailViewDto }>
     */
    List<RestockPlanDetailViewDto> entityList2ViewDtoList(List<RestockPlanDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RestockPlanDetailGetVo }
     */
    RestockPlanDetailGetVo entity2Vo(RestockPlanDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RestockPlanDetailGetVo }>
     */
    List<RestockPlanDetailGetVo> entityList2VoList(List<RestockPlanDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link RestockPlanDetailGetVo }
     */
    RestockPlanDetailGetVo viewDto2Vo(RestockPlanDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RestockPlanDetailGetVo }>
     */
    List<RestockPlanDetailGetVo> viewDtoList2Vo(List<RestockPlanDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RestockPlanDetailViewDto }>
     */
    PageInfo<RestockPlanDetailViewDto> entityPage2ViewPage(PageInfo<RestockPlanDetail> source);


    /**
     * 实体列表转restockGetVo列表
     *
     * @param source  来源
     * @return {@link List }<{@link CropPlanRestockGetVo }>
     */
    List<CropPlanRestockDetailsGetVo> entityList2restockGetVoList(List<RestockPlanDetail> source);


    /**
     *  实体转restockGetVo
     *
     * @param source  来源
     * @return {@link CropPlanRestockDetailsGetVo }
     */
    CropPlanRestockDetailsGetVo entity2restockGetVo(RestockPlanDetail source);
}
