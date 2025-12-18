package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FinishedShipmentPlanAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedShipmentPlanModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedShipmentPlanQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedShipmentPlanViewDto;
import com.cnatii.mom.wms.entity.FinishedShipmentPlan;
import com.cnatii.mom.wms.vo.input.EasyPoiFinishedShipmentPlanVo;
import com.cnatii.mom.wms.vo.input.FinishedShipmentPlanPostVo;
import com.cnatii.mom.wms.vo.input.FinishedShipmentPlanPutVo;
import com.cnatii.mom.wms.vo.output.FinishedShipmentPlanGetVo;
import com.cnatii.mom.wms.vo.query.FinishedShipmentPlanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 成品仓出货计划表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FinishedShipmentPlanMapper {


    FinishedShipmentPlanMapper INSTANCE = Mappers.getMapper(FinishedShipmentPlanMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlanAddDto }
     */
    FinishedShipmentPlanAddDto postVo2Dto(FinishedShipmentPlanPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlan }
     */
    FinishedShipmentPlan addDto2Entity(FinishedShipmentPlanAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedShipmentPlan }>
     */
    List<FinishedShipmentPlan> addDtoList2Entity(List<FinishedShipmentPlanAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlanModifyDto }
     */
    FinishedShipmentPlanModifyDto putVo2Dto(FinishedShipmentPlanPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlan }
     */
    FinishedShipmentPlan modifyDto2Entity(FinishedShipmentPlanModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlanQueryDto }
     */
    FinishedShipmentPlanQueryDto queryVo2Dto(FinishedShipmentPlanQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlanViewDto }
     */
    FinishedShipmentPlanViewDto entity2ViewDto(FinishedShipmentPlan source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedShipmentPlanViewDto }>
     */
    List<FinishedShipmentPlanViewDto> entityList2ViewDtoList(List<FinishedShipmentPlan> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlanGetVo }
     */
    FinishedShipmentPlanGetVo entity2Vo(FinishedShipmentPlan source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedShipmentPlanGetVo }>
     */
    List<FinishedShipmentPlanGetVo> entityList2VoList(List<FinishedShipmentPlan> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link FinishedShipmentPlanGetVo }
     */
    FinishedShipmentPlanGetVo viewDto2Vo(FinishedShipmentPlanViewDto source);

    /**
     *  easyPoiVo转换addDto
     *
     * @param source  来源
     * @return {@link FinishedShipmentPlanAddDto }
     */
    FinishedShipmentPlanAddDto easyPoiVo2AddDto(EasyPoiFinishedShipmentPlanVo source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedShipmentPlanGetVo }>
     */
    List<FinishedShipmentPlanGetVo> viewDtoList2Vo(List<FinishedShipmentPlanViewDto> source);


    /**
     *  viewDto列表转easyPoiVo列表
     *
     * @param source  来源
     * @return {@link List }<{@link EasyPoiFinishedShipmentPlanVo }>
     */
    List<EasyPoiFinishedShipmentPlanVo> viewDtoList2EasyPoiVo(List<FinishedShipmentPlanViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link FinishedShipmentPlanViewDto }>
     */
    PageInfo<FinishedShipmentPlanViewDto> entityPage2ViewPage(PageInfo<FinishedShipmentPlan> source);
}
