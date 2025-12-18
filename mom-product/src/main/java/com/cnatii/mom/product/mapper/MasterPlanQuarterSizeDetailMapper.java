package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanQuarterSizeDetailAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterSizeDetailModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeDetailQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterSizeDetailViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterSizeDetail;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSizeDetailPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterSizeDetailPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterSizeDetailGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQuarterSizeDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-季度计划尺码明细 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanQuarterSizeDetailMapper {


    MasterPlanQuarterSizeDetailMapper INSTANCE = Mappers.getMapper(MasterPlanQuarterSizeDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetailAddDto }
     */
    MasterPlanQuarterSizeDetailAddDto postVo2Dto(MasterPlanQuarterSizeDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetail }
     */
    MasterPlanQuarterSizeDetail addDto2Entity(MasterPlanQuarterSizeDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeDetail }>
     */
    List<MasterPlanQuarterSizeDetail> addDtoList2Entity(List<MasterPlanQuarterSizeDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetailModifyDto }
     */
    MasterPlanQuarterSizeDetailModifyDto putVo2Dto(MasterPlanQuarterSizeDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetail }
     */
    MasterPlanQuarterSizeDetail modifyDto2Entity(MasterPlanQuarterSizeDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetailQueryDto }
     */
    MasterPlanQuarterSizeDetailQueryDto queryVo2Dto(MasterPlanQuarterSizeDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetailViewDto }
     */
    MasterPlanQuarterSizeDetailViewDto entity2ViewDto(MasterPlanQuarterSizeDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeDetailViewDto }>
     */
    List<MasterPlanQuarterSizeDetailViewDto> entityList2ViewDtoList(List<MasterPlanQuarterSizeDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetailGetVo }
     */
    MasterPlanQuarterSizeDetailGetVo entity2Vo(MasterPlanQuarterSizeDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeDetailGetVo }>
     */
    List<MasterPlanQuarterSizeDetailGetVo> entityList2VoList(List<MasterPlanQuarterSizeDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterSizeDetailGetVo }
     */
    MasterPlanQuarterSizeDetailGetVo viewDto2Vo(MasterPlanQuarterSizeDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterSizeDetailGetVo }>
     */
    List<MasterPlanQuarterSizeDetailGetVo> viewDtoList2Vo(List<MasterPlanQuarterSizeDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanQuarterSizeDetailViewDto }>
     */
    PageInfo<MasterPlanQuarterSizeDetailViewDto> entityPage2ViewPage(PageInfo<MasterPlanQuarterSizeDetail> source);
}
