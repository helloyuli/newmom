package com.cnatii.mom.product.mapper;

import com.cnatii.mom.product.dto.add.MasterPlanQuarterAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterDeliveryViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterItemViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarter;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterPostVo;
import com.cnatii.mom.product.vo.input.MasterPlanQuarterPutVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterDeliveryDateGetVo;
import com.cnatii.mom.product.vo.output.MasterPlanQuarterGetVo;
import com.cnatii.mom.product.vo.query.MasterPlanQuarterQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 主计划-季度计划 转换器
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface MasterPlanQuarterMapper {


    MasterPlanQuarterMapper INSTANCE = Mappers.getMapper(MasterPlanQuarterMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterAddDto }
     */
    MasterPlanQuarterAddDto postVo2Dto(MasterPlanQuarterPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarter }
     */
    MasterPlanQuarter addDto2Entity(MasterPlanQuarterAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarter }>
     */
    List<MasterPlanQuarter> addDtoList2Entity(List<MasterPlanQuarterAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterModifyDto }
     */
    MasterPlanQuarterModifyDto putVo2Dto(MasterPlanQuarterPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link MasterPlanQuarter }
     */
    MasterPlanQuarter modifyDto2Entity(MasterPlanQuarterModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterQueryDto }
     */
    MasterPlanQuarterQueryDto queryVo2Dto(MasterPlanQuarterQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterViewDto }
     */
    MasterPlanQuarterViewDto entity2ViewDto(MasterPlanQuarter source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterViewDto }>
     */
    List<MasterPlanQuarterViewDto> entityList2ViewDtoList(List<MasterPlanQuarter> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterGetVo }
     */
    MasterPlanQuarterGetVo entity2Vo(MasterPlanQuarter source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterGetVo }>
     */
    List<MasterPlanQuarterGetVo> entityList2VoList(List<MasterPlanQuarter> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link MasterPlanQuarterGetVo }
     */
    MasterPlanQuarterGetVo viewDto2Vo(MasterPlanQuarterViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link MasterPlanQuarterGetVo }>
     */
    List<MasterPlanQuarterGetVo> viewDtoList2Vo(List<MasterPlanQuarterViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link MasterPlanQuarterViewDto }>
     */
    PageInfo<MasterPlanQuarterViewDto> entityPage2ViewPage(PageInfo<MasterPlanQuarter> source);

    /**
     * itemViewDto列表转viewDto列表
     *
     * @param list 来源
     * @return {@link List }<{@link MasterPlanQuarterViewDto }>
     */
    List<MasterPlanQuarterViewDto> itemViewDtoList2ViewDtoList(List<MasterPlanQuarterItemViewDto> list);

    /**
     * viewDto列表转deliveryVo列表
     *
     * @param list 来源
     * @return {@link List }<{@link MasterPlanQuarterDeliveryDateGetVo }>
     */
    List<MasterPlanQuarterDeliveryDateGetVo> viewDtoList2DeliveryVo(List<MasterPlanQuarterDeliveryViewDto> list);

    /**
     * viewDto page转viewDto page
     *
     * @param page 来源
     * @return {@link PageInfo }<{@link MasterPlanQuarterViewDto }>
     */
    PageInfo<MasterPlanQuarterViewDto> viewPage2ViewPage(PageInfo<MasterPlanQuarterItemViewDto> page);
}
