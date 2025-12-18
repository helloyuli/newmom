package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FabricPickingAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.wms.entity.FabricPicking;
import com.cnatii.mom.wms.vo.input.FabricPickingPostVo;
import com.cnatii.mom.wms.vo.input.FabricPickingPutVo;
import com.cnatii.mom.wms.vo.output.FabricPickingGetVo;
import com.cnatii.mom.wms.vo.output.FabricPickingNewGetVo;
import com.cnatii.mom.wms.vo.query.FabricPickingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 面料领料单 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true),uses = {FabricPickingDetailMapper.class})
public interface FabricPickingMapper {

    FabricPickingMapper INSTANCE = Mappers.getMapper(FabricPickingMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingAddDto }
     */
    FabricPickingAddDto postVo2Dto(FabricPickingPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link FabricPicking }
     */
    FabricPicking addDto2Entity(FabricPickingAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPicking }>
     */
    List<FabricPicking> addDtoList2Entity(List<FabricPickingAddDto> source);


    /**
     * 实体2添加数据到
     *
     * @param source 来源
     * @return {@link FabricPickingAddDto }
     */
    FabricPickingAddDto Entity2addDto(FabricPicking source);

    /**
     * 实体2添加数据到
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingAddDto }>
     */
    List<FabricPickingAddDto> Entity2addDto(List<FabricPicking> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingModifyDto }
     */
    FabricPickingModifyDto putVo2Dto(FabricPickingPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link FabricPicking }
     */
    FabricPicking modifyDto2Entity(FabricPickingModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link FabricPickingQueryDto }
     */
    FabricPickingQueryDto queryVo2Dto(FabricPickingQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link FabricPickingViewDto }
     */
    FabricPickingViewDto entity2ViewDto(FabricPicking source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingViewDto }>
     */
    List<FabricPickingViewDto> entityList2ViewDtoList(List<FabricPicking> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingGetVo }
     */
    FabricPickingGetVo entity2Vo(FabricPicking source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingGetVo }>
     */
    List<FabricPickingGetVo> entityList2VoList(List<FabricPicking> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link FabricPickingGetVo }
     */
    FabricPickingGetVo viewDto2Vo(FabricPickingViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingGetVo }>
     */
    List<FabricPickingGetVo> viewDtoList2Vo(List<FabricPickingViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link FabricPickingViewDto }>
     */
    PageInfo<FabricPickingViewDto> entityPage2ViewPage(PageInfo<FabricPicking> source);

    /**
     * 查看dto列表2新vo
     *
     * @param source 来源
     * @return {@link List }<{@link FabricPickingNewGetVo }>
     */
    List<FabricPickingNewGetVo> viewDtoList2newVo(List<FabricPickingViewDto> source);

}
