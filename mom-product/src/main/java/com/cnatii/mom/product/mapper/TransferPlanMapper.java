package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.TransferPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferPlanViewDto;
import com.cnatii.mom.product.entity.TransferPlan;
import com.cnatii.mom.product.vo.input.TransferPlanPostVo;
import com.cnatii.mom.product.vo.input.TransferPlanPutVo;
import com.cnatii.mom.product.vo.output.TransferPlanGetVo;
import com.cnatii.mom.product.vo.query.TransferPlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 转款计划表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface TransferPlanMapper {

    TransferPlanMapper INSTANCE = Mappers.getMapper(TransferPlanMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link TransferPlanAddDto }
     */
    TransferPlanAddDto postVo2Dto(TransferPlanPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link TransferPlan }
     */
    TransferPlan addDto2Entity(TransferPlanAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link TransferPlan }>
     */
    List<TransferPlan> addDtoList2Entity(List<TransferPlanAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link TransferPlanModifyDto }
     */
    TransferPlanModifyDto putVo2Dto(TransferPlanPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link TransferPlan }
     */
    TransferPlan modifyDto2Entity(TransferPlanModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link TransferPlanQueryDto }
     */
    TransferPlanQueryDto queryVo2Dto(TransferPlanQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link TransferPlanViewDto }
     */
    TransferPlanViewDto entity2ViewDto(TransferPlan source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link TransferPlanViewDto }>
     */
    List<TransferPlanViewDto> entityList2ViewDtoList(List<TransferPlan> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TransferPlanGetVo }
     */
    TransferPlanGetVo entity2Vo(TransferPlan source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TransferPlanGetVo }>
     */
    List<TransferPlanGetVo> entityList2VoList(List<TransferPlan> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link TransferPlanGetVo }
     */
    TransferPlanGetVo viewDto2Vo(TransferPlanViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TransferPlanGetVo }>
     */
    List<TransferPlanGetVo> viewDtoList2Vo(List<TransferPlanViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link TransferPlanViewDto }>
     */
    PageInfo<TransferPlanViewDto> entityPage2ViewPage(PageInfo<TransferPlan> source);
}
