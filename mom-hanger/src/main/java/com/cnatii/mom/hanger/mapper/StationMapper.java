package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.HangerStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationCarrierViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.vo.input.StationPostVo;
import com.cnatii.mom.hanger.vo.input.StationPutVo;
import com.cnatii.mom.hanger.vo.output.StationCarrierGetVo;
import com.cnatii.mom.hanger.vo.output.StationExportGetVo;
import com.cnatii.mom.hanger.vo.output.StationGetVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiStationVo;
import com.cnatii.mom.hanger.vo.query.StationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂站位管理 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StationMapper {

    StationMapper INSTANCE = Mappers.getMapper(StationMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link HangerStationAddDto }
     */
    HangerStationAddDto postVo2Dto(StationPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Station }
     */
    Station addDto2Entity(HangerStationAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Station }>
     */
    List<Station> addDtoList2Entity(List<HangerStationAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link HangerStationModifyDto }
     */
    HangerStationModifyDto putVo2Dto(StationPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Station }
     */
    Station modifyDto2Entity(HangerStationModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link HangerStationQueryDto }
     */
    HangerStationQueryDto queryVo2Dto(StationQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link HangerStationViewDto }
     */
    HangerStationViewDto entity2ViewDto(Station source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HangerStationViewDto }>
     */
    List<HangerStationViewDto> entityList2ViewDtoList(List<Station> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StationGetVo }
     */
    StationGetVo entity2Vo(Station source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationGetVo }>
     */
    List<StationGetVo> entityList2VoList(List<Station> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link StationGetVo }
     */
    StationGetVo viewDto2Vo(HangerStationViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StationGetVo }>
     */
    List<StationGetVo> viewDtoList2Vo(List<HangerStationViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerStationViewDto }>
     */
    PageInfo<HangerStationViewDto> entityPage2ViewPage(PageInfo<Station> source);

    /**
     * 查看dto列表导出2 vo
     *
     * @param source 来源
     * @return {@link List }<{@link StationExportGetVo }>
     */
    List<StationExportGetVo> viewDtoListExport2Vo(List<HangerStationViewDto> source);


    /**
     *  easyPoi实体列表转换vo列表
     *
     * @param source  来源
     * @return {@link List }<{@link EasyPoiStationVo }>
     */
    List<EasyPoiStationVo> viewDtoLisEasyPoi2Vo(List<HangerStationViewDto> source);
}
