package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PreMeetingProductionDataAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingProductionDataModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingProductionDataQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingProductionDataViewDto;
import com.cnatii.mom.product.entity.PreMeetingProductionData;
import com.cnatii.mom.product.vo.input.PreMeetingProductionDataPostVo;
import com.cnatii.mom.product.vo.input.PreMeetingProductionDataPutVo;
import com.cnatii.mom.product.vo.output.PreMeetingProductionDataGetVo;
import com.cnatii.mom.product.vo.query.PreMeetingProductionDataQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 产前会议记录-生产信息 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PreMeetingProductionDataMapper {


    PreMeetingProductionDataMapper INSTANCE = Mappers.getMapper(PreMeetingProductionDataMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingProductionDataAddDto }
     */
    PreMeetingProductionDataAddDto postVo2Dto(PreMeetingProductionDataPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PreMeetingProductionData }
     */
    PreMeetingProductionData addDto2Entity(PreMeetingProductionDataAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingProductionData }>
     */
    List<PreMeetingProductionData> addDtoList2Entity(List<PreMeetingProductionDataAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingProductionDataModifyDto }
     */
    PreMeetingProductionDataModifyDto putVo2Dto(PreMeetingProductionDataPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PreMeetingProductionData }
     */
    PreMeetingProductionData modifyDto2Entity(PreMeetingProductionDataModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PreMeetingProductionDataQueryDto }
     */
    PreMeetingProductionDataQueryDto queryVo2Dto(PreMeetingProductionDataQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link PreMeetingProductionDataViewDto }
     */
    PreMeetingProductionDataViewDto entity2ViewDto(PreMeetingProductionData source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingProductionDataViewDto }>
     */
    List<PreMeetingProductionDataViewDto> entityList2ViewDtoList(List<PreMeetingProductionData> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PreMeetingProductionDataGetVo }
     */
    PreMeetingProductionDataGetVo entity2Vo(PreMeetingProductionData source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingProductionDataGetVo }>
     */
    List<PreMeetingProductionDataGetVo> entityList2VoList(List<PreMeetingProductionData> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link PreMeetingProductionDataGetVo }
     */
    PreMeetingProductionDataGetVo viewDto2Vo(PreMeetingProductionDataViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PreMeetingProductionDataGetVo }>
     */
    List<PreMeetingProductionDataGetVo> viewDtoList2Vo(List<PreMeetingProductionDataViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PreMeetingProductionDataViewDto }>
     */
    PageInfo<PreMeetingProductionDataViewDto> entityPage2ViewPage(PageInfo<PreMeetingProductionData> source);
}
