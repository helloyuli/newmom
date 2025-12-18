package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanMonthlyAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyAllocationQueryDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthly;
import com.cnatii.mom.product.vo.input.MasterPlanMonthlyPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanMonthlyPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyAllocationGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanMonthlyGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyAllocationQueryVo;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-月度计划 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanMonthlyMapper {


    MasterPlanMonthlyMapper INSTANCE = Mappers.getMapper(MasterPlanMonthlyMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyAddDto }
     */
    MasterPlanMonthlyAddDto postVo2Dto(MasterPlanMonthlyPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanMonthly }
     */
    MasterPlanMonthly addDto2Entity(MasterPlanMonthlyAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthly }>
     */
    List<MasterPlanMonthly> addDtoList2Entity(List<MasterPlanMonthlyAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyModifyDto }
     */
    MasterPlanMonthlyModifyDto putVo2Dto(MasterPlanMonthlyPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanMonthly }
     */
    MasterPlanMonthly modifyDto2Entity(MasterPlanMonthlyModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyQueryDto }
     */
    MasterPlanMonthlyQueryDto queryVo2Dto(MasterPlanMonthlyQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyViewDto }
     */
    MasterPlanMonthlyViewDto entity2ViewDto(MasterPlanMonthly source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyViewDto }>
     */
    List<MasterPlanMonthlyViewDto> entityList2ViewDtoList(List<MasterPlanMonthly> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyGetVo }
     */
    MasterPlanMonthlyGetVo entity2Vo(MasterPlanMonthly source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyGetVo }>
     */
    List<MasterPlanMonthlyGetVo> entityList2VoList(List<MasterPlanMonthly> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanMonthlyGetVo }
     */
    MasterPlanMonthlyGetVo viewDto2Vo(MasterPlanMonthlyViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanMonthlyGetVo }>
     */
    List<MasterPlanMonthlyGetVo> viewDtoList2Vo(List<MasterPlanMonthlyViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanMonthlyViewDto }>
     */
    PageInfo<MasterPlanMonthlyViewDto> entityPage2ViewPage(PageInfo<MasterPlanMonthly> source);

    /**
     * queryAllocationVo转换dto
     *
     * @param queryMasterPlanMonthlyAllocation 来源
     * @return {@link MasterPlanMonthlyAllocationQueryDto }
     */
    MasterPlanMonthlyAllocationQueryDto queryAllocationVo2Dto(@Valid MasterPlanMonthlyAllocationQueryVo queryMasterPlanMonthlyAllocation);

    /**
     * allocationViewDto列表转vo列表
     *
     * @param pageInfo 来源
     * @return {@link List }<{@link MasterPlanMonthlyAllocationGetVo }>
     */
    List<MasterPlanMonthlyAllocationGetVo> allocationViewDtoList2Vo(List<MasterPlanMonthlyViewDto> pageInfo);
}
