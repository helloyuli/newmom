package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.product.entity.MasterPlan;
import com.cnatii.mom.product.vo.input.MasterPlanPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanMapper {

    MasterPlanMapper INSTANCE = Mappers.getMapper(MasterPlanMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanAddDto }
     */
    MasterPlanAddDto postVo2Dto(MasterPlanPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlan }
     */
    MasterPlan addDto2Entity(MasterPlanAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlan }>
     */
    List<MasterPlan> addDtoList2Entity(List<MasterPlanAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanModifyDto }
     */
    MasterPlanModifyDto putVo2Dto(MasterPlanPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlan }
     */
    MasterPlan modifyDto2Entity(MasterPlanModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQueryDto }
     */
    MasterPlanQueryDto queryVo2Dto(MasterPlanQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link MasterPlanViewDto }
     */
    MasterPlanViewDto entity2ViewDto(MasterPlan source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanViewDto }>
     */
    List<MasterPlanViewDto> entityList2ViewDtoList(List<MasterPlan> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanGetVo }
     */
    MasterPlanGetVo entity2Vo(MasterPlan source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanGetVo }>
     */
    List<MasterPlanGetVo> entityList2VoList(List<MasterPlan> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanGetVo }
     */
    MasterPlanGetVo viewDto2Vo(MasterPlanViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanGetVo }>
     */
    List<MasterPlanGetVo> viewDtoList2Vo(List<MasterPlanViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanViewDto }>
     */
    PageInfo<MasterPlanViewDto> entityPage2ViewPage(PageInfo<MasterPlan> source);
}
