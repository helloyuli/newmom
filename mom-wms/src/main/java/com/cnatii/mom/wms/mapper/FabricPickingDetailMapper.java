package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.wms.entity.FabricPickingDetail;
import com.cnatii.mom.wms.vo.input.FabricPickingDetailPostVo;
import com.cnatii.mom.wms.vo.input.FabricPickingDetailPutVo;
import com.cnatii.mom.wms.vo.output.FabricPickingDetailGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 领料单明细 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FabricPickingDetailMapper {

    FabricPickingDetailMapper INSTANCE = Mappers.getMapper(FabricPickingDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailAddDto }
     */
    FabricPickingDetailAddDto postVo2Dto(FabricPickingDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link FabricPickingDetail }
     */
    FabricPickingDetail addDto2Entity(FabricPickingDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetail }>
     */
    List<FabricPickingDetail> addDtoList2Entity(List<FabricPickingDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailModifyDto }
     */
    FabricPickingDetailModifyDto putVo2Dto(FabricPickingDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link FabricPickingDetail }
     */
    FabricPickingDetail modifyDto2Entity(FabricPickingDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailQueryDto }
     */
    FabricPickingDetailQueryDto queryVo2Dto(FabricPickingDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link FabricPickingDetailViewDto }
     */
    FabricPickingDetailViewDto entity2ViewDto(FabricPickingDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailViewDto }>
     */
    List<FabricPickingDetailViewDto> entityList2ViewDtoList(List<FabricPickingDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingDetailGetVo }
     */
    FabricPickingDetailGetVo entity2Vo(FabricPickingDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailGetVo }>
     */
    List<FabricPickingDetailGetVo> entityList2VoList(List<FabricPickingDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingDetailGetVo }
     */
    FabricPickingDetailGetVo viewDto2Vo(FabricPickingDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingDetailGetVo }>
     */
    List<FabricPickingDetailGetVo> viewDtoList2Vo(List<FabricPickingDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link FabricPickingDetailViewDto }>
     */
    PageInfo<FabricPickingDetailViewDto> entityPage2ViewPage(PageInfo<FabricPickingDetail> source);
}
