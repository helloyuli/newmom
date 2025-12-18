package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailItemAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailItemModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.cnatii.mom.wms.vo.input.FabricPickingDetailItemPostVo;
import com.cnatii.mom.wms.vo.input.FabricPickingDetailItemPutVo;
import com.cnatii.mom.wms.vo.output.FabricPickingDetailItemGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingDetailItemQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 发货单明细 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FabricPickingDetailItemMapper {

    FabricPickingDetailItemMapper INSTANCE = Mappers.getMapper(FabricPickingDetailItemMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemAddDto }
     */
    FabricPickingDetailItemAddDto postVo2Dto(FabricPickingDetailItemPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItem }
     */
    FabricPickingDetailItem addDto2Entity(FabricPickingDetailItemAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailItem }>
     */
    List<FabricPickingDetailItem> addDtoList2Entity(List<FabricPickingDetailItemAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemModifyDto }
     */
    FabricPickingDetailItemModifyDto putVo2Dto(FabricPickingDetailItemPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItem }
     */
    FabricPickingDetailItem modifyDto2Entity(FabricPickingDetailItemModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemQueryDto }
     */
    FabricPickingDetailItemQueryDto queryVo2Dto(FabricPickingDetailItemQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemViewDto }
     */
    FabricPickingDetailItemViewDto entity2ViewDto(FabricPickingDetailItem source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailItemViewDto }>
     */
    List<FabricPickingDetailItemViewDto> entityList2ViewDtoList(List<FabricPickingDetailItem> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemGetVo }
     */
    FabricPickingDetailItemGetVo entity2Vo(FabricPickingDetailItem source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailItemGetVo }>
     */
    List<FabricPickingDetailItemGetVo> entityList2VoList(List<FabricPickingDetailItem> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingDetailItemGetVo }
     */
    FabricPickingDetailItemGetVo viewDto2Vo(FabricPickingDetailItemViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailItemGetVo }>
     */
    List<FabricPickingDetailItemGetVo> viewDtoList2Vo(List<FabricPickingDetailItemViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link FabricPickingDetailItemViewDto }>
     */
    PageInfo<FabricPickingDetailItemViewDto> entityPage2ViewPage(PageInfo<FabricPickingDetailItem> source);
}
